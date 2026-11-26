package com.facebook.soloader.recovery;

import com.facebook.soloader.ApplicationSoSource;
import com.facebook.soloader.AsyncInitSoSource;
import com.facebook.soloader.LogUtil;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.SoSource;

/* JADX INFO: loaded from: classes.dex */
public class WaitForAsyncInit implements RecoveryStrategy {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.soloader.recovery.RecoveryStrategy
    public boolean recover(UnsatisfiedLinkError e, SoSource[] soSourceArr) {
        for (ApplicationSoSource applicationSoSource : soSourceArr) {
            if (applicationSoSource instanceof AsyncInitSoSource) {
                AsyncInitSoSource source = (AsyncInitSoSource) applicationSoSource;
                LogUtil.e(SoLoader.TAG, "Waiting on SoSource " + applicationSoSource.getName());
                source.waitUntilInitCompleted();
            }
        }
        return true;
    }
}
