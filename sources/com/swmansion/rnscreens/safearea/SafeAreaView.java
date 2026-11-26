package com.swmansion.rnscreens.safearea;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.view.ReactViewGroup;
import com.swmansion.rnscreens.utils.DimensionUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaView.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001*B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\b\u0010\u001a\u001a\u00020\u0018H\u0014J\n\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0002J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\fJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001fH\u0016J\b\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u0018H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020&H\u0002J\u000e\u0010'\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010(\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010)\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/swmansion/rnscreens/safearea/SafeAreaView;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "<init>", "(Lcom/facebook/react/uimanager/ThemedReactContext;)V", "provider", "Ljava/lang/ref/WeakReference;", "Lcom/swmansion/rnscreens/safearea/SafeAreaProvider;", "currentInterfaceInsets", "Lcom/swmansion/rnscreens/safearea/EdgeInsets;", "currentSystemInsets", "needsInsetsUpdate", "", "stateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "edges", "Lcom/swmansion/rnscreens/safearea/SafeAreaViewEdges;", "insetType", "Lcom/swmansion/rnscreens/safearea/InsetType;", "getStateWrapper", "setStateWrapper", "", "onAttachedToWindow", "onDetachedFromWindow", "findAncestorProvider", "onInterfaceInsetsChange", "newInterfaceInsets", "onApplyWindowInsets", "Landroidx/core/view/WindowInsetsCompat;", "view", "Landroid/view/View;", "insets", "updateInsetsIfNeeded", "updateInsets", "getConsumedInsetsFromSelectedEdges", "Landroidx/core/graphics/Insets;", "setEdges", "setInsetType", "onPreDraw", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaView extends ReactViewGroup implements OnApplyWindowInsetsListener, ViewTreeObserver.OnPreDrawListener {
    public static final String TAG = "SafeAreaView";
    private EdgeInsets currentInterfaceInsets;
    private EdgeInsets currentSystemInsets;
    private SafeAreaViewEdges edges;
    private InsetType insetType;
    private boolean needsInsetsUpdate;
    private WeakReference<SafeAreaProvider> provider;
    private final ThemedReactContext reactContext;
    private StateWrapper stateWrapper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeAreaView(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.provider = new WeakReference<>(null);
        this.currentInterfaceInsets = EdgeInsets.INSTANCE.getZERO();
        this.currentSystemInsets = EdgeInsets.INSTANCE.getZERO();
        this.insetType = InsetType.ALL;
        ViewCompat.setOnApplyWindowInsetsListener(this, this);
    }

    public final StateWrapper getStateWrapper() {
        return this.stateWrapper;
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.stateWrapper = stateWrapper;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        getViewTreeObserver().addOnPreDrawListener(this);
        SafeAreaProvider newProvider = findAncestorProvider();
        if (newProvider == null) {
            super.onAttachedToWindow();
            return;
        }
        newProvider.setOnInterfaceInsetsChangeListener(this);
        this.provider = new WeakReference<>(newProvider);
        this.currentInterfaceInsets = newProvider.getInterfaceInsets();
        updateInsets();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        SafeAreaProvider safeAreaProvider = this.provider.get();
        if (safeAreaProvider != null) {
            safeAreaProvider.removeOnInterfaceInsetsChangeListener(this);
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        super.onDetachedFromWindow();
    }

    private final SafeAreaProvider findAncestorProvider() {
        ViewParent providerCandidate = getParent();
        while (providerCandidate != null && !(providerCandidate instanceof SafeAreaProvider)) {
            providerCandidate = providerCandidate.getParent();
        }
        if (providerCandidate instanceof SafeAreaProvider) {
            return (SafeAreaProvider) providerCandidate;
        }
        return null;
    }

    public final void onInterfaceInsetsChange(EdgeInsets newInterfaceInsets) {
        Intrinsics.checkNotNullParameter(newInterfaceInsets, "newInterfaceInsets");
        if (!Intrinsics.areEqual(newInterfaceInsets, this.currentInterfaceInsets)) {
            this.currentInterfaceInsets = newInterfaceInsets;
            if (this.insetType.containsInterface()) {
                this.needsInsetsUpdate = true;
            }
        }
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets newSystemInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(newSystemInsets, "getInsets(...)");
        if (!Intrinsics.areEqual(newSystemInsets, this.currentSystemInsets)) {
            this.currentSystemInsets = EdgeInsets.INSTANCE.fromInsets(newSystemInsets);
            if (this.insetType.containsSystem()) {
                this.needsInsetsUpdate = true;
            }
        }
        boolean shouldConsumeDisplayCutout = false;
        WindowInsetsCompat.Builder $this$onApplyWindowInsets_u24lambda_u240 = new WindowInsetsCompat.Builder(insets);
        if (this.insetType.containsSystem()) {
            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
            Insets consumedSystemBarsInsets = getConsumedInsetsFromSelectedEdges(insets2);
            Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
            Insets consumedDisplayCutoutInsets = getConsumedInsetsFromSelectedEdges(insets3);
            shouldConsumeDisplayCutout = Intrinsics.areEqual(consumedDisplayCutoutInsets, Insets.NONE);
            $this$onApplyWindowInsets_u24lambda_u240.setInsets(WindowInsetsCompat.Type.systemBars(), consumedSystemBarsInsets);
            $this$onApplyWindowInsets_u24lambda_u240.setInsets(WindowInsetsCompat.Type.displayCutout(), consumedDisplayCutoutInsets);
        }
        WindowInsetsCompat consumedInsets = $this$onApplyWindowInsets_u24lambda_u240.build();
        Intrinsics.checkNotNullExpressionValue(consumedInsets, "build(...)");
        if (Build.VERSION.SDK_INT < 30 && shouldConsumeDisplayCutout) {
            WindowInsetsCompat consumedInsets2 = consumedInsets.consumeDisplayCutout();
            Intrinsics.checkNotNullExpressionValue(consumedInsets2, "consumeDisplayCutout(...)");
            return consumedInsets2;
        }
        return consumedInsets;
    }

    private final boolean updateInsetsIfNeeded() {
        if (!this.needsInsetsUpdate) {
            return false;
        }
        this.needsInsetsUpdate = false;
        updateInsets();
        return true;
    }

    private final void updateInsets() {
        EdgeInsets safeAreaInsets = EdgeInsets.INSTANCE.max(this.insetType.containsInterface() ? this.currentInterfaceInsets : EdgeInsets.INSTANCE.getZERO(), this.insetType.containsSystem() ? this.currentSystemInsets : EdgeInsets.INSTANCE.getZERO());
        StateWrapper stateWrapper = getStateWrapper();
        if (stateWrapper != null) {
            WritableMap insets = Arguments.createMap();
            insets.putDouble(ViewProps.LEFT, DimensionUtilsKt.pxToDp(this, safeAreaInsets.getLeft()));
            insets.putDouble(ViewProps.TOP, DimensionUtilsKt.pxToDp(this, safeAreaInsets.getTop()));
            insets.putDouble(ViewProps.RIGHT, DimensionUtilsKt.pxToDp(this, safeAreaInsets.getRight()));
            insets.putDouble(ViewProps.BOTTOM, DimensionUtilsKt.pxToDp(this, safeAreaInsets.getBottom()));
            WritableMap newState = Arguments.createMap();
            newState.putMap("insets", insets);
            stateWrapper.updateState(newState);
        }
    }

    private final Insets getConsumedInsetsFromSelectedEdges(Insets insets) {
        SafeAreaViewEdges safeAreaViewEdges = this.edges;
        int i = safeAreaViewEdges != null ? safeAreaViewEdges.getLeft() : false ? 0 : insets.left;
        SafeAreaViewEdges safeAreaViewEdges2 = this.edges;
        int i2 = safeAreaViewEdges2 != null ? safeAreaViewEdges2.getTop() : false ? 0 : insets.top;
        SafeAreaViewEdges safeAreaViewEdges3 = this.edges;
        int i3 = safeAreaViewEdges3 != null ? safeAreaViewEdges3.getRight() : false ? 0 : insets.right;
        SafeAreaViewEdges safeAreaViewEdges4 = this.edges;
        Insets insetsOf = Insets.of(i, i2, i3, safeAreaViewEdges4 != null ? safeAreaViewEdges4.getBottom() : false ? 0 : insets.bottom);
        Intrinsics.checkNotNullExpressionValue(insetsOf, "of(...)");
        return insetsOf;
    }

    public final void setEdges(SafeAreaViewEdges edges) {
        Intrinsics.checkNotNullParameter(edges, "edges");
        this.edges = edges;
        requestApplyInsets();
        this.needsInsetsUpdate = true;
    }

    public final void setInsetType(InsetType insetType) {
        Intrinsics.checkNotNullParameter(insetType, "insetType");
        this.insetType = insetType;
        requestApplyInsets();
        this.needsInsetsUpdate = true;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean didUpdate = updateInsetsIfNeeded();
        if (didUpdate) {
            requestLayout();
        }
        return !didUpdate;
    }
}
