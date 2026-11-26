package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.facebook.common.logging.FLog;
import com.facebook.react.R;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.BlurEvent;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.FocusEvent;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.uimanager.style.OutlineStyle;
import com.facebook.react.uimanager.util.ReactFindViewUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseViewManager<T extends View, C extends LayoutShadowNode> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final MatrixMathHelper.MatrixDecompositionContext sMatrixDecompositionContext = new MatrixMathHelper.MatrixDecompositionContext();
    private static final double[] sTransformDecompositionArray = new double[16];

    public BaseViewManager() {
        super(null);
    }

    public BaseViewManager(ReactApplicationContext reactContext) {
        super(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T prepareToRecycleView(ThemedReactContext reactContext, T view) {
        view.setTag(null);
        view.setTag(R.id.pointer_events, null);
        view.setTag(R.id.important_for_interaction, null);
        view.setTag(R.id.react_test_id, null);
        view.setTag(R.id.view_tag_native_id, null);
        view.setTag(R.id.labelled_by, null);
        view.setTag(R.id.accessibility_label, null);
        view.setTag(R.id.accessibility_hint, null);
        view.setTag(R.id.accessibility_role, null);
        view.setTag(R.id.accessibility_state, null);
        view.setTag(R.id.accessibility_actions, null);
        view.setTag(R.id.accessibility_value, null);
        view.setTag(R.id.accessibility_state_expanded, null);
        view.setTag(R.id.accessibility_state_disabled, null);
        view.setEnabled(true);
        view.setTag(R.id.view_clipped, null);
        setTransformProperty(view, null, null);
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        view.resetPivot();
        view.setTop(0);
        view.setBottom(0);
        view.setLeft(0);
        view.setRight(0);
        view.setElevation(0.0f);
        if (Build.VERSION.SDK_INT >= 29) {
            view.setAnimationMatrix(null);
        }
        view.setTag(R.id.transform, null);
        view.setTag(R.id.transform_origin, null);
        view.setTag(R.id.invalidate_transform, null);
        view.removeOnLayoutChangeListener(this);
        view.setTag(R.id.use_hardware_layer, null);
        view.setTag(R.id.filter, null);
        view.setTag(R.id.mix_blend_mode, null);
        LayerEffectsHelper.apply(view, null, null);
        if (Build.VERSION.SDK_INT >= 28) {
            view.setOutlineAmbientShadowColor(-16777216);
            view.setOutlineSpotShadowColor(-16777216);
        }
        view.setNextFocusDownId(-1);
        view.setNextFocusForwardId(-1);
        view.setNextFocusRightId(-1);
        view.setNextFocusUpId(-1);
        view.setOnClickListener(null);
        view.setClickable(false);
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
        view.setElevation(0.0f);
        view.setAlpha(1.0f);
        setPadding(view, 0, 0, 0, 0);
        view.setForeground(null);
        return view;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void addEventEmitters(ThemedReactContext reactContext, T view) {
        super.addEventEmitters(reactContext, view);
        BaseVMFocusChangeListener focusChangeListener = new BaseVMFocusChangeListener(view.getOnFocusChangeListener());
        focusChangeListener.attach(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(T view) {
        super.onDropViewInstance(view);
        View.OnFocusChangeListener focusChangeListener = view.getOnFocusChangeListener();
        if (focusChangeListener instanceof BaseVMFocusChangeListener) {
            ((BaseVMFocusChangeListener) focusChangeListener).detach(view);
        }
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        int oldWidth = oldRight - oldLeft;
        int oldHeight = oldBottom - oldTop;
        int currentWidth = right - left;
        int currentHeight = bottom - top;
        if (currentHeight != oldHeight || currentWidth != oldWidth) {
            ReadableArray transformOrigin = (ReadableArray) v.getTag(R.id.transform_origin);
            ReadableArray transforms = (ReadableArray) v.getTag(R.id.transform);
            if (transforms != null || transformOrigin != null) {
                setTransformProperty(v, transforms, transformOrigin);
            }
        }
    }

    @ReactProp(customType = "Color", defaultInt = 0, name = ViewProps.BACKGROUND_COLOR)
    public void setBackgroundColor(T view, int backgroundColor) {
        BackgroundStyleApplicator.setBackgroundColor(view, Integer.valueOf(backgroundColor));
    }

    @ReactProp(customType = "Filter", name = ViewProps.FILTER)
    public void setFilter(T view, ReadableArray filter) {
        view.setTag(R.id.filter, filter);
    }

    @ReactProp(name = ViewProps.MIX_BLEND_MODE)
    public void setMixBlendMode(T view, String mixBlendMode) {
        view.setTag(R.id.mix_blend_mode, BlendModeHelper.parseMixBlendMode(mixBlendMode));
        if (view.getParent() instanceof View) {
            ((View) view.getParent()).invalidate();
        }
    }

    @ReactProp(name = ViewProps.TRANSFORM)
    public void setTransform(T view, ReadableArray matrix) {
        ReadableArray currentTransform = (ReadableArray) view.getTag(R.id.transform);
        if (!Objects.equals(currentTransform, matrix)) {
            view.setTag(R.id.transform, matrix);
            view.setTag(R.id.invalidate_transform, true);
        }
    }

    @ReactProp(name = ViewProps.TRANSFORM_ORIGIN)
    public void setTransformOrigin(T view, ReadableArray transformOrigin) {
        ReadableArray currentTransformOrigin = (ReadableArray) view.getTag(R.id.transform_origin);
        if (!Objects.equals(currentTransformOrigin, transformOrigin)) {
            view.setTag(R.id.transform_origin, transformOrigin);
            view.setTag(R.id.invalidate_transform, true);
        }
    }

    @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
    public void setOpacity(T view, float opacity) {
        view.setAlpha(opacity);
    }

    @ReactProp(name = "elevation")
    public void setElevation(T view, float elevation) {
        ViewCompat.setElevation(view, PixelUtil.toPixelFromDIP(elevation));
    }

    @ReactProp(customType = "Color", defaultInt = -16777216, name = ViewProps.SHADOW_COLOR)
    public void setShadowColor(T view, int shadowColor) {
        if (Build.VERSION.SDK_INT >= 28) {
            view.setOutlineAmbientShadowColor(shadowColor);
            view.setOutlineSpotShadowColor(shadowColor);
        }
    }

    @ReactProp(name = ViewProps.Z_INDEX)
    public void setZIndex(T view, float zIndex) {
    }

    @ReactProp(name = ViewProps.RENDER_TO_HARDWARE_TEXTURE)
    public void setRenderToHardwareTexture(T view, boolean useHWTexture) {
        view.setTag(R.id.use_hardware_layer, Boolean.valueOf(useHWTexture));
    }

    @ReactProp(name = ViewProps.TEST_ID)
    public void setTestId(T view, String testId) {
        view.setTag(R.id.react_test_id, testId);
        view.setTag(testId);
    }

    @ReactProp(name = ViewProps.NATIVE_ID)
    public void setNativeId(T view, String nativeId) {
        view.setTag(R.id.view_tag_native_id, nativeId);
        ReactFindViewUtil.notifyViewRendered(view);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_LABELLED_BY)
    public void setAccessibilityLabelledBy(T view, Dynamic nativeId) {
        if (nativeId == null || nativeId.isNull()) {
            view.setTag(R.id.labelled_by, null);
            return;
        }
        if (nativeId.getType() == ReadableType.String) {
            view.setTag(R.id.labelled_by, nativeId.asString());
        } else if (nativeId.getType() == ReadableType.Array) {
            ReadableArray array = nativeId.asArray();
            view.setTag(R.id.labelled_by, array.size() > 0 ? array.getString(0) : null);
        }
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_LABEL)
    public void setAccessibilityLabel(T view, String accessibilityLabel) {
        view.setTag(R.id.accessibility_label, accessibilityLabel);
        updateViewContentDescription(view);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_HINT)
    public void setAccessibilityHint(T view, String accessibilityHint) {
        view.setTag(R.id.accessibility_hint, accessibilityHint);
        updateViewContentDescription(view);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_ROLE)
    public void setAccessibilityRole(T view, String accessibilityRole) {
        if (accessibilityRole == null) {
            view.setTag(R.id.accessibility_role, null);
        } else {
            view.setTag(R.id.accessibility_role, ReactAccessibilityDelegate.AccessibilityRole.fromValue(accessibilityRole));
        }
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_COLLECTION)
    public void setAccessibilityCollection(T view, ReadableMap accessibilityCollection) {
        view.setTag(R.id.accessibility_collection, accessibilityCollection);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_COLLECTION_ITEM)
    public void setAccessibilityCollectionItem(T view, ReadableMap accessibilityCollectionItem) {
        view.setTag(R.id.accessibility_collection_item, accessibilityCollectionItem);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_STATE)
    public void setViewState(T view, ReadableMap accessibilityState) {
        if (accessibilityState == null) {
            resetDisabledFromAccessibilityState(view);
            return;
        }
        if (accessibilityState.hasKey(STATE_EXPANDED)) {
            view.setTag(R.id.accessibility_state_expanded, Boolean.valueOf(accessibilityState.getBoolean(STATE_EXPANDED)));
        }
        if (accessibilityState.hasKey("selected")) {
            boolean prevSelected = view.isSelected();
            boolean nextSelected = accessibilityState.getBoolean("selected");
            view.setSelected(nextSelected);
            if (view.isAccessibilityFocused() && prevSelected && !nextSelected) {
                view.announceForAccessibility(view.getContext().getString(R.string.state_unselected_description));
            }
        } else {
            view.setSelected(false);
        }
        view.setTag(R.id.accessibility_state, accessibilityState);
        if (accessibilityState.hasKey("disabled") && !accessibilityState.isNull("disabled")) {
            boolean disabled = accessibilityState.getBoolean("disabled");
            view.setEnabled(!disabled);
            view.setTag(R.id.accessibility_state_disabled, Boolean.valueOf(disabled));
        } else {
            resetDisabledFromAccessibilityState(view);
        }
        ReadableMapKeySetIterator i = accessibilityState.keySetIterator();
        while (i.hasNextKey()) {
            String state = i.nextKey();
            if (state.equals(STATE_BUSY) || state.equals(STATE_EXPANDED) || (state.equals(STATE_CHECKED) && accessibilityState.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(view);
                return;
            } else if (view.isAccessibilityFocused()) {
                view.sendAccessibilityEvent(1);
            }
        }
    }

    private static void resetDisabledFromAccessibilityState(View view) {
        if (Boolean.TRUE.equals(view.getTag(R.id.accessibility_state_disabled))) {
            view.setEnabled(true);
        }
        view.setTag(R.id.accessibility_state_disabled, null);
    }

    private void updateViewContentDescription(T view) {
        Dynamic text;
        String accessibilityLabel = (String) view.getTag(R.id.accessibility_label);
        ReadableMap accessibilityState = (ReadableMap) view.getTag(R.id.accessibility_state);
        List<String> contentDescription = new ArrayList<>();
        ReadableMap accessibilityValue = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (accessibilityLabel != null) {
            contentDescription.add(accessibilityLabel);
        }
        if (accessibilityState != null) {
            ReadableMapKeySetIterator i = accessibilityState.keySetIterator();
            while (i.hasNextKey()) {
                String state = i.nextKey();
                Dynamic value = accessibilityState.getDynamic(state);
                if (state.equals(STATE_CHECKED) && value.getType() == ReadableType.String && value.asString().equals(STATE_MIXED)) {
                    contentDescription.add(view.getContext().getString(R.string.state_mixed_description));
                } else if (state.equals(STATE_BUSY) && value.getType() == ReadableType.Boolean && value.asBoolean()) {
                    contentDescription.add(view.getContext().getString(R.string.state_busy_description));
                }
            }
        }
        if (accessibilityValue != null && accessibilityValue.hasKey("text") && (text = accessibilityValue.getDynamic("text")) != null && text.getType() == ReadableType.String) {
            contentDescription.add(text.asString());
        }
        if (!contentDescription.isEmpty()) {
            view.setContentDescription(TextUtils.join(", ", contentDescription));
        }
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_ACTIONS)
    public void setAccessibilityActions(T view, ReadableArray accessibilityActions) {
        if (accessibilityActions == null) {
            return;
        }
        view.setTag(R.id.accessibility_actions, accessibilityActions);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_VALUE)
    public void setAccessibilityValue(T view, ReadableMap accessibilityValue) {
        if (accessibilityValue == null) {
            view.setTag(R.id.accessibility_value, null);
            view.setContentDescription(null);
        } else {
            view.setTag(R.id.accessibility_value, accessibilityValue);
            if (accessibilityValue.hasKey("text")) {
                updateViewContentDescription(view);
            }
        }
    }

    @ReactProp(name = ViewProps.IMPORTANT_FOR_ACCESSIBILITY)
    public void setImportantForAccessibility(T view, String importantForAccessibility) {
        if (importantForAccessibility == null || importantForAccessibility.equals("auto")) {
            view.setImportantForAccessibility(0);
            return;
        }
        if (importantForAccessibility.equals("yes")) {
            view.setImportantForAccessibility(1);
        } else if (importantForAccessibility.equals("no")) {
            view.setImportantForAccessibility(2);
        } else if (importantForAccessibility.equals("no-hide-descendants")) {
            view.setImportantForAccessibility(4);
        }
    }

    @ReactProp(name = ViewProps.SCREEN_READER_FOCUSABLE)
    public void setScreenReaderFocusable(T view, boolean screenReaderFocusable) {
        if (Build.VERSION.SDK_INT >= 28) {
            view.setScreenReaderFocusable(screenReaderFocusable);
        }
    }

    @ReactProp(name = ViewProps.ROLE)
    public void setRole(T view, String role) {
        if (role == null) {
            view.setTag(R.id.role, null);
        } else {
            view.setTag(R.id.role, ReactAccessibilityDelegate.Role.fromValue(role));
        }
    }

    @ReactProp(name = "rotation")
    @Deprecated
    public void setRotation(T view, float rotation) {
        view.setRotation(rotation);
    }

    @ReactProp(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(T view, float scaleX) {
        view.setScaleX(scaleX);
    }

    @ReactProp(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(T view, float scaleY) {
        view.setScaleY(scaleY);
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.TRANSLATE_X)
    @Deprecated
    public void setTranslateX(T view, float translateX) {
        view.setTranslationX(PixelUtil.toPixelFromDIP(translateX));
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.TRANSLATE_Y)
    @Deprecated
    public void setTranslateY(T view, float translateY) {
        view.setTranslationY(PixelUtil.toPixelFromDIP(translateY));
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_LIVE_REGION)
    public void setAccessibilityLiveRegion(T view, String liveRegion) {
        if (liveRegion == null || liveRegion.equals("none")) {
            ViewCompat.setAccessibilityLiveRegion(view, 0);
        } else if (liveRegion.equals("polite")) {
            ViewCompat.setAccessibilityLiveRegion(view, 1);
        } else if (liveRegion.equals("assertive")) {
            ViewCompat.setAccessibilityLiveRegion(view, 2);
        }
    }

    private static class LayerEffectsHelper {
        private LayerEffectsHelper() {
        }

        public static void apply(View view, ReadableArray filter, Boolean useHWLayer) {
            if (Build.VERSION.SDK_INT >= 31) {
                view.setRenderEffect(null);
            }
            Paint p = null;
            if (filter != null) {
                if (FilterHelper.isOnlyColorMatrixFilters(filter)) {
                    p = new Paint();
                    p.setColorFilter(FilterHelper.parseColorMatrixFilters(filter));
                } else if (Build.VERSION.SDK_INT >= 31) {
                    view.setRenderEffect(FilterHelper.parseFilters(filter));
                }
            }
            if (p == null) {
                int layerType = (useHWLayer == null || !useHWLayer.booleanValue()) ? 0 : 2;
                view.setLayerType(layerType, null);
            } else {
                view.setLayerType(2, p);
            }
        }
    }

    protected void setTransformProperty(T view, ReadableArray transforms, ReadableArray transformOrigin) {
        if (transforms == null) {
            view.setTranslationX(PixelUtil.toPixelFromDIP(0.0f));
            view.setTranslationY(PixelUtil.toPixelFromDIP(0.0f));
            view.setRotation(0.0f);
            view.setRotationX(0.0f);
            view.setRotationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setCameraDistance(0.0f);
            clearSkewAnimationMatrixIfActive(view);
            return;
        }
        if (Build.VERSION.SDK_INT >= 29 && SkewMatrixHelper.isAffine2DTransformWithSkew(transforms)) {
            Matrix affine = SkewMatrixHelper.buildAffine2DMatrix(transforms, PixelUtil.toDIPFromPixel(view.getWidth()), PixelUtil.toDIPFromPixel(view.getHeight()), transformOrigin);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setRotation(0.0f);
            view.setRotationX(0.0f);
            view.setRotationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setCameraDistance(0.0f);
            view.setAnimationMatrix(affine);
            view.setTag(R.id.skew_animation_matrix, affine);
            return;
        }
        sMatrixDecompositionContext.reset();
        TransformHelper.processTransform(transforms, sTransformDecompositionArray, PixelUtil.toDIPFromPixel(view.getWidth()), PixelUtil.toDIPFromPixel(view.getHeight()), transformOrigin);
        MatrixMathHelper.decomposeMatrix(sTransformDecompositionArray, sMatrixDecompositionContext);
        view.setTranslationX(PixelUtil.toPixelFromDIP(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.translation[0])));
        view.setTranslationY(PixelUtil.toPixelFromDIP(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.translation[1])));
        view.setRotation(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.rotationDegrees[2]));
        view.setRotationX(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.rotationDegrees[0]));
        view.setRotationY(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.rotationDegrees[1]));
        view.setScaleX(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.scale[0]));
        view.setScaleY(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.scale[1]));
        double[] perspectiveArray = sMatrixDecompositionContext.perspective;
        if (perspectiveArray.length > 2) {
            float invertedCameraDistance = (float) perspectiveArray[2];
            if (invertedCameraDistance == 0.0f) {
                invertedCameraDistance = 7.8125E-4f;
            }
            float cameraDistance = (-1.0f) / invertedCameraDistance;
            float scale = DisplayMetricsHolder.getScreenDisplayMetrics().density;
            float normalizedCameraDistance = sanitizeFloatPropertyValue(scale * scale * cameraDistance * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
            view.setCameraDistance(normalizedCameraDistance);
        }
        clearSkewAnimationMatrixIfActive(view);
    }

    private static <T extends View> void clearSkewAnimationMatrixIfActive(T view) {
        if (Build.VERSION.SDK_INT < 29 || view.getTag(R.id.skew_animation_matrix) == null) {
            return;
        }
        view.setAnimationMatrix(null);
        view.setTag(R.id.skew_animation_matrix, null);
    }

    private static float sanitizeFloatPropertyValue(float value) {
        if (value >= -3.4028235E38f && value <= Float.MAX_VALUE) {
            return value;
        }
        if (value < -3.4028235E38f || value == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (value > Float.MAX_VALUE || value == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(value)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + value);
    }

    protected void updateViewAccessibility(T view) {
        ReactAccessibilityDelegate.setDelegate(view, view.isFocusable(), view.getImportantForAccessibility());
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void onAfterUpdateTransaction(T view) {
        super.onAfterUpdateTransaction(view);
        updateViewAccessibility(view);
        Boolean invalidateTransform = (Boolean) view.getTag(R.id.invalidate_transform);
        if (invalidateTransform != null && invalidateTransform.booleanValue()) {
            view.addOnLayoutChangeListener(this);
            ReadableArray transformOrigin = (ReadableArray) view.getTag(R.id.transform_origin);
            ReadableArray transforms = (ReadableArray) view.getTag(R.id.transform);
            setTransformProperty(view, transforms, transformOrigin);
            view.setTag(R.id.invalidate_transform, false);
        }
        ReadableArray filter = (ReadableArray) view.getTag(R.id.filter);
        Boolean useHWLayer = (Boolean) view.getTag(R.id.use_hardware_layer);
        LayerEffectsHelper.apply(view, filter, useHWLayer);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> baseEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        Map<String, Object> eventTypeConstants = baseEventTypeConstants == null ? new HashMap<>() : baseEventTypeConstants;
        eventTypeConstants.putAll(MapBuilder.builder().put(PointerEventHelper.POINTER_CANCEL, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onPointerCancel", "captured", "onPointerCancelCapture"))).put(PointerEventHelper.POINTER_DOWN, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onPointerDown", "captured", "onPointerDownCapture"))).put(PointerEventHelper.POINTER_ENTER, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_ENTER, "captured", ViewProps.ON_POINTER_ENTER_CAPTURE, "skipBubbling", true))).put(PointerEventHelper.POINTER_LEAVE, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_LEAVE, "captured", ViewProps.ON_POINTER_LEAVE_CAPTURE, "skipBubbling", true))).put(PointerEventHelper.POINTER_MOVE, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_MOVE, "captured", ViewProps.ON_POINTER_MOVE_CAPTURE))).put(PointerEventHelper.POINTER_UP, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onPointerUp", "captured", "onPointerUpCapture"))).put(PointerEventHelper.POINTER_OUT, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_OUT, "captured", ViewProps.ON_POINTER_OUT_CAPTURE))).put(PointerEventHelper.POINTER_OVER, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_POINTER_OVER, "captured", ViewProps.ON_POINTER_OVER_CAPTURE))).put(PointerEventHelper.CLICK, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", ViewProps.ON_CLICK, "captured", ViewProps.ON_CLICK_CAPTURE))).put(BlurEvent.EVENT_NAME, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onBlur", "captured", "onBlurCapture"))).put(FocusEvent.EVENT_NAME, MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onFocus", "captured", "onFocusCapture"))).put("topKeyDown", MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onKeyDown", "captured", "onKeyDownCapture"))).put("topKeyUp", MapBuilder.of("phasedRegistrationNames", MapBuilder.of("bubbled", "onKeyUp", "captured", "onKeyUpCapture"))).build());
        return eventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> baseEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        Map<String, Object> eventTypeConstants = baseEventTypeConstants == null ? new HashMap<>() : baseEventTypeConstants;
        eventTypeConstants.putAll(MapBuilder.builder().put(ReactAccessibilityDelegate.TOP_ACCESSIBILITY_ACTION_EVENT, MapBuilder.of("registrationName", "onAccessibilityAction")).build());
        return eventTypeConstants;
    }

    public void setBorderRadius(T view, float borderRadius) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_RADIUS);
    }

    public void setBorderBottomLeftRadius(T view, float borderRadius) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_BOTTOM_LEFT_RADIUS);
    }

    public void setBorderBottomRightRadius(T view, float borderRadius) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_BOTTOM_RIGHT_RADIUS);
    }

    public void setBorderTopLeftRadius(T view, float borderRadius) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_TOP_LEFT_RADIUS);
    }

    public void setBorderTopRightRadius(T view, float borderRadius) {
        logUnsupportedPropertyWarning(ViewProps.BORDER_TOP_RIGHT_RADIUS);
    }

    @ReactProp(customType = "Color", name = ViewProps.OUTLINE_COLOR)
    public void setOutlineColor(T view, Integer color) {
        BackgroundStyleApplicator.setOutlineColor(view, color);
    }

    @ReactProp(name = ViewProps.OUTLINE_OFFSET)
    public void setOutlineOffset(T view, float offset) {
        BackgroundStyleApplicator.setOutlineOffset(view, offset);
    }

    @ReactProp(name = ViewProps.OUTLINE_STYLE)
    public void setOutlineStyle(T view, String outlineStyle) {
        OutlineStyle parsedOutlineStyle = outlineStyle == null ? null : OutlineStyle.fromString(outlineStyle);
        BackgroundStyleApplicator.setOutlineStyle(view, parsedOutlineStyle);
    }

    @ReactProp(name = ViewProps.OUTLINE_WIDTH)
    public void setOutlineWidth(T view, float width) {
        BackgroundStyleApplicator.setOutlineWidth(view, width);
    }

    @ReactProp(customType = "BoxShadow", name = ViewProps.BOX_SHADOW)
    public void setBoxShadow(T view, ReadableArray shadows) {
        BackgroundStyleApplicator.setBoxShadow(view, shadows);
    }

    private void logUnsupportedPropertyWarning(String propName) {
        FLog.w(ReactConstants.TAG, "%s doesn't support property '%s'", getName(), propName);
    }

    private static void setPointerEventsFlag(View view, PointerEventHelper.EVENT event, boolean isListening) {
        Integer tag = (Integer) view.getTag(R.id.pointer_events);
        int currentValue = tag != null ? tag.intValue() : 0;
        int flag = 1 << event.ordinal();
        view.setTag(R.id.pointer_events, Integer.valueOf(isListening ? currentValue | flag : (~flag) & currentValue));
    }

    @ReactProp(name = ViewProps.ON_POINTER_ENTER)
    public void setPointerEnter(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.ENTER, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_ENTER_CAPTURE)
    public void setPointerEnterCapture(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.ENTER_CAPTURE, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OVER)
    public void setPointerOver(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.OVER, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OVER_CAPTURE)
    public void setPointerOverCapture(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.OVER_CAPTURE, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OUT)
    public void setPointerOut(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.OUT, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_OUT_CAPTURE)
    public void setPointerOutCapture(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.OUT_CAPTURE, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_LEAVE)
    public void setPointerLeave(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.LEAVE, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_LEAVE_CAPTURE)
    public void setPointerLeaveCapture(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.LEAVE_CAPTURE, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_MOVE)
    public void setPointerMove(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.MOVE, value);
    }

    @ReactProp(name = ViewProps.ON_POINTER_MOVE_CAPTURE)
    public void setPointerMoveCapture(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.MOVE_CAPTURE, value);
    }

    @ReactProp(name = ViewProps.ON_CLICK)
    public void setClick(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.CLICK, value);
    }

    @ReactProp(name = ViewProps.ON_CLICK_CAPTURE)
    public void setClickCapture(T view, boolean value) {
        setPointerEventsFlag(view, PointerEventHelper.EVENT.CLICK_CAPTURE, value);
    }

    @ReactProp(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T view, boolean value) {
    }

    @ReactProp(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T view, boolean value) {
    }

    @ReactProp(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T view, boolean value) {
    }

    @ReactProp(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T view, boolean value) {
    }

    @ReactProp(name = "onResponderGrant")
    public void setResponderGrant(T view, boolean value) {
    }

    @ReactProp(name = "onResponderReject")
    public void setResponderReject(T view, boolean value) {
    }

    @ReactProp(name = "onResponderStart")
    public void setResponderStart(T view, boolean value) {
    }

    @ReactProp(name = "onResponderEnd")
    public void setResponderEnd(T view, boolean value) {
    }

    @ReactProp(name = "onResponderRelease")
    public void setResponderRelease(T view, boolean value) {
    }

    @ReactProp(name = "onResponderMove")
    public void setResponderMove(T view, boolean value) {
    }

    @ReactProp(name = "onResponderTerminate")
    public void setResponderTerminate(T view, boolean value) {
    }

    @ReactProp(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T view, boolean value) {
    }

    @ReactProp(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T view, boolean value) {
    }

    @ReactProp(name = "onTouchStart")
    public void setTouchStart(T view, boolean value) {
    }

    @ReactProp(name = "onTouchMove")
    public void setTouchMove(T view, boolean value) {
    }

    @ReactProp(name = "onTouchEnd")
    public void setTouchEnd(T view, boolean value) {
    }

    @ReactProp(name = "onTouchCancel")
    public void setTouchCancel(T view, boolean value) {
    }

    private static class BaseVMFocusChangeListener implements View.OnFocusChangeListener {
        private View.OnFocusChangeListener mOriginalFocusChangeListener;

        public BaseVMFocusChangeListener(View.OnFocusChangeListener originalFocusChangeListener) {
            this.mOriginalFocusChangeListener = originalFocusChangeListener;
        }

        public void attach(View view) {
            view.setOnFocusChangeListener(this);
        }

        public void detach(View view) {
            view.setOnFocusChangeListener(this.mOriginalFocusChangeListener);
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean hasFocus) {
            if (this.mOriginalFocusChangeListener != null) {
                this.mOriginalFocusChangeListener.onFocusChange(view, hasFocus);
            }
            int surfaceId = UIManagerHelper.getSurfaceId(view.getContext());
            if (surfaceId != -1 && (view.getContext() instanceof ThemedReactContext)) {
                ThemedReactContext themedReactContext = (ThemedReactContext) view.getContext();
                EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(themedReactContext);
                if (eventDispatcher != null) {
                    if (hasFocus) {
                        eventDispatcher.dispatchEvent(new FocusEvent(surfaceId, view.getId()));
                    } else {
                        eventDispatcher.dispatchEvent(new BlurEvent(surfaceId, view.getId()));
                    }
                }
            }
        }
    }
}
