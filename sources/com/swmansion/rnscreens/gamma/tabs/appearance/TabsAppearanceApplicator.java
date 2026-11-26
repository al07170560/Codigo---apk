package com.swmansion.rnscreens.gamma.tabs.appearance;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.PixelUtil;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen;
import com.swmansion.rnscreens.utils.ColorUtilsKt;
import com.swmansion.rnscreens.utils.DimensionUtilsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TabsAppearanceApplicator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 62\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007J\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001cJ\u0015\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001eJ\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\fH\u0003J$\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J \u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020 J\u0018\u00101\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/J\u001e\u00102\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0007J/\u00103\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010/H\u0000¢\u0006\u0002\b5R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\tR\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010*¨\u00067"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearanceApplicator;", "", "bottomNavigationView", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "<init>", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V", "defaultIconSizeDp", "", "getDefaultIconSizeDp$react_native_screens_debug", "()F", "effectiveIconSizeDp", "tabsScreen", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "effectiveIconSizeDp$react_native_screens_debug", "applyIconBox", "", "iconBoxDp", "defaultIndicatorWidthPx", "", "getDefaultIndicatorWidthPx", "()I", "defaultIndicatorHeightPx", "getDefaultIndicatorHeightPx", "autoIndicatorHorizontalPaddingDp", "getAutoIndicatorHorizontalPaddingDp", "autoIndicatorVerticalPaddingDp", "getAutoIndicatorVerticalPaddingDp", "effectiveIndicatorWidthDp", "effectiveIndicatorWidthDp$react_native_screens_debug", "effectiveIndicatorHeightDp", "effectiveIndicatorHeightDp$react_native_screens_debug", "applyActiveIndicatorSize", "", "menuItem", "Landroid/view/MenuItem;", "sizeIcon", "Landroid/graphics/drawable/Drawable;", "icon", "effectiveDp", "states", "", "", "[[I", "updateSharedAppearance", "context", "Landroid/content/Context;", "tabBarAppearance", "Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "isTabBarHidden", "updateFontStyles", "updateMenuItemAppearance", "updateBadgeAppearance", "appearance", "updateBadgeAppearance$react_native_screens_debug", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsAppearanceApplicator {
    public static final String TAG = "TabsAppearanceApplicator";
    private final BottomNavigationView bottomNavigationView;
    private final int[][] states;

    public TabsAppearanceApplicator(BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "bottomNavigationView");
        this.bottomNavigationView = bottomNavigationView;
        this.states = new int[][]{new int[]{-16842910}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_focused}, new int[0]};
    }

    public final float getDefaultIconSizeDp$react_native_screens_debug() {
        return DimensionUtilsKt.pxToDp(this.bottomNavigationView, this.bottomNavigationView.getResources().getDimension(com.google.android.material.R.dimen.mtrl_navigation_bar_item_default_icon_size));
    }

    public final float effectiveIconSizeDp$react_native_screens_debug(TabsScreen tabsScreen) {
        Float tabBarItemIconSize;
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        TabsAppearance appearance$react_native_screens_debug = tabsScreen.getAppearance$react_native_screens_debug();
        if (appearance$react_native_screens_debug != null && (tabBarItemIconSize = appearance$react_native_screens_debug.getTabBarItemIconSize()) != null) {
            float it = tabBarItemIconSize.floatValue();
            if (!(it > 0.0f)) {
                tabBarItemIconSize = null;
            }
            if (tabBarItemIconSize != null) {
                return tabBarItemIconSize.floatValue();
            }
        }
        return getDefaultIconSizeDp$react_native_screens_debug();
    }

    public final void applyIconBox(float iconBoxDp) {
        int iconBoxPx = (int) DimensionUtilsKt.dpToPx(this.bottomNavigationView, iconBoxDp);
        if (this.bottomNavigationView.getItemIconSize() != iconBoxPx) {
            this.bottomNavigationView.setItemIconSize(iconBoxPx);
        }
    }

    private final int getDefaultIndicatorWidthPx() {
        return this.bottomNavigationView.getResources().getDimensionPixelSize(com.google.android.material.R.dimen.m3_bottom_nav_item_active_indicator_width);
    }

    private final int getDefaultIndicatorHeightPx() {
        return this.bottomNavigationView.getResources().getDimensionPixelSize(com.google.android.material.R.dimen.m3_bottom_nav_item_active_indicator_height);
    }

    private final float getAutoIndicatorHorizontalPaddingDp() {
        return DimensionUtilsKt.pxToDp(this.bottomNavigationView, getDefaultIndicatorWidthPx()) - getDefaultIconSizeDp$react_native_screens_debug();
    }

    private final float getAutoIndicatorVerticalPaddingDp() {
        return DimensionUtilsKt.pxToDp(this.bottomNavigationView, getDefaultIndicatorHeightPx()) - getDefaultIconSizeDp$react_native_screens_debug();
    }

    public final float effectiveIndicatorWidthDp$react_native_screens_debug(TabsScreen tabsScreen) {
        Float tabBarItemActiveIndicatorWidth;
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        TabsAppearance appearance$react_native_screens_debug = tabsScreen.getAppearance$react_native_screens_debug();
        if (appearance$react_native_screens_debug != null && (tabBarItemActiveIndicatorWidth = appearance$react_native_screens_debug.getTabBarItemActiveIndicatorWidth()) != null) {
            float it = tabBarItemActiveIndicatorWidth.floatValue();
            if (!(it > 0.0f)) {
                tabBarItemActiveIndicatorWidth = null;
            }
            if (tabBarItemActiveIndicatorWidth != null) {
                return tabBarItemActiveIndicatorWidth.floatValue();
            }
        }
        return effectiveIconSizeDp$react_native_screens_debug(tabsScreen) + getAutoIndicatorHorizontalPaddingDp();
    }

    public final float effectiveIndicatorHeightDp$react_native_screens_debug(TabsScreen tabsScreen) {
        Float tabBarItemActiveIndicatorHeight;
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        TabsAppearance appearance$react_native_screens_debug = tabsScreen.getAppearance$react_native_screens_debug();
        if (appearance$react_native_screens_debug != null && (tabBarItemActiveIndicatorHeight = appearance$react_native_screens_debug.getTabBarItemActiveIndicatorHeight()) != null) {
            float it = tabBarItemActiveIndicatorHeight.floatValue();
            if (!(it > 0.0f)) {
                tabBarItemActiveIndicatorHeight = null;
            }
            if (tabBarItemActiveIndicatorHeight != null) {
                return tabBarItemActiveIndicatorHeight.floatValue();
            }
        }
        return effectiveIconSizeDp$react_native_screens_debug(tabsScreen) + getAutoIndicatorVerticalPaddingDp();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    private final boolean applyActiveIndicatorSize(MenuItem menuItem, TabsScreen tabsScreen) {
        boolean isAlreadyApplied;
        Object element$iv;
        View it;
        int widthPx = (int) DimensionUtilsKt.dpToPx(this.bottomNavigationView, effectiveIndicatorWidthDp$react_native_screens_debug(tabsScreen));
        int heightPx = (int) DimensionUtilsKt.dpToPx(this.bottomNavigationView, effectiveIndicatorHeightDp$react_native_screens_debug(tabsScreen));
        Integer appliedActiveIndicatorWidthPx = tabsScreen.getAppliedActiveIndicatorWidthPx();
        if (appliedActiveIndicatorWidthPx == null) {
            appliedActiveIndicatorWidthPx = Integer.valueOf(getDefaultIndicatorWidthPx());
        }
        if (widthPx != appliedActiveIndicatorWidthPx.intValue()) {
            isAlreadyApplied = false;
        } else {
            Integer appliedActiveIndicatorHeightPx = tabsScreen.getAppliedActiveIndicatorHeightPx();
            if (appliedActiveIndicatorHeightPx == null) {
                appliedActiveIndicatorHeightPx = Integer.valueOf(getDefaultIndicatorHeightPx());
            }
            if (heightPx == appliedActiveIndicatorHeightPx.intValue()) {
                isAlreadyApplied = true;
            } else {
                isAlreadyApplied = false;
            }
        }
        if (isAlreadyApplied) {
            return true;
        }
        ViewGroup menuViewGroup = this.bottomNavigationView.getMenuViewGroup();
        Intrinsics.checkNotNullExpressionValue(menuViewGroup, "getMenuViewGroup(...)");
        Iterator<View> it2 = ViewGroupKt.getChildren(menuViewGroup).iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (View) element$iv;
        } while (!(it.getId() == menuItem.getItemId()));
        NavigationBarItemView itemView = element$iv instanceof NavigationBarItemView ? (NavigationBarItemView) element$iv : null;
        if (itemView == null) {
            return false;
        }
        itemView.setActiveIndicatorWidth(widthPx);
        itemView.setActiveIndicatorHeight(heightPx);
        tabsScreen.setAppliedActiveIndicatorWidthPx$react_native_screens_debug(Integer.valueOf(widthPx));
        tabsScreen.setAppliedActiveIndicatorHeightPx$react_native_screens_debug(Integer.valueOf(heightPx));
        return true;
    }

    private final Drawable sizeIcon(Drawable icon, float effectiveDp, float iconBoxDp) {
        int larger;
        int insetPx;
        if (icon != null && effectiveDp < iconBoxDp && (larger = Math.max(icon.getIntrinsicWidth(), icon.getIntrinsicHeight())) > 0 && (insetPx = (int) ((larger * (iconBoxDp - effectiveDp)) / (2.0f * effectiveDp))) > 0) {
            return new InsetDrawable(icon, insetPx);
        }
        return icon;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:95:0x015f  */
    public final void updateSharedAppearance(Context context, TabsAppearance tabBarAppearance, boolean isTabBarHidden) {
        int visibilityMode;
        Boolean tabBarItemActiveIndicatorEnabled;
        Integer tabBarItemActiveIndicatorColor;
        Integer tabBarItemRippleColor;
        ItemStateAppearance normal;
        Integer tabBarItemIconColor;
        ItemStateAppearance selected;
        Integer tabBarItemIconColor2;
        ItemStateAppearance focused;
        Integer tabBarItemIconColor3;
        ItemStateAppearance disabled;
        Integer tabBarItemIconColor4;
        ItemStateAppearance normal2;
        Integer tabBarItemTitleFontColor;
        ItemStateAppearance selected2;
        Integer tabBarItemTitleFontColor2;
        ItemStateAppearance focused2;
        Integer tabBarItemTitleFontColor3;
        ItemStateAppearance disabled2;
        Integer tabBarItemTitleFontColor4;
        Integer tabBarBackgroundColor;
        Intrinsics.checkNotNullParameter(context, "context");
        View $this$isVisible$iv = this.bottomNavigationView;
        boolean value$iv = !isTabBarHidden;
        $this$isVisible$iv.setVisibility(value$iv ? 0 : 8);
        this.bottomNavigationView.setBackgroundColor((tabBarAppearance == null || (tabBarBackgroundColor = tabBarAppearance.getTabBarBackgroundColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorSurfaceContainer, 0, 4, null) : tabBarBackgroundColor.intValue());
        int fontDisabledColor = (tabBarAppearance == null || (disabled2 = tabBarAppearance.getDisabled()) == null || (tabBarItemTitleFontColor4 = disabled2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemTitleFontColor4.intValue();
        int fontFocusedColor = (tabBarAppearance == null || (focused2 = tabBarAppearance.getFocused()) == null || (tabBarItemTitleFontColor3 = focused2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemTitleFontColor3.intValue();
        int fontSelectedColor = (tabBarAppearance == null || (selected2 = tabBarAppearance.getSelected()) == null || (tabBarItemTitleFontColor2 = selected2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurface, 0, 4, null) : tabBarItemTitleFontColor2.intValue();
        int fontNormalColor = (tabBarAppearance == null || (normal2 = tabBarAppearance.getNormal()) == null || (tabBarItemTitleFontColor = normal2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorSecondary, 0, 4, null) : tabBarItemTitleFontColor.intValue();
        int[] fontColors = {fontDisabledColor, fontSelectedColor, fontFocusedColor, fontNormalColor};
        this.bottomNavigationView.setItemTextColor(new ColorStateList(this.states, fontColors));
        int iconDisabledColor = (tabBarAppearance == null || (disabled = tabBarAppearance.getDisabled()) == null || (tabBarItemIconColor4 = disabled.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemIconColor4.intValue();
        int iconFocusedColor = (tabBarAppearance == null || (focused = tabBarAppearance.getFocused()) == null || (tabBarItemIconColor3 = focused.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemIconColor3.intValue();
        int iconSelectedColor = (tabBarAppearance == null || (selected = tabBarAppearance.getSelected()) == null || (tabBarItemIconColor2 = selected.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSecondaryContainer, 0, 4, null) : tabBarItemIconColor2.intValue();
        int iconNormalColor = (tabBarAppearance == null || (normal = tabBarAppearance.getNormal()) == null || (tabBarItemIconColor = normal.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemIconColor.intValue();
        int[] iconColors = {iconDisabledColor, iconSelectedColor, iconFocusedColor, iconNormalColor};
        this.bottomNavigationView.setItemIconTintList(new ColorStateList(this.states, iconColors));
        String tabBarItemLabelVisibilityMode = tabBarAppearance != null ? tabBarAppearance.getTabBarItemLabelVisibilityMode() : null;
        if (tabBarItemLabelVisibilityMode != null) {
            switch (tabBarItemLabelVisibilityMode) {
                case "labeled":
                    visibilityMode = 1;
                    break;
                case "selected":
                    visibilityMode = 0;
                    break;
                case "unlabeled":
                    visibilityMode = 2;
                    break;
                default:
                    visibilityMode = -1;
                    break;
            }
        } else {
            visibilityMode = -1;
        }
        this.bottomNavigationView.setLabelVisibilityMode(visibilityMode);
        int rippleColor = (tabBarAppearance == null || (tabBarItemRippleColor = tabBarAppearance.getTabBarItemRippleColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.itemRippleColor, 0, 4, null) : tabBarItemRippleColor.intValue();
        this.bottomNavigationView.setItemRippleColor(ColorStateList.valueOf(rippleColor));
        int activeIndicatorColor = (tabBarAppearance == null || (tabBarItemActiveIndicatorColor = tabBarAppearance.getTabBarItemActiveIndicatorColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorSecondaryContainer, 0, 4, null) : tabBarItemActiveIndicatorColor.intValue();
        this.bottomNavigationView.setItemActiveIndicatorEnabled((tabBarAppearance == null || (tabBarItemActiveIndicatorEnabled = tabBarAppearance.getTabBarItemActiveIndicatorEnabled()) == null) ? true : tabBarItemActiveIndicatorEnabled.booleanValue());
        this.bottomNavigationView.setItemActiveIndicatorColor(ColorStateList.valueOf(activeIndicatorColor));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
    public final void updateFontStyles(Context context, TabsAppearance tabBarAppearance) {
        String tabBarItemTitleFontWeight;
        Integer intOrNull;
        String tabBarItemTitleFontFamily;
        float it;
        float largeFontSize;
        Float tabBarItemTitleLargeLabelFontSize;
        Float tabBarItemTitleSmallLabelFontSize;
        Intrinsics.checkNotNullParameter(context, "context");
        View childAt = this.bottomNavigationView.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup bottomNavigationMenuView = (ViewGroup) childAt;
        for (View menuItem : ViewGroupKt.getChildren(bottomNavigationMenuView)) {
            TextView largeLabel = (TextView) menuItem.findViewById(com.google.android.material.R.id.navigation_bar_item_large_label_view);
            TextView smallLabel = (TextView) menuItem.findViewById(com.google.android.material.R.id.navigation_bar_item_small_label_view);
            boolean isFontStyleItalic = Intrinsics.areEqual(tabBarAppearance != null ? tabBarAppearance.getTabBarItemTitleFontStyle() : null, "italic");
            int fontWeight = Intrinsics.areEqual(tabBarAppearance != null ? tabBarAppearance.getTabBarItemTitleFontWeight() : null, "bold") ? ReactFontManager.TypefaceStyle.BOLD : (tabBarAppearance == null || (tabBarItemTitleFontWeight = tabBarAppearance.getTabBarItemTitleFontWeight()) == null || (intOrNull = StringsKt.toIntOrNull(tabBarItemTitleFontWeight)) == null) ? 400 : intOrNull.intValue();
            ReactFontManager companion = ReactFontManager.INSTANCE.getInstance();
            if (tabBarAppearance == null || (tabBarItemTitleFontFamily = tabBarAppearance.getTabBarItemTitleFontFamily()) == null) {
                tabBarItemTitleFontFamily = "";
            }
            Typeface fontFamily = companion.getTypeface(tabBarItemTitleFontFamily, fontWeight, isFontStyleItalic, context.getAssets());
            if (tabBarAppearance == null || (tabBarItemTitleSmallLabelFontSize = tabBarAppearance.getTabBarItemTitleSmallLabelFontSize()) == null) {
                it = context.getResources().getDimension(com.google.android.material.R.dimen.design_bottom_navigation_text_size);
            } else {
                float it2 = tabBarItemTitleSmallLabelFontSize.floatValue();
                if (!(it2 > 0.0f)) {
                    tabBarItemTitleSmallLabelFontSize = null;
                }
                if (tabBarItemTitleSmallLabelFontSize != null) {
                    float it3 = tabBarItemTitleSmallLabelFontSize.floatValue();
                    it = PixelUtil.toPixelFromSP$default(it3, 0.0f, 2, null);
                } else {
                    it = context.getResources().getDimension(com.google.android.material.R.dimen.design_bottom_navigation_text_size);
                }
            }
            if (tabBarAppearance == null || (tabBarItemTitleLargeLabelFontSize = tabBarAppearance.getTabBarItemTitleLargeLabelFontSize()) == null) {
                largeFontSize = context.getResources().getDimension(com.google.android.material.R.dimen.design_bottom_navigation_text_size);
            } else {
                float it4 = tabBarItemTitleLargeLabelFontSize.floatValue();
                if (!(it4 > 0.0f)) {
                    tabBarItemTitleLargeLabelFontSize = null;
                }
                if (tabBarItemTitleLargeLabelFontSize != null) {
                    float it5 = tabBarItemTitleLargeLabelFontSize.floatValue();
                    largeFontSize = PixelUtil.toPixelFromSP$default(it5, 0.0f, 2, null);
                } else {
                    largeFontSize = context.getResources().getDimension(com.google.android.material.R.dimen.design_bottom_navigation_text_size);
                }
            }
            smallLabel.setTextSize(0, it);
            smallLabel.setTypeface(fontFamily);
            largeLabel.setTextSize(0, largeFontSize);
            largeLabel.setTypeface(fontFamily);
        }
    }

    public final void updateMenuItemAppearance(MenuItem menuItem, TabsScreen tabsScreen, float iconBoxDp) {
        StateListDrawable stateListDrawable;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        if (!Intrinsics.areEqual(menuItem.getTitle(), tabsScreen.getTabTitle())) {
            menuItem.setTitle(tabsScreen.getTabTitle());
        }
        if (tabsScreen.getIsMenuItemIconInvalidated()) {
            tabsScreen.setMenuItemIconInvalidated$react_native_screens_debug(false);
            float effectiveDp = effectiveIconSizeDp$react_native_screens_debug(tabsScreen);
            Drawable iconDrawable = sizeIcon(tabsScreen.getIcon().getDrawable(), effectiveDp, iconBoxDp);
            Drawable selectedIconDrawable = sizeIcon(tabsScreen.getSelectedIcon().getDrawable(), effectiveDp, iconBoxDp);
            if (selectedIconDrawable != null && iconDrawable != null) {
                StateListDrawable $this$updateMenuItemAppearance_u24lambda_u248 = new StateListDrawable();
                $this$updateMenuItemAppearance_u24lambda_u248.addState(new int[]{R.attr.state_checked}, selectedIconDrawable.mutate());
                $this$updateMenuItemAppearance_u24lambda_u248.addState(new int[0], iconDrawable.mutate());
                stateListDrawable = $this$updateMenuItemAppearance_u24lambda_u248;
            } else {
                stateListDrawable = iconDrawable;
            }
            menuItem.setIcon(stateListDrawable);
        }
        if (tabsScreen.getIsMenuItemActiveIndicatorInvalidated() && applyActiveIndicatorSize(menuItem, tabsScreen)) {
            tabsScreen.setMenuItemActiveIndicatorInvalidated$react_native_screens_debug(false);
        }
    }

    public final void updateBadgeAppearance$react_native_screens_debug(Context context, MenuItem menuItem, TabsScreen tabsScreen, TabsAppearance appearance) {
        Integer tabBarItemBadgeBackgroundColor;
        Integer tabBarItemBadgeTextColor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        int menuItemId = menuItem.getItemId();
        String badgeValue = tabsScreen.getBadgeValue();
        if (badgeValue == null) {
            BadgeDrawable badge = this.bottomNavigationView.getBadge(menuItemId);
            if (badge != null) {
                badge.setVisible(false);
                return;
            }
            return;
        }
        Integer badgeValueNumber = StringsKt.toIntOrNull(badgeValue);
        BadgeDrawable badge2 = this.bottomNavigationView.getOrCreateBadge(menuItemId);
        Intrinsics.checkNotNullExpressionValue(badge2, "getOrCreateBadge(...)");
        badge2.setVisible(true);
        badge2.clearText();
        badge2.clearNumber();
        if (badgeValueNumber != null) {
            badge2.setNumber(badgeValueNumber.intValue());
        } else if (!Intrinsics.areEqual(badgeValue, "")) {
            badge2.setText(badgeValue);
        }
        badge2.setBadgeTextColor((appearance == null || (tabBarItemBadgeTextColor = appearance.getTabBarItemBadgeTextColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnError, 0, 4, null) : tabBarItemBadgeTextColor.intValue());
        badge2.setBackgroundColor((appearance == null || (tabBarItemBadgeBackgroundColor = appearance.getTabBarItemBadgeBackgroundColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, androidx.appcompat.R.attr.colorError, 0, 4, null) : tabBarItemBadgeBackgroundColor.intValue());
    }
}
