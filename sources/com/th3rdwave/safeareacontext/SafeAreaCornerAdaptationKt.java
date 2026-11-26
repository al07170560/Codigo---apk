package com.th3rdwave.safeareacontext;

import android.graphics.Point;
import android.os.Build;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SafeAreaCornerAdaptation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t\u001a\u0018\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u001a\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0003\u001a0\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0003\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"getCornerAdaptedInsets", "Lcom/th3rdwave/safeareacontext/EdgeInsets;", "view", "Landroid/view/View;", "insets", "corners", "", "Landroid/view/RoundedCorner;", "cornerAdaptation", "Lcom/th3rdwave/safeareacontext/CornerAdaptation;", "getRoundedCorners", "getRoundedCornersS", "ARC_45_DEGREES", "", "getCornerAdaptedInsetsS", "react-native-safe-area-context_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaCornerAdaptationKt {
    private static final float ARC_45_DEGREES = 1.0f - (((float) Math.sqrt(2.0d)) / 2.0f);

    public static final EdgeInsets getCornerAdaptedInsets(View view, EdgeInsets insets, List<RoundedCorner> list, CornerAdaptation cornerAdaptation) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Intrinsics.checkNotNullParameter(cornerAdaptation, "cornerAdaptation");
        if (cornerAdaptation == CornerAdaptation.NONE || list == null || Build.VERSION.SDK_INT < 31) {
            return insets;
        }
        return getCornerAdaptedInsetsS(view, insets, list, cornerAdaptation);
    }

    public static final List<RoundedCorner> getRoundedCorners(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        return getRoundedCornersS(view);
    }

    private static final List<RoundedCorner> getRoundedCornersS(View view) {
        WindowInsets windowInsets = view.getRootWindowInsets();
        if (windowInsets == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int it = i;
            arrayList.add(windowInsets.getRoundedCorner(it));
        }
        return arrayList;
    }

    private static final EdgeInsets getCornerAdaptedInsetsS(View view, EdgeInsets insets, List<RoundedCorner> list, CornerAdaptation cornerAdaptation) {
        int[] location = new int[2];
        view.getLocationInWindow(location);
        float left = location[0];
        float top = location[1];
        float right = left + view.getWidth();
        float bottom = top + view.getHeight();
        float maxRadius = Math.min(view.getWidth(), view.getHeight()) / 2.0f;
        if (cornerAdaptation == CornerAdaptation.VERTICAL) {
            return EdgeInsets.copy$default(insets, Math.max(insets.getTop(), Math.max(getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 0), getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 1))), 0.0f, Math.max(insets.getBottom(), Math.max(getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 3), getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 2))), 0.0f, 10, null);
        }
        return EdgeInsets.copy$default(insets, 0.0f, Math.max(insets.getRight(), Math.max(getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 1), getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 2))), 0.0f, Math.max(insets.getLeft(), Math.max(getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 0), getCornerAdaptedInsetsS$cornerInset(list, left, right, top, bottom, maxRadius, 3))), 5, null);
    }

    private static final float getCornerAdaptedInsetsS$cornerInset(List<RoundedCorner> list, float left, float right, float top, float bottom, float maxRadius, int position) {
        float dx;
        float dy;
        RoundedCorner corner = list.get(position);
        if (corner == null) {
            return 0.0f;
        }
        float radius = corner.getRadius();
        Point center = corner.getCenter();
        Intrinsics.checkNotNullExpressionValue(center, "getCenter(...)");
        switch (position) {
            case 0:
            case 3:
                dx = left - (center.x - radius);
                break;
            default:
                dx = (center.x + radius) - right;
                break;
        }
        switch (position) {
            case 0:
            case 1:
                dy = top - (center.y - radius);
                break;
            default:
                dy = (center.y + radius) - bottom;
                break;
        }
        float effectiveRadius = Math.min(radius - Math.max(dx, dy), maxRadius);
        return MathKt.roundToInt(Math.max(effectiveRadius, 0.0f) * ARC_45_DEGREES);
    }
}
