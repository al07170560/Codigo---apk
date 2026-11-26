package com.facebook.fresco.vito.core.impl;

import android.content.res.Resources;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.fresco.vito.core.VitoImageRequest;
import com.facebook.fresco.vito.options.ImageOptions;
import com.facebook.fresco.vito.renderer.ImageDataModel;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageFetchSubscriber.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012 \u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0016H\u0016J\u001c\u0010\u0018\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0016H\u0016J\u001c\u0010\u0019\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\u001b\u001a\u00020\u001c2\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u0016H\u0002J\u001c\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/ImageFetchSubscriber;", "Lcom/facebook/datasource/DataSubscriber;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "imageId", "", "drawable", "Lcom/facebook/fresco/vito/core/impl/KFrescoVitoDrawable;", "imageToDataModelMapper", "Lkotlin/Function3;", "Landroid/content/res/Resources;", "Lcom/facebook/fresco/vito/options/ImageOptions;", "Lcom/facebook/fresco/vito/renderer/ImageDataModel;", "debugOverlayHandler", "Lcom/facebook/fresco/vito/core/impl/DebugOverlayHandler;", "invalidationExecutor", "Ljava/util/concurrent/Executor;", "<init>", "(JLcom/facebook/fresco/vito/core/impl/KFrescoVitoDrawable;Lkotlin/jvm/functions/Function3;Lcom/facebook/fresco/vito/core/impl/DebugOverlayHandler;Ljava/util/concurrent/Executor;)V", "onNewResult", "", "dataSource", "Lcom/facebook/datasource/DataSource;", "onFailure", "onCancellation", "onProgressUpdate", "invalidate", "notifyFinalResult", "", "originFromExtras", "", "core-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageFetchSubscriber implements DataSubscriber<CloseableReference<CloseableImage>> {
    private final DebugOverlayHandler debugOverlayHandler;
    private final KFrescoVitoDrawable drawable;
    private final long imageId;
    private final Function3<Resources, CloseableImage, ImageOptions, ImageDataModel> imageToDataModelMapper;
    private final Executor invalidationExecutor;

    /* JADX WARN: Multi-variable type inference failed */
    public ImageFetchSubscriber(long imageId, KFrescoVitoDrawable drawable, Function3<? super Resources, ? super CloseableImage, ? super ImageOptions, ? extends ImageDataModel> imageToDataModelMapper, DebugOverlayHandler debugOverlayHandler, Executor invalidationExecutor) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(imageToDataModelMapper, "imageToDataModelMapper");
        this.imageId = imageId;
        this.drawable = drawable;
        this.imageToDataModelMapper = imageToDataModelMapper;
        this.debugOverlayHandler = debugOverlayHandler;
        this.invalidationExecutor = invalidationExecutor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageFetchSubscriber(long j, KFrescoVitoDrawable kFrescoVitoDrawable, Function3 function3, DebugOverlayHandler debugOverlayHandler, Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Executor executor2;
        debugOverlayHandler = (i & 8) != 0 ? null : debugOverlayHandler;
        if ((i & 16) == 0) {
            executor2 = executor;
        } else {
            executor2 = null;
        }
        this(j, kFrescoVitoDrawable, function3, debugOverlayHandler, executor2);
    }

    @Override // com.facebook.datasource.DataSubscriber
    public void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
        final VitoImageRequest request;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.imageId == this.drawable.get_imageId() && (request = this.drawable.getImageRequest()) != null) {
            CloseableReference<CloseableImage> result = dataSource.getResult();
            if (result == null || !result.isValid()) {
                onFailure(dataSource);
                if (result != 0) {
                    result.close();
                    return;
                }
                return;
            }
            this.drawable.setCloseable(result);
            CloseableImage image = result.get();
            ImageLayerDataModel actualImageLayer = this.drawable.getActualImageLayer();
            Resources resources = request.resources;
            ImageOptions imageOptions = request.imageOptions;
            Intrinsics.checkNotNull(image);
            ActualImageHandlerKt.setActualImage(actualImageLayer, resources, imageOptions, image, this.imageToDataModelMapper);
            Executor executor = this.invalidationExecutor;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: com.facebook.fresco.vito.core.impl.ImageFetchSubscriber$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageFetchSubscriber.onNewResult$lambda$0(this.f$0, request);
                    }
                });
            }
            if (dataSource.isFinished()) {
                ProgressLayerHandlerKt.hideProgressLayer(this.drawable);
            }
            ImageInfo imageInfo = image.getImageInfo();
            boolean zNotifyFinalResult = notifyFinalResult(dataSource);
            KFrescoVitoDrawable kFrescoVitoDrawable = this.drawable;
            if (zNotifyFinalResult) {
                kFrescoVitoDrawable.getListenerManager().onFinalImageSet(this.imageId, request, originFromExtras(dataSource), imageInfo, ExtrasUtilsKt.obtainExtras$default(this.drawable, dataSource, result, null, 4, null), this.drawable.getActualImageDrawable());
            } else {
                kFrescoVitoDrawable.getListenerManager().onIntermediateImageSet(this.imageId, request, imageInfo);
            }
            invalidate(this.drawable);
        }
    }

    static final void onNewResult$lambda$0(ImageFetchSubscriber this$0, VitoImageRequest $request) {
        this$0.drawable.getActualImageLayer().fadeIn($request.imageOptions.getFadeDurationMs());
        this$0.drawable.getPlaceholderLayer().fadeOut($request.imageOptions.getFadeDurationMs(), true);
    }

    @Override // com.facebook.datasource.DataSubscriber
    public void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
        VitoImageRequest request;
        Throwable th;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.imageId == this.drawable.get_imageId() && (request = this.drawable.getImageRequest()) != null) {
            ActualImageHandlerKt.setError(this.drawable.getActualImageLayer(), request.resources, request.imageOptions);
            if (dataSource.isFinished()) {
                ProgressLayerHandlerKt.hideProgressLayer(this.drawable);
            }
            if (notifyFinalResult(dataSource)) {
                CloseableReference<CloseableImage> result = dataSource.getResult();
                try {
                    try {
                        this.drawable.getListenerManager().onFailure(this.imageId, request, ImageLayerDataModelExtensionsKt.maybeGetDrawable(this.drawable.getActualImageLayer().getDataModel()), dataSource.getFailureCause(), ExtrasUtilsKt.obtainExtras$default(this.drawable, dataSource, result, null, 4, null));
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(result, null);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(result, th);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                this.drawable.getListenerManager().onIntermediateImageFailed(this.imageId, request, dataSource.getFailureCause());
            }
            this.drawable.getImagePerfListener().onImageError(this.drawable);
            invalidate(this.drawable);
        }
    }

    @Override // com.facebook.datasource.DataSubscriber
    public void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
    }

    @Override // com.facebook.datasource.DataSubscriber
    public void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        ProgressLayerHandlerKt.updateProgress(this.drawable, dataSource);
        DebugOverlayHandler debugOverlayHandler = this.debugOverlayHandler;
        if (debugOverlayHandler != null) {
            debugOverlayHandler.update(this.drawable);
        }
    }

    private final void invalidate(final KFrescoVitoDrawable drawable) {
        Executor executor = this.invalidationExecutor;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.facebook.fresco.vito.core.impl.ImageFetchSubscriber$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    drawable.invalidateSelf();
                }
            });
        } else {
            drawable.invalidateSelf();
        }
        DebugOverlayHandler debugOverlayHandler = this.debugOverlayHandler;
        if (debugOverlayHandler != null) {
            debugOverlayHandler.update(drawable);
        }
    }

    private final boolean notifyFinalResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
        return dataSource == null || dataSource.isFinished() || dataSource.hasMultipleResults();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final int originFromExtras(DataSource<CloseableReference<CloseableImage>> dataSource) {
        Map<String, Object> extras = dataSource.getExtras();
        Object obj = extras != null ? extras.get("origin") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            switch (str.hashCode()) {
                case 3083677:
                    if (str.equals("disk")) {
                        return 3;
                    }
                    break;
                case 103145323:
                    if (str.equals("local")) {
                        return 7;
                    }
                    break;
                case 616257488:
                    if (str.equals("memory_encoded")) {
                        return 4;
                    }
                    break;
                case 1453899309:
                    if (str.equals("memory_bitmap")) {
                        return 5;
                    }
                    break;
                case 1843485230:
                    if (str.equals("network")) {
                        return 2;
                    }
                    break;
            }
        }
        return 1;
    }
}
