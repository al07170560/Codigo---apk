package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class DirectorySoSource extends SoSource {
    public static final int ON_LD_LIBRARY_PATH = 2;
    public static final int RESOLVE_DEPENDENCIES = 1;
    protected final List<String> denyList;
    protected int flags;
    protected final File soDirectory;

    public DirectorySoSource(File soDirectory, int flags) {
        this(soDirectory, flags, new String[0]);
    }

    public void setExplicitDependencyResolution() {
        this.flags |= 1;
    }

    public DirectorySoSource(File soDirectory, int flags, String[] denyList) {
        this.soDirectory = soDirectory;
        this.flags = flags;
        this.denyList = Arrays.asList(denyList);
    }

    @Override // com.facebook.soloader.SoSource
    public int loadLibrary(String soName, int loadFlags, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        return loadLibraryFrom(soName, loadFlags, this.soDirectory, threadPolicy);
    }

    protected int loadLibraryFrom(String soName, int loadFlags, File libDir, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.sSoFileLoader == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        if (this.denyList.contains(soName)) {
            LogUtil.d(SoLoader.TAG, soName + " is on the denyList, skip loading from " + libDir.getCanonicalPath());
            return 0;
        }
        File soFile = getSoFileByName(soName);
        if (soFile == null) {
            LogUtil.v(SoLoader.TAG, soName + " file not found on " + libDir.getCanonicalPath());
            return 0;
        }
        String soFileCanonicalPath = soFile.getCanonicalPath();
        LogUtil.d(SoLoader.TAG, soName + " file found at " + soFileCanonicalPath);
        if ((loadFlags & 1) != 0 && (this.flags & 2) != 0) {
            LogUtil.d(SoLoader.TAG, soName + " loaded implicitly");
            return 2;
        }
        boolean shouldLoadDependencies = (this.flags & 1) != 0;
        if (shouldLoadDependencies) {
            ElfByteChannel bc = new ElfFileChannel(soFile);
            try {
                NativeDeps.loadDependencies(soName, bc, loadFlags, threadPolicy);
                bc.close();
            } catch (Throwable th) {
                try {
                    bc.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            LogUtil.d(SoLoader.TAG, "Not resolving dependencies for " + soName);
        }
        try {
            SoLoader.sSoFileLoader.load(soFileCanonicalPath, loadFlags);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            throw SoLoaderULErrorFactory.create(soName, e);
        }
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public File getSoFileByName(String soName) throws IOException {
        File soFile = new File(this.soDirectory, soName);
        if (soFile.exists()) {
            return soFile;
        }
        return null;
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public String getLibraryPath(String soName) throws IOException {
        File soFile = getSoFileByName(soName);
        if (soFile == null) {
            return null;
        }
        return soFile.getCanonicalPath();
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public String[] getLibraryDependencies(String soName) throws IOException {
        File soFile = getSoFileByName(soName);
        if (soFile == null) {
            return null;
        }
        ElfFileChannel bc = new ElfFileChannel(soFile);
        try {
            String[] dependencies = NativeDeps.getDependencies(soName, bc);
            bc.close();
            return dependencies;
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
    @Nullable
    public File unpackLibrary(String soName) throws IOException {
        return getSoFileByName(soName);
    }

    @Override // com.facebook.soloader.SoSource
    public void addToLdLibraryPath(Collection<String> paths) {
        try {
            paths.add(this.soDirectory.getCanonicalPath());
        } catch (IOException ex) {
            LogUtil.e(SoLoader.TAG, "Failed to get canonical path for " + this.soDirectory.getName() + " due to " + ex.toString() + ", falling to the absolute one");
            paths.add(this.soDirectory.getAbsolutePath());
        }
    }

    @Override // com.facebook.soloader.SoSource
    public String getName() {
        return "DirectorySoSource";
    }

    @Override // com.facebook.soloader.SoSource
    public String toString() {
        String path;
        try {
            path = String.valueOf(this.soDirectory.getCanonicalPath());
        } catch (IOException e) {
            path = this.soDirectory.getName();
        }
        return getName() + "[root = " + path + " flags = " + this.flags + ']';
    }
}
