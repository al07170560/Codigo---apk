package com.swmansion.rnscreens.gamma.tabs.screen;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsScreenIconTinting.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "TINTED", "ORIGINAL", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TabsScreenIconTinting {
    DEFAULT,
    TINTED,
    ORIGINAL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<TabsScreenIconTinting> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: TabsScreenIconTinting.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting$Companion;", "", "<init>", "()V", "fromString", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;", "value", "", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TabsScreenIconTinting fromString(String value) {
            if (Intrinsics.areEqual(value, "tinted")) {
                return TabsScreenIconTinting.TINTED;
            }
            return Intrinsics.areEqual(value, "original") ? TabsScreenIconTinting.ORIGINAL : TabsScreenIconTinting.DEFAULT;
        }
    }
}
