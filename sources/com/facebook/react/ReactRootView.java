package com.facebook.react;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.uimanager.BlendModeHelper;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.JSKeyDispatcher;
import com.facebook.react.uimanager.JSPointerDispatcher;
import com.facebook.react.uimanager.JSTouchDispatcher;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactClippingProhibitedView;
import com.facebook.react.uimanager.ReactRoot;
import com.facebook.react.uimanager.ReactRootViewTagGenerator;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.uimanager.RootViewUtil;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ReactRootView extends FrameLayout implements RootView, ReactRoot {
    private static final String TAG = "ReactRootView";
    private final ReactAndroidHWInputDeviceHelper mAndroidHWInputDeviceHelper;
    private Bundle mAppProperties;
    private CustomGlobalLayoutListener mCustomGlobalLayoutListener;
    private int mHeightMeasureSpec;
    private boolean mIsAttachedToInstance;
    private JSKeyDispatcher mJSKeyDispatcher;
    private String mJSModuleName;
    private JSPointerDispatcher mJSPointerDispatcher;
    private JSTouchDispatcher mJSTouchDispatcher;
    private int mLastHeight;
    private int mLastOffsetX;
    private int mLastOffsetY;
    private int mLastWidth;
    private ReactInstanceManager mReactInstanceManager;
    private ReactRootViewEventListener mRootViewEventListener;
    private int mRootViewTag;
    private boolean mShouldLogContentAppeared;
    private final AtomicInteger mState;
    private boolean mWasMeasured;
    private int mWidthMeasureSpec;

    public interface ReactRootViewEventListener {
        void onAttachedToReactInstance(ReactRootView reactRootView);
    }

    public ReactRootView(Context context) {
        super(context);
        this.mRootViewTag = 0;
        this.mAndroidHWInputDeviceHelper = new ReactAndroidHWInputDeviceHelper();
        this.mWasMeasured = false;
        this.mWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mLastWidth = 0;
        this.mLastHeight = 0;
        this.mLastOffsetX = Integer.MIN_VALUE;
        this.mLastOffsetY = Integer.MIN_VALUE;
        this.mState = new AtomicInteger(0);
        init();
    }

    public ReactRootView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mRootViewTag = 0;
        this.mAndroidHWInputDeviceHelper = new ReactAndroidHWInputDeviceHelper();
        this.mWasMeasured = false;
        this.mWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mLastWidth = 0;
        this.mLastHeight = 0;
        this.mLastOffsetX = Integer.MIN_VALUE;
        this.mLastOffsetY = Integer.MIN_VALUE;
        this.mState = new AtomicInteger(0);
        init();
    }

    public ReactRootView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mRootViewTag = 0;
        this.mAndroidHWInputDeviceHelper = new ReactAndroidHWInputDeviceHelper();
        this.mWasMeasured = false;
        this.mWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mLastWidth = 0;
        this.mLastHeight = 0;
        this.mLastOffsetX = Integer.MIN_VALUE;
        this.mLastOffsetY = Integer.MIN_VALUE;
        this.mState = new AtomicInteger(0);
        init();
    }

    private void init() {
        setRootViewTag(ReactRootViewTagGenerator.getNextRootViewTag());
        setClipChildren(false);
        if (ReactNativeFeatureFlags.enableFontScaleChangesUpdatingLayout()) {
            DisplayMetricsHolder.initDisplayMetrics(getContext().getApplicationContext());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int i2;
        Systrace.beginSection(0L, "ReactRootView.onMeasure");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean measureSpecsUpdated = (widthMeasureSpec == this.mWidthMeasureSpec && heightMeasureSpec == this.mHeightMeasureSpec) ? false : true;
            this.mWidthMeasureSpec = widthMeasureSpec;
            this.mHeightMeasureSpec = heightMeasureSpec;
            int width = 0;
            int height = 0;
            int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
            if (widthMode == Integer.MIN_VALUE || widthMode == 0) {
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View child = getChildAt(i3);
                    int childSize = child.getLeft() + child.getMeasuredWidth() + child.getPaddingLeft() + child.getPaddingRight();
                    width = Math.max(width, childSize);
                }
                i = width;
            } else {
                i = View.MeasureSpec.getSize(widthMeasureSpec);
            }
            int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
            if (heightMode == Integer.MIN_VALUE || heightMode == 0) {
                for (int i4 = 0; i4 < getChildCount(); i4++) {
                    View child2 = getChildAt(i4);
                    int childSize2 = child2.getTop() + child2.getMeasuredHeight() + child2.getPaddingTop() + child2.getPaddingBottom();
                    height = Math.max(height, childSize2);
                }
                i2 = height;
            } else {
                i2 = View.MeasureSpec.getSize(heightMeasureSpec);
            }
            setMeasuredDimension(i, i2);
            this.mWasMeasured = true;
            if (hasActiveReactInstance() && !isViewAttachedToReactInstance()) {
                attachToReactInstanceManager();
            } else if (measureSpecsUpdated || this.mLastWidth != i || this.mLastHeight != i2) {
                updateRootLayoutSpecs(true, this.mWidthMeasureSpec, this.mHeightMeasureSpec);
            }
            this.mLastWidth = i;
            this.mLastHeight = i2;
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            Systrace.endSection(0L);
        }
    }

    @Override // com.facebook.react.uimanager.RootView
    public void onChildStartedNativeGesture(View childView, MotionEvent ev) {
        ReactContext reactContext;
        EventDispatcher eventDispatcher;
        if (isDispatcherReady() && (reactContext = getCurrentReactContext()) != null && (eventDispatcher = UIManagerHelper.getEventDispatcher(reactContext)) != null) {
            this.mJSTouchDispatcher.onChildStartedNativeGesture(ev, eventDispatcher, reactContext);
            if (childView != null && this.mJSPointerDispatcher != null) {
                this.mJSPointerDispatcher.onChildStartedNativeGesture(childView, ev, eventDispatcher);
            }
        }
    }

    @Override // com.facebook.react.uimanager.RootView
    public void onChildEndedNativeGesture(View childView, MotionEvent ev) {
        EventDispatcher eventDispatcher;
        if (isDispatcherReady() && (eventDispatcher = UIManagerHelper.getEventDispatcher(getCurrentReactContext())) != null) {
            this.mJSTouchDispatcher.onChildEndedNativeGesture(ev, eventDispatcher);
            if (this.mJSPointerDispatcher != null) {
                this.mJSPointerDispatcher.onChildEndedNativeGesture();
            }
        }
    }

    private boolean isDispatcherReady() {
        if (!hasActiveReactContext() || !isViewAttachedToReactInstance()) {
            FLog.w(TAG, "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return false;
        }
        if (this.mJSTouchDispatcher == null) {
            FLog.w(TAG, "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        if (ReactFeatureFlags.dispatchPointerEvents && this.mJSPointerDispatcher == null) {
            FLog.w(TAG, "Unable to dispatch pointer events to JS before the dispatcher is available");
            return false;
        }
        return true;
    }

    public boolean shouldDispatchJSTouchEvent(MotionEvent ev) {
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (shouldDispatchJSTouchEvent(ev)) {
            dispatchJSTouchEvent(ev);
        }
        dispatchJSPointerEvent(ev, true);
        return super.onInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (shouldDispatchJSTouchEvent(ev)) {
            dispatchJSTouchEvent(ev);
        }
        dispatchJSPointerEvent(ev, false);
        super.onTouchEvent(ev);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent ev) {
        dispatchJSPointerEvent(ev, true);
        return super.onInterceptHoverEvent(ev);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent ev) {
        dispatchJSPointerEvent(ev, false);
        return super.onHoverEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e) {
            handleException(e);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
        Canvas canvas2;
        BlendMode mixBlendMode = null;
        if (Build.VERSION.SDK_INT < 29 || !BlendModeHelper.needsIsolatedLayer(this) || (mixBlendMode = (BlendMode) child.getTag(R.id.mix_blend_mode)) == null) {
            canvas2 = canvas;
        } else {
            Paint p = new Paint();
            p.setBlendMode(mixBlendMode);
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), p);
        }
        boolean result = super.drawChild(canvas2, child, drawingTime);
        if (mixBlendMode != null) {
            canvas2.restore();
        }
        return result;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent ev) {
        if (!hasActiveReactContext() || !isViewAttachedToReactInstance()) {
            FLog.w(TAG, "Unable to handle key event as the catalyst instance has not been attached");
            return super.dispatchKeyEvent(ev);
        }
        ReactContext context = getCurrentReactContext();
        if (context == null) {
            return super.dispatchKeyEvent(ev);
        }
        this.mAndroidHWInputDeviceHelper.handleKeyEvent(ev, context);
        dispatchJSKeyEvent(ev);
        return super.dispatchKeyEvent(ev);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        if (!hasActiveReactContext() || !isViewAttachedToReactInstance()) {
            FLog.w(TAG, "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
            return;
        }
        ReactContext context = getCurrentReactContext();
        if (context != null) {
            this.mAndroidHWInputDeviceHelper.clearFocus(context);
            if (this.mJSKeyDispatcher != null && ReactNativeFeatureFlags.enableKeyEvents()) {
                if (gainFocus) {
                    View focusedChild = getFocusedChild();
                    if (focusedChild != null) {
                        this.mJSKeyDispatcher.setFocusedView(focusedChild.getId());
                    }
                } else {
                    this.mJSKeyDispatcher.clearFocus();
                }
            }
        }
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View child, View focused) {
        if (!hasActiveReactContext() || !isViewAttachedToReactInstance()) {
            FLog.w(TAG, "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(child, focused);
            return;
        }
        ReactContext context = getCurrentReactContext();
        if (context != null) {
            this.mAndroidHWInputDeviceHelper.onFocusChanged(focused, context);
            if (this.mJSKeyDispatcher != null && ReactNativeFeatureFlags.enableKeyEvents()) {
                this.mJSKeyDispatcher.setFocusedView(focused.getId());
            }
        }
        super.requestChildFocus(child, focused);
    }

    protected void dispatchJSPointerEvent(MotionEvent event, boolean isCapture) {
        if (!hasActiveReactContext() || !isViewAttachedToReactInstance()) {
            FLog.w(TAG, "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.mJSPointerDispatcher == null) {
            if (!ReactFeatureFlags.dispatchPointerEvents) {
                return;
            }
            FLog.w(TAG, "Unable to dispatch pointer events to JS before the dispatcher is available");
        } else {
            EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(getCurrentReactContext());
            if (eventDispatcher != null) {
                this.mJSPointerDispatcher.handleMotionEvent(event, eventDispatcher, isCapture);
            }
        }
    }

    protected void dispatchJSTouchEvent(MotionEvent event) {
        if (!hasActiveReactContext() || !isViewAttachedToReactInstance()) {
            FLog.w(TAG, "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.mJSTouchDispatcher == null) {
            FLog.w(TAG, "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(getCurrentReactContext());
        if (eventDispatcher != null) {
            this.mJSTouchDispatcher.handleTouchEvent(event, eventDispatcher, getCurrentReactContext());
        }
    }

    protected void dispatchJSKeyEvent(KeyEvent ev) {
        if (!ReactNativeFeatureFlags.enableKeyEvents()) {
            return;
        }
        if (!hasActiveReactContext() || !isViewAttachedToReactInstance()) {
            FLog.w(TAG, "Unable to dispatch key event to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.mJSKeyDispatcher == null) {
            FLog.w(TAG, "Unable to dispatch key event to JS before the dispatcher is available");
            return;
        }
        ReactContext context = getCurrentReactContext();
        if (context != null) {
            EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(context);
            int surfaceId = UIManagerHelper.getSurfaceId(context);
            if (eventDispatcher != null) {
                this.mJSKeyDispatcher.handleKeyEvent(ev, eventDispatcher, surfaceId);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(disallowIntercept);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (this.mWasMeasured && isFabric()) {
            updateRootLayoutSpecs(false, this.mWidthMeasureSpec, this.mHeightMeasureSpec);
        }
    }

    private boolean isFabric() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isViewAttachedToReactInstance()) {
            removeOnGlobalLayoutListener();
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (isViewAttachedToReactInstance()) {
            removeOnGlobalLayoutListener();
        }
    }

    private void removeOnGlobalLayoutListener() {
        getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(final View child) {
        super.onViewAdded(child);
        if (child instanceof ReactClippingProhibitedView) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.ReactRootView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!child.isShown()) {
                        ReactSoftExceptionLogger.logSoftException(ReactRootView.TAG, new ReactNoCrashSoftException("A view was illegally added as a child of a ReactRootView. This View should not be a direct child of a ReactRootView, because it is not visible and will never be reachable. Child: " + child.getClass().getCanonicalName().toString() + " child ID: " + child.getId()));
                    }
                }
            });
        }
        if (this.mShouldLogContentAppeared) {
            this.mShouldLogContentAppeared = false;
            String jsModuleName = getJSModuleName();
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, jsModuleName, this.mRootViewTag);
        }
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public ViewGroup getRootViewGroup() {
        return this;
    }

    public void startReactApplication(ReactInstanceManager reactInstanceManager, String moduleName) {
        startReactApplication(reactInstanceManager, moduleName, null);
    }

    public void startReactApplication(ReactInstanceManager reactInstanceManager, String moduleName, Bundle initialProperties) {
        Systrace.beginSection(0L, "startReactApplication");
        try {
            UiThreadUtil.assertOnUiThread();
            Assertions.assertCondition(this.mReactInstanceManager == null, "This root view has already been attached to a catalyst instance manager");
            this.mReactInstanceManager = reactInstanceManager;
            this.mJSModuleName = moduleName;
            this.mAppProperties = initialProperties;
            this.mReactInstanceManager.createReactContextInBackground();
            if (ReactNativeFeatureFlags.enableEagerRootViewAttachment()) {
                if (!this.mWasMeasured) {
                    setSurfaceConstraintsToScreenSize();
                }
                attachToReactInstanceManager();
            }
        } finally {
            Systrace.endSection(0L);
        }
    }

    private void setSurfaceConstraintsToScreenSize() {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        this.mHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public int getWidthMeasureSpec() {
        return this.mWidthMeasureSpec;
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public int getHeightMeasureSpec() {
        return this.mHeightMeasureSpec;
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public void setShouldLogContentAppeared(boolean shouldLogContentAppeared) {
        this.mShouldLogContentAppeared = shouldLogContentAppeared;
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public AtomicInteger getState() {
        return this.mState;
    }

    private void updateRootLayoutSpecs(boolean measureSpecsChanged, int widthMeasureSpec, int heightMeasureSpec) {
        UIManager uiManager;
        int offsetX;
        int offsetY;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!hasActiveReactInstance()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            FLog.w(TAG, "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        boolean isFabricEnabled = isFabric();
        if (isFabricEnabled && !isRootViewTagSet()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            FLog.e(TAG, "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext reactApplicationContext = getCurrentReactContext();
        if (reactApplicationContext != null && (uiManager = UIManagerHelper.getUIManager(reactApplicationContext, 2)) != null) {
            if (!isFabricEnabled) {
                offsetX = 0;
                offsetY = 0;
            } else {
                Point viewportOffset = RootViewUtil.getViewportOffset(this);
                int offsetX2 = viewportOffset.x;
                int offsetY2 = viewportOffset.y;
                offsetX = offsetX2;
                offsetY = offsetY2;
            }
            if (measureSpecsChanged || offsetX != this.mLastOffsetX || offsetY != this.mLastOffsetY) {
                uiManager.updateRootLayoutSpecs(getRootViewTag(), widthMeasureSpec, heightMeasureSpec, offsetX, offsetY);
            }
            this.mLastOffsetX = offsetX;
            this.mLastOffsetY = offsetY;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    public void unmountReactApplication() {
        UiThreadUtil.assertOnUiThread();
        if (this.mReactInstanceManager != null && this.mIsAttachedToInstance) {
            this.mReactInstanceManager.detachRootView(this);
            this.mIsAttachedToInstance = false;
        }
        this.mReactInstanceManager = null;
        this.mShouldLogContentAppeared = false;
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public void onStage(int stage) {
        switch (stage) {
            case 101:
                onAttachedToReactInstance();
                break;
        }
    }

    public void onAttachedToReactInstance() {
        this.mJSTouchDispatcher = new JSTouchDispatcher(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.mJSPointerDispatcher = new JSPointerDispatcher(this);
        }
        if (ReactNativeFeatureFlags.enableKeyEvents()) {
            this.mJSKeyDispatcher = new JSKeyDispatcher();
        }
        if (this.mRootViewEventListener != null) {
            this.mRootViewEventListener.onAttachedToReactInstance(this);
        }
    }

    public void setEventListener(ReactRootViewEventListener eventListener) {
        this.mRootViewEventListener = eventListener;
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public String getJSModuleName() {
        return (String) Assertions.assertNotNull(this.mJSModuleName);
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public Bundle getAppProperties() {
        return this.mAppProperties;
    }

    public void setAppProperties(Bundle appProperties) {
        UiThreadUtil.assertOnUiThread();
        this.mAppProperties = appProperties;
        if (isRootViewTagSet()) {
            runApplication();
        }
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public void runApplication() {
        Systrace.beginSection(0L, "ReactRootView.runApplication");
        try {
            if (hasActiveReactInstance() && isViewAttachedToReactInstance()) {
                ReactContext reactContext = getCurrentReactContext();
                if (reactContext == null) {
                    return;
                }
                CatalystInstance catalystInstance = reactContext.getCatalystInstance();
                String jsAppModuleName = getJSModuleName();
                if (this.mWasMeasured) {
                    updateRootLayoutSpecs(true, this.mWidthMeasureSpec, this.mHeightMeasureSpec);
                }
                WritableNativeMap appParams = new WritableNativeMap();
                appParams.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    appParams.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.mShouldLogContentAppeared = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jsAppModuleName, appParams);
            }
        } finally {
            Systrace.endSection(0L);
        }
    }

    @VisibleForTesting
    void simulateCheckForKeyboardForTesting() {
        getCustomGlobalLayoutListener().checkForKeyboardEvents();
    }

    private CustomGlobalLayoutListener getCustomGlobalLayoutListener() {
        if (this.mCustomGlobalLayoutListener == null) {
            this.mCustomGlobalLayoutListener = new CustomGlobalLayoutListener();
        }
        return this.mCustomGlobalLayoutListener;
    }

    private void attachToReactInstanceManager() {
        Systrace.beginSection(0L, "attachToReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (this.mIsAttachedToInstance) {
                return;
            }
            this.mIsAttachedToInstance = true;
            ((ReactInstanceManager) Assertions.assertNotNull(this.mReactInstanceManager)).attachRootView(this);
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            Systrace.endSection(0L);
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        Assertions.assertCondition(!this.mIsAttachedToInstance, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public int getRootViewTag() {
        return this.mRootViewTag;
    }

    private boolean isRootViewTagSet() {
        return (this.mRootViewTag == 0 || this.mRootViewTag == -1) ? false : true;
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public void setRootViewTag(int rootViewTag) {
        this.mRootViewTag = rootViewTag;
    }

    @Override // com.facebook.react.uimanager.RootView
    public void handleException(Throwable t) {
        if (!hasActiveReactContext()) {
            throw new RuntimeException(t);
        }
        Exception e = new IllegalViewOperationException(t.getMessage(), this, t);
        getCurrentReactContext().handleException(e);
    }

    @Deprecated
    public void setIsFabric(boolean isFabric) {
    }

    @Override // com.facebook.react.uimanager.ReactRoot
    public int getUIManagerType() {
        return 2;
    }

    public ReactInstanceManager getReactInstanceManager() {
        return this.mReactInstanceManager;
    }

    void sendEvent(String eventName, WritableMap params) {
        if (hasActiveReactInstance()) {
            getCurrentReactContext().emitDeviceEvent(eventName, params);
        }
    }

    public boolean hasActiveReactInstance() {
        return this.mReactInstanceManager != null;
    }

    public boolean hasActiveReactContext() {
        return (this.mReactInstanceManager == null || this.mReactInstanceManager.getCurrentReactContext() == null) ? false : true;
    }

    public ReactContext getCurrentReactContext() {
        if (this.mReactInstanceManager == null) {
            return null;
        }
        return this.mReactInstanceManager.getCurrentReactContext();
    }

    public boolean isViewAttachedToReactInstance() {
        return this.mIsAttachedToInstance;
    }

    private class CustomGlobalLayoutListener implements ViewTreeObserver.OnGlobalLayoutListener {
        private final Rect mVisibleViewArea;
        private boolean mKeyboardIsVisible = false;
        private int mKeyboardHeight = 0;
        private int mDeviceRotation = 0;

        CustomGlobalLayoutListener() {
            DisplayMetricsHolder.initDisplayMetricsIfNotInitialized(ReactRootView.this.getContext().getApplicationContext());
            this.mVisibleViewArea = new Rect();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ReactRootView.this.hasActiveReactContext() || !ReactRootView.this.isViewAttachedToReactInstance()) {
                return;
            }
            checkForKeyboardEvents();
            checkForDeviceOrientationChanges();
            checkForDeviceDimensionsChanges();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void checkForKeyboardEvents() {
            int screenY;
            ReactRootView.this.getRootView().getWindowVisibleDisplayFrame(this.mVisibleViewArea);
            WindowInsetsCompat rootInsets = ViewCompat.getRootWindowInsets(ReactRootView.this.getRootView());
            if (rootInsets == null) {
                return;
            }
            boolean keyboardIsVisible = rootInsets.isVisible(WindowInsetsCompat.Type.ime());
            Insets barInsets = rootInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            if (!keyboardIsVisible) {
                if (this.mKeyboardIsVisible) {
                    this.mKeyboardIsVisible = false;
                    this.mKeyboardHeight = 0;
                    ReactRootView.this.sendEvent("keyboardDidHide", createKeyboardEventPayload(PixelUtil.toDIPFromPixel(this.mVisibleViewArea.bottom + barInsets.bottom), 0.0d, PixelUtil.toDIPFromPixel(this.mVisibleViewArea.width()), 0.0d));
                    return;
                }
                return;
            }
            Insets imeInsets = rootInsets.getInsets(WindowInsetsCompat.Type.ime());
            int height = imeInsets.bottom - barInsets.bottom;
            if (!this.mKeyboardIsVisible || height != this.mKeyboardHeight) {
                this.mKeyboardIsVisible = true;
                this.mKeyboardHeight = height;
                ViewGroup.LayoutParams rootLayoutParams = ReactRootView.this.getRootView().getLayoutParams();
                Assertions.assertCondition(rootLayoutParams instanceof WindowManager.LayoutParams);
                int softInputMode = ((WindowManager.LayoutParams) rootLayoutParams).softInputMode;
                Rect rect = this.mVisibleViewArea;
                if (softInputMode == 48) {
                    screenY = rect.bottom - height;
                } else {
                    screenY = rect.bottom;
                }
                ReactRootView.this.sendEvent("keyboardDidShow", createKeyboardEventPayload(PixelUtil.toDIPFromPixel(screenY), PixelUtil.toDIPFromPixel(this.mVisibleViewArea.left), PixelUtil.toDIPFromPixel(this.mVisibleViewArea.width()), PixelUtil.toDIPFromPixel(height)));
            }
        }

        private void checkForDeviceOrientationChanges() {
            int rotation = ((WindowManager) ReactRootView.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.mDeviceRotation == rotation) {
                return;
            }
            this.mDeviceRotation = rotation;
            DisplayMetricsHolder.initDisplayMetrics(ReactRootView.this.getContext().getApplicationContext());
            emitOrientationChanged(rotation);
        }

        private void checkForDeviceDimensionsChanges() {
            emitUpdateDimensionsEvent();
        }

        private void emitOrientationChanged(int newRotation) {
            String name;
            double rotationDegrees;
            boolean isLandscape = false;
            switch (newRotation) {
                case 0:
                    name = "portrait-primary";
                    rotationDegrees = 0.0d;
                    break;
                case 1:
                    name = "landscape-primary";
                    rotationDegrees = -90.0d;
                    isLandscape = true;
                    break;
                case 2:
                    name = "portrait-secondary";
                    rotationDegrees = 180.0d;
                    break;
                case 3:
                    name = "landscape-secondary";
                    rotationDegrees = 90.0d;
                    isLandscape = true;
                    break;
                default:
                    return;
            }
            WritableMap map = Arguments.createMap();
            map.putString("name", name);
            map.putDouble("rotationDegrees", rotationDegrees);
            map.putBoolean("isLandscape", isLandscape);
            ReactRootView.this.sendEvent("namedOrientationDidChange", map);
        }

        private void emitUpdateDimensionsEvent() {
            DeviceInfoModule deviceInfo;
            ReactContext reactContext = ReactRootView.this.getCurrentReactContext();
            if (reactContext != null && (deviceInfo = (DeviceInfoModule) reactContext.getNativeModule(DeviceInfoModule.class)) != null) {
                deviceInfo.emitUpdateDimensionsEvent();
            }
        }

        private WritableMap createKeyboardEventPayload(double screenY, double screenX, double width, double height) {
            WritableMap keyboardEventParams = Arguments.createMap();
            WritableMap endCoordinates = Arguments.createMap();
            endCoordinates.putDouble(ViewProps.HEIGHT, height);
            endCoordinates.putDouble("screenX", screenX);
            endCoordinates.putDouble(ViewProps.WIDTH, width);
            endCoordinates.putDouble("screenY", screenY);
            keyboardEventParams.putMap("endCoordinates", endCoordinates);
            keyboardEventParams.putString("easing", "keyboard");
            keyboardEventParams.putDouble("duration", 0.0d);
            return keyboardEventParams;
        }
    }
}
