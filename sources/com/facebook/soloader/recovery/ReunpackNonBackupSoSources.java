package com.facebook.soloader.recovery;

import com.facebook.soloader.BackupSoSource;
import com.facebook.soloader.LogUtil;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.SoSource;
import com.facebook.soloader.UnpackingSoSource;

/* JADX INFO: loaded from: classes.dex */
public class ReunpackNonBackupSoSources implements RecoveryStrategy {
    @Override // com.facebook.soloader.recovery.RecoveryStrategy
    public boolean recover(UnsatisfiedLinkError error, SoSource[] soSources) {
        if (!(error instanceof SoLoaderULError) || (error instanceof SoLoaderDSONotFoundError)) {
            return false;
        }
        SoLoaderULError err = (SoLoaderULError) error;
        String soName = err.getSoName();
        LogUtil.e(SoLoader.TAG, "Reunpacking NonApk UnpackingSoSources due to " + error + (soName == null ? "" : ", retrying for specific library " + soName));
        for (SoSource soSource : soSources) {
            if (soSource instanceof UnpackingSoSource) {
                UnpackingSoSource uss = (UnpackingSoSource) soSource;
                if (uss instanceof BackupSoSource) {
                    continue;
                } else {
                    try {
                        LogUtil.e(SoLoader.TAG, "Runpacking " + uss.getName());
                        uss.prepare(2);
                    } catch (Exception e) {
                        LogUtil.e(SoLoader.TAG, "Encountered an exception while reunpacking " + uss.getName() + " for library " + soName + ": ", e);
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
