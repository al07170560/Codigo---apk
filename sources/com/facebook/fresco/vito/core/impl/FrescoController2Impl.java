package com.facebook.fresco.vito.core.impl;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.fresco.middleware.MiddlewareUtils;
import com.facebook.fresco.ui.common.ControllerListener2;
import com.facebook.fresco.ui.common.ImagePerfDataListener;
import com.facebook.fresco.ui.common.ImagePerfDataNotifier;
import com.facebook.fresco.ui.common.ImagePerfNotifier;
import com.facebook.fresco.ui.common.OnFadeListener;
import com.facebook.fresco.ui.common.VitoUtils;
import com.facebook.fresco.urimod.DimensionsKt;
import com.facebook.fresco.vito.core.FrescoController2;
import com.facebook.fresco.vito.core.FrescoDrawableInterface;
import com.facebook.fresco.vito.core.FrescoVitoConfig;
import com.facebook.fresco.vito.core.ImagePerfLoggingListener;
import com.facebook.fresco.vito.core.NopDrawable;
import com.facebook.fresco.vito.core.VitoImagePerfListener;
import com.facebook.fresco.vito.core.VitoImagePipeline;
import com.facebook.fresco.vito.core.VitoImageRequest;
import com.facebook.fresco.vito.core.VitoImageRequestListener;
import com.facebook.fresco.vito.core.impl.debug.DebugOverlayFactory2;
import com.facebook.fresco.vito.listener.ImageListener;
import com.facebook.fresco.vito.source.BitmapImageSource;
import com.facebook.fresco.vito.source.ColorImageSource;
import com.facebook.fresco.vito.source.DrawableImageSource;
import com.facebook.fresco.vito.source.DrawableResImageSource;
import com.facebook.fresco.vito.source.EmptyImageSource;
import com.facebook.fresco.vito.source.ImageSource;
import com.facebook.fresco.vito.source.SmartImageSource;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.image.ImageInfoImpl;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrescoController2Impl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001KBY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u0002H\u0018\"\f\b\u0000\u0010\u0018*\u00020\u0019*\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001dJ^\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010\rH\u0016J\"\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J \u00104\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u0010!\u001a\u00020\"2\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u0002012\u0006\u0010 \u001a\u00020\u001aH\u0016J\u0010\u00108\u001a\u0002012\u0006\u0010 \u001a\u00020\u001aH\u0016J\u0010\u00109\u001a\u0002012\u0006\u0010 \u001a\u00020\u001aH\u0016JP\u0010:\u001a\u0002012\u0006\u0010 \u001a\u0002032\u0006\u0010!\u001a\u00020\"2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010<2\u0006\u0010>\u001a\u00020\u001f2\u0014\u0010?\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<\u0018\u00010@2\b\b\u0002\u0010A\u001a\u00020\u001fH\u0002J,\u0010B\u001a\u0002012\u0006\u0010 \u001a\u0002032\u0006\u0010!\u001a\u00020\"2\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<0@H\u0016J,\u0010C\u001a\u0002012\u0006\u0010 \u001a\u0002032\u0006\u0010!\u001a\u00020\"2\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<0@H\u0016J,\u0010D\u001a\u0002012\u0006\u0010 \u001a\u0002032\u0006\u0010!\u001a\u00020\"2\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<0@H\u0016J\u0010\u0010E\u001a\u0002012\u0006\u0010 \u001a\u000203H\u0016J\u0018\u0010F\u001a\u00020\u001f2\u0006\u0010 \u001a\u0002032\u0006\u0010!\u001a\u00020\"H\u0002J(\u0010G\u001a\u0002012\u0006\u0010 \u001a\u0002032\u0006\u0010!\u001a\u00020\"2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u0019H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/FrescoController2Impl;", "Lcom/facebook/fresco/vito/core/impl/DrawableDataSubscriber;", "Lcom/facebook/fresco/vito/core/FrescoController2;", "config", "Lcom/facebook/fresco/vito/core/FrescoVitoConfig;", "hierarcher", "Lcom/facebook/fresco/vito/core/impl/Hierarcher;", "lightweightBackgroundThreadExecutor", "Ljava/util/concurrent/Executor;", "uiThreadExecutor", "imagePipeline", "Lcom/facebook/fresco/vito/core/VitoImagePipeline;", "globalImageListener", "Lcom/facebook/fresco/vito/core/VitoImageRequestListener;", "debugOverlayFactory", "Lcom/facebook/fresco/vito/core/impl/debug/DebugOverlayFactory2;", "imagePerfListenerSupplier", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/fresco/vito/core/ImagePerfLoggingListener;", "vitoImagePerfListener", "Lcom/facebook/fresco/vito/core/VitoImagePerfListener;", "<init>", "(Lcom/facebook/fresco/vito/core/FrescoVitoConfig;Lcom/facebook/fresco/vito/core/impl/Hierarcher;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/facebook/fresco/vito/core/VitoImagePipeline;Lcom/facebook/fresco/vito/core/VitoImageRequestListener;Lcom/facebook/fresco/vito/core/impl/debug/DebugOverlayFactory2;Lcom/facebook/common/internal/Supplier;Lcom/facebook/fresco/vito/core/VitoImagePerfListener;)V", "createDrawable", "T", "Landroid/graphics/drawable/Drawable;", "Lcom/facebook/fresco/vito/core/FrescoDrawableInterface;", "uiFramework", "", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "fetch", "", "drawable", "imageRequest", "Lcom/facebook/fresco/vito/core/VitoImageRequest;", "callerContext", "", "contextChain", "Lcom/facebook/common/callercontext/ContextChain;", "listener", "Lcom/facebook/fresco/vito/listener/ImageListener;", "perfDataListener", "Lcom/facebook/fresco/ui/common/ImagePerfDataListener;", "onFadeListener", "Lcom/facebook/fresco/ui/common/OnFadeListener;", "viewportDimensions", "Landroid/graphics/Rect;", "vitoImageRequestListener", "emptyRequestFastPath", "", "frescoDrawable", "Lcom/facebook/fresco/vito/core/impl/FrescoDrawable2Impl;", "setUpPlaceholder", "imageId", "", "releaseDelayed", "releaseNextFrame", "releaseImmediately", "setActualImage", "image", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "displayImmediately", "dataSource", "Lcom/facebook/datasource/DataSource;", "isIntermediateImage", "onNewResult", "onFailure", "onProgressUpdate", "onRelease", "isAlreadyLoadingImage", "setActualDrawable", "extras", "Lcom/facebook/fresco/ui/common/ControllerListener2$Extras;", "actualImageDrawable", "Companion", "core-java-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FrescoController2Impl implements DrawableDataSubscriber, FrescoController2 {
    private static final Map<String, Object> COMPONENT_EXTRAS;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long EMPTY_IMAGE_ID = Long.MAX_VALUE;
    private static final Map<String, Object> SHORTCUT_EXTRAS;
    private static final String TAG = "FrescoController2Impl";
    private final FrescoVitoConfig config;
    private final DebugOverlayFactory2 debugOverlayFactory;
    private final VitoImageRequestListener globalImageListener;
    private final Hierarcher hierarcher;
    private final Supplier<ImagePerfLoggingListener> imagePerfListenerSupplier;
    private final VitoImagePipeline imagePipeline;
    private final Executor lightweightBackgroundThreadExecutor;
    private final Executor uiThreadExecutor;
    private final VitoImagePerfListener vitoImagePerfListener;

    public FrescoController2Impl(FrescoVitoConfig config, Hierarcher hierarcher, Executor lightweightBackgroundThreadExecutor, Executor uiThreadExecutor, VitoImagePipeline imagePipeline, VitoImageRequestListener globalImageListener, DebugOverlayFactory2 debugOverlayFactory, Supplier<ImagePerfLoggingListener> supplier, VitoImagePerfListener vitoImagePerfListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(hierarcher, "hierarcher");
        Intrinsics.checkNotNullParameter(lightweightBackgroundThreadExecutor, "lightweightBackgroundThreadExecutor");
        Intrinsics.checkNotNullParameter(uiThreadExecutor, "uiThreadExecutor");
        Intrinsics.checkNotNullParameter(imagePipeline, "imagePipeline");
        Intrinsics.checkNotNullParameter(debugOverlayFactory, "debugOverlayFactory");
        Intrinsics.checkNotNullParameter(vitoImagePerfListener, "vitoImagePerfListener");
        this.config = config;
        this.hierarcher = hierarcher;
        this.lightweightBackgroundThreadExecutor = lightweightBackgroundThreadExecutor;
        this.uiThreadExecutor = uiThreadExecutor;
        this.imagePipeline = imagePipeline;
        this.globalImageListener = globalImageListener;
        this.debugOverlayFactory = debugOverlayFactory;
        this.imagePerfListenerSupplier = supplier;
        this.vitoImagePerfListener = vitoImagePerfListener;
    }

    @Override // com.facebook.fresco.vito.core.FrescoController2
    public <T extends Drawable & FrescoDrawableInterface> T createDrawable() {
        return (T) super.createDrawable();
    }

    @Override // com.facebook.fresco.vito.core.FrescoController2
    public <T extends Drawable & FrescoDrawableInterface> T createDrawable(String uiFramework) {
        boolean zUseNewReleaseCallback = this.config.useNewReleaseCallback();
        Supplier<ImagePerfLoggingListener> supplier = this.imagePerfListenerSupplier;
        return new FrescoDrawable2Impl(zUseNewReleaseCallback, supplier != null ? supplier.get() : null, this.vitoImagePerfListener, uiFramework, this.config.experimentalResetVitoImageRequestListener(), this.config.experimentalResetLocalVitoImageRequestListener(), this.config.experimentalResetLocalImagePerfStateListener(), this.config.experimentalResetControllerListener2());
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0306  */
    /* JADX WARN: Code duplicated, block: B:107:0x030a  */
    /* JADX WARN: Code duplicated, block: B:94:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:97:0x02eb  */
    @Override // com.facebook.fresco.vito.core.FrescoController2
    public boolean fetch(final FrescoDrawableInterface drawable, VitoImageRequest imageRequest, final Object callerContext, ContextChain contextChain, ImageListener listener, ImagePerfDataListener perfDataListener, OnFadeListener onFadeListener, final Rect viewportDimensions, VitoImageRequestListener vitoImageRequestListener) throws Throwable {
        CloseableReference<CloseableImage> closeableReference;
        boolean isIntermediateImage;
        QualityInfo qualityInfo;
        boolean z;
        CloseableReference bitmapRef;
        ControllerListener2.Extras finalExtras;
        final VitoImageRequest imageRequest2 = imageRequest;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(imageRequest2, "imageRequest");
        if (!(drawable instanceof FrescoDrawable2Impl)) {
            FLog.e(TAG, "Drawable not supported " + drawable);
            return false;
        }
        if (this.config.fastPathForEmptyRequests() && (imageRequest2.imageSource instanceof EmptyImageSource)) {
            emptyRequestFastPath((FrescoDrawable2Impl) drawable, imageRequest2, callerContext);
            return true;
        }
        ((FrescoDrawable2Impl) drawable).setViewportDimensions(viewportDimensions);
        if (this.config.enableRetriggerListenersIfImageAlreadySet()) {
            ((FrescoDrawable2Impl) drawable).setRetriggerListenersIfImageAlreadySet(true);
        }
        boolean forceReload = ((FrescoDrawable2Impl) drawable).getForceReloadIfImageAlreadySet();
        boolean retriggerListeners = ((FrescoDrawable2Impl) drawable).getRetriggerListenersIfImageAlreadySet();
        if (!forceReload && isAlreadyLoadingImage((FrescoDrawable2Impl) drawable, imageRequest2)) {
            ((FrescoDrawable2Impl) drawable).cancelReleaseNextFrame();
            ((FrescoDrawable2Impl) drawable).cancelReleaseDelayed();
            if (retriggerListeners) {
                ControllerListener2.Extras submitExtras = INSTANCE.obtainExtras(null, null, (FrescoDrawable2) drawable, imageRequest2);
                ((FrescoDrawable2Impl) drawable).getInternalListener().onSubmit(((FrescoDrawable2Impl) drawable).get_imageId(), imageRequest2, callerContext, submitExtras);
                ((FrescoDrawable2Impl) drawable).getImagePerfListener().onImageFetch(drawable);
                Drawable actualImageDrawable = ((FrescoDrawable2Impl) drawable).getActualImageDrawable();
                if (actualImageDrawable != null && (finalExtras = ((FrescoDrawable2Impl) drawable).getTempFinalImageExtras()) != null) {
                    HashMap map = finalExtras.imageExtras;
                    if (map == null) {
                        map = new HashMap();
                    }
                    ((FrescoDrawable2Impl) drawable).getInternalListener().onFinalImageSet(((FrescoDrawable2Impl) drawable).get_imageId(), imageRequest, 7, new ImageInfoImpl(actualImageDrawable.getIntrinsicWidth(), actualImageDrawable.getIntrinsicHeight(), 0, ImmutableQualityInfo.FULL_QUALITY, map), finalExtras, actualImageDrawable);
                    ((FrescoDrawable2Impl) drawable).getImagePerfListener().onImageSuccess(drawable, true);
                }
            }
            return true;
        }
        if (((FrescoDrawable2Impl) drawable).getFetchSubmitted()) {
            ((FrescoDrawable2Impl) drawable).getImagePerfListener().onDrawableReconfigured(drawable);
        }
        ((FrescoDrawable2Impl) drawable).close();
        if (forceReload) {
            ((FrescoDrawable2Impl) drawable).setForceReloadIfImageAlreadySet(true);
        }
        if (retriggerListeners) {
            ((FrescoDrawable2Impl) drawable).setRetriggerListenersIfImageAlreadySet(retriggerListeners);
        }
        ((FrescoDrawable2Impl) drawable).setDrawableDataSubscriber(this);
        ((FrescoDrawable2Impl) drawable).setImageRequest(imageRequest2);
        ((FrescoDrawable2Impl) drawable).setCallerContext(callerContext);
        ((FrescoDrawable2Impl) drawable).setImageListener(listener);
        ((FrescoDrawable2Impl) drawable).setVitoImageRequestListener(this.globalImageListener);
        ((FrescoDrawable2Impl) drawable).setLocalVitoImageRequestListener(vitoImageRequestListener);
        if (perfDataListener != null) {
            ImagePerfNotifier localPerfStateListener = new ImagePerfDataNotifier(perfDataListener);
            ((FrescoDrawable2Impl) drawable).getInternalListener().setLocalImagePerfStateListener(localPerfStateListener);
        } else {
            ((FrescoDrawable2Impl) drawable).getInternalListener().setLocalImagePerfStateListener(null);
        }
        ((FrescoDrawable2Impl) drawable).setOnFadeListener(onFadeListener);
        ((FrescoDrawable2Impl) drawable).setOverlayDrawable(this.hierarcher.buildOverlayDrawable(imageRequest2.resources, imageRequest2.imageOptions));
        final long imageId = VitoUtils.generateIdentifier();
        ((FrescoDrawable2Impl) drawable).setImageId(imageId);
        ControllerListener2.Extras extras = INSTANCE.obtainExtras(null, null, (FrescoDrawable2) drawable, imageRequest2);
        ((FrescoDrawable2Impl) drawable).getInternalListener().onSubmit(imageId, imageRequest2, callerContext, extras);
        ((FrescoDrawable2Impl) drawable).getImagePerfListener().onImageFetch(drawable);
        if (imageRequest2.imageSource instanceof BitmapImageSource) {
            ImageSource imageSource = imageRequest2.imageSource;
            Intrinsics.checkNotNull(imageSource, "null cannot be cast to non-null type com.facebook.fresco.vito.source.BitmapImageSource");
            Bitmap bitmap = ((BitmapImageSource) imageSource).getBitmap();
            CloseableBitmap closeableBitmapOf = CloseableStaticBitmap.of(bitmap, (ResourceReleaser<Bitmap>) new ResourceReleaser() { // from class: com.facebook.fresco.vito.core.impl.FrescoController2Impl$$ExternalSyntheticLambda0
                @Override // com.facebook.common.references.ResourceReleaser
                public final void release(Object obj) {
                    FrescoController2Impl.fetch$lambda$0((Bitmap) obj);
                }
            }, ImmutableQualityInfo.FULL_QUALITY, 0);
            Intrinsics.checkNotNullExpressionValue(closeableBitmapOf, "of(...)");
            CloseableBitmap closeableBitmap = closeableBitmapOf;
            CloseableReference bitmapRef2 = CloseableReference.of(closeableBitmap);
            Intrinsics.checkNotNullExpressionValue(bitmapRef2, "of(...)");
            try {
                ((FrescoDrawable2Impl) drawable).setImageOrigin(5);
                try {
                    bitmapRef = bitmapRef2;
                    try {
                        setActualImage$default(this, (FrescoDrawable2Impl) drawable, imageRequest, bitmapRef, true, null, false, 32, null);
                        try {
                            ((FrescoDrawable2Impl) drawable).setFetchSubmitted(true);
                            CloseableReference.closeSafely((CloseableReference<?>) bitmapRef);
                            return true;
                        } catch (Throwable th) {
                            th = th;
                            CloseableReference.closeSafely((CloseableReference<?>) bitmapRef);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bitmapRef = bitmapRef2;
                }
            } catch (Throwable th4) {
                th = th4;
                bitmapRef = bitmapRef2;
            }
        } else {
            if (imageRequest2.imageSource instanceof ColorImageSource) {
                ImageSource imageSource2 = imageRequest2.imageSource;
                Intrinsics.checkNotNull(imageSource2, "null cannot be cast to non-null type com.facebook.fresco.vito.source.ColorImageSource");
                setActualDrawable((FrescoDrawable2Impl) drawable, imageRequest2, extras, new ColorDrawable(((ColorImageSource) imageSource2).getColor()));
                return true;
            }
            if (imageRequest2.imageSource instanceof DrawableImageSource) {
                ImageSource imageSource3 = imageRequest2.imageSource;
                Intrinsics.checkNotNull(imageSource3, "null cannot be cast to non-null type com.facebook.fresco.vito.source.DrawableImageSource");
                setActualDrawable((FrescoDrawable2Impl) drawable, imageRequest2, extras, ((DrawableImageSource) imageSource3).getDrawable());
                return true;
            }
            if (imageRequest2.imageSource instanceof DrawableResImageSource) {
                ImageSource imageSource4 = imageRequest2.imageSource;
                Intrinsics.checkNotNull(imageSource4, "null cannot be cast to non-null type com.facebook.fresco.vito.source.DrawableResImageSource");
                setActualDrawable((FrescoDrawable2Impl) drawable, imageRequest2, extras, ((DrawableResImageSource) imageSource4).createDrawable(imageRequest2.resources));
                return true;
            }
            CloseableReference<CloseableImage> cachedImage = this.imagePipeline.getCachedImage(imageRequest2);
            boolean needsPlaceholderDrawable = true;
            try {
                if (CloseableReference.isValid(cachedImage)) {
                    try {
                        ((FrescoDrawable2Impl) drawable).setImageOrigin(6);
                        if (this.config.useIntermediateImagesAsPlaceholder()) {
                            if (cachedImage != null) {
                                try {
                                    CloseableImage closeableImage = cachedImage.get();
                                    if (closeableImage == null || (qualityInfo = closeableImage.getQualityInfo()) == null || !qualityInfo.isOfFullQuality()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    closeableReference = cachedImage;
                                }
                            } else {
                                z = false;
                            }
                            if (z) {
                                isIntermediateImage = false;
                            } else {
                                isIntermediateImage = true;
                            }
                            setActualImage((FrescoDrawable2Impl) drawable, imageRequest, cachedImage, true, null, isIntermediateImage);
                            imageRequest2 = imageRequest;
                            closeableReference = cachedImage;
                            ((FrescoDrawable2Impl) drawable).setFetchSubmitted(true);
                            if (!isIntermediateImage) {
                                CloseableReference.closeSafely(closeableReference);
                                return true;
                            }
                            needsPlaceholderDrawable = false;
                        } else {
                            isIntermediateImage = false;
                            try {
                                setActualImage((FrescoDrawable2Impl) drawable, imageRequest, cachedImage, true, null, isIntermediateImage);
                                imageRequest2 = imageRequest;
                                closeableReference = cachedImage;
                                try {
                                    ((FrescoDrawable2Impl) drawable).setFetchSubmitted(true);
                                    if (!isIntermediateImage) {
                                        CloseableReference.closeSafely(closeableReference);
                                        return true;
                                    }
                                    needsPlaceholderDrawable = false;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                closeableReference = cachedImage;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                    CloseableReference.closeSafely(closeableReference);
                    throw th;
                }
                closeableReference = cachedImage;
                CloseableReference.closeSafely(closeableReference);
                if (needsPlaceholderDrawable) {
                    ((FrescoDrawable2Impl) drawable).setProgressDrawable(this.hierarcher.buildProgressDrawable(imageRequest2.resources, imageRequest2.imageOptions));
                    ((FrescoDrawable2Impl) drawable).setProgress(0.0f);
                    ((FrescoDrawable2Impl) drawable).showProgressImmediately();
                    setUpPlaceholder((FrescoDrawable2Impl) drawable, imageRequest2, imageId);
                }
                Runnable fetchRunnable = new Runnable() { // from class: com.facebook.fresco.vito.core.impl.FrescoController2Impl$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        FrescoController2Impl.fetch$lambda$1(imageId, drawable, this, imageRequest2, callerContext, viewportDimensions);
                    }
                };
                if (this.config.submitFetchOnBgThread()) {
                    this.lightweightBackgroundThreadExecutor.execute(fetchRunnable);
                } else {
                    fetchRunnable.run();
                }
                ((FrescoDrawable2Impl) drawable).setFetchSubmitted(true);
                this.debugOverlayFactory.update((FrescoDrawable2) drawable, null);
                return false;
            } catch (Throwable th9) {
                th = th9;
                closeableReference = cachedImage;
            }
        }
    }

    static final void fetch$lambda$0(Bitmap bitmap) {
    }

    static final void fetch$lambda$1(long $imageId, FrescoDrawableInterface $drawable, FrescoController2Impl this$0, VitoImageRequest $imageRequest, Object $callerContext, Rect $viewportDimensions) {
        if ($imageId != ((FrescoDrawable2Impl) $drawable).get_imageId()) {
            return;
        }
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = this$0.imagePipeline.fetchDecodedImage($imageRequest, $callerContext, ((FrescoDrawable2Impl) $drawable).getImageOriginListener(), $imageId, $viewportDimensions != null ? DimensionsKt.asDimensions($viewportDimensions) : null);
        ((FrescoDrawable2Impl) $drawable).setDataSource($imageId, dataSourceFetchDecodedImage);
        dataSourceFetchDecodedImage.subscribe((DataSubscriber) $drawable, this$0.uiThreadExecutor);
    }

    private final void emptyRequestFastPath(FrescoDrawable2Impl frescoDrawable, VitoImageRequest imageRequest, Object callerContext) {
        frescoDrawable.close();
        frescoDrawable.setVitoImageRequestListener(this.globalImageListener);
        frescoDrawable.getInternalListener().onEmptyEvent(callerContext);
        frescoDrawable.setOverlayDrawable(this.hierarcher.buildOverlayDrawable(imageRequest.resources, imageRequest.imageOptions));
        setUpPlaceholder(frescoDrawable, imageRequest, Long.MAX_VALUE);
    }

    private final void setUpPlaceholder(FrescoDrawable2Impl frescoDrawable, VitoImageRequest imageRequest, long imageId) {
        Drawable placeholder = this.hierarcher.buildPlaceholderDrawable(imageRequest.resources, imageRequest.imageOptions);
        frescoDrawable.setPlaceholderDrawable(placeholder);
        frescoDrawable.setImageDrawable(null);
        frescoDrawable.getInternalListener().onPlaceholderSet(imageId, imageRequest, placeholder);
    }

    @Override // com.facebook.fresco.vito.core.FrescoController2
    public void releaseDelayed(FrescoDrawableInterface drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (!(drawable instanceof FrescoDrawable2Impl)) {
            FLog.e(TAG, "Drawable not supported " + drawable);
        } else {
            ((FrescoDrawable2Impl) drawable).getImagePerfListener().onScheduleReleaseDelayed(drawable);
            ((FrescoDrawable2Impl) drawable).scheduleReleaseDelayed(this.config.releaseDelayMs());
        }
    }

    @Override // com.facebook.fresco.vito.core.FrescoController2
    public void releaseNextFrame(FrescoDrawableInterface drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (!(drawable instanceof FrescoDrawable2Impl)) {
            FLog.e(TAG, "Drawable not supported " + drawable);
        } else {
            ((FrescoDrawable2Impl) drawable).getImagePerfListener().onScheduleReleaseNextFrame(drawable);
            ((FrescoDrawable2Impl) drawable).scheduleReleaseNextFrame();
        }
    }

    @Override // com.facebook.fresco.vito.core.FrescoController2
    public void releaseImmediately(FrescoDrawableInterface drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (!(drawable instanceof FrescoDrawable2Impl)) {
            FLog.e(TAG, "Drawable not supported " + drawable);
        } else {
            ((FrescoDrawable2Impl) drawable).getImagePerfListener().onReleaseImmediately(drawable);
            ((FrescoDrawable2Impl) drawable).releaseImmediately();
        }
    }

    static /* synthetic */ void setActualImage$default(FrescoController2Impl frescoController2Impl, FrescoDrawable2Impl frescoDrawable2Impl, VitoImageRequest vitoImageRequest, CloseableReference closeableReference, boolean z, DataSource dataSource, boolean z2, int i, Object obj) {
        boolean z3;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setActualImage");
        }
        if ((i & 32) == 0) {
            z3 = z2;
        } else {
            z3 = false;
        }
        frescoController2Impl.setActualImage(frescoDrawable2Impl, vitoImageRequest, closeableReference, z, dataSource, z3);
    }

    private final void setActualImage(FrescoDrawable2Impl drawable, VitoImageRequest imageRequest, CloseableReference<CloseableImage> image, boolean displayImmediately, DataSource<CloseableReference<CloseableImage>> dataSource, boolean isIntermediateImage) {
        Drawable actualDrawable;
        CloseableImage closeableImage;
        ScaleTypeDrawable actualImageWrapperDrawable = drawable.getActualImageWrapper();
        this.hierarcher.setupActualImageWrapper(actualImageWrapperDrawable, imageRequest.imageOptions, drawable.getCallerContext());
        ImageInfo imageInfo = null;
        if (image == null) {
            actualDrawable = null;
        } else {
            if (this.config.enablePrepareToDrawOnFetch()) {
                CloseableImage closeableImage2 = image.get();
                Intrinsics.checkNotNullExpressionValue(closeableImage2, "get(...)");
                CloseableImage img = closeableImage2;
                if (img instanceof CloseableBitmap) {
                    Bitmap bitmap = ((CloseableBitmap) img).getUnderlyingBitmap();
                    if (bitmap != null) {
                        bitmap.prepareToDraw();
                    } else {
                        FLog.w(TAG, "underlyingBitmap is null during prepareToDraw, image may be closed");
                    }
                }
            }
            actualDrawable = this.hierarcher.buildActualImageDrawable(imageRequest.resources, imageRequest.imageOptions, image);
        }
        actualImageWrapperDrawable.setCurrent(actualDrawable == null ? NopDrawable.INSTANCE : actualDrawable);
        drawable.setImage(actualImageWrapperDrawable, image);
        if (displayImmediately || imageRequest.imageOptions.getFadeDurationMs() <= 0) {
            drawable.showImageImmediately();
        } else {
            drawable.fadeInImage(imageRequest.imageOptions.getFadeDurationMs());
        }
        if (imageRequest.imageOptions.get_autoPlay() && (actualDrawable instanceof Animatable)) {
            ((Animatable) actualDrawable).start();
        }
        ControllerListener2.Extras extras = INSTANCE.obtainExtras(dataSource, image, drawable, imageRequest);
        if (image != null && (closeableImage = image.get()) != null) {
            imageInfo = closeableImage.getImageInfo();
        }
        ImageInfo imageInfo2 = imageInfo;
        if (image != null) {
            drawable.getInternalListener().onImageSet(image, drawable.getViewportDimensions());
        }
        if (!isIntermediateImage && INSTANCE.notifyFinalResult(dataSource)) {
            drawable.getInternalListener().onFinalImageSet(drawable.get_imageId(), imageRequest, drawable.getImageOrigin(), imageInfo2, extras, actualDrawable);
            if (drawable.getRetriggerListenersIfImageAlreadySet()) {
                drawable.setTempFinalImageExtras(extras);
            }
        } else {
            drawable.getInternalListener().onIntermediateImageSet(drawable.get_imageId(), imageRequest, imageInfo2);
        }
        drawable.getImagePerfListener().onImageSuccess(drawable, displayImmediately);
        float progress = 1.0f;
        if (dataSource != null && !dataSource.isFinished()) {
            progress = dataSource.getProgress();
        }
        drawable.setProgress(progress);
        this.debugOverlayFactory.update(drawable, extras);
    }

    @Override // com.facebook.fresco.vito.core.impl.DrawableDataSubscriber
    public void onNewResult(FrescoDrawable2Impl drawable, VitoImageRequest imageRequest, DataSource<CloseableReference<CloseableImage>> dataSource) throws Throwable {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!dataSource.hasResult()) {
            return;
        }
        CloseableReference<CloseableImage> result = dataSource.getResult();
        try {
            if (!CloseableReference.isValid(result)) {
                try {
                    onFailure(drawable, imageRequest, dataSource);
                } catch (Throwable th) {
                    th = th;
                    CloseableReference.closeSafely(result);
                    throw th;
                }
            } else {
                try {
                    setActualImage$default(this, drawable, imageRequest, result, false, dataSource, false, 32, null);
                } catch (Throwable th2) {
                    th = th2;
                    CloseableReference.closeSafely(result);
                    throw th;
                }
            }
            CloseableReference.closeSafely(result);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.facebook.fresco.vito.core.impl.DrawableDataSubscriber
    public void onFailure(FrescoDrawable2Impl drawable, VitoImageRequest imageRequest, DataSource<CloseableReference<CloseableImage>> dataSource) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Drawable errorDrawable = this.hierarcher.buildErrorDrawable(imageRequest.resources, imageRequest.imageOptions);
        drawable.setProgress(1.0f);
        drawable.setImageDrawable(errorDrawable);
        if (!drawable.isDefaultLayerIsOn()) {
            if (imageRequest.imageOptions.getFadeDurationMs() <= 0) {
                drawable.showImageImmediately();
            } else {
                drawable.fadeInImage(imageRequest.imageOptions.getFadeDurationMs());
            }
        } else {
            drawable.setPlaceholderDrawable(null);
            drawable.setProgressDrawable(null);
        }
        ControllerListener2.Extras extras = INSTANCE.obtainExtras(dataSource, dataSource.getResult(), drawable, imageRequest);
        if (INSTANCE.notifyFinalResult(dataSource)) {
            drawable.getInternalListener().onFailure(drawable.get_imageId(), imageRequest, errorDrawable, dataSource.getFailureCause(), extras);
        } else {
            drawable.getInternalListener().onIntermediateImageFailed(drawable.get_imageId(), imageRequest, dataSource.getFailureCause());
        }
        drawable.getImagePerfListener().onImageError(drawable);
        this.debugOverlayFactory.update(drawable, extras);
    }

    @Override // com.facebook.fresco.vito.core.impl.DrawableDataSubscriber
    public void onProgressUpdate(FrescoDrawable2Impl drawable, VitoImageRequest imageRequest, DataSource<CloseableReference<CloseableImage>> dataSource) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!dataSource.isFinished()) {
            drawable.setProgress(dataSource.getProgress());
        }
    }

    @Override // com.facebook.fresco.vito.core.impl.DrawableDataSubscriber
    public void onRelease(FrescoDrawable2Impl drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        VitoImageRequest imageRequest = drawable.getImageRequest();
        if (imageRequest != null) {
            boolean useOfferBackBitmap = this.config.useOfferBackOnRelease();
            boolean useOfferBackNonBitmap = this.config.useOfferBackOnReleaseForNonBitmapImage();
            if (useOfferBackBitmap || useOfferBackNonBitmap) {
                CloseableReference<CloseableImage> closeableReference = drawable.imageReference;
                CloseableImage image = closeableReference != null ? closeableReference.get() : null;
                if (closeableReference != null && CloseableReference.isValid(closeableReference) && image != null) {
                    boolean shouldOfferBack = image instanceof CloseableBitmap ? useOfferBackBitmap : useOfferBackNonBitmap;
                    if (shouldOfferBack) {
                        this.imagePipeline.returnImageToCache(imageRequest, closeableReference);
                    }
                }
            }
            drawable.getInternalListener().onRelease(drawable.get_imageId(), imageRequest, INSTANCE.obtainExtras(null, null, drawable, imageRequest));
        }
        drawable.getImagePerfListener().onImageRelease(drawable);
    }

    private final boolean isAlreadyLoadingImage(FrescoDrawable2Impl drawable, VitoImageRequest imageRequest) {
        if (drawable.getDrawableDataSubscriber() != this || !drawable.getFetchSubmitted()) {
            return false;
        }
        if (this.config.useSmartPropertyDiffing()) {
            return imageRequest.equalsIfHasImage(drawable.getImageRequest(), drawable.hasImage());
        }
        return Intrinsics.areEqual(imageRequest, drawable.getImageRequest());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setActualDrawable(FrescoDrawable2Impl drawable, VitoImageRequest imageRequest, ControllerListener2.Extras extras, Drawable actualImageDrawable) {
        ScaleTypeDrawable actualImageWrapperDrawable = drawable.getActualImageWrapper();
        this.hierarcher.setupActualImageWrapper(actualImageWrapperDrawable, imageRequest.imageOptions, drawable.getCallerContext());
        Drawable actualDrawable = this.hierarcher.applyRoundingOptions(imageRequest.resources, actualImageDrawable, imageRequest.imageOptions);
        actualImageWrapperDrawable.setCurrent(actualDrawable);
        drawable.setImage(actualImageWrapperDrawable, null);
        drawable.showImageImmediately();
        drawable.setImageOrigin(7);
        drawable.setFetchSubmitted(true);
        if (imageRequest.imageOptions.get_autoPlay() && (actualImageDrawable instanceof Animatable)) {
            ((Animatable) actualImageDrawable).start();
        }
        HashMap map = extras.imageExtras;
        if (map == null) {
            map = new HashMap();
        }
        drawable.getInternalListener().onFinalImageSet(drawable.get_imageId(), imageRequest, 7, new ImageInfoImpl(actualImageDrawable.getIntrinsicWidth(), actualImageDrawable.getIntrinsicHeight(), 0, ImmutableQualityInfo.FULL_QUALITY, map), extras, actualDrawable);
        drawable.getImagePerfListener().onImageSuccess(drawable, true);
        this.debugOverlayFactory.update(drawable, extras);
    }

    /* JADX INFO: compiled from: FrescoController2Impl.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001e\u0010\u0018\u001a\u00020\u00192\u0014\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u0010H\u0002RL\u0010\u0004\u001a@\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00010\u0001 \u0007*\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00010\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000RL\u0010\t\u001a@\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00010\u0001 \u0007*\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00010\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/FrescoController2Impl$Companion;", "", "<init>", "()V", "COMPONENT_EXTRAS", "", "", "kotlin.jvm.PlatformType", "", "SHORTCUT_EXTRAS", "TAG", "EMPTY_IMAGE_ID", "", "obtainExtras", "Lcom/facebook/fresco/ui/common/ControllerListener2$Extras;", "dataSource", "Lcom/facebook/datasource/DataSource;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "image", "drawable", "Lcom/facebook/fresco/vito/core/impl/FrescoDrawable2;", "imageRequest", "Lcom/facebook/fresco/vito/core/VitoImageRequest;", "notifyFinalResult", "", "core-java-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ControllerListener2.Extras obtainExtras(DataSource<CloseableReference<CloseableImage>> dataSource, CloseableReference<CloseableImage> image, FrescoDrawable2 drawable, VitoImageRequest imageRequest) {
            Map<String, Object> extras;
            Uri uri;
            Map imageSourceExtras;
            boolean logWithHighSamplingRate;
            if (image == null) {
                extras = null;
            } else {
                extras = image.get().getExtras();
            }
            Uri sourceUri = null;
            VitoImageRequest vitoImageRequest = drawable.getImageRequest();
            if (vitoImageRequest == null) {
                uri = null;
                imageSourceExtras = null;
                logWithHighSamplingRate = false;
            } else {
                boolean logWithHighSamplingRate2 = vitoImageRequest.logWithHighSamplingRate;
                ImageRequest finalImageRequest = vitoImageRequest.finalImageRequest;
                if (finalImageRequest != null) {
                    sourceUri = finalImageRequest.getSourceUri();
                }
                Object obj = vitoImageRequest.extras.get("image_source_extras");
                Map imageSourceExtras2 = obj instanceof Map ? (Map) obj : null;
                uri = sourceUri;
                imageSourceExtras = imageSourceExtras2;
                logWithHighSamplingRate = logWithHighSamplingRate2;
            }
            Map imageSourceExtras3 = FrescoController2Impl.COMPONENT_EXTRAS;
            ControllerListener2.Extras extras2 = MiddlewareUtils.obtainExtras(imageSourceExtras3, FrescoController2Impl.SHORTCUT_EXTRAS, dataSource != null ? dataSource.getExtras() : null, imageSourceExtras, drawable.getViewportDimensions(), drawable.getActualImageScaleType(), drawable.getActualImageFocusPoint(), extras, drawable.getCallerContext(), logWithHighSamplingRate, uri);
            extras2.smartUrlFetchStrategy = imageRequest.extras.get("smart_fetch_strategy");
            extras2.smartUrlModificationResult = imageRequest.extras.get("smart_mod_result");
            Object obj2 = imageRequest.extras.get("smart_original_url");
            extras2.smartOriginalUri = obj2 instanceof Uri ? (Uri) obj2 : null;
            extras2.uiFramework = drawable.getUiFramework();
            extras2.imageSource = imageRequest.imageSource;
            ImageSource imageSource = imageRequest.imageSource;
            SmartImageSource smartImageSource = imageSource instanceof SmartImageSource ? (SmartImageSource) imageSource : null;
            extras2.sizingHint = smartImageSource != null ? smartImageSource.getSizingHint() : null;
            return extras2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean notifyFinalResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
            return dataSource == null || dataSource.isFinished() || dataSource.hasMultipleResults();
        }
    }

    static {
        Map<String, Object> mapOf = ImmutableMap.of("component_tag", "vito2");
        Intrinsics.checkNotNullExpressionValue(mapOf, "of(...)");
        COMPONENT_EXTRAS = mapOf;
        Map<String, Object> mapOf2 = ImmutableMap.of("origin", "memory_bitmap", "origin_sub", "shortcut");
        Intrinsics.checkNotNullExpressionValue(mapOf2, "of(...)");
        SHORTCUT_EXTRAS = mapOf2;
    }
}
