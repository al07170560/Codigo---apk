package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = SafeAreaViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u001a\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0007J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¨\u0006\u001f"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "getName", "", "createViewInstance", "Lcom/th3rdwave/safeareacontext/SafeAreaView;", "context", "Lcom/facebook/react/uimanager/ThemedReactContext;", "createShadowNodeInstance", "Lcom/th3rdwave/safeareacontext/SafeAreaViewShadowNode;", "getShadowNodeClass", "Ljava/lang/Class;", "setMode", "", "view", "mode", "setEdges", "propList", "Lcom/facebook/react/bridge/ReadableMap;", "setCornerAdaptation", "cornerAdaptation", "updateState", "", "Lcom/facebook/react/views/view/ReactViewGroup;", "props", "Lcom/facebook/react/uimanager/ReactStylesDiffMap;", "stateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "Companion", "react-native-safe-area-context_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaViewManager extends ReactViewManager {
    public static final String REACT_CLASS = "RNCSafeAreaView";

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public SafeAreaView createViewInstance(ThemedReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SafeAreaView(context);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public SafeAreaViewShadowNode createShadowNodeInstance() {
        return new SafeAreaViewShadowNode();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<SafeAreaViewShadowNode> getShadowNodeClass() {
        return SafeAreaViewShadowNode.class;
    }

    @ReactProp(name = "mode")
    public final void setMode(SafeAreaView view, String mode) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(mode, ViewProps.PADDING)) {
            view.setMode(SafeAreaViewMode.PADDING);
        } else if (Intrinsics.areEqual(mode, ViewProps.MARGIN)) {
            view.setMode(SafeAreaViewMode.MARGIN);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    @ReactProp(name = "edges")
    public final void setEdges(SafeAreaView view, ReadableMap propList) {
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf;
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf2;
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf3;
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf4;
        Intrinsics.checkNotNullParameter(view, "view");
        if (propList != null) {
            String it = propList.getString(ViewProps.TOP);
            if (it != null) {
                String upperCase = it.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                safeAreaViewEdgeModesValueOf = SafeAreaViewEdgeModes.valueOf(upperCase);
                if (safeAreaViewEdgeModesValueOf == null) {
                    safeAreaViewEdgeModesValueOf = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf = SafeAreaViewEdgeModes.OFF;
            }
            String it2 = propList.getString(ViewProps.RIGHT);
            if (it2 != null) {
                String upperCase2 = it2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                safeAreaViewEdgeModesValueOf2 = SafeAreaViewEdgeModes.valueOf(upperCase2);
                if (safeAreaViewEdgeModesValueOf2 == null) {
                    safeAreaViewEdgeModesValueOf2 = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf2 = SafeAreaViewEdgeModes.OFF;
            }
            String it3 = propList.getString(ViewProps.BOTTOM);
            if (it3 != null) {
                String upperCase3 = it3.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                safeAreaViewEdgeModesValueOf3 = SafeAreaViewEdgeModes.valueOf(upperCase3);
                if (safeAreaViewEdgeModesValueOf3 == null) {
                    safeAreaViewEdgeModesValueOf3 = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf3 = SafeAreaViewEdgeModes.OFF;
            }
            String it4 = propList.getString(ViewProps.LEFT);
            if (it4 != null) {
                String upperCase4 = it4.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                safeAreaViewEdgeModesValueOf4 = SafeAreaViewEdgeModes.valueOf(upperCase4);
                if (safeAreaViewEdgeModesValueOf4 == null) {
                    safeAreaViewEdgeModesValueOf4 = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf4 = SafeAreaViewEdgeModes.OFF;
            }
            view.setEdges(new SafeAreaViewEdges(safeAreaViewEdgeModesValueOf, safeAreaViewEdgeModesValueOf2, safeAreaViewEdgeModesValueOf3, safeAreaViewEdgeModesValueOf4));
        }
    }

    @ReactProp(name = "cornerAdaptation")
    public final void setCornerAdaptation(SafeAreaView view, String cornerAdaptation) {
        CornerAdaptation cornerAdaptation2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(cornerAdaptation, "vertical")) {
            cornerAdaptation2 = CornerAdaptation.VERTICAL;
        } else {
            cornerAdaptation2 = Intrinsics.areEqual(cornerAdaptation, "horizontal") ? CornerAdaptation.HORIZONTAL : CornerAdaptation.NONE;
        }
        view.setCornerAdaptation(cornerAdaptation2);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ReactViewGroup view, ReactStylesDiffMap props, StateWrapper stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((SafeAreaView) view).setStateWrapper(stateWrapper);
        return null;
    }
}
