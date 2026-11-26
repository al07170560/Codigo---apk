package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: TabsScreenDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenDelegate;", "", "onAppearanceChanged", "", "tabsScreen", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "onMenuItemAttributesChange", "onItemSizeChange", "onFragmentConfigurationChange", "config", "Landroid/content/res/Configuration;", "getFragmentForTabsScreen", "Landroidx/fragment/app/Fragment;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TabsScreenDelegate {
    Fragment getFragmentForTabsScreen(TabsScreen tabsScreen);

    void onAppearanceChanged(TabsScreen tabsScreen);

    void onFragmentConfigurationChange(TabsScreen tabsScreen, Configuration config);

    void onItemSizeChange(TabsScreen tabsScreen);

    void onMenuItemAttributesChange(TabsScreen tabsScreen);
}
