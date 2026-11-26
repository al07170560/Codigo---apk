package com.facebook.react.uimanager.style;

import android.content.Context;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.ViewProps;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BorderColors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/uimanager/style/BorderColors;", "", "edgeColors", "", "", "constructor-impl", "([Ljava/lang/Integer;)[Ljava/lang/Integer;", "getEdgeColors", "()[Ljava/lang/Integer;", "[Ljava/lang/Integer;", "resolve", "Lcom/facebook/react/uimanager/style/ColorEdges;", ViewProps.LAYOUT_DIRECTION, "context", "Landroid/content/Context;", "resolve-impl", "([Ljava/lang/Integer;ILandroid/content/Context;)Lcom/facebook/react/uimanager/style/ColorEdges;", "equals", "", "other", "equals-impl", "([Ljava/lang/Integer;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "([Ljava/lang/Integer;)I", "toString", "", "toString-impl", "([Ljava/lang/Integer;)Ljava/lang/String;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class BorderColors {
    private final Integer[] edgeColors;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BorderColors m282boximpl(Integer[] numArr) {
        return new BorderColors(numArr);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Integer[] m283constructorimpl(Integer[] edgeColors) {
        Intrinsics.checkNotNullParameter(edgeColors, "edgeColors");
        return edgeColors;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m285equalsimpl(Integer[] numArr, Object obj) {
        return (obj instanceof BorderColors) && Intrinsics.areEqual(numArr, ((BorderColors) obj).m290unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m286equalsimpl0(Integer[] numArr, Integer[] numArr2) {
        return Intrinsics.areEqual(numArr, numArr2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m287hashCodeimpl(Integer[] numArr) {
        return Arrays.hashCode(numArr);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m289toStringimpl(Integer[] numArr) {
        return "BorderColors(edgeColors=" + Arrays.toString(numArr) + ")";
    }

    public boolean equals(Object obj) {
        return m285equalsimpl(this.edgeColors, obj);
    }

    public int hashCode() {
        return m287hashCodeimpl(this.edgeColors);
    }

    public String toString() {
        return m289toStringimpl(this.edgeColors);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Integer[] m290unboximpl() {
        return this.edgeColors;
    }

    private /* synthetic */ BorderColors(Integer[] edgeColors) {
        this.edgeColors = edgeColors;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ Integer[] m284constructorimpl$default(Integer[] numArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            numArr = new Integer[LogicalEdge.values().length];
        }
        return m283constructorimpl(numArr);
    }

    public final Integer[] getEdgeColors() {
        return this.edgeColors;
    }

    /* JADX INFO: renamed from: resolve-impl, reason: not valid java name */
    public static final ColorEdges m288resolveimpl(Integer[] arg0, int layoutDirection, Context context) {
        ColorEdges colorEdges;
        Intrinsics.checkNotNullParameter(context, "context");
        switch (layoutDirection) {
            case 0:
                Integer num = arg0[LogicalEdge.START.ordinal()];
                int iIntValue = (num == null && (num = arg0[LogicalEdge.LEFT.ordinal()]) == null && (num = arg0[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num.intValue();
                Integer num2 = arg0[LogicalEdge.BLOCK_START.ordinal()];
                int iIntValue2 = (num2 == null && (num2 = arg0[LogicalEdge.TOP.ordinal()]) == null && (num2 = arg0[LogicalEdge.BLOCK.ordinal()]) == null && (num2 = arg0[LogicalEdge.VERTICAL.ordinal()]) == null && (num2 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num2.intValue();
                Integer num3 = arg0[LogicalEdge.END.ordinal()];
                int iIntValue3 = (num3 == null && (num3 = arg0[LogicalEdge.RIGHT.ordinal()]) == null && (num3 = arg0[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num3 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num3.intValue();
                Integer num4 = arg0[LogicalEdge.BLOCK_END.ordinal()];
                colorEdges = new ColorEdges(iIntValue, iIntValue2, iIntValue3, (num4 == null && (num4 = arg0[LogicalEdge.BOTTOM.ordinal()]) == null && (num4 = arg0[LogicalEdge.BLOCK.ordinal()]) == null && (num4 = arg0[LogicalEdge.VERTICAL.ordinal()]) == null && (num4 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num4.intValue());
                return colorEdges;
            case 1:
                if (I18nUtil.INSTANCE.getInstance().doLeftAndRightSwapInRTL(context)) {
                    Integer num5 = arg0[LogicalEdge.END.ordinal()];
                    int iIntValue4 = (num5 == null && (num5 = arg0[LogicalEdge.RIGHT.ordinal()]) == null && (num5 = arg0[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num5 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num5.intValue();
                    Integer num6 = arg0[LogicalEdge.BLOCK_START.ordinal()];
                    int iIntValue5 = (num6 == null && (num6 = arg0[LogicalEdge.TOP.ordinal()]) == null && (num6 = arg0[LogicalEdge.BLOCK.ordinal()]) == null && (num6 = arg0[LogicalEdge.VERTICAL.ordinal()]) == null && (num6 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num6.intValue();
                    Integer num7 = arg0[LogicalEdge.START.ordinal()];
                    int iIntValue6 = (num7 == null && (num7 = arg0[LogicalEdge.LEFT.ordinal()]) == null && (num7 = arg0[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num7 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num7.intValue();
                    Integer num8 = arg0[LogicalEdge.BLOCK_END.ordinal()];
                    colorEdges = new ColorEdges(iIntValue4, iIntValue5, iIntValue6, (num8 == null && (num8 = arg0[LogicalEdge.BOTTOM.ordinal()]) == null && (num8 = arg0[LogicalEdge.BLOCK.ordinal()]) == null && (num8 = arg0[LogicalEdge.VERTICAL.ordinal()]) == null && (num8 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num8.intValue());
                } else {
                    Integer num9 = arg0[LogicalEdge.END.ordinal()];
                    int iIntValue7 = (num9 == null && (num9 = arg0[LogicalEdge.LEFT.ordinal()]) == null && (num9 = arg0[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num9 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num9.intValue();
                    Integer num10 = arg0[LogicalEdge.BLOCK_START.ordinal()];
                    int iIntValue8 = (num10 == null && (num10 = arg0[LogicalEdge.TOP.ordinal()]) == null && (num10 = arg0[LogicalEdge.BLOCK.ordinal()]) == null && (num10 = arg0[LogicalEdge.VERTICAL.ordinal()]) == null && (num10 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num10.intValue();
                    Integer num11 = arg0[LogicalEdge.START.ordinal()];
                    int iIntValue9 = (num11 == null && (num11 = arg0[LogicalEdge.RIGHT.ordinal()]) == null && (num11 = arg0[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num11 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num11.intValue();
                    Integer num12 = arg0[LogicalEdge.BLOCK_END.ordinal()];
                    colorEdges = new ColorEdges(iIntValue7, iIntValue8, iIntValue9, (num12 == null && (num12 = arg0[LogicalEdge.BOTTOM.ordinal()]) == null && (num12 = arg0[LogicalEdge.BLOCK.ordinal()]) == null && (num12 = arg0[LogicalEdge.VERTICAL.ordinal()]) == null && (num12 = arg0[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num12.intValue());
                }
                return colorEdges;
            default:
                throw new IllegalArgumentException("Expected resolved layout direction");
        }
    }
}
