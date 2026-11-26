package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.swmansion.rnscreens.gamma.helpers.ViewIdGenerator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsScreenFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0016J\b\u0010\"\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020&H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\b\f\u0010\r*\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012*\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006'"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenFragment;", "Landroidx/fragment/app/Fragment;", "tabsScreen", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "<init>", "(Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;)V", "getTabsScreen$react_native_screens_debug", "()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "requireScreenKey", "", "getRequireScreenKey$react_native_screens_debug$delegate", "(Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenFragment;)Ljava/lang/Object;", "getRequireScreenKey$react_native_screens_debug", "()Ljava/lang/String;", "isPreventNativeSelectionEnabled", "", "isPreventNativeSelectionEnabled$react_native_screens_debug$delegate", "isPreventNativeSelectionEnabled$react_native_screens_debug", "()Z", "menuItemId", "", "getMenuItemId$react_native_screens_debug", "()I", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "", "onResume", "onPause", "onStop", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsScreenFragment extends Fragment {
    private final int menuItemId;
    private final TabsScreen tabsScreen;

    /* JADX INFO: renamed from: getTabsScreen$react_native_screens_debug, reason: from getter */
    public final TabsScreen getTabsScreen() {
        return this.tabsScreen;
    }

    public TabsScreenFragment(TabsScreen tabsScreen) {
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        this.tabsScreen = tabsScreen;
        this.menuItemId = ViewIdGenerator.INSTANCE.generateViewId();
    }

    public final String getRequireScreenKey$react_native_screens_debug() {
        return this.tabsScreen.getRequireScreenKey$react_native_screens_debug();
    }

    public final boolean isPreventNativeSelectionEnabled$react_native_screens_debug() {
        return this.tabsScreen.getPreventNativeSelection();
    }

    /* JADX INFO: renamed from: getMenuItemId$react_native_screens_debug, reason: from getter */
    public final int getMenuItemId() {
        return this.menuItemId;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.tabsScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        this.tabsScreen.getEventEmitter$react_native_screens_debug().emitOnWillAppear();
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        this.tabsScreen.getEventEmitter$react_native_screens_debug().emitOnDidAppear();
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.tabsScreen.getEventEmitter$react_native_screens_debug().emitOnWillDisappear();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        this.tabsScreen.getEventEmitter$react_native_screens_debug().emitOnDidDisappear();
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.tabsScreen.onFragmentConfigurationChange$react_native_screens_debug(this, newConfig);
    }
}
