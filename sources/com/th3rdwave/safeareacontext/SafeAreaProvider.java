package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0002\b\u001dJ\b\u0010\u001e\u001a\u00020\u0012H\u0002J\b\u0010\u001f\u001a\u00020\u0012H\u0014J\b\u0010 \u001a\u00020\u0012H\u0014J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\u0085\u0001\u0010$\u001a\u00020\u00122}\u0010%\u001ay\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\bj\u0004\u0018\u0001`\u0013R\u0085\u0001\u0010\u0007\u001ay\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\bj\u0004\u0018\u0001`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaProvider;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mInsetsChangeHandler", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "view", "Lcom/th3rdwave/safeareacontext/EdgeInsets;", "insets", "verticalCornerAdaptedInsets", "horizontalCornerAdaptedInsets", "Lcom/th3rdwave/safeareacontext/Rect;", TypedValues.Attributes.S_FRAME, "", "Lcom/th3rdwave/safeareacontext/OnInsetsChangeHandler;", "mLastInsets", "mLastFrame", "mLastCorners", "", "Landroid/view/RoundedCorner;", "mDispatchedInsets", "Lcom/th3rdwave/safeareacontext/DispatchedWindowInsets;", "getDispatchedWindowInsets", "Landroid/view/WindowInsets;", "getDispatchedWindowInsets$react_native_safe_area_context_debug", "maybeUpdateInsets", "onAttachedToWindow", "onDetachedFromWindow", "dispatchApplyWindowInsets", "onPreDraw", "", "setOnInsetsChangeHandler", "handler", "react-native-safe-area-context_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaProvider extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {
    private final DispatchedWindowInsets mDispatchedInsets;
    private Function5<? super SafeAreaProvider, ? super EdgeInsets, ? super EdgeInsets, ? super EdgeInsets, ? super Rect, Unit> mInsetsChangeHandler;
    private List<RoundedCorner> mLastCorners;
    private Rect mLastFrame;
    private EdgeInsets mLastInsets;

    public SafeAreaProvider(Context context) {
        super(context);
        this.mDispatchedInsets = new DispatchedWindowInsets();
    }

    public final WindowInsets getDispatchedWindowInsets$react_native_safe_area_context_debug() {
        return this.mDispatchedInsets.get(this);
    }

    private final void maybeUpdateInsets() {
        EdgeInsets edgeInsets;
        Function5<? super SafeAreaProvider, ? super EdgeInsets, ? super EdgeInsets, ? super EdgeInsets, ? super Rect, Unit> function5 = this.mInsetsChangeHandler;
        if (function5 == null || (edgeInsets = SafeAreaUtilsKt.getSafeAreaInsets(this, getDispatchedWindowInsets$react_native_safe_area_context_debug())) == null) {
            return;
        }
        View rootView = getRootView();
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        Rect frame = SafeAreaUtilsKt.getFrame((ViewGroup) rootView, this);
        if (frame == null) {
            return;
        }
        List<RoundedCorner> roundedCorners = SafeAreaCornerAdaptationKt.getRoundedCorners(this);
        if (!Intrinsics.areEqual(this.mLastInsets, edgeInsets) || !Intrinsics.areEqual(this.mLastFrame, frame) || !Intrinsics.areEqual(this.mLastCorners, roundedCorners)) {
            function5.invoke(this, edgeInsets, SafeAreaCornerAdaptationKt.getCornerAdaptedInsets(this, edgeInsets, roundedCorners, CornerAdaptation.VERTICAL), SafeAreaCornerAdaptationKt.getCornerAdaptedInsets(this, edgeInsets, roundedCorners, CornerAdaptation.HORIZONTAL), frame);
            this.mLastInsets = edgeInsets;
            this.mLastFrame = frame;
            this.mLastCorners = roundedCorners;
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        requestApplyInsets();
        maybeUpdateInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
        this.mDispatchedInsets.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        this.mDispatchedInsets.update(this, insets);
        WindowInsets windowInsetsDispatchApplyWindowInsets = super.dispatchApplyWindowInsets(insets);
        Intrinsics.checkNotNullExpressionValue(windowInsetsDispatchApplyWindowInsets, "dispatchApplyWindowInsets(...)");
        return windowInsetsDispatchApplyWindowInsets;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        maybeUpdateInsets();
        return true;
    }

    public final void setOnInsetsChangeHandler(Function5<? super SafeAreaProvider, ? super EdgeInsets, ? super EdgeInsets, ? super EdgeInsets, ? super Rect, Unit> handler) {
        this.mInsetsChangeHandler = handler;
        maybeUpdateInsets();
    }
}
