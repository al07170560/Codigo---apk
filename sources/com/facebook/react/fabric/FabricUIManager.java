package com.facebook.react.fabric;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.fabric.internal.interop.InteropUIBlockListener;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import com.facebook.react.fabric.mounting.LayoutMetricsConversions;
import com.facebook.react.fabric.mounting.MountItemDispatcher;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.fabric.mounting.mountitems.BatchMountItem;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItemFactory;
import com.facebook.react.fabric.mounting.mountitems.PrefetchResourcesMountItem;
import com.facebook.react.fabric.mounting.mountitems.PullTransactionMountItem;
import com.facebook.react.fabric.mounting.mountitems.SynchronousMountItem;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.internal.interop.InteropEventEmitter;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.GuardedFrameCallback;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactRoot;
import com.facebook.react.uimanager.ReactRootViewTagGenerator;
import com.facebook.react.uimanager.RootViewUtil;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewManagerPropertyUpdater;
import com.facebook.react.uimanager.ViewManagerRegistry;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.BatchEventDispatchedListener;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.FabricEventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.SynchronousEventReceiver;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.ReactTextViewManagerCallback;
import com.facebook.react.views.text.ReactTypefaceUtils;
import com.facebook.react.views.text.TextEffectRegistry;
import com.facebook.react.views.text.TextLayoutManager;
import com.facebook.yoga.YogaMeasureMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FabricUIManager implements UIManager, LifecycleEventListener, UIBlockViewResolver, SynchronousEventReceiver {
    private final BatchEventDispatchedListener mBatchEventDispatchedListener;
    private FabricUIManagerBinding mBinding;
    public DevToolsReactPerfLogger mDevToolsReactPerfLogger;
    private final DispatchUIFrameCallback mDispatchUIFrameCallback;
    private final FabricEventDispatcher mEventDispatcher;
    private InteropUIBlockListener mInteropUIBlockListener;
    private final MountItemDispatcher mMountItemDispatcher;
    private final MountingManager mMountingManager;
    private final ReactApplicationContext mReactApplicationContext;
    private final ViewManagerRegistry mViewManagerRegistry;
    private ViewTransitionSnapshotManager mViewTransitionSnapshotManager;
    public static final String TAG = FabricUIManager.class.getSimpleName();
    public static final boolean IS_DEVELOPMENT_ENVIRONMENT = false;
    private static final DevToolsReactPerfLogger.DevToolsReactPerfLoggerListener FABRIC_PERF_LOGGER = new DevToolsReactPerfLogger.DevToolsReactPerfLoggerListener() { // from class: com.facebook.react.fabric.FabricUIManager$$ExternalSyntheticLambda0
        @Override // com.facebook.react.fabric.DevToolsReactPerfLogger.DevToolsReactPerfLoggerListener
        public final void onFabricCommitEnd(DevToolsReactPerfLogger.FabricCommitPoint fabricCommitPoint) {
            FabricUIManager.lambda$static$0(fabricCommitPoint);
        }
    };
    private final TextEffectRegistry mTextEffectRegistry = new TextEffectRegistry();
    private final List<UIManagerListener> mListeners = new CopyOnWriteArrayList();
    private boolean mMountNotificationScheduled = false;
    private List<Integer> mSurfaceIdsWithPendingMountNotification = new ArrayList();
    private final Set<SynchronousEvent> mSynchronousEvents = new HashSet();
    private final ConcurrentLinkedQueue<Integer> mPendingReactRevisionMerges = new ConcurrentLinkedQueue<>();
    private volatile boolean mDestroyed = false;
    private boolean mDriveCxxAnimations = false;
    private long mDispatchViewUpdatesTime = 0;
    private long mCommitStartTime = 0;
    private long mLayoutTime = 0;
    private long mFinishTransactionTime = 0;
    private long mFinishTransactionCPPTime = 0;
    private int mCurrentSynchronousCommitNumber = 10000;
    private final MountingManager.MountItemExecutor mMountItemExecutor = new MountingManager.MountItemExecutor() { // from class: com.facebook.react.fabric.FabricUIManager.1
        @Override // com.facebook.react.fabric.mounting.MountingManager.MountItemExecutor
        public void executeItems(Queue<MountItem> items) {
            FabricUIManager.this.mMountItemDispatcher.dispatchMountItems(items);
        }
    };

    static {
        FabricSoLoader.staticInit();
    }

    static /* synthetic */ void lambda$static$0(DevToolsReactPerfLogger.FabricCommitPoint commitPoint) {
        long commitDuration = commitPoint.getCommitDuration();
        long layoutDuration = commitPoint.getLayoutDuration();
        long diffDuration = commitPoint.getDiffDuration();
        long transactionEndDuration = commitPoint.getTransactionEndDuration();
        long batchExecutionDuration = commitPoint.getBatchExecutionDuration();
        DevToolsReactPerfLogger.streamingCommitStats.add(commitDuration);
        DevToolsReactPerfLogger.streamingLayoutStats.add(layoutDuration);
        DevToolsReactPerfLogger.streamingDiffStats.add(diffDuration);
        DevToolsReactPerfLogger.streamingTransactionEndStats.add(transactionEndDuration);
        DevToolsReactPerfLogger.streamingBatchExecutionStats.add(batchExecutionDuration);
        FLog.i(TAG, "Statistics of Fabric commit #%d:\n - Total commit time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Layout time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Diffing time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - FinishTransaction (Diffing + JNI serialization): %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Mounting: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n", Long.valueOf(commitPoint.getCommitNumber()), Long.valueOf(commitDuration), Double.valueOf(DevToolsReactPerfLogger.streamingCommitStats.getAverage()), Double.valueOf(DevToolsReactPerfLogger.streamingCommitStats.getMedian()), Long.valueOf(DevToolsReactPerfLogger.streamingCommitStats.getMax()), Long.valueOf(layoutDuration), Double.valueOf(DevToolsReactPerfLogger.streamingLayoutStats.getAverage()), Double.valueOf(DevToolsReactPerfLogger.streamingLayoutStats.getMedian()), Long.valueOf(DevToolsReactPerfLogger.streamingLayoutStats.getMax()), Long.valueOf(diffDuration), Double.valueOf(DevToolsReactPerfLogger.streamingDiffStats.getAverage()), Double.valueOf(DevToolsReactPerfLogger.streamingDiffStats.getMedian()), Long.valueOf(DevToolsReactPerfLogger.streamingDiffStats.getMax()), Long.valueOf(transactionEndDuration), Double.valueOf(DevToolsReactPerfLogger.streamingTransactionEndStats.getAverage()), Double.valueOf(DevToolsReactPerfLogger.streamingTransactionEndStats.getMedian()), Long.valueOf(DevToolsReactPerfLogger.streamingTransactionEndStats.getMax()), Long.valueOf(batchExecutionDuration), Double.valueOf(DevToolsReactPerfLogger.streamingBatchExecutionStats.getAverage()), Double.valueOf(DevToolsReactPerfLogger.streamingBatchExecutionStats.getMedian()), Long.valueOf(DevToolsReactPerfLogger.streamingBatchExecutionStats.getMax()));
    }

    public FabricUIManager(ReactApplicationContext reactContext, ViewManagerRegistry viewManagerRegistry, BatchEventDispatchedListener batchEventDispatchedListener) {
        this.mDispatchUIFrameCallback = new DispatchUIFrameCallback(reactContext);
        this.mReactApplicationContext = reactContext;
        this.mMountingManager = new MountingManager(viewManagerRegistry, this.mMountItemExecutor);
        this.mMountItemDispatcher = new MountItemDispatcher(this.mMountingManager, new MountItemDispatchListener());
        this.mEventDispatcher = new FabricEventDispatcher(reactContext, new FabricEventEmitter(this));
        this.mBatchEventDispatchedListener = batchEventDispatchedListener;
        this.mReactApplicationContext.addLifecycleEventListener(this);
        this.mViewManagerRegistry = viewManagerRegistry;
        this.mReactApplicationContext.registerComponentCallbacks(viewManagerRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public <T extends View> int addRootView(T rootView, WritableMap writableMap) {
        ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException("Do not call addRootView in Fabric; it is unsupported. Call startSurface instead."));
        ReactRoot reactRootView = (ReactRoot) rootView;
        int rootTag = reactRootView.getRootViewTag();
        ThemedReactContext reactContext = new ThemedReactContext(this.mReactApplicationContext, rootView.getContext(), reactRootView.getSurfaceID(), rootTag);
        this.mMountingManager.startSurface(rootTag, reactContext, rootView);
        String moduleName = reactRootView.getJSModuleName();
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            FLog.d(TAG, "Starting surface for module: %s and reactTag: %d", moduleName, Integer.valueOf(rootTag));
        }
        Assertions.assertNotNull(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurface(rootTag, moduleName, (NativeMap) writableMap);
        return rootTag;
    }

    public Integer findNextFocusableElement(int parentTag, int focusedTag, int direction) {
        int generalizedDirection;
        if (this.mBinding == null) {
            return null;
        }
        switch (direction) {
            case 1:
                generalizedDirection = 5;
                break;
            case 2:
                generalizedDirection = 4;
                break;
            case 17:
                generalizedDirection = 3;
                break;
            case 33:
                generalizedDirection = 1;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                generalizedDirection = 2;
                break;
            case 130:
                generalizedDirection = 0;
                break;
            default:
                return null;
        }
        int serializedNextFocusableNodeMetrics = this.mBinding.findNextFocusableElement(parentTag, focusedTag, generalizedDirection);
        if (serializedNextFocusableNodeMetrics == -1) {
            return null;
        }
        return Integer.valueOf(serializedNextFocusableNodeMetrics);
    }

    public int[] getRelativeAncestorList(int rootTag, int childTag) {
        if (this.mBinding != null) {
            return this.mBinding.getRelativeAncestorList(rootTag, childTag);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T rootView, String moduleName, WritableMap writableMap, int widthMeasureSpec, int heightMeasureSpec) {
        int rootTag = ((ReactRoot) rootView).getRootViewTag();
        Context context = rootView.getContext();
        ThemedReactContext reactContext = new ThemedReactContext(this.mReactApplicationContext, context, moduleName, rootTag);
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            FLog.d(TAG, "Starting surface for module: %s and reactTag: %d", moduleName, Integer.valueOf(rootTag));
        }
        this.mMountingManager.startSurface(rootTag, reactContext, rootView);
        Point viewportOffset = UiThreadUtil.isOnUiThread() ? RootViewUtil.getViewportOffset(rootView) : new Point(0, 0);
        Assertions.assertNotNull(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithConstraints(rootTag, moduleName, (NativeMap) writableMap, LayoutMetricsConversions.getMinSize(widthMeasureSpec), LayoutMetricsConversions.getMaxSize(widthMeasureSpec), LayoutMetricsConversions.getMinSize(heightMeasureSpec), LayoutMetricsConversions.getMaxSize(heightMeasureSpec), viewportOffset.x, viewportOffset.y, I18nUtil.getInstance().isRTL(context), I18nUtil.getInstance().doLeftAndRightSwapInRTL(context));
        return rootTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startSurface(SurfaceHandlerBinding surfaceHandler, Context context, View view) {
        int rootTag;
        if (view instanceof ReactRoot) {
            rootTag = ((ReactRoot) view).getRootViewTag();
        } else {
            rootTag = ReactRootViewTagGenerator.getNextRootViewTag();
        }
        ThemedReactContext reactContext = new ThemedReactContext(this.mReactApplicationContext, context, surfaceHandler.getModuleName(), rootTag);
        this.mMountingManager.startSurface(rootTag, reactContext, view);
        Assertions.assertNotNull(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithSurfaceHandler(rootTag, surfaceHandler, view != 0);
    }

    public void attachRootView(SurfaceHandlerBinding surfaceHandler, View rootView) {
        ThemedReactContext reactContext = new ThemedReactContext(this.mReactApplicationContext, rootView.getContext(), surfaceHandler.getModuleName(), surfaceHandler.getSurfaceId());
        this.mMountingManager.attachRootView(surfaceHandler.getSurfaceId(), rootView, reactContext);
        surfaceHandler.setMountable(true);
    }

    public void stopSurface(SurfaceHandlerBinding surfaceHandler) {
        if (!surfaceHandler.isRunning()) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to stop surface that hasn't started yet"));
            return;
        }
        this.mMountingManager.stopSurface(surfaceHandler.getSurfaceId());
        Assertions.assertNotNull(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurfaceWithSurfaceHandler(surfaceHandler);
    }

    public void onRequestEventBeat() {
        this.mEventDispatcher.dispatchAllEvents();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int surfaceID) {
        this.mMountingManager.stopSurface(surfaceID);
        Assertions.assertNotNull(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurface(surfaceID);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void initialize() {
        this.mEventDispatcher.addBatchEventDispatchedListener(this.mBatchEventDispatchedListener);
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            this.mDevToolsReactPerfLogger = new DevToolsReactPerfLogger();
            this.mDevToolsReactPerfLogger.addDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.addFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (!ReactBuildConfig.UNSTABLE_REMOVE_LEGACY_COMPONENT_INTEROP && ReactNativeNewArchitectureFeatureFlags.useFabricInterop()) {
            InteropEventEmitter interopEventEmitter = new InteropEventEmitter(this.mReactApplicationContext);
            this.mReactApplicationContext.internal_registerInteropModule(RCTEventEmitter.class, interopEventEmitter);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void invalidate() {
        FLog.i(TAG, "FabricUIManager.invalidate");
        if (this.mDevToolsReactPerfLogger != null) {
            this.mDevToolsReactPerfLogger.removeDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.removeFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (this.mDestroyed) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Cannot double-destroy FabricUIManager"));
            return;
        }
        this.mDestroyed = true;
        this.mEventDispatcher.removeBatchEventDispatchedListener(this.mBatchEventDispatchedListener);
        this.mEventDispatcher.invalidate();
        this.mReactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        this.mViewManagerRegistry.invalidate();
        this.mReactApplicationContext.removeLifecycleEventListener(this);
        onHostPause();
        if (this.mBinding != null) {
            this.mBinding.unregister();
        }
        this.mBinding = null;
        ViewManagerPropertyUpdater.clear();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int surfaceId, int reactTag) {
        SurfaceMountingManager surfaceMountingManager = this.mMountingManager.getSurfaceManager(surfaceId);
        if (surfaceMountingManager != null) {
            surfaceMountingManager.markActiveTouchForTag(reactTag);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int surfaceId, int reactTag) {
        SurfaceMountingManager surfaceMountingManager = this.mMountingManager.getSurfaceManager(surfaceId);
        if (surfaceMountingManager != null) {
            surfaceMountingManager.sweepActiveTouchForTag(reactTag);
        }
    }

    public void addUIBlock(UIBlock block) {
        if (!ReactBuildConfig.UNSTABLE_REMOVE_LEGACY_COMPONENT_INTEROP && ReactNativeNewArchitectureFeatureFlags.useFabricInterop()) {
            InteropUIBlockListener listener = getInteropUIBlockListener();
            listener.addUIBlock(block);
        }
    }

    public void prependUIBlock(UIBlock block) {
        if (!ReactBuildConfig.UNSTABLE_REMOVE_LEGACY_COMPONENT_INTEROP && ReactNativeNewArchitectureFeatureFlags.useFabricInterop()) {
            InteropUIBlockListener listener = getInteropUIBlockListener();
            listener.prependUIBlock(block);
        }
    }

    private InteropUIBlockListener getInteropUIBlockListener() {
        if (this.mInteropUIBlockListener == null) {
            this.mInteropUIBlockListener = new InteropUIBlockListener();
            addUIManagerEventListener(this.mInteropUIBlockListener);
        }
        return this.mInteropUIBlockListener;
    }

    private NativeArray measureLines(ReadableMapBuffer attributedString, ReadableMapBuffer paragraphAttributes, float width, float height) {
        ReactTextViewManagerCallback reactTextViewManagerCallback;
        NativeModule nativeModule = this.mViewManagerRegistry.get("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int fontWeightAdjustment = ReactTypefaceUtils.getFontWeightAdjustment(this.mReactApplicationContext);
        float pixelFromDIP = PixelUtil.toPixelFromDIP(width);
        float pixelFromDIP2 = PixelUtil.toPixelFromDIP(height);
        if (nativeModule instanceof ReactTextViewManagerCallback) {
            reactTextViewManagerCallback = (ReactTextViewManagerCallback) nativeModule;
        } else {
            reactTextViewManagerCallback = null;
        }
        return (NativeArray) TextLayoutManager.measureLines(assets, fontWeightAdjustment, attributedString, paragraphAttributes, pixelFromDIP, pixelFromDIP2, reactTextViewManagerCallback, this.mTextEffectRegistry);
    }

    public Integer getColor(int surfaceId, String[] resourcePaths) {
        ThemedReactContext context = this.mMountingManager.getSurfaceManagerEnforced(surfaceId, "getColor").getContext();
        if (context == null) {
            return null;
        }
        for (String resourcePath : resourcePaths) {
            Integer color = ColorPropConverter.resolveResourcePath(context, resourcePath);
            if (color != null) {
                return color;
            }
        }
        return null;
    }

    public long measure(int surfaceId, String componentName, ReadableMap localData, ReadableMap props, ReadableMap state, float minWidth, float maxWidth, float minHeight, float maxHeight) {
        ReactContext context;
        if (surfaceId > 0) {
            SurfaceMountingManager surfaceMountingManager = this.mMountingManager.getSurfaceManagerEnforced(surfaceId, "measure");
            if (surfaceMountingManager.getIsStopped()) {
                return 0L;
            }
            ReactContext context2 = surfaceMountingManager.getContext();
            Assertions.assertNotNull(context2, "Context in SurfaceMountingManager is null. surfaceId: " + surfaceId);
            context = context2;
        } else {
            ReactContext context3 = this.mReactApplicationContext;
            context = context3;
        }
        return this.mMountingManager.measure(context, componentName, localData, props, state, LayoutMetricsConversions.getYogaSize(minWidth, maxWidth), LayoutMetricsConversions.getYogaMeasureMode(minWidth, maxWidth), LayoutMetricsConversions.getYogaSize(minHeight, maxHeight), LayoutMetricsConversions.getYogaMeasureMode(minHeight, maxHeight), null);
    }

    @UnstableReactNativeAPI
    public long measureText(ReadableMapBuffer attributedString, ReadableMapBuffer paragraphAttributes, float minWidth, float maxWidth, float minHeight, float maxHeight, float[] attachmentsPositions) {
        ReactTextViewManagerCallback reactTextViewManagerCallback;
        NativeModule nativeModule = this.mViewManagerRegistry.get("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int fontWeightAdjustment = ReactTypefaceUtils.getFontWeightAdjustment(this.mReactApplicationContext);
        float yogaSize = LayoutMetricsConversions.getYogaSize(minWidth, maxWidth);
        YogaMeasureMode yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(minWidth, maxWidth);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(minHeight, maxHeight);
        YogaMeasureMode yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(minHeight, maxHeight);
        if (nativeModule instanceof ReactTextViewManagerCallback) {
            reactTextViewManagerCallback = (ReactTextViewManagerCallback) nativeModule;
        } else {
            reactTextViewManagerCallback = null;
        }
        return TextLayoutManager.measureText(assets, fontWeightAdjustment, attributedString, paragraphAttributes, yogaSize, yogaMeasureMode, yogaSize2, yogaMeasureMode2, reactTextViewManagerCallback, attachmentsPositions, this.mTextEffectRegistry);
    }

    @UnstableReactNativeAPI
    public PreparedLayout prepareTextLayout(ReadableMapBuffer attributedString, ReadableMapBuffer paragraphAttributes, float minWidth, float maxWidth, float minHeight, float maxHeight) {
        ReactTextViewManagerCallback reactTextViewManagerCallback;
        NativeModule nativeModule = this.mViewManagerRegistry.get("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int fontWeightAdjustment = ReactTypefaceUtils.getFontWeightAdjustment(this.mReactApplicationContext);
        float yogaSize = LayoutMetricsConversions.getYogaSize(minWidth, maxWidth);
        YogaMeasureMode yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(minWidth, maxWidth);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(minHeight, maxHeight);
        YogaMeasureMode yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(minHeight, maxHeight);
        if (nativeModule instanceof ReactTextViewManagerCallback) {
            reactTextViewManagerCallback = (ReactTextViewManagerCallback) nativeModule;
        } else {
            reactTextViewManagerCallback = null;
        }
        return TextLayoutManager.createPreparedLayout(assets, fontWeightAdjustment, attributedString, paragraphAttributes, yogaSize, yogaMeasureMode, yogaSize2, yogaMeasureMode2, reactTextViewManagerCallback, this.mTextEffectRegistry);
    }

    @UnstableReactNativeAPI
    public PreparedLayout reusePreparedLayoutWithNewReactTags(PreparedLayout preparedLayout, int[] reactTags) {
        return new PreparedLayout(preparedLayout.getLayout(), preparedLayout.getMaximumNumberOfLines(), preparedLayout.getVerticalOffset(), reactTags, preparedLayout.getTextBreakStrategy(), preparedLayout.getJustificationMode());
    }

    @UnstableReactNativeAPI
    public float[] measurePreparedLayout(PreparedLayout preparedLayout, float minWidth, float maxWidth, float minHeight, float maxHeight) {
        return TextLayoutManager.measurePreparedLayout(preparedLayout, LayoutMetricsConversions.getYogaSize(minWidth, maxWidth), LayoutMetricsConversions.getYogaMeasureMode(minWidth, maxWidth), LayoutMetricsConversions.getYogaSize(minHeight, maxHeight), LayoutMetricsConversions.getYogaMeasureMode(minHeight, maxHeight));
    }

    @UnstableReactNativeAPI
    public TextEffectRegistry getTextEffectRegistry() {
        return this.mTextEffectRegistry;
    }

    public boolean getThemeData(int surfaceId, float[] defaultTextInputPadding) {
        SurfaceMountingManager surfaceMountingManager = this.mMountingManager.getSurfaceManager(surfaceId);
        Context context = surfaceMountingManager != null ? surfaceMountingManager.getContext() : null;
        if (context == null) {
            FLog.w(TAG, "Couldn't get context for surfaceId %d in getThemeData", Integer.valueOf(surfaceId));
            return false;
        }
        float[] defaultTextInputPaddingForTheme = UIManagerHelper.getDefaultTextInputPadding(context);
        defaultTextInputPadding[0] = defaultTextInputPaddingForTheme[0];
        defaultTextInputPadding[1] = defaultTextInputPaddingForTheme[1];
        defaultTextInputPadding[2] = defaultTextInputPaddingForTheme[2];
        defaultTextInputPadding[3] = defaultTextInputPaddingForTheme[3];
        return true;
    }

    private long getEncodedScreenSizeWithoutVerticalInsets(int surfaceId) {
        ThemedReactContext context = this.mMountingManager.getSurfaceManagerEnforced(surfaceId, "getEncodedScreenSizeWithoutVerticalInsets").getContext();
        if (context == null) {
            FLog.w(TAG, "Couldn't get context from SurfaceMountingManager for surfaceId %d", Integer.valueOf(surfaceId));
            return 0L;
        }
        return DisplayMetricsHolder.getEncodedScreenSizeWithoutVerticalInsets(context.getCurrentActivity());
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener listener) {
        this.mListeners.add(listener);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener listener) {
        this.mListeners.remove(listener);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int reactTag, ReadableMap props) {
        UiThreadUtil.assertOnUiThread();
        int commitNumber = this.mCurrentSynchronousCommitNumber;
        this.mCurrentSynchronousCommitNumber = commitNumber + 1;
        MountItem synchronousMountItem = new SynchronousMountItem(reactTag, props);
        if (!this.mMountingManager.getViewExists(reactTag)) {
            this.mMountItemDispatcher.addMountItem(synchronousMountItem);
            return;
        }
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START, null, commitNumber);
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            FLog.d(TAG, "SynchronouslyUpdateViewOnUIThread for tag %d: %s", Integer.valueOf(reactTag), IS_DEVELOPMENT_ENVIRONMENT ? props.toHashMap().toString() : "<hidden>");
        }
        synchronousMountItem.execute(this.mMountingManager);
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END, null, commitNumber);
    }

    private void captureViewSnapshot(int reactTag, int surfaceId) {
        getViewTransitionSnapshotManager().captureViewSnapshot(reactTag, surfaceId);
    }

    private void setViewSnapshot(int sourceTag, int targetTag, int surfaceId) {
        getViewTransitionSnapshotManager().setViewSnapshot(sourceTag, targetTag);
    }

    private void clearPendingSnapshots() {
        getViewTransitionSnapshotManager().clearPendingSnapshots();
    }

    private synchronized ViewTransitionSnapshotManager getViewTransitionSnapshotManager() {
        if (this.mViewTransitionSnapshotManager == null) {
            this.mViewTransitionSnapshotManager = new ViewTransitionSnapshotManager(this, this.mMountingManager);
        }
        return this.mViewTransitionSnapshotManager;
    }

    private void preallocateView(int rootTag, int reactTag, String componentName, Object props, Object stateWrapper, boolean isLayoutable) {
        this.mMountItemDispatcher.addPreAllocateMountItem(MountItemFactory.createPreAllocateViewMountItem(rootTag, reactTag, componentName, (ReadableMap) props, (StateWrapper) stateWrapper, isLayoutable));
    }

    private void destroyUnmountedView(int surfaceId, int reactTag) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createDestroyViewMountItem(surfaceId, reactTag));
    }

    private boolean isOnMainThread() {
        return UiThreadUtil.isOnUiThread();
    }

    private MountItem createIntBufferBatchMountItem(int rootTag, int[] intBuffer, Object[] objBuffer, int commitNumber) {
        return MountItemFactory.createIntBufferBatchMountItem(rootTag, intBuffer == null ? new int[0] : intBuffer, objBuffer == null ? new Object[0] : objBuffer, commitNumber);
    }

    private void scheduleMountItem(MountItem mountItem, int commitNumber, long commitStartTime, long diffStartTime, long diffEndTime, long layoutStartTime, long layoutEndTime, long finishTransactionStartTime, long finishTransactionEndTime, int affectedLayoutNodesCount, boolean synchronous) {
        boolean shouldSchedule;
        long scheduleMountItemStartTime = SystemClock.uptimeMillis();
        boolean isBatchMountItem = mountItem instanceof BatchMountItem;
        if (isBatchMountItem) {
            BatchMountItem batchMountItem = (BatchMountItem) mountItem;
            Assertions.assertNotNull(batchMountItem, "BatchMountItem is null");
            boolean shouldSchedule2 = !batchMountItem.isBatchEmpty();
            shouldSchedule = shouldSchedule2;
        } else {
            shouldSchedule = mountItem != null;
        }
        for (UIManagerListener listener : this.mListeners) {
            listener.didScheduleMountItems(this);
        }
        if (isBatchMountItem != 0) {
            this.mCommitStartTime = commitStartTime;
            this.mLayoutTime = layoutEndTime - layoutStartTime;
            this.mFinishTransactionCPPTime = finishTransactionEndTime - finishTransactionStartTime;
            this.mFinishTransactionTime = scheduleMountItemStartTime - finishTransactionStartTime;
            this.mDispatchViewUpdatesTime = SystemClock.uptimeMillis();
        }
        if (shouldSchedule) {
            Assertions.assertNotNull(mountItem, "MountItem is null");
            if (synchronous) {
                if (this.mMountingManager.isWaitingForViewAttach(mountItem.getSurfaceId())) {
                    this.mMountItemDispatcher.addMountItem(mountItem);
                } else {
                    mountItem.execute(this.mMountingManager);
                }
            } else {
                this.mMountItemDispatcher.addMountItem(mountItem);
                if (UiThreadUtil.isOnUiThread()) {
                    Runnable runnable = new GuardedRunnable(this.mReactApplicationContext) { // from class: com.facebook.react.fabric.FabricUIManager.2
                        @Override // com.facebook.react.bridge.GuardedRunnable
                        public void runGuarded() {
                            FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                        }
                    };
                    runnable.run();
                }
            }
        }
        if (isBatchMountItem) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_START, null, commitNumber, commitStartTime);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START, null, commitNumber, finishTransactionStartTime);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END, null, commitNumber, finishTransactionEndTime);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_START, null, commitNumber, diffStartTime);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_END, null, commitNumber, diffEndTime);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_START, null, commitNumber, layoutStartTime);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_END, null, commitNumber, layoutEndTime);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES, null, commitNumber, layoutEndTime, affectedLayoutNodesCount);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_END, null, commitNumber);
        }
    }

    void onTransactionAvailable(int surfaceId) {
        FabricUIManagerBinding binding = this.mBinding;
        if (binding == null) {
            return;
        }
        this.mMountItemDispatcher.addMountItem(new PullTransactionMountItem(surfaceId, binding));
        if (UiThreadUtil.isOnUiThread()) {
            this.mMountItemDispatcher.tryDispatchMountItems();
        }
    }

    private void scheduleReactRevisionMerge(int surfaceId) {
        if (UiThreadUtil.isOnUiThread()) {
            if (this.mBinding != null) {
                this.mBinding.mergeReactRevision(surfaceId);
                return;
            }
            return;
        }
        this.mPendingReactRevisionMerges.add(Integer.valueOf(surfaceId));
    }

    @UnstableReactNativeAPI
    public void experimental_prefetchResources(int surfaceId, String componentName, ReadableMapBuffer params) {
        this.mMountItemDispatcher.addMountItem(new PrefetchResourcesMountItem(surfaceId, componentName, params));
    }

    void setBinding(FabricUIManagerBinding binding) {
        this.mBinding = binding;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int surfaceId, int widthMeasureSpec, int heightMeasureSpec, int offsetX, int offsetY) {
        boolean isRTL;
        boolean doLeftAndRightSwapInRTL;
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            FLog.d(TAG, "Updating Root Layout Specs for [%d]", Integer.valueOf(surfaceId));
        }
        SurfaceMountingManager surfaceMountingManager = this.mMountingManager.getSurfaceManager(surfaceId);
        if (surfaceMountingManager == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException("Cannot updateRootLayoutSpecs on surfaceId that does not exist: " + surfaceId));
            return;
        }
        Context context = surfaceMountingManager.getContext();
        if (context == null) {
            isRTL = false;
            doLeftAndRightSwapInRTL = false;
        } else {
            boolean isRTL2 = I18nUtil.getInstance().isRTL(context);
            boolean doLeftAndRightSwapInRTL2 = I18nUtil.getInstance().doLeftAndRightSwapInRTL(context);
            isRTL = isRTL2;
            doLeftAndRightSwapInRTL = doLeftAndRightSwapInRTL2;
        }
        Assertions.assertNotNull(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.setConstraints(surfaceId, LayoutMetricsConversions.getMinSize(widthMeasureSpec), LayoutMetricsConversions.getMaxSize(widthMeasureSpec), LayoutMetricsConversions.getMinSize(heightMeasureSpec), LayoutMetricsConversions.getMaxSize(heightMeasureSpec), offsetX, offsetY, isRTL, doLeftAndRightSwapInRTL);
    }

    @Override // com.facebook.react.bridge.UIManager, com.facebook.react.fabric.interop.UIBlockViewResolver
    public View resolveView(int reactTag) {
        UiThreadUtil.assertOnUiThread();
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManagerForView(reactTag);
        if (surfaceManager == null || surfaceManager.getIsStopped()) {
            return null;
        }
        return surfaceManager.getView(reactTag);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int reactTag, String eventName, WritableMap params) {
        receiveEvent(-1, reactTag, eventName, false, params, 2);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int surfaceId, int reactTag, String eventName, WritableMap params) {
        receiveEvent(surfaceId, reactTag, eventName, false, params, 2);
    }

    @Deprecated
    public void receiveEvent(int surfaceId, int reactTag, String eventName, boolean canCoalesceEvent, WritableMap params, int eventCategory) {
        receiveEvent(surfaceId, reactTag, eventName, canCoalesceEvent, params, eventCategory, false, SystemClock.uptimeMillis());
    }

    @Override // com.facebook.react.uimanager.events.SynchronousEventReceiver
    @Deprecated
    public void receiveEvent(int surfaceId, int reactTag, String eventName, boolean canCoalesceEvent, WritableMap params, int eventCategory, boolean experimentalIsSynchronous) {
        receiveEvent(surfaceId, reactTag, eventName, canCoalesceEvent, params, eventCategory, experimentalIsSynchronous, SystemClock.uptimeMillis());
    }

    @Override // com.facebook.react.uimanager.events.SynchronousEventReceiver
    public void receiveEvent(int surfaceId, int reactTag, String eventName, boolean canCoalesceEvent, WritableMap params, int eventCategory, boolean experimentalIsSynchronous, long eventTimestamp) {
        if (ReactBuildConfig.DEBUG && surfaceId == -1) {
            FLog.d(TAG, "Emitted event without surfaceId: [%d] %s", Integer.valueOf(reactTag), eventName);
        }
        if (this.mDestroyed) {
            FLog.e(TAG, "Attempted to receiveEvent after destruction");
            return;
        }
        if (experimentalIsSynchronous) {
            UiThreadUtil.assertOnUiThread();
            EventEmitterWrapper eventEmitter = this.mMountingManager.getEventEmitter(surfaceId, reactTag);
            if (eventEmitter != null) {
                boolean firstEventForFrame = this.mSynchronousEvents.add(new SynchronousEvent(surfaceId, reactTag, eventName));
                if (firstEventForFrame) {
                    eventEmitter.dispatchEventSynchronously(eventName, params, eventTimestamp);
                    return;
                }
                return;
            }
        }
        this.mMountingManager.dispatchEvent(surfaceId, reactTag, eventName, canCoalesceEvent, params, eventCategory, eventTimestamp);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.mDispatchUIFrameCallback.resume();
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.mDispatchUIFrameCallback.pause();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int reactTag, int commandId, ReadableArray commandArgs) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int reactTag, String commandId, ReadableArray commandArgs) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Deprecated
    public void dispatchCommand(int surfaceId, int reactTag, int commandId, ReadableArray commandArgs) {
        this.mMountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(surfaceId, reactTag, commandId, commandArgs));
    }

    public void dispatchCommand(int surfaceId, int reactTag, String commandId, ReadableArray commandArgs) {
        boolean zUseFabricInterop = ReactNativeNewArchitectureFeatureFlags.useFabricInterop();
        MountItemDispatcher mountItemDispatcher = this.mMountItemDispatcher;
        if (zUseFabricInterop) {
            mountItemDispatcher.addViewCommandMountItem(createDispatchCommandMountItemForInterop(surfaceId, reactTag, commandId, commandArgs));
        } else {
            mountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(surfaceId, reactTag, commandId, commandArgs));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sendAccessibilityEvent(int reactTag, int eventType) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(-1, reactTag, eventType));
    }

    public void sendAccessibilityEventFromJS(int surfaceId, int reactTag, String eventTypeJS) {
        int eventType;
        if ("focus".equals(eventTypeJS)) {
            eventType = 8;
        } else if ("windowStateChange".equals(eventTypeJS)) {
            eventType = 32;
        } else if ("click".equals(eventTypeJS)) {
            eventType = 1;
        } else if ("viewHoverEnter".equals(eventTypeJS)) {
            eventType = 128;
        } else {
            throw new IllegalArgumentException("sendAccessibilityEventFromJS: invalid eventType " + eventTypeJS);
        }
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(surfaceId, reactTag, eventType));
    }

    public void setJSResponder(final int surfaceId, final int reactTag, final int initialReactTag, final boolean blockNativeResponder) {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.3
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                SurfaceMountingManager surfaceMountingManager = mountingManager.getSurfaceManager(surfaceId);
                if (surfaceMountingManager != null) {
                    surfaceMountingManager.setJSResponder(reactTag, initialReactTag, blockNativeResponder);
                } else {
                    FLog.e(FabricUIManager.TAG, "setJSResponder skipped, surface no longer available [" + surfaceId + "]");
                }
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return surfaceId;
            }

            public String toString() {
                return String.format("SET_JS_RESPONDER [%d] [surface:%d]", Integer.valueOf(reactTag), Integer.valueOf(surfaceId));
            }
        });
    }

    public void clearJSResponder() {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.4
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                mountingManager.clearJSResponder();
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return -1;
            }

            public String toString() {
                return "CLEAR_JS_RESPONDER";
            }
        });
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public String resolveCustomDirectEventName(String eventName) {
        if (eventName == null) {
            return null;
        }
        if (eventName.startsWith(ViewProps.TOP)) {
            return "on" + eventName.substring(3);
        }
        return eventName;
    }

    public void onAnimationStarted() {
        this.mDriveCxxAnimations = true;
    }

    public void onAllAnimationsComplete() {
        this.mDriveCxxAnimations = false;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        HashMap<String, Long> performanceCounters = new HashMap<>();
        performanceCounters.put("CommitStartTime", Long.valueOf(this.mCommitStartTime));
        performanceCounters.put("LayoutTime", Long.valueOf(this.mLayoutTime));
        performanceCounters.put("DispatchViewUpdatesTime", Long.valueOf(this.mDispatchViewUpdatesTime));
        performanceCounters.put("RunStartTime", Long.valueOf(this.mMountItemDispatcher.getRunStartTime()));
        performanceCounters.put("BatchedExecutionTime", Long.valueOf(this.mMountItemDispatcher.getBatchedExecutionTime()));
        performanceCounters.put("FinishFabricTransactionTime", Long.valueOf(this.mFinishTransactionTime));
        performanceCounters.put("FinishFabricTransactionCPPTime", Long.valueOf(this.mFinishTransactionCPPTime));
        return performanceCounters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    class MountItemDispatchListener implements MountItemDispatcher.ItemDispatchListener {
        private MountItemDispatchListener() {
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void willMountItems(List<? extends MountItem> mountItems) {
            for (UIManagerListener listener : FabricUIManager.this.mListeners) {
                listener.willMountItems(FabricUIManager.this);
            }
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didMountItems(List<? extends MountItem> mountItems) {
            for (UIManagerListener listener : FabricUIManager.this.mListeners) {
                listener.didMountItems(FabricUIManager.this);
            }
            if (mountItems == null || mountItems.isEmpty()) {
                return;
            }
            for (MountItem mountItem : mountItems) {
                if (mountItem != null && mountItem.getSurfaceId() != -1 && !FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.contains(Integer.valueOf(mountItem.getSurfaceId()))) {
                    FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.add(Integer.valueOf(mountItem.getSurfaceId()));
                }
            }
            if (!FabricUIManager.this.mMountNotificationScheduled && !FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.isEmpty()) {
                FabricUIManager.this.mMountNotificationScheduled = true;
                UiThreadUtil.getUiThreadHandler().postAtFrontOfQueue(new Runnable() { // from class: com.facebook.react.fabric.FabricUIManager$MountItemDispatchListener$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$didMountItems$0();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$didMountItems$0() {
            FabricUIManager.this.mMountNotificationScheduled = false;
            List<Integer> surfaceIdsToReportMount = FabricUIManager.this.mSurfaceIdsWithPendingMountNotification;
            FabricUIManager.this.mSurfaceIdsWithPendingMountNotification = new ArrayList();
            FabricUIManagerBinding binding = FabricUIManager.this.mBinding;
            if (binding == null || FabricUIManager.this.mDestroyed) {
                return;
            }
            Iterator<Integer> it = surfaceIdsToReportMount.iterator();
            while (it.hasNext()) {
                int surfaceId = it.next().intValue();
                binding.reportMount(surfaceId);
            }
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didDispatchMountItems() {
            for (UIManagerListener listener : FabricUIManager.this.mListeners) {
                listener.didDispatchMountItems(FabricUIManager.this);
            }
        }
    }

    DispatchCommandMountItem createDispatchCommandMountItemForInterop(int surfaceId, int reactTag, String commandId, ReadableArray commandArgs) {
        try {
            int commandIdInteger = Integer.parseInt(commandId);
            return MountItemFactory.createDispatchCommandMountItem(surfaceId, reactTag, commandIdInteger, commandArgs);
        } catch (NumberFormatException e) {
            return MountItemFactory.createDispatchCommandMountItem(surfaceId, reactTag, commandId, commandArgs);
        }
    }

    private class DispatchUIFrameCallback extends GuardedFrameCallback {
        private volatile boolean mIsMountingEnabled;
        private boolean mIsScheduled;
        private boolean mShouldSchedule;

        private DispatchUIFrameCallback(ReactContext reactContext) {
            super(reactContext);
            this.mIsMountingEnabled = true;
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }

        private void schedule() {
            if (!this.mIsScheduled && this.mShouldSchedule) {
                this.mIsScheduled = true;
                ReactChoreographer.getInstance().postFrameCallback(ReactChoreographer.CallbackType.DISPATCH_UI, this);
            }
        }

        void resume() {
            this.mShouldSchedule = true;
            schedule();
        }

        void pause() {
            ReactChoreographer.getInstance().removeFrameCallback(ReactChoreographer.CallbackType.DISPATCH_UI, this);
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }

        @Override // com.facebook.react.uimanager.GuardedFrameCallback
        public void doFrameGuarded(long frameTimeNanos) {
            FabricUIManagerBinding binding;
            this.mIsScheduled = false;
            if (!this.mIsMountingEnabled) {
                FLog.w(FabricUIManager.TAG, "Not flushing pending UI operations: exception was previously thrown");
                return;
            }
            if (FabricUIManager.this.mDestroyed) {
                FLog.w(FabricUIManager.TAG, "Not flushing pending UI operations: FabricUIManager is destroyed");
                return;
            }
            if (ReactNativeFeatureFlags.enableFabricCommitBranching() && (binding = FabricUIManager.this.mBinding) != null) {
                while (true) {
                    Integer mergeSurfaceId = (Integer) FabricUIManager.this.mPendingReactRevisionMerges.poll();
                    if (mergeSurfaceId == null) {
                        break;
                    } else {
                        binding.mergeReactRevision(mergeSurfaceId.intValue());
                    }
                }
            }
            if ((FabricUIManager.this.mDriveCxxAnimations || ReactNativeFeatureFlags.cxxNativeAnimatedEnabled()) && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.driveCxxAnimations();
            }
            if (!ReactNativeFeatureFlags.disableViewPreallocationAndroid() && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.drainPreallocateViewsQueue();
            }
            try {
                try {
                    FabricUIManager.this.mMountItemDispatcher.dispatchPreMountItems(frameTimeNanos);
                    FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                    schedule();
                    if (ReactNativeFeatureFlags.useSharedAnimatedBackend() && FabricUIManager.this.mBinding != null) {
                        FabricUIManager.this.mBinding.driveAnimationBackend(frameTimeNanos);
                    }
                    FabricUIManager.this.mSynchronousEvents.clear();
                } catch (Exception ex) {
                    FLog.e(FabricUIManager.TAG, "Exception thrown when executing UIFrameGuarded", ex);
                    this.mIsMountingEnabled = false;
                    throw ex;
                }
            } catch (Throwable th) {
                schedule();
                throw th;
            }
        }
    }
}
