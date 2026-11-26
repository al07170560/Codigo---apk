package com.swmansion.rnscreens.bottomsheet;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.swmansion.rnscreens.Screen;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.ext.FragmentExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SheetUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0007\u001a\u001c\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0000¨\u0006\r"}, d2 = {"isSheetFitToContents", "", "Lcom/swmansion/rnscreens/Screen;", "usesFormSheetPresentation", "requiresEnterTransitionPostponing", "sheetShouldUseDimmingView", "isLaidOutOrHasCachedLayout", "Landroid/view/View;", "resolveClampedHeight", "", "targetHeight", "currentTranslationY", "", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SheetUtilsKt {
    public static final boolean isSheetFitToContents(Screen $this$isSheetFitToContents) {
        Intrinsics.checkNotNullParameter($this$isSheetFitToContents, "<this>");
        if ($this$isSheetFitToContents.getStackPresentation() == Screen.StackPresentation.FORM_SHEET && $this$isSheetFitToContents.getSheetDetents().getCount$react_native_screens_debug() == 1) {
            return ($this$isSheetFitToContents.getSheetDetents().shortest$react_native_screens_debug() > (-1.0d) ? 1 : ($this$isSheetFitToContents.getSheetDetents().shortest$react_native_screens_debug() == (-1.0d) ? 0 : -1)) == 0;
        }
        return false;
    }

    public static final boolean usesFormSheetPresentation(Screen $this$usesFormSheetPresentation) {
        Intrinsics.checkNotNullParameter($this$usesFormSheetPresentation, "<this>");
        return $this$usesFormSheetPresentation.getStackPresentation() == Screen.StackPresentation.FORM_SHEET;
    }

    public static final boolean requiresEnterTransitionPostponing(Screen $this$requiresEnterTransitionPostponing) {
        Intrinsics.checkNotNullParameter($this$requiresEnterTransitionPostponing, "<this>");
        return !$this$requiresEnterTransitionPostponing.getSheetShouldOverflowTopInset() && usesFormSheetPresentation($this$requiresEnterTransitionPostponing);
    }

    public static final boolean sheetShouldUseDimmingView(Screen $this$sheetShouldUseDimmingView) {
        ScreenStackFragment screenStackFragmentAsScreenStackFragment;
        SheetDelegate sheetDelegate;
        Intrinsics.checkNotNullParameter($this$sheetShouldUseDimmingView, "<this>");
        Fragment fragment = $this$sheetShouldUseDimmingView.getFragment();
        int currentDetentIndex = (fragment == null || (screenStackFragmentAsScreenStackFragment = FragmentExtKt.asScreenStackFragment(fragment)) == null || (sheetDelegate = screenStackFragmentAsScreenStackFragment.getSheetDelegate()) == null) ? $this$sheetShouldUseDimmingView.getSheetInitialDetentIndex() : sheetDelegate.getLastStableDetentIndex();
        return currentDetentIndex > $this$sheetShouldUseDimmingView.getSheetLargestUndimmedDetentIndex();
    }

    public static final boolean isLaidOutOrHasCachedLayout(View $this$isLaidOutOrHasCachedLayout) {
        Intrinsics.checkNotNullParameter($this$isLaidOutOrHasCachedLayout, "<this>");
        return $this$isLaidOutOrHasCachedLayout.isLaidOut() || $this$isLaidOutOrHasCachedLayout.getHeight() > 0 || $this$isLaidOutOrHasCachedLayout.getWidth() > 0;
    }

    public static final int resolveClampedHeight(Screen $this$resolveClampedHeight, int targetHeight, float currentTranslationY) {
        ScreenStackFragment screenStackFragmentAsScreenStackFragment;
        SheetDelegate sheetDelegate;
        Integer numTryResolveMaxFormSheetHeight$react_native_screens_debug;
        Intrinsics.checkNotNullParameter($this$resolveClampedHeight, "<this>");
        Fragment fragment = $this$resolveClampedHeight.getFragment();
        if (fragment == null || (screenStackFragmentAsScreenStackFragment = FragmentExtKt.asScreenStackFragment(fragment)) == null || (sheetDelegate = screenStackFragmentAsScreenStackFragment.getSheetDelegate()) == null || (numTryResolveMaxFormSheetHeight$react_native_screens_debug = sheetDelegate.tryResolveMaxFormSheetHeight$react_native_screens_debug()) == null) {
            return targetHeight;
        }
        int maxAvailableVerticalSpace = numTryResolveMaxFormSheetHeight$react_native_screens_debug.intValue();
        return RangesKt.coerceAtMost(targetHeight, (int) (maxAvailableVerticalSpace + currentTranslationY));
    }
}
