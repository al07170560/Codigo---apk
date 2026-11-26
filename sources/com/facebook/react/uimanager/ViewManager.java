package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.touch.ReactInterceptingViewGroup;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.yoga.YogaMeasureMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewManager<T extends View, C extends ReactShadowNode> extends BaseJavaModule {
    private static final String TAG = "ViewManager";
    private ViewManagerDelegate<T> mDelegate;
    private Map<Integer, Stack<T>> mRecyclableViews;

    protected abstract T createViewInstance(ThemedReactContext themedReactContext);

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public abstract Class<? extends C> getShadowNodeClass();

    protected abstract T prepareToRecycleView(ThemedReactContext themedReactContext, T t);

    public abstract void updateExtraData(T t, Object obj);

    public ViewManager() {
        super(null);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    public ViewManager(ReactApplicationContext reactContext) {
        super(reactContext);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    protected void setupViewRecycling() {
        if (ReactNativeFeatureFlags.enableViewRecycling()) {
            this.mRecyclableViews = new HashMap();
        }
    }

    private Stack<T> getRecyclableViewStack(int surfaceId, boolean create) {
        if (this.mRecyclableViews == null) {
            return null;
        }
        if (create && !this.mRecyclableViews.containsKey(Integer.valueOf(surfaceId))) {
            this.mRecyclableViews.put(Integer.valueOf(surfaceId), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(surfaceId));
    }

    public void updateProperties(T viewToUpdate, ReactStylesDiffMap props) {
        ViewManagerDelegate<T> delegate = getOrCreateViewManagerDelegate();
        Iterator<Map.Entry<String, Object>> iterator = props.getBackingMap().getEntryIterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Object> entry = iterator.next();
            delegate.kotlinCompat$setProperty(viewToUpdate, entry.getKey(), entry.getValue());
        }
        onAfterUpdateTransaction(viewToUpdate);
    }

    protected ViewManagerDelegate<T> getDelegate() {
        if (this instanceof ViewManagerWithGeneratedInterface) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("ViewManager using codegen must override getDelegate method (name: " + getName() + ")."));
        }
        return new ViewManagerPropertyUpdater.GenericViewManagerDelegate(this);
    }

    private ViewManagerDelegate<T> getOrCreateViewManagerDelegate() {
        ViewManagerDelegate<T> delegate = this.mDelegate;
        if (delegate == null) {
            ViewManagerDelegate<T> delegate2 = getDelegate();
            this.mDelegate = delegate2;
            return delegate2;
        }
        return delegate;
    }

    public T createView(int i, ThemedReactContext themedReactContext, ReactStylesDiffMap reactStylesDiffMap, StateWrapper stateWrapper, JSResponderHandler jSResponderHandler) {
        T t = (T) createViewInstance(i, themedReactContext, reactStylesDiffMap, stateWrapper);
        if (t instanceof ReactInterceptingViewGroup) {
            ((ReactInterceptingViewGroup) t).setOnInterceptTouchEventListener(jSResponderHandler);
        }
        return t;
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return (C) createShadowNodeInstance();
    }

    protected T createViewInstance(int i, ThemedReactContext themedReactContext, ReactStylesDiffMap reactStylesDiffMap, StateWrapper stateWrapper) {
        T t;
        Object objUpdateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(themedReactContext.getSurfaceId(), true);
        if (recyclableViewStack != null && !recyclableViewStack.empty()) {
            T tPop = recyclableViewStack.pop();
            if (ReactNativeFeatureFlags.enableViewRecycling() && tPop.getParent() != null) {
                ((ViewGroup) tPop.getParent()).removeView(tPop);
            }
            t = (T) recycleView(themedReactContext, tPop);
        } else {
            t = (T) createViewInstance(themedReactContext);
        }
        t.setId(i);
        addEventEmitters(themedReactContext, t);
        if (reactStylesDiffMap != null) {
            updateProperties(t, reactStylesDiffMap);
        }
        if (stateWrapper != null && (objUpdateState = updateState(t, reactStylesDiffMap, stateWrapper)) != null) {
            updateExtraData(t, objUpdateState);
        }
        return t;
    }

    public void onDropViewInstance(T t) {
        View viewPrepareToRecycleView;
        Context context = t.getContext();
        if (context == null) {
            FLog.e(TAG, "onDropViewInstance: view [" + t.getId() + "] has a null context");
            return;
        }
        if (!(context instanceof ThemedReactContext)) {
            FLog.e(TAG, "onDropViewInstance: view [" + t.getId() + "] has a context that is not a ThemedReactContext: " + context);
            return;
        }
        ThemedReactContext themedReactContext = (ThemedReactContext) context;
        Stack<T> recyclableViewStack = getRecyclableViewStack(themedReactContext.getSurfaceId(), false);
        if (recyclableViewStack != null && (viewPrepareToRecycleView = prepareToRecycleView(themedReactContext, t)) != null) {
            recyclableViewStack.push(viewPrepareToRecycleView);
        }
    }

    protected T recycleView(ThemedReactContext reactContext, T view) {
        return view;
    }

    protected void addEventEmitters(ThemedReactContext reactContext, T view) {
    }

    protected void onAfterUpdateTransaction(T view) {
    }

    @Deprecated
    public void receiveCommand(T view, int commandId, ReadableArray args) {
    }

    public void receiveCommand(T view, String commandId, ReadableArray args) {
        getOrCreateViewManagerDelegate().kotlinCompat$receiveCommand(view, commandId, args);
    }

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    public Map<String, String> getNativeProps() {
        if (ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE && ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            return ViewManagerPropertyUpdater.getNativeProps(getClass(), null);
        }
        return ViewManagerPropertyUpdater.getNativeProps(getClass(), getShadowNodeClass());
    }

    public Object updateState(T view, ReactStylesDiffMap props, StateWrapper stateWrapper) {
        return null;
    }

    public long measure(Context context, ReadableMap localData, ReadableMap props, ReadableMap state, float width, YogaMeasureMode widthMode, float height, YogaMeasureMode heightMode, float[] attachmentsPositions) {
        return 0L;
    }

    public void setPadding(T view, int left, int top, int right, int bottom) {
    }

    public void onSurfaceStopped(int surfaceId) {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews.remove(Integer.valueOf(surfaceId));
        }
    }

    void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap();
        }
    }

    @UnstableReactNativeAPI
    public void experimental_prefetchResources(int surfaceId, ThemedReactContext reactContext, MapBuffer params) {
    }

    @UnstableReactNativeAPI
    protected boolean experimental_isPrefetchingEnabled() {
        return ReactNativeFeatureFlags.enableImagePrefetchingAndroid();
    }
}
