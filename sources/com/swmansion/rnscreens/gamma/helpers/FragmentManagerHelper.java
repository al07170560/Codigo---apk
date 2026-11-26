package com.swmansion.rnscreens.gamma.helpers;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.facebook.react.ReactRootView;
import com.swmansion.rnscreens.gamma.common.FragmentProviding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentManagerHelper.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/helpers/FragmentManagerHelper;", "", "<init>", "()V", "findFragmentManagerForView", "Landroidx/fragment/app/FragmentManager;", "view", "Landroid/view/ViewGroup;", "resolveFragmentManagerForReactRootView", "rootView", "Lcom/facebook/react/ReactRootView;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentManagerHelper {
    public static final FragmentManagerHelper INSTANCE = new FragmentManagerHelper();

    private FragmentManagerHelper() {
    }

    public final FragmentManager findFragmentManagerForView(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object parent = view;
        while (!(parent instanceof ReactRootView) && !(parent instanceof FragmentProviding) && ((ViewParent) parent).getParent() != null) {
            Object parent2 = ((ViewParent) parent).getParent();
            Intrinsics.checkNotNullExpressionValue(parent2, "getParent(...)");
            parent = parent2;
        }
        if (parent instanceof FragmentProviding) {
            Fragment associatedFragment = ((FragmentProviding) parent).getAssociatedFragment();
            if (associatedFragment == null) {
                throw new IllegalStateException(("[RNScreens] Parent fragment providing view " + parent + " returned nullish fragment").toString());
            }
            return associatedFragment.getChildFragmentManager();
        }
        if (!(parent instanceof ReactRootView)) {
            throw new IllegalStateException(("[RNScreens] Expected parent to be a ReactRootView, instead found: " + parent.getClass().getName()).toString());
        }
        return resolveFragmentManagerForReactRootView((ReactRootView) parent);
    }

    private final FragmentManager resolveFragmentManagerForReactRootView(ReactRootView rootView) {
        Context context = rootView.getContext();
        while (!(context instanceof FragmentActivity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!(context instanceof FragmentActivity)) {
            throw new IllegalStateException("[RNScreens] In order to use react-native-screens components your app's activity need to extend ReactActivity".toString());
        }
        if (((FragmentActivity) context).getSupportFragmentManager().getFragments().isEmpty()) {
            return ((FragmentActivity) context).getSupportFragmentManager();
        }
        try {
            return FragmentManager.findFragment(rootView).getChildFragmentManager();
        } catch (IllegalStateException e) {
            return ((FragmentActivity) context).getSupportFragmentManager();
        }
    }
}
