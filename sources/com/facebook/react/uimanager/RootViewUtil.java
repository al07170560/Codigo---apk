package com.facebook.react.uimanager;

import android.graphics.Point;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.views.view.WindowUtilKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootViewUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/uimanager/RootViewUtil;", "", "<init>", "()V", "getRootView", "Lcom/facebook/react/uimanager/RootView;", "reactView", "Landroid/view/View;", "getViewportOffset", "Landroid/graphics/Point;", "v", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RootViewUtil {
    public static final RootViewUtil INSTANCE = new RootViewUtil();

    private RootViewUtil() {
    }

    @JvmStatic
    public static final RootView getRootView(View reactView) {
        Intrinsics.checkNotNullParameter(reactView, "reactView");
        View current = reactView;
        while (!(current instanceof RootView)) {
            Object parent = current.getParent();
            if (parent == null) {
                return null;
            }
            Assertions.assertCondition(parent instanceof View);
            current = (View) parent;
        }
        return (RootView) current;
    }

    @JvmStatic
    public static final Point getViewportOffset(View v) {
        WindowInsetsCompat $this$getViewportOffset_u24lambda_u240;
        Intrinsics.checkNotNullParameter(v, "v");
        int[] locationInWindow = new int[2];
        v.getLocationInWindow(locationInWindow);
        if (!WindowUtilKt.isEdgeToEdgeFeatureFlagOn() && ($this$getViewportOffset_u24lambda_u240 = ViewCompat.getRootWindowInsets(v)) != null) {
            Insets insets = $this$getViewportOffset_u24lambda_u240.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            locationInWindow[0] = locationInWindow[0] - insets.left;
            locationInWindow[1] = locationInWindow[1] - insets.top;
        }
        return new Point(locationInWindow[0], locationInWindow[1]);
    }
}
