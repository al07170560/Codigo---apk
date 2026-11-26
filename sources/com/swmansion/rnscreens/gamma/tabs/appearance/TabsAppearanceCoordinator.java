package com.swmansion.rnscreens.gamma.tabs.appearance;

import android.content.Context;
import android.view.MenuItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.swmansion.rnscreens.gamma.tabs.container.TabsContainer;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsAppearanceCoordinator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u000e\u001a\u00020\fH\u0000¢\u0006\u0002\b\u000fJ\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\r\u0010\u0013\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\"\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\fH\u0002J7\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\fH\u0000¢\u0006\u0002\b$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\r¨\u0006%"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearanceCoordinator;", "", "bottomNavigationView", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "tabsScreenFragments", "", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenFragment;", "<init>", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;Ljava/util/List;)V", "appearanceApplicator", "Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearanceApplicator;", "appliedIconBoxDp", "", "Ljava/lang/Float;", "resolveIconBoxDp", "resolveIconBoxDp$react_native_screens_debug", "invalidateMenuItemIcons", "", "invalidateMenuItemIcons$react_native_screens_debug", "invalidateRebuiltMenuItems", "invalidateRebuiltMenuItems$react_native_screens_debug", "updateTabAppearance", "context", "Landroid/content/Context;", "tabsContainer", "Lcom/swmansion/rnscreens/gamma/tabs/container/TabsContainer;", "updateMenuItems", "tabsAppearance", "Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "iconBoxDp", "updateMenuItemAppearance", "menuItem", "Landroid/view/MenuItem;", "tabsScreen", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "appearance", "updateMenuItemAppearance$react_native_screens_debug", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsAppearanceCoordinator {
    private final TabsAppearanceApplicator appearanceApplicator;
    private Float appliedIconBoxDp;
    private final BottomNavigationView bottomNavigationView;
    private final List<TabsScreenFragment> tabsScreenFragments;

    public TabsAppearanceCoordinator(BottomNavigationView bottomNavigationView, List<TabsScreenFragment> tabsScreenFragments) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "bottomNavigationView");
        Intrinsics.checkNotNullParameter(tabsScreenFragments, "tabsScreenFragments");
        this.bottomNavigationView = bottomNavigationView;
        this.tabsScreenFragments = tabsScreenFragments;
        this.appearanceApplicator = new TabsAppearanceApplicator(this.bottomNavigationView);
    }

    public final float resolveIconBoxDp$react_native_screens_debug() {
        if (this.tabsScreenFragments.isEmpty()) {
            return this.appearanceApplicator.getDefaultIconSizeDp$react_native_screens_debug();
        }
        float largestIconDp = 0.0f;
        float tallestIndicatorDp = 0.0f;
        float shortestIndicatorDp = Float.MAX_VALUE;
        Iterable $this$forEach$iv = this.tabsScreenFragments;
        for (Object element$iv : $this$forEach$iv) {
            TabsScreenFragment it = (TabsScreenFragment) element$iv;
            largestIconDp = Math.max(largestIconDp, this.appearanceApplicator.effectiveIconSizeDp$react_native_screens_debug(it.getTabsScreen()));
            float indicatorHeightDp = this.appearanceApplicator.effectiveIndicatorHeightDp$react_native_screens_debug(it.getTabsScreen());
            tallestIndicatorDp = Math.max(tallestIndicatorDp, indicatorHeightDp);
            shortestIndicatorDp = Math.min(shortestIndicatorDp, indicatorHeightDp);
        }
        boolean unevenIndicatorsOutgrowIcons = false;
        if (tallestIndicatorDp > largestIconDp) {
            if (!(tallestIndicatorDp == shortestIndicatorDp)) {
                unevenIndicatorsOutgrowIcons = true;
            }
        }
        return unevenIndicatorsOutgrowIcons ? tallestIndicatorDp : largestIconDp;
    }

    public final void invalidateMenuItemIcons$react_native_screens_debug() {
        Iterable $this$forEach$iv = this.tabsScreenFragments;
        for (Object element$iv : $this$forEach$iv) {
            TabsScreenFragment it = (TabsScreenFragment) element$iv;
            it.getTabsScreen().setMenuItemIconInvalidated$react_native_screens_debug(true);
        }
    }

    public final void invalidateRebuiltMenuItems$react_native_screens_debug() {
        invalidateMenuItemIcons$react_native_screens_debug();
        Iterable $this$forEach$iv = this.tabsScreenFragments;
        for (Object element$iv : $this$forEach$iv) {
            TabsScreenFragment it = (TabsScreenFragment) element$iv;
            it.getTabsScreen().setMenuItemActiveIndicatorInvalidated$react_native_screens_debug(true);
            it.getTabsScreen().setAppliedActiveIndicatorWidthPx$react_native_screens_debug(null);
            it.getTabsScreen().setAppliedActiveIndicatorHeightPx$react_native_screens_debug(null);
        }
    }

    public final void updateTabAppearance(Context context, TabsContainer tabsContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabsContainer, "tabsContainer");
        TabsAppearance selectedTabAppearance = tabsContainer.getSelectedTab$react_native_screens_debug().getTabsScreen().getAppearance$react_native_screens_debug();
        float iconBoxDp = resolveIconBoxDp$react_native_screens_debug();
        if (!Intrinsics.areEqual(iconBoxDp, this.appliedIconBoxDp)) {
            this.appliedIconBoxDp = Float.valueOf(iconBoxDp);
            invalidateMenuItemIcons$react_native_screens_debug();
        }
        this.appearanceApplicator.applyIconBox(iconBoxDp);
        this.appearanceApplicator.updateSharedAppearance(context, selectedTabAppearance, tabsContainer.getTabBarHidden$react_native_screens_debug());
        updateMenuItems(context, selectedTabAppearance, iconBoxDp);
        this.appearanceApplicator.updateFontStyles(context, selectedTabAppearance);
    }

    private final void updateMenuItems(Context context, TabsAppearance tabsAppearance, float iconBoxDp) {
        Iterable $this$forEach$iv = this.tabsScreenFragments;
        for (Object element$iv : $this$forEach$iv) {
            TabsScreenFragment fragment = (TabsScreenFragment) element$iv;
            int menuItemId = fragment.getMenuItemId();
            MenuItem menuItem = this.bottomNavigationView.getMenu().findItem(menuItemId);
            if (menuItem == null) {
                throw new IllegalStateException(("[RNScreens] Missing MenuItem for id: " + menuItemId).toString());
            }
            updateMenuItemAppearance$react_native_screens_debug(context, menuItem, fragment.getTabsScreen(), tabsAppearance, iconBoxDp);
        }
    }

    public final void updateMenuItemAppearance$react_native_screens_debug(Context context, MenuItem menuItem, TabsScreen tabsScreen, TabsAppearance appearance, float iconBoxDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        this.appearanceApplicator.updateMenuItemAppearance(menuItem, tabsScreen, iconBoxDp);
        this.appearanceApplicator.updateBadgeAppearance$react_native_screens_debug(context, menuItem, tabsScreen, appearance);
    }
}
