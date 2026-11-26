package com.facebook.fresco.animation.frame;

import com.facebook.fresco.animation.backend.AnimationInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DropFramesFrameScheduler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0007H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/facebook/fresco/animation/frame/DropFramesFrameScheduler;", "Lcom/facebook/fresco/animation/frame/FrameScheduler;", "animationInformation", "Lcom/facebook/fresco/animation/backend/AnimationInformation;", "<init>", "(Lcom/facebook/fresco/animation/backend/AnimationInformation;)V", "_loopDurationMs", "", "getFrameNumberToRender", "", "animationTimeMs", "lastFrameTimeMs", "getLoopDurationMs", "getTargetRenderTimeMs", "frameNumber", "getTargetRenderTimeForNextFrameMs", "isInfiniteAnimation", "", "getFrameNumberWithinLoop", "timeInCurrentLoopMs", "Companion", "animated-drawable_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DropFramesFrameScheduler implements FrameScheduler {
    private static final int UNSET = -1;
    private long _loopDurationMs;
    private final AnimationInformation animationInformation;

    public DropFramesFrameScheduler(AnimationInformation animationInformation) {
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        this.animationInformation = animationInformation;
        this._loopDurationMs = -1L;
    }

    @Override // com.facebook.fresco.animation.frame.FrameScheduler
    public int getFrameNumberToRender(long animationTimeMs, long lastFrameTimeMs) {
        long loopDurationMs = getLoopDurationMs();
        if (loopDurationMs == 0) {
            return getFrameNumberWithinLoop(0L);
        }
        if (!isInfiniteAnimation()) {
            long loopCount = animationTimeMs / loopDurationMs;
            if (loopCount >= this.animationInformation.getLoopCount()) {
                return -1;
            }
        }
        long loopCount2 = animationTimeMs % loopDurationMs;
        return getFrameNumberWithinLoop(loopCount2);
    }

    @Override // com.facebook.fresco.animation.frame.FrameScheduler
    public long getLoopDurationMs() {
        if (this._loopDurationMs != -1) {
            return this._loopDurationMs;
        }
        this._loopDurationMs = 0L;
        int frameCount = this.animationInformation.getFrameCount();
        int i = 0;
        while (true) {
            long j = this._loopDurationMs;
            if (i < frameCount) {
                this._loopDurationMs = j + ((long) this.animationInformation.getFrameDurationMs(i));
                i++;
            } else {
                return j;
            }
        }
    }

    @Override // com.facebook.fresco.animation.frame.FrameScheduler
    public long getTargetRenderTimeMs(int frameNumber) {
        long targetRenderTimeMs = 0;
        for (int i = 0; i < frameNumber; i++) {
            targetRenderTimeMs += (long) this.animationInformation.getFrameDurationMs(i);
        }
        return targetRenderTimeMs;
    }

    @Override // com.facebook.fresco.animation.frame.FrameScheduler
    public long getTargetRenderTimeForNextFrameMs(long animationTimeMs) {
        long loopDurationMs = getLoopDurationMs();
        if (loopDurationMs == 0) {
            return -1L;
        }
        if (!isInfiniteAnimation()) {
            long loopCount = animationTimeMs / loopDurationMs;
            if (loopCount >= this.animationInformation.getLoopCount()) {
                return -1L;
            }
        }
        long timePassedInCurrentLoopMs = animationTimeMs % loopDurationMs;
        long timeOfNextFrameInLoopMs = 0;
        int frameCount = this.animationInformation.getFrameCount();
        for (int i = 0; i < frameCount && timeOfNextFrameInLoopMs <= timePassedInCurrentLoopMs; i++) {
            timeOfNextFrameInLoopMs += (long) this.animationInformation.getFrameDurationMs(i);
        }
        long timeUntilNextFrameInLoopMs = timeOfNextFrameInLoopMs - timePassedInCurrentLoopMs;
        return animationTimeMs + timeUntilNextFrameInLoopMs;
    }

    @Override // com.facebook.fresco.animation.frame.FrameScheduler
    public boolean isInfiniteAnimation() {
        return this.animationInformation.getLoopCount() == 0;
    }

    public final int getFrameNumberWithinLoop(long timeInCurrentLoopMs) {
        int frame = 0;
        long currentDuration = 0;
        do {
            currentDuration += (long) this.animationInformation.getFrameDurationMs(frame);
            frame++;
        } while (timeInCurrentLoopMs >= currentDuration);
        return frame - 1;
    }
}
