package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import com.facebook.hermes.intl.Constants;
import com.facebook.soloader.nativeloader.NativeLoader;
import com.facebook.soloader.nativeloader.SystemDelegate;
import com.facebook.soloader.observer.ObserverHolder;
import com.facebook.soloader.recovery.DefaultRecoveryStrategyFactory;
import com.facebook.soloader.recovery.RecoveryStrategy;
import com.facebook.soloader.recovery.RecoveryStrategyFactory;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class SoLoader {
    static final boolean DEBUG = false;
    public static final int SOLOADER_ALLOW_ASYNC_INIT = 2;
    public static final int SOLOADER_DISABLE_BACKUP_SOSOURCE = 8;
    public static final int SOLOADER_DISABLE_FS_SYNC_JOB = 256;

    @Deprecated
    public static final int SOLOADER_DONT_TREAT_AS_SYSTEMAPP = 32;
    public static final int SOLOADER_ENABLE_BACKUP_SOSOURCE_DSONOTFOUND_ERROR_RECOVERY = 2048;
    public static final int SOLOADER_ENABLE_BASE_APK_SPLIT_SOURCE = 1024;

    @Deprecated
    public static final int SOLOADER_ENABLE_DIRECT_SOSOURCE = 64;
    public static final int SOLOADER_ENABLE_EXOPACKAGE = 1;
    public static final int SOLOADER_ENABLE_SYSTEMLOAD_WRAPPER_SOSOURCE = 512;
    public static final int SOLOADER_EXPLICITLY_ENABLE_BACKUP_SOSOURCE = 128;
    public static final int SOLOADER_IMPLICIT_DEPENDENCIES_TEST = 4096;
    public static final int SOLOADER_LOOK_IN_ZIP = 4;
    public static final int SOLOADER_SKIP_MERGED_JNI_ONLOAD = 16;
    public static final String SO_STORE_NAME_MAIN = "lib-main";
    public static final String TAG = "SoLoader";
    public static final String VERSION = "0.12.1";
    private static int sFlags;

    @Nullable
    static SoFileLoader sSoFileLoader;
    private static final ReentrantReadWriteLock sSoSourcesLock = new ReentrantReadWriteLock();

    @Nullable
    static Context sApplicationContext = null;

    @Nullable
    private static volatile SoSource[] sSoSources = null;
    private static final AtomicInteger sSoSourcesVersion = new AtomicInteger(0);

    @Nullable
    private static RecoveryStrategyFactory sRecoveryStrategyFactory = null;
    private static final Set<String> sLoadedLibraries = Collections.newSetFromMap(new ConcurrentHashMap());
    private static final Map<String, Object> sLoadingLibraries = new HashMap();
    private static final Set<String> sLoadedAndJniInvoked = Collections.newSetFromMap(new ConcurrentHashMap());
    private static final Map<String, Object> sInvokingJniForLibrary = new HashMap();

    @Nullable
    private static SystemLoadLibraryWrapper sSystemLoadLibraryWrapper = null;
    private static boolean isEnabled = true;
    private static int sAppType = 0;

    @Nullable
    private static ExternalSoMapping externalSoMapping = null;
    static final boolean SYSTRACE_LIBRARY_LOADING = true;

    interface AppType {
        public static final int SYSTEM_APP = 2;
        public static final int THIRD_PARTY_APP = 1;
        public static final int UNSET = 0;
        public static final int UPDATED_SYSTEM_APP = 3;
    }

    public static void init(Context context, int flags) throws IOException {
        init(context, flags, null);
    }

    public static void init(Context context, int flags, @Nullable SoFileLoader soFileLoader) throws IOException {
        if (isInitialized()) {
            LogUtil.w(TAG, "SoLoader already initialized");
            return;
        }
        LogUtil.w(TAG, "Initializing SoLoader: " + flags);
        StrictMode.ThreadPolicy oldPolicy = StrictMode.allowThreadDiskWrites();
        try {
            isEnabled = initEnableConfig(context);
            if (isEnabled) {
                sAppType = getAppType(context);
                if ((flags & 128) == 0 && SysUtil.isSupportedDirectLoad(context, sAppType)) {
                    flags |= 8;
                }
                initSoLoader(context, soFileLoader, flags);
                initSoSources(context, flags);
                LogUtil.v(TAG, "Init SoLoader delegate");
                NativeLoader.initIfUninitialized(new NativeLoaderToSoLoaderDelegate());
            } else {
                initDummySoSource();
                LogUtil.v(TAG, "Init System Loader delegate");
                NativeLoader.initIfUninitialized(new SystemDelegate());
            }
            LogUtil.w(TAG, "SoLoader initialized: " + flags);
        } finally {
            StrictMode.setThreadPolicy(oldPolicy);
        }
    }

    public static void init(Context context, boolean nativeExopackage) {
        try {
            init(context, nativeExopackage ? 1 : 0, null);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    public static void init(Context context, @Nullable ExternalSoMapping externalSoMapping2) throws IOException {
        synchronized (SoLoader.class) {
            externalSoMapping = externalSoMapping2;
        }
        init(context, 0);
    }

    private static boolean initEnableConfig(Context context) {
        if (externalSoMapping != null) {
            return true;
        }
        Bundle metaData = null;
        String packageName = null;
        try {
            packageName = context.getPackageName();
            metaData = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
        } catch (Exception e) {
            LogUtil.w(TAG, "Unexpected issue with package manager (" + packageName + ")", e);
        }
        return metaData == null || metaData.getBoolean("com.facebook.soloader.enabled", true);
    }

    private static void initSoSources(@Nullable Context context, int flags) throws IOException {
        if (sSoSources != null) {
            return;
        }
        sSoSourcesLock.writeLock().lock();
        try {
            if (sSoSources != null) {
                return;
            }
            sFlags = flags;
            ArrayList<SoSource> soSources = new ArrayList<>();
            boolean z = true;
            boolean isEnabledSystemLoadWrapper = (flags & 512) != 0;
            boolean isEnabledBaseApkSplitSource = (flags & 1024) != 0;
            if (isEnabledSystemLoadWrapper) {
                addSystemLoadWrapperSoSource(context, soSources);
            } else if (isEnabledBaseApkSplitSource) {
                addSystemLibSoSource(soSources);
                soSources.add(0, new DirectSplitSoSource(Constants.SENSITIVITY_BASE));
            } else {
                addSystemLibSoSource(soSources);
                if (context != null) {
                    if ((flags & 1) != 0) {
                        addApplicationSoSource(soSources, getApplicationSoSourceFlags());
                        LogUtil.d(TAG, "Adding exo package source: lib-main");
                        soSources.add(0, new ExoSoSource(context, SO_STORE_NAME_MAIN));
                    } else {
                        if (SysUtil.isSupportedDirectLoad(context, sAppType)) {
                            addDirectApkSoSource(context, soSources);
                        }
                        addApplicationSoSource(soSources, getApplicationSoSourceFlags());
                        if ((flags & 4096) == 0) {
                            z = false;
                        }
                        addBackupSoSource(context, soSources, z);
                    }
                }
            }
            SoSource[] finalSoSources = (SoSource[]) soSources.toArray(new SoSource[soSources.size()]);
            int prepareFlags = makePrepareFlags();
            int i = finalSoSources.length;
            while (true) {
                int i2 = i - 1;
                if (i > 0) {
                    LogUtil.i(TAG, "Preparing SO source: " + finalSoSources[i2]);
                    if (SYSTRACE_LIBRARY_LOADING) {
                        Api18TraceUtils.beginTraceSection(TAG, "_", finalSoSources[i2].getClass().getSimpleName());
                    }
                    finalSoSources[i2].prepare(prepareFlags);
                    if (SYSTRACE_LIBRARY_LOADING) {
                        Api18TraceUtils.endSection();
                    }
                    i = i2;
                } else {
                    sSoSources = finalSoSources;
                    sSoSourcesVersion.getAndIncrement();
                    LogUtil.i(TAG, "init finish: " + sSoSources.length + " SO sources prepared");
                    return;
                }
            }
        } finally {
            sSoSourcesLock.writeLock().unlock();
        }
    }

    private static void initDummySoSource() {
        if (sSoSources != null) {
            return;
        }
        sSoSourcesLock.writeLock().lock();
        try {
            if (sSoSources != null) {
                return;
            }
            sSoSources = new SoSource[0];
        } finally {
            sSoSourcesLock.writeLock().unlock();
        }
    }

    private static int getApplicationSoSourceFlags() {
        switch (sAppType) {
            case 1:
                return 0;
            case 2:
            case 3:
                return 1;
            default:
                throw new RuntimeException("Unsupported app type, we should not reach here");
        }
    }

    private static void addDirectApkSoSource(Context context, ArrayList<SoSource> soSources) {
        DirectApkSoSource directApkSoSource = new DirectApkSoSource(context);
        LogUtil.d(TAG, "validating/adding directApk source: " + directApkSoSource.toString());
        if (directApkSoSource.isValid()) {
            soSources.add(0, directApkSoSource);
        }
    }

    private static void addApplicationSoSource(ArrayList<SoSource> soSources, int flags) {
        SoSource applicationSoSource = new ApplicationSoSource(sApplicationContext, flags);
        LogUtil.d(TAG, "Adding application source: " + applicationSoSource.toString());
        soSources.add(0, applicationSoSource);
    }

    private static void addBackupSoSource(Context context, ArrayList<SoSource> soSources, boolean implicitDependencies) throws IOException {
        if ((sFlags & 8) != 0) {
            return;
        }
        BackupSoSource backupSoSource = new BackupSoSource(context, SO_STORE_NAME_MAIN, !implicitDependencies);
        soSources.add(0, backupSoSource);
    }

    private static void addSystemLibSoSource(ArrayList<SoSource> soSources) {
        String systemLibPaths = SysUtil.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String LD_LIBRARY_PATH = System.getenv("LD_LIBRARY_PATH");
        if (LD_LIBRARY_PATH != null && !LD_LIBRARY_PATH.equals("")) {
            systemLibPaths = LD_LIBRARY_PATH + ":" + systemLibPaths;
        }
        Set<String> libPathSet = new HashSet<>(Arrays.asList(systemLibPaths.split(":")));
        for (String libPath : libPathSet) {
            LogUtil.d(TAG, "adding system library source: " + libPath);
            File systemSoDirectory = new File(libPath);
            soSources.add(new DirectorySoSource(systemSoDirectory, 2));
        }
    }

    private static void addSystemLoadWrapperSoSource(Context context, ArrayList<SoSource> soSources) {
        SystemLoadWrapperSoSource systemLoadWrapperSoSource = new SystemLoadWrapperSoSource();
        LogUtil.d(TAG, "adding systemLoadWrapper source: " + systemLoadWrapperSoSource);
        soSources.add(0, systemLoadWrapperSoSource);
    }

    private static int makePrepareFlags() {
        int prepareFlags = 0;
        sSoSourcesLock.writeLock().lock();
        try {
            if ((sFlags & 2) != 0) {
                prepareFlags = 0 | 1;
            }
            if ((sFlags & 256) != 0) {
                prepareFlags |= 4;
            }
            if ((sFlags & 128) == 0) {
                prepareFlags |= 8;
            }
            return prepareFlags;
        } finally {
            sSoSourcesLock.writeLock().unlock();
        }
    }

    private static int makeRecoveryFlags(int flags) {
        if ((flags & 2048) == 0) {
            return 0;
        }
        int recoveryFlags = 0 | 1;
        return recoveryFlags;
    }

    private static synchronized void initSoLoader(@Nullable Context context, @Nullable SoFileLoader soFileLoader, int flags) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                    LogUtil.w(TAG, "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                }
                sApplicationContext = applicationContext;
                sRecoveryStrategyFactory = new DefaultRecoveryStrategyFactory(applicationContext, makeRecoveryFlags(flags));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (soFileLoader != null || sSoFileLoader == null) {
            if (soFileLoader != null) {
                sSoFileLoader = soFileLoader;
            } else {
                sSoFileLoader = new InstrumentedSoFileLoader(new SoFileLoaderImpl());
            }
        }
    }

    private static int getAppType(@Nullable Context context) {
        int type;
        if (sAppType != 0) {
            return sAppType;
        }
        if (context == null) {
            LogUtil.d(TAG, "context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo appInfo = context.getApplicationInfo();
        if ((1 & appInfo.flags) == 0) {
            type = 1;
        } else {
            int type2 = appInfo.flags;
            if ((type2 & 128) != 0) {
                type = 3;
            } else {
                type = 2;
            }
        }
        LogUtil.d(TAG, "ApplicationInfo.flags is: " + appInfo.flags + " appType is: " + type);
        return type;
    }

    public static void setInTestMode() {
        TestOnlyUtils.setSoSources(new SoSource[]{new NoopSoSource()});
    }

    public static void deinitForTest() {
        TestOnlyUtils.setSoSources(null);
    }

    static class TestOnlyUtils {
        TestOnlyUtils() {
        }

        static void setSoSources(SoSource[] sources) {
            SoLoader.sSoSourcesLock.writeLock().lock();
            try {
                SoSource[] unused = SoLoader.sSoSources = sources;
                SoLoader.sSoSourcesVersion.getAndIncrement();
            } finally {
                SoLoader.sSoSourcesLock.writeLock().unlock();
            }
        }

        static void setSoFileLoader(SoFileLoader loader) {
            SoLoader.sSoFileLoader = loader;
        }

        static void resetStatus() {
            synchronized (SoLoader.class) {
                SoLoader.sLoadedLibraries.clear();
                SoLoader.sLoadedAndJniInvoked.clear();
                SoLoader.sLoadingLibraries.clear();
                SoLoader.sSoFileLoader = null;
                SoLoader.sApplicationContext = null;
                RecoveryStrategyFactory unused = SoLoader.sRecoveryStrategyFactory = null;
                ObserverHolder.resetObserversForTestsOnly();
            }
            setSoSources(null);
        }

        static void setContext(Context context) {
            SoLoader.sApplicationContext = context;
        }
    }

    public static void setSystemLoadLibraryWrapper(SystemLoadLibraryWrapper wrapper) {
        sSystemLoadLibraryWrapper = wrapper;
    }

    public static final class WrongAbiError extends UnsatisfiedLinkError {
        WrongAbiError(Throwable cause, String machine) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.getSupportedAbis()) + " error: " + machine);
            initCause(cause);
        }
    }

    @Nullable
    public static String getLibraryPath(String libName) throws IOException {
        String libPath = null;
        sSoSourcesLock.readLock().lock();
        try {
            if (sSoSources != null) {
                for (int i = 0; libPath == null && i < sSoSources.length; i++) {
                    SoSource currentSource = sSoSources[i];
                    libPath = currentSource.getLibraryPath(libName);
                }
            }
            return libPath;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static SoSource[] cloneSoSources() {
        sSoSourcesLock.readLock().lock();
        try {
            return sSoSources == null ? new SoSource[0] : (SoSource[]) sSoSources.clone();
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    @Nullable
    public static String[] getLibraryDependencies(String libName) throws IOException {
        String[] deps = null;
        sSoSourcesLock.readLock().lock();
        try {
            if (sSoSources != null) {
                for (int i = 0; deps == null && i < sSoSources.length; i++) {
                    SoSource currentSource = sSoSources[i];
                    deps = currentSource.getLibraryDependencies(libName);
                }
            }
            return deps;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    @Nullable
    public static File getSoFile(String shortName) {
        String mergedLibName;
        if (externalSoMapping != null) {
            mergedLibName = externalSoMapping.mapLibName(shortName);
        } else {
            mergedLibName = MergedSoMapping.mapLibName(shortName);
        }
        String soName = mergedLibName != null ? mergedLibName : shortName;
        String mappedName = System.mapLibraryName(soName);
        sSoSourcesLock.readLock().lock();
        try {
            if (sSoSources != null) {
                for (int i = 0; i < sSoSources.length; i++) {
                    SoSource currentSource = sSoSources[i];
                    try {
                        File soFile = currentSource.getSoFileByName(mappedName);
                        if (soFile != null) {
                            sSoSourcesLock.readLock().unlock();
                            return soFile;
                        }
                    } catch (IOException e) {
                    }
                }
            }
            sSoSourcesLock.readLock().unlock();
            return null;
        } catch (Throwable th) {
            sSoSourcesLock.readLock().unlock();
            throw th;
        }
    }

    public static boolean loadLibrary(String shortName) {
        return isEnabled ? loadLibrary(shortName, 0) : NativeLoader.loadLibrary(shortName);
    }

    public static boolean loadLibrary(String shortName, int loadFlags) throws UnsatisfiedLinkError {
        Boolean needsLoad = loadLibraryOnNonAndroid(shortName);
        if (needsLoad != null) {
            return needsLoad.booleanValue();
        }
        if (!isEnabled) {
            return NativeLoader.loadLibrary(shortName);
        }
        if ((sAppType == 2 || sAppType == 3) && sSystemLoadLibraryWrapper != null) {
            sSystemLoadLibraryWrapper.loadLibrary(shortName);
            return true;
        }
        return loadLibraryOnAndroid(shortName, loadFlags);
    }

    private static boolean loadLibraryOnAndroid(String shortName, int loadFlags) {
        String mergedLibName;
        if (externalSoMapping != null) {
            mergedLibName = externalSoMapping.mapLibName(shortName);
        } else {
            mergedLibName = MergedSoMapping.mapLibName(shortName);
        }
        String soName = mergedLibName != null ? mergedLibName : shortName;
        ObserverHolder.onLoadLibraryStart(shortName, mergedLibName, loadFlags);
        try {
            boolean wasLoaded = loadLibraryBySoName(System.mapLibraryName(soName), shortName, mergedLibName, loadFlags, null);
            ObserverHolder.onLoadLibraryEnd(null, wasLoaded);
            return wasLoaded;
        } catch (Throwable t) {
            try {
                throw t;
            } catch (Throwable t2) {
                ObserverHolder.onLoadLibraryEnd(t, false);
                throw t2;
            }
        }
    }

    @Nullable
    private static Boolean loadLibraryOnNonAndroid(String shortName) {
        Boolean boolValueOf;
        if (sSoSources == null) {
            sSoSourcesLock.readLock().lock();
            try {
                if (sSoSources == null) {
                    if ("http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                        assertInitialized();
                    } else {
                        synchronized (SoLoader.class) {
                            boolean needsLoad = !sLoadedLibraries.contains(shortName);
                            if (needsLoad) {
                                if (sSystemLoadLibraryWrapper != null) {
                                    sSystemLoadLibraryWrapper.loadLibrary(shortName);
                                } else {
                                    System.loadLibrary(shortName);
                                }
                            }
                            boolValueOf = Boolean.valueOf(needsLoad);
                        }
                        sSoSourcesLock.readLock().unlock();
                        return boolValueOf;
                    }
                }
                sSoSourcesLock.readLock().unlock();
                return null;
            } catch (Throwable th) {
                sSoSourcesLock.readLock().unlock();
                throw th;
            }
        }
        return null;
    }

    static void loadDependency(String soName, int loadFlags, StrictMode.ThreadPolicy oldPolicy) {
        ObserverHolder.onLoadDependencyStart(soName, loadFlags);
        try {
            boolean wasLoaded = loadLibraryBySoNameImpl(soName, null, null, loadFlags | 1, oldPolicy);
            ObserverHolder.onLoadDependencyEnd(null, wasLoaded);
        } catch (Throwable t) {
            try {
                throw t;
            } catch (Throwable t2) {
                ObserverHolder.onLoadDependencyEnd(t, false);
                throw t2;
            }
        }
    }

    private static boolean loadLibraryBySoName(String soName, @Nullable String shortName, @Nullable String mergedLibName, int loadFlags, @Nullable StrictMode.ThreadPolicy oldPolicy) {
        RecoveryStrategy recovery = null;
        while (true) {
            try {
                return loadLibraryBySoNameImpl(soName, shortName, mergedLibName, loadFlags, oldPolicy);
            } catch (UnsatisfiedLinkError e) {
                recovery = recover(soName, e, recovery);
            }
        }
    }

    private static RecoveryStrategy recover(String soName, UnsatisfiedLinkError e, @Nullable RecoveryStrategy recovery) {
        LogUtil.w(TAG, "Running a recovery step for " + soName + " due to " + e.toString());
        sSoSourcesLock.writeLock().lock();
        try {
            if (recovery == null) {
                try {
                    try {
                        recovery = getRecoveryStrategy();
                        if (recovery == null) {
                            LogUtil.w(TAG, "No recovery strategy");
                            throw e;
                        }
                    } catch (NoBaseApkException noBaseApkException) {
                        LogUtil.e(TAG, "Base APK not found during recovery", noBaseApkException);
                        throw noBaseApkException;
                    }
                } catch (Exception recoveryException) {
                    LogUtil.e(TAG, "Got an exception during recovery, will throw the initial error instead", recoveryException);
                    throw e;
                }
            }
            if (recoverLocked(e, recovery)) {
                sSoSourcesVersion.getAndIncrement();
                sSoSourcesLock.writeLock().unlock();
                return recovery;
            }
            sSoSourcesLock.writeLock().unlock();
            LogUtil.w(TAG, "Failed to recover");
            throw e;
        } catch (Throwable th) {
            sSoSourcesLock.writeLock().unlock();
            throw th;
        }
    }

    private static boolean recoverLocked(UnsatisfiedLinkError e, RecoveryStrategy recovery) {
        ObserverHolder.onRecoveryStart(recovery);
        try {
            boolean zRecover = recovery.recover(e, sSoSources);
            ObserverHolder.onRecoveryEnd(null);
            return zRecover;
        } catch (Throwable t) {
            try {
                throw t;
            } catch (Throwable t2) {
                ObserverHolder.onRecoveryEnd(t);
                throw t2;
            }
        }
    }

    @Nullable
    private static synchronized RecoveryStrategy getRecoveryStrategy() {
        return sRecoveryStrategyFactory == null ? null : sRecoveryStrategyFactory.get();
    }

    static synchronized void setRecoveryStrategyFactory(RecoveryStrategyFactory factory) {
        sRecoveryStrategyFactory = factory;
    }

    private static boolean loadLibraryBySoNameImpl(String soName, @Nullable String shortName, @Nullable String mergedLibName, int loadFlags, @Nullable StrictMode.ThreadPolicy oldPolicy) {
        Object loadingLibLock;
        Object invokingJniLock;
        boolean wasAlreadyJniInvoked = false;
        if (!TextUtils.isEmpty(shortName) && sLoadedAndJniInvoked.contains(shortName)) {
            return false;
        }
        if (sLoadedLibraries.contains(soName) && mergedLibName == null) {
            return false;
        }
        boolean loaded = false;
        synchronized (SoLoader.class) {
            if (sLoadedLibraries.contains(soName)) {
                if (mergedLibName == null) {
                    return false;
                }
                loaded = true;
            }
            if (sLoadingLibraries.containsKey(soName)) {
                loadingLibLock = sLoadingLibraries.get(soName);
            } else {
                loadingLibLock = new Object();
                sLoadingLibraries.put(soName, loadingLibLock);
            }
            if (sInvokingJniForLibrary.containsKey(shortName)) {
                invokingJniLock = sInvokingJniForLibrary.get(shortName);
            } else {
                invokingJniLock = new Object();
                sInvokingJniForLibrary.put(shortName, invokingJniLock);
            }
            sSoSourcesLock.readLock().lock();
            try {
                synchronized (loadingLibLock) {
                    if (!loaded) {
                        if (sLoadedLibraries.contains(soName)) {
                            if (mergedLibName != null) {
                                loaded = true;
                            } else {
                                sSoSourcesLock.readLock().unlock();
                                return false;
                            }
                        }
                        if (!loaded) {
                            try {
                                LogUtil.d(TAG, "About to load: " + soName);
                                doLoadLibraryBySoName(soName, shortName, loadFlags, oldPolicy);
                                LogUtil.d(TAG, "Loaded: " + soName);
                                sLoadedLibraries.add(soName);
                            } catch (UnsatisfiedLinkError ex) {
                                String message = ex.getMessage();
                                if (message == null || !message.contains("unexpected e_machine:")) {
                                    throw ex;
                                }
                                String machine_msg = message.substring(message.lastIndexOf("unexpected e_machine:"));
                                throw new WrongAbiError(ex, machine_msg);
                            }
                        }
                    }
                    synchronized (invokingJniLock) {
                        if ((loadFlags & 16) == 0 && mergedLibName != null) {
                            if (!TextUtils.isEmpty(shortName) && sLoadedAndJniInvoked.contains(shortName)) {
                                wasAlreadyJniInvoked = true;
                            }
                            if (!wasAlreadyJniInvoked) {
                                if (SYSTRACE_LIBRARY_LOADING && externalSoMapping == null) {
                                    Api18TraceUtils.beginTraceSection("MergedSoMapping.invokeJniOnload[", shortName, "]");
                                }
                                try {
                                    try {
                                        LogUtil.d(TAG, "About to invoke JNI_OnLoad for merged library " + shortName + ", which was merged into " + soName);
                                        if (externalSoMapping != null) {
                                            externalSoMapping.invokeJniOnload(shortName);
                                        } else {
                                            MergedSoMapping.invokeJniOnload(shortName);
                                        }
                                        sLoadedAndJniInvoked.add(shortName);
                                        if (SYSTRACE_LIBRARY_LOADING && externalSoMapping == null) {
                                            Api18TraceUtils.endSection();
                                        }
                                    } catch (UnsatisfiedLinkError e) {
                                        throw new RuntimeException("Failed to call JNI_OnLoad from '" + shortName + "', which has been merged into '" + soName + "'.  See comment for details.", e);
                                    }
                                } catch (Throwable th) {
                                    if (SYSTRACE_LIBRARY_LOADING && externalSoMapping == null) {
                                        Api18TraceUtils.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                    }
                    sSoSourcesLock.readLock().unlock();
                    return !loaded;
                }
            } catch (Throwable th2) {
                sSoSourcesLock.readLock().unlock();
                throw th2;
            }
        }
    }

    public static File unpackLibraryAndDependencies(String shortName) throws UnsatisfiedLinkError {
        assertInitialized();
        try {
            return unpackLibraryBySoName(System.mapLibraryName(shortName));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private static void doLoadLibraryBySoName(String soName, @Nullable String shortName, int loadFlags, @Nullable StrictMode.ThreadPolicy oldPolicy) throws UnsatisfiedLinkError {
        sSoSourcesLock.readLock().lock();
        try {
            if (sSoSources == null) {
                LogUtil.e(TAG, "Could not load: " + soName + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + soName);
            }
            sSoSourcesLock.readLock().unlock();
            boolean restoreOldPolicy = false;
            if (oldPolicy == null) {
                oldPolicy = StrictMode.allowThreadDiskReads();
                restoreOldPolicy = true;
            }
            if (SYSTRACE_LIBRARY_LOADING) {
                if (shortName != null) {
                    Api18TraceUtils.beginTraceSection("SoLoader.loadLibrary[", shortName, "]");
                }
                Api18TraceUtils.beginTraceSection("SoLoader.loadLibrary[", soName, "]");
            }
            try {
                sSoSourcesLock.readLock().lock();
                try {
                    try {
                        for (SoSource source : sSoSources) {
                            if (loadLibraryFromSoSource(source, soName, loadFlags, oldPolicy)) {
                                sSoSourcesLock.readLock().unlock();
                                if (SYSTRACE_LIBRARY_LOADING) {
                                    if (shortName != null) {
                                        Api18TraceUtils.endSection();
                                    }
                                    Api18TraceUtils.endSection();
                                }
                                if (!restoreOldPolicy) {
                                    return;
                                }
                                StrictMode.setThreadPolicy(oldPolicy);
                                return;
                            }
                        }
                        throw SoLoaderDSONotFoundError.create(soName, sApplicationContext, sSoSources);
                    } catch (IOException err) {
                        SoLoaderULError error = new SoLoaderULError(soName, err.toString());
                        error.initCause(err);
                        throw error;
                    }
                } catch (Throwable th) {
                    sSoSourcesLock.readLock().unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                if (SYSTRACE_LIBRARY_LOADING) {
                    if (shortName != null) {
                        Api18TraceUtils.endSection();
                    }
                    Api18TraceUtils.endSection();
                }
                if (restoreOldPolicy) {
                    StrictMode.setThreadPolicy(oldPolicy);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            sSoSourcesLock.readLock().unlock();
            throw th3;
        }
    }

    private static boolean loadLibraryFromSoSource(SoSource source, String name, int loadFlags, StrictMode.ThreadPolicy oldPolicy) throws IOException {
        ObserverHolder.onSoSourceLoadLibraryStart(source);
        try {
            boolean z = source.loadLibrary(name, loadFlags, oldPolicy) != 0;
            ObserverHolder.onSoSourceLoadLibraryEnd(null);
            return z;
        } catch (Throwable t) {
            try {
                throw t;
            } catch (Throwable t2) {
                ObserverHolder.onSoSourceLoadLibraryEnd(t);
                throw t2;
            }
        }
    }

    static File unpackLibraryBySoName(String soName) throws IOException {
        sSoSourcesLock.readLock().lock();
        try {
            for (SoSource soSource : sSoSources) {
                File unpacked = soSource.unpackLibrary(soName);
                if (unpacked != null) {
                    return unpacked;
                }
            }
            throw new FileNotFoundException(soName);
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    private static void assertInitialized() {
        if (!isInitialized()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    public static boolean isInitialized() {
        if (sSoSources != null) {
            return true;
        }
        sSoSourcesLock.readLock().lock();
        try {
            return sSoSources != null;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static int getSoSourcesVersion() {
        return sSoSourcesVersion.get();
    }

    public static void prependSoSource(SoSource extraSoSource) throws IOException {
        sSoSourcesLock.writeLock().lock();
        try {
            assertInitialized();
            extraSoSource.prepare(makePrepareFlags());
            SoSource[] newSoSources = new SoSource[sSoSources.length + 1];
            newSoSources[0] = extraSoSource;
            System.arraycopy(sSoSources, 0, newSoSources, 1, sSoSources.length);
            sSoSources = newSoSources;
            sSoSourcesVersion.getAndIncrement();
            LogUtil.d(TAG, "Prepended to SO sources: " + extraSoSource);
        } finally {
            sSoSourcesLock.writeLock().unlock();
        }
    }

    public static String makeLdLibraryPath() {
        sSoSourcesLock.readLock().lock();
        try {
            assertInitialized();
            ArrayList<String> pathElements = new ArrayList<>();
            SoSource[] soSources = sSoSources;
            if (soSources != null) {
                for (SoSource soSource : soSources) {
                    soSource.addToLdLibraryPath(pathElements);
                }
            }
            String joinedPaths = TextUtils.join(":", pathElements);
            LogUtil.d(TAG, "makeLdLibraryPath final path: " + joinedPaths);
            return joinedPaths;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static boolean areSoSourcesAbisSupported() {
        sSoSourcesLock.readLock().lock();
        try {
            if (sSoSources == null) {
                return false;
            }
            String[] supportedAbis = SysUtil.getSupportedAbis();
            for (SoSource soSource : sSoSources) {
                String[] soSourceAbis = soSource.getSoSourceAbis();
                for (String soSourceAbi : soSourceAbis) {
                    boolean soSourceSupported = false;
                    for (int k = 0; k < supportedAbis.length && !soSourceSupported; k++) {
                        soSourceSupported = soSourceAbi.equals(supportedAbis[k]);
                    }
                    if (!soSourceSupported) {
                        LogUtil.e(TAG, "abi not supported: " + soSourceAbi);
                        return false;
                    }
                }
            }
            return true;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static boolean useDepsFile(Context context, boolean async, boolean extractToDisk) {
        return NativeDeps.useDepsFile(context, async, extractToDisk);
    }

    public static int getLoadedLibrariesCount() {
        return sLoadedLibraries.size();
    }
}
