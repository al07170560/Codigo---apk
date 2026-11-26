package com.facebook.fresco.vito.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PrefetchTarget.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/fresco/vito/core/PrefetchTarget;", "", "<init>", "(Ljava/lang/String;I)V", "MEMORY_DECODED", "MEMORY_ENCODED", "DISK", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PrefetchTarget {
    MEMORY_DECODED,
    MEMORY_ENCODED,
    DISK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<PrefetchTarget> getEntries() {
        return $ENTRIES;
    }
}
