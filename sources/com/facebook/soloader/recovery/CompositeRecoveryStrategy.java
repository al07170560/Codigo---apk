package com.facebook.soloader.recovery;

import com.facebook.soloader.SoSource;

/* JADX INFO: loaded from: classes.dex */
public class CompositeRecoveryStrategy implements RecoveryStrategy {
    private int mCurrentStrategy = 0;
    private final RecoveryStrategy[] mStrategies;

    public CompositeRecoveryStrategy(RecoveryStrategy... strategies) {
        this.mStrategies = strategies;
    }

    @Override // com.facebook.soloader.recovery.RecoveryStrategy
    public boolean recover(UnsatisfiedLinkError e, SoSource[] soSources) {
        while (this.mCurrentStrategy < this.mStrategies.length) {
            RecoveryStrategy[] recoveryStrategyArr = this.mStrategies;
            int i = this.mCurrentStrategy;
            this.mCurrentStrategy = i + 1;
            RecoveryStrategy currentStrategy = recoveryStrategyArr[i];
            if (currentStrategy.recover(e, soSources)) {
                return true;
            }
        }
        return false;
    }
}
