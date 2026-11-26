package com.swmansion.rnscreens;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.Animation;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.swmansion.rnscreens.bottomsheet.BottomSheetTransitionCoordinator;
import com.swmansion.rnscreens.bottomsheet.BottomSheetWindowInsetListenerChain;
import com.swmansion.rnscreens.bottomsheet.DimmingViewManager;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;
import com.swmansion.rnscreens.bottomsheet.SheetUtilsKt;
import com.swmansion.rnscreens.events.ScreenDismissedEvent;
import com.swmansion.rnscreens.ext.ViewExtKt;
import com.swmansion.rnscreens.stack.views.ScreensCoordinatorLayout;
import com.swmansion.rnscreens.utils.DeviceUtils;
import com.swmansion.rnscreens.utils.RNSLog;
import com.swmansion.rnscreens.utils.ViewBackgroundUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenStackFragment.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u007f2\u00020\u00012\u00020\u0002:\u0001\u007fB\u0011\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\b\u0010@\u001a\u00020\rH\u0016J\b\u0010A\u001a\u00020\u001fH\u0016J\u0010\u0010B\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020CH\u0016J\u0010\u0010D\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020\rH\u0016J\u0010\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\rH\u0016J\b\u0010H\u001a\u00020\u001fH\u0016J\b\u0010I\u001a\u00020\u001fH\u0016J\b\u0010J\u001a\u00020\u001fH\u0002J\r\u0010K\u001a\u00020\u001fH\u0000¢\u0006\u0002\bLJ\r\u0010M\u001a\u00020\u001fH\u0000¢\u0006\u0002\bNJ\u0012\u0010O\u001a\u00020\u001f2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J$\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010V2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\u001a\u0010W\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020\u00142\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010Y\u001a\u00020\u001fH\u0016J\"\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\r2\u0006\u0010_\u001a\u00020]H\u0016J\"\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\r2\u0006\u0010_\u001a\u00020]H\u0016J\b\u0010b\u001a\u00020aH\u0002J\b\u0010c\u001a\u00020aH\u0002J\u000e\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00040eH\u0002J\u0017\u0010f\u001a\u0004\u0018\u00010]2\u0006\u0010g\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010hJ\u0010\u0010i\u001a\u00020\u001f2\u0006\u0010g\u001a\u00020\u0004H\u0002J\b\u0010j\u001a\u00020\u001fH\u0016J\b\u0010k\u001a\u00020\u001fH\u0016J\u0010\u0010l\u001a\u00020\u001f2\u0006\u0010m\u001a\u00020nH\u0016J\u0018\u0010o\u001a\u00020\u001f2\u0006\u0010m\u001a\u00020n2\u0006\u0010S\u001a\u00020pH\u0016J\b\u0010q\u001a\u00020\rH\u0002J\u0010\u0010r\u001a\u00020\u001f2\u0006\u0010m\u001a\u00020nH\u0002J\n\u0010s\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010t\u001a\u00020\rH\u0016J\b\u0010u\u001a\u00020\u001fH\u0016J\u0010\u0010v\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010w\u001a\u00020\u001fH\u0002J\u0010\u0010x\u001a\u00020\u001f2\u0006\u0010y\u001a\u000209H\u0002J\u0012\u0010z\u001a\u00020+2\b\b\u0002\u0010{\u001a\u00020\rH\u0002J\b\u0010|\u001a\u00020-H\u0002J\r\u0010}\u001a\u000203H\u0000¢\u0006\u0002\b~R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR7\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0080\u0001"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackFragment;", "Lcom/swmansion/rnscreens/ScreenFragment;", "Lcom/swmansion/rnscreens/ScreenStackFragmentWrapper;", "screenView", "Lcom/swmansion/rnscreens/Screen;", "<init>", "(Lcom/swmansion/rnscreens/Screen;)V", "()V", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "isToolbarShadowHidden", "", "isToolbarTranslucent", "lastActiveHeaderConfig", "Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;", "sheetTransitionCoordinator", "Lcom/swmansion/rnscreens/bottomsheet/BottomSheetTransitionCoordinator;", "lastFocusedChild", "Landroid/view/View;", "searchView", "Lcom/swmansion/rnscreens/CustomSearchView;", "getSearchView", "()Lcom/swmansion/rnscreens/CustomSearchView;", "setSearchView", "(Lcom/swmansion/rnscreens/CustomSearchView;)V", "onSearchViewCreate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "getOnSearchViewCreate", "()Lkotlin/jvm/functions/Function1;", "setOnSearchViewCreate", "(Lkotlin/jvm/functions/Function1;)V", "coordinatorLayout", "Lcom/swmansion/rnscreens/stack/views/ScreensCoordinatorLayout;", "screenStack", "Lcom/swmansion/rnscreens/ScreenStack;", "getScreenStack", "()Lcom/swmansion/rnscreens/ScreenStack;", "dimmingDelegate", "Lcom/swmansion/rnscreens/bottomsheet/DimmingViewManager;", "sheetDelegate", "Lcom/swmansion/rnscreens/bottomsheet/SheetDelegate;", "getSheetDelegate$react_native_screens_debug", "()Lcom/swmansion/rnscreens/bottomsheet/SheetDelegate;", "setSheetDelegate$react_native_screens_debug", "(Lcom/swmansion/rnscreens/bottomsheet/SheetDelegate;)V", "bottomSheetWindowInsetListenerChain", "Lcom/swmansion/rnscreens/bottomsheet/BottomSheetWindowInsetListenerChain;", "getBottomSheetWindowInsetListenerChain$react_native_screens_debug", "()Lcom/swmansion/rnscreens/bottomsheet/BottomSheetWindowInsetListenerChain;", "setBottomSheetWindowInsetListenerChain$react_native_screens_debug", "(Lcom/swmansion/rnscreens/bottomsheet/BottomSheetWindowInsetListenerChain;)V", "lastInsetsCompat", "Landroidx/core/view/WindowInsetsCompat;", "containerWithSheetListeners", "Lcom/swmansion/rnscreens/ScreenContainer;", "containerOnLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "containerOnApplyWindowInsetsListener", "Landroid/view/View$OnApplyWindowInsetsListener;", "isTranslucent", "removeToolbar", "setToolbar", "Lcom/swmansion/rnscreens/CustomToolbar;", "setToolbarShadowHidden", ViewProps.HIDDEN, "setToolbarTranslucent", "translucent", "onContainerUpdate", "onViewAnimationEnd", "notifyViewTransitionEnd", "dismissSelf", "dismissSelf$react_native_screens_debug", "onSheetCornerRadiusChange", "onSheetCornerRadiusChange$react_native_screens_debug", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroyView", "onCreateAnimation", "Landroid/view/animation/Animation;", "transit", "", "enter", "nextAnim", "onCreateAnimator", "Landroid/animation/Animator;", "createSheetEnterAnimator", "createSheetExitAnimator", "createBottomSheetBehaviour", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "resolveBackgroundColor", "screen", "(Lcom/swmansion/rnscreens/Screen;)Ljava/lang/Integer;", "attachShapeToScreen", "onStart", "onStop", "onPrepareOptionsMenu", "menu", "Landroid/view/Menu;", "onCreateOptionsMenu", "Landroid/view/MenuInflater;", "shouldShowSearchBar", "updateToolbarMenu", "findLastFocusedChild", "canNavigateBack", "dismissFromContainer", "attachInsetsAndLayoutListenersToBottomSheet", "detachInsetsAndLayoutListenersFromContainer", "handleInsetsUpdateAndNotifyTransition", "insetsCompat", "requireDimmingDelegate", "forceCreation", "requireSheetDelegate", "requireBottomSheetWindowInsetsListenerChain", "requireBottomSheetWindowInsetsListenerChain$react_native_screens_debug", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStackFragment extends ScreenFragment implements ScreenStackFragmentWrapper {
    private static final String TAG = "ScreenStackFragment";
    private AppBarLayout appBarLayout;
    private BottomSheetWindowInsetListenerChain bottomSheetWindowInsetListenerChain;
    private View.OnApplyWindowInsetsListener containerOnApplyWindowInsetsListener;
    private View.OnLayoutChangeListener containerOnLayoutChangeListener;
    private ScreenContainer containerWithSheetListeners;
    private ScreensCoordinatorLayout coordinatorLayout;
    private DimmingViewManager dimmingDelegate;
    private boolean isToolbarShadowHidden;
    private boolean isToolbarTranslucent;
    private ScreenStackHeaderConfig lastActiveHeaderConfig;
    private View lastFocusedChild;
    private WindowInsetsCompat lastInsetsCompat;
    private Function1<? super CustomSearchView, Unit> onSearchViewCreate;
    private CustomSearchView searchView;
    private SheetDelegate sheetDelegate;
    private BottomSheetTransitionCoordinator sheetTransitionCoordinator;
    private Toolbar toolbar;

    public final CustomSearchView getSearchView() {
        return this.searchView;
    }

    public final void setSearchView(CustomSearchView customSearchView) {
        this.searchView = customSearchView;
    }

    public final Function1<CustomSearchView, Unit> getOnSearchViewCreate() {
        return this.onSearchViewCreate;
    }

    public final void setOnSearchViewCreate(Function1<? super CustomSearchView, Unit> function1) {
        this.onSearchViewCreate = function1;
    }

    private final ScreenStack getScreenStack() {
        ScreenContainer container = getScreen().getContainer();
        if (container instanceof ScreenStack) {
            return (ScreenStack) container;
        }
        throw new IllegalStateException("ScreenStackFragment added into a non-stack container".toString());
    }

    /* JADX INFO: renamed from: getSheetDelegate$react_native_screens_debug, reason: from getter */
    public final SheetDelegate getSheetDelegate() {
        return this.sheetDelegate;
    }

    public final void setSheetDelegate$react_native_screens_debug(SheetDelegate sheetDelegate) {
        this.sheetDelegate = sheetDelegate;
    }

    /* JADX INFO: renamed from: getBottomSheetWindowInsetListenerChain$react_native_screens_debug, reason: from getter */
    public final BottomSheetWindowInsetListenerChain getBottomSheetWindowInsetListenerChain() {
        return this.bottomSheetWindowInsetListenerChain;
    }

    public final void setBottomSheetWindowInsetListenerChain$react_native_screens_debug(BottomSheetWindowInsetListenerChain bottomSheetWindowInsetListenerChain) {
        this.bottomSheetWindowInsetListenerChain = bottomSheetWindowInsetListenerChain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenStackFragment(Screen screenView) {
        super(screenView);
        Intrinsics.checkNotNullParameter(screenView, "screenView");
    }

    public ScreenStackFragment() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, com.swmansion.rnscreens.ScreenFragmentWrapper
    public boolean isTranslucent() {
        return getScreen().isTranslucent();
    }

    @Override // com.swmansion.rnscreens.ScreenStackFragmentWrapper
    public void removeToolbar() {
        Toolbar toolbar;
        AppBarLayout it = this.appBarLayout;
        if (it != null && (toolbar = this.toolbar) != null && toolbar.getParent() == it) {
            it.removeView(toolbar);
        }
        this.toolbar = null;
    }

    @Override // com.swmansion.rnscreens.ScreenStackFragmentWrapper
    public void setToolbar(CustomToolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.lastActiveHeaderConfig = toolbar.getConfig();
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addView(toolbar);
        }
        AppBarLayout.LayoutParams $this$setToolbar_u24lambda_u243 = new AppBarLayout.LayoutParams(-1, -2);
        $this$setToolbar_u24lambda_u243.setScrollFlags(0);
        toolbar.setLayoutParams($this$setToolbar_u24lambda_u243);
        this.toolbar = toolbar;
    }

    @Override // com.swmansion.rnscreens.ScreenStackFragmentWrapper
    public void setToolbarShadowHidden(boolean hidden) {
        if (this.isToolbarShadowHidden != hidden) {
            AppBarLayout appBarLayout = this.appBarLayout;
            if (appBarLayout != null) {
                appBarLayout.setElevation(hidden ? 0.0f : PixelUtil.toPixelFromDIP(4.0f));
            }
            AppBarLayout appBarLayout2 = this.appBarLayout;
            if (appBarLayout2 != null) {
                appBarLayout2.setStateListAnimator(null);
            }
            this.isToolbarShadowHidden = hidden;
        }
    }

    @Override // com.swmansion.rnscreens.ScreenStackFragmentWrapper
    public void setToolbarTranslucent(boolean translucent) {
        if (this.isToolbarTranslucent != translucent) {
            if (!SheetUtilsKt.usesFormSheetPresentation(getScreen())) {
                ViewGroup.LayoutParams params = getScreen().getLayoutParams();
                Intrinsics.checkNotNull(params, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                ((CoordinatorLayout.LayoutParams) params).setBehavior(translucent ? null : new AppBarLayout.ScrollingViewBehavior());
            } else {
                RNSLog.INSTANCE.w(TAG, "Skipping behavior update: Cannot override BottomSheetBehavior on a FormSheet.");
            }
            this.isToolbarTranslucent = translucent;
        }
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, com.swmansion.rnscreens.ScreenFragmentWrapper
    public void onContainerUpdate() {
        super.onContainerUpdate();
        ScreenStackHeaderConfig headerConfig = getScreen().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.onUpdate();
        }
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, com.swmansion.rnscreens.ScreenFragmentWrapper
    public void onViewAnimationEnd() {
        super.onViewAnimationEnd();
        notifyViewTransitionEnd();
    }

    private final void notifyViewTransitionEnd() {
        View view = getView();
        ScreensCoordinatorLayout screensCoordinatorLayout = null;
        ViewParent screenStack = view != null ? view.getParent() : null;
        if (screenStack instanceof ScreenStack) {
            ScreenStack screenStack2 = (ScreenStack) screenStack;
            ScreensCoordinatorLayout screensCoordinatorLayout2 = this.coordinatorLayout;
            if (screensCoordinatorLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
            } else {
                screensCoordinatorLayout = screensCoordinatorLayout2;
            }
            screenStack2.onViewTransitionEnd$react_native_screens_debug(screensCoordinatorLayout);
        }
        getScreen().endRemovalTransition();
    }

    public final void dismissSelf$react_native_screens_debug() {
        if (!isRemoving() || !isDetached()) {
            ThemedReactContext reactContext = getScreen().getReactContext();
            int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, getScreen().getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new ScreenDismissedEvent(surfaceId, getScreen().getId()));
            }
        }
    }

    public final void onSheetCornerRadiusChange$react_native_screens_debug() {
        getScreen().onSheetCornerRadiusChange$react_native_screens_debug();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        AppBarLayout.ScrollingViewBehavior scrollingViewBehavior;
        AppBarLayout $this$onCreateView_u24lambda_u246;
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.coordinatorLayout = new ScreensCoordinatorLayout(contextRequireContext, this);
        Screen screen = getScreen();
        CoordinatorLayout.LayoutParams $this$onCreateView_u24lambda_u244 = new CoordinatorLayout.LayoutParams(-1, -1);
        ScreensCoordinatorLayout screensCoordinatorLayout = null;
        if (SheetUtilsKt.usesFormSheetPresentation(getScreen())) {
            scrollingViewBehavior = createBottomSheetBehaviour();
        } else if (this.isToolbarTranslucent) {
            scrollingViewBehavior = null;
        } else {
            scrollingViewBehavior = new AppBarLayout.ScrollingViewBehavior();
        }
        $this$onCreateView_u24lambda_u244.setBehavior(scrollingViewBehavior);
        screen.setLayoutParams($this$onCreateView_u24lambda_u244);
        ScreensCoordinatorLayout screensCoordinatorLayout2 = this.coordinatorLayout;
        if (screensCoordinatorLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
            screensCoordinatorLayout2 = null;
        }
        screensCoordinatorLayout2.addView(ViewExtKt.recycle(getScreen()));
        if (!SheetUtilsKt.usesFormSheetPresentation(getScreen())) {
            Context it = getContext();
            if (it != null) {
                $this$onCreateView_u24lambda_u246 = new AppBarLayout(it);
                $this$onCreateView_u24lambda_u246.setBackgroundColor(0);
                $this$onCreateView_u24lambda_u246.setLayoutParams(new AppBarLayout.LayoutParams(-1, -2));
            } else {
                $this$onCreateView_u24lambda_u246 = null;
            }
            this.appBarLayout = $this$onCreateView_u24lambda_u246;
            ScreensCoordinatorLayout screensCoordinatorLayout3 = this.coordinatorLayout;
            if (screensCoordinatorLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
                screensCoordinatorLayout3 = null;
            }
            screensCoordinatorLayout3.addView(this.appBarLayout);
            if (this.isToolbarShadowHidden && (appBarLayout2 = this.appBarLayout) != null) {
                appBarLayout2.setTargetElevation(0.0f);
            }
            Toolbar it2 = this.toolbar;
            if (it2 != null && (appBarLayout = this.appBarLayout) != null) {
                appBarLayout.addView(ViewExtKt.recycle(it2));
            }
            setHasOptionsMenu(true);
        } else {
            getScreen().setClipToOutline(true);
            attachShapeToScreen(getScreen());
            getScreen().setElevation(getScreen().getSheetElevation());
            final SheetDelegate sheetDelegate = requireSheetDelegate();
            BottomSheetBehavior<Screen> sheetBehavior = getScreen().getSheetBehavior();
            Intrinsics.checkNotNull(sheetBehavior);
            SheetDelegate.configureBottomSheetBehaviour$react_native_screens_debug$default(sheetDelegate, sheetBehavior, null, 0, 6, null);
            DimmingViewManager dimmingDelegate = requireDimmingDelegate(true);
            Screen screen2 = getScreen();
            ScreensCoordinatorLayout screensCoordinatorLayout4 = this.coordinatorLayout;
            if (screensCoordinatorLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
                screensCoordinatorLayout4 = null;
            }
            dimmingDelegate.onViewHierarchyCreated(screen2, screensCoordinatorLayout4);
            Screen screen3 = getScreen();
            BottomSheetBehavior<Screen> sheetBehavior2 = getScreen().getSheetBehavior();
            Intrinsics.checkNotNull(sheetBehavior2);
            dimmingDelegate.onBehaviourAttached(screen3, sheetBehavior2);
            if (!getScreen().getSheetShouldOverflowTopInset()) {
                this.sheetTransitionCoordinator = new BottomSheetTransitionCoordinator();
                BottomSheetTransitionCoordinator bottomSheetTransitionCoordinator = this.sheetTransitionCoordinator;
                if (bottomSheetTransitionCoordinator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sheetTransitionCoordinator");
                    bottomSheetTransitionCoordinator = null;
                }
                attachInsetsAndLayoutListenersToBottomSheet(bottomSheetTransitionCoordinator);
            }
            ScreenContainer container2 = getScreen().getContainer();
            Intrinsics.checkNotNull(container2);
            ScreensCoordinatorLayout screensCoordinatorLayout5 = this.coordinatorLayout;
            if (screensCoordinatorLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
                screensCoordinatorLayout5 = null;
            }
            screensCoordinatorLayout5.measure(View.MeasureSpec.makeMeasureSpec(container2.getWidth(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(container2.getHeight(), BasicMeasure.EXACTLY));
            ScreensCoordinatorLayout screensCoordinatorLayout6 = this.coordinatorLayout;
            if (screensCoordinatorLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
                screensCoordinatorLayout6 = null;
            }
            screensCoordinatorLayout6.layout(0, 0, container2.getWidth(), container2.getHeight());
            if (Build.VERSION.SDK_INT < 30) {
                BottomSheetWindowInsetListenerChain bottomSheetWindowInsetListenerChain = requireBottomSheetWindowInsetsListenerChain$react_native_screens_debug();
                bottomSheetWindowInsetListenerChain.addListener(new OnApplyWindowInsetsListener() { // from class: com.swmansion.rnscreens.ScreenStackFragment$$ExternalSyntheticLambda0
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                        return ScreenStackFragment.onCreateView$lambda$8(sheetDelegate, view, windowInsetsCompat);
                    }
                });
                ViewCompat.setOnApplyWindowInsetsListener(getScreen(), bottomSheetWindowInsetListenerChain);
            }
            ViewCompat.setWindowInsetsAnimationCallback(getScreen(), new WindowInsetsAnimationCompat.Callback() { // from class: com.swmansion.rnscreens.ScreenStackFragment$onCreateView$insetsAnimationCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                public void onPrepare(WindowInsetsAnimationCompat animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onPrepare(animation);
                    if ((animation.getTypeMask() & WindowInsetsCompat.Type.ime()) != 0) {
                        sheetDelegate.notifyKeyboardAnimationStart$react_native_screens_debug();
                    }
                }

                @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                public WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
                    if (Build.VERSION.SDK_INT >= 30) {
                        sheetDelegate.handleKeyboardInsetsProgress$react_native_screens_debug(insets);
                    }
                    return insets;
                }

                @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                public void onEnd(WindowInsetsAnimationCompat animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onEnd(animation);
                    if ((animation.getTypeMask() & WindowInsetsCompat.Type.ime()) != 0) {
                        sheetDelegate.notifyKeyboardAnimationEnd$react_native_screens_debug();
                    }
                    this.getScreen().onSheetYTranslationChanged$react_native_screens_debug();
                }
            });
        }
        ScreensCoordinatorLayout screensCoordinatorLayout7 = this.coordinatorLayout;
        if (screensCoordinatorLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
        } else {
            screensCoordinatorLayout = screensCoordinatorLayout7;
        }
        return screensCoordinatorLayout;
    }

    static final WindowInsetsCompat onCreateView$lambda$8(SheetDelegate $sheetDelegate, View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        $sheetDelegate.handleKeyboardInsetsProgress$react_native_screens_debug(windowInsets);
        return windowInsets;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ScreenStackHeaderConfig screenStackHeaderConfig = this.lastActiveHeaderConfig;
        if (screenStackHeaderConfig != null) {
            FragmentActivity activity = getActivity();
            screenStackHeaderConfig.clearActionBarIfOwned$react_native_screens_debug(activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null);
        }
        this.lastActiveHeaderConfig = null;
        detachInsetsAndLayoutListenersFromContainer();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int transit, boolean enter, int nextAnim) {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public Animator onCreateAnimator(int transit, boolean enter, int nextAnim) {
        if (SheetUtilsKt.usesFormSheetPresentation(getScreen())) {
            return enter ? createSheetEnterAnimator() : createSheetExitAnimator();
        }
        return null;
    }

    private final Animator createSheetEnterAnimator() {
        SheetDelegate sheetDelegate = requireSheetDelegate();
        ScreensCoordinatorLayout screensCoordinatorLayout = null;
        DimmingViewManager dimmingDelegate = requireDimmingDelegate$default(this, false, 1, null);
        Screen screen = getScreen();
        ScreensCoordinatorLayout screensCoordinatorLayout2 = this.coordinatorLayout;
        if (screensCoordinatorLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
        } else {
            screensCoordinatorLayout = screensCoordinatorLayout2;
        }
        SheetDelegate.SheetAnimationContext sheetAnimationContext = new SheetDelegate.SheetAnimationContext(this, screen, screensCoordinatorLayout, dimmingDelegate);
        return sheetDelegate.createSheetEnterAnimator$react_native_screens_debug(sheetAnimationContext);
    }

    private final Animator createSheetExitAnimator() {
        SheetDelegate sheetDelegate = requireSheetDelegate();
        ScreensCoordinatorLayout screensCoordinatorLayout = null;
        DimmingViewManager dimmingDelegate = requireDimmingDelegate$default(this, false, 1, null);
        Screen screen = getScreen();
        ScreensCoordinatorLayout screensCoordinatorLayout2 = this.coordinatorLayout;
        if (screensCoordinatorLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
        } else {
            screensCoordinatorLayout = screensCoordinatorLayout2;
        }
        SheetDelegate.SheetAnimationContext sheetAnimationContext = new SheetDelegate.SheetAnimationContext(this, screen, screensCoordinatorLayout, dimmingDelegate);
        return sheetDelegate.createSheetExitAnimator$react_native_screens_debug(sheetAnimationContext);
    }

    private final BottomSheetBehavior<Screen> createBottomSheetBehaviour() {
        return new BottomSheetBehavior<>();
    }

    private final Integer resolveBackgroundColor(Screen screen) {
        Integer screenColor;
        ColorStateList tintList;
        Drawable background = screen.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            screenColor = Integer.valueOf(colorDrawable.getColor());
        } else {
            Drawable background2 = screen.getBackground();
            MaterialShapeDrawable materialShapeDrawable = background2 instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) background2 : null;
            screenColor = (materialShapeDrawable == null || (tintList = materialShapeDrawable.getTintList()) == null) ? null : Integer.valueOf(tintList.getDefaultColor());
        }
        if (screenColor != null) {
            return screenColor;
        }
        ScreenContentWrapper contentWrapper = screen.getContentWrapper();
        if (contentWrapper == null) {
            return null;
        }
        Integer contentWrapperColor = ViewBackgroundUtilsKt.resolveBackgroundColor(contentWrapper);
        return contentWrapperColor;
    }

    private final void attachShapeToScreen(Screen screen) {
        float cornerSize = Math.max(PixelUtil.toPixelFromDIP(screen.getSheetCornerRadius()), 0.0f);
        ShapeAppearanceModel.Builder $this$attachShapeToScreen_u24lambda_u249 = new ShapeAppearanceModel.Builder();
        $this$attachShapeToScreen_u24lambda_u249.setTopLeftCorner(0, cornerSize);
        $this$attachShapeToScreen_u24lambda_u249.setTopRightCorner(0, cornerSize);
        ShapeAppearanceModel shapeAppearanceModel = $this$attachShapeToScreen_u24lambda_u249.build();
        Intrinsics.checkNotNullExpressionValue(shapeAppearanceModel, "build(...)");
        MaterialShapeDrawable shape = new MaterialShapeDrawable(shapeAppearanceModel);
        Integer backgroundColor = resolveBackgroundColor(screen);
        shape.setTint(backgroundColor != null ? backgroundColor.intValue() : 0);
        screen.setBackground(shape);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        View view = this.lastFocusedChild;
        if (view != null) {
            view.requestFocus();
        }
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        if (DeviceUtils.INSTANCE.isPlatformAndroidTV(getContext())) {
            this.lastFocusedChild = findLastFocusedChild();
        }
        super.onStop();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (getScreen().isTranslucent()) {
            ScreenStackHeaderConfig headerConfig = getScreen().getHeaderConfig();
            boolean z = false;
            if (headerConfig != null && !headerConfig.getIsHeaderHidden()) {
                z = true;
            }
            if (z) {
                updateToolbarMenu(menu);
            }
        } else {
            updateToolbarMenu(menu);
        }
        super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        updateToolbarMenu(menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    private final boolean shouldShowSearchBar() {
        ScreenStackHeaderConfig config = getScreen().getHeaderConfig();
        int numberOfSubViews = config != null ? config.getConfigSubviewsCount() : 0;
        if (config != null && numberOfSubViews > 0) {
            for (int i = 0; i < numberOfSubViews; i++) {
                ScreenStackHeaderSubview subView = config.getConfigSubview(i);
                if (subView.getType() == ScreenStackHeaderSubview.Type.SEARCH_BAR) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void updateToolbarMenu(Menu menu) {
        menu.clear();
        if (shouldShowSearchBar()) {
            Context currentContext = getContext();
            if (this.searchView == null && currentContext != null) {
                CustomSearchView newSearchView = new CustomSearchView(currentContext, this);
                this.searchView = newSearchView;
                Function1<? super CustomSearchView, Unit> function1 = this.onSearchViewCreate;
                if (function1 != null) {
                    function1.invoke(newSearchView);
                }
            }
            MenuItem $this$updateToolbarMenu_u24lambda_u2410 = menu.add("");
            $this$updateToolbarMenu_u24lambda_u2410.setShowAsAction(2);
            $this$updateToolbarMenu_u24lambda_u2410.setActionView(this.searchView);
        }
    }

    private final View findLastFocusedChild() {
        Screen view = getScreen();
        while (true) {
            View focusedChild = null;
            if (view == null) {
                return null;
            }
            if (view.isFocused()) {
                return view;
            }
            if (view instanceof ViewGroup) {
                focusedChild = ((ViewGroup) view).getFocusedChild();
            }
            view = focusedChild;
        }
    }

    @Override // com.swmansion.rnscreens.ScreenStackFragmentWrapper
    public boolean canNavigateBack() {
        ScreenContainer container = getScreen().getContainer();
        if (!(container instanceof ScreenStack)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container".toString());
        }
        if (Intrinsics.areEqual(((ScreenStack) container).getRootScreen(), getScreen())) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof ScreenStackFragment) {
                return ((ScreenStackFragment) parentFragment).canNavigateBack();
            }
            return false;
        }
        return true;
    }

    @Override // com.swmansion.rnscreens.ScreenStackFragmentWrapper
    public void dismissFromContainer() {
        getScreenStack().dismiss(this);
    }

    private final void attachInsetsAndLayoutListenersToBottomSheet(final BottomSheetTransitionCoordinator sheetTransitionCoordinator) {
        final ScreenContainer container = getScreen().getContainer();
        if (container != null) {
            this.containerWithSheetListeners = container;
            if (Build.VERSION.SDK_INT >= 30) {
                View.OnApplyWindowInsetsListener insetsListener = new View.OnApplyWindowInsetsListener() { // from class: com.swmansion.rnscreens.ScreenStackFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return ScreenStackFragment.attachInsetsAndLayoutListenersToBottomSheet$lambda$15$lambda$12(container, this, view, windowInsets);
                    }
                };
                this.containerOnApplyWindowInsetsListener = insetsListener;
                container.setOnApplyWindowInsetsListener(insetsListener);
            } else {
                BottomSheetWindowInsetListenerChain bottomSheetWindowInsetListenerChain = requireBottomSheetWindowInsetsListenerChain$react_native_screens_debug();
                bottomSheetWindowInsetListenerChain.addListener(new OnApplyWindowInsetsListener() { // from class: com.swmansion.rnscreens.ScreenStackFragment$$ExternalSyntheticLambda2
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                        return ScreenStackFragment.attachInsetsAndLayoutListenersToBottomSheet$lambda$15$lambda$13(this.f$0, view, windowInsetsCompat);
                    }
                });
            }
            View.OnLayoutChangeListener layoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.swmansion.rnscreens.ScreenStackFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    sheetTransitionCoordinator.onScreenContainerLayoutChanged$react_native_screens_debug(this.getScreen());
                }
            };
            this.containerOnLayoutChangeListener = layoutChangeListener;
            container.addOnLayoutChangeListener(layoutChangeListener);
        }
    }

    static final WindowInsets attachInsetsAndLayoutListenersToBottomSheet$lambda$15$lambda$12(ScreenContainer $container, ScreenStackFragment this$0, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        WindowInsetsCompat insetsCompat = WindowInsetsCompat.toWindowInsetsCompat(insets, $container);
        Intrinsics.checkNotNullExpressionValue(insetsCompat, "toWindowInsetsCompat(...)");
        this$0.handleInsetsUpdateAndNotifyTransition(insetsCompat);
        return insets;
    }

    static final WindowInsetsCompat attachInsetsAndLayoutListenersToBottomSheet$lambda$15$lambda$13(ScreenStackFragment this$0, View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        this$0.handleInsetsUpdateAndNotifyTransition(windowInsets);
        return windowInsets;
    }

    private final void detachInsetsAndLayoutListenersFromContainer() {
        ScreenContainer container = this.containerWithSheetListeners;
        if (container != null) {
            if (this.containerOnLayoutChangeListener != null) {
                container.removeOnLayoutChangeListener(this.containerOnLayoutChangeListener);
            }
            if (this.containerOnApplyWindowInsetsListener != null) {
                container.setOnApplyWindowInsetsListener(null);
            }
        }
        this.containerWithSheetListeners = null;
        this.containerOnLayoutChangeListener = null;
        this.containerOnApplyWindowInsetsListener = null;
    }

    private final void handleInsetsUpdateAndNotifyTransition(WindowInsetsCompat insetsCompat) {
        if (Intrinsics.areEqual(this.lastInsetsCompat, insetsCompat)) {
            return;
        }
        this.lastInsetsCompat = insetsCompat;
        SheetDelegate sheetDelegate = requireSheetDelegate();
        BottomSheetBehavior<Screen> sheetBehavior = getScreen().getSheetBehavior();
        Intrinsics.checkNotNull(sheetBehavior);
        sheetDelegate.updateBottomSheetMetrics$react_native_screens_debug(sheetBehavior);
        ScreenContainer container = getScreen().getContainer();
        BottomSheetTransitionCoordinator bottomSheetTransitionCoordinator = null;
        if (container != null) {
            ScreensCoordinatorLayout screensCoordinatorLayout = this.coordinatorLayout;
            if (screensCoordinatorLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
                screensCoordinatorLayout = null;
            }
            screensCoordinatorLayout.forceLayout();
            ScreensCoordinatorLayout screensCoordinatorLayout2 = this.coordinatorLayout;
            if (screensCoordinatorLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
                screensCoordinatorLayout2 = null;
            }
            screensCoordinatorLayout2.measure(View.MeasureSpec.makeMeasureSpec(container.getWidth(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(container.getHeight(), BasicMeasure.EXACTLY));
            ScreensCoordinatorLayout screensCoordinatorLayout3 = this.coordinatorLayout;
            if (screensCoordinatorLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
                screensCoordinatorLayout3 = null;
            }
            screensCoordinatorLayout3.layout(0, 0, container.getWidth(), container.getHeight());
        }
        getScreen().onBottomSheetBehaviorDidLayout$react_native_screens_debug(true);
        BottomSheetTransitionCoordinator bottomSheetTransitionCoordinator2 = this.sheetTransitionCoordinator;
        if (bottomSheetTransitionCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheetTransitionCoordinator");
        } else {
            bottomSheetTransitionCoordinator = bottomSheetTransitionCoordinator2;
        }
        bottomSheetTransitionCoordinator.onScreenContainerInsetsApplied$react_native_screens_debug(getScreen());
    }

    static /* synthetic */ DimmingViewManager requireDimmingDelegate$default(ScreenStackFragment screenStackFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return screenStackFragment.requireDimmingDelegate(z);
    }

    private final DimmingViewManager requireDimmingDelegate(boolean forceCreation) {
        if (this.dimmingDelegate == null || forceCreation) {
            DimmingViewManager dimmingViewManager = this.dimmingDelegate;
            if (dimmingViewManager != null) {
                dimmingViewManager.invalidate(getScreen().getSheetBehavior());
            }
            this.dimmingDelegate = new DimmingViewManager(getScreen().getReactContext(), getScreen());
        }
        DimmingViewManager dimmingViewManager2 = this.dimmingDelegate;
        Intrinsics.checkNotNull(dimmingViewManager2);
        return dimmingViewManager2;
    }

    private final SheetDelegate requireSheetDelegate() {
        if (this.sheetDelegate == null) {
            this.sheetDelegate = new SheetDelegate(getScreen());
        }
        SheetDelegate sheetDelegate = this.sheetDelegate;
        Intrinsics.checkNotNull(sheetDelegate);
        return sheetDelegate;
    }

    public final BottomSheetWindowInsetListenerChain requireBottomSheetWindowInsetsListenerChain$react_native_screens_debug() {
        if (this.bottomSheetWindowInsetListenerChain == null) {
            this.bottomSheetWindowInsetListenerChain = new BottomSheetWindowInsetListenerChain();
        }
        BottomSheetWindowInsetListenerChain bottomSheetWindowInsetListenerChain = this.bottomSheetWindowInsetListenerChain;
        Intrinsics.checkNotNull(bottomSheetWindowInsetListenerChain);
        return bottomSheetWindowInsetListenerChain;
    }
}
