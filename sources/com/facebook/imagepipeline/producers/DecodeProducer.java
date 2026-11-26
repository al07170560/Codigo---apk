package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.ByteArrayPool;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.statfs.StatFsHelper;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.common.util.UriUtil;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.CacheMissException;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.CloseableReferenceFactory;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.decoder.ImageDecoder;
import com.facebook.imagepipeline.decoder.ProgressiveJpegConfig;
import com.facebook.imagepipeline.decoder.ProgressiveJpegParser;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import com.facebook.imagepipeline.transcoder.DownsampleUtil;
import com.facebook.imageutils.BitmapUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecodeProducer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0005?@ABCB\u0087\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0001\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ$\u00109\u001a\u00020:2\u0012\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020<2\u0006\u0010=\u001a\u00020>H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0001¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006D"}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer;", "Lcom/facebook/imagepipeline/producers/Producer;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "byteArrayPool", "Lcom/facebook/common/memory/ByteArrayPool;", "executor", "Ljava/util/concurrent/Executor;", "imageDecoder", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "progressiveJpegConfig", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "downsampleMode", "Lcom/facebook/imagepipeline/core/DownsampleMode;", "downsampleEnabledForNetwork", "", "decodeCancellationEnabled", "inputProducer", "Lcom/facebook/imagepipeline/image/EncodedImage;", "maxBitmapDimension", "", "closeableReferenceFactory", "Lcom/facebook/imagepipeline/core/CloseableReferenceFactory;", "reclaimMemoryRunnable", "Ljava/lang/Runnable;", "recoverFromDecoderOOM", "Lcom/facebook/common/internal/Supplier;", "decodedOriginalImageAnalyzers", "", "Lcom/facebook/imagepipeline/producers/DecodeProducer$DecodedOriginalImageAnalyzer;", "<init>", "(Lcom/facebook/common/memory/ByteArrayPool;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/decoder/ImageDecoder;Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;Lcom/facebook/imagepipeline/core/DownsampleMode;ZZLcom/facebook/imagepipeline/producers/Producer;ILcom/facebook/imagepipeline/core/CloseableReferenceFactory;Ljava/lang/Runnable;Lcom/facebook/common/internal/Supplier;Ljava/util/Set;)V", "getByteArrayPool", "()Lcom/facebook/common/memory/ByteArrayPool;", "getExecutor", "()Ljava/util/concurrent/Executor;", "getImageDecoder", "()Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "getProgressiveJpegConfig", "()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "getDownsampleMode", "()Lcom/facebook/imagepipeline/core/DownsampleMode;", "getDownsampleEnabledForNetwork", "()Z", "getDecodeCancellationEnabled", "getInputProducer", "()Lcom/facebook/imagepipeline/producers/Producer;", "getMaxBitmapDimension", "()I", "getCloseableReferenceFactory", "()Lcom/facebook/imagepipeline/core/CloseableReferenceFactory;", "getReclaimMemoryRunnable", "()Ljava/lang/Runnable;", "getRecoverFromDecoderOOM", "()Lcom/facebook/common/internal/Supplier;", "getDecodedOriginalImageAnalyzers", "()Ljava/util/Set;", "produceResults", "", "consumer", "Lcom/facebook/imagepipeline/producers/Consumer;", "context", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "DecodedOriginalImageAnalyzer", "ProgressiveDecoder", "LocalImagesProgressiveDecoder", "NetworkImagesProgressiveDecoder", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DecodeProducer implements Producer<CloseableReference<CloseableImage>> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DECODE_EXCEPTION_MESSAGE_NUM_HEADER_BYTES = 10;
    public static final String ENCODED_IMAGE_SIZE = "encodedImageSize";
    public static final String EXTRA_BITMAP_BYTES = "byteCount";
    public static final String EXTRA_BITMAP_SIZE = "bitmapSize";
    public static final String EXTRA_HAS_GOOD_QUALITY = "hasGoodQuality";
    public static final String EXTRA_IMAGE_FORMAT_NAME = "imageFormat";
    public static final String EXTRA_IS_FINAL = "isFinal";
    private static final int MAX_BITMAP_SIZE = 104857600;
    public static final String NON_FATAL_DECODE_ERROR = "non_fatal_decode_error";
    public static final String PRODUCER_NAME = "DecodeProducer";
    public static final String REQUESTED_IMAGE_SIZE = "requestedImageSize";
    public static final String SAMPLE_SIZE = "sampleSize";
    private final ByteArrayPool byteArrayPool;
    private final CloseableReferenceFactory closeableReferenceFactory;
    private final boolean decodeCancellationEnabled;
    private final Set<DecodedOriginalImageAnalyzer> decodedOriginalImageAnalyzers;
    private final boolean downsampleEnabledForNetwork;
    private final DownsampleMode downsampleMode;
    private final Executor executor;
    private final ImageDecoder imageDecoder;
    private final Producer<EncodedImage> inputProducer;
    private final int maxBitmapDimension;
    private final ProgressiveJpegConfig progressiveJpegConfig;
    private final Runnable reclaimMemoryRunnable;
    private final Supplier<Boolean> recoverFromDecoderOOM;

    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer$DecodedOriginalImageAnalyzer;", "", "analyze", "", "context", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "imageRef", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "encodedImage", "Lcom/facebook/imagepipeline/image/EncodedImage;", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DecodedOriginalImageAnalyzer {
        void analyze(ProducerContext context, CloseableReference<CloseableImage> imageRef, EncodedImage encodedImage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DecodeProducer(ByteArrayPool byteArrayPool, Executor executor, ImageDecoder imageDecoder, ProgressiveJpegConfig progressiveJpegConfig, DownsampleMode downsampleMode, boolean downsampleEnabledForNetwork, boolean decodeCancellationEnabled, Producer<EncodedImage> inputProducer, int maxBitmapDimension, CloseableReferenceFactory closeableReferenceFactory, Runnable reclaimMemoryRunnable, Supplier<Boolean> recoverFromDecoderOOM, Set<? extends DecodedOriginalImageAnalyzer> set) {
        Intrinsics.checkNotNullParameter(byteArrayPool, "byteArrayPool");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(imageDecoder, "imageDecoder");
        Intrinsics.checkNotNullParameter(progressiveJpegConfig, "progressiveJpegConfig");
        Intrinsics.checkNotNullParameter(downsampleMode, "downsampleMode");
        Intrinsics.checkNotNullParameter(inputProducer, "inputProducer");
        Intrinsics.checkNotNullParameter(closeableReferenceFactory, "closeableReferenceFactory");
        Intrinsics.checkNotNullParameter(recoverFromDecoderOOM, "recoverFromDecoderOOM");
        this.byteArrayPool = byteArrayPool;
        this.executor = executor;
        this.imageDecoder = imageDecoder;
        this.progressiveJpegConfig = progressiveJpegConfig;
        this.downsampleMode = downsampleMode;
        this.downsampleEnabledForNetwork = downsampleEnabledForNetwork;
        this.decodeCancellationEnabled = decodeCancellationEnabled;
        this.inputProducer = inputProducer;
        this.maxBitmapDimension = maxBitmapDimension;
        this.closeableReferenceFactory = closeableReferenceFactory;
        this.reclaimMemoryRunnable = reclaimMemoryRunnable;
        this.recoverFromDecoderOOM = recoverFromDecoderOOM;
        this.decodedOriginalImageAnalyzers = set;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DecodeProducer(ByteArrayPool byteArrayPool, Executor executor, ImageDecoder imageDecoder, ProgressiveJpegConfig progressiveJpegConfig, DownsampleMode downsampleMode, boolean z, boolean z2, Producer producer, int i, CloseableReferenceFactory closeableReferenceFactory, Runnable runnable, Supplier supplier, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Set set2;
        if ((i2 & 4096) == 0) {
            set2 = set;
        } else {
            set2 = null;
        }
        this(byteArrayPool, executor, imageDecoder, progressiveJpegConfig, downsampleMode, z, z2, producer, i, closeableReferenceFactory, runnable, supplier, set2);
    }

    public final ByteArrayPool getByteArrayPool() {
        return this.byteArrayPool;
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final ImageDecoder getImageDecoder() {
        return this.imageDecoder;
    }

    public final ProgressiveJpegConfig getProgressiveJpegConfig() {
        return this.progressiveJpegConfig;
    }

    public final DownsampleMode getDownsampleMode() {
        return this.downsampleMode;
    }

    public final boolean getDownsampleEnabledForNetwork() {
        return this.downsampleEnabledForNetwork;
    }

    public final boolean getDecodeCancellationEnabled() {
        return this.decodeCancellationEnabled;
    }

    public final Producer<EncodedImage> getInputProducer() {
        return this.inputProducer;
    }

    public final int getMaxBitmapDimension() {
        return this.maxBitmapDimension;
    }

    public final CloseableReferenceFactory getCloseableReferenceFactory() {
        return this.closeableReferenceFactory;
    }

    public final Runnable getReclaimMemoryRunnable() {
        return this.reclaimMemoryRunnable;
    }

    public final Supplier<Boolean> getRecoverFromDecoderOOM() {
        return this.recoverFromDecoderOOM;
    }

    public final Set<DecodedOriginalImageAnalyzer> getDecodedOriginalImageAnalyzers() {
        return this.decodedOriginalImageAnalyzers;
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    public void produceResults(Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext context) {
        ProgressiveDecoder progressiveDecoder;
        ProgressiveDecoder progressiveDecoder2;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
        if (!FrescoSystrace.isTracing()) {
            ImageRequest imageRequest = context.getImageRequest();
            if (UriUtil.isNetworkUri(imageRequest.getSourceUri()) || ImageRequestBuilder.isCustomNetworkUri(imageRequest.getSourceUri())) {
                ProgressiveJpegParser jpegParser = new ProgressiveJpegParser(this.byteArrayPool);
                progressiveDecoder2 = new NetworkImagesProgressiveDecoder(this, consumer, context, jpegParser, this.progressiveJpegConfig, this.decodeCancellationEnabled, this.maxBitmapDimension);
            } else {
                progressiveDecoder2 = new LocalImagesProgressiveDecoder(this, consumer, context, this.decodeCancellationEnabled, this.maxBitmapDimension);
            }
            this.inputProducer.produceResults(progressiveDecoder2, context);
            return;
        }
        FrescoSystrace.beginSection("DecodeProducer#produceResults");
        try {
            ImageRequest imageRequest2 = context.getImageRequest();
            if (UriUtil.isNetworkUri(imageRequest2.getSourceUri()) || ImageRequestBuilder.isCustomNetworkUri(imageRequest2.getSourceUri())) {
                ProgressiveJpegParser jpegParser2 = new ProgressiveJpegParser(this.byteArrayPool);
                progressiveDecoder = new NetworkImagesProgressiveDecoder(this, consumer, context, jpegParser2, this.progressiveJpegConfig, this.decodeCancellationEnabled, this.maxBitmapDimension);
            } else {
                progressiveDecoder = new LocalImagesProgressiveDecoder(this, consumer, context, this.decodeCancellationEnabled, this.maxBitmapDimension);
            }
            this.inputProducer.produceResults(progressiveDecoder, context);
            Unit unit = Unit.INSTANCE;
        } finally {
            FrescoSystrace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\b¢\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0002H\u0002J\u001a\u0010 \u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\fH\u0016J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0014J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001eH\u0016J\u001a\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\fH\u0016J \u0010,\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0002J\"\u0010-\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u000200H\u0002J\"\u00101\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\fH\u0002JX\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u0001042\b\u00102\u001a\u0004\u0018\u00010\u00042\u0006\u00105\u001a\u0002062\u0006\u0010/\u001a\u0002002\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u0010H\u0002J\u0010\u0010<\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\nH\u0002J\"\u0010>\u001a\u00020\u001e2\b\u0010?\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0002H\u0002J\u0010\u0010@\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010A\u001a\u00020\u001eH\u0002J\u0010\u0010B\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0002H&R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0012\u0010C\u001a\u000200X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer$ProgressiveDecoder;", "Lcom/facebook/imagepipeline/producers/DelegatingConsumer;", "Lcom/facebook/imagepipeline/image/EncodedImage;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "consumer", "Lcom/facebook/imagepipeline/producers/Consumer;", "producerContext", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "decodeCancellationEnabled", "", "maxBitmapDimension", "", "<init>", "(Lcom/facebook/imagepipeline/producers/DecodeProducer;Lcom/facebook/imagepipeline/producers/Consumer;Lcom/facebook/imagepipeline/producers/ProducerContext;ZI)V", "TAG", "", "producerListener", "Lcom/facebook/imagepipeline/producers/ProducerListener2;", "imageDecodeOptions", "Lcom/facebook/imagepipeline/common/ImageDecodeOptions;", "isFinished", "jobScheduler", "Lcom/facebook/imagepipeline/producers/JobScheduler;", "lastScheduledScanNumber", "getLastScheduledScanNumber", "()I", "setLastScheduledScanNumber", "(I)V", "maybeIncreaseSampleSize", "", "encodedImage", "onNewResultImpl", "newResult", "status", "onProgressUpdateImpl", "progress", "", "onFailureImpl", "t", "", "onCancellationImpl", "updateDecodeJob", "ref", "doDecode", "internalDecode", "length", "quality", "Lcom/facebook/imagepipeline/image/QualityInfo;", "setImageExtras", "image", "getExtraMap", "", "queueTime", "", "isFinal", "imageFormatName", "encodedImageSize", "requestImageSize", "sampleSize", "maybeFinish", "shouldFinish", "handleResult", "decodedImage", "handleError", "handleCancellation", "getIntermediateImageEndOffset", "qualityInfo", "getQualityInfo", "()Lcom/facebook/imagepipeline/image/QualityInfo;", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    abstract class ProgressiveDecoder extends DelegatingConsumer<EncodedImage, CloseableReference<CloseableImage>> {
        private final String TAG;
        private final ImageDecodeOptions imageDecodeOptions;
        private boolean isFinished;
        private final JobScheduler jobScheduler;
        private int lastScheduledScanNumber;
        private final ProducerContext producerContext;
        private final ProducerListener2 producerListener;
        final /* synthetic */ DecodeProducer this$0;

        public abstract int getIntermediateImageEndOffset(EncodedImage encodedImage);

        public abstract QualityInfo getQualityInfo();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProgressiveDecoder(DecodeProducer this$0, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, final boolean decodeCancellationEnabled, final int maxBitmapDimension) {
            super(consumer);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            this.this$0 = this$0;
            this.producerContext = producerContext;
            this.TAG = "ProgressiveDecoder";
            this.producerListener = this.producerContext.getProducerListener();
            ImageDecodeOptions imageDecodeOptions = this.producerContext.getImageRequest().getImageDecodeOptions();
            Intrinsics.checkNotNullExpressionValue(imageDecodeOptions, "getImageDecodeOptions(...)");
            this.imageDecodeOptions = imageDecodeOptions;
            final DecodeProducer decodeProducer = this.this$0;
            JobScheduler.JobRunnable job = new JobScheduler.JobRunnable() { // from class: com.facebook.imagepipeline.producers.DecodeProducer$ProgressiveDecoder$$ExternalSyntheticLambda0
                @Override // com.facebook.imagepipeline.producers.JobScheduler.JobRunnable
                public final void run(EncodedImage encodedImage, int i) throws Throwable {
                    DecodeProducer.ProgressiveDecoder._init_$lambda$3(this.f$0, decodeProducer, maxBitmapDimension, encodedImage, i);
                }
            };
            this.jobScheduler = new JobScheduler(this.this$0.getExecutor(), job, this.imageDecodeOptions.minDecodeIntervalMs);
            this.producerContext.addCallbacks(new BaseProducerContextCallbacks() { // from class: com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder.1
                @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
                public void onIsIntermediateResultExpectedChanged() {
                    if (ProgressiveDecoder.this.producerContext.isIntermediateResultExpected()) {
                        ProgressiveDecoder.this.jobScheduler.scheduleJob();
                    }
                }

                @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
                public void onCancellationRequested() {
                    if (decodeCancellationEnabled) {
                        ProgressiveDecoder.this.handleCancellation();
                    }
                }
            });
        }

        public final int getLastScheduledScanNumber() {
            return this.lastScheduledScanNumber;
        }

        public final void setLastScheduledScanNumber(int i) {
            this.lastScheduledScanNumber = i;
        }

        private final void maybeIncreaseSampleSize(EncodedImage encodedImage) {
            if (encodedImage.getImageFormat() != DefaultImageFormats.JPEG) {
                return;
            }
            int pixelSize = BitmapUtil.getPixelSizeForBitmapConfig(this.imageDecodeOptions.bitmapConfig);
            int sampleSize = DownsampleUtil.determineSampleSizeJPEG(encodedImage, pixelSize, DecodeProducer.MAX_BITMAP_SIZE);
            encodedImage.setSampleSize(sampleSize);
        }

        /* JADX WARN: Code duplicated, block: B:61:0x012e A[Catch: all -> 0x0156, TryCatch #0 {all -> 0x0156, blocks: (B:38:0x00b5, B:41:0x00bf, B:47:0x00dc, B:49:0x00ec, B:51:0x00fa, B:55:0x0111, B:50:0x00f4, B:58:0x011c, B:60:0x0122, B:61:0x012e, B:64:0x0136, B:67:0x0140, B:70:0x014d, B:69:0x0148), top: B:76:0x00b5 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0135  */
        /* JADX WARN: Code duplicated, block: B:64:0x0136 A[Catch: all -> 0x0156, TryCatch #0 {all -> 0x0156, blocks: (B:38:0x00b5, B:41:0x00bf, B:47:0x00dc, B:49:0x00ec, B:51:0x00fa, B:55:0x0111, B:50:0x00f4, B:58:0x011c, B:60:0x0122, B:61:0x012e, B:64:0x0136, B:67:0x0140, B:70:0x014d, B:69:0x0148), top: B:76:0x00b5 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x013e A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:69:0x0148 A[Catch: all -> 0x0156, TryCatch #0 {all -> 0x0156, blocks: (B:38:0x00b5, B:41:0x00bf, B:47:0x00dc, B:49:0x00ec, B:51:0x00fa, B:55:0x0111, B:50:0x00f4, B:58:0x011c, B:60:0x0122, B:61:0x012e, B:64:0x0136, B:67:0x0140, B:70:0x014d, B:69:0x0148), top: B:76:0x00b5 }] */
        @Override // com.facebook.imagepipeline.producers.BaseConsumer
        public void onNewResultImpl(EncodedImage newResult, int status) {
            boolean fullFetch;
            FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
            if (!FrescoSystrace.isTracing()) {
                boolean isLast = BaseConsumer.INSTANCE.isLast(status);
                if (isLast) {
                    if (newResult == null) {
                        boolean cacheHit = Intrinsics.areEqual(this.producerContext.getExtra("cached_value_found"), (Object) true);
                        fullFetch = this.producerContext.getLowestPermittedRequestLevel() == ImageRequest.RequestLevel.FULL_FETCH;
                        CacheMissException exception = (fullFetch || cacheHit || !this.producerContext.getImagePipelineConfig().getExperiments().getThrowCacheMissExceptionOnCacheMiss()) ? new ExceptionWithNoStacktrace("Encoded image is null.") : new CacheMissException("Image not found in cache");
                        if (!this.producerContext.getImagePipelineConfig().getExperiments().getCancelDecodeOnCacheMiss() || fullFetch || cacheHit) {
                            handleError(exception);
                            return;
                        }
                    } else if (!newResult.isValid()) {
                        handleError(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        return;
                    }
                }
                if (updateDecodeJob(newResult, status)) {
                    boolean isPlaceholder = BaseConsumer.INSTANCE.statusHasFlag(status, 4);
                    if (isLast || isPlaceholder || this.producerContext.isIntermediateResultExpected()) {
                        this.jobScheduler.scheduleJob();
                        return;
                    }
                    return;
                }
                return;
            }
            FrescoSystrace.beginSection("DecodeProducer#onNewResultImpl");
            try {
                boolean isLast2 = BaseConsumer.INSTANCE.isLast(status);
                if (isLast2) {
                    if (newResult == null) {
                        boolean cacheHit2 = Intrinsics.areEqual(this.producerContext.getExtra("cached_value_found"), (Object) true);
                        fullFetch = this.producerContext.getLowestPermittedRequestLevel() == ImageRequest.RequestLevel.FULL_FETCH;
                        CacheMissException exception2 = (fullFetch || cacheHit2 || !this.producerContext.getImagePipelineConfig().getExperiments().getThrowCacheMissExceptionOnCacheMiss()) ? new ExceptionWithNoStacktrace("Encoded image is null.") : new CacheMissException("Image not found in cache");
                        if (!this.producerContext.getImagePipelineConfig().getExperiments().getCancelDecodeOnCacheMiss() || fullFetch || cacheHit2) {
                            handleError(exception2);
                        } else if (updateDecodeJob(newResult, status)) {
                            boolean isPlaceholder2 = BaseConsumer.INSTANCE.statusHasFlag(status, 4);
                            if (isLast2) {
                                this.jobScheduler.scheduleJob();
                            } else {
                                this.jobScheduler.scheduleJob();
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    } else if (!newResult.isValid()) {
                        handleError(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                    } else if (updateDecodeJob(newResult, status)) {
                        boolean isPlaceholder3 = BaseConsumer.INSTANCE.statusHasFlag(status, 4);
                        if (isLast2) {
                            this.jobScheduler.scheduleJob();
                        } else {
                            this.jobScheduler.scheduleJob();
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else if (updateDecodeJob(newResult, status)) {
                    boolean isPlaceholder4 = BaseConsumer.INSTANCE.statusHasFlag(status, 4);
                    if (isLast2 || isPlaceholder4 || this.producerContext.isIntermediateResultExpected()) {
                        this.jobScheduler.scheduleJob();
                    }
                    Unit unit3 = Unit.INSTANCE;
                }
            } finally {
                FrescoSystrace.endSection();
            }
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.BaseConsumer
        protected void onProgressUpdateImpl(float progress) {
            super.onProgressUpdateImpl(0.99f * progress);
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.BaseConsumer
        public void onFailureImpl(Throwable t) {
            Intrinsics.checkNotNullParameter(t, "t");
            handleError(t);
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.BaseConsumer
        public void onCancellationImpl() {
            handleCancellation();
        }

        public boolean updateDecodeJob(EncodedImage ref, int status) {
            return this.jobScheduler.updateJob(ref, status);
        }

        private final void doDecode(EncodedImage encodedImage, int status, int lastScheduledScanNumber) throws Throwable {
            String requestedSizeStr;
            int size;
            QualityInfo quality;
            long queueTime;
            int newStatus = status;
            if ((encodedImage.getImageFormat() != DefaultImageFormats.JPEG && BaseConsumer.INSTANCE.isNotLast(status)) || this.isFinished || !EncodedImage.isValid(encodedImage)) {
                return;
            }
            if (Intrinsics.areEqual(encodedImage.getImageFormat(), DefaultImageFormats.GIF) && DecodeProducer.INSTANCE.isTooBig(encodedImage, this.imageDecodeOptions)) {
                IllegalStateException e = new IllegalStateException("Image is too big to attempt decoding: w = " + encodedImage.getWidth() + ", h = " + encodedImage.getHeight() + ", pixel config = " + this.imageDecodeOptions.bitmapConfig + ", max bitmap size = 104857600");
                this.producerListener.onProducerFinishWithFailure(this.producerContext, DecodeProducer.PRODUCER_NAME, e, null);
                handleError(e);
                return;
            }
            ImageFormat imageFormat = encodedImage.getImageFormat();
            Intrinsics.checkNotNullExpressionValue(imageFormat, "getImageFormat(...)");
            String name = imageFormat.getName();
            String imageFormatStr = name == null ? "unknown" : name;
            String encodedImageSize = encodedImage.getWidth() + "x" + encodedImage.getHeight();
            String sampleSize = String.valueOf(encodedImage.getSampleSize());
            boolean isLast = BaseConsumer.INSTANCE.isLast(status);
            boolean isLastAndComplete = isLast && !BaseConsumer.INSTANCE.statusHasFlag(status, 8);
            boolean isPlaceholder = BaseConsumer.INSTANCE.statusHasFlag(status, 4);
            ResizeOptions resizeOptions = this.producerContext.getImageRequest().getResizeOptions();
            if (resizeOptions != null) {
                requestedSizeStr = resizeOptions.width + "x" + resizeOptions.height;
            } else {
                requestedSizeStr = "unknown";
            }
            try {
                long queueTime2 = this.jobScheduler.getQueuedTime();
                String requestUri = this.producerContext.getImageRequest().getSourceUri().toString();
                Intrinsics.checkNotNullExpressionValue(requestUri, "toString(...)");
                if (isLastAndComplete || isPlaceholder) {
                    size = encodedImage.getSize();
                } else {
                    try {
                        size = getIntermediateImageEndOffset(encodedImage);
                    } catch (Throwable th) {
                        th = th;
                        EncodedImage.closeSafely(encodedImage);
                        throw th;
                    }
                }
                int length = size;
                QualityInfo quality2 = (isLastAndComplete || isPlaceholder) ? ImmutableQualityInfo.FULL_QUALITY : getQualityInfo();
                this.producerListener.onProducerStart(this.producerContext, DecodeProducer.PRODUCER_NAME);
                CloseableImage image = null;
                try {
                    try {
                        Intrinsics.checkNotNull(quality2);
                        quality = quality2;
                        try {
                            try {
                                try {
                                    image = internalDecode(encodedImage, length, quality);
                                    if (encodedImage.getSampleSize() != 1) {
                                        newStatus = status | 16;
                                    }
                                    this.producerListener.onProducerFinishWithSuccess(this.producerContext, DecodeProducer.PRODUCER_NAME, getExtraMap(image, queueTime2, quality, isLast, imageFormatStr, encodedImageSize, requestedSizeStr, sampleSize));
                                    setImageExtras(encodedImage, image, lastScheduledScanNumber);
                                    handleResult(image, newStatus, encodedImage);
                                    EncodedImage.closeSafely(encodedImage);
                                } catch (DecodeException e2) {
                                    e = e2;
                                    queueTime = queueTime2;
                                    try {
                                        try {
                                            EncodedImage failedEncodedImage = e.getEncodedImage();
                                            DecodeException e3 = e;
                                            try {
                                                FLog.w(this.TAG, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e3.getMessage(), requestUri, failedEncodedImage.getFirstBytesAsHexString(10), Integer.valueOf(failedEncodedImage.getSize()));
                                                throw e3;
                                            } catch (Exception e4) {
                                                e = e4;
                                                image = null;
                                                Intrinsics.checkNotNull(quality);
                                                Map<String, String> extraMap = getExtraMap(image, queueTime, quality, isLast, imageFormatStr, encodedImageSize, requestedSizeStr, sampleSize);
                                                Exception e5 = e;
                                                this.producerListener.onProducerFinishWithFailure(this.producerContext, DecodeProducer.PRODUCER_NAME, e5, extraMap);
                                                handleError(e5);
                                                EncodedImage.closeSafely(encodedImage);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            EncodedImage.closeSafely(encodedImage);
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                    }
                                }
                            } catch (Exception e7) {
                                e = e7;
                                queueTime = queueTime2;
                                Intrinsics.checkNotNull(quality);
                                Map<String, String> extraMap2 = getExtraMap(image, queueTime, quality, isLast, imageFormatStr, encodedImageSize, requestedSizeStr, sampleSize);
                                Exception e8 = e;
                                this.producerListener.onProducerFinishWithFailure(this.producerContext, DecodeProducer.PRODUCER_NAME, e8, extraMap2);
                                handleError(e8);
                                EncodedImage.closeSafely(encodedImage);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            EncodedImage.closeSafely(encodedImage);
                            throw th;
                        }
                    } catch (DecodeException e9) {
                        e = e9;
                        quality = quality2;
                        queueTime = queueTime2;
                    } catch (Exception e10) {
                        e = e10;
                        quality = quality2;
                        queueTime = queueTime2;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }

        private final CloseableImage internalDecode(EncodedImage encodedImage, int length, QualityInfo quality) {
            boolean recover = this.this$0.getReclaimMemoryRunnable() != null && this.this$0.getRecoverFromDecoderOOM().get().booleanValue();
            try {
                CloseableImage image = this.this$0.getImageDecoder().decode(encodedImage, length, quality, this.imageDecodeOptions);
                return image;
            } catch (OutOfMemoryError e) {
                if (!recover) {
                    throw e;
                }
                this.this$0.getReclaimMemoryRunnable().run();
                System.gc();
                CloseableImage image2 = this.this$0.getImageDecoder().decode(encodedImage, length, quality, this.imageDecodeOptions);
                return image2;
            }
        }

        private final void setImageExtras(EncodedImage encodedImage, CloseableImage image, int lastScheduledScanNumber) {
            this.producerContext.putExtra("encoded_width", Integer.valueOf(encodedImage.getWidth()));
            this.producerContext.putExtra("encoded_height", Integer.valueOf(encodedImage.getHeight()));
            this.producerContext.putExtra("encoded_size", Integer.valueOf(encodedImage.getSize()));
            this.producerContext.putExtra("image_color_space", encodedImage.getColorSpace());
            if (image instanceof CloseableBitmap) {
                Bitmap underlyingBitmap = ((CloseableBitmap) image).getUnderlyingBitmap();
                Bitmap.Config config = underlyingBitmap != null ? underlyingBitmap.getConfig() : null;
                this.producerContext.putExtra("bitmap_config", String.valueOf(config));
            }
            this.producerContext.putExtra("last_scan_num", Integer.valueOf(lastScheduledScanNumber));
            if (image != null) {
                image.putExtras(this.producerContext.getExtras());
            }
        }

        private final Map<String, String> getExtraMap(CloseableImage image, long queueTime, QualityInfo quality, boolean isFinal, String imageFormatName, String encodedImageSize, String requestImageSize, String sampleSize) {
            String nonFatalErrorStr;
            Map<String, Object> extras;
            Object obj;
            String nonFatalErrorStr2 = null;
            if (!this.producerListener.requiresExtraMap(this.producerContext, DecodeProducer.PRODUCER_NAME)) {
                return null;
            }
            String queueStr = String.valueOf(queueTime);
            String qualityStr = String.valueOf(quality.isOfGoodEnoughQuality());
            String finalStr = String.valueOf(isFinal);
            if (image != null && (extras = image.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                nonFatalErrorStr2 = obj.toString();
            }
            if (image instanceof CloseableStaticBitmap) {
                Bitmap bitmap = ((CloseableStaticBitmap) image).getUnderlyingBitmap();
                if (bitmap == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                String nonFatalErrorStr3 = nonFatalErrorStr2;
                String sizeStr = bitmap.getWidth() + "x" + bitmap.getHeight();
                Map tmpMap = new HashMap(8);
                tmpMap.put("bitmapSize", sizeStr);
                tmpMap.put("queueTime", queueStr);
                tmpMap.put("hasGoodQuality", qualityStr);
                tmpMap.put("isFinal", finalStr);
                tmpMap.put("encodedImageSize", encodedImageSize);
                tmpMap.put("imageFormat", imageFormatName);
                tmpMap.put("requestedImageSize", requestImageSize);
                tmpMap.put("sampleSize", sampleSize);
                tmpMap.put("byteCount", new StringBuilder().append(bitmap.getByteCount()).toString());
                if (nonFatalErrorStr3 == null) {
                    nonFatalErrorStr = nonFatalErrorStr3;
                } else {
                    nonFatalErrorStr = nonFatalErrorStr3;
                    tmpMap.put("non_fatal_decode_error", nonFatalErrorStr);
                }
                return ImmutableMap.copyOf(tmpMap);
            }
            String nonFatalErrorStr4 = nonFatalErrorStr2;
            Map tmpMap2 = new HashMap(7);
            tmpMap2.put("queueTime", queueStr);
            tmpMap2.put("hasGoodQuality", qualityStr);
            tmpMap2.put("isFinal", finalStr);
            tmpMap2.put("encodedImageSize", encodedImageSize);
            tmpMap2.put("imageFormat", imageFormatName);
            tmpMap2.put("requestedImageSize", requestImageSize);
            tmpMap2.put("sampleSize", sampleSize);
            if (nonFatalErrorStr4 != null) {
                tmpMap2.put("non_fatal_decode_error", nonFatalErrorStr4);
            }
            return ImmutableMap.copyOf(tmpMap2);
        }

        private final void maybeFinish(boolean shouldFinish) {
            synchronized (this) {
                if (shouldFinish) {
                    if (!this.isFinished) {
                        getConsumer().onProgressUpdate(1.0f);
                        this.isFinished = true;
                        Unit unit = Unit.INSTANCE;
                        this.jobScheduler.clearJob();
                    }
                }
            }
        }

        private final void handleResult(CloseableImage decodedImage, int status, EncodedImage encodedImage) {
            Iterable decodedOriginalImageAnalyzers;
            CloseableReference<CloseableImage> closeableReferenceCreate = this.this$0.getCloseableReferenceFactory().create(decodedImage);
            try {
                boolean isLast = BaseConsumer.INSTANCE.isLast(status);
                maybeFinish(isLast);
                if (isLast && (decodedOriginalImageAnalyzers = this.this$0.getDecodedOriginalImageAnalyzers()) != null) {
                    Iterable $this$forEach$iv = decodedOriginalImageAnalyzers;
                    for (Object element$iv : $this$forEach$iv) {
                        DecodedOriginalImageAnalyzer it = (DecodedOriginalImageAnalyzer) element$iv;
                        if (closeableReferenceCreate != null) {
                            it.analyze(this.producerContext, closeableReferenceCreate, encodedImage);
                        }
                    }
                }
                getConsumer().onNewResult(closeableReferenceCreate, status);
            } finally {
                CloseableReference.closeSafely(closeableReferenceCreate);
            }
        }

        private final void handleError(Throwable t) {
            maybeFinish(true);
            getConsumer().onFailure(t);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void handleCancellation() {
            maybeFinish(true);
            getConsumer().onCancellation();
        }

        static final void _init_$lambda$3(ProgressiveDecoder this$0, DecodeProducer this$1, int $maxBitmapDimension, EncodedImage encodedImage, int status) throws Throwable {
            if (encodedImage != null) {
                ImageRequest request = this$0.producerContext.getImageRequest();
                this$0.producerContext.putExtra("image_format", encodedImage.getImageFormat().getName());
                encodedImage.setSource(request.getSourceUri().toString());
                DownsampleMode requestDownsampleMode = request.getDownsampleOverride();
                if (requestDownsampleMode == null) {
                    requestDownsampleMode = this$1.getDownsampleMode();
                }
                boolean isResizingDone = BaseConsumer.INSTANCE.statusHasFlag(status, 16);
                boolean shouldAdjustSampleSize = (requestDownsampleMode == DownsampleMode.ALWAYS || (requestDownsampleMode == DownsampleMode.AUTO && !isResizingDone)) && (this$1.getDownsampleEnabledForNetwork() || !UriUtil.isNetworkUri(request.getSourceUri()));
                if (shouldAdjustSampleSize) {
                    RotationOptions rotationOptions = request.getRotationOptions();
                    Intrinsics.checkNotNullExpressionValue(rotationOptions, "getRotationOptions(...)");
                    encodedImage.setSampleSize(DownsampleUtil.determineSampleSize(rotationOptions, request.getResizeOptions(), encodedImage, $maxBitmapDimension));
                }
                if (this$0.producerContext.getImagePipelineConfig().getExperiments().getDownsampleIfLargeBitmap()) {
                    this$0.maybeIncreaseSampleSize(encodedImage);
                }
                this$0.doDecode(encodedImage, status, this$0.lastScheduledScanNumber);
            }
        }
    }

    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B3\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer$LocalImagesProgressiveDecoder;", "Lcom/facebook/imagepipeline/producers/DecodeProducer$ProgressiveDecoder;", "Lcom/facebook/imagepipeline/producers/DecodeProducer;", "consumer", "Lcom/facebook/imagepipeline/producers/Consumer;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "producerContext", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "decodeCancellationEnabled", "", "maxBitmapDimension", "", "<init>", "(Lcom/facebook/imagepipeline/producers/DecodeProducer;Lcom/facebook/imagepipeline/producers/Consumer;Lcom/facebook/imagepipeline/producers/ProducerContext;ZI)V", "updateDecodeJob", "encodedImage", "Lcom/facebook/imagepipeline/image/EncodedImage;", "status", "getIntermediateImageEndOffset", "qualityInfo", "Lcom/facebook/imagepipeline/image/QualityInfo;", "getQualityInfo", "()Lcom/facebook/imagepipeline/image/QualityInfo;", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class LocalImagesProgressiveDecoder extends ProgressiveDecoder {
        final /* synthetic */ DecodeProducer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocalImagesProgressiveDecoder(DecodeProducer this$0, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, boolean decodeCancellationEnabled, int maxBitmapDimension) {
            super(this$0, consumer, producerContext, decodeCancellationEnabled, maxBitmapDimension);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            this.this$0 = this$0;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public synchronized boolean updateDecodeJob(EncodedImage encodedImage, int status) {
            boolean zUpdateDecodeJob;
            if (BaseConsumer.INSTANCE.isNotLast(status)) {
                zUpdateDecodeJob = false;
            } else {
                zUpdateDecodeJob = super.updateDecodeJob(encodedImage, status);
            }
            return zUpdateDecodeJob;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public int getIntermediateImageEndOffset(EncodedImage encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return encodedImage.getSize();
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public QualityInfo getQualityInfo() {
            QualityInfo qualityInfoOf = ImmutableQualityInfo.of(0, false, false);
            Intrinsics.checkNotNullExpressionValue(qualityInfoOf, "of(...)");
            return qualityInfoOf;
        }
    }

    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002BC\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer$NetworkImagesProgressiveDecoder;", "Lcom/facebook/imagepipeline/producers/DecodeProducer$ProgressiveDecoder;", "Lcom/facebook/imagepipeline/producers/DecodeProducer;", "consumer", "Lcom/facebook/imagepipeline/producers/Consumer;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "producerContext", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "progressiveJpegParser", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegParser;", "progressiveJpegConfig", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "decodeCancellationEnabled", "", "maxBitmapDimension", "", "<init>", "(Lcom/facebook/imagepipeline/producers/DecodeProducer;Lcom/facebook/imagepipeline/producers/Consumer;Lcom/facebook/imagepipeline/producers/ProducerContext;Lcom/facebook/imagepipeline/decoder/ProgressiveJpegParser;Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;ZI)V", "getProducerContext", "()Lcom/facebook/imagepipeline/producers/ProducerContext;", "getProgressiveJpegParser", "()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegParser;", "getProgressiveJpegConfig", "()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "updateDecodeJob", "encodedImage", "Lcom/facebook/imagepipeline/image/EncodedImage;", "status", "getIntermediateImageEndOffset", "qualityInfo", "Lcom/facebook/imagepipeline/image/QualityInfo;", "getQualityInfo", "()Lcom/facebook/imagepipeline/image/QualityInfo;", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class NetworkImagesProgressiveDecoder extends ProgressiveDecoder {
        private final ProducerContext producerContext;
        private final ProgressiveJpegConfig progressiveJpegConfig;
        private final ProgressiveJpegParser progressiveJpegParser;
        final /* synthetic */ DecodeProducer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkImagesProgressiveDecoder(DecodeProducer this$0, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, ProgressiveJpegParser progressiveJpegParser, ProgressiveJpegConfig progressiveJpegConfig, boolean decodeCancellationEnabled, int maxBitmapDimension) {
            super(this$0, consumer, producerContext, decodeCancellationEnabled, maxBitmapDimension);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            Intrinsics.checkNotNullParameter(progressiveJpegParser, "progressiveJpegParser");
            Intrinsics.checkNotNullParameter(progressiveJpegConfig, "progressiveJpegConfig");
            this.this$0 = this$0;
            this.producerContext = producerContext;
            this.progressiveJpegParser = progressiveJpegParser;
            this.progressiveJpegConfig = progressiveJpegConfig;
            setLastScheduledScanNumber(0);
        }

        public final ProducerContext getProducerContext() {
            return this.producerContext;
        }

        public final ProgressiveJpegParser getProgressiveJpegParser() {
            return this.progressiveJpegParser;
        }

        public final ProgressiveJpegConfig getProgressiveJpegConfig() {
            return this.progressiveJpegConfig;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public synchronized boolean updateDecodeJob(EncodedImage encodedImage, int status) {
            if (encodedImage == null) {
                return false;
            }
            boolean ret = super.updateDecodeJob(encodedImage, status);
            if ((BaseConsumer.INSTANCE.isNotLast(status) || BaseConsumer.INSTANCE.statusHasFlag(status, 8)) && !BaseConsumer.INSTANCE.statusHasFlag(status, 4) && EncodedImage.isValid(encodedImage) && encodedImage.getImageFormat() == DefaultImageFormats.JPEG) {
                if (!this.progressiveJpegParser.parseMoreData(encodedImage)) {
                    return false;
                }
                int scanNum = this.progressiveJpegParser.getBestScanNumber();
                if (scanNum <= getLastScheduledScanNumber()) {
                    return false;
                }
                if (scanNum < this.progressiveJpegConfig.getNextScanNumberToDecode(this.producerContext.getImageRequest(), getLastScheduledScanNumber()) && !this.progressiveJpegParser.isEndMarkerRead()) {
                    return false;
                }
                setLastScheduledScanNumber(scanNum);
            }
            return ret;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public int getIntermediateImageEndOffset(EncodedImage encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return this.progressiveJpegParser.getBestScanEndOffset();
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public QualityInfo getQualityInfo() {
            QualityInfo qualityInfo = this.progressiveJpegConfig.getQualityInfo(this.producerContext.getImageRequest(), this.progressiveJpegParser.getBestScanNumber());
            Intrinsics.checkNotNullExpressionValue(qualityInfo, "getQualityInfo(...)");
            return qualityInfo;
        }
    }

    /* JADX INFO: compiled from: DecodeProducer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer$Companion;", "", "<init>", "()V", "PRODUCER_NAME", "", "DECODE_EXCEPTION_MESSAGE_NUM_HEADER_BYTES", "", "MAX_BITMAP_SIZE", "EXTRA_BITMAP_SIZE", "EXTRA_HAS_GOOD_QUALITY", "EXTRA_IS_FINAL", "EXTRA_IMAGE_FORMAT_NAME", "EXTRA_BITMAP_BYTES", "ENCODED_IMAGE_SIZE", "REQUESTED_IMAGE_SIZE", "SAMPLE_SIZE", "NON_FATAL_DECODE_ERROR", "isTooBig", "", "encodedImage", "Lcom/facebook/imagepipeline/image/EncodedImage;", "imageDecodeOptions", "Lcom/facebook/imagepipeline/common/ImageDecodeOptions;", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isTooBig(EncodedImage encodedImage, ImageDecodeOptions imageDecodeOptions) {
            long w = encodedImage.getWidth();
            long h = encodedImage.getHeight();
            int size = BitmapUtil.getPixelSizeForBitmapConfig(imageDecodeOptions.bitmapConfig);
            return (w * h) * ((long) size) > StatFsHelper.DEFAULT_DISK_RED_LEVEL_IN_BYTES;
        }
    }
}
