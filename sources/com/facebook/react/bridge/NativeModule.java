package com.facebook.react.bridge;

import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public interface NativeModule {
    @Nonnull
    String getName();

    void initialize();

    void invalidate();

    @Deprecated
    default boolean canOverrideExistingModule() {
        return false;
    }

    @Deprecated(forRemoval = true, since = "Use invalidate method instead")
    default void onCatalystInstanceDestroy() {
    }
}
