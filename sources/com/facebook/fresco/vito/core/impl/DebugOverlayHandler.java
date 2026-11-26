package com.facebook.fresco.vito.core.impl;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.internal.Supplier;
import com.facebook.fresco.vito.core.VitoImageRequest;
import com.facebook.fresco.vito.core.impl.debug.DebugDataProvider;
import com.facebook.fresco.vito.core.impl.debug.DebugLogcatReporter;
import com.facebook.fresco.vito.core.impl.debug.DebugOverlayDrawable;
import com.facebook.fresco.vito.core.impl.debug.DebugOverlayImageOriginColor;
import com.facebook.fresco.vito.core.impl.debug.ImageFitRatioConfig;
import com.facebook.fresco.vito.core.impl.debug.LightweightDebugOverlayDrawable;
import com.facebook.fresco.vito.core.impl.debug.StringAndColorDebugDataProvider;
import com.facebook.fresco.vito.core.impl.debug.StringDebugDataProvider;
import com.facebook.fresco.vito.renderer.DrawableImageDataModel;
import com.facebook.fresco.vito.renderer.ImageDataModel;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugOverlayHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nB%\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/DebugOverlayHandler;", "", "isEnabled", "Lcom/facebook/common/internal/Supplier;", "", "useLightweight", "debugDataProviders", "", "Lcom/facebook/fresco/vito/core/impl/debug/DebugDataProvider;", "<init>", "(Lcom/facebook/common/internal/Supplier;ZLjava/util/List;)V", "(Lcom/facebook/common/internal/Supplier;Ljava/util/List;)V", "update", "", "drawable", "Lcom/facebook/fresco/vito/core/impl/KFrescoVitoDrawable;", "updateFull", "updateLightweight", "extractDebugOverlayDrawable", "Lcom/facebook/fresco/vito/core/impl/debug/DebugOverlayDrawable;", "extractLightweightOverlayDrawable", "Lcom/facebook/fresco/vito/core/impl/debug/LightweightDebugOverlayDrawable;", "core-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DebugOverlayHandler {
    private final List<DebugDataProvider> debugDataProviders;
    private final Supplier<Boolean> isEnabled;
    private final boolean useLightweight;

    /* JADX WARN: Multi-variable type inference failed */
    public DebugOverlayHandler(Supplier<Boolean> isEnabled, boolean useLightweight, List<? extends DebugDataProvider> debugDataProviders) {
        Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        Intrinsics.checkNotNullParameter(debugDataProviders, "debugDataProviders");
        this.isEnabled = isEnabled;
        this.useLightweight = useLightweight;
        this.debugDataProviders = debugDataProviders;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DebugOverlayHandler(Supplier supplier, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            List $this$_init__u24lambda_u240 = CollectionsKt.createListBuilder();
            $this$_init__u24lambda_u240.add(com.facebook.fresco.vito.core.impl.debug.DebugDataProviderKt.getImageIDProvider());
            $this$_init__u24lambda_u240.add(com.facebook.fresco.vito.core.impl.debug.DebugDataProviderKt.getDrawableDimensionsProvider());
            $this$_init__u24lambda_u240.add(DebugDataProviderKt.getImageDimensionsProvider());
            $this$_init__u24lambda_u240.add(DebugDataProviderKt.createImageFitRatioProvider(new ImageFitRatioConfig(0.0f, 0.0f, 0.0f, 0L, 15, null)));
            $this$_init__u24lambda_u240.add(DebugDataProviderKt.createWastedMemoryProvider(new ImageFitRatioConfig(0.0f, 0.0f, 0.0f, 0L, 15, null)));
            $this$_init__u24lambda_u240.add(DebugDataProviderKt.getImageOriginProvider());
            $this$_init__u24lambda_u240.add(DebugDataProviderKt.getImageOriginSubcategoryProvider());
            $this$_init__u24lambda_u240.add(com.facebook.fresco.vito.core.impl.debug.DebugDataProviderKt.getHdrGainmapProvider());
            list = CollectionsKt.build($this$_init__u24lambda_u240);
        }
        this(supplier, z, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DebugOverlayHandler(Supplier<Boolean> isEnabled, List<? extends DebugDataProvider> debugDataProviders) {
        this(isEnabled, false, debugDataProviders);
        Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        Intrinsics.checkNotNullParameter(debugDataProviders, "debugDataProviders");
    }

    public final void update(KFrescoVitoDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (!this.isEnabled.get().booleanValue()) {
            return;
        }
        if (this.useLightweight) {
            updateLightweight(drawable);
        } else {
            updateFull(drawable);
        }
    }

    private final void updateFull(final KFrescoVitoDrawable drawable) {
        ImageRequest imageRequest;
        Uri sourceUri;
        Object obj;
        DebugOverlayDrawable debugOverlayDrawable = extractDebugOverlayDrawable(drawable);
        drawable.setOnBoundsChangedCallback(new Function0() { // from class: com.facebook.fresco.vito.core.impl.DebugOverlayHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DebugOverlayHandler.updateFull$lambda$1(this.f$0, drawable);
            }
        });
        debugOverlayDrawable.reset();
        Iterable $this$forEach$iv = this.debugDataProviders;
        for (Object element$iv : $this$forEach$iv) {
            DebugDataProvider it = (DebugDataProvider) element$iv;
            if (it instanceof StringDebugDataProvider) {
                DebugOverlayDrawable.addDebugData$default(debugOverlayDrawable, it.getShortName(), ((StringDebugDataProvider) it).extractData(drawable), 0, 4, null);
            } else {
                if (!(it instanceof StringAndColorDebugDataProvider)) {
                    throw new NoWhenBranchMatchedException();
                }
                Pair<String, Integer> pairExtractDataAndColor = ((StringAndColorDebugDataProvider) it).extractDataAndColor(drawable);
                String data = pairExtractDataAndColor.component1();
                int color = pairExtractDataAndColor.component2().intValue();
                debugOverlayDrawable.addDebugData(it.getShortName(), data, color);
                if (Intrinsics.areEqual(it.getShortName(), "I:D")) {
                    if (data.length() > 0) {
                        debugOverlayDrawable.setBackgroundColor((16777215 & color) | 1342177280);
                    }
                }
            }
        }
        ImageDataModel model = drawable.getActualImageLayer().getDataModel();
        if (model != null) {
            Rect viewport = drawable.getViewportDimensions();
            int targetWidth = (viewport == null || viewport.width() <= 0) ? drawable.getBounds().width() : viewport.width();
            int targetHeight = (viewport == null || viewport.height() <= 0) ? drawable.getBounds().height() : viewport.height();
            Map<String, Object> mapExtractOriginExtras = DebugDataProviderKt.extractOriginExtras(drawable);
            String origin = (mapExtractOriginExtras == null || (obj = mapExtractOriginExtras.get("origin")) == null) ? null : obj.toString();
            String string = null;
            DebugLogcatReporter debugLogcatReporter = DebugLogcatReporter.INSTANCE;
            long j = drawable.get_imageId();
            VitoImageRequest imageRequest2 = drawable.getImageRequest();
            if (imageRequest2 != null && (imageRequest = imageRequest2.finalImageRequest) != null && (sourceUri = imageRequest.getSourceUri()) != null) {
                string = sourceUri.toString();
            }
            DebugLogcatReporter.maybeReport$default(debugLogcatReporter, j, string, model.getWidth(), model.getHeight(), targetWidth, targetHeight, origin, null, 128, null);
        }
    }

    static final Unit updateFull$lambda$1(DebugOverlayHandler this$0, KFrescoVitoDrawable $drawable) {
        this$0.update($drawable);
        return Unit.INSTANCE;
    }

    private final void updateLightweight(KFrescoVitoDrawable drawable) {
        LightweightDebugOverlayDrawable overlayDrawable = extractLightweightOverlayDrawable(drawable);
        List textParts = new ArrayList();
        int originColor = DebugOverlayImageOriginColor.getImageOriginColor("unknown");
        boolean originColorSet = false;
        Iterable $this$forEach$iv = this.debugDataProviders;
        for (Object element$iv : $this$forEach$iv) {
            DebugDataProvider it = (DebugDataProvider) element$iv;
            if (it instanceof StringDebugDataProvider) {
                textParts.add(((StringDebugDataProvider) it).extractData(drawable));
            } else {
                if (!(it instanceof StringAndColorDebugDataProvider)) {
                    throw new NoWhenBranchMatchedException();
                }
                Pair<String, Integer> pairExtractDataAndColor = ((StringAndColorDebugDataProvider) it).extractDataAndColor(drawable);
                String data = pairExtractDataAndColor.component1();
                int color = pairExtractDataAndColor.component2().intValue();
                textParts.add(data);
                if (!originColorSet) {
                    originColor = color;
                    originColorSet = true;
                }
            }
        }
        List $this$filter$iv = textParts;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        overlayDrawable.setDebugText(CollectionsKt.joinToString$default((List) destination$iv$iv, " | ", null, null, 0, null, null, 62, null));
        overlayDrawable.setOriginColor(originColor);
    }

    private final DebugOverlayDrawable extractDebugOverlayDrawable(KFrescoVitoDrawable drawable) {
        ImageLayerDataModel debugOverlayImageLayer = drawable.getDebugOverlayImageLayer();
        ImageDataModel model = debugOverlayImageLayer != null ? debugOverlayImageLayer.getDataModel() : null;
        if (model == null || !(model instanceof DrawableImageDataModel) || !(((DrawableImageDataModel) model).getDrawable() instanceof DebugOverlayDrawable)) {
            DebugOverlayDrawable debugOverlayDrawable = new DebugOverlayDrawable("K", 0, 2, null);
            ImageLayerDataModel $this$extractDebugOverlayDrawable_u24lambda_u245 = drawable.createLayer$core_impl_release();
            ImageLayerDataModel.configure$default($this$extractDebugOverlayDrawable_u24lambda_u245, new DrawableImageDataModel(debugOverlayDrawable, false, 2, null), null, null, null, null, null, 62, null);
            drawable.setDebugOverlayImageLayer($this$extractDebugOverlayDrawable_u24lambda_u245);
            return debugOverlayDrawable;
        }
        Drawable drawable2 = ((DrawableImageDataModel) model).getDrawable();
        Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type com.facebook.fresco.vito.core.impl.debug.DebugOverlayDrawable");
        return (DebugOverlayDrawable) drawable2;
    }

    private final LightweightDebugOverlayDrawable extractLightweightOverlayDrawable(KFrescoVitoDrawable drawable) {
        ImageLayerDataModel debugOverlayImageLayer = drawable.getDebugOverlayImageLayer();
        ImageDataModel model = debugOverlayImageLayer != null ? debugOverlayImageLayer.getDataModel() : null;
        if (model == null || !(model instanceof DrawableImageDataModel) || !(((DrawableImageDataModel) model).getDrawable() instanceof LightweightDebugOverlayDrawable)) {
            LightweightDebugOverlayDrawable overlayDrawable = new LightweightDebugOverlayDrawable();
            ImageLayerDataModel $this$extractLightweightOverlayDrawable_u24lambda_u246 = drawable.createLayer$core_impl_release();
            ImageLayerDataModel.configure$default($this$extractLightweightOverlayDrawable_u24lambda_u246, new DrawableImageDataModel(overlayDrawable, false, 2, null), null, null, null, null, null, 62, null);
            drawable.setDebugOverlayImageLayer($this$extractLightweightOverlayDrawable_u24lambda_u246);
            return overlayDrawable;
        }
        Drawable drawable2 = ((DrawableImageDataModel) model).getDrawable();
        Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type com.facebook.fresco.vito.core.impl.debug.LightweightDebugOverlayDrawable");
        return (LightweightDebugOverlayDrawable) drawable2;
    }
}
