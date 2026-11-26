package com.swmansion.rnscreens;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.facebook.react.ReactRootView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.events.ScreenDismissedEvent;
import com.swmansion.rnscreens.gamma.common.FragmentProviding;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenContainer.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0013\u001a\u00020\rH\u0016J0\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0014J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\u0006\u0010\"\u001a\u00020\u0015J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H\u0014J\u0016\u0010&\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0018J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0018H\u0016J\b\u0010)\u001a\u00020\u0015H\u0016J\u000e\u0010-\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0018J\u000e\u0010.\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0018J\u0010\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u000bH\u0002J\u0010\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u00020\u0015H\u0002J\b\u00108\u001a\u000209H\u0004J\u0018\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020=H\u0002J\u0006\u0010>\u001a\u00020\u0015J\u0006\u0010?\u001a\u00020\u0015J\u000e\u0010@\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%J\u0006\u0010A\u001a\u00020\u0015J\u0018\u0010B\u001a\u00020\u00152\u0006\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020=H\u0002J\u0012\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020\bH\u0002J\u0012\u0010F\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010G\u001a\u00020\u0015H\u0014J\u0010\u0010H\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010I\u001a\u00020\u0015H\u0014J\u0018\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\u0018H\u0014J\b\u0010M\u001a\u00020\u0015H\u0002J\b\u0010N\u001a\u00020\u0015H\u0004J\u0006\u0010O\u001a\u00020\u0015J\b\u0010P\u001a\u00020\u0015H\u0016J\b\u0010Q\u001a\u00020\u0015H\u0014R \u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010*\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006R"}, d2 = {"Lcom/swmansion/rnscreens/ScreenContainer;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "screenWrappers", "Ljava/util/ArrayList;", "Lcom/swmansion/rnscreens/ScreenFragmentWrapper;", "Lkotlin/collections/ArrayList;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "isAttached", "", "needsUpdate", "isLayoutEnqueued", "layoutCallback", "Landroid/view/Choreographer$FrameCallback;", "parentScreenWrapper", "shouldDelayChildPressedState", "onLayout", "", "changed", "l", "", "t", "r", "b", "removeView", "view", "Landroid/view/View;", "requestLayout", "isNested", "()Z", "onChildUpdate", "adapt", "screen", "Lcom/swmansion/rnscreens/Screen;", "addScreen", "index", "removeScreenAt", "removeAllScreens", "screenCount", "getScreenCount", "()I", "getScreenAt", "getScreenFragmentWrapperAt", "topScreen", "getTopScreen", "()Lcom/swmansion/rnscreens/Screen;", "setFragmentManager", "fm", "findFragmentManagerForReactRootView", "rootView", "Lcom/facebook/react/ReactRootView;", "setupFragmentManager", "createTransaction", "Landroidx/fragment/app/FragmentTransaction;", "attachScreen", "transaction", "fragment", "Landroidx/fragment/app/Fragment;", "attachBelowTop", "detachBelowTop", "notifyScreenDetached", "notifyTopDetached", "detachScreen", "getActivityState", "Lcom/swmansion/rnscreens/Screen$ActivityState;", "screenFragmentWrapper", "hasScreen", "onAttachedToWindow", "removeMyFragments", "onDetachedFromWindow", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onScreenChanged", "performUpdatesNow", "performUpdates", "onUpdate", "notifyContainerUpdate", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ScreenContainer extends ViewGroup {
    protected FragmentManager fragmentManager;
    private boolean isAttached;
    private boolean isLayoutEnqueued;
    private final Choreographer.FrameCallback layoutCallback;
    private boolean needsUpdate;
    private ScreenFragmentWrapper parentScreenWrapper;
    protected final ArrayList<ScreenFragmentWrapper> screenWrappers;

    public ScreenContainer(Context context) {
        super(context);
        this.screenWrappers = new ArrayList<>();
        this.layoutCallback = new Choreographer.FrameCallback() { // from class: com.swmansion.rnscreens.ScreenContainer$layoutCallback$1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long frameTimeNanos) {
                this.this$0.isLayoutEnqueued = false;
                this.this$0.measure(View.MeasureSpec.makeMeasureSpec(this.this$0.getWidth(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(this.this$0.getHeight(), BasicMeasure.EXACTLY));
                this.this$0.layout(this.this$0.getLeft(), this.this$0.getTop(), this.this$0.getRight(), this.this$0.getBottom());
            }
        };
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int size = getChildCount();
        for (int i = 0; i < size; i++) {
            getChildAt(i).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (!this.isLayoutEnqueued && this.layoutCallback != null) {
            this.isLayoutEnqueued = true;
            ReactChoreographer.INSTANCE.getInstance().postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.layoutCallback);
        }
    }

    public final boolean isNested() {
        return this.parentScreenWrapper != null;
    }

    public final void onChildUpdate() {
        performUpdatesNow();
    }

    protected ScreenFragmentWrapper adapt(Screen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return new ScreenFragment(screen);
    }

    public final void addScreen(Screen screen, int index) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        ScreenFragmentWrapper fragment = adapt(screen);
        screen.setFragmentWrapper(fragment);
        this.screenWrappers.add(index, fragment);
        screen.setContainer(this);
        onScreenChanged();
    }

    public void removeScreenAt(int index) {
        this.screenWrappers.get(index).getScreen().setContainer(null);
        this.screenWrappers.remove(index);
        onScreenChanged();
    }

    public void removeAllScreens() {
        Iterator<ScreenFragmentWrapper> it = this.screenWrappers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ScreenFragmentWrapper next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ScreenFragmentWrapper screenFragment = next;
            screenFragment.getScreen().setContainer(null);
        }
        this.screenWrappers.clear();
        onScreenChanged();
    }

    public final int getScreenCount() {
        return this.screenWrappers.size();
    }

    public final Screen getScreenAt(int index) {
        return this.screenWrappers.get(index).getScreen();
    }

    public final ScreenFragmentWrapper getScreenFragmentWrapperAt(int index) {
        ScreenFragmentWrapper screenFragmentWrapper = this.screenWrappers.get(index);
        Intrinsics.checkNotNullExpressionValue(screenFragmentWrapper, "get(...)");
        return screenFragmentWrapper;
    }

    public Screen getTopScreen() {
        Object element$iv;
        ScreenFragmentWrapper it;
        Iterable $this$firstOrNull$iv = this.screenWrappers;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ScreenFragmentWrapper) element$iv;
        } while (!(getActivityState(it) == Screen.ActivityState.ON_TOP));
        ScreenFragmentWrapper screenFragmentWrapper = (ScreenFragmentWrapper) element$iv;
        if (screenFragmentWrapper != null) {
            return screenFragmentWrapper.getScreen();
        }
        return null;
    }

    private final void setFragmentManager(FragmentManager fm) {
        this.fragmentManager = fm;
        performUpdatesNow();
    }

    private final FragmentManager findFragmentManagerForReactRootView(ReactRootView rootView) {
        Context context = rootView.getContext();
        while (!(context instanceof FragmentActivity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!(context instanceof FragmentActivity)) {
            throw new IllegalStateException("In order to use RNScreens components your app's activity need to extend ReactActivity".toString());
        }
        if (((FragmentActivity) context).getSupportFragmentManager().getFragments().isEmpty()) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNull(supportFragmentManager);
            return supportFragmentManager;
        }
        try {
            FragmentManager childFragmentManager = FragmentManager.findFragment(rootView).getChildFragmentManager();
            Intrinsics.checkNotNull(childFragmentManager);
            return childFragmentManager;
        } catch (IllegalStateException e) {
            FragmentManager supportFragmentManager2 = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNull(supportFragmentManager2);
            return supportFragmentManager2;
        }
    }

    private final void setupFragmentManager() {
        Unit unit;
        Object parent = this;
        while (!(parent instanceof ReactRootView) && !(parent instanceof FragmentProviding) && ((ViewParent) parent).getParent() != null) {
            Object parent2 = ((ViewParent) parent).getParent();
            Intrinsics.checkNotNullExpressionValue(parent2, "getParent(...)");
            parent = parent2;
        }
        if (parent instanceof Screen) {
            ScreenFragmentWrapper fragmentWrapper = ((Screen) parent).getFragmentWrapper();
            if (fragmentWrapper != null) {
                this.parentScreenWrapper = fragmentWrapper;
                fragmentWrapper.addChildScreenContainer(this);
                FragmentManager childFragmentManager = fragmentWrapper.getFragment().getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                setFragmentManager(childFragmentManager);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IllegalStateException("Parent Screen does not have its Fragment attached".toString());
            }
            return;
        }
        if (parent instanceof FragmentProviding) {
            Fragment associatedFragment = ((FragmentProviding) parent).getAssociatedFragment();
            if (associatedFragment == null) {
                throw new IllegalStateException(("[RNScreens] Parent " + parent + " returned nullish fragment").toString());
            }
            FragmentManager fragmentManager = associatedFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(fragmentManager, "getChildFragmentManager(...)");
            setFragmentManager(fragmentManager);
            return;
        }
        if (!(parent instanceof ReactRootView)) {
            throw new IllegalStateException("ScreenContainer is not attached under ReactRootView".toString());
        }
        setFragmentManager(findFragmentManagerForReactRootView((ReactRootView) parent));
    }

    protected final FragmentTransaction createTransaction() {
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager == null) {
            throw new IllegalArgumentException("fragment manager is null when creating transaction".toString());
        }
        FragmentTransaction reorderingAllowed = fragmentManager.beginTransaction().setReorderingAllowed(true);
        Intrinsics.checkNotNullExpressionValue(reorderingAllowed, "setReorderingAllowed(...)");
        return reorderingAllowed;
    }

    private final void attachScreen(FragmentTransaction transaction, Fragment fragment) {
        transaction.add(getId(), fragment);
    }

    public final void attachBelowTop() {
        if (this.screenWrappers.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        FragmentTransaction transaction = createTransaction();
        Screen top = getTopScreen();
        Intrinsics.checkNotNull(top, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        Fragment fragment = top.getFragment();
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        detachScreen(transaction, fragment);
        attachScreen(transaction, this.screenWrappers.get(this.screenWrappers.size() - 2).getFragment());
        Fragment fragment2 = top.getFragment();
        Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        attachScreen(transaction, fragment2);
        transaction.commitNowAllowingStateLoss();
    }

    public final void detachBelowTop() {
        if (this.screenWrappers.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        FragmentTransaction transaction = createTransaction();
        detachScreen(transaction, this.screenWrappers.get(this.screenWrappers.size() - 2).getFragment());
        transaction.commitNowAllowingStateLoss();
    }

    public final void notifyScreenDetached(Screen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (getContext() instanceof ReactContext) {
            int surfaceId = UIManagerHelper.getSurfaceId(getContext());
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, screen.getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new ScreenDismissedEvent(surfaceId, screen.getId()));
            }
        }
    }

    public final void notifyTopDetached() {
        Screen top = getTopScreen();
        Intrinsics.checkNotNull(top, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        if (getContext() instanceof ReactContext) {
            int surfaceId = UIManagerHelper.getSurfaceId(getContext());
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, top.getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new ScreenDismissedEvent(surfaceId, top.getId()));
            }
        }
    }

    private final void detachScreen(FragmentTransaction transaction, Fragment fragment) {
        transaction.remove(fragment);
    }

    private final Screen.ActivityState getActivityState(ScreenFragmentWrapper screenFragmentWrapper) {
        return screenFragmentWrapper.getScreen().getActivityState();
    }

    public boolean hasScreen(ScreenFragmentWrapper screenFragmentWrapper) {
        return CollectionsKt.contains(this.screenWrappers, screenFragmentWrapper);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttached = true;
        setupFragmentManager();
    }

    private final void removeMyFragments(FragmentManager fragmentManager) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(transaction, "beginTransaction(...)");
        boolean hasFragments = false;
        for (Fragment fragment : fragmentManager.getFragments()) {
            if ((fragment instanceof ScreenFragment) && (((ScreenFragment) fragment).getScreen().getContainer() == this || (((ScreenFragment) fragment).getScreen().getContainer() == null && ((ScreenFragment) fragment).getId() == getId()))) {
                transaction.remove(fragment);
                hasFragments = true;
            }
        }
        if (hasFragments) {
            transaction.commitNowAllowingStateLoss();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        FragmentManager it = this.fragmentManager;
        if (it != null && !it.isDestroyed()) {
            removeMyFragments(it);
            it.executePendingTransactions();
        }
        ScreenFragmentWrapper screenFragmentWrapper = this.parentScreenWrapper;
        if (screenFragmentWrapper != null) {
            screenFragmentWrapper.removeChildScreenContainer(this);
        }
        this.parentScreenWrapper = null;
        super.onDetachedFromWindow();
        this.isAttached = false;
        int i = getChildCount();
        while (true) {
            i--;
            if (-1 < i) {
                removeViewAt(i);
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).measure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private final void onScreenChanged() {
        this.needsUpdate = true;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((ThemedReactContext) context).getReactApplicationContext().runOnUiQueueThread(new Runnable() { // from class: com.swmansion.rnscreens.ScreenContainer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.performUpdates();
            }
        });
    }

    protected final void performUpdatesNow() {
        this.needsUpdate = true;
        performUpdates();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    public final void performUpdates() {
        boolean z;
        if (this.needsUpdate && this.isAttached && this.fragmentManager != null) {
            FragmentManager fragmentManager = this.fragmentManager;
            if (fragmentManager != null) {
                z = fragmentManager.isDestroyed();
            }
            if (z) {
                return;
            }
            this.needsUpdate = false;
            onUpdate();
            notifyContainerUpdate();
        }
    }

    public void onUpdate() {
        FragmentTransaction it = createTransaction();
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null) {
            Set orphaned = new HashSet(fragmentManager.getFragments());
            Iterator<ScreenFragmentWrapper> it2 = this.screenWrappers.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                ScreenFragmentWrapper next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ScreenFragmentWrapper fragmentWrapper = next;
                if (getActivityState(fragmentWrapper) == Screen.ActivityState.INACTIVE && fragmentWrapper.getFragment().isAdded()) {
                    detachScreen(it, fragmentWrapper.getFragment());
                }
                orphaned.remove(fragmentWrapper.getFragment());
            }
            if (!orphaned.isEmpty()) {
                Set $this$toTypedArray$iv = orphaned;
                Fragment[] orphanedAry = (Fragment[]) $this$toTypedArray$iv.toArray(new Fragment[0]);
                for (Fragment fragment : orphanedAry) {
                    if ((fragment instanceof ScreenFragment) && ((ScreenFragment) fragment).getScreen().getContainer() == null) {
                        detachScreen(it, fragment);
                    }
                }
            }
            boolean transitioning = getTopScreen() == null;
            boolean addedBefore = false;
            ArrayList pendingFront = new ArrayList();
            Iterator<ScreenFragmentWrapper> it3 = this.screenWrappers.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                ScreenFragmentWrapper next2 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                ScreenFragmentWrapper fragmentWrapper2 = next2;
                fragmentWrapper2.getScreen().setTransitioning(transitioning);
                Screen.ActivityState activityState = getActivityState(fragmentWrapper2);
                if (activityState != Screen.ActivityState.INACTIVE) {
                    if (fragmentWrapper2.getFragment().isAdded()) {
                        if (addedBefore) {
                            detachScreen(it, fragmentWrapper2.getFragment());
                            pendingFront.add(fragmentWrapper2);
                        }
                    } else if (addedBefore) {
                        pendingFront.add(fragmentWrapper2);
                    } else {
                        addedBefore = true;
                        attachScreen(it, fragmentWrapper2.getFragment());
                    }
                }
            }
            Iterator it4 = pendingFront.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                Object next3 = it4.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                ScreenFragmentWrapper screenFragment = (ScreenFragmentWrapper) next3;
                attachScreen(it, screenFragment.getFragment());
            }
            it.commitNowAllowingStateLoss();
            return;
        }
        throw new IllegalArgumentException("fragment manager is null when performing update in ScreenContainer".toString());
    }

    protected void notifyContainerUpdate() {
        ScreenFragmentWrapper fragmentWrapper;
        Screen topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.onContainerUpdate();
    }
}
