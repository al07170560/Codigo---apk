package com.swmansion.rnscreens.utils;

import androidx.fragment.app.FragmentTransaction;
import com.swmansion.rnscreens.R;
import com.swmansion.rnscreens.Screen;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentTransactionKt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"setTweenAnimations", "", "Landroidx/fragment/app/FragmentTransaction;", "stackAnimation", "Lcom/swmansion/rnscreens/Screen$StackAnimation;", "shouldUseOpenAnimation", "", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FragmentTransactionKtKt {

    /* JADX INFO: compiled from: FragmentTransactionKt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Screen.StackAnimation.values().length];
            try {
                iArr[Screen.StackAnimation.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Screen.StackAnimation.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Screen.StackAnimation.FADE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Screen.StackAnimation.SLIDE_FROM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Screen.StackAnimation.SLIDE_FROM_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Screen.StackAnimation.SLIDE_FROM_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[Screen.StackAnimation.FADE_FROM_BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[Screen.StackAnimation.IOS_FROM_RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[Screen.StackAnimation.IOS_FROM_LEFT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void setTweenAnimations(FragmentTransaction $this$setTweenAnimations, Screen.StackAnimation stackAnimation, boolean shouldUseOpenAnimation) {
        Intrinsics.checkNotNullParameter($this$setTweenAnimations, "<this>");
        Intrinsics.checkNotNullParameter(stackAnimation, "stackAnimation");
        if (shouldUseOpenAnimation) {
            switch (WhenMappings.$EnumSwitchMapping$0[stackAnimation.ordinal()]) {
                case 1:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_default_enter_in, R.anim.rns_default_enter_out);
                    return;
                case 2:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_no_animation_20, R.anim.rns_no_animation_20);
                    return;
                case 3:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_fade_in, R.anim.rns_fade_out);
                    return;
                case 4:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_slide_in_from_right, R.anim.rns_slide_out_to_left);
                    return;
                case 5:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_slide_in_from_left, R.anim.rns_slide_out_to_right);
                    return;
                case 6:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_slide_in_from_bottom, R.anim.rns_no_animation_medium);
                    return;
                case 7:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_fade_from_bottom, R.anim.rns_no_animation_350);
                    return;
                case 8:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_ios_from_right_foreground_open, R.anim.rns_ios_from_right_background_open);
                    return;
                case 9:
                    $this$setTweenAnimations.setCustomAnimations(R.anim.rns_ios_from_left_foreground_open, R.anim.rns_ios_from_left_background_open);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        switch (WhenMappings.$EnumSwitchMapping$0[stackAnimation.ordinal()]) {
            case 1:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_default_exit_in, R.anim.rns_default_exit_out);
                return;
            case 2:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_no_animation_20, R.anim.rns_no_animation_20);
                return;
            case 3:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_fade_in, R.anim.rns_fade_out);
                return;
            case 4:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_slide_in_from_left, R.anim.rns_slide_out_to_right);
                return;
            case 5:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_slide_in_from_right, R.anim.rns_slide_out_to_left);
                return;
            case 6:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_no_animation_medium, R.anim.rns_slide_out_to_bottom);
                return;
            case 7:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_no_animation_250, R.anim.rns_fade_to_bottom);
                return;
            case 8:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_ios_from_right_background_close, R.anim.rns_ios_from_right_foreground_close);
                return;
            case 9:
                $this$setTweenAnimations.setCustomAnimations(R.anim.rns_ios_from_left_background_close, R.anim.rns_ios_from_left_foreground_close);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
