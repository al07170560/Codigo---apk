package com.facebook.soloader;

import android.os.StrictMode;
import com.facebook.hermes.intl.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class DirectSplitSoSource extends SoSource {
    protected final String mSplitName;

    @Nullable
    protected Manifest mManifest = null;

    @Nullable
    protected Set<String> mLibs = null;

    public DirectSplitSoSource(String splitName) {
        this.mSplitName = splitName;
    }

    Manifest getManifest() {
        if (this.mManifest == null) {
            throw new IllegalStateException("prepare not called");
        }
        return this.mManifest;
    }

    @Override // com.facebook.soloader.SoSource
    protected void prepare(int flags) throws IOException {
        InputStream is = SoLoader.sApplicationContext.getAssets().open(this.mSplitName + ".soloader-manifest");
        try {
            this.mManifest = Manifest.read(is);
            if (is != null) {
                is.close();
            }
            this.mLibs = new HashSet(this.mManifest.libs);
        } catch (Throwable th) {
            if (is != null) {
                try {
                    is.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.SoSource
    public int loadLibrary(String soName, int loadFlags, StrictMode.ThreadPolicy threadPolicy) {
        if (this.mLibs == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (this.mLibs.contains(soName)) {
            return loadLibraryImpl(soName, loadFlags);
        }
        return 0;
    }

    protected int loadLibraryImpl(String soName, int loadFlags) {
        String path = getLibraryPath(soName);
        if (path == null) {
            throw new NullPointerException();
        }
        System.load(path);
        return 1;
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public File unpackLibrary(String soName) {
        return getSoFileByName(soName);
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    protected File getSoFileByName(String soName) {
        String path = getLibraryPath(soName);
        if (path == null) {
            return null;
        }
        return new File(path);
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public String getLibraryPath(String soName) {
        if (this.mLibs == null || this.mManifest == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (this.mLibs.contains(soName)) {
            return getSplitPath(this.mSplitName) + "!/lib/" + this.mManifest.arch + "/" + soName;
        }
        return null;
    }

    static String getSplitPath(String splitName) {
        if (Constants.SENSITIVITY_BASE.equals(splitName)) {
            return SoLoader.sApplicationContext.getApplicationInfo().sourceDir;
        }
        String[] splits = SoLoader.sApplicationContext.getApplicationInfo().splitSourceDirs;
        if (splits == null) {
            throw new IllegalStateException("No splits avaiable");
        }
        String fileName = "split_" + splitName + ".apk";
        for (String split : splits) {
            if (split.endsWith(fileName)) {
                return split;
            }
        }
        throw new IllegalStateException("Could not find " + splitName + " split");
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public String[] getLibraryDependencies(String soName) {
        if (this.mLibs == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (this.mLibs.contains(soName)) {
            return new String[0];
        }
        return null;
    }

    @Override // com.facebook.soloader.SoSource
    public String[] getSoSourceAbis() {
        if (this.mManifest == null) {
            throw new IllegalStateException("prepare not called");
        }
        return new String[]{this.mManifest.arch};
    }

    @Override // com.facebook.soloader.SoSource
    public String getName() {
        return "DirectSplitSoSource";
    }
}
