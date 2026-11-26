package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.util.Pools;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.DecodeBufferHelper;
import com.facebook.common.streams.LimitedInputStream;
import com.facebook.common.streams.TailAppendingInputStream;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.memory.BitmapPool;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DefaultRawBitmapDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\"\b\u0002\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ<\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J<\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J,\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J@\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J.\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010%\u001a\u00020&H\u0016JX\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010(\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020&H\u0016J\"\u0010+\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/facebook/imagepipeline/platform/DefaultRawBitmapDecoder;", "Lcom/facebook/imagepipeline/platform/RawBitmapDecoder;", "decodeBuffers", "Landroidx/core/util/Pools$Pool;", "Ljava/nio/ByteBuffer;", "platformDecoderOptions", "Lcom/facebook/imagepipeline/platform/PlatformDecoderOptions;", "bitmapPool", "Lcom/facebook/imagepipeline/memory/BitmapPool;", "bitmapSizeCalculator", "Lkotlin/Function3;", "", "Landroid/graphics/BitmapFactory$Options;", "<init>", "(Landroidx/core/util/Pools$Pool;Lcom/facebook/imagepipeline/platform/PlatformDecoderOptions;Lcom/facebook/imagepipeline/memory/BitmapPool;Lkotlin/jvm/functions/Function3;)V", "preverificationHelper", "Lcom/facebook/imagepipeline/platform/PreverificationHelper;", "decode", "Landroid/graphics/Bitmap;", UriUtil.DATA_SCHEME, "", TypedValues.Cycle.S_WAVE_OFFSET, "length", "bitmapConfig", "Landroid/graphics/Bitmap$Config;", "sampleSize", "colorSpace", "Landroid/graphics/ColorSpace;", "decodeByteArray", "stream", "Ljava/io/InputStream;", "decodeStream", "prePassStream", "regionToDecode", "Landroid/graphics/Rect;", "inputStream", "options", "handlesJpegEoiAppendNatively", "", "decodeJpeg", "jpegStream", "encodedImageSize", "isJpegComplete", "buildDecodeOptions", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultRawBitmapDecoder implements RawBitmapDecoder {
    private static final byte[] EOI_TAIL = {-1, -39};
    private static final int MAX_DECODE_DIMENSION = 32768;
    private static final String TAG = "DefaultRawBitmapDecoder";
    private final BitmapPool bitmapPool;
    private final Function3<Integer, Integer, BitmapFactory.Options, Integer> bitmapSizeCalculator;
    private final Pools.Pool<ByteBuffer> decodeBuffers;
    private final PlatformDecoderOptions platformDecoderOptions;
    private final PreverificationHelper preverificationHelper;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultRawBitmapDecoder(Pools.Pool<ByteBuffer> decodeBuffers, PlatformDecoderOptions platformDecoderOptions, BitmapPool bitmapPool, Function3<? super Integer, ? super Integer, ? super BitmapFactory.Options, Integer> function3) {
        Intrinsics.checkNotNullParameter(decodeBuffers, "decodeBuffers");
        Intrinsics.checkNotNullParameter(platformDecoderOptions, "platformDecoderOptions");
        this.decodeBuffers = decodeBuffers;
        this.platformDecoderOptions = platformDecoderOptions;
        this.bitmapPool = bitmapPool;
        this.bitmapSizeCalculator = function3;
        this.preverificationHelper = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
    }

    public /* synthetic */ DefaultRawBitmapDecoder(Pools.Pool pool, PlatformDecoderOptions platformDecoderOptions, BitmapPool bitmapPool, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pool, platformDecoderOptions, (i & 4) != 0 ? null : bitmapPool, (i & 8) != 0 ? null : function3);
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(byte[] data, int offset, int length, Bitmap.Config bitmapConfig, int sampleSize, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        if (this.platformDecoderOptions.getPreferByteArrayDecode() && this.bitmapPool == null) {
            return decodeByteArray(data, offset, length, bitmapConfig, sampleSize, colorSpace);
        }
        return decode(new ByteArrayInputStream(data, offset, length), bitmapConfig, sampleSize, colorSpace);
    }

    private final Bitmap decodeByteArray(byte[] data, int offset, int length, Bitmap.Config bitmapConfig, int sampleSize, ColorSpace colorSpace) {
        ColorSpace colorSpace2;
        Bitmap bitmapDecodeByteArray = null;
        BitmapFactory.Options options = buildDecodeOptions(sampleSize, null, bitmapConfig);
        if (Build.VERSION.SDK_INT >= 26 && (this.platformDecoderOptions.getForceSrgbColorSpace() || colorSpace != null)) {
            if (colorSpace == null) {
                colorSpace2 = ColorSpace.get(ColorSpace.Named.SRGB);
                Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
            } else {
                colorSpace2 = colorSpace;
            }
            options.inPreferredColorSpace = colorSpace2;
        }
        if (this.platformDecoderOptions.getEnableDecodeDimensionValidation()) {
            BitmapFactory.Options boundsOptions = new BitmapFactory.Options();
            boundsOptions.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(data, offset, length, boundsOptions);
            int w = boundsOptions.outWidth;
            int h = boundsOptions.outHeight;
            if (w <= 0 || h <= 0 || w > 32768 || h > 32768) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String message = String.format(Locale.ROOT, "Rejecting decode with invalid dimensions: %dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(w), Integer.valueOf(h)}, 2));
                Intrinsics.checkNotNullExpressionValue(message, "format(...)");
                FLog.e(TAG, message);
                PlatformDecoderOptions.DecoderErrorReporter errorReporter = this.platformDecoderOptions.getErrorReporter();
                if (errorReporter != null) {
                    errorReporter.reportError("DECODE_DIMENSION_VALIDATION", message, null);
                }
                return null;
            }
        }
        ByteBuffer byteBuffer = this.decodeBuffers.acquire();
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(DecodeBufferHelper.getRecommendedDecodeBufferSize());
        }
        try {
            try {
                try {
                    options.inTempStorage = byteBuffer.array();
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(data, offset, length, options);
                } catch (Error error) {
                    if (!this.platformDecoderOptions.getCatchNativeDecoderErrors()) {
                        throw error;
                    }
                    FLog.e(TAG, "Native decoder error", error);
                    PlatformDecoderOptions.DecoderErrorReporter errorReporter2 = this.platformDecoderOptions.getErrorReporter();
                    if (errorReporter2 != null) {
                        errorReporter2.reportError("NATIVE_DECODER_ERROR", "Native decoder error", error);
                    }
                } catch (RuntimeException re) {
                    if (!this.platformDecoderOptions.getCatchNativeDecoderErrors()) {
                        throw re;
                    }
                    FLog.e(TAG, "Native decoder error", re);
                    PlatformDecoderOptions.DecoderErrorReporter errorReporter3 = this.platformDecoderOptions.getErrorReporter();
                    if (errorReporter3 != null) {
                        errorReporter3.reportError("NATIVE_DECODER_ERROR", "Native decoder error", re);
                    }
                }
            } catch (IllegalArgumentException e) {
                Bitmap naiveDecodedBitmap = BitmapFactory.decodeByteArray(data, offset, length);
                if (naiveDecodedBitmap != null) {
                    bitmapDecodeByteArray = naiveDecodedBitmap;
                } else {
                    if (!this.platformDecoderOptions.getCatchNativeDecoderErrors()) {
                        throw e;
                    }
                    FLog.e(TAG, "Native decoder error", e);
                    PlatformDecoderOptions.DecoderErrorReporter errorReporter4 = this.platformDecoderOptions.getErrorReporter();
                    if (errorReporter4 != null) {
                        errorReporter4.reportError("NATIVE_DECODER_ERROR", "Native decoder error", e);
                    }
                }
            }
            Pools.Pool<ByteBuffer> pool = this.decodeBuffers;
            Intrinsics.checkNotNull(byteBuffer);
            pool.release(byteBuffer);
            return bitmapDecodeByteArray;
        } catch (Throwable th) {
            Pools.Pool<ByteBuffer> pool2 = this.decodeBuffers;
            Intrinsics.checkNotNull(byteBuffer);
            pool2.release(byteBuffer);
            throw th;
        }
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(InputStream stream, Bitmap.Config bitmapConfig, int sampleSize, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        BitmapFactory.Options options = buildDecodeOptions(sampleSize, null, bitmapConfig);
        try {
            return decode(stream, options, (Rect) null, colorSpace);
        } catch (Error error) {
            if (this.platformDecoderOptions.getCatchNativeDecoderErrors()) {
                FLog.e(TAG, "Native decoder error", error);
                PlatformDecoderOptions.DecoderErrorReporter errorReporter = this.platformDecoderOptions.getErrorReporter();
                if (errorReporter == null) {
                    return null;
                }
                errorReporter.reportError("NATIVE_DECODER_ERROR", "Native decoder error", error);
                return null;
            }
            throw error;
        }
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(InputStream decodeStream, InputStream prePassStream, int sampleSize, Bitmap.Config bitmapConfig, Rect regionToDecode, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(decodeStream, "decodeStream");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        BitmapFactory.Options options = buildDecodeOptions(sampleSize, prePassStream, bitmapConfig);
        return decode(decodeStream, options, regionToDecode, colorSpace);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d A[Catch: Error -> 0x01a3, RuntimeException -> 0x01d1, IllegalArgumentException -> 0x01dc, TryCatch #7 {Error -> 0x01a3, IllegalArgumentException -> 0x01dc, RuntimeException -> 0x01d1, blocks: (B:55:0x0109, B:57:0x010d, B:59:0x0117, B:79:0x0154, B:85:0x0164, B:86:0x016c, B:88:0x016f, B:90:0x0179, B:96:0x0190, B:98:0x019a, B:99:0x01a2, B:63:0x0123, B:70:0x013e, B:82:0x015f, B:83:0x0162, B:77:0x0150, B:65:0x012b, B:67:0x0137, B:75:0x0145, B:94:0x0185), top: B:149:0x0109, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0117 A[Catch: Error -> 0x01a3, RuntimeException -> 0x01d1, IllegalArgumentException -> 0x01dc, TRY_LEAVE, TryCatch #7 {Error -> 0x01a3, IllegalArgumentException -> 0x01dc, RuntimeException -> 0x01d1, blocks: (B:55:0x0109, B:57:0x010d, B:59:0x0117, B:79:0x0154, B:85:0x0164, B:86:0x016c, B:88:0x016f, B:90:0x0179, B:96:0x0190, B:98:0x019a, B:99:0x01a2, B:63:0x0123, B:70:0x013e, B:82:0x015f, B:83:0x0162, B:77:0x0150, B:65:0x012b, B:67:0x0137, B:75:0x0145, B:94:0x0185), top: B:149:0x0109, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x0137 A[Catch: all -> 0x0142, IOException -> 0x0144, TRY_LEAVE, TryCatch #4 {IOException -> 0x0144, blocks: (B:65:0x012b, B:67:0x0137), top: B:142:0x012b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x013e A[Catch: all -> 0x0163, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0163, blocks: (B:63:0x0123, B:70:0x013e, B:82:0x015f, B:83:0x0162, B:77:0x0150, B:65:0x012b, B:67:0x0137, B:75:0x0145), top: B:143:0x0123, outer: #7, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x016f A[Catch: Error -> 0x01a3, RuntimeException -> 0x01d1, IllegalArgumentException -> 0x01dc, TryCatch #7 {Error -> 0x01a3, IllegalArgumentException -> 0x01dc, RuntimeException -> 0x01d1, blocks: (B:55:0x0109, B:57:0x010d, B:59:0x0117, B:79:0x0154, B:85:0x0164, B:86:0x016c, B:88:0x016f, B:90:0x0179, B:96:0x0190, B:98:0x019a, B:99:0x01a2, B:63:0x0123, B:70:0x013e, B:82:0x015f, B:83:0x0162, B:77:0x0150, B:65:0x012b, B:67:0x0137, B:75:0x0145, B:94:0x0185), top: B:149:0x0109, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0179 A[Catch: Error -> 0x01a3, RuntimeException -> 0x01d1, IllegalArgumentException -> 0x01dc, TRY_LEAVE, TryCatch #7 {Error -> 0x01a3, IllegalArgumentException -> 0x01dc, RuntimeException -> 0x01d1, blocks: (B:55:0x0109, B:57:0x010d, B:59:0x0117, B:79:0x0154, B:85:0x0164, B:86:0x016c, B:88:0x016f, B:90:0x0179, B:96:0x0190, B:98:0x019a, B:99:0x01a2, B:63:0x0123, B:70:0x013e, B:82:0x015f, B:83:0x0162, B:77:0x0150, B:65:0x012b, B:67:0x0137, B:75:0x0145, B:94:0x0185), top: B:149:0x0109, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0183  */
    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(InputStream inputStream, BitmapFactory.Options options, Rect regionToDecode, ColorSpace colorSpace) {
        int targetHeight;
        int targetHeight2;
        Bitmap bitmapToReuse;
        Bitmap decodedBitmap;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        BitmapPool bitmapPool;
        BitmapPool bitmapPool2;
        BitmapPool bitmapPool3;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        BitmapRegionDecoder bitmapRegionDecoder;
        ColorSpace colorSpace2;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(options, "options");
        int targetWidth = options.outWidth;
        int targetHeight3 = options.outHeight;
        if (this.platformDecoderOptions.getEnableDecodeDimensionValidation() && (targetWidth <= 0 || targetHeight3 <= 0 || targetWidth > 32768 || targetHeight3 > 32768)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String message = String.format(Locale.ROOT, "Rejecting decode with invalid dimensions: %dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(targetWidth), Integer.valueOf(targetHeight3)}, 2));
            Intrinsics.checkNotNullExpressionValue(message, "format(...)");
            FLog.e(TAG, message);
            PlatformDecoderOptions.DecoderErrorReporter errorReporter = this.platformDecoderOptions.getErrorReporter();
            if (errorReporter != null) {
                errorReporter.reportError("DECODE_DIMENSION_VALIDATION", message, null);
            }
            return null;
        }
        if (regionToDecode != null) {
            int targetWidth2 = regionToDecode.width() / options.inSampleSize;
            targetHeight = regionToDecode.height() / options.inSampleSize;
            targetHeight2 = targetWidth2;
        } else {
            targetHeight = targetHeight3;
            targetHeight2 = targetWidth;
        }
        boolean shouldUseHardwareBitmapConfig = false;
        if (Build.VERSION.SDK_INT >= 26) {
            PreverificationHelper preverificationHelper = this.preverificationHelper;
            shouldUseHardwareBitmapConfig = preverificationHelper != null && preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig);
        }
        if (regionToDecode != null || !shouldUseHardwareBitmapConfig) {
            if (regionToDecode != null && shouldUseHardwareBitmapConfig) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            if (!this.platformDecoderOptions.getAvoidPoolGet() && this.bitmapPool != null && this.bitmapSizeCalculator != null) {
                int sizeInBytes = this.bitmapSizeCalculator.invoke(Integer.valueOf(targetHeight2), Integer.valueOf(targetHeight), options).intValue();
                Bitmap bitmapToReuse2 = this.bitmapPool.get(sizeInBytes);
                if (bitmapToReuse2 == null) {
                    throw new NullPointerException("BitmapPool.get returned null");
                }
                bitmapToReuse = bitmapToReuse2;
            }
            options.inBitmap = bitmapToReuse;
            if (Build.VERSION.SDK_INT >= 26 && (this.platformDecoderOptions.getForceSrgbColorSpace() || colorSpace != null)) {
                if (colorSpace == null) {
                    colorSpace2 = ColorSpace.get(ColorSpace.Named.SRGB);
                    Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
                } else {
                    colorSpace2 = colorSpace;
                }
                options.inPreferredColorSpace = colorSpace2;
            }
            decodedBitmap = null;
            if (regionToDecode != null && bitmapToReuse != null) {
                try {
                    if (options.inPreferredConfig != null) {
                        byteBuffer3 = this.decodeBuffers.acquire();
                        if (byteBuffer3 == null) {
                            byteBuffer4 = ByteBuffer.allocate(DecodeBufferHelper.getRecommendedDecodeBufferSize());
                        } else {
                            byteBuffer4 = byteBuffer3;
                        }
                        try {
                            options.inTempStorage = byteBuffer4.array();
                            bitmapRegionDecoder = null;
                            try {
                                try {
                                    bitmapToReuse.reconfigure(targetHeight2, targetHeight, options.inPreferredConfig);
                                    bitmapRegionDecoder = BitmapRegionDecoder.newInstance(inputStream, true);
                                    decodedBitmap = bitmapRegionDecoder != null ? bitmapRegionDecoder.decodeRegion(regionToDecode, options) : null;
                                    if (bitmapRegionDecoder != null) {
                                        bitmapRegionDecoder.recycle();
                                    }
                                } catch (IOException e) {
                                    FLog.e(TAG, "Could not decode region %s, decoding full bitmap instead.", regionToDecode);
                                    if (bitmapRegionDecoder != null) {
                                        bitmapRegionDecoder.recycle();
                                    }
                                }
                                Pools.Pool<ByteBuffer> pool = this.decodeBuffers;
                                Intrinsics.checkNotNull(byteBuffer4);
                                pool.release(byteBuffer4);
                            } catch (Throwable th) {
                                if (bitmapRegionDecoder != null) {
                                    bitmapRegionDecoder.recycle();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            Pools.Pool<ByteBuffer> pool2 = this.decodeBuffers;
                            Intrinsics.checkNotNull(byteBuffer4);
                            pool2.release(byteBuffer4);
                            throw th2;
                        }
                    }
                } catch (Error error) {
                    if (bitmapToReuse != null && (bitmapPool3 = this.bitmapPool) != null) {
                        bitmapPool3.release(bitmapToReuse);
                    }
                    if (!this.platformDecoderOptions.getCatchNativeDecoderErrors()) {
                        throw error;
                    }
                    FLog.e(TAG, "Native decoder error", error);
                    PlatformDecoderOptions.DecoderErrorReporter errorReporter2 = this.platformDecoderOptions.getErrorReporter();
                    if (errorReporter2 != null) {
                        errorReporter2.reportError("NATIVE_DECODER_ERROR", "Native decoder error", error);
                    }
                    return null;
                } catch (IllegalArgumentException e2) {
                    if (bitmapToReuse != null && (bitmapPool2 = this.bitmapPool) != null) {
                        bitmapPool2.release(bitmapToReuse);
                    }
                    try {
                        inputStream.reset();
                        Bitmap naiveDecodedBitmap = BitmapFactory.decodeStream(inputStream);
                        if (naiveDecodedBitmap != null) {
                            return naiveDecodedBitmap;
                        }
                        throw e2;
                    } catch (IOException e3) {
                        throw e2;
                    }
                } catch (RuntimeException re) {
                    if (bitmapToReuse != null && (bitmapPool = this.bitmapPool) != null) {
                        bitmapPool.release(bitmapToReuse);
                    }
                    throw re;
                }
            }
            if (decodedBitmap == null) {
                byteBuffer = this.decodeBuffers.acquire();
                if (byteBuffer == null) {
                    byteBuffer2 = ByteBuffer.allocate(DecodeBufferHelper.getRecommendedDecodeBufferSize());
                } else {
                    byteBuffer2 = byteBuffer;
                }
                try {
                    options.inTempStorage = byteBuffer2.array();
                    decodedBitmap = BitmapFactory.decodeStream(inputStream, null, options);
                    Pools.Pool<ByteBuffer> pool3 = this.decodeBuffers;
                    Intrinsics.checkNotNull(byteBuffer2);
                    pool3.release(byteBuffer2);
                } catch (Throwable th3) {
                    Pools.Pool<ByteBuffer> pool4 = this.decodeBuffers;
                    Intrinsics.checkNotNull(byteBuffer2);
                    pool4.release(byteBuffer2);
                    throw th3;
                }
            }
            if (bitmapToReuse != null || bitmapToReuse == decodedBitmap) {
                return decodedBitmap;
            }
            BitmapPool bitmapPool4 = this.bitmapPool;
            if (bitmapPool4 != null) {
                bitmapPool4.release(bitmapToReuse);
            }
            if (decodedBitmap != null) {
                decodedBitmap.recycle();
            }
            throw new IllegalStateException();
        }
        options.inMutable = false;
        bitmapToReuse = null;
        options.inBitmap = bitmapToReuse;
        if (Build.VERSION.SDK_INT >= 26) {
            if (colorSpace == null) {
                colorSpace2 = ColorSpace.get(ColorSpace.Named.SRGB);
                Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
            } else {
                colorSpace2 = colorSpace;
            }
            options.inPreferredColorSpace = colorSpace2;
        }
        decodedBitmap = null;
        if (regionToDecode != null) {
            if (options.inPreferredConfig != null) {
                byteBuffer3 = this.decodeBuffers.acquire();
                if (byteBuffer3 == null) {
                    byteBuffer4 = ByteBuffer.allocate(DecodeBufferHelper.getRecommendedDecodeBufferSize());
                } else {
                    byteBuffer4 = byteBuffer3;
                }
                options.inTempStorage = byteBuffer4.array();
                bitmapRegionDecoder = null;
                bitmapToReuse.reconfigure(targetHeight2, targetHeight, options.inPreferredConfig);
                bitmapRegionDecoder = BitmapRegionDecoder.newInstance(inputStream, true);
                if (bitmapRegionDecoder != null) {
                }
                if (bitmapRegionDecoder != null) {
                    bitmapRegionDecoder.recycle();
                }
                Pools.Pool<ByteBuffer> pool5 = this.decodeBuffers;
                Intrinsics.checkNotNull(byteBuffer4);
                pool5.release(byteBuffer4);
            }
        }
        if (decodedBitmap == null) {
            byteBuffer = this.decodeBuffers.acquire();
            if (byteBuffer == null) {
                byteBuffer2 = ByteBuffer.allocate(DecodeBufferHelper.getRecommendedDecodeBufferSize());
            } else {
                byteBuffer2 = byteBuffer;
            }
            options.inTempStorage = byteBuffer2.array();
            decodedBitmap = BitmapFactory.decodeStream(inputStream, null, options);
            Pools.Pool<ByteBuffer> pool6 = this.decodeBuffers;
            Intrinsics.checkNotNull(byteBuffer2);
            pool6.release(byteBuffer2);
        }
        if (bitmapToReuse != null) {
        }
        return decodedBitmap;
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public boolean handlesJpegEoiAppendNatively() {
        return true;
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decodeJpeg(InputStream jpegStream, InputStream prePassStream, int sampleSize, Bitmap.Config bitmapConfig, Rect regionToDecode, ColorSpace colorSpace, int encodedImageSize, int length, boolean isJpegComplete) {
        Intrinsics.checkNotNullParameter(jpegStream, "jpegStream");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        BitmapFactory.Options options = buildDecodeOptions(sampleSize, prePassStream, bitmapConfig);
        InputStream stream = jpegStream;
        if (encodedImageSize > length) {
            stream = new LimitedInputStream(stream, length);
        }
        if (!isJpegComplete) {
            stream = new TailAppendingInputStream(stream, EOI_TAIL);
        }
        try {
            return decode(stream, options, regionToDecode, colorSpace);
        } finally {
            try {
                stream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private final BitmapFactory.Options buildDecodeOptions(int sampleSize, InputStream prePassStream, Bitmap.Config bitmapConfig) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = sampleSize;
        boolean z = true;
        options.inJustDecodeBounds = true;
        options.inDither = this.platformDecoderOptions.getEnableDither();
        boolean isHardwareBitmap = Build.VERSION.SDK_INT >= 26 && bitmapConfig == Bitmap.Config.HARDWARE;
        if (!isHardwareBitmap) {
            options.inPreferredConfig = bitmapConfig;
        }
        if (this.platformDecoderOptions.getDecodeImmutableBitmaps() && this.bitmapPool == null) {
            z = false;
        }
        options.inMutable = z;
        if (isHardwareBitmap) {
            options.inMutable = false;
        }
        if (prePassStream != null) {
            BitmapFactory.decodeStream(prePassStream, null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (isHardwareBitmap) {
            options.inPreferredConfig = bitmapConfig;
        }
        options.inJustDecodeBounds = false;
        return options;
    }
}
