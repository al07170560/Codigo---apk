package com.facebook.soloader.recovery;

import android.content.Context;
import com.facebook.soloader.BackupSoSource;
import com.facebook.soloader.DirectorySoSource;
import com.facebook.soloader.LogUtil;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.SoSource;
import com.facebook.soloader.UnpackingSoSource;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CheckOnDiskStateDataApp implements RecoveryStrategy {
    private final Context mContext;

    public CheckOnDiskStateDataApp(Context context) {
        this.mContext = context;
    }

    @Override // com.facebook.soloader.recovery.RecoveryStrategy
    public boolean recover(UnsatisfiedLinkError error, SoSource[] soSources) {
        if (!(error instanceof SoLoaderULError)) {
            return false;
        }
        LogUtil.e(SoLoader.TAG, "Checking /data/app missing libraries.");
        File nativeLibStandardDir = new File(this.mContext.getApplicationInfo().nativeLibraryDir);
        if (!nativeLibStandardDir.exists()) {
            LogUtil.e(SoLoader.TAG, "Native library directory " + nativeLibStandardDir + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList<String> missingLibs = new ArrayList<>();
        for (SoSource soSource : soSources) {
            if (soSource instanceof BackupSoSource) {
                BackupSoSource uss = (BackupSoSource) soSource;
                try {
                    UnpackingSoSource.Dso[] dsosFromArchive = uss.getDsosBaseApk();
                    for (UnpackingSoSource.Dso dso : dsosFromArchive) {
                        File soFile = new File(nativeLibStandardDir, dso.name);
                        if (!soFile.exists()) {
                            missingLibs.add(dso.name);
                        }
                    }
                    if (missingLibs.isEmpty()) {
                        LogUtil.e(SoLoader.TAG, "No libraries missing from " + nativeLibStandardDir);
                        return false;
                    }
                    LogUtil.e(SoLoader.TAG, "Missing libraries from " + nativeLibStandardDir + ": " + missingLibs.toString() + ", will run prepare on tbe backup so source");
                    uss.prepare(0);
                    break;
                } catch (Exception e) {
                    LogUtil.e(SoLoader.TAG, "Encountered an exception while recovering from /data/app failure ", e);
                    return false;
                }
            }
        }
        for (SoSource soSource2 : soSources) {
            if ((soSource2 instanceof DirectorySoSource) && !(soSource2 instanceof BackupSoSource)) {
                DirectorySoSource directorySoSource = (DirectorySoSource) soSource2;
                directorySoSource.setExplicitDependencyResolution();
            }
        }
        LogUtil.e(SoLoader.TAG, "Successfully recovered from /data/app disk failure.");
        return true;
    }
}
