package com.swmansion.rnscreens.events;

import android.animation.Animator;
import com.swmansion.rnscreens.ScreenStackFragmentWrapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0003\u0014\u0015\u0016B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/swmansion/rnscreens/events/ScreenAnimationDelegate;", "Landroid/animation/Animator$AnimatorListener;", "wrapper", "Lcom/swmansion/rnscreens/ScreenStackFragmentWrapper;", "eventEmitter", "Lcom/swmansion/rnscreens/events/ScreenEventEmitter;", "animationType", "Lcom/swmansion/rnscreens/events/ScreenAnimationDelegate$AnimationType;", "<init>", "(Lcom/swmansion/rnscreens/ScreenStackFragmentWrapper;Lcom/swmansion/rnscreens/events/ScreenEventEmitter;Lcom/swmansion/rnscreens/events/ScreenAnimationDelegate$AnimationType;)V", "currentState", "Lcom/swmansion/rnscreens/events/ScreenAnimationDelegate$LifecycleState;", "progressState", "", "onAnimationStart", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "AnimationType", "LifecycleState", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenAnimationDelegate implements Animator.AnimatorListener {
    public static final String TAG = "ScreenEventDelegate";
    private final AnimationType animationType;
    private LifecycleState currentState;
    private final ScreenEventEmitter eventEmitter;
    private final ScreenStackFragmentWrapper wrapper;

    /* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/swmansion/rnscreens/events/ScreenAnimationDelegate$AnimationType;", "", "<init>", "(Ljava/lang/String;I)V", "ENTER", "EXIT", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AnimationType {
        ENTER,
        EXIT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<AnimationType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/swmansion/rnscreens/events/ScreenAnimationDelegate$LifecycleState;", "", "<init>", "(Ljava/lang/String;I)V", "INITIALIZED", "START_DISPATCHED", "END_DISPATCHED", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum LifecycleState {
        INITIALIZED,
        START_DISPATCHED,
        END_DISPATCHED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<LifecycleState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ScreenAnimationDelegate.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LifecycleState.values().length];
            try {
                iArr[LifecycleState.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[LifecycleState.START_DISPATCHED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[LifecycleState.END_DISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AnimationType.values().length];
            try {
                iArr2[AnimationType.ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[AnimationType.EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ScreenAnimationDelegate(ScreenStackFragmentWrapper wrapper, ScreenEventEmitter eventEmitter, AnimationType animationType) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        this.wrapper = wrapper;
        this.eventEmitter = eventEmitter;
        this.animationType = animationType;
        this.currentState = LifecycleState.INITIALIZED;
    }

    private final void progressState() {
        LifecycleState lifecycleState;
        switch (WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()]) {
            case 1:
                lifecycleState = LifecycleState.START_DISPATCHED;
                break;
            case 2:
                lifecycleState = LifecycleState.END_DISPATCHED;
                break;
            case 3:
                lifecycleState = LifecycleState.END_DISPATCHED;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.currentState = lifecycleState;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.currentState == LifecycleState.INITIALIZED) {
            progressState();
            switch (WhenMappings.$EnumSwitchMapping$1[this.animationType.ordinal()]) {
                case 1:
                    ScreenEventEmitter screenEventEmitter = this.eventEmitter;
                    if (screenEventEmitter != null) {
                        screenEventEmitter.dispatchOnWillAppear();
                    }
                    break;
                case 2:
                    ScreenEventEmitter screenEventEmitter2 = this.eventEmitter;
                    if (screenEventEmitter2 != null) {
                        screenEventEmitter2.dispatchOnWillDisappear();
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            boolean isExitAnimation = this.animationType == AnimationType.EXIT;
            ScreenEventEmitter screenEventEmitter3 = this.eventEmitter;
            if (screenEventEmitter3 != null) {
                screenEventEmitter3.dispatchTransitionProgress(0.0f, isExitAnimation, isExitAnimation);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.currentState == LifecycleState.START_DISPATCHED) {
            progressState();
            animation.removeListener(this);
            switch (WhenMappings.$EnumSwitchMapping$1[this.animationType.ordinal()]) {
                case 1:
                    ScreenEventEmitter screenEventEmitter = this.eventEmitter;
                    if (screenEventEmitter != null) {
                        screenEventEmitter.dispatchOnAppear();
                    }
                    break;
                case 2:
                    ScreenEventEmitter screenEventEmitter2 = this.eventEmitter;
                    if (screenEventEmitter2 != null) {
                        screenEventEmitter2.dispatchOnDisappear();
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            boolean isExitAnimation = this.animationType == AnimationType.EXIT;
            ScreenEventEmitter screenEventEmitter3 = this.eventEmitter;
            if (screenEventEmitter3 != null) {
                screenEventEmitter3.dispatchTransitionProgress(1.0f, isExitAnimation, isExitAnimation);
            }
            this.wrapper.getScreen().endRemovalTransition();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }
}
