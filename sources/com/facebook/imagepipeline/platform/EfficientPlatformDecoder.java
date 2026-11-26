package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.fbjni.BuildConfig;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EfficientPlatformDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J2\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J4\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J<\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J<\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/facebook/imagepipeline/platform/EfficientPlatformDecoder;", "Lcom/facebook/imagepipeline/platform/PlatformDecoder;", "rawBitmapDecoder", "Lcom/facebook/imagepipeline/platform/RawBitmapDecoder;", "platformDecoderOptions", "Lcom/facebook/imagepipeline/platform/PlatformDecoderOptions;", "<init>", "(Lcom/facebook/imagepipeline/platform/RawBitmapDecoder;Lcom/facebook/imagepipeline/platform/PlatformDecoderOptions;)V", "decodeFromEncodedImage", "Lcom/facebook/common/references/CloseableReference;", "Landroid/graphics/Bitmap;", "encodedImage", "Lcom/facebook/imagepipeline/image/EncodedImage;", "bitmapConfig", "Landroid/graphics/Bitmap$Config;", "regionToDecode", "Landroid/graphics/Rect;", "decodeJPEGFromEncodedImage", "length", "", "decodeFromEncodedImageWithColorSpace", "colorSpace", "Landroid/graphics/ColorSpace;", "decodeJPEGFromEncodedImageWithColorSpace", "decodeWithRetry", "bytes", "", TypedValues.Cycle.S_WAVE_OFFSET, "sampleSize", "extractBytes", "NoOpResourceReleaser", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EfficientPlatformDecoder implements PlatformDecoder {
    private static final byte[] EOI_TAIL = {-1, -39};
    private final PlatformDecoderOptions platformDecoderOptions;
    private final RawBitmapDecoder rawBitmapDecoder;

    public EfficientPlatformDecoder(RawBitmapDecoder rawBitmapDecoder, PlatformDecoderOptions platformDecoderOptions) {
        Intrinsics.checkNotNullParameter(rawBitmapDecoder, "rawBitmapDecoder");
        Intrinsics.checkNotNullParameter(platformDecoderOptions, "platformDecoderOptions");
        this.rawBitmapDecoder = rawBitmapDecoder;
        this.platformDecoderOptions = platformDecoderOptions;
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeFromEncodedImage(EncodedImage encodedImage, Bitmap.Config bitmapConfig, Rect regionToDecode) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        return decodeFromEncodedImageWithColorSpace(encodedImage, bitmapConfig, regionToDecode, null);
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImage(EncodedImage encodedImage, Bitmap.Config bitmapConfig, Rect regionToDecode, int length) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        return decodeJPEGFromEncodedImageWithColorSpace(encodedImage, bitmapConfig, regionToDecode, length, null);
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config bitmapConfig, Rect regionToDecode, ColorSpace colorSpace) throws Throwable {
        Throwable th;
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        if (!DecodeValidationUtils.INSTANCE.validateDimensions(encodedImage, this.platformDecoderOptions)) {
            return null;
        }
        int sampleSize = encodedImage.getSampleSize();
        synchronized (encodedImage) {
            try {
                byte[] bArrExtractBytes = extractBytes(encodedImage);
                try {
                    Unit unit = Unit.INSTANCE;
                    Bitmap bitmap = decodeWithRetry(bArrExtractBytes, 0, bArrExtractBytes.length, bitmapConfig, sampleSize, colorSpace);
                    if (bitmap == null) {
                        return null;
                    }
                    return CloseableReference.of(bitmap, NoOpResourceReleaser.INSTANCE);
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config bitmapConfig, Rect regionToDecode, int length, ColorSpace colorSpace) throws Throwable {
        int bytesLength;
        byte[] bytes;
        CloseableReference<Bitmap> closeableReference;
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        CloseableReference<Bitmap> closeableReference2 = null;
        if (!DecodeValidationUtils.INSTANCE.validateDimensions(encodedImage, this.platformDecoderOptions)) {
            return null;
        }
        int sampleSize = encodedImage.getSampleSize();
        synchronized (encodedImage) {
            try {
                boolean isJpegComplete = encodedImage.isCompleteAt(length);
                try {
                    int encodedImageSize = encodedImage.getSize();
                    try {
                        int effectiveLength = Math.min(encodedImageSize, length);
                        try {
                            Unit unit = Unit.INSTANCE;
                            if (effectiveLength <= 0) {
                                return null;
                            }
                            if (!isJpegComplete) {
                                byte[] bytes2 = new byte[EOI_TAIL.length + effectiveLength];
                                int bytesLength2 = bytes2.length;
                                bytesLength = bytesLength2;
                                bytes = bytes2;
                            } else {
                                byte[] bytes3 = new byte[effectiveLength];
                                bytesLength = effectiveLength;
                                bytes = bytes3;
                            }
                            synchronized (encodedImage) {
                                CloseableReference<PooledByteBuffer> byteBufferRef = encodedImage.getByteBufferRef();
                                Intrinsics.checkNotNullExpressionValue(byteBufferRef, "getByteBufferRef(...)");
                                if (byteBufferRef != null) {
                                    try {
                                        int i = byteBufferRef.get().read(0, bytes, 0, effectiveLength);
                                        byteBufferRef.close();
                                        Integer.valueOf(i);
                                        closeableReference = null;
                                    } catch (Throwable th) {
                                        byteBufferRef.close();
                                        throw th;
                                    }
                                } else {
                                    InputStream inputStream = encodedImage.getInputStream();
                                    if (inputStream == null) {
                                        return null;
                                    }
                                    int offset = 0;
                                    while (true) {
                                        if (offset >= effectiveLength) {
                                            closeableReference = closeableReference2;
                                            break;
                                        }
                                        closeableReference = closeableReference2;
                                        int bytesRead = inputStream.read(bytes, offset, effectiveLength - offset);
                                        if (bytesRead <= 0) {
                                            break;
                                        }
                                        offset += bytesRead;
                                        closeableReference2 = closeableReference;
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                if (!isJpegComplete) {
                                    System.arraycopy(EOI_TAIL, 0, bytes, effectiveLength, EOI_TAIL.length);
                                }
                                Bitmap bitmap = decodeWithRetry(bytes, 0, bytesLength, bitmapConfig, sampleSize, colorSpace);
                                return bitmap == null ? closeableReference : CloseableReference.of(bitmap, NoOpResourceReleaser.INSTANCE);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    private final Bitmap decodeWithRetry(byte[] bytes, int offset, int length, Bitmap.Config bitmapConfig, int sampleSize, ColorSpace colorSpace) {
        byte[] bytes2;
        int offset2;
        int length2;
        int sampleSize2;
        ColorSpace colorSpace2;
        RuntimeException re;
        boolean retryOnFail = bitmapConfig != Bitmap.Config.ARGB_8888;
        try {
            bytes2 = bytes;
            offset2 = offset;
            length2 = length;
            sampleSize2 = sampleSize;
            colorSpace2 = colorSpace;
            try {
                return this.rawBitmapDecoder.decode(bytes2, offset2, length2, bitmapConfig, sampleSize2, colorSpace2);
            } catch (RuntimeException e) {
                re = e;
                if (retryOnFail) {
                    return this.rawBitmapDecoder.decode(bytes2, offset2, length2, Bitmap.Config.ARGB_8888, sampleSize2, colorSpace2);
                }
                throw re;
            }
        } catch (RuntimeException e2) {
            bytes2 = bytes;
            offset2 = offset;
            length2 = length;
            sampleSize2 = sampleSize;
            colorSpace2 = colorSpace;
            re = e2;
        }
    }

    private final byte[] extractBytes(EncodedImage encodedImage) {
        CloseableReference<PooledByteBuffer> byteBufferRef = encodedImage.getByteBufferRef();
        Intrinsics.checkNotNullExpressionValue(byteBufferRef, "getByteBufferRef(...)");
        try {
            PooledByteBuffer pooledByteBuffer = byteBufferRef.get();
            Intrinsics.checkNotNullExpressionValue(pooledByteBuffer, "get(...)");
            PooledByteBuffer buffer = pooledByteBuffer;
            byte[] it = new byte[buffer.size()];
            buffer.read(0, it, 0, buffer.size());
            return it;
        } finally {
            byteBufferRef.close();
        }
    }

    /* JADX INFO: compiled from: EfficientPlatformDecoder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/facebook/imagepipeline/platform/EfficientPlatformDecoder$NoOpResourceReleaser;", "Lcom/facebook/common/references/ResourceReleaser;", "Landroid/graphics/Bitmap;", "<init>", "()V", BuildConfig.BUILD_TYPE, "", "value", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class NoOpResourceReleaser implements ResourceReleaser<Bitmap> {
        public static final NoOpResourceReleaser INSTANCE = new NoOpResourceReleaser();

        private NoOpResourceReleaser() {
        }

        @Override // com.facebook.common.references.ResourceReleaser
        public void release(Bitmap value) {
            Intrinsics.checkNotNullParameter(value, "value");
        }
    }
}
