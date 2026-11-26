package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import androidx.core.util.Pools;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.memory.BitmapPool;
import com.facebook.imagepipeline.memory.DummyBitmapPool;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class DefaultDecoder implements PlatformDecoder {
    private boolean mAvoidPoolGet;
    private boolean mAvoidPoolRelease;
    private final BitmapPool mBitmapPool;
    private final RawBitmapDecoder mRawBitmapDecoder;

    public abstract int getBitmapSize(int i, int i2, BitmapFactory.Options options);

    public DefaultDecoder(BitmapPool bitmapPool, Pools.Pool<ByteBuffer> decodeBuffers, PlatformDecoderOptions platformDecoderOptions, RawBitmapDecoder rawBitmapDecoder) {
        this.mBitmapPool = bitmapPool;
        this.mRawBitmapDecoder = rawBitmapDecoder;
        if (bitmapPool instanceof DummyBitmapPool) {
            this.mAvoidPoolGet = platformDecoderOptions.getAvoidPoolGet();
            this.mAvoidPoolRelease = platformDecoderOptions.getAvoidPoolRelease();
        }
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    @Nullable
    public CloseableReference<Bitmap> decodeFromEncodedImage(EncodedImage encodedImage, Bitmap.Config bitmapConfig, @Nullable Rect regionToDecode) {
        return decodeFromEncodedImageWithColorSpace(encodedImage, bitmapConfig, regionToDecode, null);
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    @Nullable
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImage(EncodedImage encodedImage, Bitmap.Config bitmapConfig, @Nullable Rect regionToDecode, int length) {
        return decodeJPEGFromEncodedImageWithColorSpace(encodedImage, bitmapConfig, regionToDecode, length, null);
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    @Nullable
    public CloseableReference<Bitmap> decodeFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config bitmapConfig, @Nullable Rect regionToDecode, @Nullable ColorSpace colorSpace) {
        Rect regionToDecode2;
        ColorSpace colorSpace2;
        RuntimeException re;
        boolean retryOnFail = bitmapConfig != Bitmap.Config.ARGB_8888;
        try {
            InputStream stream = (InputStream) Preconditions.checkNotNull(encodedImage.getInputStream());
            regionToDecode2 = regionToDecode;
            colorSpace2 = colorSpace;
            try {
                Bitmap decodedBitmap = this.mRawBitmapDecoder.decode(stream, this.mAvoidPoolGet ? null : encodedImage.getInputStream(), encodedImage.getSampleSize(), bitmapConfig, regionToDecode2, colorSpace2);
                return wrapBitmap(decodedBitmap);
            } catch (RuntimeException e) {
                re = e;
                if (retryOnFail) {
                    return decodeFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, regionToDecode2, colorSpace2);
                }
                throw re;
            }
        } catch (RuntimeException e2) {
            regionToDecode2 = regionToDecode;
            colorSpace2 = colorSpace;
            re = e2;
        }
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    @Nullable
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config bitmapConfig, @Nullable Rect regionToDecode, int length, @Nullable ColorSpace colorSpace) {
        boolean isJpegComplete = encodedImage.isCompleteAt(length);
        boolean retryOnFail = bitmapConfig != Bitmap.Config.ARGB_8888;
        InputStream jpegDataStream = encodedImage.getInputStream();
        Preconditions.checkNotNull(jpegDataStream);
        try {
            Bitmap decodedBitmap = this.mRawBitmapDecoder.decodeJpeg(jpegDataStream, this.mAvoidPoolGet ? null : encodedImage.getInputStream(), encodedImage.getSampleSize(), bitmapConfig, regionToDecode, colorSpace, encodedImage.getSize(), length, isJpegComplete);
            try {
                return wrapBitmap(decodedBitmap);
            } catch (RuntimeException e) {
                re = e;
                if (retryOnFail) {
                    return decodeJPEGFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, regionToDecode, length, colorSpace);
                }
                throw re;
            }
        } catch (RuntimeException e2) {
            re = e2;
        }
    }

    @Nullable
    protected CloseableReference<Bitmap> decodeStaticImageFromStream(InputStream inputStream, BitmapFactory.Options options, @Nullable Rect regionToDecode) {
        Bitmap decodedBitmap = this.mRawBitmapDecoder.decode(inputStream, options, regionToDecode, (ColorSpace) null);
        return wrapBitmap(decodedBitmap);
    }

    @Nullable
    private CloseableReference<Bitmap> wrapBitmap(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        if (this.mAvoidPoolRelease) {
            return CloseableReference.of(bitmap, NoOpResourceReleaser.INSTANCE);
        }
        return CloseableReference.of(bitmap, this.mBitmapPool);
    }

    private static final class NoOpResourceReleaser implements ResourceReleaser<Bitmap> {
        private static final NoOpResourceReleaser INSTANCE = new NoOpResourceReleaser();

        private NoOpResourceReleaser() {
        }

        @Override // com.facebook.common.references.ResourceReleaser
        public void release(Bitmap value) {
        }
    }
}
