package com.swmansion.rnscreens;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.bottomsheet.SheetUtilsKt;
import com.swmansion.rnscreens.events.StackFinishTransitioningEvent;
import com.swmansion.rnscreens.stack.views.ChildrenDrawingOrderStrategy;
import com.swmansion.rnscreens.stack.views.ReverseFromIndex;
import com.swmansion.rnscreens.stack.views.ReverseOrder;
import com.swmansion.rnscreens.stack.views.ScreensCoordinatorLayout;
import com.swmansion.rnscreens.utils.FragmentTransactionKtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ScreenStack.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 Q2\u00020\u0001:\u0002PQB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\bJ\u0010\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020$H\u0014J\u0010\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00020\u001aH\u0016J\u0010\u00100\u001a\u00020!2\u0006\u0010/\u001a\u00020\u001aH\u0016J\u0015\u00101\u001a\u00020!2\u0006\u0010/\u001a\u000202H\u0000¢\u0006\u0002\b3J\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\rJ\b\u00106\u001a\u00020!H\u0002J\u0010\u00107\u001a\u00020!2\u0006\u00108\u001a\u000209H\u0016J\u0006\u0010:\u001a\u00020\u0015J\b\u0010;\u001a\u00020!H\u0016J\u0012\u0010<\u001a\u00020\u00152\b\u0010=\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010>\u001a\u00020!H\u0016J\r\u0010?\u001a\u00020!H\u0000¢\u0006\u0002\b@J\b\u0010A\u001a\u00020\u0015H\u0002J\u0018\u0010B\u001a\u00020!2\u0006\u0010-\u001a\u00020$2\u0006\u0010C\u001a\u00020\u0015H\u0002J\b\u0010D\u001a\u00020!H\u0014J\b\u0010E\u001a\u00020!H\u0002J\u0010\u0010F\u001a\u00020!2\u0006\u0010G\u001a\u00020HH\u0014J \u0010I\u001a\u00020\u00152\u0006\u0010G\u001a\u00020H2\u0006\u0010J\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020LH\u0014J\u0014\u0010M\u001a\u00020!2\n\u0010N\u001a\u00060\u0011R\u00020\u0000H\u0002J\f\u0010O\u001a\u00060\u0011R\u00020\u0000H\u0002R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u0004\u0018\u00010$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R!\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b+\u0010&¨\u0006R"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStack;", "Lcom/swmansion/rnscreens/ScreenContainer;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", StackTraceHelper.STACK_KEY, "Ljava/util/ArrayList;", "Lcom/swmansion/rnscreens/ScreenStackFragmentWrapper;", "Lkotlin/collections/ArrayList;", "dismissedWrappers", "", "preloadedWrappers", "", "Lcom/swmansion/rnscreens/ScreenFragmentWrapper;", "drawingOpPool", "", "Lcom/swmansion/rnscreens/ScreenStack$DrawingOp;", "drawingOps", "topScreenWrapper", "removalTransitionStarted", "", "currentVisibleBottom", "childrenDrawingOrderStrategy", "Lcom/swmansion/rnscreens/stack/views/ChildrenDrawingOrderStrategy;", "disappearingTransitioningChildren", "Landroid/view/View;", "goingForward", "getGoingForward", "()Z", "setGoingForward", "(Z)V", "dismiss", "", "screenFragment", "topScreen", "Lcom/swmansion/rnscreens/Screen;", "getTopScreen", "()Lcom/swmansion/rnscreens/Screen;", "fragments", "getFragments", "()Ljava/util/ArrayList;", "rootScreen", "getRootScreen", "adapt", "screen", "startViewTransition", "view", "endViewTransition", "onViewTransitionEnd", "Lcom/swmansion/rnscreens/stack/views/ScreensCoordinatorLayout;", "onViewTransitionEnd$react_native_screens_debug", "getScreenIds", "", "dispatchOnFinishTransitioning", "removeScreenAt", "index", "", "popToRoot", "removeAllScreens", "hasScreen", "screenFragmentWrapper", "onUpdate", "updateA11yForVisibleScreens", "updateA11yForVisibleScreens$react_native_screens_debug", "shouldDisableFocusabilityBeneathTopScreen", "changeScreenFocusability", "focusable", "notifyContainerUpdate", "drawAndRelease", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "drawChild", "child", "drawingTime", "", "performDraw", "op", "obtainDrawingOp", "DrawingOp", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStack extends ScreenContainer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "ScreenStack";
    private ChildrenDrawingOrderStrategy childrenDrawingOrderStrategy;
    private ScreenFragmentWrapper currentVisibleBottom;
    private List<View> disappearingTransitioningChildren;
    private final Set<ScreenStackFragmentWrapper> dismissedWrappers;
    private final List<DrawingOp> drawingOpPool;
    private List<DrawingOp> drawingOps;
    private boolean goingForward;
    private List<? extends ScreenFragmentWrapper> preloadedWrappers;
    private boolean removalTransitionStarted;
    private final ArrayList<ScreenStackFragmentWrapper> stack;
    private ScreenStackFragmentWrapper topScreenWrapper;

    /* JADX INFO: compiled from: ScreenStack.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Screen.StackPresentation.values().length];
            try {
                iArr[Screen.StackPresentation.FORM_SHEET.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ScreenStack(Context context) {
        super(context);
        this.stack = new ArrayList<>();
        this.dismissedWrappers = new HashSet();
        this.preloadedWrappers = new ArrayList();
        this.drawingOpPool = new ArrayList();
        this.drawingOps = new ArrayList();
        this.disappearingTransitioningChildren = new ArrayList();
    }

    public final boolean getGoingForward() {
        return this.goingForward;
    }

    public final void setGoingForward(boolean z) {
        this.goingForward = z;
    }

    public final void dismiss(ScreenStackFragmentWrapper screenFragment) {
        Intrinsics.checkNotNullParameter(screenFragment, "screenFragment");
        this.dismissedWrappers.add(screenFragment);
        performUpdatesNow();
    }

    @Override // com.swmansion.rnscreens.ScreenContainer
    public Screen getTopScreen() {
        ScreenStackFragmentWrapper screenStackFragmentWrapper = this.topScreenWrapper;
        if (screenStackFragmentWrapper != null) {
            return screenStackFragmentWrapper.getScreen();
        }
        return null;
    }

    public final ArrayList<ScreenStackFragmentWrapper> getFragments() {
        return this.stack;
    }

    public final Screen getRootScreen() {
        Object element$iv;
        Screen screen;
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
        } while (CollectionsKt.contains(this.dismissedWrappers, it));
        ScreenFragmentWrapper screenFragmentWrapper = (ScreenFragmentWrapper) element$iv;
        if (screenFragmentWrapper == null || (screen = screenFragmentWrapper.getScreen()) == null) {
            throw new IllegalStateException("[RNScreens] Stack has no root screen set");
        }
        return screen;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.rnscreens.ScreenContainer
    public ScreenStackFragmentWrapper adapt(Screen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return WhenMappings.$EnumSwitchMapping$0[screen.getStackPresentation().ordinal()] == 1 ? new ScreenStackFragment(screen) : new ScreenStackFragment(screen);
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        ChildrenDrawingOrderStrategy childrenDrawingOrderStrategy;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof ScreensCoordinatorLayout)) {
            throw new IllegalStateException(("[RNScreens] Unexpected type of ScreenStack direct subview " + view.getClass()).toString());
        }
        super.startViewTransition(view);
        if (((ScreensCoordinatorLayout) view).getFragment().isRemoving()) {
            this.disappearingTransitioningChildren.add(view);
        }
        if (!this.disappearingTransitioningChildren.isEmpty() && (childrenDrawingOrderStrategy = this.childrenDrawingOrderStrategy) != null) {
            childrenDrawingOrderStrategy.enable();
        }
        this.removalTransitionStarted = true;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        ChildrenDrawingOrderStrategy childrenDrawingOrderStrategy;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof ScreensCoordinatorLayout)) {
            throw new IllegalArgumentException(("[RNScreens] Expected children of type: " + ScreensCoordinatorLayout.class.getSimpleName()).toString());
        }
        if (((ScreensCoordinatorLayout) view).getBlockFrameworkTransitionFinalization()) {
            return;
        }
        super.endViewTransition(view);
        this.disappearingTransitioningChildren.remove(view);
        if (this.disappearingTransitioningChildren.isEmpty() && (childrenDrawingOrderStrategy = this.childrenDrawingOrderStrategy) != null) {
            childrenDrawingOrderStrategy.disable();
        }
        if (this.removalTransitionStarted) {
            this.removalTransitionStarted = false;
            dispatchOnFinishTransitioning();
        }
    }

    public final void onViewTransitionEnd$react_native_screens_debug(ScreensCoordinatorLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.removalTransitionStarted) {
            dispatchOnFinishTransitioning();
        }
        if (view.getNeedsTransitionFinalization()) {
            if (view.getBlockFrameworkTransitionFinalization()) {
                throw new IllegalStateException("[RNScreens] Attempt to finalize transition on view that blocks the action!".toString());
            }
            endViewTransition(view);
        }
    }

    public final List<String> getScreenIds() {
        Iterable $this$map$iv = this.screenWrappers;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ScreenFragmentWrapper it = (ScreenFragmentWrapper) item$iv$iv;
            destination$iv$iv.add(it.getScreen().getScreenId());
        }
        return (List) destination$iv$iv;
    }

    private final void dispatchOnFinishTransitioning() {
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new StackFinishTransitioningEvent(surfaceId, getId()));
        }
    }

    @Override // com.swmansion.rnscreens.ScreenContainer
    public void removeScreenAt(int index) {
        Set<ScreenStackFragmentWrapper> set = this.dismissedWrappers;
        TypeIntrinsics.asMutableCollection(set).remove(getScreenFragmentWrapperAt(index));
        super.removeScreenAt(index);
    }

    public final boolean popToRoot() {
        int lastActiveIndex;
        List $this$indexOfFirst$iv = this.screenWrappers;
        int index$iv = 0;
        Iterator<ScreenFragmentWrapper> it = $this$indexOfFirst$iv.iterator();
        while (true) {
            lastActiveIndex = -1;
            if (it.hasNext()) {
                Object item$iv = it.next();
                ScreenFragmentWrapper it2 = (ScreenFragmentWrapper) item$iv;
                if (it2.getScreen().getActivityState() != Screen.ActivityState.INACTIVE) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        List $this$indexOfLast$iv = this.screenWrappers;
        ListIterator<ScreenFragmentWrapper> listIterator = $this$indexOfLast$iv.listIterator($this$indexOfLast$iv.size());
        while (listIterator.hasPrevious()) {
            ScreenFragmentWrapper it3 = listIterator.previous();
            if (it3.getScreen().getActivityState() != Screen.ActivityState.INACTIVE) {
                lastActiveIndex = listIterator.nextIndex();
                break;
            }
        }
        if (index$iv < 0 || lastActiveIndex <= index$iv) {
            return false;
        }
        int screenIndex = index$iv + 1;
        if (screenIndex <= lastActiveIndex) {
            while (true) {
                notifyScreenDetached(this.screenWrappers.get(screenIndex).getScreen());
                if (screenIndex == lastActiveIndex) {
                    break;
                }
                screenIndex++;
            }
        }
        return true;
    }

    @Override // com.swmansion.rnscreens.ScreenContainer
    public void removeAllScreens() {
        this.dismissedWrappers.clear();
        super.removeAllScreens();
    }

    @Override // com.swmansion.rnscreens.ScreenContainer
    public boolean hasScreen(ScreenFragmentWrapper screenFragmentWrapper) {
        return super.hasScreen(screenFragmentWrapper) && !CollectionsKt.contains(this.dismissedWrappers, screenFragmentWrapper);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0050  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.swmansion.rnscreens.ScreenFragmentWrapper] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // com.swmansion.rnscreens.ScreenContainer
    public void onUpdate() {
        Screen screen;
        int dismissedTransparentScreenApproxCount;
        Screen.StackAnimation stackAnimation;
        Screen screen2;
        final Ref.ObjectRef newTop = new Ref.ObjectRef();
        final Ref.ObjectRef visibleBottom = new Ref.ObjectRef();
        this.childrenDrawingOrderStrategy = null;
        Sequence notDismissedWrappers = SequencesKt.filter(CollectionsKt.asSequence(CollectionsKt.asReversedMutable(this.screenWrappers)), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$7(this.f$0, (ScreenFragmentWrapper) obj));
            }
        });
        newTop.element = SequencesKt.firstOrNull(notDismissedWrappers);
        T t = (ScreenFragmentWrapper) SequencesKt.firstOrNull(SequencesKt.dropWhile(notDismissedWrappers, new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$8((ScreenFragmentWrapper) obj));
            }
        }));
        if (t == 0) {
            t = 0;
        } else if (t == newTop.element) {
            t = 0;
        }
        visibleBottom.element = t;
        this.currentVisibleBottom = (ScreenFragmentWrapper) visibleBottom.element;
        boolean shouldUseOpenAnimation = true;
        Screen.StackAnimation stackAnimation2 = null;
        boolean newTopAlreadyInStack = CollectionsKt.contains(this.stack, newTop.element) && !CollectionsKt.contains(this.preloadedWrappers, newTop.element);
        boolean topScreenWillChange = newTop.element != this.topScreenWrapper;
        if (newTop.element == 0 || newTopAlreadyInStack) {
            if (newTop.element != 0 && this.topScreenWrapper != null && topScreenWillChange) {
                shouldUseOpenAnimation = false;
                ScreenStackFragmentWrapper screenStackFragmentWrapper = this.topScreenWrapper;
                stackAnimation2 = (screenStackFragmentWrapper == null || (screen = screenStackFragmentWrapper.getScreen()) == null) ? null : screen.getStackAnimation();
            }
        } else if (this.topScreenWrapper != null) {
            ScreenStackFragmentWrapper it = this.topScreenWrapper;
            boolean previousTopScreenRemainsInStack = it != null && this.screenWrappers.contains(it);
            boolean isPushReplace = ((ScreenFragmentWrapper) newTop.element).getScreen().getReplaceAnimation() == Screen.ReplaceAnimation.PUSH;
            shouldUseOpenAnimation = previousTopScreenRemainsInStack || isPushReplace;
            if (shouldUseOpenAnimation) {
                screen2 = ((ScreenFragmentWrapper) newTop.element).getScreen();
            } else {
                ScreenStackFragmentWrapper screenStackFragmentWrapper2 = this.topScreenWrapper;
                if (screenStackFragmentWrapper2 == null || (screen2 = screenStackFragmentWrapper2.getScreen()) == null) {
                    stackAnimation = null;
                }
                stackAnimation2 = stackAnimation;
            }
            stackAnimation = screen2.getStackAnimation();
            stackAnimation2 = stackAnimation;
        } else {
            stackAnimation2 = Screen.StackAnimation.NONE;
            this.goingForward = true;
        }
        this.goingForward = shouldUseOpenAnimation;
        if (shouldUseOpenAnimation && newTop.element != 0 && INSTANCE.needsDrawReordering((ScreenFragmentWrapper) newTop.element, stackAnimation2) && visibleBottom.element == 0) {
            this.childrenDrawingOrderStrategy = new ReverseOrder();
        } else if (newTop.element != 0 && newTopAlreadyInStack) {
            ScreenStackFragmentWrapper screenStackFragmentWrapper3 = this.topScreenWrapper;
            if ((screenStackFragmentWrapper3 != null && screenStackFragmentWrapper3.isTranslucent()) && !((ScreenFragmentWrapper) newTop.element).isTranslucent() && (dismissedTransparentScreenApproxCount = SequencesKt.count(SequencesKt.takeWhile(CollectionsKt.asSequence(CollectionsKt.asReversedMutable(this.stack)), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ScreenStack.onUpdate$lambda$11(newTop, (ScreenStackFragmentWrapper) obj));
                }
            }))) > 1) {
                this.childrenDrawingOrderStrategy = new ReverseFromIndex(Math.max((CollectionsKt.getLastIndex(this.stack) - dismissedTransparentScreenApproxCount) + 1, 0));
            }
        }
        FragmentTransaction transaction = createTransaction();
        if (stackAnimation2 != null) {
            FragmentTransactionKtKt.setTweenAnimations(transaction, stackAnimation2, shouldUseOpenAnimation);
        }
        for (Object element$iv : SequencesKt.filter(CollectionsKt.asSequence(this.stack), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$23$lambda$12(this.f$0, (ScreenStackFragmentWrapper) obj));
            }
        })) {
            ScreenStackFragmentWrapper wrapper = (ScreenStackFragmentWrapper) element$iv;
            transaction.remove(wrapper.getFragment());
        }
        Sequence $this$forEach$iv = SequencesKt.filter(SequencesKt.takeWhile(CollectionsKt.asSequence(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$23$lambda$14(visibleBottom, (ScreenFragmentWrapper) obj));
            }
        }), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$23$lambda$15(newTop, this, (ScreenFragmentWrapper) obj));
            }
        });
        for (Object element$iv2 : $this$forEach$iv) {
            ScreenFragmentWrapper wrapper2 = (ScreenFragmentWrapper) element$iv2;
            transaction.remove(wrapper2.getFragment());
            $this$forEach$iv = $this$forEach$iv;
        }
        if (visibleBottom.element != 0 && !((ScreenFragmentWrapper) visibleBottom.element).getFragment().isAdded()) {
            final ScreenFragmentWrapper top = (ScreenFragmentWrapper) newTop.element;
            for (Object element$iv3 : SequencesKt.filter(SequencesKt.dropWhile(CollectionsKt.asSequence(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ScreenStack.onUpdate$lambda$23$lambda$17(visibleBottom, (ScreenFragmentWrapper) obj));
                }
            }), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ScreenStack.onUpdate$lambda$23$lambda$18(this.f$0, (ScreenFragmentWrapper) obj));
                }
            })) {
                ScreenFragmentWrapper wrapper3 = (ScreenFragmentWrapper) element$iv3;
                transaction.add(getId(), wrapper3.getFragment()).runOnCommit(new Runnable() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScreenStack.onUpdate$lambda$23$lambda$20$lambda$19(top);
                    }
                });
                visibleBottom = visibleBottom;
                notDismissedWrappers = notDismissedWrappers;
            }
        } else if (newTop.element != 0 && !((ScreenFragmentWrapper) newTop.element).getFragment().isAdded()) {
            if (SheetUtilsKt.requiresEnterTransitionPostponing(((ScreenFragmentWrapper) newTop.element).getScreen())) {
                ((ScreenFragmentWrapper) newTop.element).getFragment().postponeEnterTransition();
            }
            transaction.add(getId(), ((ScreenFragmentWrapper) newTop.element).getFragment());
        }
        T t2 = newTop.element;
        this.topScreenWrapper = t2 instanceof ScreenStackFragmentWrapper ? (ScreenStackFragmentWrapper) t2 : null;
        this.stack.clear();
        CollectionsKt.addAll(this.stack, SequencesKt.map(CollectionsKt.asSequence(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenStack.onUpdate$lambda$23$lambda$21((ScreenFragmentWrapper) obj);
            }
        }));
        this.preloadedWrappers = SequencesKt.toList(SequencesKt.filter(CollectionsKt.asSequence(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.ScreenStack$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$23$lambda$22((ScreenFragmentWrapper) obj));
            }
        }));
        updateA11yForVisibleScreens$react_native_screens_debug();
        transaction.commitNowAllowingStateLoss();
    }

    static final boolean onUpdate$lambda$7(ScreenStack this$0, ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (CollectionsKt.contains(this$0.dismissedWrappers, it) || it.getScreen().getActivityState() == Screen.ActivityState.INACTIVE) ? false : true;
    }

    static final boolean onUpdate$lambda$8(ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isTranslucent();
    }

    static final boolean onUpdate$lambda$11(Ref.ObjectRef $newTop, ScreenStackFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it != $newTop.element && it.isTranslucent();
    }

    static final boolean onUpdate$lambda$23$lambda$12(ScreenStack this$0, ScreenStackFragmentWrapper wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        return !this$0.screenWrappers.contains(wrapper) || this$0.dismissedWrappers.contains(wrapper);
    }

    static final boolean onUpdate$lambda$23$lambda$14(Ref.ObjectRef $visibleBottom, ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it != $visibleBottom.element;
    }

    static final boolean onUpdate$lambda$23$lambda$15(Ref.ObjectRef $newTop, ScreenStack this$0, ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !(it == $newTop.element || CollectionsKt.contains(this$0.dismissedWrappers, it)) || it.getScreen().getActivityState() == Screen.ActivityState.INACTIVE;
    }

    static final boolean onUpdate$lambda$23$lambda$17(Ref.ObjectRef $visibleBottom, ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it != $visibleBottom.element;
    }

    static final boolean onUpdate$lambda$23$lambda$18(ScreenStack this$0, ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (CollectionsKt.contains(this$0.dismissedWrappers, it) || it.getScreen().getActivityState() == Screen.ActivityState.INACTIVE) ? false : true;
    }

    static final void onUpdate$lambda$23$lambda$20$lambda$19(ScreenFragmentWrapper $top) {
        Screen screen;
        if ($top == null || (screen = $top.getScreen()) == null) {
            return;
        }
        screen.bringToFront();
    }

    static final ScreenStackFragmentWrapper onUpdate$lambda$23$lambda$21(ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (ScreenStackFragmentWrapper) it;
    }

    static final boolean onUpdate$lambda$23$lambda$22(ScreenFragmentWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getScreen().getActivityState() == Screen.ActivityState.INACTIVE;
    }

    public final void updateA11yForVisibleScreens$react_native_screens_debug() {
        if (this.screenWrappers.size() > 1 && this.currentVisibleBottom != null && this.topScreenWrapper != null) {
            boolean shouldDisableFocusability = shouldDisableFocusabilityBeneathTopScreen();
            List<ScreenFragmentWrapper> screenFragmentsBeneathTop = CollectionsKt.asReversed(CollectionsKt.slice((List) this.screenWrappers, RangesKt.until(0, this.screenWrappers.size() - 1)));
            for (ScreenFragmentWrapper fragmentWrapper : screenFragmentsBeneathTop) {
                int accessibilityMode = shouldDisableFocusability ? 4 : 0;
                fragmentWrapper.getScreen().changeAccessibilityMode(accessibilityMode);
                changeScreenFocusability(fragmentWrapper.getScreen(), !shouldDisableFocusability);
                if (Intrinsics.areEqual(fragmentWrapper, this.currentVisibleBottom)) {
                    break;
                }
            }
        }
        Screen topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.changeAccessibilityMode(0);
        }
        Screen it = getTopScreen();
        if (it != null) {
            changeScreenFocusability(it, true);
        }
    }

    private final boolean shouldDisableFocusabilityBeneathTopScreen() {
        ScreenStackFragmentWrapper it = this.topScreenWrapper;
        if (it != null) {
            if (SheetUtilsKt.usesFormSheetPresentation(it.getScreen())) {
                return SheetUtilsKt.sheetShouldUseDimmingView(it.getScreen());
            }
            return it.isTranslucent();
        }
        return false;
    }

    private final void changeScreenFocusability(Screen screen, boolean focusable) {
        int descendantFocusability = focusable ? 262144 : 393216;
        if (Build.VERSION.SDK_INT >= 26) {
            screen.changeFocusability$react_native_screens_debug(focusable ? 16 : 0, descendantFocusability);
        } else {
            screen.changeFocusabilityCompat$react_native_screens_debug(focusable, descendantFocusability);
        }
    }

    @Override // com.swmansion.rnscreens.ScreenContainer
    protected void notifyContainerUpdate() {
        Iterable $this$forEach$iv = this.stack;
        for (Object element$iv : $this$forEach$iv) {
            ScreenStackFragmentWrapper it = (ScreenStackFragmentWrapper) element$iv;
            it.onContainerUpdate();
        }
    }

    private final void drawAndRelease() {
        List<DrawingOp> list = this.drawingOps;
        this.drawingOps = new ArrayList();
        for (DrawingOp op : list) {
            op.draw();
            this.drawingOpPool.add(op);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        ChildrenDrawingOrderStrategy childrenDrawingOrderStrategy = this.childrenDrawingOrderStrategy;
        if (childrenDrawingOrderStrategy != null) {
            childrenDrawingOrderStrategy.apply(this.drawingOps);
        }
        drawAndRelease();
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        List<DrawingOp> list = this.drawingOps;
        DrawingOp $this$drawChild_u24lambda_u2428 = obtainDrawingOp();
        $this$drawChild_u24lambda_u2428.setCanvas(canvas);
        $this$drawChild_u24lambda_u2428.setChild(child);
        $this$drawChild_u24lambda_u2428.setDrawingTime(drawingTime);
        list.add($this$drawChild_u24lambda_u2428);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performDraw(DrawingOp op) {
        Canvas canvas = op.getCanvas();
        Intrinsics.checkNotNull(canvas);
        super.drawChild(canvas, op.getChild(), op.getDrawingTime());
    }

    private final DrawingOp obtainDrawingOp() {
        return this.drawingOpPool.isEmpty() ? new DrawingOp() : this.drawingOpPool.remove(CollectionsKt.getLastIndex(this.drawingOpPool));
    }

    /* JADX INFO: compiled from: ScreenStack.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStack$DrawingOp;", "", "<init>", "(Lcom/swmansion/rnscreens/ScreenStack;)V", "canvas", "Landroid/graphics/Canvas;", "getCanvas", "()Landroid/graphics/Canvas;", "setCanvas", "(Landroid/graphics/Canvas;)V", "child", "Landroid/view/View;", "getChild", "()Landroid/view/View;", "setChild", "(Landroid/view/View;)V", "drawingTime", "", "getDrawingTime", "()J", "setDrawingTime", "(J)V", "draw", "", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DrawingOp {
        private Canvas canvas;
        private View child;
        private long drawingTime;

        public DrawingOp() {
        }

        public final Canvas getCanvas() {
            return this.canvas;
        }

        public final void setCanvas(Canvas canvas) {
            this.canvas = canvas;
        }

        public final View getChild() {
            return this.child;
        }

        public final void setChild(View view) {
            this.child = view;
        }

        public final long getDrawingTime() {
            return this.drawingTime;
        }

        public final void setDrawingTime(long j) {
            this.drawingTime = j;
        }

        public final void draw() {
            ScreenStack.this.performDraw(this);
            this.canvas = null;
            this.child = null;
            this.drawingTime = 0L;
        }
    }

    /* JADX INFO: compiled from: ScreenStack.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStack$Companion;", "", "<init>", "()V", "TAG", "", "needsDrawReordering", "", "fragmentWrapper", "Lcom/swmansion/rnscreens/ScreenFragmentWrapper;", "resolvedStackAnimation", "Lcom/swmansion/rnscreens/Screen$StackAnimation;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean needsDrawReordering(ScreenFragmentWrapper fragmentWrapper, Screen.StackAnimation resolvedStackAnimation) {
            Screen.StackAnimation stackAnimation = resolvedStackAnimation == null ? fragmentWrapper.getScreen().getStackAnimation() : resolvedStackAnimation;
            return (Build.VERSION.SDK_INT >= 33 || stackAnimation == Screen.StackAnimation.SLIDE_FROM_BOTTOM || stackAnimation == Screen.StackAnimation.FADE_FROM_BOTTOM || stackAnimation == Screen.StackAnimation.IOS_FROM_RIGHT || stackAnimation == Screen.StackAnimation.IOS_FROM_LEFT) && stackAnimation != Screen.StackAnimation.NONE;
        }
    }
}
