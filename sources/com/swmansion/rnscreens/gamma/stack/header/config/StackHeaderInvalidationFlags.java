package com.swmansion.rnscreens.gamma.stack.header.config;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: StackHeaderInvalidationFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u001a\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0005J\u0010\u0010\u001f\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0013\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015\u0088\u0001\u0002¨\u0006$"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderInvalidationFlags;", "", "raw", "", "constructor-impl", "(I)I", "getRaw", "()I", "or", "other", "or-7cgdpso", "(II)I", "containsAny", "", "flags", "containsAny-gLpVZxs", "(II)Z", "clearing", "clearing-7cgdpso", "isNotEmpty", "isNotEmpty-impl", "(I)Z", "isEmpty", "isEmpty-impl", "needsRebuild", "getNeedsRebuild-impl", "equals", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class StackHeaderInvalidationFlags {
    private final int raw;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int NONE = m411constructorimpl(0);
    private static final int STRUCTURE = m411constructorimpl(1);
    private static final int SUBVIEWS = m411constructorimpl(2);
    private static final int TITLE = m411constructorimpl(4);
    private static final int BACK_BUTTON = m411constructorimpl(8);
    private static final int SCROLL_FLAGS = m411constructorimpl(16);
    private static final int TOOLBAR_MENU = m411constructorimpl(32);
    private static final int APPEARANCE = m419or7cgdpso(TITLE, BACK_BUTTON);
    private static final int ALL = m419or7cgdpso(m419or7cgdpso(m419or7cgdpso(m419or7cgdpso(STRUCTURE, SUBVIEWS), APPEARANCE), SCROLL_FLAGS), TOOLBAR_MENU);

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ StackHeaderInvalidationFlags m409boximpl(int i) {
        return new StackHeaderInvalidationFlags(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m411constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m413equalsimpl(int i, Object obj) {
        return (obj instanceof StackHeaderInvalidationFlags) && i == ((StackHeaderInvalidationFlags) obj).m421unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m414equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m416hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m420toStringimpl(int i) {
        return "StackHeaderInvalidationFlags(raw=" + i + ")";
    }

    public boolean equals(Object obj) {
        return m413equalsimpl(this.raw, obj);
    }

    public int hashCode() {
        return m416hashCodeimpl(this.raw);
    }

    public String toString() {
        return m420toStringimpl(this.raw);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m421unboximpl() {
        return this.raw;
    }

    private /* synthetic */ StackHeaderInvalidationFlags(int raw) {
        this.raw = raw;
    }

    public final int getRaw() {
        return this.raw;
    }

    /* JADX INFO: compiled from: StackHeaderInvalidationFlags.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderInvalidationFlags$Companion;", "", "<init>", "()V", "NONE", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderInvalidationFlags;", "getNONE-2a6ZA60", "()I", "I", "STRUCTURE", "getSTRUCTURE-2a6ZA60", "SUBVIEWS", "getSUBVIEWS-2a6ZA60", "TITLE", "getTITLE-2a6ZA60", "BACK_BUTTON", "getBACK_BUTTON-2a6ZA60", "SCROLL_FLAGS", "getSCROLL_FLAGS-2a6ZA60", "TOOLBAR_MENU", "getTOOLBAR_MENU-2a6ZA60", "APPEARANCE", "getAPPEARANCE-2a6ZA60", Rule.ALL, "getALL-2a6ZA60", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getNONE-2a6ZA60, reason: not valid java name */
        public final int m425getNONE2a6ZA60() {
            return StackHeaderInvalidationFlags.NONE;
        }

        /* JADX INFO: renamed from: getSTRUCTURE-2a6ZA60, reason: not valid java name */
        public final int m427getSTRUCTURE2a6ZA60() {
            return StackHeaderInvalidationFlags.STRUCTURE;
        }

        /* JADX INFO: renamed from: getSUBVIEWS-2a6ZA60, reason: not valid java name */
        public final int m428getSUBVIEWS2a6ZA60() {
            return StackHeaderInvalidationFlags.SUBVIEWS;
        }

        /* JADX INFO: renamed from: getTITLE-2a6ZA60, reason: not valid java name */
        public final int m429getTITLE2a6ZA60() {
            return StackHeaderInvalidationFlags.TITLE;
        }

        /* JADX INFO: renamed from: getBACK_BUTTON-2a6ZA60, reason: not valid java name */
        public final int m424getBACK_BUTTON2a6ZA60() {
            return StackHeaderInvalidationFlags.BACK_BUTTON;
        }

        /* JADX INFO: renamed from: getSCROLL_FLAGS-2a6ZA60, reason: not valid java name */
        public final int m426getSCROLL_FLAGS2a6ZA60() {
            return StackHeaderInvalidationFlags.SCROLL_FLAGS;
        }

        /* JADX INFO: renamed from: getTOOLBAR_MENU-2a6ZA60, reason: not valid java name */
        public final int m430getTOOLBAR_MENU2a6ZA60() {
            return StackHeaderInvalidationFlags.TOOLBAR_MENU;
        }

        /* JADX INFO: renamed from: getAPPEARANCE-2a6ZA60, reason: not valid java name */
        public final int m423getAPPEARANCE2a6ZA60() {
            return StackHeaderInvalidationFlags.APPEARANCE;
        }

        /* JADX INFO: renamed from: getALL-2a6ZA60, reason: not valid java name */
        public final int m422getALL2a6ZA60() {
            return StackHeaderInvalidationFlags.ALL;
        }
    }

    /* JADX INFO: renamed from: or-7cgdpso, reason: not valid java name */
    public static final int m419or7cgdpso(int arg0, int other) {
        return m411constructorimpl(arg0 | other);
    }

    /* JADX INFO: renamed from: containsAny-gLpVZxs, reason: not valid java name */
    public static final boolean m412containsAnygLpVZxs(int arg0, int flags) {
        return (flags == 0 || (arg0 & flags) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: clearing-7cgdpso, reason: not valid java name */
    public static final int m410clearing7cgdpso(int arg0, int flags) {
        return m411constructorimpl((~flags) & arg0);
    }

    /* JADX INFO: renamed from: isNotEmpty-impl, reason: not valid java name */
    public static final boolean m418isNotEmptyimpl(int arg0) {
        return arg0 != 0;
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m417isEmptyimpl(int arg0) {
        return arg0 == 0;
    }

    /* JADX INFO: renamed from: getNeedsRebuild-impl, reason: not valid java name */
    public static final boolean m415getNeedsRebuildimpl(int arg0) {
        return m412containsAnygLpVZxs(arg0, m419or7cgdpso(STRUCTURE, SUBVIEWS));
    }
}
