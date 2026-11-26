package com.swmansion.rnscreens.gamma.stack.header;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.graphics.drawable.DrawableKt;
import com.google.android.material.appbar.MaterialToolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackHeaderDrawableUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¨\u0006\u0005"}, d2 = {"getResizedDrawable", "Landroid/graphics/drawable/Drawable;", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "drawable", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StackHeaderDrawableUtilsKt {
    public static final Drawable getResizedDrawable(MaterialToolbar toolbar, Drawable drawable) {
        int targetWidthPx;
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int targetHeightPx = (int) TypedValue.applyDimension(1, 24.0f, toolbar.getResources().getDisplayMetrics());
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            float aspectRatio = intrinsicWidth / intrinsicHeight;
            targetWidthPx = (int) (targetHeightPx * aspectRatio);
        } else {
            targetWidthPx = targetHeightPx;
        }
        Bitmap bitmap = DrawableKt.toBitmap$default(drawable, targetWidthPx, targetHeightPx, null, 4, null);
        bitmap.setDensity(toolbar.getResources().getDisplayMetrics().densityDpi);
        Resources resources$iv = toolbar.getResources();
        Intrinsics.checkNotNullExpressionValue(resources$iv, "getResources(...)");
        return new BitmapDrawable(resources$iv, bitmap);
    }
}
