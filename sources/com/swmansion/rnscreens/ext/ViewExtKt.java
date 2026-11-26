package com.swmansion.rnscreens.ext;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.ViewKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewExt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0000\u001a\u000e\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u0001H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0007\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u0001H\u0000\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u0001H\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\u0001H\u0000\u001a\f\u0010\r\u001a\u00020\u000e*\u00020\u0001H\u0000¨\u0006\u000f"}, d2 = {"parentAsView", "Landroid/view/View;", "parentAsViewGroup", "Landroid/view/ViewGroup;", "recycle", "maybeBgColor", "", "(Landroid/view/View;)Ljava/lang/Integer;", "asViewGroupOrNull", "findFragmentOrNull", "Landroidx/fragment/app/Fragment;", "isMeasured", "", "detachFromCurrentParent", "", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewExtKt {
    public static final View parentAsView(View $this$parentAsView) {
        Intrinsics.checkNotNullParameter($this$parentAsView, "<this>");
        Object parent = $this$parentAsView.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static final ViewGroup parentAsViewGroup(View $this$parentAsViewGroup) {
        Intrinsics.checkNotNullParameter($this$parentAsViewGroup, "<this>");
        ViewParent parent = $this$parentAsViewGroup.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public static final View recycle(View $this$recycle) {
        Intrinsics.checkNotNullParameter($this$recycle, "<this>");
        ViewGroup parent = parentAsViewGroup($this$recycle);
        if (parent != null) {
            parent.endViewTransition($this$recycle);
            parent.removeView($this$recycle);
        }
        $this$recycle.setVisibility(0);
        $this$recycle.setTranslationY(0.0f);
        return $this$recycle;
    }

    public static final Integer maybeBgColor(View $this$maybeBgColor) {
        Intrinsics.checkNotNullParameter($this$maybeBgColor, "<this>");
        Drawable bgDrawable = $this$maybeBgColor.getBackground();
        if (bgDrawable instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) bgDrawable).getColor());
        }
        return null;
    }

    public static final ViewGroup asViewGroupOrNull(View $this$asViewGroupOrNull) {
        Intrinsics.checkNotNullParameter($this$asViewGroupOrNull, "<this>");
        if ($this$asViewGroupOrNull instanceof ViewGroup) {
            return (ViewGroup) $this$asViewGroupOrNull;
        }
        return null;
    }

    public static final Fragment findFragmentOrNull(View $this$findFragmentOrNull) {
        Intrinsics.checkNotNullParameter($this$findFragmentOrNull, "<this>");
        try {
            return ViewKt.findFragment($this$findFragmentOrNull);
        } catch (IllegalStateException e) {
            return null;
        }
    }

    public static final boolean isMeasured(View $this$isMeasured) {
        Intrinsics.checkNotNullParameter($this$isMeasured, "<this>");
        return ($this$isMeasured.getMeasuredWidth() == 0 && $this$isMeasured.getMeasuredHeight() == 0 && !$this$isMeasured.isLaidOut()) ? false : true;
    }

    public static final void detachFromCurrentParent(View $this$detachFromCurrentParent) {
        Intrinsics.checkNotNullParameter($this$detachFromCurrentParent, "<this>");
        ViewParent parent = $this$detachFromCurrentParent.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView($this$detachFromCurrentParent);
        }
    }
}
