package com.facebook.imagepipeline.transcoder;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import com.facebook.common.logging.FLog;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleImageTranscoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JO\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\"\u0010 \u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/facebook/imagepipeline/transcoder/SimpleImageTranscoder;", "Lcom/facebook/imagepipeline/transcoder/ImageTranscoder;", "resizingEnabled", "", "maxBitmapSize", "", "<init>", "(ZI)V", "transcode", "Lcom/facebook/imagepipeline/transcoder/ImageTranscodeResult;", "encodedImage", "Lcom/facebook/imagepipeline/image/EncodedImage;", "outputStream", "Ljava/io/OutputStream;", "rotationOptions", "Lcom/facebook/imagepipeline/common/RotationOptions;", "resizeOptions", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "outputFormat", "Lcom/facebook/imageformat/ImageFormat;", "quality", "colorSpace", "Landroid/graphics/ColorSpace;", "(Lcom/facebook/imagepipeline/image/EncodedImage;Ljava/io/OutputStream;Lcom/facebook/imagepipeline/common/RotationOptions;Lcom/facebook/imagepipeline/common/ResizeOptions;Lcom/facebook/imageformat/ImageFormat;Ljava/lang/Integer;Landroid/graphics/ColorSpace;)Lcom/facebook/imagepipeline/transcoder/ImageTranscodeResult;", "canResize", "canTranscode", "imageFormat", "canTransformAVIF", "identifier", "", "getIdentifier", "()Ljava/lang/String;", "getSampleSize", "convertCompressFormatToImageFormat", "compressFormat", "Landroid/graphics/Bitmap$CompressFormat;", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleImageTranscoder implements ImageTranscoder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "SimpleImageTranscoder";
    private final String identifier = TAG;
    private final int maxBitmapSize;
    private final boolean resizingEnabled;

    /* JADX INFO: compiled from: SimpleImageTranscoder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            try {
                iArr[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Bitmap.CompressFormat.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Bitmap.CompressFormat.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SimpleImageTranscoder(boolean resizingEnabled, int maxBitmapSize) {
        this.resizingEnabled = resizingEnabled;
        this.maxBitmapSize = maxBitmapSize;
    }

    @Override // com.facebook.imagepipeline.transcoder.ImageTranscoder
    public ImageTranscodeResult transcode(EncodedImage encodedImage, OutputStream outputStream, RotationOptions rotationOptions, ResizeOptions resizeOptions, ImageFormat outputFormat, Integer quality, ColorSpace colorSpace) throws Throwable {
        Bitmap srcBitmap;
        ImageTranscodeResult imageTranscodeResult;
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        Integer quality2 = quality;
        if (quality2 == null) {
            quality2 = 85;
        }
        RotationOptions rotationOptions2 = rotationOptions == null ? RotationOptions.INSTANCE.autoRotate() : rotationOptions;
        int sampleSize = getSampleSize(encodedImage, rotationOptions2, resizeOptions);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = sampleSize;
        if (colorSpace != null && Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Bitmap resizedBitmap = BitmapFactory.decodeStream(encodedImage.getInputStream(), null, options);
            if (resizedBitmap == null) {
                FLog.e(TAG, "Couldn't decode the EncodedImage InputStream ! ");
                ImageFormat imageFormat = encodedImage.getImageFormat();
                Intrinsics.checkNotNullExpressionValue(imageFormat, "getImageFormat(...)");
                return new ImageTranscodeResult(2, imageFormat);
            }
            Matrix transformationMatrix = JpegTranscoderUtils.getTransformationMatrix(encodedImage, rotationOptions2);
            Bitmap srcBitmap2 = resizedBitmap;
            if (transformationMatrix != null) {
                try {
                    Bitmap srcBitmap3 = Bitmap.createBitmap(resizedBitmap, 0, 0, resizedBitmap.getWidth(), resizedBitmap.getHeight(), transformationMatrix, false);
                    Intrinsics.checkNotNullExpressionValue(srcBitmap3, "createBitmap(...)");
                    srcBitmap = srcBitmap3;
                } catch (OutOfMemoryError e) {
                    oom = e;
                    try {
                        FLog.e(TAG, "Out-Of-Memory during transcode", oom);
                        ImageFormat imageFormat2 = encodedImage.getImageFormat();
                        Intrinsics.checkNotNullExpressionValue(imageFormat2, "getImageFormat(...)");
                        imageTranscodeResult = new ImageTranscodeResult(2, imageFormat2);
                        srcBitmap2.recycle();
                        resizedBitmap.recycle();
                        return imageTranscodeResult;
                    } catch (Throwable th) {
                        th = th;
                        srcBitmap2.recycle();
                        resizedBitmap.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    srcBitmap2.recycle();
                    resizedBitmap.recycle();
                    throw th;
                }
            } else {
                srcBitmap = srcBitmap2;
            }
            try {
                try {
                    Bitmap.CompressFormat outputFormat2 = INSTANCE.getOutputFormat(outputFormat);
                    srcBitmap.compress(outputFormat2, quality2.intValue(), outputStream);
                    imageTranscodeResult = new ImageTranscodeResult(sampleSize > 1 ? 0 : 1, convertCompressFormatToImageFormat(outputFormat2));
                    srcBitmap.recycle();
                    resizedBitmap.recycle();
                } catch (OutOfMemoryError e2) {
                    oom = e2;
                    srcBitmap2 = srcBitmap;
                    FLog.e(TAG, "Out-Of-Memory during transcode", oom);
                    ImageFormat imageFormat3 = encodedImage.getImageFormat();
                    Intrinsics.checkNotNullExpressionValue(imageFormat3, "getImageFormat(...)");
                    imageTranscodeResult = new ImageTranscodeResult(2, imageFormat3);
                    srcBitmap2.recycle();
                    resizedBitmap.recycle();
                } catch (Throwable th3) {
                    th = th3;
                    srcBitmap2 = srcBitmap;
                    srcBitmap2.recycle();
                    resizedBitmap.recycle();
                    throw th;
                }
            } catch (OutOfMemoryError e3) {
                oom = e3;
            } catch (Throwable th4) {
                th = th4;
            }
            return imageTranscodeResult;
        } catch (OutOfMemoryError oom) {
            FLog.e(TAG, "Out-Of-Memory during transcode", oom);
            ImageFormat imageFormat4 = encodedImage.getImageFormat();
            Intrinsics.checkNotNullExpressionValue(imageFormat4, "getImageFormat(...)");
            return new ImageTranscodeResult(2, imageFormat4);
        }
    }

    @Override // com.facebook.imagepipeline.transcoder.ImageTranscoder
    public boolean canResize(EncodedImage encodedImage, RotationOptions rotationOptions, ResizeOptions resizeOptions) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        RotationOptions rotationOptions2 = rotationOptions;
        if (rotationOptions2 == null) {
            rotationOptions2 = RotationOptions.INSTANCE.autoRotate();
        }
        return this.resizingEnabled && DownsampleUtil.determineSampleSize(rotationOptions2, resizeOptions, encodedImage, this.maxBitmapSize) > 1;
    }

    @Override // com.facebook.imagepipeline.transcoder.ImageTranscoder
    public boolean canTranscode(ImageFormat imageFormat) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        return imageFormat == DefaultImageFormats.HEIF || imageFormat == DefaultImageFormats.JPEG;
    }

    @Override // com.facebook.imagepipeline.transcoder.ImageTranscoder
    public boolean canTransformAVIF(ImageFormat imageFormat) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        return false;
    }

    @Override // com.facebook.imagepipeline.transcoder.ImageTranscoder
    public String getIdentifier() {
        return this.identifier;
    }

    private final int getSampleSize(EncodedImage encodedImage, RotationOptions rotationOptions, ResizeOptions resizeOptions) {
        if (!this.resizingEnabled) {
            return 1;
        }
        int sampleSize = DownsampleUtil.determineSampleSize(rotationOptions, resizeOptions, encodedImage, this.maxBitmapSize);
        return sampleSize;
    }

    /* JADX INFO: compiled from: SimpleImageTranscoder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/facebook/imagepipeline/transcoder/SimpleImageTranscoder$Companion;", "", "<init>", "()V", "TAG", "", "getOutputFormat", "Landroid/graphics/Bitmap$CompressFormat;", "format", "Lcom/facebook/imageformat/ImageFormat;", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap.CompressFormat getOutputFormat(ImageFormat format) {
            if (format == null) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (format == DefaultImageFormats.JPEG) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (format == DefaultImageFormats.PNG) {
                return Bitmap.CompressFormat.PNG;
            }
            if (DefaultImageFormats.isStaticWebpFormat(format)) {
                return Bitmap.CompressFormat.WEBP;
            }
            return Bitmap.CompressFormat.JPEG;
        }
    }

    private final ImageFormat convertCompressFormatToImageFormat(Bitmap.CompressFormat compressFormat) {
        switch (WhenMappings.$EnumSwitchMapping$0[compressFormat.ordinal()]) {
            case 1:
                return DefaultImageFormats.JPEG;
            case 2:
                return DefaultImageFormats.PNG;
            case 3:
                return DefaultImageFormats.WEBP_SIMPLE;
            default:
                return DefaultImageFormats.JPEG;
        }
    }
}
