package com.facebook.webpsupport;

import android.graphics.Bitmap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.decoder.ImageDecoder;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class WebPImageDecoder implements ImageDecoder {
    @Override // com.facebook.imagepipeline.decoder.ImageDecoder
    @Nullable
    public CloseableImage decode(EncodedImage encodedImage, int length, QualityInfo qualityInfo, ImageDecodeOptions options) {
        CloseableReference<PooledByteBuffer> bytesRef = encodedImage.getByteBufferRef();
        Preconditions.checkNotNull(bytesRef);
        try {
            PooledByteBuffer input = bytesRef.get();
            ByteBuffer buffer = input.getByteBuffer();
            if (buffer != null) {
                return decodeByteBuffer(buffer, encodedImage, length, qualityInfo, options);
            }
            return decodeInputStream(encodedImage, length, qualityInfo, options);
        } finally {
            CloseableReference.closeSafely(bytesRef);
        }
    }

    @Nullable
    private static CloseableImage decodeByteBuffer(ByteBuffer byteBuffer, EncodedImage encodedImage, int length, QualityInfo qualityInfo, ImageDecodeOptions options) {
        Bitmap bitmap = WebpBitmapFactoryImpl.hookDecodeByteArray(byteBuffer.array(), 0, length);
        return bitmapToCloseableImage(bitmap, encodedImage, qualityInfo);
    }

    @Nullable
    private static CloseableImage decodeInputStream(EncodedImage encodedImage, int length, QualityInfo qualityInfo, ImageDecodeOptions options) {
        try {
            InputStream is = encodedImage.getInputStreamOrThrow();
            try {
                Bitmap bitmap = WebpBitmapFactoryImpl.hookDecodeStream(is, null, null);
                CloseableImage closeableImageBitmapToCloseableImage = bitmapToCloseableImage(bitmap, encodedImage, qualityInfo);
                if (is != null) {
                    is.close();
                }
                return closeableImageBitmapToCloseableImage;
            } catch (Throwable th) {
                if (is != null) {
                    try {
                        is.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            throw new RuntimeException("Error while decoding WebP", e);
        }
    }

    @Nullable
    private static CloseableImage bitmapToCloseableImage(@Nullable Bitmap bitmap, EncodedImage encodedImage, QualityInfo qualityInfo) {
        if (bitmap == null) {
            return null;
        }
        CloseableReference<Bitmap> bitmapRef = CloseableReference.of(bitmap, SimpleBitmapReleaser.getInstance());
        return CloseableStaticBitmap.of(bitmapRef, qualityInfo, encodedImage.getRotationAngle());
    }
}
