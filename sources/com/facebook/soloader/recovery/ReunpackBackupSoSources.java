package com.facebook.soloader.recovery;

import com.facebook.soloader.BackupSoSource;
import com.facebook.soloader.DirectorySoSource;
import com.facebook.soloader.LogUtil;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.SoSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReunpackBackupSoSources implements RecoveryStrategy {
    private int mRecoveryFlags;

    public ReunpackBackupSoSources() {
        this(0);
    }

    public ReunpackBackupSoSources(int recoveryFlags) {
        this.mRecoveryFlags = recoveryFlags;
    }

    @Override // com.facebook.soloader.recovery.RecoveryStrategy
    public boolean recover(UnsatisfiedLinkError error, SoSource[] soSources) {
        if (!(error instanceof SoLoaderULError)) {
            return false;
        }
        SoLoaderULError err = (SoLoaderULError) error;
        String soName = err.getSoName();
        String message = err.getMessage();
        if (soName == null) {
            LogUtil.e(SoLoader.TAG, "No so name provided in ULE, cannot recover");
            return false;
        }
        if (err instanceof SoLoaderDSONotFoundError) {
            if ((this.mRecoveryFlags & 1) == 0) {
                return false;
            }
            logRecovery(err, soName);
            return recoverDSONotFoundError(soSources, soName, 0);
        }
        if (message == null || !(message.contains("/app/") || message.contains("/mnt/"))) {
            return false;
        }
        logRecovery(err, soName);
        return lazyPrepareBackupSoSource(soSources, soName);
    }

    private boolean recoverDSONotFoundError(SoSource[] soSources, String soName, int prepareFlags) {
        try {
            for (SoSource soSource : soSources) {
                if (soSource instanceof BackupSoSource) {
                    BackupSoSource uss = (BackupSoSource) soSource;
                    if (uss.peekAndPrepareSoSource(soName, prepareFlags)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (IOException ioException) {
            LogUtil.e(SoLoader.TAG, "Failed to run recovery for backup so source due to: " + ioException);
            return false;
        }
    }

    private boolean lazyPrepareBackupSoSource(SoSource[] soSources, String soName) {
        boolean recovered = false;
        for (SoSource soSource : soSources) {
            if (soSource instanceof BackupSoSource) {
                BackupSoSource backupSoSource = (BackupSoSource) soSource;
                try {
                    LogUtil.e(SoLoader.TAG, "Preparing BackupSoSource for the first time " + backupSoSource.getName());
                    backupSoSource.prepare(0);
                    recovered = true;
                    break;
                } catch (Exception e) {
                    LogUtil.e(SoLoader.TAG, "Encountered an exception while reunpacking BackupSoSource " + backupSoSource.getName() + " for library " + soName + ": ", e);
                    return false;
                }
            }
        }
        if (!recovered) {
            return false;
        }
        for (SoSource soSource2 : soSources) {
            if ((soSource2 instanceof DirectorySoSource) && !(soSource2 instanceof BackupSoSource)) {
                DirectorySoSource directorySoSource = (DirectorySoSource) soSource2;
                directorySoSource.setExplicitDependencyResolution();
            }
        }
        return true;
    }

    private void logRecovery(Error error, String soName) {
        LogUtil.e(SoLoader.TAG, "Reunpacking BackupSoSources due to " + error + ", retrying for specific library " + soName);
    }
}
