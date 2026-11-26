package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactAxOrderHelper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BackgroundImageLayer;
import com.facebook.react.uimanager.style.BackgroundPosition;
import com.facebook.react.uimanager.style.BackgroundRepeat;
import com.facebook.react.uimanager.style.BackgroundSize;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactViewManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010%\n\u0002\b\n\b\u0017\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0017J\u001a\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0017J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0017J\u001a\u0010\u0013\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0017J\u001a\u0010\u0015\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0017J\u001a\u0010\u0016\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0017J\u001a\u0010\u0018\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0017J\u001a\u0010\u0019\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0017J\u001a\u0010\u001b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0017J\u001a\u0010\u001c\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0017J\u001a\u0010\u001e\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0017J\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0017J\u0018\u0010\"\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0017J\u0018\u0010#\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0017J\u0018\u0010$\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0017J\u0018\u0010%\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0017J \u0010&\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020)H\u0017J \u0010&\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020!2\u0006\u0010*\u001a\u00020+H\u0017J\u001a\u0010,\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010.H\u0017J\u0018\u0010/\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u00100\u001a\u00020)H\u0017J\u0014\u00101\u001a\u00020!*\u0002022\u0006\u00103\u001a\u00020.H\u0002J\u001a\u00104\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010.H\u0017J\u001a\u00106\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u000102H\u0017J\u001a\u00108\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u000102H\u0017J\u0018\u0010:\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\rH\u0017J \u0010<\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020!2\u0006\u0010=\u001a\u00020+H\u0017J'\u0010>\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020!2\b\u0010?\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0002\u0010@J\u0018\u0010A\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\rH\u0017J\u0018\u0010C\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\rH\u0017J\u0018\u0010E\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\rH\u0017J\u001a\u0010G\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010H\u001a\u0004\u0018\u00010.H\u0017J\u0018\u0010I\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010J\u001a\u00020.H\u0017J\u0018\u0010K\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010L\u001a\u00020+H\u0016J$\u0010M\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\b\u0010N\u001a\u0004\u0018\u00010\u00102\b\u0010O\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010P\u001a\u00020.H\u0016J\u0010\u0010Q\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u0007H\u0016J\u0014\u0010S\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020!0TH\u0016J\"\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u00022\u0006\u0010W\u001a\u00020!2\b\u0010X\u001a\u0004\u0018\u00010\u0010H\u0017J\"\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u00022\u0006\u0010W\u001a\u00020.2\b\u0010X\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010Y\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0010H\u0002J\u001a\u0010Z\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010[\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u0002H\u0002J\u0010\u0010\\\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u0002H\u0002¨\u0006^"}, d2 = {"Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lcom/facebook/react/views/view/ReactViewGroup;", "<init>", "()V", "prepareToRecycleView", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "view", "onDropViewInstance", "", "setAccessible", "accessible", "", "setAccessibilityOrder", "nativeIds", "Lcom/facebook/react/bridge/ReadableArray;", "setTVPreferredFocus", "hasTVPreferredFocus", "setBackgroundImage", ViewProps.BACKGROUND_IMAGE, "setExperimentalBackgroundImage", "setBackgroundSize", ViewProps.BACKGROUND_SIZE, "setExperimentalBackgroundSize", "setBackgroundPosition", ViewProps.BACKGROUND_POSITION, "setExperimentalBackgroundPosition", "setBackgroundRepeat", ViewProps.BACKGROUND_REPEAT, "setExperimentalBackgroundRepeat", "nextFocusDown", "viewId", "", "nextFocusForward", "nextFocusLeft", "nextFocusRight", "nextFocusUp", "setBorderRadius", "index", "rawBorderRadius", "Lcom/facebook/react/bridge/Dynamic;", ViewProps.BORDER_RADIUS, "", "setBorderStyle", "borderStyle", "", "setHitSlop", "hitSlop", "px", "Lcom/facebook/react/bridge/ReadableMap;", "key", "setPointerEvents", "pointerEventsStr", "setNativeBackground", AppStateModule.APP_STATE_BACKGROUND, "setNativeForeground", "foreground", "setNeedsOffscreenAlphaCompositing", ViewProps.NEEDS_OFFSCREEN_ALPHA_COMPOSITING, "setBorderWidth", ViewProps.WIDTH, "setBorderColor", "color", "(Lcom/facebook/react/views/view/ReactViewGroup;ILjava/lang/Integer;)V", "setCollapsable", ViewProps.COLLAPSABLE, "setCollapsableChildren", ViewProps.COLLAPSABLE_CHILDREN, "setFocusable", "focusable", "setOverflow", ViewProps.OVERFLOW, "setBackfaceVisibility", "backfaceVisibility", "setOpacity", ViewProps.OPACITY, "setTransformProperty", "transforms", ViewProps.TRANSFORM_ORIGIN, "getName", "createViewInstance", "context", "getCommandsMap", "", "receiveCommand", "root", "commandId", "args", "handleSetPressed", "handleHotspotUpdate", "handleFocus", "handleBlur", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ReactModule(name = "RCTView")
public class ReactViewManager extends ReactClippingViewManager<ReactViewGroup> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";
    public static final String REACT_CLASS = "RCTView";
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    /* JADX INFO: compiled from: ReactViewManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Map.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ReadableType.Null.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ReactViewManager() {
        if (!ReactNativeFeatureFlags.enableViewRecyclingForView() || !Intrinsics.areEqual(getClass(), ReactViewManager.class)) {
            return;
        }
        setupViewRecycling();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ReactViewGroup prepareToRecycleView(ThemedReactContext reactContext, ReactViewGroup view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        view.setRemoveClippedSubviews(false);
        ReactViewGroup preparedView = (ReactViewGroup) super.prepareToRecycleView(reactContext, view);
        if (preparedView != null) {
            preparedView.recycleView$ReactAndroid();
        }
        return preparedView;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ReactViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onDropViewInstance(view);
        view.cleanUpAxOrderListener();
    }

    @ReactProp(name = "accessible")
    public void setAccessible(ReactViewGroup view, boolean accessible) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFocusable(accessible);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_ORDER)
    public void setAccessibilityOrder(ReactViewGroup view, ReadableArray nativeIds) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!ReactNativeFeatureFlags.enableAccessibilityOrder()) {
            return;
        }
        int childCount = view.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = view.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            ReactAxOrderHelper.cleanUpAxOrder(childAt);
        }
        if (nativeIds == null) {
            view.setAxOrderList(null);
            return;
        }
        List axOrderList = new ArrayList();
        int size = nativeIds.size();
        for (int i2 = 0; i2 < size; i2++) {
            String id = nativeIds.getString(i2);
            if (id != null) {
                axOrderList.add(id);
            }
        }
        view.setAxOrderList(axOrderList);
    }

    @ReactProp(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(ReactViewGroup view, boolean hasTVPreferredFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (hasTVPreferredFocus) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    @ReactProp(customType = "BackgroundImage", name = ViewProps.BACKGROUND_IMAGE)
    public void setBackgroundImage(ReactViewGroup view, ReadableArray backgroundImage) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (backgroundImage != null && backgroundImage.size() > 0) {
            ArrayList backgroundImageLayers = new ArrayList(backgroundImage.size());
            int size = backgroundImage.size();
            for (int i = 0; i < size; i++) {
                ReadableMap backgroundImageMap = backgroundImage.getMap(i);
                BackgroundImageLayer.Companion companion = BackgroundImageLayer.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                BackgroundImageLayer layer = companion.parse(backgroundImageMap, context);
                if (layer != null) {
                    backgroundImageLayers.add(layer);
                }
            }
            BackgroundStyleApplicator.setBackgroundImage(view, backgroundImageLayers);
            return;
        }
        BackgroundStyleApplicator.setBackgroundImage(view, null);
    }

    @ReactProp(customType = "BackgroundImage", name = ViewProps.EXPERIMENTAL_BACKGROUND_IMAGE)
    public void setExperimentalBackgroundImage(ReactViewGroup view, ReadableArray backgroundImage) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBackgroundImage(view, backgroundImage);
    }

    @ReactProp(customType = "BackgroundSize", name = ViewProps.BACKGROUND_SIZE)
    public void setBackgroundSize(ReactViewGroup view, ReadableArray backgroundSize) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = null;
        if (backgroundSize == null || backgroundSize.size() <= 0) {
            BackgroundStyleApplicator.setBackgroundSize$ReactAndroid(view, null);
            return;
        }
        ArrayList backgroundSizes = new ArrayList(backgroundSize.size());
        int size = backgroundSize.size();
        for (int i = 0; i < size; i++) {
            Dynamic backgroundSizeValue = backgroundSize.getDynamic(i);
            BackgroundSize parsedBackgroundSize = BackgroundSize.INSTANCE.parse(backgroundSizeValue);
            if (parsedBackgroundSize != null) {
                backgroundSizes.add(parsedBackgroundSize);
            }
        }
        ReactViewGroup reactViewGroup = view;
        ArrayList arrayList2 = backgroundSizes;
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        BackgroundStyleApplicator.setBackgroundSize$ReactAndroid(reactViewGroup, arrayList);
    }

    @Deprecated(message = "Use setBackgroundSize instead.", replaceWith = @ReplaceWith(expression = "setBackgroundSize(view, backgroundSize)", imports = {}))
    @ReactProp(customType = "BackgroundSize", name = ViewProps.EXPERIMENTAL_BACKGROUND_SIZE)
    public void setExperimentalBackgroundSize(ReactViewGroup view, ReadableArray backgroundSize) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBackgroundSize(view, backgroundSize);
    }

    @ReactProp(customType = "BackgroundPosition", name = ViewProps.BACKGROUND_POSITION)
    public void setBackgroundPosition(ReactViewGroup view, ReadableArray backgroundPosition) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = null;
        if (backgroundPosition == null || backgroundPosition.size() <= 0) {
            BackgroundStyleApplicator.setBackgroundPosition$ReactAndroid(view, null);
            return;
        }
        ArrayList backgroundPositions = new ArrayList(backgroundPosition.size());
        int size = backgroundPosition.size();
        for (int i = 0; i < size; i++) {
            ReadableMap backgroundPositionMap = backgroundPosition.getMap(i);
            BackgroundPosition parsedBackgroundPosition = BackgroundPosition.INSTANCE.parse(backgroundPositionMap);
            if (parsedBackgroundPosition != null) {
                backgroundPositions.add(parsedBackgroundPosition);
            }
        }
        ReactViewGroup reactViewGroup = view;
        ArrayList arrayList2 = backgroundPositions;
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        BackgroundStyleApplicator.setBackgroundPosition$ReactAndroid(reactViewGroup, arrayList);
    }

    @Deprecated(message = "Use setBackgroundPosition instead.", replaceWith = @ReplaceWith(expression = "setBackgroundPosition(view, backgroundPosition)", imports = {}))
    @ReactProp(customType = "BackgroundPosition", name = ViewProps.EXPERIMENTAL_BACKGROUND_POSITION)
    public void setExperimentalBackgroundPosition(ReactViewGroup view, ReadableArray backgroundPosition) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBackgroundPosition(view, backgroundPosition);
    }

    @ReactProp(customType = "BackgroundRepeat", name = ViewProps.BACKGROUND_REPEAT)
    public void setBackgroundRepeat(ReactViewGroup view, ReadableArray backgroundRepeat) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = null;
        if (backgroundRepeat == null || backgroundRepeat.size() <= 0) {
            BackgroundStyleApplicator.setBackgroundRepeat$ReactAndroid(view, null);
            return;
        }
        ArrayList backgroundRepeats = new ArrayList(backgroundRepeat.size());
        int size = backgroundRepeat.size();
        for (int i = 0; i < size; i++) {
            ReadableMap backgroundRepeatMap = backgroundRepeat.getMap(i);
            BackgroundRepeat parsedBackgroundRepeat = BackgroundRepeat.INSTANCE.parse(backgroundRepeatMap);
            if (parsedBackgroundRepeat != null) {
                backgroundRepeats.add(parsedBackgroundRepeat);
            }
        }
        ReactViewGroup reactViewGroup = view;
        ArrayList arrayList2 = backgroundRepeats;
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        BackgroundStyleApplicator.setBackgroundRepeat$ReactAndroid(reactViewGroup, arrayList);
    }

    @Deprecated(message = "Use setBackgroundRepeat instead.", replaceWith = @ReplaceWith(expression = "setBackgroundRepeat(view, backgroundRepeat)", imports = {}))
    @ReactProp(customType = "BackgroundRepeat", name = ViewProps.EXPERIMENTAL_BACKGROUND_REPEAT)
    public void setExperimentalBackgroundRepeat(ReactViewGroup view, ReadableArray backgroundRepeat) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBackgroundRepeat(view, backgroundRepeat);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(ReactViewGroup view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusDownId(viewId);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(ReactViewGroup view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusForwardId(viewId);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(ReactViewGroup view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusLeftId(viewId);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(ReactViewGroup view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusRightId(viewId);
    }

    @ReactProp(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(ReactViewGroup view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusUpId(viewId);
    }

    @ReactPropGroup(names = {ViewProps.BORDER_RADIUS, ViewProps.BORDER_TOP_LEFT_RADIUS, ViewProps.BORDER_TOP_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_LEFT_RADIUS, ViewProps.BORDER_TOP_START_RADIUS, ViewProps.BORDER_TOP_END_RADIUS, ViewProps.BORDER_BOTTOM_START_RADIUS, ViewProps.BORDER_BOTTOM_END_RADIUS, ViewProps.BORDER_END_END_RADIUS, ViewProps.BORDER_END_START_RADIUS, ViewProps.BORDER_START_END_RADIUS, ViewProps.BORDER_START_START_RADIUS})
    public void setBorderRadius(ReactViewGroup view, int index, Dynamic rawBorderRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(rawBorderRadius, "rawBorderRadius");
        LengthPercentage borderRadius = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, rawBorderRadius, false, 2, null);
        BackgroundStyleApplicator.setBorderRadius(view, BorderRadiusProp.values()[index], borderRadius);
    }

    @Deprecated(message = "Don't use setBorderRadius(view, int, Float) as it was deprecated in React Native 0.75.0.", replaceWith = @ReplaceWith(expression = "setBorderRadius(view, index, DynamicFromObject(borderRadius)", imports = {}))
    public void setBorderRadius(ReactViewGroup view, int index, float borderRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBorderRadius(view, index, new DynamicFromObject(Float.valueOf(borderRadius)));
    }

    @ReactProp(name = "borderStyle")
    public void setBorderStyle(ReactViewGroup view, String borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        BorderStyle parsedBorderStyle = borderStyle == null ? null : BorderStyle.INSTANCE.fromString(borderStyle);
        BackgroundStyleApplicator.setBorderStyle(view, parsedBorderStyle);
    }

    @ReactProp(name = "hitSlop")
    public void setHitSlop(ReactViewGroup view, Dynamic hitSlop) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hitSlop, "hitSlop");
        switch (WhenMappings.$EnumSwitchMapping$0[hitSlop.getType().ordinal()]) {
            case 1:
                ReadableMap hitSlopMap = hitSlop.asMap();
                if (hitSlopMap == null) {
                    view.setHitSlopRect(null);
                } else {
                    view.setHitSlopRect(new Rect(px(hitSlopMap, ViewProps.LEFT), px(hitSlopMap, ViewProps.TOP), px(hitSlopMap, ViewProps.RIGHT), px(hitSlopMap, ViewProps.BOTTOM)));
                }
                break;
            case 2:
                int hitSlopValue = (int) PixelUtil.INSTANCE.dpToPx(hitSlop.asDouble());
                view.setHitSlopRect(new Rect(hitSlopValue, hitSlopValue, hitSlopValue, hitSlopValue));
                break;
            case 3:
                view.setHitSlopRect(null);
                break;
            default:
                FLog.w(ReactConstants.TAG, "Invalid type for 'hitSlop' value " + hitSlop.getType());
                view.setHitSlopRect(null);
                break;
        }
    }

    private final int px(ReadableMap $this$px, String key) {
        if ($this$px.hasKey(key)) {
            return (int) PixelUtil.INSTANCE.dpToPx($this$px.getDouble(key));
        }
        return 0;
    }

    @ReactProp(name = ViewProps.POINTER_EVENTS)
    public void setPointerEvents(ReactViewGroup view, String pointerEventsStr) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPointerEvents(PointerEvents.INSTANCE.parsePointerEvents(pointerEventsStr));
    }

    @ReactProp(name = "nativeBackgroundAndroid")
    public void setNativeBackground(ReactViewGroup view, ReadableMap background) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.applyNativeBackground$ReactAndroid(background);
    }

    @ReactProp(name = "nativeForegroundAndroid")
    public void setNativeForeground(ReactViewGroup view, ReadableMap foreground) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.applyNativeForeground$ReactAndroid(foreground);
    }

    @ReactProp(name = ViewProps.NEEDS_OFFSCREEN_ALPHA_COMPOSITING)
    public void setNeedsOffscreenAlphaCompositing(ReactViewGroup view, boolean needsOffscreenAlphaCompositing) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNeedsOffscreenAlphaCompositing(needsOffscreenAlphaCompositing);
    }

    @ReactPropGroup(defaultFloat = FloatCompanionObject.NaN, names = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH, ViewProps.BORDER_START_WIDTH, ViewProps.BORDER_END_WIDTH})
    public void setBorderWidth(ReactViewGroup view, int index, float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.values()[index], Float.valueOf(width));
    }

    @ReactPropGroup(customType = "Color", names = {ViewProps.BORDER_COLOR, ViewProps.BORDER_LEFT_COLOR, ViewProps.BORDER_RIGHT_COLOR, ViewProps.BORDER_TOP_COLOR, ViewProps.BORDER_BOTTOM_COLOR, ViewProps.BORDER_START_COLOR, ViewProps.BORDER_END_COLOR, ViewProps.BORDER_BLOCK_COLOR, ViewProps.BORDER_BLOCK_END_COLOR, ViewProps.BORDER_BLOCK_START_COLOR})
    public void setBorderColor(ReactViewGroup view, int index, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.INSTANCE.fromSpacingType(SPACING_TYPES[index]), color);
    }

    @ReactProp(name = ViewProps.COLLAPSABLE)
    public void setCollapsable(ReactViewGroup view, boolean collapsable) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @ReactProp(name = ViewProps.COLLAPSABLE_CHILDREN)
    public void setCollapsableChildren(ReactViewGroup view, boolean collapsableChildren) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @ReactProp(name = "focusable")
    public void setFocusable(final ReactViewGroup view, boolean focusable) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (focusable) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.views.view.ReactViewManager$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ReactViewManager.setFocusable$lambda$3(view, view2);
                }
            });
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    static final void setFocusable$lambda$3(ReactViewGroup $view, View it) {
        Context context = $view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher((ReactContext) context);
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(new ViewGroupClickEvent(UIManagerHelper.getSurfaceId($view.getContext()), $view.getId()));
        }
    }

    @ReactProp(name = ViewProps.OVERFLOW)
    public void setOverflow(ReactViewGroup view, String overflow) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverflow(overflow);
    }

    @ReactProp(name = "backfaceVisibility")
    public void setBackfaceVisibility(ReactViewGroup view, String backfaceVisibility) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(backfaceVisibility, "backfaceVisibility");
        view.setBackfaceVisibility(backfaceVisibility);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setOpacity(ReactViewGroup view, float opacity) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOpacityIfPossible(opacity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransformProperty(ReactViewGroup view, ReadableArray transforms, ReadableArray transformOrigin) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setTransformProperty(view, transforms, transformOrigin);
        view.setBackfaceVisibilityDependantOpacity();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTView";
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ReactViewGroup createViewInstance(ThemedReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ReactViewGroup(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return MapsKt.mutableMapOf(TuplesKt.to(HOTSPOT_UPDATE_KEY, 1), TuplesKt.to("setPressed", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Deprecated(message = "Use receiveCommand(View, String, ReadableArray)", replaceWith = @ReplaceWith(expression = "receiveCommand(root, commandIdString, args)", imports = {}))
    public void receiveCommand(ReactViewGroup root, int commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(root, "root");
        switch (commandId) {
            case 1:
                handleHotspotUpdate(root, args);
                break;
            case 2:
                handleSetPressed(root, args);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactViewGroup root, String commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        switch (commandId.hashCode()) {
            case -1639565984:
                if (commandId.equals("setPressed")) {
                    handleSetPressed(root, args);
                    break;
                }
                break;
            case -399823752:
                if (commandId.equals(HOTSPOT_UPDATE_KEY)) {
                    handleHotspotUpdate(root, args);
                    break;
                }
                break;
            case 3027047:
                if (commandId.equals("blur")) {
                    handleBlur(root);
                    break;
                }
                break;
            case 97604824:
                if (commandId.equals("focus")) {
                    handleFocus(root);
                    break;
                }
                break;
        }
    }

    private final void handleSetPressed(ReactViewGroup root, ReadableArray args) {
        if (args == null || args.size() != 1) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'setPressed' command");
        }
        root.setPressed(args.getBoolean(0));
    }

    private final void handleHotspotUpdate(ReactViewGroup root, ReadableArray args) {
        if (args == null || args.size() != 2) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'updateHotspot' command");
        }
        float x = PixelUtil.INSTANCE.dpToPx(args.getDouble(0));
        float y = PixelUtil.INSTANCE.dpToPx(args.getDouble(1));
        root.drawableHotspotChanged(x, y);
    }

    private final void handleFocus(ReactViewGroup root) {
        if (ReactNativeFeatureFlags.enableImperativeFocus()) {
            root.requestFocusFromJS$ReactAndroid();
        }
    }

    private final void handleBlur(ReactViewGroup root) {
        if (ReactNativeFeatureFlags.enableImperativeFocus()) {
            root.clearFocusFromJS$ReactAndroid();
        }
    }
}
