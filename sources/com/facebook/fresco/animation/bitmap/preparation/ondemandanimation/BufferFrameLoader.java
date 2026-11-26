package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.facebook.common.references.CloseableReference;
import com.facebook.fbjni.BuildConfig;
import com.facebook.fresco.animation.backend.AnimationInformation;
import com.facebook.fresco.animation.bitmap.BitmapFrameRenderer;
import com.facebook.fresco.animation.bitmap.preparation.loadframe.AnimationLoaderExecutor;
import com.facebook.fresco.animation.bitmap.preparation.loadframe.FpsCompressorInfo;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BufferFrameLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u0002>?BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J \u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0017J\u0018\u0010+\u001a\u00020'2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0003J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u000bH\u0003J&\u0010.\u001a\u00020/2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/01H\u0017J\u0010\u00102\u001a\u00020/2\u0006\u00103\u001a\u00020\u000bH\u0016J\b\u00104\u001a\u00020/H\u0016J\u0018\u00105\u001a\u00020/2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0002J*\u00106\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b2\b\b\u0002\u00107\u001a\u00020\u000bH\u0003J.\u00108\u001a\u00020/2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0012\u00104\u001a\u00020/*\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J \u0010<\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010=\u001a\u00020\u0019H\u0002J\f\u00103\u001a\u00020\u000b*\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/BufferFrameLoader;", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoader;", "platformBitmapFactory", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "bitmapFrameRenderer", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "fpsCompressor", "Lcom/facebook/fresco/animation/bitmap/preparation/loadframe/FpsCompressorInfo;", "animationInformation", "Lcom/facebook/fresco/animation/backend/AnimationInformation;", "bufferLengthMilliseconds", "", "enableBufferFrameLoaderFix", "", "frameLoaderListener", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderListener;", "enableSingleFrameRendering", "<init>", "(Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;Lcom/facebook/fresco/animation/bitmap/preparation/loadframe/FpsCompressorInfo;Lcom/facebook/fresco/animation/backend/AnimationInformation;IZLcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderListener;Z)V", "getAnimationInformation", "()Lcom/facebook/fresco/animation/backend/AnimationInformation;", "bufferSize", "isSingleFrame", "singleFrameRef", "Lcom/facebook/common/references/CloseableReference;", "Landroid/graphics/Bitmap;", "bufferFramesHash", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/BufferFrameLoader$BufferFrame;", "thresholdFrame", "isFetching", "frameSequence", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/CircularList;", "lastRenderedFrameNumber", "compressionFrameMap", "", "renderableFrameIndexes", "", "getFrame", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;", "frameNumber", ViewProps.WIDTH, ViewProps.HEIGHT, "getSingleFrame", "findNearestToRender", "targetFrame", "prepareFrames", "", "onAnimationLoaded", "Lkotlin/Function0;", "compressToFps", "fps", "clear", "loadNextFrames", "extractDemandedFrame", "count", "obtainFrame", "targetBitmap", "findNearestFrame", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/AnimationBitmapFrame;", "set", "src", "BufferFrame", "Companion", "animated-drawable_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferFrameLoader implements FrameLoader {
    private static final float THRESHOLD_PERCENTAGE = 0.5f;
    private final AnimationInformation animationInformation;
    private final BitmapFrameRenderer bitmapFrameRenderer;
    private final ConcurrentHashMap<Integer, BufferFrame> bufferFramesHash;
    private final int bufferLengthMilliseconds;
    private final int bufferSize;
    private volatile Map<Integer, Integer> compressionFrameMap;
    private final boolean enableBufferFrameLoaderFix;
    private final boolean enableSingleFrameRendering;
    private final FpsCompressorInfo fpsCompressor;
    private final FrameLoaderListener frameLoaderListener;
    private final CircularList frameSequence;
    private volatile boolean isFetching;
    private final boolean isSingleFrame;
    private int lastRenderedFrameNumber;
    private final PlatformBitmapFactory platformBitmapFactory;
    private volatile Set<Integer> renderableFrameIndexes;
    private volatile CloseableReference<Bitmap> singleFrameRef;
    private volatile int thresholdFrame;

    public BufferFrameLoader(PlatformBitmapFactory platformBitmapFactory, BitmapFrameRenderer bitmapFrameRenderer, FpsCompressorInfo fpsCompressor, AnimationInformation animationInformation, int bufferLengthMilliseconds, boolean enableBufferFrameLoaderFix, FrameLoaderListener frameLoaderListener, boolean enableSingleFrameRendering) {
        Intrinsics.checkNotNullParameter(platformBitmapFactory, "platformBitmapFactory");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        Intrinsics.checkNotNullParameter(fpsCompressor, "fpsCompressor");
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        this.platformBitmapFactory = platformBitmapFactory;
        this.bitmapFrameRenderer = bitmapFrameRenderer;
        this.fpsCompressor = fpsCompressor;
        this.animationInformation = animationInformation;
        this.bufferLengthMilliseconds = bufferLengthMilliseconds;
        this.enableBufferFrameLoaderFix = enableBufferFrameLoaderFix;
        this.frameLoaderListener = frameLoaderListener;
        this.enableSingleFrameRendering = enableSingleFrameRendering;
        this.bufferSize = RangesKt.coerceAtLeast((fps(getAnimationInformation()) * this.bufferLengthMilliseconds) / 1000, 1);
        this.isSingleFrame = this.enableSingleFrameRendering && getAnimationInformation().getFrameCount() == 1;
        this.bufferFramesHash = new ConcurrentHashMap<>();
        this.frameSequence = new CircularList(getAnimationInformation().getFrameCount());
        this.lastRenderedFrameNumber = -1;
        this.compressionFrameMap = MapsKt.emptyMap();
        this.renderableFrameIndexes = SetsKt.emptySet();
        compressToFps(fps(getAnimationInformation()));
        this.thresholdFrame = (int) (this.bufferSize * 0.5f);
    }

    public /* synthetic */ BufferFrameLoader(PlatformBitmapFactory platformBitmapFactory, BitmapFrameRenderer bitmapFrameRenderer, FpsCompressorInfo fpsCompressorInfo, AnimationInformation animationInformation, int i, boolean z, FrameLoaderListener frameLoaderListener, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(platformBitmapFactory, bitmapFrameRenderer, fpsCompressorInfo, animationInformation, i, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : frameLoaderListener, (i2 & 128) != 0 ? false : z2);
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    public void onStop() {
        super.onStop();
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    public AnimationInformation getAnimationInformation() {
        return this.animationInformation;
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    public FrameResult getFrame(int frameNumber, int width, int height) {
        if (this.isSingleFrame) {
            return getSingleFrame(width, height);
        }
        Integer cachedFrameIndex = this.compressionFrameMap.get(Integer.valueOf(frameNumber));
        if (this.enableBufferFrameLoaderFix && (width == 0 || height == 0)) {
            FrameLoaderListener frameLoaderListener = this.frameLoaderListener;
            if (frameLoaderListener != null) {
                frameLoaderListener.onZeroFrameDimensions("BufferFrameLoader.getFrame", frameNumber, width, height);
            }
            return findNearestToRender(frameNumber);
        }
        if (cachedFrameIndex == null) {
            return findNearestToRender(frameNumber);
        }
        this.lastRenderedFrameNumber = cachedFrameIndex.intValue();
        BufferFrame cachedFrame = this.bufferFramesHash.get(cachedFrameIndex);
        if (cachedFrame == null || !cachedFrame.isFrameAvailable()) {
            cachedFrame = null;
        }
        if (cachedFrame != null) {
            boolean isTargetAhead = this.frameSequence.isTargetAhead(this.thresholdFrame, cachedFrameIndex.intValue(), this.bufferSize);
            if (isTargetAhead) {
                loadNextFrames(width, height);
            }
            return new FrameResult(cachedFrame.getBitmapRef().mo152clone(), FrameResult.FrameType.SUCCESS);
        }
        loadNextFrames(width, height);
        return findNearestToRender(cachedFrameIndex.intValue());
    }

    private final FrameResult getSingleFrame(int width, int height) {
        CloseableReference<Bitmap> closeableReferenceCloneOrNull;
        FrameLoaderListener frameLoaderListener = this.frameLoaderListener;
        if (frameLoaderListener != null) {
            frameLoaderListener.onSingleFrameRender("BufferFrameLoader.getSingleFrame", width, height);
        }
        CloseableReference<Bitmap> closeableReference = this.singleFrameRef;
        if (closeableReference != null && (closeableReferenceCloneOrNull = closeableReference.cloneOrNull()) != null) {
            return new FrameResult(closeableReferenceCloneOrNull, FrameResult.FrameType.SUCCESS);
        }
        if (width == 0 || height == 0) {
            return new FrameResult(null, FrameResult.FrameType.MISSING);
        }
        CloseableReference<Bitmap> closeableReferenceCreateBitmap = this.platformBitmapFactory.createBitmap(width, height);
        Intrinsics.checkNotNullExpressionValue(closeableReferenceCreateBitmap, "createBitmap(...)");
        BitmapFrameRenderer bitmapFrameRenderer = this.bitmapFrameRenderer;
        Bitmap bitmap = closeableReferenceCreateBitmap.get();
        Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
        bitmapFrameRenderer.renderFrame(0, bitmap);
        this.singleFrameRef = closeableReferenceCreateBitmap;
        return new FrameResult(closeableReferenceCreateBitmap.mo152clone(), FrameResult.FrameType.SUCCESS);
    }

    private final FrameResult findNearestToRender(int targetFrame) {
        AnimationBitmapFrame nearestFrame = findNearestFrame(targetFrame);
        if (nearestFrame != null) {
            CloseableReference<Bitmap> closeableReferenceMo152clone = nearestFrame.getBitmap().mo152clone();
            Intrinsics.checkNotNullExpressionValue(closeableReferenceMo152clone, "clone(...)");
            this.lastRenderedFrameNumber = nearestFrame.getFrameNumber();
            return new FrameResult(closeableReferenceMo152clone, FrameResult.FrameType.NEAREST);
        }
        return new FrameResult(null, FrameResult.FrameType.MISSING);
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    public void prepareFrames(int width, int height, Function0<Unit> onAnimationLoaded) {
        Intrinsics.checkNotNullParameter(onAnimationLoaded, "onAnimationLoaded");
        if (this.isSingleFrame) {
            onAnimationLoaded.invoke();
        } else {
            loadNextFrames(width, height);
            onAnimationLoaded.invoke();
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    public void compressToFps(int fps) {
        int durationMs = getAnimationInformation().getLoopDurationMs() * RangesKt.coerceAtLeast(getAnimationInformation().getLoopCount(), 1);
        this.compressionFrameMap = this.fpsCompressor.calculateReducedIndexes(durationMs, getAnimationInformation().getFrameCount(), RangesKt.coerceAtMost(fps, fps(getAnimationInformation())));
        this.renderableFrameIndexes = CollectionsKt.toSet(this.compressionFrameMap.values());
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    public void clear() {
        CloseableReference.closeSafely(this.singleFrameRef);
        this.singleFrameRef = null;
        Iterable iterableValues = this.bufferFramesHash.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            BufferFrame it = (BufferFrame) element$iv;
            it.release();
        }
        this.bufferFramesHash.clear();
        this.lastRenderedFrameNumber = -1;
    }

    private final void loadNextFrames(final int width, final int height) {
        if ((this.enableBufferFrameLoaderFix && (width == 0 || height == 0)) || this.isFetching) {
            FrameLoaderListener frameLoaderListener = this.frameLoaderListener;
            if (frameLoaderListener != null) {
                frameLoaderListener.onZeroFrameDimensions("BufferFrameLoader.loadNextFrames", RangesKt.coerceAtLeast(this.lastRenderedFrameNumber, 0), width, height);
                return;
            }
            return;
        }
        this.isFetching = true;
        AnimationLoaderExecutor.INSTANCE.execute(new Runnable() { // from class: com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.BufferFrameLoader$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BufferFrameLoader.loadNextFrames$lambda$3(this.f$0, width, height);
            }
        });
    }

    static final void loadNextFrames$lambda$3(BufferFrameLoader this$0, int $width, int $height) {
        while (true) {
            int targetFrame = RangesKt.coerceAtLeast(this$0.lastRenderedFrameNumber, 0);
            BufferFrameLoader this$1 = this$0;
            int $width2 = $width;
            int $height2 = $height;
            boolean success = extractDemandedFrame$default(this$1, targetFrame, $width2, $height2, 0, 8, null);
            if (!success) {
                this$0 = this$1;
                $width = $width2;
                $height = $height2;
            } else {
                this$1.isFetching = false;
                return;
            }
        }
    }

    static /* synthetic */ boolean extractDemandedFrame$default(BufferFrameLoader bufferFrameLoader, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        return bufferFrameLoader.extractDemandedFrame(i, i2, i3, i4);
    }

    private final boolean extractDemandedFrame(int targetFrame, int width, int height, int count) {
        int iIntValue;
        BufferFrame bufferFrame;
        CloseableReference<Bitmap> closeableReference;
        CloseableReference<Bitmap> bitmapRef;
        Iterable $this$filter$iv = this.frameSequence.sublist(targetFrame, this.bufferSize);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            int it = ((Number) element$iv$iv).intValue();
            if (this.renderableFrameIndexes.contains(Integer.valueOf(it))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List nextWindow = (List) destination$iv$iv;
        Set nextWindowIndexes = CollectionsKt.toSet(nextWindow);
        Set<Integer> setKeySet = this.bufferFramesHash.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayDeque oldFramesNumbers = new ArrayDeque(SetsKt.minus((Set) setKeySet, (Iterable) nextWindowIndexes));
        List $this$forEach$iv = nextWindow;
        Iterator it2 = $this$forEach$iv.iterator();
        while (it2.hasNext()) {
            Object element$iv = it2.next();
            int newFrameNumber = ((Number) element$iv).intValue();
            if (this.bufferFramesHash.get(Integer.valueOf(newFrameNumber)) != null) {
                nextWindowIndexes = nextWindowIndexes;
            } else {
                if (this.lastRenderedFrameNumber != -1 && !nextWindowIndexes.contains(Integer.valueOf(this.lastRenderedFrameNumber))) {
                    return false;
                }
                Integer num = (Integer) oldFramesNumbers.pollFirst();
                int deprecatedFrameNumber = num != null ? num.intValue() : -1;
                BufferFrame cachedFrame = this.bufferFramesHash.get(Integer.valueOf(deprecatedFrameNumber));
                CloseableReference<Bitmap> closeableReferenceCloneOrNull = (cachedFrame == null || (bitmapRef = cachedFrame.getBitmapRef()) == null) ? null : bitmapRef.cloneOrNull();
                if (closeableReferenceCloneOrNull == null) {
                    CloseableReference<Bitmap> closeableReferenceCreateBitmap = this.platformBitmapFactory.createBitmap(width, height);
                    Intrinsics.checkNotNullExpressionValue(closeableReferenceCreateBitmap, "createBitmap(...)");
                    bufferFrame = new BufferFrame(closeableReferenceCreateBitmap);
                    CloseableReference<Bitmap> closeableReferenceMo152clone = bufferFrame.getBitmapRef().mo152clone();
                    Intrinsics.checkNotNullExpressionValue(closeableReferenceMo152clone, "clone(...)");
                    closeableReference = closeableReferenceMo152clone;
                } else {
                    bufferFrame = cachedFrame;
                    closeableReference = closeableReferenceCloneOrNull;
                }
                bufferFrame.setUpdatingFrame(true);
                CloseableReference<Bitmap> closeableReference2 = closeableReference;
                try {
                    obtainFrame(closeableReference2, newFrameNumber, width, height);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeableReference2, null);
                    this.bufferFramesHash.remove(Integer.valueOf(deprecatedFrameNumber));
                    bufferFrame.setUpdatingFrame(false);
                    this.bufferFramesHash.put(Integer.valueOf(newFrameNumber), bufferFrame);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(closeableReference2, th);
                        throw th2;
                    }
                }
            }
            it2 = it2;
            nextWindowIndexes = nextWindowIndexes;
        }
        if (nextWindow.isEmpty()) {
            iIntValue = (int) (this.bufferSize * 0.5f);
        } else {
            int windowSize = nextWindow.size();
            int middlePoint = RangesKt.coerceIn((int) (windowSize * 0.5f), 0, windowSize - 1);
            iIntValue = ((Number) nextWindow.get(middlePoint)).intValue();
        }
        this.thresholdFrame = iIntValue;
        return true;
    }

    private final void obtainFrame(CloseableReference<Bitmap> targetBitmap, int targetFrame, int width, int height) {
        CloseableReference<Bitmap> bitmap;
        CloseableReference<Bitmap> closeableReferenceCloneOrNull;
        Throwable th;
        AnimationBitmapFrame nearestFrame = findNearestFrame(targetFrame);
        if (nearestFrame != null && (bitmap = nearestFrame.getBitmap()) != null && (closeableReferenceCloneOrNull = bitmap.cloneOrNull()) != null) {
            CloseableReference<Bitmap> closeableReference = closeableReferenceCloneOrNull;
            try {
                CloseableReference<Bitmap> closeableReference2 = closeableReference;
                int from = nearestFrame.getFrameNumber();
                try {
                    if (from >= targetFrame) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(closeableReference, null);
                    } else {
                        Bitmap bitmap2 = closeableReference2.get();
                        Intrinsics.checkNotNullExpressionValue(bitmap2, "get(...)");
                        try {
                            set(targetBitmap, bitmap2);
                            Iterable $this$forEach$iv = new IntRange(from + 1, targetFrame);
                            Iterator<Integer> it = $this$forEach$iv.iterator();
                            while (it.hasNext()) {
                                int element$iv = ((IntIterator) it).nextInt();
                                BitmapFrameRenderer bitmapFrameRenderer = this.bitmapFrameRenderer;
                                AnimationBitmapFrame nearestFrame2 = nearestFrame;
                                Bitmap bitmap3 = targetBitmap.get();
                                Intrinsics.checkNotNullExpressionValue(bitmap3, "get(...)");
                                bitmapFrameRenderer.renderFrame(element$iv, bitmap3);
                                nearestFrame = nearestFrame2;
                            }
                            CloseableKt.closeFinally(closeableReference, null);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            th = th;
            try {
                throw th;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(closeableReference, th);
                throw th5;
            }
        }
        clear(targetBitmap);
        Iterable $this$forEach$iv2 = new IntRange(0, targetFrame);
        Iterator<Integer> it2 = $this$forEach$iv2.iterator();
        while (it2.hasNext()) {
            int element$iv2 = ((IntIterator) it2).nextInt();
            BitmapFrameRenderer bitmapFrameRenderer2 = this.bitmapFrameRenderer;
            Bitmap bitmap4 = targetBitmap.get();
            Intrinsics.checkNotNullExpressionValue(bitmap4, "get(...)");
            bitmapFrameRenderer2.renderFrame(element$iv2, bitmap4);
        }
    }

    private final AnimationBitmapFrame findNearestFrame(int targetFrame) {
        AnimationBitmapFrame animationBitmapFrame;
        Iterator<Integer> it = new IntRange(0, this.frameSequence.getSize()).iterator();
        do {
            animationBitmapFrame = null;
            if (!it.hasNext()) {
                break;
            }
            int delta = ((IntIterator) it).nextInt();
            int closestFrame = this.frameSequence.getPosition(targetFrame - delta);
            BufferFrame it2 = this.bufferFramesHash.get(Integer.valueOf(closestFrame));
            if (it2 != null) {
                if (!it2.isFrameAvailable()) {
                    it2 = null;
                }
                if (it2 != null) {
                    animationBitmapFrame = new AnimationBitmapFrame(closestFrame, it2.getBitmapRef());
                }
            }
        } while (animationBitmapFrame == null);
        return animationBitmapFrame;
    }

    private final void clear(CloseableReference<Bitmap> closeableReference) {
        if (closeableReference.isValid()) {
            new Canvas(closeableReference.get()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
    }

    private final CloseableReference<Bitmap> set(CloseableReference<Bitmap> closeableReference, Bitmap src) {
        if (closeableReference.isValid() && !Intrinsics.areEqual(closeableReference.get(), src)) {
            Canvas canvas = new Canvas(closeableReference.get());
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawBitmap(src, 0.0f, 0.0f, (Paint) null);
        }
        return closeableReference;
    }

    private final int fps(AnimationInformation $this$fps) {
        return (int) RangesKt.coerceAtLeast(TimeUnit.SECONDS.toMillis(1L) / ((long) ($this$fps.getLoopDurationMs() / $this$fps.getFrameCount())), 1L);
    }

    /* JADX INFO: compiled from: BufferFrameLoader.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/BufferFrameLoader$BufferFrame;", "", "bitmapRef", "Lcom/facebook/common/references/CloseableReference;", "Landroid/graphics/Bitmap;", "<init>", "(Lcom/facebook/common/references/CloseableReference;)V", "getBitmapRef", "()Lcom/facebook/common/references/CloseableReference;", "isUpdatingFrame", "", "()Z", "setUpdatingFrame", "(Z)V", "isFrameAvailable", BuildConfig.BUILD_TYPE, "", "animated-drawable_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class BufferFrame {
        private final CloseableReference<Bitmap> bitmapRef;
        private boolean isUpdatingFrame;

        public BufferFrame(CloseableReference<Bitmap> bitmapRef) {
            Intrinsics.checkNotNullParameter(bitmapRef, "bitmapRef");
            this.bitmapRef = bitmapRef;
        }

        public final CloseableReference<Bitmap> getBitmapRef() {
            return this.bitmapRef;
        }

        /* JADX INFO: renamed from: isUpdatingFrame, reason: from getter */
        public final boolean getIsUpdatingFrame() {
            return this.isUpdatingFrame;
        }

        public final void setUpdatingFrame(boolean z) {
            this.isUpdatingFrame = z;
        }

        public final boolean isFrameAvailable() {
            return !this.isUpdatingFrame && this.bitmapRef.isValid();
        }

        public final void release() {
            CloseableReference.closeSafely(this.bitmapRef);
        }
    }
}
