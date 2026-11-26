package com.swmansion.rnscreens.gamma.helpers;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import com.swmansion.rnscreens.ScreenStack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewFinder.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/swmansion/rnscreens/gamma/helpers/ViewFinder;", "", "<init>", "()V", "findScrollViewInFirstDescendantChain", "Landroid/view/ViewGroup;", "view", "Landroid/view/View;", "findScreenStackInFirstDescendantChain", "Lcom/swmansion/rnscreens/ScreenStack;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewFinder {
    public static final ViewFinder INSTANCE = new ViewFinder();

    private ViewFinder() {
    }

    public final ViewGroup findScrollViewInFirstDescendantChain(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        for (View currentView = view; currentView != null; currentView = ((ViewGroup) currentView).getChildAt(0)) {
            if ((currentView instanceof ScrollView) || (currentView instanceof NestedScrollView)) {
                return (ViewGroup) currentView;
            }
            if (currentView instanceof ViewGroup) {
                ViewGroup $this$isNotEmpty$iv = (ViewGroup) currentView;
                if (!($this$isNotEmpty$iv.getChildCount() != 0)) {
                    return null;
                }
            } else {
                return null;
            }
        }
        return null;
    }

    public final ScreenStack findScreenStackInFirstDescendantChain(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        for (View currentView = view; currentView != null; currentView = ((ViewGroup) currentView).getChildAt(0)) {
            if (currentView instanceof ScreenStack) {
                return (ScreenStack) currentView;
            }
            if (currentView instanceof ViewGroup) {
                ViewGroup $this$isNotEmpty$iv = (ViewGroup) currentView;
                if (!($this$isNotEmpty$iv.getChildCount() != 0)) {
                    return null;
                }
            } else {
                return null;
            }
        }
        return null;
    }
}
