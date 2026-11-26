package com.facebook.react.animated;

import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.build.ReactBuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameBasedAnimationDriver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/animated/FrameBasedAnimationDriver;", "Lcom/facebook/react/animated/AnimationDriver;", "config", "Lcom/facebook/react/bridge/ReadableMap;", "<init>", "(Lcom/facebook/react/bridge/ReadableMap;)V", "startFrameTimeNanos", "", "frames", "", "toValue", "", "fromValue", "iterations", "", "currentLoop", "logCount", "resetConfig", "", "runAnimationStep", "frameTimeNanos", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FrameBasedAnimationDriver extends AnimationDriver {
    private static final double FRAME_TIME_MILLIS = 16.666666666666668d;
    private int currentLoop;
    private double[] frames;
    private double fromValue;
    private int iterations;
    private int logCount;
    private long startFrameTimeNanos;
    private double toValue;

    public FrameBasedAnimationDriver(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.startFrameTimeNanos = -1L;
        this.frames = new double[0];
        this.iterations = 1;
        this.currentLoop = 1;
        resetConfig(config);
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void resetConfig(ReadableMap config) {
        double d;
        int i;
        int numberOfFrames;
        Intrinsics.checkNotNullParameter(config, "config");
        ReadableArray framesConfig = config.getArray("frames");
        if (framesConfig != null && this.frames.length != (numberOfFrames = framesConfig.size())) {
            double[] dArr = new double[numberOfFrames];
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                dArr[i2] = framesConfig.getDouble(i2);
            }
            this.frames = dArr;
        }
        if (config.hasKey("toValue") && config.getType("toValue") == ReadableType.Number) {
            d = config.getDouble("toValue");
        } else {
            d = 0.0d;
        }
        this.toValue = d;
        if (config.hasKey("iterations") && config.getType("iterations") == ReadableType.Number) {
            i = config.getInt("iterations");
        } else {
            i = 1;
        }
        this.iterations = i;
        this.currentLoop = 1;
        this.hasFinished = this.iterations == 0;
        this.startFrameTimeNanos = -1L;
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void runAnimationStep(long frameTimeNanos) {
        double nextValue;
        ValueAnimatedNode animatedValue = this.animatedValue;
        if (animatedValue == null) {
            throw new IllegalArgumentException("Animated value should not be null".toString());
        }
        if (this.startFrameTimeNanos < 0) {
            this.startFrameTimeNanos = frameTimeNanos;
            if (this.currentLoop == 1) {
                this.fromValue = animatedValue.nodeValue;
            }
        }
        long timeFromStartMillis = (frameTimeNanos - this.startFrameTimeNanos) / 1000000;
        int frameIndex = (int) Math.round(timeFromStartMillis / FRAME_TIME_MILLIS);
        if (frameIndex < 0) {
            String message = "Calculated frame index should never be lower than 0. Called with frameTimeNanos " + frameTimeNanos + " and mStartFrameTimeNanos " + this.startFrameTimeNanos;
            if (ReactBuildConfig.DEBUG) {
                throw new IllegalStateException(message.toString());
            }
            if (this.logCount < 100) {
                FLog.w(ReactConstants.TAG, message);
                this.logCount++;
                return;
            }
            return;
        }
        if (this.hasFinished) {
            return;
        }
        if (frameIndex < this.frames.length - 1) {
            nextValue = (this.frames[frameIndex] * (this.toValue - this.fromValue)) + this.fromValue;
        } else if (this.iterations == -1 || this.currentLoop < this.iterations) {
            double nextValue2 = this.fromValue + (this.frames[this.frames.length - 1] * (this.toValue - this.fromValue));
            this.startFrameTimeNanos = -1L;
            this.currentLoop++;
            nextValue = nextValue2;
        } else {
            nextValue = this.toValue;
            this.hasFinished = true;
        }
        animatedValue.nodeValue = nextValue;
    }
}
