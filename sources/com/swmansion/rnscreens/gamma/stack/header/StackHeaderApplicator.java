package com.swmansion.rnscreens.gamma.stack.header;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.swmansion.rnscreens.ext.ViewExtKt;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigurationProviding;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubview;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewProviding;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarFieldUpdate;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarFieldUpdateKt;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuConfig;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuElementConfig;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuElementOptions;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuGroupConfig;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuGroupMetadata;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuItemConfig;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuItemShowAsAction;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuItemType;
import com.swmansion.rnscreens.utils.DrawableUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: StackHeaderApplicator.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0000\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ,\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u001bJ\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ2\u0010\u001d\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0006\u0010\"\u001a\u00020#J\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0006\u0010\"\u001a\u00020#J\u000e\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020#J\u000e\u0010'\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#JL\u0010(\u001a\u00020\r2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020 0-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020!0\u001bH\u0002J2\u00100\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020!0\u001bH\u0002JR\u00102\u001a\u00020\r2\u0006\u0010\n\u001a\u00020#2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0-2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00190-2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 060-H\u0002J\u0092\u0001\u00107\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020 0\u001f2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0006\u00109\u001a\u00020\u001926\u0010:\u001a2\u0012\u0013\u0012\u00110 ¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110?¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\r0;JH\u0010A\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010B\u001a\u00020C2\u0006\u0010\"\u001a\u00020#2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001fH\u0002J2\u0010D\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020F0*2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001fH\u0002J\u0018\u0010G\u001a\u00020\r2\u0006\u0010@\u001a\u00020?2\u0006\u0010H\u001a\u00020IH\u0002J2\u0010J\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00172\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0006\u0010>\u001a\u00020 2\u0006\u0010K\u001a\u00020LJ \u0010M\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010@\u001a\u00020?2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010N\u001a\u00020!2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010O\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\n\u0010P\u001a\u0004\u0018\u00010QH\u0002J \u0010R\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u0010\u0010S\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\f\u0010T\u001a\u00020L*\u00020IH\u0002J\u0012\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010@\u001a\u00020?2\u0006\u0010K\u001a\u00020LH\u0002J\u001b\u0010X\u001a\u0004\u0018\u00010!*\u00020V2\u0006\u0010Y\u001a\u00020ZH\u0002¢\u0006\u0002\u0010[R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderApplicator;", "", "wrappedContext", "Landroidx/appcompat/view/ContextThemeWrapper;", "<init>", "(Landroidx/appcompat/view/ContextThemeWrapper;)V", "rebuild", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout;", "coordinatorLayout", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderCoordinatorLayout;", "config", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfigurationProviding;", "populateAppBar", "", "appBar", "populateTitleOrCenter", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "populateBackground", "createManagedTitleView", "Landroidx/appcompat/widget/AppCompatTextView;", "applyTitle", "applyBackButton", "Lcom/google/android/material/appbar/MaterialToolbar;", "canNavigateBack", "", "onNavigationIconClick", "Lkotlin/Function0;", "applyScrollFlags", "generateToolbarMenuItemMappings", "Lkotlin/Pair;", "", "", "", "menuConfig", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuConfig;", "generateToolbarMenuGroupMappings", "computeGroupMetadata", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuGroupMetadata;", "validateRadioInitialSelection", "assignElementIds", "elements", "", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementConfig;", "forwardIdMap", "", "reverseIdMap", "nextId", "assignGroupIds", "forwardMap", "collectGroupMetadata", "itemGroupMap", "groupSingleSelection", "groupMemberItems", "", "rebuildToolbarMenu", "forwardGroupIdMap", "groupDividerEnabled", "onItemClicked", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "id", "Landroid/view/MenuItem;", "menuItem", "addElements", "menu", "Landroid/view/Menu;", "configureGroupCheckability", "groups", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuGroupConfig;", "applyCheckability", "itemConfig", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemConfig;", "updateToolbarMenuElement", "options", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementOptions;", "applyMenuElementOptions", "computeScrollFlags", "warnInvalidScrollFlagCombinations", "resolveDefaultBackButtonIcon", "Landroid/graphics/drawable/Drawable;", "maybeApplyRTLCollapsingToolbarLayoutWorkaround", "moveDummyViewToFront", "toOptions", "resolveBackButtonTintList", "Landroid/content/res/ColorStateList;", "getResolvedIconTintList", "resolvedColorOrNull", "stateSet", "", "(Landroid/content/res/ColorStateList;[I)Ljava/lang/Integer;", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackHeaderApplicator {
    private static final int SENTINEL_A = 1;
    private static final int SENTINEL_B = 2;
    private static final String TAG = "StackHeaderApplicator";
    private final ContextThemeWrapper wrappedContext;

    /* JADX INFO: compiled from: StackHeaderApplicator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StackHeaderToolbarMenuItemType.values().length];
            try {
                iArr[StackHeaderToolbarMenuItemType.TOGGLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[StackHeaderToolbarMenuItemType.AUTOMATIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[StackHeaderToolbarMenuItemType.ACTION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public StackHeaderApplicator(ContextThemeWrapper wrappedContext) {
        Intrinsics.checkNotNullParameter(wrappedContext, "wrappedContext");
        this.wrappedContext = wrappedContext;
    }

    public final StackHeaderAppBarLayout rebuild(StackHeaderCoordinatorLayout coordinatorLayout, StackHeaderConfigurationProviding config) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(config, "config");
        StackHeaderAppBarLayout appBar = StackHeaderAppBarLayout.INSTANCE.create(this.wrappedContext, config.getType());
        if (config.getTransparent()) {
            coordinatorLayout.removeContentBehavior$react_native_screens_debug();
            coordinatorLayout.addView(appBar);
        } else {
            coordinatorLayout.addView(appBar, 0);
            coordinatorLayout.setContentBehavior$react_native_screens_debug();
        }
        appBar.requestApplyInsets();
        populateAppBar(appBar, config);
        maybeApplyRTLCollapsingToolbarLayoutWorkaround(coordinatorLayout, config, appBar);
        appBar.getToolbar().requestLayout();
        return appBar;
    }

    private final void populateAppBar(StackHeaderAppBarLayout appBar, StackHeaderConfigurationProviding config) {
        MaterialToolbar toolbar = appBar.getToolbar();
        StackHeaderSubviewProviding it = config.getLeadingSubview();
        if (it != null) {
            ViewExtKt.detachFromCurrentParent(it.getView());
            toolbar.addView(it.getView(), new Toolbar.LayoutParams(-2, -2, GravityCompat.START));
        }
        StackHeaderSubviewProviding it2 = config.getTrailingSubview();
        if (it2 != null) {
            ViewExtKt.detachFromCurrentParent(it2.getView());
            toolbar.addView(it2.getView(), new Toolbar.LayoutParams(-2, -2, GravityCompat.END));
        }
        populateTitleOrCenter(appBar, toolbar, config);
        populateBackground(appBar, config);
    }

    private final void populateTitleOrCenter(StackHeaderAppBarLayout appBar, Toolbar toolbar, StackHeaderConfigurationProviding config) {
        StackHeaderSubviewProviding centerSubview = config.getCenterSubview();
        if (centerSubview != null) {
            if (appBar instanceof StackHeaderAppBarLayout.Small) {
                ViewExtKt.detachFromCurrentParent(centerSubview.getView());
                toolbar.addView(centerSubview.getView(), new Toolbar.LayoutParams(-2, -2, 1));
                return;
            } else {
                Log.e(TAG, "[RNScreens] Center subview is supported only for small header type.");
                return;
            }
        }
        if (appBar instanceof StackHeaderAppBarLayout.Small) {
            AppCompatTextView titleView = createManagedTitleView(toolbar);
            ((StackHeaderAppBarLayout.Small) appBar).setManagedTitleView$react_native_screens_debug(titleView);
            int index = config.isRTL() ? 0 : -1;
            toolbar.addView(titleView, index, new Toolbar.LayoutParams(-2, -2, GravityCompat.START));
        }
    }

    private final void populateBackground(StackHeaderAppBarLayout appBar, StackHeaderConfigurationProviding config) {
        StackHeaderSubviewProviding backgroundSubview = config.getBackgroundSubview();
        if (backgroundSubview == null) {
            return;
        }
        if (!(appBar instanceof StackHeaderAppBarLayout.Collapsing)) {
            Log.e(TAG, "[RNScreens] Background subview is supported only for collapsing header types (medium, large).");
            return;
        }
        ViewExtKt.detachFromCurrentParent(backgroundSubview.getView());
        FrameLayout $this$populateBackground_u24lambda_u242 = new FrameLayout(((StackHeaderAppBarLayout.Collapsing) appBar).getContext());
        $this$populateBackground_u24lambda_u242.setFitsSystemWindows(true);
        $this$populateBackground_u24lambda_u242.addView(backgroundSubview.getView(), new FrameLayout.LayoutParams(-1, -1));
        CollapsingToolbarLayout.LayoutParams $this$populateBackground_u24lambda_u243 = new CollapsingToolbarLayout.LayoutParams(-1, -1);
        $this$populateBackground_u24lambda_u243.setCollapseMode(backgroundSubview.getCollapseMode().toNativeCollapseMode$react_native_screens_debug());
        Unit unit = Unit.INSTANCE;
        ((StackHeaderAppBarLayout.Collapsing) appBar).getCollapsingToolbarLayout().addView($this$populateBackground_u24lambda_u242, 0, $this$populateBackground_u24lambda_u243);
    }

    private final AppCompatTextView createManagedTitleView(Toolbar toolbar) {
        AppCompatTextView $this$createManagedTitleView_u24lambda_u245 = new AppCompatTextView(toolbar.getContext());
        $this$createManagedTitleView_u24lambda_u245.setSingleLine();
        $this$createManagedTitleView_u24lambda_u245.setEllipsize(TextUtils.TruncateAt.END);
        TextViewCompat.setTextAppearance($this$createManagedTitleView_u24lambda_u245, R.style.TextAppearance_Material3_TitleLarge);
        Toolbar.LayoutParams $this$createManagedTitleView_u24lambda_u245_u24lambda_u244 = new Toolbar.LayoutParams(-2, -2, GravityCompat.START);
        $this$createManagedTitleView_u24lambda_u245_u24lambda_u244.setMarginStart(toolbar.getTitleMarginStart() + toolbar.getContentInsetStart());
        $this$createManagedTitleView_u24lambda_u245_u24lambda_u244.setMarginEnd(toolbar.getTitleMarginEnd());
        $this$createManagedTitleView_u24lambda_u245_u24lambda_u244.topMargin = toolbar.getTitleMarginTop();
        $this$createManagedTitleView_u24lambda_u245_u24lambda_u244.bottomMargin = toolbar.getTitleMarginBottom();
        $this$createManagedTitleView_u24lambda_u245.setLayoutParams($this$createManagedTitleView_u24lambda_u245_u24lambda_u244);
        return $this$createManagedTitleView_u24lambda_u245;
    }

    public final void applyTitle(StackHeaderAppBarLayout appBar, StackHeaderConfigurationProviding config) {
        Intrinsics.checkNotNullParameter(appBar, "appBar");
        Intrinsics.checkNotNullParameter(config, "config");
        if (appBar instanceof StackHeaderAppBarLayout.Small) {
            AppCompatTextView managedTitleView = ((StackHeaderAppBarLayout.Small) appBar).getManagedTitleView();
            if (managedTitleView != null) {
                managedTitleView.setText(config.getTitle());
            }
            AppCompatTextView managedTitleView2 = ((StackHeaderAppBarLayout.Small) appBar).getManagedTitleView();
            if (managedTitleView2 != null) {
                managedTitleView2.requestLayout();
                return;
            }
            return;
        }
        if (!(appBar instanceof StackHeaderAppBarLayout.Collapsing)) {
            throw new NoWhenBranchMatchedException();
        }
        ((StackHeaderAppBarLayout.Collapsing) appBar).getCollapsingToolbarLayout().setTitle(config.getTitle());
    }

    public final void applyBackButton(MaterialToolbar toolbar, StackHeaderConfigurationProviding config, boolean canNavigateBack, final Function0<Unit> onNavigationIconClick) {
        Drawable it;
        Drawable it2;
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onNavigationIconClick, "onNavigationIconClick");
        boolean visible = canNavigateBack && !config.getBackButtonHidden();
        if (!visible) {
            toolbar.setNavigationIcon((Drawable) null);
            toolbar.setNavigationOnClickListener(null);
            return;
        }
        toolbar.clearNavigationIconTint();
        Drawable it3 = config.getBackButtonIcon();
        if (it3 == null || (it = StackHeaderDrawableUtilsKt.getResizedDrawable(toolbar, it3)) == null) {
            it = resolveDefaultBackButtonIcon();
        }
        ColorStateList tintList = resolveBackButtonTintList(config);
        if (tintList == null || it == null) {
            it2 = it;
        } else {
            it2 = DrawableCompat.wrap(it.mutate());
            DrawableCompat.setTintList(it2, tintList);
        }
        toolbar.setNavigationIcon(it2);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderApplicator$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onNavigationIconClick.invoke();
            }
        });
    }

    public final void applyScrollFlags(StackHeaderAppBarLayout appBar, StackHeaderConfigurationProviding config) {
        CollapsingToolbarLayout target;
        Intrinsics.checkNotNullParameter(appBar, "appBar");
        Intrinsics.checkNotNullParameter(config, "config");
        warnInvalidScrollFlagCombinations(config);
        int desired = computeScrollFlags(config);
        if (appBar instanceof StackHeaderAppBarLayout.Small) {
            target = ((StackHeaderAppBarLayout.Small) appBar).getToolbar();
        } else {
            if (!(appBar instanceof StackHeaderAppBarLayout.Collapsing)) {
                throw new NoWhenBranchMatchedException();
            }
            target = ((StackHeaderAppBarLayout.Collapsing) appBar).getCollapsingToolbarLayout();
        }
        ViewGroup.LayoutParams layoutParams = target.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams params = (AppBarLayout.LayoutParams) layoutParams;
        params.setScrollFlags(desired);
        target.setLayoutParams(params);
        appBar.setExpanded(true, false);
    }

    public final Pair<Map<String, Integer>, Map<Integer, String>> generateToolbarMenuItemMappings(StackHeaderToolbarMenuConfig menuConfig) {
        Intrinsics.checkNotNullParameter(menuConfig, "menuConfig");
        Map forwardIdMap = new LinkedHashMap();
        Map reverseIdMap = new LinkedHashMap();
        final Ref.IntRef counter = new Ref.IntRef();
        counter.element = 1;
        assignElementIds(menuConfig.getChildren(), forwardIdMap, reverseIdMap, new Function0() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderApplicator$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(StackHeaderApplicator.generateToolbarMenuItemMappings$lambda$9(counter));
            }
        });
        return new Pair<>(MapsKt.toMap(forwardIdMap), MapsKt.toMap(reverseIdMap));
    }

    static final int generateToolbarMenuItemMappings$lambda$9(Ref.IntRef $counter) {
        int i = $counter.element;
        $counter.element = i + 1;
        return i;
    }

    public final Map<String, Integer> generateToolbarMenuGroupMappings(StackHeaderToolbarMenuConfig menuConfig) {
        Intrinsics.checkNotNullParameter(menuConfig, "menuConfig");
        Map forwardGroupIdMap = new LinkedHashMap();
        final Ref.IntRef counter = new Ref.IntRef();
        counter.element = 1;
        assignGroupIds(menuConfig, forwardGroupIdMap, new Function0() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderApplicator$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(StackHeaderApplicator.generateToolbarMenuGroupMappings$lambda$10(counter));
            }
        });
        return MapsKt.toMap(forwardGroupIdMap);
    }

    static final int generateToolbarMenuGroupMappings$lambda$10(Ref.IntRef $counter) {
        int i = $counter.element;
        $counter.element = i + 1;
        return i;
    }

    public final StackHeaderToolbarMenuGroupMetadata computeGroupMetadata(StackHeaderToolbarMenuConfig menuConfig) {
        Intrinsics.checkNotNullParameter(menuConfig, "menuConfig");
        Map itemGroupMap = new LinkedHashMap();
        Map groupSingleSelection = new LinkedHashMap();
        Map groupMemberItems = new LinkedHashMap();
        collectGroupMetadata(menuConfig, itemGroupMap, groupSingleSelection, groupMemberItems);
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(groupMemberItems.size()));
        Iterable $this$associateByTo$iv$iv$iv = groupMemberItems.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Map.Entry it = (Map.Entry) element$iv$iv$iv;
            destination$iv$iv.put(it$iv$iv.getKey(), CollectionsKt.toList((Iterable) it.getValue()));
        }
        return new StackHeaderToolbarMenuGroupMetadata(itemGroupMap, groupSingleSelection, destination$iv$iv);
    }

    public final void validateRadioInitialSelection(StackHeaderToolbarMenuConfig menuConfig) {
        Intrinsics.checkNotNullParameter(menuConfig, "menuConfig");
        for (StackHeaderToolbarMenuGroupConfig group : menuConfig.getGroups()) {
            if (group.getSingleSelection()) {
                int count = 0;
                for (StackHeaderToolbarMenuElementConfig element : menuConfig.getChildren()) {
                    if (Intrinsics.areEqual(element.getItem().getGroupId(), group.getGroupId()) && element.getItem().getInitialToggleState()) {
                        count++;
                    }
                }
                if (!(count <= 1)) {
                    throw new IllegalArgumentException(("[RNScreens] Radio group '" + group.getGroupId() + "' has " + count + " items with initialToggleState=true. At most 1 is allowed for single-selection groups.").toString());
                }
            }
        }
        for (StackHeaderToolbarMenuElementConfig element2 : menuConfig.getChildren()) {
            if (element2 instanceof StackHeaderToolbarMenuElementConfig.Submenu) {
                validateRadioInitialSelection(((StackHeaderToolbarMenuElementConfig.Submenu) element2).getMenu());
            }
        }
    }

    private final void assignElementIds(List<? extends StackHeaderToolbarMenuElementConfig> elements, Map<String, Integer> forwardIdMap, Map<Integer, String> reverseIdMap, Function0<Integer> nextId) {
        for (StackHeaderToolbarMenuElementConfig element : elements) {
            if (forwardIdMap.containsKey(element.getItem().getId())) {
                throw new IllegalArgumentException(("[RNScreens] Duplicate toolbar menu item id: '" + element.getItem().getId() + "'. Item IDs must be unique across the entire menu.").toString());
            }
            int nativeId = nextId.invoke().intValue();
            forwardIdMap.put(element.getItem().getId(), Integer.valueOf(nativeId));
            reverseIdMap.put(Integer.valueOf(nativeId), element.getItem().getId());
            if (element instanceof StackHeaderToolbarMenuElementConfig.Submenu) {
                assignElementIds(((StackHeaderToolbarMenuElementConfig.Submenu) element).getMenu().getChildren(), forwardIdMap, reverseIdMap, nextId);
            }
        }
    }

    private final void assignGroupIds(StackHeaderToolbarMenuConfig menuConfig, Map<String, Integer> forwardMap, Function0<Integer> nextId) {
        for (StackHeaderToolbarMenuGroupConfig group : menuConfig.getGroups()) {
            if (forwardMap.containsKey(group.getGroupId())) {
                throw new IllegalArgumentException(("[RNScreens] Duplicate toolbar menu group id: '" + group.getGroupId() + "'. Group IDs must be unique across the entire menu.").toString());
            }
            forwardMap.put(group.getGroupId(), nextId.invoke());
        }
        for (StackHeaderToolbarMenuElementConfig element : menuConfig.getChildren()) {
            if (element instanceof StackHeaderToolbarMenuElementConfig.Submenu) {
                assignGroupIds(((StackHeaderToolbarMenuElementConfig.Submenu) element).getMenu(), forwardMap, nextId);
            }
        }
    }

    private final void collectGroupMetadata(StackHeaderToolbarMenuConfig config, Map<String, String> itemGroupMap, Map<String, Boolean> groupSingleSelection, Map<String, List<String>> groupMemberItems) {
        Iterable $this$map$iv = config.getGroups();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            StackHeaderToolbarMenuGroupConfig it = (StackHeaderToolbarMenuGroupConfig) item$iv$iv;
            destination$iv$iv.add(it.getGroupId());
        }
        Set localGroupIds = CollectionsKt.toSet((List) destination$iv$iv);
        for (StackHeaderToolbarMenuGroupConfig group : config.getGroups()) {
            groupSingleSelection.put(group.getGroupId(), Boolean.valueOf(group.getSingleSelection()));
            String groupId = group.getGroupId();
            Object value$iv = groupMemberItems.get(groupId);
            if (value$iv == null) {
                groupMemberItems.put(groupId, new ArrayList());
            }
        }
        for (StackHeaderToolbarMenuElementConfig element : config.getChildren()) {
            String gid = element.getItem().getGroupId();
            if (gid != null) {
                if (!localGroupIds.contains(gid)) {
                    throw new IllegalArgumentException(("[RNScreens] Menu item '" + element.getItem().getId() + "' references group '" + gid + "' which is not defined at the same menu level. Groups cannot span submenus.").toString());
                }
                itemGroupMap.put(element.getItem().getId(), gid);
                List<String> list = groupMemberItems.get(gid);
                Intrinsics.checkNotNull(list);
                list.add(element.getItem().getId());
            }
            if (element instanceof StackHeaderToolbarMenuElementConfig.Submenu) {
                collectGroupMetadata(((StackHeaderToolbarMenuElementConfig.Submenu) element).getMenu(), itemGroupMap, groupSingleSelection, groupMemberItems);
            }
        }
    }

    public final void rebuildToolbarMenu(MaterialToolbar toolbar, StackHeaderToolbarMenuConfig menuConfig, Map<String, Integer> forwardIdMap, final Map<Integer, String> reverseIdMap, Map<String, Integer> forwardGroupIdMap, boolean groupDividerEnabled, final Function2<? super String, ? super MenuItem, Unit> onItemClicked) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(menuConfig, "menuConfig");
        Intrinsics.checkNotNullParameter(forwardIdMap, "forwardIdMap");
        Intrinsics.checkNotNullParameter(reverseIdMap, "reverseIdMap");
        Intrinsics.checkNotNullParameter(forwardGroupIdMap, "forwardGroupIdMap");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        toolbar.getMenu().clear();
        Menu menu = toolbar.getMenu();
        Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
        addElements(toolbar, menu, menuConfig, forwardIdMap, forwardGroupIdMap);
        if (Build.VERSION.SDK_INT >= 28) {
            toolbar.getMenu().setGroupDividerEnabled(groupDividerEnabled);
        }
        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderApplicator$$ExternalSyntheticLambda2
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return StackHeaderApplicator.rebuildToolbarMenu$lambda$19(reverseIdMap, onItemClicked, menuItem);
            }
        });
    }

    static final boolean rebuildToolbarMenu$lambda$19(Map $reverseIdMap, Function2 $onItemClicked, MenuItem menuItem) {
        String stringId = (String) $reverseIdMap.get(Integer.valueOf(menuItem.getItemId()));
        if (stringId != null) {
            Intrinsics.checkNotNull(menuItem);
            $onItemClicked.invoke(stringId, menuItem);
            return true;
        }
        return true;
    }

    private final void addElements(MaterialToolbar toolbar, Menu menu, StackHeaderToolbarMenuConfig menuConfig, Map<String, Integer> forwardIdMap, Map<String, Integer> forwardGroupIdMap) {
        Integer num;
        StackHeaderApplicator stackHeaderApplicator = this;
        Iterable $this$forEachIndexed$iv = menuConfig.getChildren();
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StackHeaderToolbarMenuElementConfig element = (StackHeaderToolbarMenuElementConfig) item$iv;
            int index = index$iv;
            Integer num2 = forwardIdMap.get(element.getItem().getId());
            if (num2 == null) {
                throw new IllegalArgumentException(("[RNScreens] Invalid forwardIdMap received. Missing item: " + element.getItem() + ".").toString());
            }
            int itemId = num2.intValue();
            String it = element.getItem().getGroupId();
            int iIntValue = 0;
            if (it != null && (num = forwardGroupIdMap.get(it)) != null) {
                iIntValue = num.intValue();
            }
            int groupIntId = iIntValue;
            if (element instanceof StackHeaderToolbarMenuElementConfig.MenuItem) {
                MenuItem menuItem = menu.add(groupIntId, itemId, index, (CharSequence) null);
                Intrinsics.checkNotNull(menuItem);
                stackHeaderApplicator.applyMenuElementOptions(toolbar, menuItem, stackHeaderApplicator.toOptions(((StackHeaderToolbarMenuElementConfig.MenuItem) element).getItem()));
                stackHeaderApplicator.applyCheckability(menuItem, ((StackHeaderToolbarMenuElementConfig.MenuItem) element).getItem());
            } else {
                if (!(element instanceof StackHeaderToolbarMenuElementConfig.Submenu)) {
                    throw new NoWhenBranchMatchedException();
                }
                SubMenu subMenu = menu.addSubMenu(groupIntId, itemId, index, (CharSequence) null);
                MenuItem item = subMenu.getItem();
                Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
                stackHeaderApplicator.applyMenuElementOptions(toolbar, item, stackHeaderApplicator.toOptions(((StackHeaderToolbarMenuElementConfig.Submenu) element).getItem()));
                String it2 = ((StackHeaderToolbarMenuElementConfig.Submenu) element).getMenuTitle();
                if (it2 != null) {
                    subMenu.setHeaderTitle(it2);
                }
                Intrinsics.checkNotNull(subMenu);
                stackHeaderApplicator = this;
                stackHeaderApplicator.addElements(toolbar, subMenu, ((StackHeaderToolbarMenuElementConfig.Submenu) element).getMenu(), forwardIdMap, forwardGroupIdMap);
            }
            index$iv = index$iv2;
        }
        stackHeaderApplicator.configureGroupCheckability(menu, menuConfig.getGroups(), forwardGroupIdMap);
    }

    private final void configureGroupCheckability(Menu menu, List<StackHeaderToolbarMenuGroupConfig> groups, Map<String, Integer> forwardGroupIdMap) {
        for (StackHeaderToolbarMenuGroupConfig group : groups) {
            Integer num = forwardGroupIdMap.get(group.getGroupId());
            if (num != null) {
                int groupIntId = num.intValue();
                menu.setGroupCheckable(groupIntId, true, group.getSingleSelection());
            }
        }
    }

    private final void applyCheckability(MenuItem menuItem, StackHeaderToolbarMenuItemConfig itemConfig) {
        boolean shouldBeCheckable = false;
        switch (WhenMappings.$EnumSwitchMapping$0[itemConfig.getItemType().ordinal()]) {
            case 1:
                shouldBeCheckable = itemConfig.getGroupId() != null;
                if (!shouldBeCheckable) {
                    throw new IllegalArgumentException(("[RNScreens] Menu item '" + itemConfig.getId() + "' has itemType=TOGGLE but no groupId. Toggle items must belong to a group.").toString());
                }
                shouldBeCheckable = true;
                break;
                break;
            case 2:
                if (itemConfig.getGroupId() != null) {
                    shouldBeCheckable = true;
                }
                break;
            case 3:
                if (!(itemConfig.getGroupId() == null)) {
                    throw new IllegalArgumentException(("[RNScreens] Menu item '" + itemConfig.getId() + "' has itemType=ACTION and belongs to a group. Action items cannot belong to groups.").toString());
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (shouldBeCheckable) {
            menuItem.setCheckable(true);
            menuItem.setChecked(itemConfig.getInitialToggleState());
        }
    }

    public final void updateToolbarMenuElement(MaterialToolbar toolbar, Map<String, Integer> forwardIdMap, String id, StackHeaderToolbarMenuElementOptions options) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(forwardIdMap, "forwardIdMap");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(options, "options");
        Integer num = forwardIdMap.get(id);
        if (num != null) {
            int it = num.intValue();
            MenuItem item = toolbar.getMenu().findItem(it);
            if (item != null) {
                applyMenuElementOptions(toolbar, item, options);
                return;
            }
        }
        Log.e(TAG, "[RNScreens] Unable to find menu element.");
    }

    private final void applyMenuElementOptions(MaterialToolbar toolbar, MenuItem menuItem, StackHeaderToolbarMenuElementOptions options) {
        StackHeaderToolbarFieldUpdate<String> title = options.getTitle();
        if (title != null) {
            menuItem.setTitle((CharSequence) StackHeaderToolbarFieldUpdateKt.valueOrNull(title));
        }
        StackHeaderToolbarFieldUpdate<String> titleCondensed = options.getTitleCondensed();
        if (titleCondensed != null) {
            menuItem.setTitleCondensed((CharSequence) StackHeaderToolbarFieldUpdateKt.valueOrNull(titleCondensed));
        }
        StackHeaderToolbarFieldUpdate<String> tooltipText = options.getTooltipText();
        if (tooltipText != null) {
            MenuItemCompat.setTooltipText(menuItem, (CharSequence) StackHeaderToolbarFieldUpdateKt.valueOrNull(tooltipText));
        }
        StackHeaderToolbarFieldUpdate<String> accessibilityLabel = options.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            MenuItemCompat.setContentDescription(menuItem, (CharSequence) StackHeaderToolbarFieldUpdateKt.valueOrNull(accessibilityLabel));
        }
        Boolean hidden = options.getHidden();
        if (hidden != null) {
            menuItem.setVisible(!hidden.booleanValue());
        }
        Boolean disabled = options.getDisabled();
        if (disabled != null) {
            menuItem.setEnabled(!disabled.booleanValue());
        }
        StackHeaderToolbarMenuItemShowAsAction it = options.getShowAsAction();
        if (it != null) {
            menuItem.setShowAsAction(it.toNativeShowAsAction$react_native_screens_debug());
        }
        StackHeaderToolbarFieldUpdate<Drawable> icon = options.getIcon();
        if (icon != null) {
            if (Intrinsics.areEqual(icon, StackHeaderToolbarFieldUpdate.Reset.INSTANCE)) {
                menuItem.setIcon((Drawable) null);
            } else {
                if (!(icon instanceof StackHeaderToolbarFieldUpdate.Set)) {
                    throw new NoWhenBranchMatchedException();
                }
                menuItem.setIcon(StackHeaderDrawableUtilsKt.getResizedDrawable(toolbar, (Drawable) ((StackHeaderToolbarFieldUpdate.Set) icon).getValue()));
            }
        }
        if (options.getRequiresIconTintColorUpdate() || options.getIcon() != null) {
            MenuItemCompat.setIconTintList(menuItem, getResolvedIconTintList(menuItem, options));
        }
        StackHeaderToolbarFieldUpdate<String> menuTitle = options.getMenuTitle();
        if (menuTitle != null) {
            SubMenu subMenu = menuItem.getSubMenu();
            if (subMenu == null) {
                Log.w(TAG, "[RNScreens] menuTitle ignored: target is not a submenu.");
                return;
            }
            subMenu.clearHeader();
            String str = (String) StackHeaderToolbarFieldUpdateKt.valueOrNull(menuTitle);
            subMenu.setHeaderTitle(str != null ? str : menuItem.getTitle());
        }
    }

    private final int computeScrollFlags(StackHeaderConfigurationProviding config) {
        int flags = config.getScrollFlagScroll() ? 0 | 1 : 0;
        if (config.getScrollFlagEnterAlways()) {
            flags |= 4;
        }
        if (config.getScrollFlagEnterAlwaysCollapsed()) {
            flags |= 8;
        }
        if (config.getScrollFlagExitUntilCollapsed()) {
            flags |= 2;
        }
        return config.getScrollFlagSnap() ? flags | 16 : flags;
    }

    private final void warnInvalidScrollFlagCombinations(StackHeaderConfigurationProviding config) {
        boolean anyDependentFlag = config.getScrollFlagEnterAlways() || config.getScrollFlagEnterAlwaysCollapsed() || config.getScrollFlagExitUntilCollapsed() || config.getScrollFlagSnap();
        if (anyDependentFlag && !config.getScrollFlagScroll()) {
            Log.e(TAG, "[RNScreens] scrollFlag* requires scrollFlagScroll to take effect.");
        }
        if (config.getScrollFlagEnterAlwaysCollapsed() && !config.getScrollFlagEnterAlways()) {
            Log.e(TAG, "[RNScreens] scrollFlagEnterAlwaysCollapsed requires scrollFlagEnterAlways to take effect.");
        }
    }

    private final Drawable resolveDefaultBackButtonIcon() {
        return DrawableUtilsKt.resolveDrawableAttr(this.wrappedContext, androidx.appcompat.R.attr.homeAsUpIndicator);
    }

    private final void maybeApplyRTLCollapsingToolbarLayoutWorkaround(StackHeaderCoordinatorLayout coordinatorLayout, StackHeaderConfigurationProviding config, StackHeaderAppBarLayout appBar) {
        if ((appBar instanceof StackHeaderAppBarLayout.Collapsing) && config.isRTL()) {
            appBar.measure(View.MeasureSpec.makeMeasureSpec(coordinatorLayout.getWidth(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(0, 0));
            moveDummyViewToFront(((StackHeaderAppBarLayout.Collapsing) appBar).getToolbar());
        }
    }

    private final void moveDummyViewToFront(Toolbar toolbar) {
        int childCount = toolbar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = toolbar.getChildAt(i);
            if (!(child instanceof StackHeaderSubview)) {
                ViewGroup.LayoutParams lp = child.getLayoutParams();
                toolbar.removeViewAt(i);
                toolbar.addView(child, 0, lp);
                return;
            }
        }
    }

    private final StackHeaderToolbarMenuElementOptions toOptions(StackHeaderToolbarMenuItemConfig $this$toOptions) {
        return new StackHeaderToolbarMenuElementOptions(StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getTitle()), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getTitleCondensed()), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getTooltipText()), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getAccessibilityLabel()), Boolean.valueOf($this$toOptions.getHidden()), Boolean.valueOf($this$toOptions.getDisabled()), $this$toOptions.getShowAsAction(), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getIcon()), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getIconTintColorNormal()), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getIconTintColorPressed()), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getIconTintColorFocused()), StackHeaderToolbarFieldUpdate.INSTANCE.from($this$toOptions.getIconTintColorDisabled()), null, null, 12288, null);
    }

    private final ColorStateList resolveBackButtonTintList(StackHeaderConfigurationProviding config) {
        Integer normal = config.getBackButtonTintColorNormal();
        Integer pressed = config.getBackButtonTintColorPressed();
        Integer focused = config.getBackButtonTintColorFocused();
        if (normal == null && pressed == null && focused == null) {
            return null;
        }
        List states = new ArrayList();
        List colors = new ArrayList();
        if (pressed != null) {
            int it = pressed.intValue();
            states.add(new int[]{android.R.attr.state_pressed});
            colors.add(Integer.valueOf(it));
        }
        if (focused != null) {
            int it2 = focused.intValue();
            states.add(new int[]{android.R.attr.state_focused});
            colors.add(Integer.valueOf(it2));
        }
        if (normal != null) {
            int it3 = normal.intValue();
            states.add(new int[0]);
            colors.add(Integer.valueOf(it3));
        }
        List $this$toTypedArray$iv = states;
        return new ColorStateList((int[][]) $this$toTypedArray$iv.toArray(new int[0][]), CollectionsKt.toIntArray(colors));
    }

    private final ColorStateList getResolvedIconTintList(MenuItem menuItem, StackHeaderToolbarMenuElementOptions options) {
        Integer finalNormal;
        Integer finalDisabled;
        Integer finalPressed;
        Integer finalFocused;
        ColorStateList currentTintList = MenuItemCompat.getIconTintList(menuItem);
        Integer currentNormal = currentTintList != null ? resolvedColorOrNull(currentTintList, new int[]{android.R.attr.state_enabled}) : null;
        StackHeaderToolbarFieldUpdate<Integer> iconTintColorNormal = options.getIconTintColorNormal();
        if (Intrinsics.areEqual(iconTintColorNormal, StackHeaderToolbarFieldUpdate.Reset.INSTANCE)) {
            finalNormal = null;
        } else if (iconTintColorNormal instanceof StackHeaderToolbarFieldUpdate.Set) {
            finalNormal = (Integer) ((StackHeaderToolbarFieldUpdate.Set) iconTintColorNormal).getValue();
        } else {
            if (iconTintColorNormal != null) {
                throw new NoWhenBranchMatchedException();
            }
            finalNormal = currentNormal;
        }
        StackHeaderToolbarFieldUpdate<Integer> iconTintColorDisabled = options.getIconTintColorDisabled();
        boolean z = true;
        if (Intrinsics.areEqual(iconTintColorDisabled, StackHeaderToolbarFieldUpdate.Reset.INSTANCE)) {
            finalDisabled = null;
        } else if (iconTintColorDisabled instanceof StackHeaderToolbarFieldUpdate.Set) {
            finalDisabled = (Integer) ((StackHeaderToolbarFieldUpdate.Set) iconTintColorDisabled).getValue();
        } else {
            if (iconTintColorDisabled != null) {
                throw new NoWhenBranchMatchedException();
            }
            if (currentTintList == null || (finalDisabled = resolvedColorOrNull(currentTintList, new int[]{-16842910})) == null) {
                finalDisabled = null;
            } else {
                int it = finalDisabled.intValue();
                int it2 = (currentNormal != null && it == currentNormal.intValue()) ? 0 : 1;
                if (it2 == 0) {
                    finalDisabled = null;
                }
            }
        }
        StackHeaderToolbarFieldUpdate<Integer> iconTintColorPressed = options.getIconTintColorPressed();
        if (Intrinsics.areEqual(iconTintColorPressed, StackHeaderToolbarFieldUpdate.Reset.INSTANCE)) {
            finalPressed = null;
        } else if (iconTintColorPressed instanceof StackHeaderToolbarFieldUpdate.Set) {
            finalPressed = (Integer) ((StackHeaderToolbarFieldUpdate.Set) iconTintColorPressed).getValue();
        } else {
            if (iconTintColorPressed != null) {
                throw new NoWhenBranchMatchedException();
            }
            if (currentTintList == null || (finalPressed = resolvedColorOrNull(currentTintList, new int[]{android.R.attr.state_enabled, android.R.attr.state_pressed})) == null) {
                finalPressed = null;
            } else {
                int it3 = finalPressed.intValue();
                int it4 = (currentNormal != null && it3 == currentNormal.intValue()) ? 0 : 1;
                if (it4 == 0) {
                    finalPressed = null;
                }
            }
        }
        StackHeaderToolbarFieldUpdate<Integer> iconTintColorFocused = options.getIconTintColorFocused();
        if (Intrinsics.areEqual(iconTintColorFocused, StackHeaderToolbarFieldUpdate.Reset.INSTANCE)) {
            finalFocused = null;
        } else if (iconTintColorFocused instanceof StackHeaderToolbarFieldUpdate.Set) {
            finalFocused = (Integer) ((StackHeaderToolbarFieldUpdate.Set) iconTintColorFocused).getValue();
        } else {
            if (iconTintColorFocused != null) {
                throw new NoWhenBranchMatchedException();
            }
            if (currentTintList == null || (finalFocused = resolvedColorOrNull(currentTintList, new int[]{android.R.attr.state_enabled, android.R.attr.state_focused})) == null) {
                finalFocused = null;
            } else {
                int it5 = finalFocused.intValue();
                if (currentNormal != null && it5 == currentNormal.intValue()) {
                    z = false;
                }
                if (!z) {
                    finalFocused = null;
                }
            }
        }
        List states = new ArrayList();
        List colors = new ArrayList();
        if (finalDisabled != null) {
            int it6 = finalDisabled.intValue();
            states.add(new int[]{-16842910});
            colors.add(Integer.valueOf(it6));
        }
        if (finalPressed != null) {
            int it7 = finalPressed.intValue();
            states.add(new int[]{android.R.attr.state_pressed});
            colors.add(Integer.valueOf(it7));
        }
        if (finalFocused != null) {
            int it8 = finalFocused.intValue();
            states.add(new int[]{android.R.attr.state_focused});
            colors.add(Integer.valueOf(it8));
        }
        if (finalNormal != null) {
            int it9 = finalNormal.intValue();
            states.add(new int[0]);
            colors.add(Integer.valueOf(it9));
        }
        if (states.isEmpty()) {
            return null;
        }
        List $this$toTypedArray$iv = states;
        return new ColorStateList((int[][]) $this$toTypedArray$iv.toArray(new int[0][]), CollectionsKt.toIntArray(colors));
    }

    private final Integer resolvedColorOrNull(ColorStateList $this$resolvedColorOrNull, int[] stateSet) {
        int a = $this$resolvedColorOrNull.getColorForState(stateSet, 1);
        int b = $this$resolvedColorOrNull.getColorForState(stateSet, 2);
        if (a == b) {
            return Integer.valueOf(a);
        }
        return null;
    }
}
