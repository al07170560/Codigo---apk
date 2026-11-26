package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$ImageInfo;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$Source;
import android.graphics.Rect;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.util.Pools;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.DecodeBufferHelper;
import com.facebook.common.util.UriUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EfficientRawBitmapDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ<\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J<\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/facebook/imagepipeline/platform/EfficientRawBitmapDecoder;", "Lcom/facebook/imagepipeline/platform/RawBitmapDecoder;", "decodeBuffers", "Landroidx/core/util/Pools$Pool;", "Ljava/nio/ByteBuffer;", "platformDecoderOptions", "Lcom/facebook/imagepipeline/platform/PlatformDecoderOptions;", "<init>", "(Landroidx/core/util/Pools$Pool;Lcom/facebook/imagepipeline/platform/PlatformDecoderOptions;)V", "decode", "Landroid/graphics/Bitmap;", UriUtil.DATA_SCHEME, "", TypedValues.Cycle.S_WAVE_OFFSET, "", "length", "bitmapConfig", "Landroid/graphics/Bitmap$Config;", "sampleSize", "colorSpace", "Landroid/graphics/ColorSpace;", "decodeInternal", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EfficientRawBitmapDecoder implements RawBitmapDecoder {
    private static final String TAG = "EfficientRawBitmapDecoder";
    private final Pools.Pool<ByteBuffer> decodeBuffers;
    private final PlatformDecoderOptions platformDecoderOptions;

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(InputStream stream, Bitmap.Config bitmapConfig, int sampleSize, ColorSpace colorSpace) {
        return super.decode(stream, bitmapConfig, sampleSize, colorSpace);
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(InputStream inputStream, BitmapFactory.Options options, Rect regionToDecode, ColorSpace colorSpace) {
        return super.decode(inputStream, options, regionToDecode, colorSpace);
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(InputStream decodeStream, InputStream prePassStream, int sampleSize, Bitmap.Config bitmapConfig, Rect regionToDecode, ColorSpace colorSpace) {
        return super.decode(decodeStream, prePassStream, sampleSize, bitmapConfig, regionToDecode, colorSpace);
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decodeJpeg(InputStream jpegStream, InputStream prePassStream, int sampleSize, Bitmap.Config bitmapConfig, Rect regionToDecode, ColorSpace colorSpace, int encodedImageSize, int length, boolean isJpegComplete) {
        return super.decodeJpeg(jpegStream, prePassStream, sampleSize, bitmapConfig, regionToDecode, colorSpace, encodedImageSize, length, isJpegComplete);
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public boolean handlesJpegEoiAppendNatively() {
        return super.handlesJpegEoiAppendNatively();
    }

    public EfficientRawBitmapDecoder(Pools.Pool<ByteBuffer> decodeBuffers, PlatformDecoderOptions platformDecoderOptions) {
        Intrinsics.checkNotNullParameter(decodeBuffers, "decodeBuffers");
        Intrinsics.checkNotNullParameter(platformDecoderOptions, "platformDecoderOptions");
        this.decodeBuffers = decodeBuffers;
        this.platformDecoderOptions = platformDecoderOptions;
    }

    @Override // com.facebook.imagepipeline.platform.RawBitmapDecoder
    public Bitmap decode(byte[] data, int offset, int length, Bitmap.Config bitmapConfig, int sampleSize, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        if (!DecodeValidationUtils.INSTANCE.validateInput(data, offset, length) || !DecodeValidationUtils.INSTANCE.isValidImageHeader(data, offset, length)) {
            return null;
        }
        boolean retryOnFail = bitmapConfig != Bitmap.Config.ARGB_8888;
        try {
            return decodeInternal(data, offset, length, bitmapConfig, sampleSize, colorSpace);
        } catch (RuntimeException re) {
            if (retryOnFail) {
                return decodeInternal(data, offset, length, Bitmap.Config.ARGB_8888, sampleSize, colorSpace);
            }
            throw re;
        }
    }

    private final Bitmap decodeInternal(byte[] data, int offset, int length, Bitmap.Config bitmapConfig, final int sampleSize, final ColorSpace colorSpace) {
        ColorSpace colorSpace2;
        if (!this.platformDecoderOptions.getUseBitmapFactoryDecoder() && Build.VERSION.SDK_INT >= 28 && (Build.VERSION.SDK_INT >= 33 || colorSpace == null)) {
            try {
                return ImageDecoder.decodeBitmap(ImageDecoder.createSource(ByteBuffer.wrap(data, offset, length)), new ImageDecoder$OnHeaderDecodedListener() { // from class: com.facebook.imagepipeline.platform.EfficientRawBitmapDecoder$$ExternalSyntheticLambda0
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder$ImageInfo imageDecoder$ImageInfo, ImageDecoder$Source imageDecoder$Source) {
                        EfficientRawBitmapDecoder.decodeInternal$lambda$0(this.f$0, sampleSize, colorSpace, imageDecoder, imageDecoder$ImageInfo, imageDecoder$Source);
                    }
                });
            } catch (IOException e) {
                return null;
            }
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = sampleSize;
        options.inPreferredConfig = bitmapConfig;
        if (!this.platformDecoderOptions.getDecodeImmutableBitmaps()) {
            options.inMutable = true;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (colorSpace == null) {
                colorSpace2 = ColorSpace.get(ColorSpace.Named.SRGB);
                Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
            } else {
                colorSpace2 = colorSpace;
            }
            options.inPreferredColorSpace = colorSpace2;
        }
        ByteBuffer byteBuffer = this.decodeBuffers.acquire();
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(DecodeBufferHelper.getRecommendedDecodeBufferSize());
        }
        try {
            try {
                options.inTempStorage = byteBuffer.array();
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(data, offset, length, options);
                Pools.Pool<ByteBuffer> pool = this.decodeBuffers;
                Intrinsics.checkNotNull(byteBuffer);
                pool.release(byteBuffer);
                return bitmapDecodeByteArray;
            } catch (Error error) {
                if (!this.platformDecoderOptions.getCatchNativeDecoderErrors()) {
                    throw error;
                }
                FLog.e(TAG, "Native decoder error", error);
                PlatformDecoderOptions.DecoderErrorReporter errorReporter = this.platformDecoderOptions.getErrorReporter();
                if (errorReporter != null) {
                    errorReporter.reportError("NATIVE_DECODER_ERROR", "Native decoder error", error);
                }
                Pools.Pool<ByteBuffer> pool2 = this.decodeBuffers;
                Intrinsics.checkNotNull(byteBuffer);
                pool2.release(byteBuffer);
                return null;
            }
        } catch (Throwable th) {
            Pools.Pool<ByteBuffer> pool3 = this.decodeBuffers;
            Intrinsics.checkNotNull(byteBuffer);
            pool3.release(byteBuffer);
            throw th;
        }
    }

    static final void decodeInternal$lambda$0(EfficientRawBitmapDecoder this$0, int $sampleSize, ColorSpace $colorSpace, ImageDecoder decoder, ImageDecoder$ImageInfo imageDecoder$ImageInfo, ImageDecoder$Source imageDecoder$Source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(imageDecoder$ImageInfo, "<unused var>");
        Intrinsics.checkNotNullParameter(imageDecoder$Source, "<unused var>");
        decoder.setAllocator(1);
        decoder.setMutableRequired(true ^ this$0.platformDecoderOptions.getDecodeImmutableBitmaps());
        decoder.setTargetSampleSize($sampleSize);
        if (Build.VERSION.SDK_INT >= 33 && $colorSpace != null) {
            decoder.setTargetColorSpace($colorSpace);
        }
    }
}
