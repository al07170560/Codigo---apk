package com.facebook.soloader.recovery;

import com.facebook.soloader.BackupSoSource;
import com.facebook.soloader.LogUtil;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.SoSource;
import com.facebook.soloader.UnpackingSoSource;

/* JADX INFO: loaded from: classes.dex */
public class CheckOnDiskStateDataData implements RecoveryStrategy {
    @Override // com.facebook.soloader.recovery.RecoveryStrategy
    public boolean recover(UnsatisfiedLinkError error, SoSource[] soSources) {
        if (!(error instanceof SoLoaderULError)) {
            return false;
        }
        LogUtil.e(SoLoader.TAG, "Checking /data/data missing libraries.");
        boolean recovered = false;
        for (SoSource soSource : soSources) {
            if ((soSource instanceof UnpackingSoSource) && !(soSource instanceof BackupSoSource)) {
                UnpackingSoSource uss = (UnpackingSoSource) soSource;
                try {
                    UnpackingSoSource.Dso[] dsosFromArchive = uss.getDsosBaseApk();
                    for (UnpackingSoSource.Dso dso : dsosFromArchive) {
                        if (uss.getSoFileByName(dso.name) == null) {
                            LogUtil.e(SoLoader.TAG, "Missing " + dso.name + " from " + uss.getName() + ", will force prepare.");
                            uss.prepare(2);
                            recovered = true;
                            break;
                        }
                    }
                } catch (Exception e) {
                    LogUtil.e(SoLoader.TAG, "Encountered an exception while recovering from /data/data failure ", e);
                    return false;
                }
            }
        }
        if (recovered) {
            LogUtil.e(SoLoader.TAG, "Successfully recovered from /data/data disk failure.");
            return true;
        }
        LogUtil.e(SoLoader.TAG, "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }
}
