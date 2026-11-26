package com.facebook.animated.giflite;

import android.graphics.Movie;
import com.facebook.animated.giflite.decoder.GifMetadataDecoder;
import com.facebook.animated.giflite.draw.MovieAnimatedImage;
import com.facebook.animated.giflite.draw.MovieDrawer;
import com.facebook.animated.giflite.draw.MovieFrame;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableFrameInfo;
import com.facebook.imagepipeline.animated.base.AnimatedImageResult;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.decoder.ImageDecoder;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class GifDecoder implements ImageDecoder {
    @Override // com.facebook.imagepipeline.decoder.ImageDecoder
    public CloseableImage decode(EncodedImage encodedImage, int length, QualityInfo qualityInfo, ImageDecodeOptions options) throws IOException {
        IOException iOException;
        InputStream is = encodedImage.getInputStream();
        try {
            try {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                GifMetadataDecoder decoder = GifMetadataDecoder.create(is, out);
                if (out.size() > 0) {
                    ((InputStream) Preconditions.checkNotNull(is, "InputStream cannot be null")).close();
                    is = new ByteArrayInputStream(out.toByteArray());
                }
                ((InputStream) Preconditions.checkNotNull(is, "InputStream cannot be null")).reset();
                Movie movie = Movie.decodeStream(is);
                MovieDrawer drawer = new MovieDrawer(movie);
                MovieFrame[] frames = new MovieFrame[decoder.getFrameCount()];
                int N = frames.length;
                int frameNumber = 0;
                int currTime = 0;
                while (currTime < N) {
                    int frameDuration = decoder.getFrameDurationMs(currTime);
                    int currTime2 = frameNumber + frameDuration;
                    frames[currTime] = new MovieFrame(drawer, currTime2, frameDuration, movie.width(), movie.height(), translateFrameDisposal(decoder.getFrameDisposal(currTime)));
                    currTime++;
                    frameNumber = currTime2;
                }
                try {
                    CloseableAnimatedImage closeableAnimatedImage = new CloseableAnimatedImage(AnimatedImageResult.forAnimatedImage(new MovieAnimatedImage(frames, encodedImage.getSize(), movie.duration(), decoder.getLoopCount(), options.animatedBitmapConfig)), false);
                    try {
                        ((InputStream) Preconditions.checkNotNull(is, "InputStream cannot be null")).close();
                    } catch (IOException e) {
                    }
                    return closeableAnimatedImage;
                } catch (IOException e2) {
                    e = e2;
                    throw new RuntimeException("Error while decoding gif", e);
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th) {
                e = th;
                InputStream is2 = is;
                iOException = e;
                try {
                    ((InputStream) Preconditions.checkNotNull(is2, "InputStream cannot be null")).close();
                    throw iOException;
                } catch (IOException e4) {
                    throw iOException;
                }
            }
        } catch (Throwable th2) {
            e = th2;
            InputStream is3 = is;
            iOException = e;
            ((InputStream) Preconditions.checkNotNull(is3, "InputStream cannot be null")).close();
            throw iOException;
        }
    }

    private static AnimatedDrawableFrameInfo.DisposalMethod translateFrameDisposal(int raw) {
        switch (raw) {
            case 2:
                return AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_BACKGROUND;
            case 3:
                return AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_PREVIOUS;
            default:
                return AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_DO_NOT;
        }
    }
}
