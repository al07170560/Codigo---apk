package com.th3rdwave.safeareacontext;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0003\u001a\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0003\u001a\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a\u001c\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0002\u001a\u001e\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u001e\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0007\u001a\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0007¨\u0006\u0011"}, d2 = {"getRootWindowInsetsCompatR", "Lcom/th3rdwave/safeareacontext/EdgeInsets;", "windowInsets", "Landroid/view/WindowInsets;", "getRootWindowInsetsCompatM", "getRootWindowInsetsCompatBase", "rootView", "Landroid/view/View;", "getRootWindowInsetsCompat", "dispatchedInsets", "maxInsets", "rootInsets", "getSafeAreaInsets", "view", "getFrame", "Lcom/th3rdwave/safeareacontext/Rect;", "Landroid/view/ViewGroup;", "react-native-safe-area-context_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaUtilsKt {
    public static final EdgeInsets getSafeAreaInsets(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return getSafeAreaInsets$default(view, null, 2, null);
    }

    private static final EdgeInsets getRootWindowInsetsCompatR(WindowInsets windowInsets) {
        Insets insets;
        if (windowInsets == null || (insets = windowInsets.getInsets(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar())) == null) {
            return null;
        }
        return new EdgeInsets(insets.top, insets.right, insets.bottom, insets.left);
    }

    private static final EdgeInsets getRootWindowInsetsCompatM(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return null;
        }
        return new EdgeInsets(windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), Math.min(windowInsets.getSystemWindowInsetBottom(), windowInsets.getStableInsetBottom()), windowInsets.getSystemWindowInsetLeft());
    }

    private static final EdgeInsets getRootWindowInsetsCompatBase(View rootView) {
        android.graphics.Rect visibleRect = new android.graphics.Rect();
        rootView.getWindowVisibleDisplayFrame(visibleRect);
        return new EdgeInsets(visibleRect.top, rootView.getWidth() - visibleRect.right, rootView.getHeight() - visibleRect.bottom, visibleRect.left);
    }

    private static final EdgeInsets getRootWindowInsetsCompat(View rootView, WindowInsets dispatchedInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return maxInsets(getRootWindowInsetsCompatR(rootView.getRootWindowInsets()), getRootWindowInsetsCompatR(dispatchedInsets));
        }
        return maxInsets(getRootWindowInsetsCompatM(rootView.getRootWindowInsets()), getRootWindowInsetsCompatM(dispatchedInsets));
    }

    private static final EdgeInsets maxInsets(EdgeInsets rootInsets, EdgeInsets dispatchedInsets) {
        if (rootInsets == null || dispatchedInsets == null) {
            return rootInsets;
        }
        return new EdgeInsets(Math.max(rootInsets.getTop(), dispatchedInsets.getTop()), Math.max(rootInsets.getRight(), dispatchedInsets.getRight()), Math.max(rootInsets.getBottom(), dispatchedInsets.getBottom()), Math.max(rootInsets.getLeft(), dispatchedInsets.getLeft()));
    }

    public static /* synthetic */ EdgeInsets getSafeAreaInsets$default(View view, WindowInsets windowInsets, int i, Object obj) {
        if ((i & 2) != 0) {
            windowInsets = null;
        }
        return getSafeAreaInsets(view, windowInsets);
    }

    public static final EdgeInsets getSafeAreaInsets(View view, WindowInsets dispatchedInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getHeight() == 0) {
            return null;
        }
        View rootView = view.getRootView();
        Intrinsics.checkNotNull(rootView);
        EdgeInsets windowInsets = getRootWindowInsetsCompat(rootView, dispatchedInsets);
        if (windowInsets == null) {
            return null;
        }
        float windowWidth = rootView.getWidth();
        float windowHeight = rootView.getHeight();
        android.graphics.Rect visibleRect = new android.graphics.Rect();
        view.getGlobalVisibleRect(visibleRect);
        return new EdgeInsets(Math.max(windowInsets.getTop() - visibleRect.top, 0.0f), Math.max(Math.min((visibleRect.left + view.getWidth()) - windowWidth, 0.0f) + windowInsets.getRight(), 0.0f), Math.max(Math.min((visibleRect.top + view.getHeight()) - windowHeight, 0.0f) + windowInsets.getBottom(), 0.0f), Math.max(windowInsets.getLeft() - visibleRect.left, 0.0f));
    }

    public static final Rect getFrame(ViewGroup rootView, View view) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() == null) {
            return null;
        }
        android.graphics.Rect offset = new android.graphics.Rect();
        view.getDrawingRect(offset);
        try {
            rootView.offsetDescendantRectToMyCoords(view, offset);
            return new Rect(offset.left, offset.top, view.getWidth(), view.getHeight());
        } catch (IllegalArgumentException ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
