package com.facebook.fresco.vito.core.impl;

import android.content.res.Resources;
import com.facebook.fresco.vito.options.ImageOptions;
import com.facebook.fresco.vito.renderer.ImageDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundLayerHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"setupBackgroundLayer", "", "Lcom/facebook/fresco/vito/core/impl/KFrescoVitoDrawable;", "resources", "Landroid/content/res/Resources;", "imageOptions", "Lcom/facebook/fresco/vito/options/ImageOptions;", "core-impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BackgroundLayerHandlerKt {
    public static final void setupBackgroundLayer(KFrescoVitoDrawable $this$setupBackgroundLayer, Resources resources, ImageOptions imageOptions) {
        ImageLayerDataModel layer;
        Intrinsics.checkNotNullParameter($this$setupBackgroundLayer, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageOptions, "imageOptions");
        ImageDataModel backgroundModel = KImageOptionsKt.createBackgroundModel(imageOptions, resources);
        if (backgroundModel == null) {
            ImageLayerDataModel backgroundLayer = $this$setupBackgroundLayer.getBackgroundLayer();
            if (backgroundLayer != null) {
                ImageLayerDataModel.reset$default(backgroundLayer, false, 1, null);
            }
            $this$setupBackgroundLayer.setBackgroundLayer(null);
            return;
        }
        ImageLayerDataModel layer2 = $this$setupBackgroundLayer.getBackgroundLayer();
        if (layer2 == null) {
            ImageLayerDataModel layer3 = $this$setupBackgroundLayer.createLayer$core_impl_release();
            $this$setupBackgroundLayer.setBackgroundLayer(layer3);
            layer = layer3;
        } else {
            layer = layer2;
        }
        ImageLayerDataModel.configure$default(layer, backgroundModel, imageOptions.getRoundingOptions(), null, KImageOptionsKt.createActualImageCanvasTransformation(imageOptions), null, null, 52, null);
    }
}
