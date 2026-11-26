package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Parcel;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Stack;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class SysUtil {
    private static final long APK_DEP_BLOCK_METADATA_LENGTH = 20;
    private static final byte APK_SIGNATURE_VERSION = 1;
    private static final String TAG = "SysUtil";

    public static int findAbiScore(String[] supportedAbis, String abi) {
        for (int i = 0; i < supportedAbis.length; i++) {
            if (supportedAbis[i] != null && abi.equals(supportedAbis[i])) {
                return i;
            }
        }
        return -1;
    }

    public static void deleteOrThrow(File file) throws IOException {
        File folder = file.getParentFile();
        if (folder != null && !folder.canWrite() && !folder.setWritable(true)) {
            LogUtil.e(TAG, "Enable write permission failed: " + folder);
        }
        if (!file.delete() && file.exists()) {
            throw new IOException("Could not delete file " + file);
        }
    }

    public static String[] getSupportedAbis() {
        return MarshmallowSysdeps.getSupportedAbis();
    }

    public static void fallocateIfSupported(FileDescriptor fd, long length) throws IOException {
        LollipopSysdeps.fallocateIfSupported(fd, length);
    }

    public static void dumbDelete(File file) throws IOException {
        Stack<File> filesStack = new Stack<>();
        filesStack.push(file);
        ArrayList<File> dirsToDelete = new ArrayList<>();
        while (!filesStack.isEmpty()) {
            File currentFile = filesStack.pop();
            if (!currentFile.isDirectory()) {
                deleteOrThrow(currentFile);
            } else {
                dirsToDelete.add(currentFile);
                File[] fileList = currentFile.listFiles();
                if (fileList != null) {
                    for (File entry : fileList) {
                        filesStack.push(entry);
                    }
                }
            }
        }
        for (int i = dirsToDelete.size() - 1; i >= 0; i--) {
            deleteOrThrow(dirsToDelete.get(i));
        }
    }

    private static final class LollipopSysdeps {
        private LollipopSysdeps() {
        }

        public static String[] getSupportedAbis() {
            String[] supportedAbis = Build.SUPPORTED_ABIS;
            TreeSet<String> allowedAbis = new TreeSet<>();
            try {
                if (is64Bit()) {
                    allowedAbis.add(MinElf.ISA.AARCH64);
                    allowedAbis.add(MinElf.ISA.X86_64);
                } else {
                    allowedAbis.add(MinElf.ISA.ARM);
                    allowedAbis.add(MinElf.ISA.X86);
                }
                ArrayList<String> compatibleSupportedAbis = new ArrayList<>();
                for (String abi : supportedAbis) {
                    if (allowedAbis.contains(abi)) {
                        compatibleSupportedAbis.add(abi);
                    }
                }
                String[] finalAbis = new String[compatibleSupportedAbis.size()];
                return (String[]) compatibleSupportedAbis.toArray(finalAbis);
            } catch (ErrnoException e) {
                LogUtil.e(SysUtil.TAG, String.format("Could not read /proc/self/exe. Falling back to default ABI list: %s. errno: %d Err msg: %s", Arrays.toString(supportedAbis), Integer.valueOf(e.errno), e.getMessage()));
                return Build.SUPPORTED_ABIS;
            }
        }

        public static void fallocateIfSupported(FileDescriptor fd, long length) throws IOException {
            try {
                Os.posix_fallocate(fd, 0L, length);
            } catch (ErrnoException ex) {
                if (ex.errno != OsConstants.EOPNOTSUPP && ex.errno != OsConstants.ENOSYS && ex.errno != OsConstants.EINVAL) {
                    throw new IOException(ex.toString(), ex);
                }
            }
        }

        public static boolean is64Bit() throws ErrnoException {
            return Os.readlink("/proc/self/exe").contains("64");
        }
    }

    private static final class MarshmallowSysdeps {
        private MarshmallowSysdeps() {
        }

        public static String[] getSupportedAbis() {
            String[] supportedAbis = Build.SUPPORTED_ABIS;
            TreeSet<String> allowedAbis = new TreeSet<>();
            if (is64Bit()) {
                allowedAbis.add(MinElf.ISA.AARCH64);
                allowedAbis.add(MinElf.ISA.X86_64);
            } else {
                allowedAbis.add(MinElf.ISA.ARM);
                allowedAbis.add(MinElf.ISA.X86);
            }
            ArrayList<String> compatibleSupportedAbis = new ArrayList<>();
            for (String abi : supportedAbis) {
                if (allowedAbis.contains(abi)) {
                    compatibleSupportedAbis.add(abi);
                }
            }
            String[] finalAbis = new String[compatibleSupportedAbis.size()];
            return (String[]) compatibleSupportedAbis.toArray(finalAbis);
        }

        public static boolean is64Bit() {
            return Process.is64Bit();
        }

        public static boolean isSupportedDirectLoad(@Nullable Context context, int appType) {
            if (appType == 2) {
                return true;
            }
            return isDisabledExtractNativeLibs(context);
        }

        public static boolean isDisabledExtractNativeLibs(@Nullable Context context) {
            return context != null && (context.getApplicationInfo().flags & 268435456) == 0;
        }

        private static boolean isApkUncompressedDso(Context context) throws IOException {
            File apkFile = new File(context.getApplicationInfo().sourceDir);
            ZipFile mZipFile = new ZipFile(apkFile);
            try {
                Enumeration<? extends ZipEntry> entries = mZipFile.entries();
                while (true) {
                    if (entries.hasMoreElements()) {
                        ZipEntry entry = entries.nextElement();
                        if (entry != null && entry.getName().endsWith(".so") && entry.getName().contains("/lib") && !entry.getName().startsWith("assets/")) {
                            boolean z = entry.getMethod() == 0;
                            mZipFile.close();
                            return z;
                        }
                    } else {
                        mZipFile.close();
                        return false;
                    }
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
    }

    public static void mkdirOrThrow(File dir) throws IOException {
        if (!dir.mkdirs() && !dir.isDirectory()) {
            throw new IOException("cannot mkdir: " + dir);
        }
    }

    static int copyBytes(RandomAccessFile os, InputStream is, int byteLimit, byte[] buffer) throws IOException {
        int bytesCopied = 0;
        while (bytesCopied < byteLimit) {
            int nrRead = is.read(buffer, 0, Math.min(buffer.length, byteLimit - bytesCopied));
            if (nrRead == -1) {
                break;
            }
            os.write(buffer, 0, nrRead);
            bytesCopied += nrRead;
        }
        return bytesCopied;
    }

    public static void fsyncAll(File fileName) throws IOException {
        Stack<File> filesStack = new Stack<>();
        filesStack.push(fileName);
        while (!filesStack.isEmpty()) {
            File currentFile = filesStack.pop();
            if (currentFile.isDirectory()) {
                File[] fileList = currentFile.listFiles();
                if (fileList == null) {
                    throw new IOException("cannot list directory " + currentFile);
                }
                for (File entry : fileList) {
                    filesStack.push(entry);
                }
            } else if (currentFile.getPath().endsWith("_lock")) {
                continue;
            } else {
                try {
                    RandomAccessFile file = new RandomAccessFile(currentFile, "r");
                    try {
                        file.getFD().sync();
                        file.close();
                    } catch (Throwable th) {
                        try {
                            file.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    LogUtil.e(TAG, "Syncing failed for " + currentFile + ": " + e.getMessage());
                }
            }
        }
    }

    private static long getParcelPadSize(long len) {
        return ((4 - (len % 4)) % 4) + len;
    }

    public static long getApkDepBlockLength(File apkFile) throws IOException {
        long apkFileLen = getParcelPadSize(((long) (apkFile.getCanonicalFile().getPath().length() + 1)) * 2);
        return 20 + apkFileLen;
    }

    public static byte[] makeApkDepBlock(File apkFile, Context context) throws IOException {
        File apkFile2 = apkFile.getCanonicalFile();
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeByte(APK_SIGNATURE_VERSION);
            parcel.writeString(apkFile2.getPath());
            parcel.writeLong(apkFile2.lastModified());
            parcel.writeInt(getAppVersionCode(context));
            return parcel.marshall();
        } finally {
            parcel.recycle();
        }
    }

    public static int getAppVersionCode(Context context) {
        PackageManager pm = context.getPackageManager();
        if (pm != null) {
            try {
                PackageInfo pi = pm.getPackageInfo(context.getPackageName(), 0);
                return pi.versionCode;
            } catch (PackageManager.NameNotFoundException e) {
            } catch (RuntimeException e2) {
            }
        }
        return 0;
    }

    public static boolean is64Bit() {
        boolean is64bit = MarshmallowSysdeps.is64Bit();
        return is64bit;
    }

    public static boolean isSupportedDirectLoad(@Nullable Context context, int appType) {
        return MarshmallowSysdeps.isSupportedDirectLoad(context, appType);
    }

    public static boolean isDisabledExtractNativeLibs(Context context) {
        return MarshmallowSysdeps.isDisabledExtractNativeLibs(context);
    }

    @Nullable
    public static FileLocker getOrCreateLockOnDir(File soDirectory, File lockFileName) throws IOException {
        try {
            try {
                FileLocker fileLocker = getFileLocker(lockFileName);
                if (0 != 0 && !soDirectory.setWritable(false)) {
                    LogUtil.w(TAG, "error removing " + soDirectory.getCanonicalPath() + " write permission");
                }
                return fileLocker;
            } catch (FileNotFoundException e) {
                if (!soDirectory.setWritable(true)) {
                    throw e;
                }
                FileLocker fileLocker2 = getFileLocker(lockFileName);
                if (1 != 0 && !soDirectory.setWritable(false)) {
                    LogUtil.w(TAG, "error removing " + soDirectory.getCanonicalPath() + " write permission");
                }
                return fileLocker2;
            }
        } catch (Throwable th) {
            if (0 != 0 && !soDirectory.setWritable(false)) {
                LogUtil.w(TAG, "error removing " + soDirectory.getCanonicalPath() + " write permission");
            }
            throw th;
        }
    }

    public static FileLocker getFileLocker(File lockFileName) throws IOException {
        return FileLocker.lock(lockFileName);
    }

    public static String getBaseName(String fileName) {
        int index = fileName.lastIndexOf(46);
        if (index > 0) {
            return fileName.substring(0, index);
        }
        return fileName;
    }

    @Nullable
    public static String makeNonZipPath(@Nullable String localLdLibraryPath) {
        if (localLdLibraryPath == null) {
            return null;
        }
        String[] paths = localLdLibraryPath.split(":");
        ArrayList<String> pathsWithoutZip = new ArrayList<>(paths.length);
        for (String path : paths) {
            if (!path.contains("!")) {
                pathsWithoutZip.add(path);
            }
        }
        return TextUtils.join(":", pathsWithoutZip);
    }

    @Nullable
    public static String getClassLoaderLdLoadLibrary() {
        ClassLoader classLoader = SoLoader.class.getClassLoader();
        if (classLoader != null && !(classLoader instanceof BaseDexClassLoader)) {
            throw new IllegalStateException("ClassLoader " + classLoader.getClass().getName() + " should be of type BaseDexClassLoader");
        }
        try {
            BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) classLoader;
            Method getLdLibraryPathMethod = BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]);
            return (String) getLdLibraryPathMethod.invoke(baseDexClassLoader, new Object[0]);
        } catch (Exception e) {
            LogUtil.e(TAG, "Cannot call getLdLibraryPath", e);
            return null;
        }
    }

    @Nullable
    public static Method getNativeLoadRuntimeMethod() {
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Method method = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            LogUtil.w(TAG, "Cannot get nativeLoad method", e);
            return null;
        }
    }
}
