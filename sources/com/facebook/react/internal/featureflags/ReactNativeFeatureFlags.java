package com.facebook.react.internal.featureflags;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactNativeFeatureFlags.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\bA\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\b\u0010\f\u001a\u00020\tH\u0007J\b\u0010\r\u001a\u00020\tH\u0007J\b\u0010\u000e\u001a\u00020\tH\u0007J\b\u0010\u000f\u001a\u00020\tH\u0007J\b\u0010\u0010\u001a\u00020\tH\u0007J\b\u0010\u0011\u001a\u00020\tH\u0007J\b\u0010\u0012\u001a\u00020\tH\u0007J\b\u0010\u0013\u001a\u00020\tH\u0007J\b\u0010\u0014\u001a\u00020\tH\u0007J\b\u0010\u0015\u001a\u00020\tH\u0007J\b\u0010\u0016\u001a\u00020\tH\u0007J\b\u0010\u0017\u001a\u00020\tH\u0007J\b\u0010\u0018\u001a\u00020\tH\u0007J\b\u0010\u0019\u001a\u00020\tH\u0007J\b\u0010\u001a\u001a\u00020\tH\u0007J\b\u0010\u001b\u001a\u00020\tH\u0007J\b\u0010\u001c\u001a\u00020\tH\u0007J\b\u0010\u001d\u001a\u00020\tH\u0007J\b\u0010\u001e\u001a\u00020\tH\u0007J\b\u0010\u001f\u001a\u00020\tH\u0007J\b\u0010 \u001a\u00020\tH\u0007J\b\u0010!\u001a\u00020\tH\u0007J\b\u0010\"\u001a\u00020\tH\u0007J\b\u0010#\u001a\u00020\tH\u0007J\b\u0010$\u001a\u00020\tH\u0007J\b\u0010%\u001a\u00020\tH\u0007J\b\u0010&\u001a\u00020\tH\u0007J\b\u0010'\u001a\u00020\tH\u0007J\b\u0010(\u001a\u00020\tH\u0007J\b\u0010)\u001a\u00020\tH\u0007J\b\u0010*\u001a\u00020\tH\u0007J\b\u0010+\u001a\u00020\tH\u0007J\b\u0010,\u001a\u00020\tH\u0007J\b\u0010-\u001a\u00020\tH\u0007J\b\u0010.\u001a\u00020\tH\u0007J\b\u0010/\u001a\u00020\tH\u0007J\b\u00100\u001a\u00020\tH\u0007J\b\u00101\u001a\u00020\tH\u0007J\b\u00102\u001a\u00020\tH\u0007J\b\u00103\u001a\u00020\tH\u0007J\b\u00104\u001a\u00020\tH\u0007J\b\u00105\u001a\u00020\tH\u0007J\b\u00106\u001a\u00020\tH\u0007J\b\u00107\u001a\u00020\tH\u0007J\b\u00108\u001a\u00020\tH\u0007J\b\u00109\u001a\u00020\tH\u0007J\b\u0010:\u001a\u00020\tH\u0007J\b\u0010;\u001a\u00020\tH\u0007J\b\u0010<\u001a\u00020\tH\u0007J\b\u0010=\u001a\u00020\tH\u0007J\b\u0010>\u001a\u00020\tH\u0007J\b\u0010?\u001a\u00020\tH\u0007J\b\u0010@\u001a\u00020\tH\u0007J\b\u0010A\u001a\u00020\tH\u0007J\b\u0010B\u001a\u00020\tH\u0007J\b\u0010C\u001a\u00020\tH\u0007J\b\u0010D\u001a\u00020\tH\u0007J\b\u0010E\u001a\u00020\tH\u0007J\b\u0010F\u001a\u00020\tH\u0007J\b\u0010G\u001a\u00020\tH\u0007J\b\u0010H\u001a\u00020\tH\u0007J\b\u0010I\u001a\u00020\tH\u0007J\b\u0010J\u001a\u00020KH\u0007J\b\u0010L\u001a\u00020\tH\u0007J\b\u0010M\u001a\u00020\tH\u0007J\b\u0010N\u001a\u00020\tH\u0007J\b\u0010O\u001a\u00020\tH\u0007J\b\u0010P\u001a\u00020\tH\u0007J\b\u0010Q\u001a\u00020\tH\u0007J\b\u0010R\u001a\u00020\tH\u0007J\b\u0010S\u001a\u00020\tH\u0007J\b\u0010T\u001a\u00020\tH\u0007J\b\u0010U\u001a\u00020\tH\u0007J\b\u0010V\u001a\u00020\tH\u0007J\b\u0010W\u001a\u00020\tH\u0007J\b\u0010X\u001a\u00020\tH\u0007J\b\u0010Y\u001a\u00020\tH\u0007J\b\u0010Z\u001a\u00020\tH\u0007J\b\u0010[\u001a\u00020\tH\u0007J\b\u0010\\\u001a\u00020\tH\u0007J\b\u0010]\u001a\u00020KH\u0007J\b\u0010^\u001a\u00020\tH\u0007J\b\u0010_\u001a\u00020\tH\u0007J\b\u0010`\u001a\u00020KH\u0007J\u0010\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0007J\b\u0010e\u001a\u00020bH\u0007J\u0012\u0010f\u001a\u0004\u0018\u00010g2\u0006\u0010c\u001a\u00020dH\u0007J\u001b\u0010h\u001a\u00020b2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0002\bjR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlags;", "", "<init>", "()V", "accessorProvider", "Lkotlin/Function0;", "Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsAccessor;", "accessor", "commonTestFlag", "", "cdpInteractionMetricsEnabled", "cxxNativeAnimatedEnabled", "defaultTextToOverflowHidden", "disableEarlyViewCommandExecution", "disableImageViewPreallocationAndroid", "disableMountItemReorderingAndroid", "disableSubviewClippingAndroid", "disableTextLayoutManagerCacheAndroid", "disableViewPreallocationAndroid", "enableAccessibilityOrder", "enableAccumulatedUpdatesInRawPropsAndroid", "enableAndroidTextMeasurementOptimizations", "enableBridgelessArchitecture", "enableBufferedCallInvoker", "enableCppPropsIteratorSetter", "enableCustomFocusSearchOnClippedElementsAndroid", "enableDestroyShadowTreeRevisionAsync", "enableDoubleMeasurementFixAndroid", "enableEagerRootViewAttachment", "enableExclusivePropsUpdateAndroid", "enableFabricCommitBranching", "enableFabricLogs", "enableFlexboxAutoMinSizeInStrictMode", "enableFontScaleChangesUpdatingLayout", "enableIOSCompressedTextFrameAdjustment", "enableIOSTextBaselineOffsetPerLine", "enableIOSViewClipToPaddingBox", "enableImagePrefetchingAndroid", "enableImageTransparentTintColor", "enableImmediateUpdateModeForContentOffsetChanges", "enableImperativeEvents", "enableImperativeFocus", "enableInteropViewManagerClassLookUpOptimizationIOS", "enableIntersectionObserverByDefault", "enableKeyEvents", "enableLayoutAnimationsOnAndroid", "enableLayoutAnimationsOnIOS", "enableModuleArgumentNSNullConversionIOS", "enableMountingCoordinatorPullModelAndroid", "enableMutationObserverByDefault", "enableNativeCSSParsing", "enablePreparedTextLayout", "enablePropsUpdateReconciliationAndroid", "enableResizeObserverByDefault", "enableSwiftUIBasedFilters", "enableViewCulling", "enableViewRecycling", "enableViewRecyclingForImage", "enableViewRecyclingForScrollView", "enableViewRecyclingForText", "enableViewRecyclingForView", "enableVirtualViewContainerStateExperimental", "fixDifferentiatorParentTagForUnflattenCase", "fixMappingOfEventPrioritiesBetweenFabricAndReact", "fixYogaFlexBasisFitContentInMainAxis", "fuseboxAssertSingleHostState", "fuseboxEnabledRelease", "fuseboxFrameRecordingEnabled", "fuseboxScreenshotCaptureEnabled", "fuseboxWebSocketEventsEnabled", "optimizedAnimatedPropUpdates", "overrideBySynchronousMountPropsAtMountingAndroid", "perfIssuesEnabled", "perfMonitorV2Enabled", "preparedTextCacheSize", "", "preventShadowTreeCommitExhaustion", "redBoxV2Android", "redBoxV2IOS", "shouldPressibilityUseW3CPointerEventsForHover", "shouldTriggerResponderTransferOnScrollAndroid", "skipActivityIdentityAssertionOnHostPause", "syncAndroidClipBoundsWithOverflow", "traceTurboModulePromiseRejectionsOnAndroid", "updateRuntimeShadowNodeReferencesOnCommit", "updateRuntimeShadowNodeReferencesOnCommitThread", "useAlwaysAvailableJSErrorHandling", "useFabricInterop", "useNativeViewConfigsInBridgelessMode", "useNestedScrollViewAndroid", "useSharedAnimatedBackend", "useTraitHiddenOnAndroid", "useTurboModuleInterop", "viewCullingOutsetRatio", "viewTransitionEnabled", "viewTransitionUseHardwareBitmapAndroid", "virtualViewPrerenderRatio", "override", "", "provider", "Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsProvider;", "dangerouslyReset", "dangerouslyForceOverride", "", "setAccessorProvider", "newAccessorProvider", "setAccessorProvider$ReactAndroid", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactNativeFeatureFlags {
    public static final ReactNativeFeatureFlags INSTANCE = new ReactNativeFeatureFlags();
    private static Function0<? extends ReactNativeFeatureFlagsAccessor> accessorProvider = new Function0() { // from class: com.facebook.react.internal.featureflags.ReactNativeFeatureFlags$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReactNativeFeatureFlags.accessorProvider$lambda$0();
        }
    };
    private static ReactNativeFeatureFlagsAccessor accessor = accessorProvider.invoke();

    private ReactNativeFeatureFlags() {
    }

    static final ReactNativeFeatureFlagsCxxAccessor accessorProvider$lambda$0() {
        return new ReactNativeFeatureFlagsCxxAccessor();
    }

    @JvmStatic
    public static final boolean commonTestFlag() {
        return accessor.commonTestFlag();
    }

    @JvmStatic
    public static final boolean cdpInteractionMetricsEnabled() {
        return accessor.cdpInteractionMetricsEnabled();
    }

    @JvmStatic
    public static final boolean cxxNativeAnimatedEnabled() {
        return accessor.cxxNativeAnimatedEnabled();
    }

    @JvmStatic
    public static final boolean defaultTextToOverflowHidden() {
        return accessor.defaultTextToOverflowHidden();
    }

    @JvmStatic
    public static final boolean disableEarlyViewCommandExecution() {
        return accessor.disableEarlyViewCommandExecution();
    }

    @JvmStatic
    public static final boolean disableImageViewPreallocationAndroid() {
        return accessor.disableImageViewPreallocationAndroid();
    }

    @JvmStatic
    public static final boolean disableMountItemReorderingAndroid() {
        return accessor.disableMountItemReorderingAndroid();
    }

    @JvmStatic
    public static final boolean disableSubviewClippingAndroid() {
        return accessor.disableSubviewClippingAndroid();
    }

    @JvmStatic
    public static final boolean disableTextLayoutManagerCacheAndroid() {
        return accessor.disableTextLayoutManagerCacheAndroid();
    }

    @JvmStatic
    public static final boolean disableViewPreallocationAndroid() {
        return accessor.disableViewPreallocationAndroid();
    }

    @JvmStatic
    public static final boolean enableAccessibilityOrder() {
        return accessor.enableAccessibilityOrder();
    }

    @JvmStatic
    public static final boolean enableAccumulatedUpdatesInRawPropsAndroid() {
        return accessor.enableAccumulatedUpdatesInRawPropsAndroid();
    }

    @JvmStatic
    public static final boolean enableAndroidTextMeasurementOptimizations() {
        return accessor.enableAndroidTextMeasurementOptimizations();
    }

    @JvmStatic
    public static final boolean enableBridgelessArchitecture() {
        return accessor.enableBridgelessArchitecture();
    }

    @JvmStatic
    public static final boolean enableBufferedCallInvoker() {
        return accessor.enableBufferedCallInvoker();
    }

    @JvmStatic
    public static final boolean enableCppPropsIteratorSetter() {
        return accessor.enableCppPropsIteratorSetter();
    }

    @JvmStatic
    public static final boolean enableCustomFocusSearchOnClippedElementsAndroid() {
        return accessor.enableCustomFocusSearchOnClippedElementsAndroid();
    }

    @JvmStatic
    public static final boolean enableDestroyShadowTreeRevisionAsync() {
        return accessor.enableDestroyShadowTreeRevisionAsync();
    }

    @JvmStatic
    public static final boolean enableDoubleMeasurementFixAndroid() {
        return accessor.enableDoubleMeasurementFixAndroid();
    }

    @JvmStatic
    public static final boolean enableEagerRootViewAttachment() {
        return accessor.enableEagerRootViewAttachment();
    }

    @JvmStatic
    public static final boolean enableExclusivePropsUpdateAndroid() {
        return accessor.enableExclusivePropsUpdateAndroid();
    }

    @JvmStatic
    public static final boolean enableFabricCommitBranching() {
        return accessor.enableFabricCommitBranching();
    }

    @JvmStatic
    public static final boolean enableFabricLogs() {
        return accessor.enableFabricLogs();
    }

    @JvmStatic
    public static final boolean enableFlexboxAutoMinSizeInStrictMode() {
        return accessor.enableFlexboxAutoMinSizeInStrictMode();
    }

    @JvmStatic
    public static final boolean enableFontScaleChangesUpdatingLayout() {
        return accessor.enableFontScaleChangesUpdatingLayout();
    }

    @JvmStatic
    public static final boolean enableIOSCompressedTextFrameAdjustment() {
        return accessor.enableIOSCompressedTextFrameAdjustment();
    }

    @JvmStatic
    public static final boolean enableIOSTextBaselineOffsetPerLine() {
        return accessor.enableIOSTextBaselineOffsetPerLine();
    }

    @JvmStatic
    public static final boolean enableIOSViewClipToPaddingBox() {
        return accessor.enableIOSViewClipToPaddingBox();
    }

    @JvmStatic
    public static final boolean enableImagePrefetchingAndroid() {
        return accessor.enableImagePrefetchingAndroid();
    }

    @JvmStatic
    public static final boolean enableImageTransparentTintColor() {
        return accessor.enableImageTransparentTintColor();
    }

    @JvmStatic
    public static final boolean enableImmediateUpdateModeForContentOffsetChanges() {
        return accessor.enableImmediateUpdateModeForContentOffsetChanges();
    }

    @JvmStatic
    public static final boolean enableImperativeEvents() {
        return accessor.enableImperativeEvents();
    }

    @JvmStatic
    public static final boolean enableImperativeFocus() {
        return accessor.enableImperativeFocus();
    }

    @JvmStatic
    public static final boolean enableInteropViewManagerClassLookUpOptimizationIOS() {
        return accessor.enableInteropViewManagerClassLookUpOptimizationIOS();
    }

    @JvmStatic
    public static final boolean enableIntersectionObserverByDefault() {
        return accessor.enableIntersectionObserverByDefault();
    }

    @JvmStatic
    public static final boolean enableKeyEvents() {
        return accessor.enableKeyEvents();
    }

    @JvmStatic
    public static final boolean enableLayoutAnimationsOnAndroid() {
        return accessor.enableLayoutAnimationsOnAndroid();
    }

    @JvmStatic
    public static final boolean enableLayoutAnimationsOnIOS() {
        return accessor.enableLayoutAnimationsOnIOS();
    }

    @JvmStatic
    public static final boolean enableModuleArgumentNSNullConversionIOS() {
        return accessor.enableModuleArgumentNSNullConversionIOS();
    }

    @JvmStatic
    public static final boolean enableMountingCoordinatorPullModelAndroid() {
        return accessor.enableMountingCoordinatorPullModelAndroid();
    }

    @JvmStatic
    public static final boolean enableMutationObserverByDefault() {
        return accessor.enableMutationObserverByDefault();
    }

    @JvmStatic
    public static final boolean enableNativeCSSParsing() {
        return accessor.enableNativeCSSParsing();
    }

    @JvmStatic
    public static final boolean enablePreparedTextLayout() {
        return accessor.enablePreparedTextLayout();
    }

    @JvmStatic
    public static final boolean enablePropsUpdateReconciliationAndroid() {
        return accessor.enablePropsUpdateReconciliationAndroid();
    }

    @JvmStatic
    public static final boolean enableResizeObserverByDefault() {
        return accessor.enableResizeObserverByDefault();
    }

    @JvmStatic
    public static final boolean enableSwiftUIBasedFilters() {
        return accessor.enableSwiftUIBasedFilters();
    }

    @JvmStatic
    public static final boolean enableViewCulling() {
        return accessor.enableViewCulling();
    }

    @JvmStatic
    public static final boolean enableViewRecycling() {
        return accessor.enableViewRecycling();
    }

    @JvmStatic
    public static final boolean enableViewRecyclingForImage() {
        return accessor.enableViewRecyclingForImage();
    }

    @JvmStatic
    public static final boolean enableViewRecyclingForScrollView() {
        return accessor.enableViewRecyclingForScrollView();
    }

    @JvmStatic
    public static final boolean enableViewRecyclingForText() {
        return accessor.enableViewRecyclingForText();
    }

    @JvmStatic
    public static final boolean enableViewRecyclingForView() {
        return accessor.enableViewRecyclingForView();
    }

    @JvmStatic
    public static final boolean enableVirtualViewContainerStateExperimental() {
        return accessor.enableVirtualViewContainerStateExperimental();
    }

    @JvmStatic
    public static final boolean fixDifferentiatorParentTagForUnflattenCase() {
        return accessor.fixDifferentiatorParentTagForUnflattenCase();
    }

    @JvmStatic
    public static final boolean fixMappingOfEventPrioritiesBetweenFabricAndReact() {
        return accessor.fixMappingOfEventPrioritiesBetweenFabricAndReact();
    }

    @JvmStatic
    public static final boolean fixYogaFlexBasisFitContentInMainAxis() {
        return accessor.fixYogaFlexBasisFitContentInMainAxis();
    }

    @JvmStatic
    public static final boolean fuseboxAssertSingleHostState() {
        return accessor.fuseboxAssertSingleHostState();
    }

    @JvmStatic
    public static final boolean fuseboxEnabledRelease() {
        return accessor.fuseboxEnabledRelease();
    }

    @JvmStatic
    public static final boolean fuseboxFrameRecordingEnabled() {
        return accessor.fuseboxFrameRecordingEnabled();
    }

    @JvmStatic
    public static final boolean fuseboxScreenshotCaptureEnabled() {
        return accessor.fuseboxScreenshotCaptureEnabled();
    }

    @JvmStatic
    public static final boolean fuseboxWebSocketEventsEnabled() {
        return accessor.fuseboxWebSocketEventsEnabled();
    }

    @JvmStatic
    public static final boolean optimizedAnimatedPropUpdates() {
        return accessor.optimizedAnimatedPropUpdates();
    }

    @JvmStatic
    public static final boolean overrideBySynchronousMountPropsAtMountingAndroid() {
        return accessor.overrideBySynchronousMountPropsAtMountingAndroid();
    }

    @JvmStatic
    public static final boolean perfIssuesEnabled() {
        return accessor.perfIssuesEnabled();
    }

    @JvmStatic
    public static final boolean perfMonitorV2Enabled() {
        return accessor.perfMonitorV2Enabled();
    }

    @JvmStatic
    public static final double preparedTextCacheSize() {
        return accessor.preparedTextCacheSize();
    }

    @JvmStatic
    public static final boolean preventShadowTreeCommitExhaustion() {
        return accessor.preventShadowTreeCommitExhaustion();
    }

    @JvmStatic
    public static final boolean redBoxV2Android() {
        return accessor.redBoxV2Android();
    }

    @JvmStatic
    public static final boolean redBoxV2IOS() {
        return accessor.redBoxV2IOS();
    }

    @JvmStatic
    public static final boolean shouldPressibilityUseW3CPointerEventsForHover() {
        return accessor.shouldPressibilityUseW3CPointerEventsForHover();
    }

    @JvmStatic
    public static final boolean shouldTriggerResponderTransferOnScrollAndroid() {
        return accessor.shouldTriggerResponderTransferOnScrollAndroid();
    }

    @JvmStatic
    public static final boolean skipActivityIdentityAssertionOnHostPause() {
        return accessor.skipActivityIdentityAssertionOnHostPause();
    }

    @JvmStatic
    public static final boolean syncAndroidClipBoundsWithOverflow() {
        return accessor.syncAndroidClipBoundsWithOverflow();
    }

    @JvmStatic
    public static final boolean traceTurboModulePromiseRejectionsOnAndroid() {
        return accessor.traceTurboModulePromiseRejectionsOnAndroid();
    }

    @JvmStatic
    public static final boolean updateRuntimeShadowNodeReferencesOnCommit() {
        return accessor.updateRuntimeShadowNodeReferencesOnCommit();
    }

    @JvmStatic
    public static final boolean updateRuntimeShadowNodeReferencesOnCommitThread() {
        return accessor.updateRuntimeShadowNodeReferencesOnCommitThread();
    }

    @JvmStatic
    public static final boolean useAlwaysAvailableJSErrorHandling() {
        return accessor.useAlwaysAvailableJSErrorHandling();
    }

    @JvmStatic
    public static final boolean useFabricInterop() {
        return accessor.useFabricInterop();
    }

    @JvmStatic
    public static final boolean useNativeViewConfigsInBridgelessMode() {
        return accessor.useNativeViewConfigsInBridgelessMode();
    }

    @JvmStatic
    public static final boolean useNestedScrollViewAndroid() {
        return accessor.useNestedScrollViewAndroid();
    }

    @JvmStatic
    public static final boolean useSharedAnimatedBackend() {
        return accessor.useSharedAnimatedBackend();
    }

    @JvmStatic
    public static final boolean useTraitHiddenOnAndroid() {
        return accessor.useTraitHiddenOnAndroid();
    }

    @JvmStatic
    public static final boolean useTurboModuleInterop() {
        return accessor.useTurboModuleInterop();
    }

    @JvmStatic
    public static final double viewCullingOutsetRatio() {
        return accessor.viewCullingOutsetRatio();
    }

    @JvmStatic
    public static final boolean viewTransitionEnabled() {
        return accessor.viewTransitionEnabled();
    }

    @JvmStatic
    public static final boolean viewTransitionUseHardwareBitmapAndroid() {
        return accessor.viewTransitionUseHardwareBitmapAndroid();
    }

    @JvmStatic
    public static final double virtualViewPrerenderRatio() {
        return accessor.virtualViewPrerenderRatio();
    }

    @JvmStatic
    public static final void override(ReactNativeFeatureFlagsProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        accessor.override(provider);
    }

    @JvmStatic
    public static final void dangerouslyReset() {
        accessor.dangerouslyReset();
        accessor = accessorProvider.invoke();
    }

    @JvmStatic
    public static final String dangerouslyForceOverride(ReactNativeFeatureFlagsProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ReactNativeFeatureFlagsAccessor newAccessor = accessorProvider.invoke();
        String previouslyAccessedFlags = newAccessor.dangerouslyForceOverride(provider);
        accessor = newAccessor;
        return previouslyAccessedFlags;
    }

    public final void setAccessorProvider$ReactAndroid(Function0<? extends ReactNativeFeatureFlagsAccessor> newAccessorProvider) {
        Intrinsics.checkNotNullParameter(newAccessorProvider, "newAccessorProvider");
        accessorProvider = newAccessorProvider;
        accessor = accessorProvider.invoke();
    }
}
