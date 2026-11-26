package com.facebook.drawee.backends.pipeline.info.internal;

import com.facebook.common.time.MonotonicClock;
import com.facebook.drawee.drawable.VisibilityCallback;
import com.facebook.fresco.ui.common.BaseControllerListener2;
import com.facebook.fresco.ui.common.ControllerListener2;
import com.facebook.fresco.ui.common.DimensionsInfo;
import com.facebook.fresco.ui.common.ImageLoadStatus;
import com.facebook.fresco.ui.common.ImagePerfNotifier;
import com.facebook.fresco.ui.common.ImagePerfNotifierHolder;
import com.facebook.fresco.ui.common.ImagePerfState;
import com.facebook.fresco.ui.common.OnDrawControllerListener;
import com.facebook.fresco.ui.common.VisibilityAware;
import com.facebook.fresco.ui.common.VisibilityState;
import com.facebook.imagepipeline.image.ImageInfo;
import java.io.Closeable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ImagePerfStateManager extends BaseControllerListener2<ImageInfo> implements ImagePerfNotifierHolder, OnDrawControllerListener<ImageInfo>, Closeable, VisibilityAware, VisibilityCallback {
    private final MonotonicClock mClock;
    private final ImagePerfNotifier mImagePerfNotifier;
    private final ImagePerfState mImagePerfState;

    @Nullable
    private ImagePerfNotifier mLocalImagePerfNotifier;
    private final boolean mReportVisibleOnSubmitAndRelease;

    public ImagePerfStateManager(MonotonicClock clock, ImagePerfState imagePerfState, ImagePerfNotifier globalImagePerfNotifier) {
        this(clock, imagePerfState, globalImagePerfNotifier, true);
    }

    public ImagePerfStateManager(MonotonicClock clock, ImagePerfState imagePerfState, ImagePerfNotifier globalImagePerfNotifier, boolean reportVisibleOnSubmitAndRelease) {
        this.mLocalImagePerfNotifier = null;
        this.mClock = clock;
        this.mImagePerfState = imagePerfState;
        this.mImagePerfNotifier = globalImagePerfNotifier;
        this.mReportVisibleOnSubmitAndRelease = reportVisibleOnSubmitAndRelease;
    }

    @Override // com.facebook.fresco.ui.common.ImagePerfNotifierHolder
    public void setImagePerfNotifier(@Nullable ImagePerfNotifier imagePerfNotifier) {
        this.mLocalImagePerfNotifier = imagePerfNotifier;
    }

    @Override // com.facebook.fresco.ui.common.BaseControllerListener2, com.facebook.fresco.ui.common.ControllerListener2
    public void onSubmit(String id, @Nullable Object callerContext, @Nullable ControllerListener2.Extras extraData) {
        long now = this.mClock.now();
        ImagePerfState state = this.mImagePerfState;
        state.resetPointsTimestamps();
        state.setControllerSubmitTimeMs(now);
        state.setControllerId(id);
        state.setCallerContext(callerContext);
        state.setExtraData(extraData);
        updateStatus(state, ImageLoadStatus.REQUESTED);
        if (this.mReportVisibleOnSubmitAndRelease) {
            reportViewVisible(state, now);
        }
    }

    @Override // com.facebook.fresco.ui.common.BaseControllerListener2, com.facebook.fresco.ui.common.ControllerListener2
    public void onIntermediateImageSet(String id, @Nullable ImageInfo imageInfo) {
        long now = this.mClock.now();
        ImagePerfState state = this.mImagePerfState;
        state.setControllerIntermediateImageSetTimeMs(now);
        state.setControllerId(id);
        state.setImageInfo(imageInfo);
        updateStatus(state, ImageLoadStatus.INTERMEDIATE_AVAILABLE);
    }

    @Override // com.facebook.fresco.ui.common.BaseControllerListener2, com.facebook.fresco.ui.common.ControllerListener2
    public void onFinalImageSet(String id, @Nullable ImageInfo imageInfo, @Nullable ControllerListener2.Extras extraData) {
        long now = this.mClock.now();
        ImagePerfState state = this.mImagePerfState;
        state.setExtraData(extraData);
        state.setControllerFinalImageSetTimeMs(now);
        state.setImageRequestEndTimeMs(now);
        state.setControllerId(id);
        state.setImageInfo(imageInfo);
        updateStatus(state, ImageLoadStatus.SUCCESS);
    }

    @Override // com.facebook.fresco.ui.common.BaseControllerListener2, com.facebook.fresco.ui.common.ControllerListener2
    public void onFailure(String id, @Nullable Throwable throwable, @Nullable ControllerListener2.Extras extras) {
        long now = this.mClock.now();
        ImagePerfState state = this.mImagePerfState;
        state.setExtraData(extras);
        state.setControllerFailureTimeMs(now);
        state.setControllerId(id);
        state.setErrorThrowable(throwable);
        updateStatus(state, ImageLoadStatus.ERROR);
        reportViewInvisible(state, now);
    }

    @Override // com.facebook.fresco.ui.common.BaseControllerListener2, com.facebook.fresco.ui.common.ControllerListener2
    public void onRelease(String id, @Nullable ControllerListener2.Extras extras) {
        long now = this.mClock.now();
        ImagePerfState state = this.mImagePerfState;
        state.setExtraData(extras);
        state.setControllerId(id);
        updateStatus(state, ImageLoadStatus.RELEASED);
        if (this.mReportVisibleOnSubmitAndRelease) {
            reportViewInvisible(state, now);
        }
    }

    @Override // com.facebook.fresco.ui.common.OnDrawControllerListener
    public void onImageDrawn(String id, ImageInfo info, DimensionsInfo dimensionsInfo) {
        ImagePerfState state = this.mImagePerfState;
        state.setControllerId(id);
        state.setDimensionsInfo(dimensionsInfo);
    }

    public void reportViewVisible(ImagePerfState state, long now) {
        state.setVisible(true);
        state.setVisibilityEventTimeMs(now);
        updateVisibility(state, VisibilityState.VISIBLE);
    }

    public void resetState() {
        this.mImagePerfState.reset();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        resetState();
    }

    private void reportViewInvisible(ImagePerfState state, long time) {
        state.setVisible(false);
        state.setInvisibilityEventTimeMs(time);
        updateVisibility(state, VisibilityState.INVISIBLE);
    }

    private void updateStatus(ImagePerfState state, ImageLoadStatus imageLoadStatus) {
        state.setImageLoadStatus(imageLoadStatus);
        this.mImagePerfNotifier.notifyStatusUpdated(state, imageLoadStatus);
        ImagePerfNotifier localImagePerfNotifier = this.mLocalImagePerfNotifier;
        if (localImagePerfNotifier != null) {
            localImagePerfNotifier.notifyStatusUpdated(state, imageLoadStatus);
        }
    }

    private void updateVisibility(ImagePerfState state, VisibilityState visibilityState) {
        this.mImagePerfNotifier.notifyVisibilityUpdated(state, visibilityState);
        ImagePerfNotifier localImagePerfNotifier = this.mLocalImagePerfNotifier;
        if (localImagePerfNotifier != null) {
            localImagePerfNotifier.notifyVisibilityUpdated(state, visibilityState);
        }
    }

    @Override // com.facebook.fresco.ui.common.BaseControllerListener2, com.facebook.fresco.ui.common.ControllerListener2
    public void onEmptyEvent(@Nullable Object callerContext) {
        ImagePerfState state = this.mImagePerfState;
        state.setImageLoadStatus(ImageLoadStatus.EMPTY_EVENT);
        this.mImagePerfNotifier.notifyStatusUpdated(state, ImageLoadStatus.EMPTY_EVENT);
        ImagePerfNotifier localImagePerfNotifier = this.mLocalImagePerfNotifier;
        if (localImagePerfNotifier != null) {
            localImagePerfNotifier.notifyStatusUpdated(state, ImageLoadStatus.EMPTY_EVENT);
        }
    }

    @Override // com.facebook.fresco.ui.common.VisibilityAware
    public void reportVisible(boolean visible) {
        onVisibilityChange(visible);
    }

    @Override // com.facebook.drawee.drawable.VisibilityCallback
    public void onVisibilityChange(boolean visible) {
        ImagePerfState imagePerfState = this.mImagePerfState;
        if (visible) {
            reportViewVisible(imagePerfState, this.mClock.now());
        } else {
            reportViewInvisible(imagePerfState, this.mClock.now());
        }
    }

    @Override // com.facebook.drawee.drawable.VisibilityCallback
    public void onDraw() {
    }
}
