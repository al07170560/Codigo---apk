package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\bJ\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\fJ\u000e\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u000eJ\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u0016H\u0002J\b\u0010)\u001a\u00020\u001dH\u0014J\b\u0010*\u001a\u00020\u001dH\u0014J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0016J\b\u0010.\u001a\u00020'H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaView;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mMode", "Lcom/th3rdwave/safeareacontext/SafeAreaViewMode;", "mInsets", "Lcom/th3rdwave/safeareacontext/EdgeInsets;", "mEdges", "Lcom/th3rdwave/safeareacontext/SafeAreaViewEdges;", "mCornerAdaptation", "Lcom/th3rdwave/safeareacontext/CornerAdaptation;", "mLastSafeAreaInsets", "mLastProviderFrame", "Lcom/th3rdwave/safeareacontext/Rect;", "mLastCorners", "", "Landroid/view/RoundedCorner;", "mProviderView", "Landroid/view/View;", "mStateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "mDispatchedInsets", "Lcom/th3rdwave/safeareacontext/DispatchedWindowInsets;", "getStateWrapper", "setStateWrapper", "", "stateWrapper", "updateInsets", "setMode", "mode", "setEdges", "edges", "setCornerAdaptation", "cornerAdaptation", "maybeUpdateInsets", "", "findProvider", "onAttachedToWindow", "onDetachedFromWindow", "dispatchApplyWindowInsets", "Landroid/view/WindowInsets;", "insets", "onPreDraw", "react-native-safe-area-context_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaView extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {
    private CornerAdaptation mCornerAdaptation;
    private final DispatchedWindowInsets mDispatchedInsets;
    private SafeAreaViewEdges mEdges;
    private EdgeInsets mInsets;
    private List<RoundedCorner> mLastCorners;
    private Rect mLastProviderFrame;
    private EdgeInsets mLastSafeAreaInsets;
    private SafeAreaViewMode mMode;
    private View mProviderView;
    private StateWrapper mStateWrapper;

    public SafeAreaView(Context context) {
        super(context);
        this.mMode = SafeAreaViewMode.PADDING;
        this.mCornerAdaptation = CornerAdaptation.NONE;
        this.mDispatchedInsets = new DispatchedWindowInsets();
    }

    /* JADX INFO: renamed from: getStateWrapper, reason: from getter */
    public final StateWrapper getMStateWrapper() {
        return this.mStateWrapper;
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.mStateWrapper = stateWrapper;
    }

    private final void updateInsets() {
        EdgeInsets insets = this.mInsets;
        if (insets != null) {
            SafeAreaViewEdges edges = this.mEdges;
            if (edges == null) {
                edges = new SafeAreaViewEdges(SafeAreaViewEdgeModes.ADDITIVE, SafeAreaViewEdgeModes.ADDITIVE, SafeAreaViewEdgeModes.ADDITIVE, SafeAreaViewEdgeModes.ADDITIVE);
            }
            StateWrapper stateWrapper = getMStateWrapper();
            if (stateWrapper != null) {
                WritableMap map = Arguments.createMap();
                map.putMap("insets", SerializationUtilsKt.edgeInsetsToJsMap(insets));
                stateWrapper.updateState(map);
            } else {
                SafeAreaViewLocalData localData = new SafeAreaViewLocalData(insets, this.mMode, edges);
                ReactContext reactContext = UIManagerHelperCompatKt.getReactContext(this);
                UIManagerModule uiManager = (UIManagerModule) reactContext.getNativeModule(UIManagerModule.class);
                if (uiManager != null) {
                    uiManager.setViewLocalData(getId(), localData);
                }
            }
        }
    }

    public final void setMode(SafeAreaViewMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mMode = mode;
        updateInsets();
    }

    public final void setEdges(SafeAreaViewEdges edges) {
        Intrinsics.checkNotNullParameter(edges, "edges");
        this.mEdges = edges;
        updateInsets();
    }

    public final void setCornerAdaptation(CornerAdaptation cornerAdaptation) {
        Intrinsics.checkNotNullParameter(cornerAdaptation, "cornerAdaptation");
        this.mCornerAdaptation = cornerAdaptation;
        this.mLastSafeAreaInsets = null;
        maybeUpdateInsets();
    }

    private final boolean maybeUpdateInsets() {
        EdgeInsets edgeInsets;
        View providerView = this.mProviderView;
        if (providerView == null) {
            return false;
        }
        WindowInsets dispatchedInsets = providerView instanceof SafeAreaProvider ? ((SafeAreaProvider) providerView).getDispatchedWindowInsets$react_native_safe_area_context_debug() : this.mDispatchedInsets.get(this);
        EdgeInsets safeAreaInsets = SafeAreaUtilsKt.getSafeAreaInsets(providerView, dispatchedInsets);
        if (safeAreaInsets == null) {
            return false;
        }
        if (this.mCornerAdaptation == CornerAdaptation.NONE) {
            edgeInsets = safeAreaInsets;
        } else {
            View rootView = providerView.getRootView();
            Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            Rect frame = SafeAreaUtilsKt.getFrame((ViewGroup) rootView, providerView);
            if (frame == null) {
                return false;
            }
            List<RoundedCorner> roundedCorners = SafeAreaCornerAdaptationKt.getRoundedCorners(providerView);
            if (Intrinsics.areEqual(this.mLastSafeAreaInsets, safeAreaInsets) && Intrinsics.areEqual(this.mLastProviderFrame, frame) && Intrinsics.areEqual(this.mLastCorners, roundedCorners)) {
                return false;
            }
            this.mLastSafeAreaInsets = safeAreaInsets;
            this.mLastProviderFrame = frame;
            this.mLastCorners = roundedCorners;
            edgeInsets = SafeAreaCornerAdaptationKt.getCornerAdaptedInsets(providerView, safeAreaInsets, roundedCorners, this.mCornerAdaptation);
        }
        if (Intrinsics.areEqual(this.mInsets, edgeInsets)) {
            return false;
        }
        this.mInsets = edgeInsets;
        updateInsets();
        return true;
    }

    private final View findProvider() {
        for (ViewParent current = getParent(); current != null; current = current.getParent()) {
            if (current instanceof SafeAreaProvider) {
                return (View) current;
            }
        }
        return this;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onAttachedToWindow();
        this.mProviderView = findProvider();
        View view = this.mProviderView;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        if (this.mProviderView == this) {
            requestApplyInsets();
        }
        maybeUpdateInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.mProviderView;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.mProviderView = null;
        this.mLastSafeAreaInsets = null;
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
        boolean didUpdate = maybeUpdateInsets();
        if (didUpdate) {
            requestLayout();
        }
        return !didUpdate;
    }
}
