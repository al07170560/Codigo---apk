package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AnimationCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0011H\u0002J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010#\u001a\u00020$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/AnimationCoordinator;", "", "<init>", "()V", "FREQUENCY_PERFORMANCE_MS", "", "FREQUENCY_LOADERS_MS", "FPS_STEP_PERCENTAGE", "", "MIN_RENDERING_FPS_PERCENTAGE", "successCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "failuresCounter", "criticalCounter", "runningAnimations", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/DynamicRenderingFps;", "", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "calculatePerformance", "Ljava/lang/Runnable;", "clearUnusedFrameLoaders", "schedulePerformance", "", "scheduleLoaders", "updateRenderingFps", "", "animation", "delta", "onRenderFrame", "frameResult", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;", "animated-drawable_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnimationCoordinator {
    private static final float FPS_STEP_PERCENTAGE = 0.2f;
    private static final long FREQUENCY_LOADERS_MS = 10000;
    private static final long FREQUENCY_PERFORMANCE_MS = 2000;
    private static final float MIN_RENDERING_FPS_PERCENTAGE = 0.5f;
    public static final AnimationCoordinator INSTANCE = new AnimationCoordinator();
    private static final AtomicInteger successCounter = new AtomicInteger(0);
    private static final AtomicInteger failuresCounter = new AtomicInteger(0);
    private static final AtomicInteger criticalCounter = new AtomicInteger(0);
    private static final ConcurrentHashMap<DynamicRenderingFps, Integer> runningAnimations = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    private static final Lazy handler = LazyKt.lazy(new Function0() { // from class: com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.AnimationCoordinator$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AnimationCoordinator.handler_delegate$lambda$0();
        }
    });
    private static final Runnable calculatePerformance = new Runnable() { // from class: com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.AnimationCoordinator$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            AnimationCoordinator.calculatePerformance$lambda$3();
        }
    };
    private static final Runnable clearUnusedFrameLoaders = new Runnable() { // from class: com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.AnimationCoordinator$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            AnimationCoordinator.clearUnusedFrameLoaders$lambda$4();
        }
    };

    /* JADX INFO: compiled from: AnimationCoordinator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FrameResult.FrameType.values().length];
            try {
                iArr[FrameResult.FrameType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FrameResult.FrameType.NEAREST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FrameResult.FrameType.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AnimationCoordinator() {
    }

    static {
        INSTANCE.getHandler().post(calculatePerformance);
        INSTANCE.getHandler().post(clearUnusedFrameLoaders);
    }

    private final Handler getHandler() {
        return (Handler) handler.getValue();
    }

    static final Handler handler_delegate$lambda$0() {
        HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    static final void calculatePerformance$lambda$3() {
        float success = successCounter.getAndSet(0);
        float failures = failuresCounter.getAndSet(0);
        float critical = criticalCounter.getAndSet(0);
        float totalFrames = success + failures + critical;
        if (totalFrames > 0.0f) {
            float successRatio = success / totalFrames;
            float failuresRatio = failures / totalFrames;
            float criticalRatio = critical / totalFrames;
            if (failuresRatio > 0.25f || criticalRatio > 0.1f) {
                Map $this$forEach$iv = runningAnimations;
                for (Map.Entry<DynamicRenderingFps, Integer> entry : $this$forEach$iv.entrySet()) {
                    DynamicRenderingFps animation = entry.getKey();
                    int fpsStep = entry.getValue().intValue();
                    INSTANCE.updateRenderingFps(animation, -fpsStep);
                }
            } else if (successRatio > 0.98f) {
                Map $this$forEach$iv2 = runningAnimations;
                for (Map.Entry<DynamicRenderingFps, Integer> entry2 : $this$forEach$iv2.entrySet()) {
                    DynamicRenderingFps animation2 = entry2.getKey();
                    int fpsStep2 = entry2.getValue().intValue();
                    INSTANCE.updateRenderingFps(animation2, fpsStep2);
                }
            }
            runningAnimations.clear();
        }
        INSTANCE.schedulePerformance();
    }

    static final void clearUnusedFrameLoaders$lambda$4() {
        long maxUnusedTime = System.currentTimeMillis() - FREQUENCY_LOADERS_MS;
        FrameLoaderFactory.INSTANCE.clearUnusedUntil(new Date(maxUnusedTime));
        INSTANCE.scheduleLoaders();
    }

    private final boolean schedulePerformance() {
        return getHandler().postDelayed(calculatePerformance, FREQUENCY_PERFORMANCE_MS);
    }

    private final boolean scheduleLoaders() {
        return getHandler().postDelayed(clearUnusedFrameLoaders, FREQUENCY_LOADERS_MS);
    }

    private final void updateRenderingFps(DynamicRenderingFps animation, int delta) {
        int minRenderingFps = (int) RangesKt.coerceAtLeast(animation.getAnimationFps() * 0.5f, 1.0f);
        int renderingFps = RangesKt.coerceIn(animation.getRenderingFps() + delta, minRenderingFps, animation.getAnimationFps());
        if (renderingFps != animation.getRenderingFps()) {
            animation.setRenderingFps(renderingFps);
        }
    }

    public final void onRenderFrame(DynamicRenderingFps animation, FrameResult frameResult) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(frameResult, "frameResult");
        if (!runningAnimations.contains(animation)) {
            int fps = animation.getAnimationFps();
            int fpsStep = (int) (fps * 0.2f);
            runningAnimations.put(animation, Integer.valueOf(fpsStep));
        }
        switch (WhenMappings.$EnumSwitchMapping$0[frameResult.getType().ordinal()]) {
            case 1:
                successCounter.incrementAndGet();
                return;
            case 2:
                failuresCounter.incrementAndGet();
                return;
            case 3:
                criticalCounter.incrementAndGet();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
