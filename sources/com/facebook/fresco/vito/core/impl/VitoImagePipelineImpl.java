package com.facebook.fresco.vito.core.impl;

import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Looper;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSources;
import com.facebook.fresco.ui.common.VitoUtils;
import com.facebook.fresco.urimod.ClassicFetchStrategy;
import com.facebook.fresco.urimod.Dimensions;
import com.facebook.fresco.urimod.DimensionsKt;
import com.facebook.fresco.urimod.FetchStrategy;
import com.facebook.fresco.urimod.NoPrefetchInOnPrepareStrategy;
import com.facebook.fresco.urimod.SmartFetchStrategy;
import com.facebook.fresco.urimod.UriModifier;
import com.facebook.fresco.urimod.UriModifierInterface;
import com.facebook.fresco.vito.core.FrescoVitoConfig;
import com.facebook.fresco.vito.core.ImagePipelineUtils;
import com.facebook.fresco.vito.core.VitoImagePipeline;
import com.facebook.fresco.vito.core.VitoImageRequest;
import com.facebook.fresco.vito.options.ImageOptions;
import com.facebook.fresco.vito.source.FirstAvailableImageSource;
import com.facebook.fresco.vito.source.ImageSource;
import com.facebook.fresco.vito.source.ImageSourceProvider;
import com.facebook.fresco.vito.source.IncreasingQualityImageSource;
import com.facebook.fresco.vito.source.SmartFetchOptIn;
import com.facebook.fresco.vito.source.SmartImageSource;
import com.facebook.fresco.vito.source.UriImageSource;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VitoImagePipelineImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJR\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016JB\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0!2\u0006\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010\u0014\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u000bH\u0016J'\u0010'\u001a\u0004\u0018\u00010\u00132\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020+H\u0016¢\u0006\u0002\u0010,J\u001e\u0010-\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016J\u0010\u00100\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\u0010\u00101\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\b\u00102\u001a\u00020\u0013H\u0002J\b\u00103\u001a\u00020\u0013H\u0002J&\u00104\u001a\u00020\u001b2\b\u00105\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J#\u00106\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u00107J\u001c\u00108\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/VitoImagePipelineImpl;", "Lcom/facebook/fresco/vito/core/VitoImagePipeline;", "imagePipeline", "Lcom/facebook/imagepipeline/core/ImagePipeline;", "imagePipelineUtils", "Lcom/facebook/fresco/vito/core/ImagePipelineUtils;", "config", "Lcom/facebook/fresco/vito/core/FrescoVitoConfig;", "<init>", "(Lcom/facebook/imagepipeline/core/ImagePipeline;Lcom/facebook/fresco/vito/core/ImagePipelineUtils;Lcom/facebook/fresco/vito/core/FrescoVitoConfig;)V", "createImageRequest", "Lcom/facebook/fresco/vito/core/VitoImageRequest;", "resources", "Landroid/content/res/Resources;", "imageSource", "Lcom/facebook/fresco/vito/source/ImageSource;", "options", "Lcom/facebook/fresco/vito/options/ImageOptions;", "logWithHighSamplingRate", "", "viewport", "Landroid/graphics/Rect;", "callerContext", "", "contextChain", "Lcom/facebook/common/callercontext/ContextChain;", "fetchStrategy", "Lcom/facebook/fresco/urimod/FetchStrategy;", "getCachedImage", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "imageRequest", "fetchDecodedImage", "Lcom/facebook/datasource/DataSource;", "requestListener", "Lcom/facebook/imagepipeline/listener/RequestListener;", "uiComponentId", "", "Lcom/facebook/fresco/urimod/Dimensions;", "isInDiskCacheSync", "vitoImageRequest", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "(Lcom/facebook/fresco/vito/core/VitoImageRequest;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Boolean;", "returnImageToCache", "", "imageReference", "evictFromCaches", "hintUnmodifiedUri", "experimentalDynamicSizeVito2", "experimentalDynamicSizeWithCacheFallbackVito2", "determineFetchStrategy", "requestBeforeLayout", "isProductEnabled", "(Ljava/lang/Object;Lcom/facebook/common/callercontext/ContextChain;)Ljava/lang/Boolean;", "isFallbackEnabled", "core-java-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VitoImagePipelineImpl implements VitoImagePipeline {
    private final FrescoVitoConfig config;
    private final ImagePipeline imagePipeline;
    private final ImagePipelineUtils imagePipelineUtils;

    /* JADX INFO: compiled from: VitoImagePipelineImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SmartFetchOptIn.values().length];
            try {
                iArr[SmartFetchOptIn.ENABLED_NO_FALLBACK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SmartFetchOptIn.ENABLED_WITH_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VitoImagePipelineImpl(ImagePipeline imagePipeline, ImagePipelineUtils imagePipelineUtils, FrescoVitoConfig config) {
        Intrinsics.checkNotNullParameter(imagePipeline, "imagePipeline");
        Intrinsics.checkNotNullParameter(imagePipelineUtils, "imagePipelineUtils");
        Intrinsics.checkNotNullParameter(config, "config");
        this.imagePipeline = imagePipeline;
        this.imagePipelineUtils = imagePipelineUtils;
        this.config = config;
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public VitoImageRequest createImageRequest(Resources resources, ImageSource imageSource, ImageOptions options, boolean logWithHighSamplingRate, Rect viewport, Object callerContext, ContextChain contextChain, FetchStrategy fetchStrategy) {
        ImageSource finalImageSource;
        String modifiedUriValue;
        Map<String, Object> extras;
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        ImageOptions imageOptions = options == null ? ImageOptions.INSTANCE.defaults() : options;
        Map extras2 = new LinkedHashMap();
        if (fetchStrategy instanceof SmartFetchStrategy) {
            if (imageSource instanceof UriImageSource) {
                UriModifierInterface.ModificationResult result = UriModifier.INSTANCE.modifyUri((UriImageSource) imageSource, viewport != null ? new Dimensions(viewport.width(), viewport.height()) : null, imageOptions.getActualImageScaleType(), callerContext, contextChain);
                String modifiedUriValue2 = result.getComment();
                if (result instanceof UriModifierInterface.ModificationResult.Modified) {
                    ImageSource finalImageSource2 = imageSource instanceof SmartImageSource ? new SmartImageSource(((UriModifierInterface.ModificationResult.Modified) result).getNewUri(), ((SmartImageSource) imageSource).getSizingHint(), ((SmartImageSource) imageSource).getExtras(), ((SmartImageSource) imageSource).getSmartFetchOptIn()) : ImageSourceProvider.forUri$default(((UriModifierInterface.ModificationResult.Modified) result).getNewUri(), (Map) null, 2, (Object) null);
                    extras2.put("smart_original_url", ((UriImageSource) imageSource).getImageUri());
                    finalImageSource = finalImageSource2;
                    modifiedUriValue = modifiedUriValue2;
                } else {
                    finalImageSource = imageSource;
                    modifiedUriValue = modifiedUriValue2;
                }
            } else {
                String modifiedUriValue3 = "NotSupportedImageSource: " + imageSource.getClassNameString();
                finalImageSource = imageSource;
                modifiedUriValue = modifiedUriValue3;
            }
        } else if (fetchStrategy instanceof ClassicFetchStrategy) {
            finalImageSource = imageSource;
            modifiedUriValue = "classic";
        } else if (fetchStrategy instanceof NoPrefetchInOnPrepareStrategy) {
            finalImageSource = imageSource;
            modifiedUriValue = "noprefetch";
        } else {
            if (fetchStrategy != null) {
                throw new NoWhenBranchMatchedException();
            }
            finalImageSource = imageSource;
            modifiedUriValue = null;
        }
        if (fetchStrategy != null) {
            extras2.put("smart_fetch_strategy", fetchStrategy);
        }
        if (modifiedUriValue != null) {
            String it = modifiedUriValue;
            extras2.put("smart_mod_result", it);
        }
        if (imageSource instanceof IncreasingQualityImageSource) {
            Map<String, Object> extras3 = ((IncreasingQualityImageSource) imageSource).getExtras();
            if (extras3 != null) {
                extras2.put("image_source_extras", extras3);
            }
        } else if (imageSource instanceof UriImageSource) {
            Map<String, Object> extras4 = ((UriImageSource) imageSource).getExtras();
            if (extras4 != null) {
                extras2.put("image_source_extras", extras4);
            }
        } else if (imageSource instanceof FirstAvailableImageSource) {
            ImageSource firstImageSource = (ImageSource) ArraysKt.firstOrNull(((FirstAvailableImageSource) imageSource).getImageSources());
            if ((firstImageSource instanceof UriImageSource) && (extras = ((UriImageSource) firstImageSource).getExtras()) != null) {
                extras2.put("image_source_extras", extras);
            }
        }
        ImageRequest finalImageRequest = ImageSourceToImagePipelineAdapter.maybeExtractFinalImageRequest(finalImageSource, this.imagePipelineUtils, imageOptions);
        CacheKey finalImageCacheKey = finalImageRequest != null ? this.imagePipeline.getCacheKey(finalImageRequest, callerContext) : null;
        return new VitoImageRequest(resources, finalImageSource, imageOptions, logWithHighSamplingRate, finalImageRequest, finalImageCacheKey, extras2, viewport != null ? DimensionsKt.asDimensions(viewport) : null);
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public CloseableReference<CloseableImage> getCachedImage(VitoImageRequest imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
        if (!FrescoSystrace.isTracing()) {
            if (this.config.disableBitmapCacheShortcut()) {
                return null;
            }
            CloseableReference<CloseableImage> cachedImage = this.imagePipeline.getCachedImage(imageRequest.finalImageCacheKey);
            if (CloseableReference.isValid(cachedImage)) {
                return cachedImage;
            }
            return null;
        }
        FrescoSystrace.beginSection("VitoImagePipeline#getCachedImage");
        try {
            if (this.config.disableBitmapCacheShortcut()) {
                return null;
            }
            CloseableReference<CloseableImage> cachedImage2 = this.imagePipeline.getCachedImage(imageRequest.finalImageCacheKey);
            return CloseableReference.isValid(cachedImage2) ? cachedImage2 : null;
        } finally {
            FrescoSystrace.endSection();
        }
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public DataSource<CloseableReference<CloseableImage>> fetchDecodedImage(VitoImageRequest imageRequest, Object callerContext, RequestListener requestListener, long uiComponentId, Dimensions viewport) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        DataSource<CloseableReference<CloseableImage>> dataSource = ImageSourceToImagePipelineAdapter.createDataSourceSupplier(imageRequest.imageSource, this.imagePipeline, this.imagePipelineUtils, imageRequest.imageOptions, callerContext, requestListener, VitoUtils.getStringId(uiComponentId), imageRequest.extras, viewport).get();
        Intrinsics.checkNotNullExpressionValue(dataSource, "get(...)");
        return dataSource;
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public boolean isInDiskCacheSync(VitoImageRequest vitoImageRequest) {
        Intrinsics.checkNotNullParameter(vitoImageRequest, "vitoImageRequest");
        ImageRequest imageRequest = vitoImageRequest.finalImageRequest;
        if (imageRequest == null) {
            return false;
        }
        return this.imagePipeline.isInDiskCacheSync(imageRequest);
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public Boolean isInDiskCacheSync(VitoImageRequest vitoImageRequest, long timeout, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(vitoImageRequest, "vitoImageRequest");
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (timeout <= 0) {
            return Boolean.valueOf(isInDiskCacheSync(vitoImageRequest));
        }
        ImageRequest imageRequest = vitoImageRequest.finalImageRequest;
        if (imageRequest == null) {
            return null;
        }
        try {
            return (Boolean) DataSources.waitForFinalResult(this.imagePipeline.isInDiskCache(imageRequest), timeout, unit);
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public void returnImageToCache(VitoImageRequest imageRequest, CloseableReference<CloseableImage> imageReference) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Intrinsics.checkNotNullParameter(imageReference, "imageReference");
        CacheKey cacheKey = imageRequest.finalImageCacheKey;
        if (cacheKey == null) {
            return;
        }
        this.imagePipeline.returnImageToCache(cacheKey, imageReference);
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public void evictFromCaches(VitoImageRequest imageRequest) {
        Uri uri;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        ImageRequest imageRequest2 = imageRequest.finalImageRequest;
        if (imageRequest2 == null || (uri = imageRequest2.getSourceUri()) == null) {
            return;
        }
        this.imagePipeline.evictFromCache(uri);
    }

    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public void hintUnmodifiedUri(VitoImageRequest imageRequest) {
        Uri it;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        ImageRequest imageRequest2 = imageRequest.finalImageRequest;
        if (imageRequest2 != null && (it = imageRequest2.getSourceUri()) != null) {
            UriModifier.INSTANCE.unregisterReverseFallbackUri(it);
        }
    }

    private final boolean experimentalDynamicSizeVito2() {
        return this.config.experimentalDynamicSizeVito2();
    }

    private final boolean experimentalDynamicSizeWithCacheFallbackVito2() {
        return this.config.experimentalDynamicSizeWithCacheFallbackVito2();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    @Override // com.facebook.fresco.vito.core.VitoImagePipeline
    public FetchStrategy determineFetchStrategy(VitoImageRequest requestBeforeLayout, Object callerContext, ContextChain contextChain) {
        if (requestBeforeLayout == null) {
            if (experimentalDynamicSizeVito2()) {
                return SmartFetchStrategy.DEFAULT;
            }
            return NoPrefetchInOnPrepareStrategy.INSTANCE;
        }
        if (!experimentalDynamicSizeVito2()) {
            return ClassicFetchStrategy.APP_DISABLED;
        }
        ImageRequest imageRequest = requestBeforeLayout.finalImageRequest;
        Uri uri = imageRequest != null ? imageRequest.getSourceUri() : null;
        if (!this.config.experimentalDynamicSizeIsUriEligible(uri)) {
            return ClassicFetchStrategy.URI_INELIGIBLE;
        }
        ImageSource imageSource = requestBeforeLayout.imageSource;
        SmartImageSource smartImageSource = imageSource instanceof SmartImageSource ? (SmartImageSource) imageSource : null;
        SmartFetchOptIn smartFetchOptIn = smartImageSource != null ? smartImageSource.getSmartFetchOptIn() : null;
        boolean fallbackDisabled = false;
        if (smartFetchOptIn == null && Intrinsics.areEqual((Object) isProductEnabled(callerContext, contextChain), (Object) false)) {
            return ClassicFetchStrategy.PRODUCT_DISABLED;
        }
        if (experimentalDynamicSizeWithCacheFallbackVito2()) {
            switch (smartFetchOptIn == null ? -1 : WhenMappings.$EnumSwitchMapping$0[smartFetchOptIn.ordinal()]) {
                case -1:
                    if (!isFallbackEnabled(callerContext, contextChain)) {
                        fallbackDisabled = true;
                    }
                    if (fallbackDisabled) {
                        return SmartFetchStrategy.FALLBACK_DISABLED;
                    }
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    fallbackDisabled = true;
                    if (fallbackDisabled) {
                        return SmartFetchStrategy.FALLBACK_DISABLED;
                    }
                    break;
                case 2:
                    if (fallbackDisabled) {
                        return SmartFetchStrategy.FALLBACK_DISABLED;
                    }
                    break;
            }
        }
        if (experimentalDynamicSizeWithCacheFallbackVito2() && Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            boolean shouldSmartFetchOnMainThread = this.config.experimentalDynamicSizeOnPrepareMainThreadVito2();
            if (shouldSmartFetchOnMainThread) {
                return SmartFetchStrategy.MAIN_THREAD;
            }
            return ClassicFetchStrategy.MAIN_THREAD;
        }
        if (this.config.experimentalDynamicSizeDisableWhenAppIsStarting() && this.config.isAppStarting()) {
            return ClassicFetchStrategy.APP_STARTING;
        }
        if (experimentalDynamicSizeWithCacheFallbackVito2()) {
            if (this.config.experimentalDynamicSizeBloksDisableDiskCacheCheck() && this.config.isCallerContextBloks(callerContext)) {
                return SmartFetchStrategy.DEFAULT;
            }
            Boolean isInDiskCache = isInDiskCacheSync(requestBeforeLayout, this.config.experimentalDynamicSizeDiskCacheCheckTimeoutMs(), TimeUnit.MILLISECONDS);
            if (isInDiskCache == null) {
                if (this.config.experimentalDynamicSizeUseSfOnDiskCacheTimeout()) {
                    return SmartFetchStrategy.DISK_CACHE_TIMEOUT;
                }
                return ClassicFetchStrategy.DISK_CACHE_TIMEOUT;
            }
            if (isInDiskCache.booleanValue()) {
                return ClassicFetchStrategy.DISK_CACHE_HIT;
            }
        }
        return SmartFetchStrategy.DEFAULT;
    }

    private final Boolean isProductEnabled(Object callerContext, ContextChain contextChain) {
        if (!this.config.experimentalDynamicSizeCheckIfProductIsEnabled()) {
            return null;
        }
        return Boolean.valueOf(this.config.experimentalDynamicSizeIsProductEnabled(callerContext, contextChain));
    }

    private final boolean isFallbackEnabled(Object callerContext, ContextChain contextChain) {
        return this.config.experimentalDynamicSizeIsFallbackEnabled(callerContext, contextChain);
    }
}
