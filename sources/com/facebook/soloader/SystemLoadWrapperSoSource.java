package com.facebook.soloader;

import android.os.StrictMode;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class SystemLoadWrapperSoSource extends SoSource {
    @Override // com.facebook.soloader.SoSource
    public int loadLibrary(String soName, int loadFlags, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        try {
            System.loadLibrary(soName.substring("lib".length(), soName.length() - ".so".length()));
            return 1;
        } catch (Exception e) {
            LogUtil.e(SoLoader.TAG, "Error loading library: " + soName, e);
            return 0;
        }
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public File unpackLibrary(String soName) throws IOException {
        return null;
    }

    @Override // com.facebook.soloader.SoSource
    @Nullable
    public String getLibraryPath(String soName) throws IOException {
        String ldPaths = SysUtil.getClassLoaderLdLoadLibrary();
        if (TextUtils.isEmpty(ldPaths)) {
            return null;
        }
        for (String ldPath : ldPaths.split(":")) {
            if (SysUtil.isDisabledExtractNativeLibs(SoLoader.sApplicationContext) && ldPath.contains(".apk!")) {
                return ldPath + File.separator + soName;
            }
            File file = new File(ldPath, soName);
            if (file.exists()) {
                return file.getCanonicalPath();
            }
        }
        return null;
    }

    @Override // com.facebook.soloader.SoSource
    public String getName() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // com.facebook.soloader.SoSource
    public String toString() {
        return getName() + "[" + SysUtil.getClassLoaderLdLoadLibrary() + "]";
    }
}
