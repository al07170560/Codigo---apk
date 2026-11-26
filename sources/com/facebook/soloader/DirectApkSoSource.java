package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class DirectApkSoSource extends SoSource implements RecoverableSoSource {
    private final Set<String> mDirectApkLdPaths;
    private final Map<String, Set<String>> mLibsInApkCache = new HashMap();
    private final Map<String, Set<String>> mDepsCache = new HashMap();

    public DirectApkSoSource(Context context) {
        this.mDirectApkLdPaths = getDirectApkLdPaths(context);
    }

    public DirectApkSoSource(Set<String> directApkLdPaths) {
        this.mDirectApkLdPaths = directApkLdPaths;
    }

    @Override // com.facebook.soloader.SoSource
    public int loadLibrary(String soName, int loadFlags, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.sSoFileLoader == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        for (String directApkLdPath : this.mDirectApkLdPaths) {
            Set<String> libsInApk = this.mLibsInApkCache.get(directApkLdPath);
            if (TextUtils.isEmpty(directApkLdPath) || libsInApk == null || !libsInApk.contains(soName)) {
                LogUtil.v(SoLoader.TAG, soName + " not found on " + directApkLdPath);
            } else {
                loadDependencies(directApkLdPath, soName, loadFlags, threadPolicy);
                try {
                    String soPath = directApkLdPath + File.separator + soName;
                    loadFlags |= 4;
                    SoLoader.sSoFileLoader.load(soPath, loadFlags);
                    LogUtil.d(SoLoader.TAG, soName + " found on " + directApkLdPath);
                    return 1;
                } catch (UnsatisfiedLinkError e) {
                    LogUtil.w(SoLoader.TAG, soName + " not found on " + directApkLdPath + " flag: " + loadFlags, e);
                }
            }
        }
        return 0;
    }

    @Override // com.facebook.soloader.SoSource
    public File unpackLibrary(String soName) throws IOException {
        throw new UnsupportedOperationException("DirectAPKSoSource doesn't support unpackLibrary");
    }

    public boolean isValid() {
        return !this.mDirectApkLdPaths.isEmpty();
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public String getLibraryPath(String soName) throws IOException {
        for (String directApkLdPath : this.mDirectApkLdPaths) {
            Set<String> libsInApk = this.mLibsInApkCache.get(directApkLdPath);
            if (!TextUtils.isEmpty(directApkLdPath) && libsInApk != null && libsInApk.contains(soName)) {
                return directApkLdPath + File.separator + soName;
            }
        }
        return null;
    }

    static Set<String> getDirectApkLdPaths(Context context) {
        Set<String> directApkPathSet = new HashSet<>();
        String apkPath = context.getApplicationInfo().sourceDir;
        String fallbackApkLdPath = getFallbackApkLdPath(apkPath);
        if (fallbackApkLdPath != null) {
            directApkPathSet.add(fallbackApkLdPath);
        }
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String splitApkPath : context.getApplicationInfo().splitSourceDirs) {
                String fallbackSplitApkLdPath = getFallbackApkLdPath(splitApkPath);
                if (fallbackSplitApkLdPath != null) {
                    directApkPathSet.add(fallbackSplitApkLdPath);
                }
            }
        }
        return directApkPathSet;
    }

    @Nullable
    private static String getFallbackApkLdPath(String apkPath) {
        String[] supportedAbis = SysUtil.getSupportedAbis();
        if (apkPath == null || apkPath.isEmpty()) {
            LogUtil.w(SoLoader.TAG, "Cannot compute fallback path, apk path is " + (apkPath != null ? "empty" : "null"));
            return null;
        }
        if (supportedAbis == null || supportedAbis.length == 0) {
            LogUtil.w(SoLoader.TAG, "Cannot compute fallback path, supportedAbis is " + (supportedAbis != null ? "empty" : "null"));
            return null;
        }
        return apkPath + "!/lib/" + supportedAbis[0];
    }

    private void loadDependencies(String directApkLdPath, String soName, int loadFlags, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        Set<String> dependencies = getDepsFromCache(directApkLdPath, soName);
        if (dependencies == null) {
            buildLibDepsCache(directApkLdPath, soName);
            dependencies = getDepsFromCache(directApkLdPath, soName);
        }
        if (dependencies != null) {
            for (String dependency : dependencies) {
                SoLoader.loadDependency(dependency, loadFlags, threadPolicy);
            }
        }
    }

    @Override // com.facebook.soloader.SoSource
    protected void prepare(int flags) throws IOException {
        prepare();
    }

    private void prepare() throws IOException {
        int i;
        for (String directApkLdPath : this.mDirectApkLdPaths) {
            String subDir = null;
            if (!TextUtils.isEmpty(directApkLdPath) && (i = directApkLdPath.indexOf(33)) >= 0 && i + 2 < directApkLdPath.length()) {
                subDir = directApkLdPath.substring(i + 2);
            }
            if (!TextUtils.isEmpty(subDir)) {
                ZipFile mZipFile = new ZipFile(getApkPathFromLdPath(directApkLdPath));
                try {
                    Enumeration<? extends ZipEntry> entries = mZipFile.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry entry = entries.nextElement();
                        if (entry != null && entry.getMethod() == 0 && entry.getName().startsWith(subDir) && entry.getName().endsWith(".so")) {
                            String soName = entry.getName().substring(subDir.length() + 1);
                            appendLibsInApkCache(directApkLdPath, soName);
                        }
                    }
                    mZipFile.close();
                } catch (Throwable th) {
                    try {
                        mZipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
    }

    private void buildLibDepsCache(String directApkLdPath, String soName) throws IOException {
        String apkPath = getApkPathFromLdPath(directApkLdPath);
        ZipFile mZipFile = new ZipFile(apkPath);
        try {
            String path = getLibraryPathInApk(directApkLdPath, soName);
            ZipEntry entry = mZipFile.getEntry(path);
            if (entry == null) {
                LogUtil.e(SoLoader.TAG, path + " not found in " + apkPath);
                mZipFile.close();
            } else {
                buildLibDepsCacheImpl(directApkLdPath, mZipFile, entry, soName);
                mZipFile.close();
            }
        } catch (Throwable th) {
            try {
                mZipFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void buildLibDepsCacheImpl(String directApkLdPath, ZipFile mZipFile, ZipEntry entry, String soName) throws IOException {
        ElfByteChannel bc = new ElfZipFileChannel(mZipFile, entry);
        try {
            for (String dependency : NativeDeps.getDependencies(soName, bc)) {
                if (!dependency.startsWith("/")) {
                    appendDepsCache(directApkLdPath, soName, dependency);
                }
            }
            bc.close();
        } catch (Throwable th) {
            try {
                bc.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.SoSource
    public String getName() {
        return "DirectApkSoSource";
    }

    @Override // com.facebook.soloader.SoSource
    public String toString() {
        return getName() + "[root = " + this.mDirectApkLdPaths.toString() + ']';
    }

    private void appendLibsInApkCache(String ldPath, String soName) {
        synchronized (this.mLibsInApkCache) {
            if (!this.mLibsInApkCache.containsKey(ldPath)) {
                this.mLibsInApkCache.put(ldPath, new HashSet());
            }
            this.mLibsInApkCache.get(ldPath).add(soName);
        }
    }

    private void appendDepsCache(String directApkLdPath, String soName, String depSoName) {
        synchronized (this.mDepsCache) {
            String soPath = directApkLdPath + soName;
            if (!this.mDepsCache.containsKey(soPath)) {
                this.mDepsCache.put(soPath, new HashSet());
            }
            this.mDepsCache.get(soPath).add(depSoName);
        }
    }

    @Nullable
    private Set<String> getDepsFromCache(String directApkLdPath, String soName) {
        Set<String> set;
        synchronized (this.mDepsCache) {
            String soPath = directApkLdPath + soName;
            set = this.mDepsCache.get(soPath);
        }
        return set;
    }

    private static String getApkPathFromLdPath(String ldPath) {
        return ldPath.substring(0, ldPath.indexOf(33));
    }

    private static String getLibraryPathInApk(String directApkLdPath, String soName) {
        int index = directApkLdPath.indexOf(33);
        return directApkLdPath.substring(index + 2) + File.separator + soName;
    }

    @Override // com.facebook.soloader.RecoverableSoSource
    public SoSource recover(Context context) {
        DirectApkSoSource recovered = new DirectApkSoSource(context);
        try {
            recovered.prepare();
            return recovered;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
