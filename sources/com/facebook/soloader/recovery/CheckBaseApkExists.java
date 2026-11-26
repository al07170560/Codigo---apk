package com.facebook.soloader.recovery;

import android.content.Context;
import com.facebook.soloader.LogUtil;
import com.facebook.soloader.NoBaseApkException;
import com.facebook.soloader.SoSource;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class CheckBaseApkExists implements RecoveryStrategy {
    private static final String TAG = "soloader.recovery.CheckBaseApkExists";
    private final BaseApkPathHistory mBaseApkPathHistory;
    private final Context mContext;

    public CheckBaseApkExists(Context context, BaseApkPathHistory pathHistory) {
        this.mContext = context;
        this.mBaseApkPathHistory = pathHistory;
    }

    @Override // com.facebook.soloader.recovery.RecoveryStrategy
    public boolean recover(UnsatisfiedLinkError error, SoSource[] soSources) {
        String baseApkPath = this.mContext.getApplicationInfo().sourceDir;
        if (!new File(baseApkPath).exists()) {
            StringBuilder sb = new StringBuilder("Base apk does not exist: ").append(baseApkPath).append(". ");
            this.mBaseApkPathHistory.report(sb);
            throw new NoBaseApkException(sb.toString(), error);
        }
        LogUtil.w(TAG, "Base apk exists: " + baseApkPath);
        return false;
    }
}
