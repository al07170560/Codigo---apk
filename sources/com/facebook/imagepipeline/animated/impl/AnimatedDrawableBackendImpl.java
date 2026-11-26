package com.facebook.imagepipeline.animated.impl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableFrameInfo;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;
import com.facebook.imagepipeline.animated.base.AnimatedImageResult;
import com.facebook.imagepipeline.animated.util.AnimatedDrawableUtil;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class AnimatedDrawableBackendImpl implements AnimatedDrawableBackend {
    private final AnimatedDrawableUtil mAnimatedDrawableUtil;
    private final AnimatedImage mAnimatedImage;
    private final AnimatedImageResult mAnimatedImageResult;
    private final boolean mDownscaleFrameToDrawableDimensions;
    private final int mDurationMs;
    private final int[] mFrameDurationsMs;
    private final AnimatedDrawableFrameInfo[] mFrameInfos;
    private final int[] mFrameTimestampsMs;
    private final Rect mRenderedBounds;

    @Nullable
    private Bitmap mTempBitmap;
    private final Paint mTransparentPaint;
    private final Rect mRenderSrcRect = new Rect();
    private final Rect mRenderDstRect = new Rect();

    public AnimatedDrawableBackendImpl(AnimatedDrawableUtil animatedDrawableUtil, AnimatedImageResult animatedImageResult, @Nullable Rect bounds, boolean downscaleFrameToDrawableDimensions) {
        this.mAnimatedDrawableUtil = animatedDrawableUtil;
        this.mAnimatedImageResult = animatedImageResult;
        this.mAnimatedImage = animatedImageResult.getImage();
        this.mFrameDurationsMs = this.mAnimatedImage.get_frameDurations();
        this.mAnimatedDrawableUtil.fixFrameDurations(this.mFrameDurationsMs);
        this.mDurationMs = this.mAnimatedDrawableUtil.getTotalDurationFromFrameDurations(this.mFrameDurationsMs);
        this.mFrameTimestampsMs = this.mAnimatedDrawableUtil.getFrameTimeStampsFromDurations(this.mFrameDurationsMs);
        this.mRenderedBounds = getBoundsToUse(this.mAnimatedImage, bounds);
        this.mDownscaleFrameToDrawableDimensions = downscaleFrameToDrawableDimensions;
        this.mFrameInfos = new AnimatedDrawableFrameInfo[this.mAnimatedImage.getFrameCount()];
        for (int i = 0; i < this.mAnimatedImage.getFrameCount(); i++) {
            this.mFrameInfos[i] = this.mAnimatedImage.getFrameInfo(i);
        }
        this.mTransparentPaint = new Paint();
        this.mTransparentPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    private static Rect getBoundsToUse(AnimatedImage image, @Nullable Rect targetBounds) {
        if (targetBounds == null) {
            return new Rect(0, 0, image.getWidth(), image.getHeight());
        }
        return new Rect(0, 0, Math.min(targetBounds.width(), image.getWidth()), Math.min(targetBounds.height(), image.getHeight()));
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public AnimatedImageResult getAnimatedImageResult() {
        return this.mAnimatedImageResult;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getDurationMs() {
        return this.mDurationMs;
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getFrameCount() {
        return this.mAnimatedImage.getFrameCount();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getLoopCount() {
        return this.mAnimatedImage.get_loopCount();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getWidth() {
        return this.mAnimatedImage.getWidth();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getHeight() {
        return this.mAnimatedImage.getHeight();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getRenderedWidth() {
        return this.mRenderedBounds.width();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getRenderedHeight() {
        return this.mRenderedBounds.height();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public AnimatedDrawableFrameInfo getFrameInfo(int frameNumber) {
        return this.mFrameInfos[frameNumber];
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getFrameForTimestampMs(int timestampMs) {
        return this.mAnimatedDrawableUtil.getFrameForTimestampMs(this.mFrameTimestampsMs, timestampMs);
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getTimestampMsForFrame(int frameNumber) {
        Preconditions.checkElementIndex(frameNumber, this.mFrameTimestampsMs.length);
        return this.mFrameTimestampsMs[frameNumber];
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getDurationMsForFrame(int frameNumber) {
        return this.mFrameDurationsMs[frameNumber];
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public int getFrameForPreview() {
        return this.mAnimatedImageResult.getFrameForPreview();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public AnimatedDrawableBackend forNewBounds(@Nullable Rect bounds) {
        Rect boundsToUse = getBoundsToUse(this.mAnimatedImage, bounds);
        if (boundsToUse.equals(this.mRenderedBounds)) {
            return this;
        }
        return new AnimatedDrawableBackendImpl(this.mAnimatedDrawableUtil, this.mAnimatedImageResult, bounds, this.mDownscaleFrameToDrawableDimensions);
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public synchronized int getMemoryUsage() {
        int bytes;
        bytes = this.mTempBitmap != null ? 0 + this.mAnimatedDrawableUtil.getSizeOfBitmap(this.mTempBitmap) : 0;
        return bytes + this.mAnimatedImage.get_sizeInBytes();
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    @Nullable
    public CloseableReference<Bitmap> getPreDecodedFrame(int frameNumber) {
        return this.mAnimatedImageResult.getDecodedFrame(frameNumber);
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public boolean hasPreDecodedFrame(int index) {
        return this.mAnimatedImageResult.hasDecodedFrame(index);
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public void renderFrame(int frameNumber, Canvas canvas) {
        AnimatedImageFrame frame = this.mAnimatedImage.getFrame(frameNumber);
        try {
            if (frame.getFrameWidth() > 0 && frame.getFrameHeight() > 0) {
                if (this.mAnimatedImage.doesRenderSupportScaling()) {
                    renderImageSupportsScaling(canvas, frame);
                } else {
                    renderImageDoesNotSupportScaling(canvas, frame);
                }
            }
        } finally {
            frame.dispose();
        }
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public void renderDeltas(int frameNumber, Canvas canvas) {
        AnimatedImageFrame frame = this.mAnimatedImage.getFrame(frameNumber);
        AnimatedDrawableFrameInfo frameInfo = this.mAnimatedImage.getFrameInfo(frameNumber);
        AnimatedDrawableFrameInfo previousFrameInfo = frameNumber == 0 ? null : this.mAnimatedImage.getFrameInfo(frameNumber - 1);
        try {
            if (frame.getFrameWidth() > 0 && frame.getFrameHeight() > 0) {
                if (this.mAnimatedImage.doesRenderSupportScaling()) {
                    renderScalingFrames(canvas, frame, frameInfo, previousFrameInfo);
                } else {
                    renderNonScalingFrames(canvas, frame, frameInfo, previousFrameInfo);
                }
            }
        } finally {
            frame.dispose();
        }
    }

    private synchronized Bitmap prepareTempBitmapForThisSize(int width, int height) {
        if (this.mTempBitmap != null && (this.mTempBitmap.getWidth() < width || this.mTempBitmap.getHeight() < height)) {
            clearTempBitmap();
        }
        if (this.mTempBitmap == null) {
            this.mTempBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        }
        this.mTempBitmap.eraseColor(0);
        return this.mTempBitmap;
    }

    private void renderImageSupportsScaling(Canvas canvas, AnimatedImageFrame frame) throws Throwable {
        double xScale = ((double) this.mRenderedBounds.width()) / ((double) this.mAnimatedImage.getWidth());
        double yScale = ((double) this.mRenderedBounds.height()) / ((double) this.mAnimatedImage.getHeight());
        int frameWidth = (int) Math.round(((double) frame.getFrameWidth()) * xScale);
        int frameHeight = (int) Math.round(((double) frame.getFrameHeight()) * yScale);
        int xOffset = (int) (((double) frame.getXOffset()) * xScale);
        int yOffset = (int) (((double) frame.getYOffset()) * yScale);
        synchronized (this) {
            try {
                try {
                    int renderedWidth = this.mRenderedBounds.width();
                    int renderedHeight = this.mRenderedBounds.height();
                    prepareTempBitmapForThisSize(renderedWidth, renderedHeight);
                    if (this.mTempBitmap != null) {
                        try {
                            try {
                                frame.renderFrame(frameWidth, frameHeight, this.mTempBitmap);
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    try {
                        this.mRenderSrcRect.set(0, 0, renderedWidth, renderedHeight);
                        this.mRenderDstRect.set(xOffset, yOffset, xOffset + renderedWidth, yOffset + renderedHeight);
                        if (this.mTempBitmap != null) {
                            canvas.drawBitmap(this.mTempBitmap, this.mRenderSrcRect, this.mRenderDstRect, (Paint) null);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    private void renderScalingFrames(Canvas canvas, AnimatedImageFrame frame, AnimatedDrawableFrameInfo frameInfo, @Nullable AnimatedDrawableFrameInfo previousFrameInfo) throws Throwable {
        float scaledWidth;
        float scaledHeight;
        int assetWidth = this.mAnimatedImage.getWidth();
        int assetHeight = this.mAnimatedImage.getHeight();
        float scaledWidth2 = assetWidth;
        float scaledHeight2 = assetHeight;
        float xScale = 1.0f;
        float yScale = 1.0f;
        int frameWidth = frame.getFrameWidth();
        int frameHeight = frame.getFrameHeight();
        int xOffset = frame.getXOffset();
        int yOffset = frame.getYOffset();
        if (scaledWidth2 > canvas.getWidth() || scaledHeight2 > canvas.getHeight()) {
            int maxCanvasWidth = Math.min(canvas.getWidth(), assetWidth);
            int maxCanvasHeight = Math.min(canvas.getHeight(), assetHeight);
            float scaledWidth3 = assetHeight;
            float assetRatio = assetWidth / scaledWidth3;
            if (maxCanvasWidth > maxCanvasHeight) {
                float scaledWidth4 = maxCanvasWidth;
                float scaledWidth5 = maxCanvasWidth;
                scaledHeight = scaledWidth5 / assetRatio;
                scaledWidth = scaledWidth4;
            } else {
                float scaledHeight3 = maxCanvasHeight;
                scaledWidth = scaledHeight3 * assetRatio;
                scaledHeight = maxCanvasHeight;
            }
            float scaledWidth6 = scaledWidth;
            float scaledWidth7 = assetWidth;
            xScale = scaledWidth6 / scaledWidth7;
            yScale = scaledHeight / assetHeight;
            frameWidth = (int) Math.ceil(frame.getFrameWidth() * xScale);
            frameHeight = (int) Math.ceil(frame.getFrameHeight() * yScale);
            xOffset = (int) Math.ceil(frame.getXOffset() * xScale);
            yOffset = (int) Math.ceil(frame.getYOffset() * yScale);
        }
        Rect renderSrcRect = new Rect(0, 0, frameWidth, frameHeight);
        Rect renderDstRect = new Rect(xOffset, yOffset, xOffset + frameWidth, yOffset + frameHeight);
        if (previousFrameInfo != null) {
            maybeDisposeBackground(canvas, xScale, yScale, previousFrameInfo);
        }
        if (frameInfo.blendOperation == AnimatedDrawableFrameInfo.BlendOperation.NO_BLEND) {
            canvas.drawRect(renderDstRect, this.mTransparentPaint);
        }
        synchronized (this) {
            try {
                try {
                    Bitmap frameBitmap = prepareTempBitmapForThisSize(frameWidth, frameHeight);
                    frame.renderFrame(frameWidth, frameHeight, frameBitmap);
                    canvas.drawBitmap(frameBitmap, renderSrcRect, renderDstRect, (Paint) null);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    private void maybeDisposeBackground(Canvas canvas, float xScale, float yScale, AnimatedDrawableFrameInfo previousFrameInfo) {
        if (previousFrameInfo.disposalMethod == AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_BACKGROUND) {
            int prevFrameWidth = (int) Math.ceil(previousFrameInfo.width * xScale);
            int prevFrameHeight = (int) Math.ceil(previousFrameInfo.height * yScale);
            int prevXOffset = (int) Math.ceil(previousFrameInfo.xOffset * xScale);
            int prevYOffset = (int) Math.ceil(previousFrameInfo.yOffset * yScale);
            Rect prevFrameSurface = new Rect(prevXOffset, prevYOffset, prevXOffset + prevFrameWidth, prevYOffset + prevFrameHeight);
            canvas.drawRect(prevFrameSurface, this.mTransparentPaint);
        }
    }

    private void renderImageDoesNotSupportScaling(Canvas canvas, AnimatedImageFrame frame) {
        int frameWidth;
        int frameHeight;
        int xOffset;
        int fittedWidth;
        if (this.mDownscaleFrameToDrawableDimensions) {
            int fittedWidth2 = Math.min(frame.getFrameWidth(), canvas.getWidth());
            int fittedHeight = Math.min(frame.getFrameHeight(), canvas.getHeight());
            float scaleX = frame.getFrameWidth() / fittedWidth2;
            float scaleY = frame.getFrameHeight() / fittedHeight;
            float scale = Math.max(scaleX, scaleY);
            frameWidth = (int) (frame.getFrameWidth() / scale);
            frameHeight = (int) (frame.getFrameHeight() / scale);
            xOffset = (int) (frame.getXOffset() / scale);
            fittedWidth = (int) (frame.getYOffset() / scale);
        } else {
            frameWidth = frame.getFrameWidth();
            frameHeight = frame.getFrameHeight();
            xOffset = frame.getXOffset();
            fittedWidth = frame.getYOffset();
        }
        synchronized (this) {
            this.mTempBitmap = prepareTempBitmapForThisSize(frameWidth, frameHeight);
            frame.renderFrame(frameWidth, frameHeight, this.mTempBitmap);
            canvas.save();
            canvas.translate(xOffset, fittedWidth);
            canvas.drawBitmap(this.mTempBitmap, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
        }
    }

    private void renderNonScalingFrames(Canvas canvas, AnimatedImageFrame frame, AnimatedDrawableFrameInfo frameInfo, @Nullable AnimatedDrawableFrameInfo previousFrameInfo) {
        if (this.mRenderedBounds == null || this.mRenderedBounds.width() <= 0 || this.mRenderedBounds.height() <= 0) {
            return;
        }
        float scale = canvas.getWidth() / this.mRenderedBounds.width();
        if (previousFrameInfo != null) {
            maybeDisposeBackground(canvas, scale, scale, previousFrameInfo);
        }
        int frameWidth = frame.getFrameWidth();
        int frameHeight = frame.getFrameHeight();
        Rect src = new Rect(0, 0, frameWidth, frameHeight);
        int resizedWidth = (int) (frameWidth * scale);
        int resizedHeight = (int) (frameHeight * scale);
        int xOffset = (int) (frame.getXOffset() * scale);
        int yOffset = (int) (frame.getYOffset() * scale);
        Rect renderDstRect = new Rect(xOffset, yOffset, xOffset + resizedWidth, yOffset + resizedHeight);
        if (frameInfo.blendOperation == AnimatedDrawableFrameInfo.BlendOperation.NO_BLEND) {
            canvas.drawRect(renderDstRect, this.mTransparentPaint);
        }
        synchronized (this) {
            Bitmap bitmap = prepareTempBitmapForThisSize(frameWidth, frameHeight);
            frame.renderFrame(frameWidth, frameHeight, bitmap);
            canvas.drawBitmap(bitmap, src, renderDstRect, (Paint) null);
        }
    }

    @Override // com.facebook.imagepipeline.animated.base.AnimatedDrawableBackend
    public synchronized void dropCaches() {
        clearTempBitmap();
    }

    private synchronized void clearTempBitmap() {
        if (this.mTempBitmap != null) {
            this.mTempBitmap.recycle();
            this.mTempBitmap = null;
        }
    }
}
