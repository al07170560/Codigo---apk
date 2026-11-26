package com.facebook.common.memory;

/* JADX INFO: loaded from: classes.dex */
public enum MemoryTrimType {
    OnCloseToDalvikHeapLimit(0.5d),
    OnSystemMemoryCriticallyLowWhileAppInForeground(1.0d),
    OnSystemLowMemoryWhileAppInForeground(0.5d),
    OnSystemLowMemoryWhileAppInBackgroundLowSeverity(1.0d),
    OnSystemModerateMemory(0.5d),
    OnAppBackgrounded(1.0d),
    OnJavaMemoryRed(1.0d),
    OnJavaMemoryYellow(0.5d),
    OnSystemMemoryRed(1.0d),
    OnSystemMemoryYellow(0.5d),
    OnAddressSpaceMemoryRed(1.0d),
    OnSystemUiHidden(1.0d);

    private double mSuggestedTrimRatio;

    MemoryTrimType(double suggestedTrimRatio) {
        this.mSuggestedTrimRatio = suggestedTrimRatio;
    }

    public double getSuggestedTrimRatio() {
        return this.mSuggestedTrimRatio;
    }

    public static MemoryTrimType fromInt(int type) {
        for (MemoryTrimType trimType : values()) {
            if (trimType.ordinal() == type) {
                return trimType;
            }
        }
        throw new IllegalArgumentException("Unknown type: " + type);
    }
}
