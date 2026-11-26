package com.facebook.fresco.vito.core.impl;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.fresco.vito.options.ImageOptions;
import com.facebook.fresco.vito.renderer.DrawableImageDataModel;
import com.facebook.imagepipeline.image.CloseableImage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ProgressLayerHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"setupProgressLayer", "", "Lcom/facebook/fresco/vito/core/impl/KFrescoVitoDrawable;", "resources", "Landroid/content/res/Resources;", "imageOptions", "Lcom/facebook/fresco/vito/options/ImageOptions;", "hideProgressLayer", "updateProgress", "dataSource", "Lcom/facebook/datasource/DataSource;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "setProgress", "Landroid/graphics/drawable/Drawable;", "progress", "", "core-impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ProgressLayerHandlerKt {
    public static final void setupProgressLayer(KFrescoVitoDrawable $this$setupProgressLayer, Resources resources, ImageOptions imageOptions) {
        ImageLayerDataModel layer;
        Intrinsics.checkNotNullParameter($this$setupProgressLayer, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageOptions, "imageOptions");
        Drawable drawable = KImageOptionsKt.createProgressDrawable(imageOptions, resources);
        if (drawable == null) {
            ImageLayerDataModel progressLayer = $this$setupProgressLayer.getProgressLayer();
            if (progressLayer != null) {
                ImageLayerDataModel.reset$default(progressLayer, false, 1, null);
            }
            $this$setupProgressLayer.setProgressLayer(null);
            return;
        }
        ImageLayerDataModel layer2 = $this$setupProgressLayer.getProgressLayer();
        if (layer2 != null) {
            layer = layer2;
        } else {
            ImageLayerDataModel layer3 = $this$setupProgressLayer.createLayer$core_impl_release();
            $this$setupProgressLayer.setProgressLayer(layer3);
            layer = layer3;
        }
        setProgress(drawable, 0.0f);
        ImageLayerDataModel.configure$default(layer, new DrawableImageDataModel(drawable, false, 2, null), null, null, KImageOptionsKt.createProgressCanvasTransformation(imageOptions), null, null, 54, null);
    }

    public static final void hideProgressLayer(KFrescoVitoDrawable $this$hideProgressLayer) {
        Intrinsics.checkNotNullParameter($this$hideProgressLayer, "<this>");
        ImageLayerDataModel progressLayer = $this$hideProgressLayer.getProgressLayer();
        if (progressLayer != null) {
            ImageLayerDataModel.reset$default(progressLayer, false, 1, null);
        }
    }

    public static final void updateProgress(KFrescoVitoDrawable $this$updateProgress, DataSource<CloseableReference<CloseableImage>> dataSource) {
        Intrinsics.checkNotNullParameter($this$updateProgress, "<this>");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        ImageLayerDataModel progressLayer = $this$updateProgress.getProgressLayer();
        Drawable $this$updateProgress_u24lambda_u240 = ImageLayerDataModelExtensionsKt.maybeGetDrawable(progressLayer != null ? progressLayer.getDataModel() : null);
        if ($this$updateProgress_u24lambda_u240 != null && !dataSource.isFinished()) {
            setProgress($this$updateProgress_u24lambda_u240, dataSource.getProgress());
        }
    }

    public static final void setProgress(Drawable $this$setProgress, float progress) {
        Intrinsics.checkNotNullParameter($this$setProgress, "<this>");
        $this$setProgress.setLevel(MathKt.roundToInt(10000.0f * progress));
        DrawableExtensionsKt.toggleAnimation($this$setProgress, $this$setProgress.getLevel() <= 9990);
    }
}
