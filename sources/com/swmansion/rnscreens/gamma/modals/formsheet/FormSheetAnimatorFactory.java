package com.swmansion.rnscreens.gamma.modals.formsheet;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.swmansion.rnscreens.gamma.modals.dimmingview.DimmingViewManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormSheetAnimatorFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetAnimatorFactory;", "", "dimmingManager", "Lcom/swmansion/rnscreens/gamma/modals/dimmingview/DimmingViewManager;", "<init>", "(Lcom/swmansion/rnscreens/gamma/modals/dimmingview/DimmingViewManager;)V", "animationDuration", "", "getAnimationDuration", "()J", "createEnterAnimator", "Landroid/animation/Animator;", "view", "Landroid/view/View;", "isInterrupting", "", "createEnterAnimator$react_native_screens_debug", "createExitAnimator", "createExitAnimator$react_native_screens_debug", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FormSheetAnimatorFactory {
    private final long animationDuration;
    private final DimmingViewManager dimmingManager;

    public FormSheetAnimatorFactory(DimmingViewManager dimmingManager) {
        Intrinsics.checkNotNullParameter(dimmingManager, "dimmingManager");
        this.dimmingManager = dimmingManager;
        this.animationDuration = 250L;
    }

    public final long getAnimationDuration() {
        return this.animationDuration;
    }

    public static /* synthetic */ Animator createEnterAnimator$react_native_screens_debug$default(FormSheetAnimatorFactory formSheetAnimatorFactory, View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return formSheetAnimatorFactory.createEnterAnimator$react_native_screens_debug(view, z);
    }

    public final Animator createEnterAnimator$react_native_screens_debug(final View view, boolean isInterrupting) {
        Intrinsics.checkNotNullParameter(view, "view");
        final float startY = isInterrupting ? view.getTranslationY() : view.getHeight();
        float startAlpha = isInterrupting ? this.dimmingManager.getDimmingViewAlpha$react_native_screens_debug() : 0.0f;
        ValueAnimator slideAnimator = ValueAnimator.ofFloat(startY, 0.0f);
        slideAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetAnimatorFactory$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FormSheetAnimatorFactory.createEnterAnimator$lambda$1$lambda$0(view, valueAnimator);
            }
        });
        ValueAnimator alphaAnimator = ValueAnimator.ofFloat(startAlpha, this.dimmingManager.getMaxAlpha());
        alphaAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetAnimatorFactory$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FormSheetAnimatorFactory.createEnterAnimator$lambda$3$lambda$2(this.f$0, valueAnimator);
            }
        });
        AnimatorSet $this$createEnterAnimator_u24lambda_u245 = new AnimatorSet();
        $this$createEnterAnimator_u24lambda_u245.playTogether(slideAnimator, alphaAnimator);
        $this$createEnterAnimator_u24lambda_u245.setDuration(this.animationDuration);
        AnimatorSet $this$doOnStart$iv = $this$createEnterAnimator_u24lambda_u245;
        $this$doOnStart$iv.addListener(new Animator.AnimatorListener() { // from class: com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetAnimatorFactory$createEnterAnimator$lambda$5$$inlined$doOnStart$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                view.setTranslationY(startY);
            }
        });
        return $this$createEnterAnimator_u24lambda_u245;
    }

    static final void createEnterAnimator$lambda$1$lambda$0(View $view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        $view.setTranslationY(((Float) animatedValue).floatValue());
    }

    static final void createEnterAnimator$lambda$3$lambda$2(FormSheetAnimatorFactory this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        DimmingViewManager dimmingViewManager = this$0.dimmingManager;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        dimmingViewManager.setDimmingViewAlpha$react_native_screens_debug(((Float) animatedValue).floatValue());
    }

    public static /* synthetic */ Animator createExitAnimator$react_native_screens_debug$default(FormSheetAnimatorFactory formSheetAnimatorFactory, View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return formSheetAnimatorFactory.createExitAnimator$react_native_screens_debug(view, z);
    }

    public final Animator createExitAnimator$react_native_screens_debug(final View view, boolean isInterrupting) {
        Intrinsics.checkNotNullParameter(view, "view");
        float startY = isInterrupting ? view.getTranslationY() : 0.0f;
        DimmingViewManager dimmingViewManager = this.dimmingManager;
        float startAlpha = isInterrupting ? dimmingViewManager.getDimmingViewAlpha$react_native_screens_debug() : dimmingViewManager.getMaxAlpha();
        ValueAnimator slideAnimator = ValueAnimator.ofFloat(startY, view.getHeight());
        slideAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetAnimatorFactory$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FormSheetAnimatorFactory.createExitAnimator$lambda$7$lambda$6(view, valueAnimator);
            }
        });
        ValueAnimator alphaAnimator = ValueAnimator.ofFloat(startAlpha, 0.0f);
        alphaAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetAnimatorFactory$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FormSheetAnimatorFactory.createExitAnimator$lambda$9$lambda$8(this.f$0, valueAnimator);
            }
        });
        AnimatorSet $this$createExitAnimator_u24lambda_u2410 = new AnimatorSet();
        $this$createExitAnimator_u24lambda_u2410.playTogether(slideAnimator, alphaAnimator);
        $this$createExitAnimator_u24lambda_u2410.setDuration(this.animationDuration);
        return $this$createExitAnimator_u24lambda_u2410;
    }

    static final void createExitAnimator$lambda$7$lambda$6(View $view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        $view.setTranslationY(((Float) animatedValue).floatValue());
    }

    static final void createExitAnimator$lambda$9$lambda$8(FormSheetAnimatorFactory this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        DimmingViewManager dimmingViewManager = this$0.dimmingManager;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        dimmingViewManager.setDimmingViewAlpha$react_native_screens_debug(((Float) animatedValue).floatValue());
    }
}
