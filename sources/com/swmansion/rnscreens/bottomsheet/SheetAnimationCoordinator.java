package com.swmansion.rnscreens.bottomsheet;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.Screen;
import com.swmansion.rnscreens.ScreenContainer;
import com.swmansion.rnscreens.ScreenContentWrapper;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.events.ScreenAnimationDelegate;
import com.swmansion.rnscreens.events.ScreenEventEmitter;
import com.swmansion.rnscreens.ext.FragmentExtKt;
import com.swmansion.rnscreens.transition.ExternalBoundaryValuesEvaluator;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SheetAnimationCoordinator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0015\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001eJ+\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0000¢\u0006\u0002\b%J.\u0010&\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002J.\u0010+\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002J\r\u0010,\u001a\u00020 H\u0000¢\u0006\u0002\b-J\r\u0010.\u001a\u00020 H\u0000¢\u0006\u0002\b/J\u0015\u00100\u001a\u00020 2\u0006\u00101\u001a\u000202H\u0000¢\u0006\u0002\b3J\u0010\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\fH\u0002J\b\u00106\u001a\u00020 H\u0002J\u0010\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020)H\u0002J\b\u00109\u001a\u00020)H\u0002J\b\u0010:\u001a\u00020\u0012H\u0002J\u0010\u0010;\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=H\u0002J \u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020)2\u0006\u0010@\u001a\u00020)2\u0006\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u00020 H\u0002J\u0014\u0010D\u001a\u00020 *\u00020\u00032\u0006\u0010E\u001a\u00020\fH\u0002J\f\u0010F\u001a\u00020 *\u00020\u0003H\u0002J \u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020LH\u0002R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/swmansion/rnscreens/bottomsheet/SheetAnimationCoordinator;", "", "screen", "Lcom/swmansion/rnscreens/Screen;", "<init>", "(Lcom/swmansion/rnscreens/Screen;)V", "screenRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getScreen", "()Lcom/swmansion/rnscreens/Screen;", "activeKeyboardAnimationsCount", "", "isKeyboardAnimationInProgress", "", "()Z", "isSheetAnimationInProgress", "currentContentAnimator", "Landroid/animation/ValueAnimator;", "lastKeyboardBottomOffset", "lastScreenContainerBottomOffset", "screenContainerRect", "Landroid/graphics/Rect;", "lastBottomSystemBarInset", "createSheetEnterAnimator", "Landroid/animation/Animator;", "sheetAnimationContext", "Lcom/swmansion/rnscreens/bottomsheet/SheetDelegate$SheetAnimationContext;", "createSheetEnterAnimator$react_native_screens_debug", "createSheetExitAnimator", "createSheetExitAnimator$react_native_screens_debug", "updateSheetContentHeightWithAnimation", "", "behavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "oldHeight", "newHeight", "updateSheetContentHeightWithAnimation$react_native_screens_debug", "animateContentExpanding", "clampedNewHeight", "currentTranslationY", "", "visibleDelta", "animateContentShrinking", "notifyKeyboardAnimationStart", "notifyKeyboardAnimationStart$react_native_screens_debug", "notifyKeyboardAnimationEnd", "notifyKeyboardAnimationEnd$react_native_screens_debug", "handleKeyboardInsetsProgress", "insets", "Landroidx/core/view/WindowInsetsCompat;", "handleKeyboardInsetsProgress$react_native_screens_debug", "computeSheetOffsetYWithIMEPresent", "keyboardHeight", "updateScreenContainerBottomOffset", "updateSheetTranslationY", "baseTranslationY", "calculateKeyboardShiftHidingBottomInset", "createSheetSlideInAnimator", "createSheetSlideOutAnimator", "coordinatorLayout", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "createDimmingViewAlphaAnimator", "from", "to", "dimmingDelegate", "Lcom/swmansion/rnscreens/bottomsheet/DimmingViewManager;", "cancelCurrentContentAnimation", "layoutBottomSheetAtHeight", ViewProps.HEIGHT, "finalizeBottomSheetLayoutUpdates", "attachCommonListeners", "animatorSet", "Landroid/animation/AnimatorSet;", "isEnter", "screenStackFragment", "Lcom/swmansion/rnscreens/ScreenStackFragment;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SheetAnimationCoordinator {
    private int activeKeyboardAnimationsCount;
    private ValueAnimator currentContentAnimator;
    private boolean isSheetAnimationInProgress;
    private int lastBottomSystemBarInset;
    private int lastKeyboardBottomOffset;
    private int lastScreenContainerBottomOffset;
    private final Rect screenContainerRect;
    private final WeakReference<Screen> screenRef;

    public SheetAnimationCoordinator(Screen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screenRef = new WeakReference<>(screen);
        this.screenContainerRect = new Rect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Screen getScreen() {
        Screen screen = this.screenRef.get();
        if (screen != null) {
            return screen;
        }
        throw new IllegalStateException("[RNScreens] Screen has been destroyed and shouldn't be the subject of any animations".toString());
    }

    private final boolean isKeyboardAnimationInProgress() {
        return this.activeKeyboardAnimationsCount > 0;
    }

    public final Animator createSheetEnterAnimator$react_native_screens_debug(SheetDelegate.SheetAnimationContext sheetAnimationContext) {
        Intrinsics.checkNotNullParameter(sheetAnimationContext, "sheetAnimationContext");
        AnimatorSet animatorSet = new AnimatorSet();
        DimmingViewManager dimmingDelegate = sheetAnimationContext.getDimmingDelegate();
        ScreenStackFragment screenStackFragment = sheetAnimationContext.getFragment();
        ValueAnimator alphaAnimator = createDimmingViewAlphaAnimator(0.0f, dimmingDelegate.getMaxAlpha(), dimmingDelegate);
        ValueAnimator slideAnimator = createSheetSlideInAnimator();
        AnimatorSet.Builder builderPlay = animatorSet.play(slideAnimator);
        if (!dimmingDelegate.willDimForDetentIndex(getScreen(), getScreen().getSheetInitialDetentIndex())) {
            builderPlay = null;
        }
        if (builderPlay != null) {
            builderPlay.with(alphaAnimator);
        }
        attachCommonListeners(animatorSet, true, screenStackFragment);
        return animatorSet;
    }

    public final Animator createSheetExitAnimator$react_native_screens_debug(SheetDelegate.SheetAnimationContext sheetAnimationContext) {
        Intrinsics.checkNotNullParameter(sheetAnimationContext, "sheetAnimationContext");
        AnimatorSet animatorSet = new AnimatorSet();
        CoordinatorLayout coordinatorLayout = sheetAnimationContext.getCoordinatorLayout();
        DimmingViewManager dimmingDelegate = sheetAnimationContext.getDimmingDelegate();
        ScreenStackFragment screenStackFragment = sheetAnimationContext.getFragment();
        ValueAnimator alphaAnimator = createDimmingViewAlphaAnimator(dimmingDelegate.getDimmingView().getAlpha(), 0.0f, dimmingDelegate);
        ValueAnimator slideAnimator = createSheetSlideOutAnimator(coordinatorLayout);
        animatorSet.play(alphaAnimator).with(slideAnimator);
        attachCommonListeners(animatorSet, false, screenStackFragment);
        return animatorSet;
    }

    public final void updateSheetContentHeightWithAnimation$react_native_screens_debug(BottomSheetBehavior<Screen> behavior, int oldHeight, int newHeight) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        float currentTranslationY = getScreen().getTranslationY();
        int clampedOldHeight = SheetUtilsKt.resolveClampedHeight(getScreen(), oldHeight, currentTranslationY);
        int clampedNewHeight = SheetUtilsKt.resolveClampedHeight(getScreen(), newHeight, currentTranslationY);
        if (this.isSheetAnimationInProgress || isKeyboardAnimationInProgress()) {
            BottomSheetBehaviorExtKt.updateMetrics$default(behavior, Integer.valueOf(clampedNewHeight), null, 2, null);
            layoutBottomSheetAtHeight(getScreen(), clampedNewHeight);
            finalizeBottomSheetLayoutUpdates(getScreen());
            return;
        }
        float visibleDelta = clampedNewHeight - clampedOldHeight;
        if (visibleDelta == 0.0f) {
            return;
        }
        if (visibleDelta > 0.0f) {
            animateContentExpanding(behavior, clampedNewHeight, currentTranslationY, visibleDelta);
        } else {
            animateContentShrinking(behavior, clampedNewHeight, currentTranslationY, visibleDelta);
        }
    }

    private final void animateContentExpanding(final BottomSheetBehavior<Screen> behavior, final int clampedNewHeight, float currentTranslationY, float visibleDelta) {
        Screen screen = getScreen();
        screen.setTranslationY(screen.getTranslationY() + visibleDelta);
        cancelCurrentContentAnimation();
        ValueAnimator $this$animateContentExpanding_u24lambda_u243 = ValueAnimator.ofFloat(getScreen().getTranslationY(), currentTranslationY);
        $this$animateContentExpanding_u24lambda_u243.addListener(new AnimatorListenerAdapter() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$animateContentExpanding$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BottomSheetBehaviorExtKt.updateMetrics$default(behavior, Integer.valueOf(clampedNewHeight), null, 2, null);
                this.layoutBottomSheetAtHeight(this.getScreen(), clampedNewHeight);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.currentContentAnimator = null;
                this.finalizeBottomSheetLayoutUpdates(this.getScreen());
            }
        });
        $this$animateContentExpanding_u24lambda_u243.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$$ExternalSyntheticLambda5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SheetAnimationCoordinator.animateContentExpanding$lambda$3$lambda$2(this.f$0, valueAnimator);
            }
        });
        $this$animateContentExpanding_u24lambda_u243.start();
        this.currentContentAnimator = $this$animateContentExpanding_u24lambda_u243;
    }

    static final void animateContentExpanding$lambda$3$lambda$2(SheetAnimationCoordinator this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Screen screen = this$0.getScreen();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        screen.setTranslationY(((Float) animatedValue).floatValue());
    }

    private final void animateContentShrinking(final BottomSheetBehavior<Screen> behavior, final int clampedNewHeight, final float currentTranslationY, float visibleDelta) {
        float targetTranslationY = currentTranslationY - visibleDelta;
        cancelCurrentContentAnimation();
        ValueAnimator $this$animateContentShrinking_u24lambda_u245 = ValueAnimator.ofFloat(currentTranslationY, targetTranslationY);
        $this$animateContentShrinking_u24lambda_u245.addListener(new AnimatorListenerAdapter() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$animateContentShrinking$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BottomSheetBehaviorExtKt.updateMetrics$default(behavior, Integer.valueOf(clampedNewHeight), null, 2, null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.currentContentAnimator = null;
                this.layoutBottomSheetAtHeight(this.getScreen(), clampedNewHeight);
                this.getScreen().setTranslationY(currentTranslationY);
                this.finalizeBottomSheetLayoutUpdates(this.getScreen());
            }
        });
        $this$animateContentShrinking_u24lambda_u245.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SheetAnimationCoordinator.animateContentShrinking$lambda$5$lambda$4(this.f$0, valueAnimator);
            }
        });
        $this$animateContentShrinking_u24lambda_u245.start();
        this.currentContentAnimator = $this$animateContentShrinking_u24lambda_u245;
    }

    static final void animateContentShrinking$lambda$5$lambda$4(SheetAnimationCoordinator this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Screen screen = this$0.getScreen();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        screen.setTranslationY(((Float) animatedValue).floatValue());
    }

    public final void notifyKeyboardAnimationStart$react_native_screens_debug() {
        this.activeKeyboardAnimationsCount++;
        updateScreenContainerBottomOffset();
    }

    public final void notifyKeyboardAnimationEnd$react_native_screens_debug() {
        this.activeKeyboardAnimationsCount = Math.max(0, this.activeKeyboardAnimationsCount - 1);
    }

    public final void handleKeyboardInsetsProgress$react_native_screens_debug(WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        this.lastKeyboardBottomOffset = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        this.lastBottomSystemBarInset = insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
        if (!this.isSheetAnimationInProgress) {
            updateSheetTranslationY(0.0f);
        }
    }

    private final int computeSheetOffsetYWithIMEPresent(int keyboardHeight) {
        ScreenStackFragment screenStackFragmentAsScreenStackFragment;
        SheetDelegate sheetDelegate;
        Fragment fragment = getScreen().getFragment();
        Integer containerHeight = (fragment == null || (screenStackFragmentAsScreenStackFragment = FragmentExtKt.asScreenStackFragment(fragment)) == null || (sheetDelegate = screenStackFragmentAsScreenStackFragment.getSheetDelegate()) == null) ? null : sheetDelegate.tryResolveMaxFormSheetHeight$react_native_screens_debug();
        if (!(containerHeight != null)) {
            throw new IllegalStateException("[RNScreens] Failed to find window height during bottom sheet behaviour configuration".toString());
        }
        if (SheetUtilsKt.isSheetFitToContents(getScreen())) {
            ScreenContentWrapper contentWrapper = getScreen().getContentWrapper();
            int contentHeight = contentWrapper != null ? contentWrapper.getHeight() : 0;
            int offsetFromTop = Math.max(containerHeight.intValue() - contentHeight, 0);
            return Math.min(offsetFromTop, keyboardHeight);
        }
        SheetDetents detents = getScreen().getSheetDetents();
        double detentValue = RangesKt.coerceIn(detents.highest$react_native_screens_debug(), 0.0d, 1.0d);
        int sheetHeight = (int) (((double) containerHeight.intValue()) * detentValue);
        int offsetFromTop2 = containerHeight.intValue() - sheetHeight;
        return Math.min(offsetFromTop2, keyboardHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateScreenContainerBottomOffset() {
        ScreenContainer container = getScreen().getContainer();
        if (container != null && container.isLaidOut() && container.getHeight() > 0) {
            container.getGlobalVisibleRect(this.screenContainerRect);
            this.lastScreenContainerBottomOffset = Math.max(0, container.getRootView().getHeight() - this.screenContainerRect.bottom);
        }
    }

    private final void updateSheetTranslationY(float baseTranslationY) {
        getScreen().setTranslationY(baseTranslationY - calculateKeyboardShiftHidingBottomInset());
    }

    private final float calculateKeyboardShiftHidingBottomInset() {
        int keyboardHeightInContainerBounds = Math.max(0, this.lastKeyboardBottomOffset - this.lastScreenContainerBottomOffset);
        if (keyboardHeightInContainerBounds <= 0) {
            return 0.0f;
        }
        float maxAllowedUpwardShift = computeSheetOffsetYWithIMEPresent(keyboardHeightInContainerBounds);
        int navigationBarHeightWithinContainer = Math.max(0, this.lastBottomSystemBarInset - this.lastScreenContainerBottomOffset);
        return Math.max(0.0f, maxAllowedUpwardShift - navigationBarHeightWithinContainer);
    }

    private final ValueAnimator createSheetSlideInAnimator() {
        Function1 startValueCallback = new Function1() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(this.f$0.getScreen().getHeight());
            }
        };
        ExternalBoundaryValuesEvaluator evaluator = new ExternalBoundaryValuesEvaluator(startValueCallback, new Function1() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(0.0f);
            }
        });
        ValueAnimator $this$createSheetSlideInAnimator_u24lambda_u2411 = ValueAnimator.ofObject(evaluator, Float.valueOf(getScreen().getHeight()), Float.valueOf(0.0f));
        $this$createSheetSlideInAnimator_u24lambda_u2411.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SheetAnimationCoordinator.createSheetSlideInAnimator$lambda$11$lambda$10(this.f$0, valueAnimator);
            }
        });
        Intrinsics.checkNotNullExpressionValue($this$createSheetSlideInAnimator_u24lambda_u2411, "apply(...)");
        return $this$createSheetSlideInAnimator_u24lambda_u2411;
    }

    static final void createSheetSlideInAnimator$lambda$11$lambda$10(SheetAnimationCoordinator this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.updateSheetTranslationY(((Float) animatedValue).floatValue());
    }

    private final ValueAnimator createSheetSlideOutAnimator(CoordinatorLayout coordinatorLayout) {
        float endValue = (coordinatorLayout.getBottom() - getScreen().getTop()) - getScreen().getTranslationY();
        ValueAnimator $this$createSheetSlideOutAnimator_u24lambda_u2413 = ValueAnimator.ofFloat(0.0f, endValue);
        $this$createSheetSlideOutAnimator_u24lambda_u2413.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SheetAnimationCoordinator.createSheetSlideOutAnimator$lambda$13$lambda$12(this.f$0, valueAnimator);
            }
        });
        Intrinsics.checkNotNullExpressionValue($this$createSheetSlideOutAnimator_u24lambda_u2413, "apply(...)");
        return $this$createSheetSlideOutAnimator_u24lambda_u2413;
    }

    static final void createSheetSlideOutAnimator$lambda$13$lambda$12(SheetAnimationCoordinator this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.updateSheetTranslationY(((Float) animatedValue).floatValue());
    }

    private final ValueAnimator createDimmingViewAlphaAnimator(float from, float to, final DimmingViewManager dimmingDelegate) {
        ValueAnimator $this$createDimmingViewAlphaAnimator_u24lambda_u2416 = ValueAnimator.ofFloat(from, to);
        $this$createDimmingViewAlphaAnimator_u24lambda_u2416.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SheetAnimationCoordinator.createDimmingViewAlphaAnimator$lambda$16$lambda$15(dimmingDelegate, valueAnimator);
            }
        });
        Intrinsics.checkNotNullExpressionValue($this$createDimmingViewAlphaAnimator_u24lambda_u2416, "apply(...)");
        return $this$createDimmingViewAlphaAnimator_u24lambda_u2416;
    }

    static final void createDimmingViewAlphaAnimator$lambda$16$lambda$15(DimmingViewManager $dimmingDelegate, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Float f = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f != null) {
            float it = f.floatValue();
            $dimmingDelegate.getDimmingView().setAlpha(it);
        }
    }

    private final void cancelCurrentContentAnimation() {
        ValueAnimator valueAnimator = this.currentContentAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.currentContentAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.currentContentAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.currentContentAnimator = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void layoutBottomSheetAtHeight(Screen $this$layoutBottomSheetAtHeight, int height) {
        $this$layoutBottomSheetAtHeight.layout($this$layoutBottomSheetAtHeight.getLeft(), $this$layoutBottomSheetAtHeight.getBottom() - height, $this$layoutBottomSheetAtHeight.getRight(), $this$layoutBottomSheetAtHeight.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finalizeBottomSheetLayoutUpdates(Screen $this$finalizeBottomSheetLayoutUpdates) {
        $this$finalizeBottomSheetLayoutUpdates.getParent().requestLayout();
        $this$finalizeBottomSheetLayoutUpdates.onSheetYTranslationChanged$react_native_screens_debug();
    }

    private final void attachCommonListeners(AnimatorSet animatorSet, boolean isEnter, ScreenStackFragment screenStackFragment) {
        ScreenAnimationDelegate.AnimationType animationType;
        ScreenStackFragment screenStackFragment2 = screenStackFragment;
        ScreenEventEmitter screenEventEmitter = new ScreenEventEmitter(getScreen());
        if (isEnter) {
            animationType = ScreenAnimationDelegate.AnimationType.ENTER;
        } else {
            animationType = ScreenAnimationDelegate.AnimationType.EXIT;
        }
        animatorSet.addListener(new ScreenAnimationDelegate(screenStackFragment2, screenEventEmitter, animationType));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.swmansion.rnscreens.bottomsheet.SheetAnimationCoordinator.attachCommonListeners.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SheetAnimationCoordinator.this.isSheetAnimationInProgress = true;
                SheetAnimationCoordinator.this.updateScreenContainerBottomOffset();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SheetAnimationCoordinator.this.isSheetAnimationInProgress = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SheetAnimationCoordinator.this.isSheetAnimationInProgress = false;
                SheetAnimationCoordinator.this.getScreen().onSheetYTranslationChanged$react_native_screens_debug();
            }
        });
    }
}
