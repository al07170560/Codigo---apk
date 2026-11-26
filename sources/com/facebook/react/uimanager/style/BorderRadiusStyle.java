package com.facebook.react.uimanager.style;

import android.content.Context;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BorderRadiusStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u00140\u0013¢\u0006\u0004\b\u0010\u0010\u0016J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00152\b\u00106\u001a\u0004\u0018\u00010\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u00032\u0006\u00105\u001a\u00020\u0015J\u0006\u00108\u001a\u000209J&\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AJ8\u0010C\u001a\u00020;2\u0006\u0010\u0004\u001a\u00020D2\u0006\u0010\u0005\u001a\u00020D2\u0006\u0010\u0006\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020D2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0002J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¥\u0001\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010S\u001a\u0002092\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020=HÖ\u0001J\t\u0010V\u001a\u00020WHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001a¨\u0006X"}, d2 = {"Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "", "uniform", "Lcom/facebook/react/uimanager/LengthPercentage;", "topLeft", "topRight", "bottomLeft", "bottomRight", "topStart", "topEnd", "bottomStart", "bottomEnd", "startStart", "startEnd", "endStart", "endEnd", "<init>", "(Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;)V", "properties", "", "Lkotlin/Pair;", "Lcom/facebook/react/uimanager/style/BorderRadiusProp;", "(Ljava/util/List;)V", "getUniform", "()Lcom/facebook/react/uimanager/LengthPercentage;", "setUniform", "(Lcom/facebook/react/uimanager/LengthPercentage;)V", "getTopLeft", "setTopLeft", "getTopRight", "setTopRight", "getBottomLeft", "setBottomLeft", "getBottomRight", "setBottomRight", "getTopStart", "setTopStart", "getTopEnd", "setTopEnd", "getBottomStart", "setBottomStart", "getBottomEnd", "setBottomEnd", "getStartStart", "setStartStart", "getStartEnd", "setStartEnd", "getEndStart", "setEndStart", "getEndEnd", "setEndEnd", "set", "", "property", "value", "get", "hasRoundedBorders", "", "resolve", "Lcom/facebook/react/uimanager/style/ComputedBorderRadius;", ViewProps.LAYOUT_DIRECTION, "", "context", "Landroid/content/Context;", ViewProps.WIDTH, "", ViewProps.HEIGHT, "ensureNoOverlap", "Lcom/facebook/react/uimanager/style/CornerRadii;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BorderRadiusStyle {
    private LengthPercentage bottomEnd;
    private LengthPercentage bottomLeft;
    private LengthPercentage bottomRight;
    private LengthPercentage bottomStart;
    private LengthPercentage endEnd;
    private LengthPercentage endStart;
    private LengthPercentage startEnd;
    private LengthPercentage startStart;
    private LengthPercentage topEnd;
    private LengthPercentage topLeft;
    private LengthPercentage topRight;
    private LengthPercentage topStart;
    private LengthPercentage uniform;

    /* JADX INFO: compiled from: BorderRadiusStyle.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BorderRadiusProp.values().length];
            try {
                iArr[BorderRadiusProp.BORDER_RADIUS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_LEFT_RADIUS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_RIGHT_RADIUS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_LEFT_RADIUS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_RIGHT_RADIUS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_START_RADIUS.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_END_RADIUS.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_START_RADIUS.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_END_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_START_START_RADIUS.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_START_END_RADIUS.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_END_START_RADIUS.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_END_END_RADIUS.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BorderRadiusStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ BorderRadiusStyle copy$default(BorderRadiusStyle borderRadiusStyle, LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13, int i, Object obj) {
        if ((i & 1) != 0) {
            lengthPercentage = borderRadiusStyle.uniform;
        }
        return borderRadiusStyle.copy(lengthPercentage, (i & 2) != 0 ? borderRadiusStyle.topLeft : lengthPercentage2, (i & 4) != 0 ? borderRadiusStyle.topRight : lengthPercentage3, (i & 8) != 0 ? borderRadiusStyle.bottomLeft : lengthPercentage4, (i & 16) != 0 ? borderRadiusStyle.bottomRight : lengthPercentage5, (i & 32) != 0 ? borderRadiusStyle.topStart : lengthPercentage6, (i & 64) != 0 ? borderRadiusStyle.topEnd : lengthPercentage7, (i & 128) != 0 ? borderRadiusStyle.bottomStart : lengthPercentage8, (i & 256) != 0 ? borderRadiusStyle.bottomEnd : lengthPercentage9, (i & 512) != 0 ? borderRadiusStyle.startStart : lengthPercentage10, (i & 1024) != 0 ? borderRadiusStyle.startEnd : lengthPercentage11, (i & 2048) != 0 ? borderRadiusStyle.endStart : lengthPercentage12, (i & 4096) != 0 ? borderRadiusStyle.endEnd : lengthPercentage13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LengthPercentage getUniform() {
        return this.uniform;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LengthPercentage getStartStart() {
        return this.startStart;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LengthPercentage getStartEnd() {
        return this.startEnd;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final LengthPercentage getEndStart() {
        return this.endStart;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LengthPercentage getEndEnd() {
        return this.endEnd;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LengthPercentage getTopLeft() {
        return this.topLeft;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LengthPercentage getTopRight() {
        return this.topRight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LengthPercentage getBottomLeft() {
        return this.bottomLeft;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LengthPercentage getBottomRight() {
        return this.bottomRight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LengthPercentage getTopStart() {
        return this.topStart;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LengthPercentage getTopEnd() {
        return this.topEnd;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LengthPercentage getBottomStart() {
        return this.bottomStart;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LengthPercentage getBottomEnd() {
        return this.bottomEnd;
    }

    public final BorderRadiusStyle copy(LengthPercentage uniform, LengthPercentage topLeft, LengthPercentage topRight, LengthPercentage bottomLeft, LengthPercentage bottomRight, LengthPercentage topStart, LengthPercentage topEnd, LengthPercentage bottomStart, LengthPercentage bottomEnd, LengthPercentage startStart, LengthPercentage startEnd, LengthPercentage endStart, LengthPercentage endEnd) {
        return new BorderRadiusStyle(uniform, topLeft, topRight, bottomLeft, bottomRight, topStart, topEnd, bottomStart, bottomEnd, startStart, startEnd, endStart, endEnd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderRadiusStyle)) {
            return false;
        }
        BorderRadiusStyle borderRadiusStyle = (BorderRadiusStyle) other;
        return Intrinsics.areEqual(this.uniform, borderRadiusStyle.uniform) && Intrinsics.areEqual(this.topLeft, borderRadiusStyle.topLeft) && Intrinsics.areEqual(this.topRight, borderRadiusStyle.topRight) && Intrinsics.areEqual(this.bottomLeft, borderRadiusStyle.bottomLeft) && Intrinsics.areEqual(this.bottomRight, borderRadiusStyle.bottomRight) && Intrinsics.areEqual(this.topStart, borderRadiusStyle.topStart) && Intrinsics.areEqual(this.topEnd, borderRadiusStyle.topEnd) && Intrinsics.areEqual(this.bottomStart, borderRadiusStyle.bottomStart) && Intrinsics.areEqual(this.bottomEnd, borderRadiusStyle.bottomEnd) && Intrinsics.areEqual(this.startStart, borderRadiusStyle.startStart) && Intrinsics.areEqual(this.startEnd, borderRadiusStyle.startEnd) && Intrinsics.areEqual(this.endStart, borderRadiusStyle.endStart) && Intrinsics.areEqual(this.endEnd, borderRadiusStyle.endEnd);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((this.uniform == null ? 0 : this.uniform.hashCode()) * 31) + (this.topLeft == null ? 0 : this.topLeft.hashCode())) * 31) + (this.topRight == null ? 0 : this.topRight.hashCode())) * 31) + (this.bottomLeft == null ? 0 : this.bottomLeft.hashCode())) * 31) + (this.bottomRight == null ? 0 : this.bottomRight.hashCode())) * 31) + (this.topStart == null ? 0 : this.topStart.hashCode())) * 31) + (this.topEnd == null ? 0 : this.topEnd.hashCode())) * 31) + (this.bottomStart == null ? 0 : this.bottomStart.hashCode())) * 31) + (this.bottomEnd == null ? 0 : this.bottomEnd.hashCode())) * 31) + (this.startStart == null ? 0 : this.startStart.hashCode())) * 31) + (this.startEnd == null ? 0 : this.startEnd.hashCode())) * 31) + (this.endStart == null ? 0 : this.endStart.hashCode())) * 31) + (this.endEnd != null ? this.endEnd.hashCode() : 0);
    }

    public String toString() {
        return "BorderRadiusStyle(uniform=" + this.uniform + ", topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ", topStart=" + this.topStart + ", topEnd=" + this.topEnd + ", bottomStart=" + this.bottomStart + ", bottomEnd=" + this.bottomEnd + ", startStart=" + this.startStart + ", startEnd=" + this.startEnd + ", endStart=" + this.endStart + ", endEnd=" + this.endEnd + ")";
    }

    public BorderRadiusStyle(LengthPercentage uniform, LengthPercentage topLeft, LengthPercentage topRight, LengthPercentage bottomLeft, LengthPercentage bottomRight, LengthPercentage topStart, LengthPercentage topEnd, LengthPercentage bottomStart, LengthPercentage bottomEnd, LengthPercentage startStart, LengthPercentage startEnd, LengthPercentage endStart, LengthPercentage endEnd) {
        this.uniform = uniform;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.topStart = topStart;
        this.topEnd = topEnd;
        this.bottomStart = bottomStart;
        this.bottomEnd = bottomEnd;
        this.startStart = startStart;
        this.startEnd = startEnd;
        this.endStart = endStart;
        this.endEnd = endEnd;
    }

    public /* synthetic */ BorderRadiusStyle(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : lengthPercentage, (i & 2) != 0 ? null : lengthPercentage2, (i & 4) != 0 ? null : lengthPercentage3, (i & 8) != 0 ? null : lengthPercentage4, (i & 16) != 0 ? null : lengthPercentage5, (i & 32) != 0 ? null : lengthPercentage6, (i & 64) != 0 ? null : lengthPercentage7, (i & 128) != 0 ? null : lengthPercentage8, (i & 256) != 0 ? null : lengthPercentage9, (i & 512) != 0 ? null : lengthPercentage10, (i & 1024) != 0 ? null : lengthPercentage11, (i & 2048) != 0 ? null : lengthPercentage12, (i & 4096) == 0 ? lengthPercentage13 : null);
    }

    public final LengthPercentage getUniform() {
        return this.uniform;
    }

    public final void setUniform(LengthPercentage lengthPercentage) {
        this.uniform = lengthPercentage;
    }

    public final LengthPercentage getTopLeft() {
        return this.topLeft;
    }

    public final void setTopLeft(LengthPercentage lengthPercentage) {
        this.topLeft = lengthPercentage;
    }

    public final LengthPercentage getTopRight() {
        return this.topRight;
    }

    public final void setTopRight(LengthPercentage lengthPercentage) {
        this.topRight = lengthPercentage;
    }

    public final LengthPercentage getBottomLeft() {
        return this.bottomLeft;
    }

    public final void setBottomLeft(LengthPercentage lengthPercentage) {
        this.bottomLeft = lengthPercentage;
    }

    public final LengthPercentage getBottomRight() {
        return this.bottomRight;
    }

    public final void setBottomRight(LengthPercentage lengthPercentage) {
        this.bottomRight = lengthPercentage;
    }

    public final LengthPercentage getTopStart() {
        return this.topStart;
    }

    public final void setTopStart(LengthPercentage lengthPercentage) {
        this.topStart = lengthPercentage;
    }

    public final LengthPercentage getTopEnd() {
        return this.topEnd;
    }

    public final void setTopEnd(LengthPercentage lengthPercentage) {
        this.topEnd = lengthPercentage;
    }

    public final LengthPercentage getBottomStart() {
        return this.bottomStart;
    }

    public final void setBottomStart(LengthPercentage lengthPercentage) {
        this.bottomStart = lengthPercentage;
    }

    public final LengthPercentage getBottomEnd() {
        return this.bottomEnd;
    }

    public final void setBottomEnd(LengthPercentage lengthPercentage) {
        this.bottomEnd = lengthPercentage;
    }

    public final LengthPercentage getStartStart() {
        return this.startStart;
    }

    public final void setStartStart(LengthPercentage lengthPercentage) {
        this.startStart = lengthPercentage;
    }

    public final LengthPercentage getStartEnd() {
        return this.startEnd;
    }

    public final void setStartEnd(LengthPercentage lengthPercentage) {
        this.startEnd = lengthPercentage;
    }

    public final LengthPercentage getEndStart() {
        return this.endStart;
    }

    public final void setEndStart(LengthPercentage lengthPercentage) {
        this.endStart = lengthPercentage;
    }

    public final LengthPercentage getEndEnd() {
        return this.endEnd;
    }

    public final void setEndEnd(LengthPercentage lengthPercentage) {
        this.endEnd = lengthPercentage;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BorderRadiusStyle(List<? extends Pair<? extends BorderRadiusProp, LengthPercentage>> properties) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        Intrinsics.checkNotNullParameter(properties, "properties");
        List<? extends Pair<? extends BorderRadiusProp, LengthPercentage>> $this$forEach$iv = properties;
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair) element$iv;
            BorderRadiusProp k = (BorderRadiusProp) pair.component1();
            LengthPercentage v = (LengthPercentage) pair.component2();
            set(k, v);
        }
    }

    public final void set(BorderRadiusProp property, LengthPercentage value) {
        Intrinsics.checkNotNullParameter(property, "property");
        switch (WhenMappings.$EnumSwitchMapping$0[property.ordinal()]) {
            case 1:
                this.uniform = value;
                return;
            case 2:
                this.topLeft = value;
                return;
            case 3:
                this.topRight = value;
                return;
            case 4:
                this.bottomLeft = value;
                return;
            case 5:
                this.bottomRight = value;
                return;
            case 6:
                this.topStart = value;
                return;
            case 7:
                this.topEnd = value;
                return;
            case 8:
                this.bottomStart = value;
                return;
            case 9:
                this.bottomEnd = value;
                return;
            case 10:
                this.startStart = value;
                return;
            case 11:
                this.startEnd = value;
                return;
            case 12:
                this.endStart = value;
                return;
            case 13:
                this.endEnd = value;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final LengthPercentage get(BorderRadiusProp property) {
        Intrinsics.checkNotNullParameter(property, "property");
        switch (WhenMappings.$EnumSwitchMapping$0[property.ordinal()]) {
            case 1:
                return this.uniform;
            case 2:
                return this.topLeft;
            case 3:
                return this.topRight;
            case 4:
                return this.bottomLeft;
            case 5:
                return this.bottomRight;
            case 6:
                return this.topStart;
            case 7:
                return this.topEnd;
            case 8:
                return this.bottomStart;
            case 9:
                return this.bottomEnd;
            case 10:
                return this.startStart;
            case 11:
                return this.startEnd;
            case 12:
                return this.endStart;
            case 13:
                return this.endEnd;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean hasRoundedBorders() {
        return (this.uniform == null && this.topLeft == null && this.topRight == null && this.bottomLeft == null && this.bottomRight == null && this.topStart == null && this.topEnd == null && this.bottomStart == null && this.bottomEnd == null && this.startStart == null && this.startEnd == null && this.endStart == null && this.endEnd == null) ? false : true;
    }

    public final ComputedBorderRadius resolve(int layoutDirection, Context context, float width, float height) {
        CornerRadii cornerRadii;
        CornerRadii cornerRadii2;
        CornerRadii cornerRadii3;
        CornerRadii cornerRadii4;
        CornerRadii cornerRadii5;
        CornerRadii cornerRadii6;
        CornerRadii cornerRadii7;
        CornerRadii cornerRadii8;
        CornerRadii cornerRadii9;
        CornerRadii cornerRadii10;
        CornerRadii cornerRadii11;
        CornerRadii cornerRadii12;
        Intrinsics.checkNotNullParameter(context, "context");
        CornerRadii zeroRadii = new CornerRadii(0.0f, 0.0f);
        switch (layoutDirection) {
            case 0:
                LengthPercentage it = this.startStart;
                if (it == null && (it = this.topStart) == null && (it = this.topLeft) == null) {
                    it = this.uniform;
                }
                if (it != null) {
                    cornerRadii = new CornerRadii(it, width, height);
                } else {
                    cornerRadii = zeroRadii;
                }
                LengthPercentage it2 = this.startEnd;
                if (it2 == null && (it2 = this.topEnd) == null && (it2 = this.topRight) == null) {
                    it2 = this.uniform;
                }
                if (it2 != null) {
                    cornerRadii2 = new CornerRadii(it2, width, height);
                } else {
                    cornerRadii2 = zeroRadii;
                }
                LengthPercentage it3 = this.endStart;
                if (it3 == null && (it3 = this.bottomStart) == null && (it3 = this.bottomLeft) == null) {
                    it3 = this.uniform;
                }
                if (it3 != null) {
                    cornerRadii3 = new CornerRadii(it3, width, height);
                } else {
                    cornerRadii3 = zeroRadii;
                }
                LengthPercentage it4 = this.endEnd;
                if (it4 == null && (it4 = this.bottomEnd) == null && (it4 = this.bottomRight) == null) {
                    it4 = this.uniform;
                }
                if (it4 != null) {
                    cornerRadii4 = new CornerRadii(it4, width, height);
                } else {
                    cornerRadii4 = zeroRadii;
                }
                return ensureNoOverlap(cornerRadii, cornerRadii2, cornerRadii3, cornerRadii4, width, height);
            case 1:
                boolean zDoLeftAndRightSwapInRTL = I18nUtil.INSTANCE.getInstance().doLeftAndRightSwapInRTL(context);
                LengthPercentage it5 = this.startEnd;
                if (zDoLeftAndRightSwapInRTL) {
                    if (it5 == null && (it5 = this.topEnd) == null && (it5 = this.topRight) == null) {
                        it5 = this.uniform;
                    }
                    if (it5 != null) {
                        cornerRadii9 = new CornerRadii(it5, width, height);
                    } else {
                        cornerRadii9 = zeroRadii;
                    }
                    LengthPercentage it6 = this.startStart;
                    if (it6 == null && (it6 = this.topStart) == null && (it6 = this.topLeft) == null) {
                        it6 = this.uniform;
                    }
                    if (it6 != null) {
                        cornerRadii10 = new CornerRadii(it6, width, height);
                    } else {
                        cornerRadii10 = zeroRadii;
                    }
                    LengthPercentage it7 = this.endEnd;
                    if (it7 == null && (it7 = this.bottomEnd) == null && (it7 = this.bottomRight) == null) {
                        it7 = this.uniform;
                    }
                    if (it7 != null) {
                        cornerRadii11 = new CornerRadii(it7, width, height);
                    } else {
                        cornerRadii11 = zeroRadii;
                    }
                    LengthPercentage it8 = this.endStart;
                    if (it8 == null && (it8 = this.bottomStart) == null && (it8 = this.bottomLeft) == null) {
                        it8 = this.uniform;
                    }
                    if (it8 != null) {
                        cornerRadii12 = new CornerRadii(it8, width, height);
                    } else {
                        cornerRadii12 = zeroRadii;
                    }
                    return ensureNoOverlap(cornerRadii9, cornerRadii10, cornerRadii11, cornerRadii12, width, height);
                }
                if (it5 == null && (it5 = this.topEnd) == null && (it5 = this.topLeft) == null) {
                    it5 = this.uniform;
                }
                if (it5 != null) {
                    cornerRadii5 = new CornerRadii(it5, width, height);
                } else {
                    cornerRadii5 = zeroRadii;
                }
                LengthPercentage it9 = this.startStart;
                if (it9 == null && (it9 = this.topStart) == null && (it9 = this.topRight) == null) {
                    it9 = this.uniform;
                }
                if (it9 != null) {
                    cornerRadii6 = new CornerRadii(it9, width, height);
                } else {
                    cornerRadii6 = zeroRadii;
                }
                LengthPercentage it10 = this.endEnd;
                if (it10 == null && (it10 = this.bottomStart) == null && (it10 = this.bottomLeft) == null) {
                    it10 = this.uniform;
                }
                if (it10 != null) {
                    cornerRadii7 = new CornerRadii(it10, width, height);
                } else {
                    cornerRadii7 = zeroRadii;
                }
                LengthPercentage it11 = this.endStart;
                if (it11 == null && (it11 = this.bottomEnd) == null && (it11 = this.bottomRight) == null) {
                    it11 = this.uniform;
                }
                if (it11 != null) {
                    cornerRadii8 = new CornerRadii(it11, width, height);
                } else {
                    cornerRadii8 = zeroRadii;
                }
                return ensureNoOverlap(cornerRadii5, cornerRadii6, cornerRadii7, cornerRadii8, width, height);
            default:
                throw new IllegalArgumentException("Expected?.resolved layout direction");
        }
    }

    private final ComputedBorderRadius ensureNoOverlap(CornerRadii topLeft, CornerRadii topRight, CornerRadii bottomLeft, CornerRadii bottomRight, float width, float height) {
        float leftEdgeRadii = topLeft.getVertical() + bottomLeft.getVertical();
        float topEdgeRadii = topLeft.getHorizontal() + topRight.getHorizontal();
        float rightEdgeRadii = topRight.getVertical() + bottomRight.getVertical();
        float bottomEdgeRadii = bottomLeft.getHorizontal() + bottomRight.getHorizontal();
        float leftEdgeRadiiScale = leftEdgeRadii > 0.0f ? Math.min(height / leftEdgeRadii, 1.0f) : 0.0f;
        float topEdgeRadiiScale = topEdgeRadii > 0.0f ? Math.min(width / topEdgeRadii, 1.0f) : 0.0f;
        float rightEdgeRadiiScale = rightEdgeRadii > 0.0f ? Math.min(height / rightEdgeRadii, 1.0f) : 0.0f;
        float bottomEdgeRadiiScale = bottomEdgeRadii > 0.0f ? Math.min(width / bottomEdgeRadii, 1.0f) : 0.0f;
        return new ComputedBorderRadius(new CornerRadii(topLeft.getHorizontal() * Math.min(topEdgeRadiiScale, leftEdgeRadiiScale), topLeft.getVertical() * Math.min(topEdgeRadiiScale, leftEdgeRadiiScale)), new CornerRadii(topRight.getHorizontal() * Math.min(rightEdgeRadiiScale, topEdgeRadiiScale), topRight.getVertical() * Math.min(rightEdgeRadiiScale, topEdgeRadiiScale)), new CornerRadii(bottomLeft.getHorizontal() * Math.min(bottomEdgeRadiiScale, leftEdgeRadiiScale), bottomLeft.getVertical() * Math.min(bottomEdgeRadiiScale, leftEdgeRadiiScale)), new CornerRadii(bottomRight.getHorizontal() * Math.min(bottomEdgeRadiiScale, rightEdgeRadiiScale), bottomRight.getVertical() * Math.min(bottomEdgeRadiiScale, rightEdgeRadiiScale)));
    }
}
