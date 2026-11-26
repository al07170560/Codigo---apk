package com.swmansion.rnscreens.utils;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DimensionUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0000¨\u0006\f"}, d2 = {"pxToDp", "", "px", "density", "Landroid/view/View;", "dpToPx", "dp", "resolveDimensionAttr", "", "context", "Landroid/content/Context;", "attrId", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DimensionUtilsKt {
    public static final float pxToDp(float px, float density) {
        return density > 0.0f ? px / density : PixelUtil.toDIPFromPixel(px);
    }

    public static final float pxToDp(View $this$pxToDp, float px) {
        Intrinsics.checkNotNullParameter($this$pxToDp, "<this>");
        return pxToDp(px, $this$pxToDp.getResources().getDisplayMetrics().density);
    }

    public static final float dpToPx(float dp, float density) {
        return density > 0.0f ? dp * density : PixelUtil.toPixelFromDIP(dp);
    }

    public static final float dpToPx(View $this$dpToPx, float dp) {
        Intrinsics.checkNotNullParameter($this$dpToPx, "<this>");
        return dpToPx(dp, $this$dpToPx.getResources().getDisplayMetrics().density);
    }

    public static final int resolveDimensionAttr(Context context, int attrId) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(attrId, typedValue, true)) {
            throw new IllegalArgumentException("[RNScreens] Unable to resolve Material theme dimension.".toString());
        }
        return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
    }
}
