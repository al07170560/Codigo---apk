package com.facebook.fresco.vito.core.impl;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.fresco.ui.common.ControllerListener2;
import com.facebook.fresco.ui.common.ImagePerfDataListener;
import com.facebook.fresco.ui.common.ImagePerfDataNotifier;
import com.facebook.fresco.ui.common.OnFadeListener;
import com.facebook.fresco.ui.common.VitoUtils;
import com.facebook.fresco.vito.core.CombinedImageListener;
import com.facebook.fresco.vito.core.FrescoController2;
import com.facebook.fresco.vito.core.FrescoDrawableInterface;
import com.facebook.fresco.vito.core.FrescoVitoConfig;
import com.facebook.fresco.vito.core.ImagePerfLoggingListener;
import com.facebook.fresco.vito.core.VitoImagePerfListener;
import com.facebook.fresco.vito.core.VitoImagePipeline;
import com.facebook.fresco.vito.core.VitoImageRequest;
import com.facebook.fresco.vito.core.VitoImageRequestListener;
import com.facebook.fresco.vito.listener.ImageListener;
import com.facebook.fresco.vito.options.ImageOptions;
import com.facebook.fresco.vito.options.ImageOptionsDrawableFactory;
import com.facebook.fresco.vito.renderer.AnimatedDrawableImageDataModel;
import com.facebook.fresco.vito.renderer.BitmapImageDataModel;
import com.facebook.fresco.vito.renderer.DrawableImageDataModel;
import com.facebook.fresco.vito.renderer.ImageDataModel;
import com.facebook.fresco.vito.source.BitmapImageSource;
import com.facebook.fresco.vito.source.ColorImageSource;
import com.facebook.fresco.vito.source.DrawableImageSource;
import com.facebook.fresco.vito.source.DrawableResImageSource;
import com.facebook.fresco.vito.source.ImageSource;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.image.ImageInfoImpl;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import java.io.Closeable;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KFrescoController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 J2\u00020\u0001:\u0001JB[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010 \u001a\u0002H!\"\f\b\u0000\u0010!*\u00020\"*\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0002\u0010&J^\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u00010\nH\u0016J(\u00109\u001a\u00020:2\u0006\u0010)\u001a\u00020;2\u0006\u0010<\u001a\u00020\"2\u0006\u0010*\u001a\u00020+2\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u00020:2\u0006\u0010)\u001a\u00020#H\u0016J\u0010\u0010@\u001a\u00020:2\u0006\u0010)\u001a\u00020#H\u0016J\u0010\u0010A\u001a\u00020:2\u0006\u0010)\u001a\u00020#H\u0016J\u000e\u0010B\u001a\u0004\u0018\u00010;*\u00020#H\u0002J.\u0010C\u001a\u00020(*\u00020;2\u0006\u0010*\u001a\u00020+2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010E2\b\b\u0002\u0010F\u001a\u00020(H\u0002J\u0018\u0010G\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u0010)\u001a\u00020;H\u0002J\u0018\u0010H\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\"2\u0006\u0010I\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006K"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/KFrescoController;", "Lcom/facebook/fresco/vito/core/FrescoController2;", "config", "Lcom/facebook/fresco/vito/core/FrescoVitoConfig;", "vitoImagePipeline", "Lcom/facebook/fresco/vito/core/VitoImagePipeline;", "uiThreadExecutor", "Ljava/util/concurrent/Executor;", "lightweightBackgroundThreadExecutor", "globalImageRequestListener", "Lcom/facebook/fresco/vito/core/VitoImageRequestListener;", "imagePerfLoggingListenerSupplier", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/fresco/vito/core/ImagePerfLoggingListener;", "imagePerfListener", "Lcom/facebook/fresco/vito/core/VitoImagePerfListener;", "drawableFactory", "Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;", "<init>", "(Lcom/facebook/fresco/vito/core/FrescoVitoConfig;Lcom/facebook/fresco/vito/core/VitoImagePipeline;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/facebook/fresco/vito/core/VitoImageRequestListener;Lcom/facebook/common/internal/Supplier;Lcom/facebook/fresco/vito/core/VitoImagePerfListener;Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;)V", "imageToDataModelMapper", "Lkotlin/Function3;", "Landroid/content/res/Resources;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "Lcom/facebook/fresco/vito/options/ImageOptions;", "Lcom/facebook/fresco/vito/renderer/ImageDataModel;", "debugOverlayHandler", "Lcom/facebook/fresco/vito/core/impl/DebugOverlayHandler;", "getDebugOverlayHandler", "()Lcom/facebook/fresco/vito/core/impl/DebugOverlayHandler;", "setDebugOverlayHandler", "(Lcom/facebook/fresco/vito/core/impl/DebugOverlayHandler;)V", "createDrawable", "T", "Landroid/graphics/drawable/Drawable;", "Lcom/facebook/fresco/vito/core/FrescoDrawableInterface;", "uiFramework", "", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "fetch", "", "drawable", "imageRequest", "Lcom/facebook/fresco/vito/core/VitoImageRequest;", "callerContext", "", "contextChain", "Lcom/facebook/common/callercontext/ContextChain;", "listener", "Lcom/facebook/fresco/vito/listener/ImageListener;", "perfDataListener", "Lcom/facebook/fresco/ui/common/ImagePerfDataListener;", "onFadeListener", "Lcom/facebook/fresco/ui/common/OnFadeListener;", "viewportDimensions", "Landroid/graphics/Rect;", "vitoImageRequestListener", "setDrawableAsActualImage", "", "Lcom/facebook/fresco/vito/core/impl/KFrescoVitoDrawable;", "actualImageDrawable", "imageId", "", "releaseDelayed", "releaseNextFrame", "releaseImmediately", "asVitoDrawableOrNull", "setActualImage", "imageReference", "Lcom/facebook/common/references/CloseableReference;", "isIntermediateImage", "isAlreadyLoadingImage", "createDrawableModel", "options", "Companion", "core-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KFrescoController implements FrescoController2 {
    private static final String TAG = "KFrescoController";
    private final FrescoVitoConfig config;
    private DebugOverlayHandler debugOverlayHandler;
    private final ImageOptionsDrawableFactory drawableFactory;
    private final VitoImageRequestListener globalImageRequestListener;
    private final VitoImagePerfListener imagePerfListener;
    private final Supplier<ImagePerfLoggingListener> imagePerfLoggingListenerSupplier;
    private final Function3<Resources, CloseableImage, ImageOptions, ImageDataModel> imageToDataModelMapper;
    private final Executor lightweightBackgroundThreadExecutor;
    private final Executor uiThreadExecutor;
    private final VitoImagePipeline vitoImagePipeline;

    public KFrescoController(FrescoVitoConfig config, VitoImagePipeline vitoImagePipeline, Executor uiThreadExecutor, Executor lightweightBackgroundThreadExecutor, VitoImageRequestListener globalImageRequestListener, Supplier<ImagePerfLoggingListener> supplier, VitoImagePerfListener imagePerfListener, ImageOptionsDrawableFactory drawableFactory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(vitoImagePipeline, "vitoImagePipeline");
        Intrinsics.checkNotNullParameter(uiThreadExecutor, "uiThreadExecutor");
        Intrinsics.checkNotNullParameter(lightweightBackgroundThreadExecutor, "lightweightBackgroundThreadExecutor");
        Intrinsics.checkNotNullParameter(imagePerfListener, "imagePerfListener");
        this.config = config;
        this.vitoImagePipeline = vitoImagePipeline;
        this.uiThreadExecutor = uiThreadExecutor;
        this.lightweightBackgroundThreadExecutor = lightweightBackgroundThreadExecutor;
        this.globalImageRequestListener = globalImageRequestListener;
        this.imagePerfLoggingListenerSupplier = supplier;
        this.imagePerfListener = imagePerfListener;
        this.drawableFactory = drawableFactory;
        this.imageToDataModelMapper = new Function3() { // from class: com.facebook.fresco.vito.core.impl.KFrescoController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return KFrescoController.imageToDataModelMapper$lambda$4(this.f$0, (Resources) obj, (CloseableImage) obj2, (ImageOptions) obj3);
            }
        };
    }

    public /* synthetic */ KFrescoController(FrescoVitoConfig frescoVitoConfig, VitoImagePipeline vitoImagePipeline, Executor executor, Executor executor2, VitoImageRequestListener vitoImageRequestListener, Supplier supplier, BaseVitoImagePerfListener baseVitoImagePerfListener, ImageOptionsDrawableFactory imageOptionsDrawableFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(frescoVitoConfig, vitoImagePipeline, executor, executor2, (i & 16) != 0 ? null : vitoImageRequestListener, (i & 32) != 0 ? null : supplier, (i & 64) != 0 ? new BaseVitoImagePerfListener() : baseVitoImagePerfListener, (i & 128) != 0 ? null : imageOptionsDrawableFactory);
    }

    @Override // com.facebook.fresco.vito.core.FrescoController2
    public <T extends Drawable & FrescoDrawableInterface> T createDrawable() {
        return (T) super.createDrawable();
    }

    static final ImageDataModel imageToDataModelMapper$lambda$4(KFrescoController this$0, Resources resources, CloseableImage closeableImage, ImageOptions imageOptions) {
        BitmapImageDataModel bitmapImageDataModelCreateDrawableModel;
        Drawable it;
        BitmapImageDataModel bitmapImageDataModel;
        Drawable it2;
        ImageDataModel imageDataModelCreateDrawableModel;
        BitmapImageDataModel bitmapImageDataModelCreateDrawableModel2;
        Drawable it3;
        BitmapImageDataModel bitmapImageDataModel2;
        Drawable it4;
        ImageDataModel imageDataModelCreateDrawableModel2;
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(closeableImage, "closeableImage");
        Intrinsics.checkNotNullParameter(imageOptions, "imageOptions");
        FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
        ImageDataModel imageDataModel = null;
        if (!FrescoSystrace.isTracing()) {
            ImageOptionsDrawableFactory customDrawableFactory = imageOptions.getCustomDrawableFactory();
            if (customDrawableFactory != null && (it4 = customDrawableFactory.createDrawable(resources, closeableImage, imageOptions)) != null && (imageDataModelCreateDrawableModel2 = this$0.createDrawableModel(it4, imageOptions)) != null) {
                return imageDataModelCreateDrawableModel2;
            }
            if (closeableImage instanceof CloseableBitmap) {
                Bitmap bitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
                if (bitmap != null) {
                    if (this$0.config.enablePrepareToDrawOnFetch()) {
                        bitmap.prepareToDraw();
                    }
                    boolean isRounded = Intrinsics.areEqual(closeableImage.getExtras().get("is_rounded"), (Object) true);
                    bitmapImageDataModel2 = new BitmapImageDataModel(bitmap, isRounded);
                } else {
                    bitmapImageDataModel2 = null;
                }
                bitmapImageDataModelCreateDrawableModel2 = bitmapImageDataModel2;
            } else {
                ImageOptionsDrawableFactory imageOptionsDrawableFactory = this$0.drawableFactory;
                bitmapImageDataModelCreateDrawableModel2 = (imageOptionsDrawableFactory == null || (it3 = imageOptionsDrawableFactory.createDrawable(resources, closeableImage, imageOptions)) == null) ? null : this$0.createDrawableModel(it3, imageOptions);
            }
            if (bitmapImageDataModelCreateDrawableModel2 != null) {
                return bitmapImageDataModelCreateDrawableModel2;
            }
            FLog.e(TAG, "Could not create Drawable for CloseableImage: " + imageOptions);
            return null;
        }
        FrescoSystrace.beginSection("KFrescoController#imageToDataModelMapper");
        try {
            ImageOptionsDrawableFactory customDrawableFactory2 = imageOptions.getCustomDrawableFactory();
            if (customDrawableFactory2 == null || (it2 = customDrawableFactory2.createDrawable(resources, closeableImage, imageOptions)) == null || (imageDataModelCreateDrawableModel = this$0.createDrawableModel(it2, imageOptions)) == null) {
                if (closeableImage instanceof CloseableBitmap) {
                    Bitmap bitmap2 = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
                    if (bitmap2 != null) {
                        if (this$0.config.enablePrepareToDrawOnFetch()) {
                            bitmap2.prepareToDraw();
                        }
                        boolean isRounded2 = Intrinsics.areEqual(closeableImage.getExtras().get("is_rounded"), (Object) true);
                        bitmapImageDataModel = new BitmapImageDataModel(bitmap2, isRounded2);
                    } else {
                        bitmapImageDataModel = null;
                    }
                    bitmapImageDataModelCreateDrawableModel = bitmapImageDataModel;
                } else {
                    ImageOptionsDrawableFactory imageOptionsDrawableFactory2 = this$0.drawableFactory;
                    bitmapImageDataModelCreateDrawableModel = (imageOptionsDrawableFactory2 == null || (it = imageOptionsDrawableFactory2.createDrawable(resources, closeableImage, imageOptions)) == null) ? null : this$0.createDrawableModel(it, imageOptions);
                }
                if (bitmapImageDataModelCreateDrawableModel == null) {
                    FLog.e(TAG, "Could not create Drawable for CloseableImage: " + imageOptions);
                } else {
                    imageDataModel = bitmapImageDataModelCreateDrawableModel;
                }
            } else {
                imageDataModel = imageDataModelCreateDrawableModel;
            }
            return imageDataModel;
        } finally {
            FrescoSystrace.endSection();
        }
    }

    public final DebugOverlayHandler getDebugOverlayHandler() {
        return this.debugOverlayHandler;
    }

    public final void setDebugOverlayHandler(DebugOverlayHandler debugOverlayHandler) {
        this.debugOverlayHandler = debugOverlayHandler;
    }

    @Override // com.facebook.fresco.vito.core.FrescoController2
    public <T extends Drawable & FrescoDrawableInterface> T createDrawable(String uiFramework) {
        ImagePerfLoggingListener p0;
        ImagePerfLoggingListener p1;
        FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
        if (!FrescoSystrace.isTracing()) {
            KFrescoVitoDrawable drawable = new KFrescoVitoDrawable(this.imagePerfListener, this.config.experimentalResetVitoImageRequestListener(), this.config.experimentalResetLocalVitoImageRequestListener(), this.config.experimentalResetLocalImagePerfStateListener(), this.config.experimentalResetControllerListener2(), this.config.experimentalOptimizeAlphaHandling());
            drawable.setUiFramework(uiFramework);
            Supplier<ImagePerfLoggingListener> supplier = this.imagePerfLoggingListenerSupplier;
            if (supplier != null && (p1 = supplier.get()) != null) {
                drawable.getListenerManager().setImagePerfLoggingListener(p1);
            }
            return drawable;
        }
        FrescoSystrace.beginSection("KFrescoController#createDrawable");
        try {
            KFrescoVitoDrawable drawable2 = new KFrescoVitoDrawable(this.imagePerfListener, this.config.experimentalResetVitoImageRequestListener(), this.config.experimentalResetLocalVitoImageRequestListener(), this.config.experimentalResetLocalImagePerfStateListener(), this.config.experimentalResetControllerListener2(), this.config.experimentalOptimizeAlphaHandling());
            drawable2.setUiFramework(uiFramework);
            Supplier<ImagePerfLoggingListener> supplier2 = this.imagePerfLoggingListenerSupplier;
            if (supplier2 != null && (p0 = supplier2.get()) != null) {
                drawable2.getListenerManager().setImagePerfLoggingListener(p0);
            }
            return drawable2;
        } finally {
            FrescoSystrace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:153:0x0401 A[Catch: all -> 0x063b, TryCatch #4 {all -> 0x063b, blocks: (B:151:0x03f8, B:153:0x0401, B:154:0x040b, B:156:0x044d, B:158:0x045c, B:164:0x0497, B:163:0x048a), top: B:240:0x03f8 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x044d A[Catch: all -> 0x063b, TryCatch #4 {all -> 0x063b, blocks: (B:151:0x03f8, B:153:0x0401, B:154:0x040b, B:156:0x044d, B:158:0x045c, B:164:0x0497, B:163:0x048a), top: B:240:0x03f8 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0459  */
    /* JADX WARN: Code duplicated, block: B:163:0x048a A[Catch: all -> 0x063b, TryCatch #4 {all -> 0x063b, blocks: (B:151:0x03f8, B:153:0x0401, B:154:0x040b, B:156:0x044d, B:158:0x045c, B:164:0x0497, B:163:0x048a), top: B:240:0x03f8 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x04e9 A[Catch: all -> 0x03e8, TRY_LEAVE, TryCatch #3 {all -> 0x03e8, blocks: (B:109:0x0366, B:111:0x0370, B:113:0x0379, B:121:0x0390, B:127:0x039a, B:132:0x03b2, B:138:0x03c9, B:166:0x04c1, B:168:0x04e9, B:172:0x051f, B:174:0x0523, B:178:0x0546, B:182:0x0559, B:188:0x0568, B:190:0x056c), top: B:239:0x035b }] */
    /* JADX WARN: Code duplicated, block: B:171:0x051c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0523 A[Catch: all -> 0x03e8, TRY_LEAVE, TryCatch #3 {all -> 0x03e8, blocks: (B:109:0x0366, B:111:0x0370, B:113:0x0379, B:121:0x0390, B:127:0x039a, B:132:0x03b2, B:138:0x03c9, B:166:0x04c1, B:168:0x04e9, B:172:0x051f, B:174:0x0523, B:178:0x0546, B:182:0x0559, B:188:0x0568, B:190:0x056c), top: B:239:0x035b }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0544  */
    /* JADX WARN: Code duplicated, block: B:187:0x0566  */
    /* JADX WARN: Code duplicated, block: B:190:0x056c A[Catch: all -> 0x03e8, TRY_LEAVE, TryCatch #3 {all -> 0x03e8, blocks: (B:109:0x0366, B:111:0x0370, B:113:0x0379, B:121:0x0390, B:127:0x039a, B:132:0x03b2, B:138:0x03c9, B:166:0x04c1, B:168:0x04e9, B:172:0x051f, B:174:0x0523, B:178:0x0546, B:182:0x0559, B:188:0x0568, B:190:0x056c), top: B:239:0x035b }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0583  */
    /* JADX WARN: Code duplicated, block: B:198:0x0594  */
    /* JADX WARN: Code duplicated, block: B:206:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:208:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:209:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:217:0x05cc A[Catch: all -> 0x063e, TRY_ENTER, TryCatch #6 {all -> 0x063e, blocks: (B:96:0x031e, B:98:0x0322, B:101:0x033d, B:103:0x0345, B:104:0x034b, B:115:0x0384, B:118:0x038a, B:123:0x0394, B:129:0x03ac, B:134:0x03b8, B:192:0x057b, B:196:0x0585, B:199:0x0596, B:201:0x059e, B:203:0x05a4, B:210:0x05b4, B:217:0x05cc, B:218:0x05ff, B:222:0x0618, B:224:0x062e), top: B:244:0x031e }] */
    /* JADX WARN: Code duplicated, block: B:224:0x062e A[Catch: all -> 0x063e, TRY_LEAVE, TryCatch #6 {all -> 0x063e, blocks: (B:96:0x031e, B:98:0x0322, B:101:0x033d, B:103:0x0345, B:104:0x034b, B:115:0x0384, B:118:0x038a, B:123:0x0394, B:129:0x03ac, B:134:0x03b8, B:192:0x057b, B:196:0x0585, B:199:0x0596, B:201:0x059e, B:203:0x05a4, B:210:0x05b4, B:217:0x05cc, B:218:0x05ff, B:222:0x0618, B:224:0x062e), top: B:244:0x031e }] */
    /* JADX WARN: Code duplicated, block: B:235:0x054a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x029d  */
    @Override // com.facebook.fresco.vito.core.FrescoController2
    public boolean fetch(final FrescoDrawableInterface drawable, final VitoImageRequest imageRequest, final Object callerContext, ContextChain contextChain, ImageListener listener, ImagePerfDataListener perfDataListener, OnFadeListener onFadeListener, Rect viewportDimensions, VitoImageRequestListener vitoImageRequestListener) throws Throwable {
        final KFrescoController kFrescoController;
        final long imageId;
        ImagePerfDataNotifier localPerfStateListener;
        final boolean useOfferBackBitmap;
        final boolean useOfferBackNonBitmap;
        ImageOptions options;
        ImageSource source;
        CloseableReference<CloseableImage> cachedImage;
        boolean isIntermediateImage;
        boolean hasImage;
        DebugOverlayHandler debugOverlayHandler;
        boolean z;
        CloseableImage closeableImage;
        QualityInfo qualityInfo;
        boolean isIntermediateImage2;
        CloseableImage closeableImage2;
        QualityInfo qualityInfo2;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
        if (!FrescoSystrace.isTracing()) {
            if (!(drawable instanceof KFrescoVitoDrawable)) {
                FLog.e(TAG, "Drawable not supported " + drawable);
                return false;
            }
            if (this.config.enableRetriggerListenersIfImageAlreadySet()) {
                ((KFrescoVitoDrawable) drawable).setRetriggerListenersIfImageAlreadySet(true);
            }
            boolean forceReload = ((KFrescoVitoDrawable) drawable).getForceReloadIfImageAlreadySet();
            boolean retriggerListeners = ((KFrescoVitoDrawable) drawable).getRetriggerListenersIfImageAlreadySet();
            if (!forceReload && isAlreadyLoadingImage(imageRequest, (KFrescoVitoDrawable) drawable)) {
                ImageReleaseScheduler.INSTANCE.cancelAllReleasing((KFrescoVitoDrawable) drawable);
                if (!retriggerListeners || !((KFrescoVitoDrawable) drawable).hasImage()) {
                    return true;
                }
                Closeable closeable = ((KFrescoVitoDrawable) drawable).getCloseable();
                CloseableReference closeableReference = closeable instanceof CloseableReference ? (CloseableReference) closeable : null;
                Object obj = closeableReference != null ? closeableReference.get() : null;
                CloseableImage closeableImage3 = obj instanceof CloseableImage ? (CloseableImage) obj : null;
                ((KFrescoVitoDrawable) drawable).getListenerManager().onFinalImageSet(((KFrescoVitoDrawable) drawable).get_imageId(), imageRequest, 6, closeableImage3 != null ? closeableImage3.getImageInfo() : null, ExtrasUtilsKt.obtainExtras$default((KFrescoVitoDrawable) drawable, null, null, closeableImage3 != null ? closeableImage3.getExtras() : null, 3, null), ((KFrescoVitoDrawable) drawable).getActualImageDrawable());
                return true;
            }
            if (((KFrescoVitoDrawable) drawable).getFetchSubmitted()) {
                ((KFrescoVitoDrawable) drawable).getImagePerfListener().onDrawableReconfigured(drawable);
            }
            final long imageId2 = VitoUtils.generateIdentifier();
            ((KFrescoVitoDrawable) drawable).reset();
            ((KFrescoVitoDrawable) drawable).setForceReloadIfImageAlreadySet(forceReload);
            ((KFrescoVitoDrawable) drawable).setRetriggerListenersIfImageAlreadySet(retriggerListeners);
            ((KFrescoVitoDrawable) drawable).setImageRequest(imageRequest);
            ((KFrescoVitoDrawable) drawable).setCallerContext(callerContext);
            ((KFrescoVitoDrawable) drawable).setImageListener(listener);
            ((KFrescoVitoDrawable) drawable).getListenerManager().setVitoImageRequestListener(this.globalImageRequestListener);
            ((KFrescoVitoDrawable) drawable).getListenerManager().setLocalVitoImageRequestListener(vitoImageRequestListener);
            ImagePerfDataNotifier localPerfStateListener2 = perfDataListener != null ? new ImagePerfDataNotifier(perfDataListener) : null;
            ((KFrescoVitoDrawable) drawable).getListenerManager().setLocalImagePerfStateListener(localPerfStateListener2);
            ((KFrescoVitoDrawable) drawable).set_imageId(imageId2);
            ((KFrescoVitoDrawable) drawable).setViewportDimensions(viewportDimensions);
            final boolean useOfferBackBitmap2 = this.config.useOfferBackOnRelease();
            final boolean useOfferBackNonBitmap2 = this.config.useOfferBackOnReleaseForNonBitmapImage();
            if (useOfferBackBitmap2 || useOfferBackNonBitmap2) {
                ((KFrescoVitoDrawable) drawable).setOfferBackOnRelease(new Function0() { // from class: com.facebook.fresco.vito.core.impl.KFrescoController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KFrescoController.fetch$lambda$10$lambda$7(drawable, useOfferBackBitmap2, useOfferBackNonBitmap2, this);
                    }
                });
            }
            ImageOptions options2 = imageRequest.imageOptions;
            ((KFrescoVitoDrawable) drawable).getListenerManager().onSubmit(imageId2, imageRequest, callerContext, ExtrasUtilsKt.obtainExtras$default((KFrescoVitoDrawable) drawable, null, null, null, 7, null));
            ((KFrescoVitoDrawable) drawable).getImagePerfListener().onImageFetch(drawable);
            ActualImageHandlerKt.setOverlay(((KFrescoVitoDrawable) drawable).getOverlayImageLayer(), imageRequest.resources, options2);
            BackgroundLayerHandlerKt.setupBackgroundLayer((KFrescoVitoDrawable) drawable, imageRequest.resources, options2);
            ImageSource source2 = imageRequest.imageSource;
            if (source2 instanceof BitmapImageSource) {
                CloseableStaticBitmap closeableBitmap = CloseableStaticBitmap.of(((BitmapImageSource) source2).getBitmap(), (ResourceReleaser<Bitmap>) new ResourceReleaser() { // from class: com.facebook.fresco.vito.core.impl.KFrescoController$$ExternalSyntheticLambda1
                    @Override // com.facebook.common.references.ResourceReleaser
                    public final void release(Object obj2) {
                        KFrescoController.fetch$lambda$10$lambda$8((Bitmap) obj2);
                    }
                }, ImmutableQualityInfo.FULL_QUALITY, 0);
                CloseableReference bitmapRef = CloseableReference.of(closeableBitmap);
                return setActualImage$default(this, (KFrescoVitoDrawable) drawable, imageRequest, bitmapRef, false, 4, null);
            }
            if (source2 instanceof ColorImageSource) {
                setDrawableAsActualImage((KFrescoVitoDrawable) drawable, new ColorDrawable(((ColorImageSource) source2).getColor()), imageRequest, imageId2);
                return true;
            }
            if (source2 instanceof DrawableImageSource) {
                setDrawableAsActualImage((KFrescoVitoDrawable) drawable, ((DrawableImageSource) source2).getDrawable(), imageRequest, imageId2);
                return true;
            }
            if (source2 instanceof DrawableResImageSource) {
                Drawable resourceDrawable = ((DrawableResImageSource) source2).createDrawable(imageRequest.resources);
                setDrawableAsActualImage((KFrescoVitoDrawable) drawable, resourceDrawable, imageRequest, imageId2);
                return true;
            }
            CloseableReference<CloseableImage> cachedImage2 = this.vitoImagePipeline.getCachedImage(imageRequest);
            if (this.config.useIntermediateImagesAsPlaceholder()) {
                if ((cachedImage2 == null || (closeableImage2 = cachedImage2.get()) == null || (qualityInfo2 = closeableImage2.getQualityInfo()) == null || !qualityInfo2.isOfFullQuality()) ? false : true) {
                    isIntermediateImage2 = false;
                } else {
                    isIntermediateImage2 = true;
                }
            } else {
                isIntermediateImage2 = false;
            }
            boolean hasImage2 = setActualImage((KFrescoVitoDrawable) drawable, imageRequest, cachedImage2, isIntermediateImage2);
            if (hasImage2 && !isIntermediateImage2) {
                return true;
            }
            if (!hasImage2) {
                ActualImageHandlerKt.setPlaceholder(((KFrescoVitoDrawable) drawable).getPlaceholderLayer(), imageRequest.resources, options2);
                ((KFrescoVitoDrawable) drawable).getListenerManager().onPlaceholderSet(imageId2, imageRequest, ImageLayerDataModelExtensionsKt.maybeGetDrawable(((KFrescoVitoDrawable) drawable).getPlaceholderLayer().getDataModel()));
                ProgressLayerHandlerKt.setupProgressLayer((KFrescoVitoDrawable) drawable, imageRequest.resources, options2);
            }
            this.lightweightBackgroundThreadExecutor.execute(new Runnable() { // from class: com.facebook.fresco.vito.core.impl.KFrescoController$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    KFrescoController.fetch$lambda$10$lambda$9(imageId2, drawable, this, imageRequest, callerContext);
                }
            });
            ((KFrescoVitoDrawable) drawable).setFetchSubmitted(true);
            ((KFrescoVitoDrawable) drawable).invalidateSelf();
            DebugOverlayHandler debugOverlayHandler2 = this.debugOverlayHandler;
            if (debugOverlayHandler2 == null) {
                return false;
            }
            debugOverlayHandler2.update((KFrescoVitoDrawable) drawable);
            return false;
        }
        FrescoSystrace.beginSection("KFrescoController#fetch");
        try {
            if (drawable instanceof KFrescoVitoDrawable) {
                if (this.config.enableRetriggerListenersIfImageAlreadySet()) {
                    ((KFrescoVitoDrawable) drawable).setRetriggerListenersIfImageAlreadySet(true);
                }
                boolean forceReload2 = ((KFrescoVitoDrawable) drawable).getForceReloadIfImageAlreadySet();
                boolean retriggerListeners2 = ((KFrescoVitoDrawable) drawable).getRetriggerListenersIfImageAlreadySet();
                try {
                    if (forceReload2) {
                        kFrescoController = this;
                        if (((KFrescoVitoDrawable) drawable).getFetchSubmitted()) {
                            ((KFrescoVitoDrawable) drawable).getImagePerfListener().onDrawableReconfigured(drawable);
                        }
                        imageId = VitoUtils.generateIdentifier();
                        ((KFrescoVitoDrawable) drawable).reset();
                        ((KFrescoVitoDrawable) drawable).setForceReloadIfImageAlreadySet(forceReload2);
                        ((KFrescoVitoDrawable) drawable).setRetriggerListenersIfImageAlreadySet(retriggerListeners2);
                        ((KFrescoVitoDrawable) drawable).setImageRequest(imageRequest);
                        ((KFrescoVitoDrawable) drawable).setCallerContext(callerContext);
                        ((KFrescoVitoDrawable) drawable).setImageListener(listener);
                        ((KFrescoVitoDrawable) drawable).getListenerManager().setVitoImageRequestListener(kFrescoController.globalImageRequestListener);
                        ((KFrescoVitoDrawable) drawable).getListenerManager().setLocalVitoImageRequestListener(vitoImageRequestListener);
                        if (perfDataListener != null) {
                            localPerfStateListener = new ImagePerfDataNotifier(perfDataListener);
                        } else {
                            localPerfStateListener = null;
                        }
                        ((KFrescoVitoDrawable) drawable).getListenerManager().setLocalImagePerfStateListener(localPerfStateListener);
                        ((KFrescoVitoDrawable) drawable).set_imageId(imageId);
                        ((KFrescoVitoDrawable) drawable).setViewportDimensions(viewportDimensions);
                        useOfferBackBitmap = kFrescoController.config.useOfferBackOnRelease();
                        useOfferBackNonBitmap = kFrescoController.config.useOfferBackOnReleaseForNonBitmapImage();
                        if (useOfferBackBitmap) {
                            ((KFrescoVitoDrawable) drawable).setOfferBackOnRelease(new Function0() { // from class: com.facebook.fresco.vito.core.impl.KFrescoController$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return KFrescoController.fetch$lambda$10$lambda$7(drawable, useOfferBackBitmap, useOfferBackNonBitmap, kFrescoController);
                                }
                            });
                        } else {
                            ((KFrescoVitoDrawable) drawable).setOfferBackOnRelease(new Function0() { // from class: com.facebook.fresco.vito.core.impl.KFrescoController$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return KFrescoController.fetch$lambda$10$lambda$7(drawable, useOfferBackBitmap, useOfferBackNonBitmap, kFrescoController);
                                }
                            });
                        }
                        options = imageRequest.imageOptions;
                        ((KFrescoVitoDrawable) drawable).getListenerManager().onSubmit(imageId, imageRequest, callerContext, ExtrasUtilsKt.obtainExtras$default((KFrescoVitoDrawable) drawable, null, null, null, 7, null));
                        ((KFrescoVitoDrawable) drawable).getImagePerfListener().onImageFetch(drawable);
                        ActualImageHandlerKt.setOverlay(((KFrescoVitoDrawable) drawable).getOverlayImageLayer(), imageRequest.resources, options);
                        BackgroundLayerHandlerKt.setupBackgroundLayer((KFrescoVitoDrawable) drawable, imageRequest.resources, options);
                        source = imageRequest.imageSource;
                        if (source instanceof BitmapImageSource) {
                            CloseableStaticBitmap closeableBitmap2 = CloseableStaticBitmap.of(((BitmapImageSource) source).getBitmap(), (ResourceReleaser<Bitmap>) new ResourceReleaser() { // from class: com.facebook.fresco.vito.core.impl.KFrescoController$$ExternalSyntheticLambda1
                                @Override // com.facebook.common.references.ResourceReleaser
                                public final void release(Object obj2) {
                                    KFrescoController.fetch$lambda$10$lambda$8((Bitmap) obj2);
                                }
                            }, ImmutableQualityInfo.FULL_QUALITY, 0);
                            CloseableReference bitmapRef2 = CloseableReference.of(closeableBitmap2);
                            boolean actualImage$default = setActualImage$default(this, (KFrescoVitoDrawable) drawable, imageRequest, bitmapRef2, false, 4, null);
                            FrescoSystrace.endSection();
                            return actualImage$default;
                        }
                        if (source instanceof ColorImageSource) {
                            setDrawableAsActualImage((KFrescoVitoDrawable) drawable, new ColorDrawable(((ColorImageSource) source).getColor()), imageRequest, imageId);
                            FrescoSystrace.endSection();
                            return 1;
                        }
                        if (source instanceof DrawableImageSource) {
                            setDrawableAsActualImage((KFrescoVitoDrawable) drawable, ((DrawableImageSource) source).getDrawable(), imageRequest, imageId);
                            FrescoSystrace.endSection();
                            return 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0560: RETURN (r8v1 boolean) in method: com.facebook.fresco.vito.core.impl.KFrescoController.fetch(com.facebook.fresco.vito.core.FrescoDrawableInterface, com.facebook.fresco.vito.core.VitoImageRequest, java.lang.Object, com.facebook.common.callercontext.ContextChain, com.facebook.fresco.vito.listener.ImageListener, com.facebook.fresco.ui.common.ImagePerfDataListener, com.facebook.fresco.ui.common.OnFadeListener, android.graphics.Rect, com.facebook.fresco.vito.core.VitoImageRequestListener):boolean, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v1 boolean
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 1603
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.facebook.fresco.vito.core.impl.KFrescoController.fetch(com.facebook.fresco.vito.core.FrescoDrawableInterface, com.facebook.fresco.vito.core.VitoImageRequest, java.lang.Object, com.facebook.common.callercontext.ContextChain, com.facebook.fresco.vito.listener.ImageListener, com.facebook.fresco.ui.common.ImagePerfDataListener, com.facebook.fresco.ui.common.OnFadeListener, android.graphics.Rect, com.facebook.fresco.vito.core.VitoImageRequestListener):boolean");
                        }

                        static final Unit fetch$lambda$10$lambda$7(FrescoDrawableInterface $d, boolean $useOfferBackBitmap, boolean $useOfferBackNonBitmap, KFrescoController this$0) {
                            VitoImageRequest req = ((KFrescoVitoDrawable) $d).getImageRequest();
                            Closeable closeable = ((KFrescoVitoDrawable) $d).getCloseable();
                            CloseableReference<CloseableImage> closeableReference = closeable instanceof CloseableReference ? (CloseableReference) closeable : null;
                            boolean z = false;
                            if (closeableReference != null && closeableReference.isValid()) {
                                z = true;
                            }
                            Object image = z ? closeableReference.get() : null;
                            if (req != null && (image instanceof CloseableImage)) {
                                boolean shouldOfferBack = image instanceof CloseableBitmap ? $useOfferBackBitmap : $useOfferBackNonBitmap;
                                if (shouldOfferBack) {
                                    VitoImagePipeline vitoImagePipeline = this$0.vitoImagePipeline;
                                    Intrinsics.checkNotNull(closeableReference, "null cannot be cast to non-null type com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>");
                                    vitoImagePipeline.returnImageToCache(req, closeableReference);
                                }
                            }
                            return Unit.INSTANCE;
                        }

                        static final void fetch$lambda$10$lambda$8(Bitmap it) {
                        }

                        static final void fetch$lambda$10$lambda$9(long $imageId, FrescoDrawableInterface $drawable, KFrescoController this$0, VitoImageRequest $imageRequest, Object $callerContext) {
                            if ($imageId != ((KFrescoVitoDrawable) $drawable).get_imageId()) {
                                return;
                            }
                            DataSource<? extends Object> dataSourceFetchDecodedImage$default = VitoImagePipeline.fetchDecodedImage$default(this$0.vitoImagePipeline, $imageRequest, $callerContext, null, $imageId, null, 16, null);
                            dataSourceFetchDecodedImage$default.subscribe(new ImageFetchSubscriber($imageId, (KFrescoVitoDrawable) $drawable, this$0.imageToDataModelMapper, this$0.debugOverlayHandler, this$0.uiThreadExecutor), this$0.config.handleImageResultInBackground() ? this$0.lightweightBackgroundThreadExecutor : this$0.uiThreadExecutor);
                            ((KFrescoVitoDrawable) $drawable).setDataSource(dataSourceFetchDecodedImage$default);
                        }

                        private final void setDrawableAsActualImage(KFrescoVitoDrawable drawable, Drawable actualImageDrawable, VitoImageRequest imageRequest, long imageId) {
                            ControllerListener2.Extras extras = ExtrasUtilsKt.obtainExtras$default(drawable, null, null, null, 7, null);
                            ActualImageHandlerKt.setActualImageDrawable(drawable.getActualImageLayer(), imageRequest.imageOptions, actualImageDrawable);
                            CombinedImageListener listenerManager = drawable.getListenerManager();
                            int intrinsicWidth = actualImageDrawable.getIntrinsicWidth();
                            int intrinsicHeight = actualImageDrawable.getIntrinsicHeight();
                            QualityInfo qualityInfo = ImmutableQualityInfo.FULL_QUALITY;
                            Map<String, ? extends Object> mapEmptyMap = extras.imageExtras;
                            if (mapEmptyMap == null) {
                                mapEmptyMap = MapsKt.emptyMap();
                            }
                            listenerManager.onFinalImageSet(imageId, imageRequest, 7, new ImageInfoImpl(intrinsicWidth, intrinsicHeight, 0, qualityInfo, mapEmptyMap), extras, drawable.getActualImageDrawable());
                            DebugOverlayHandler debugOverlayHandler = this.debugOverlayHandler;
                            if (debugOverlayHandler != null) {
                                debugOverlayHandler.update(drawable);
                            }
                        }

                        @Override // com.facebook.fresco.vito.core.FrescoController2
                        public void releaseDelayed(FrescoDrawableInterface drawable) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
                            if (!FrescoSystrace.isTracing()) {
                                KFrescoVitoDrawable vitoDrawable = asVitoDrawableOrNull(drawable);
                                if (vitoDrawable == null) {
                                    return;
                                }
                                ImageReleaseScheduler.INSTANCE.releaseDelayed(vitoDrawable, this.config.releaseDelayMs());
                                return;
                            }
                            FrescoSystrace.beginSection("KFrescoController#releaseDelayed");
                            try {
                                KFrescoVitoDrawable vitoDrawable2 = asVitoDrawableOrNull(drawable);
                                if (vitoDrawable2 == null) {
                                    return;
                                }
                                ImageReleaseScheduler.INSTANCE.releaseDelayed(vitoDrawable2, this.config.releaseDelayMs());
                                Unit unit = Unit.INSTANCE;
                            } finally {
                                FrescoSystrace.endSection();
                            }
                        }

                        @Override // com.facebook.fresco.vito.core.FrescoController2
                        public void releaseNextFrame(FrescoDrawableInterface drawable) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
                            if (!FrescoSystrace.isTracing()) {
                                KFrescoVitoDrawable vitoDrawable = asVitoDrawableOrNull(drawable);
                                if (vitoDrawable == null) {
                                    return;
                                }
                                ImageReleaseScheduler.INSTANCE.releaseNextFrame(vitoDrawable);
                                return;
                            }
                            FrescoSystrace.beginSection("KFrescoController#release");
                            try {
                                KFrescoVitoDrawable vitoDrawable2 = asVitoDrawableOrNull(drawable);
                                if (vitoDrawable2 == null) {
                                    return;
                                }
                                ImageReleaseScheduler.INSTANCE.releaseNextFrame(vitoDrawable2);
                                Unit unit = Unit.INSTANCE;
                            } finally {
                                FrescoSystrace.endSection();
                            }
                        }

                        @Override // com.facebook.fresco.vito.core.FrescoController2
                        public void releaseImmediately(FrescoDrawableInterface drawable) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
                            if (!FrescoSystrace.isTracing()) {
                                KFrescoVitoDrawable vitoDrawable = asVitoDrawableOrNull(drawable);
                                if (vitoDrawable == null) {
                                    return;
                                }
                                ImageReleaseScheduler.INSTANCE.releaseImmediately(vitoDrawable);
                                return;
                            }
                            FrescoSystrace.beginSection("KFrescoController#releaseImmediately");
                            try {
                                KFrescoVitoDrawable vitoDrawable2 = asVitoDrawableOrNull(drawable);
                                if (vitoDrawable2 == null) {
                                    return;
                                }
                                ImageReleaseScheduler.INSTANCE.releaseImmediately(vitoDrawable2);
                                Unit unit = Unit.INSTANCE;
                            } finally {
                                FrescoSystrace.endSection();
                            }
                        }

                        private final KFrescoVitoDrawable asVitoDrawableOrNull(FrescoDrawableInterface $this$asVitoDrawableOrNull) {
                            if (!($this$asVitoDrawableOrNull instanceof KFrescoVitoDrawable)) {
                                FLog.e(TAG, "Drawable not supported " + $this$asVitoDrawableOrNull);
                                return null;
                            }
                            return (KFrescoVitoDrawable) $this$asVitoDrawableOrNull;
                        }

                        static /* synthetic */ boolean setActualImage$default(KFrescoController kFrescoController, KFrescoVitoDrawable kFrescoVitoDrawable, VitoImageRequest vitoImageRequest, CloseableReference closeableReference, boolean z, int i, Object obj) {
                            if ((i & 4) != 0) {
                                z = false;
                            }
                            return kFrescoController.setActualImage(kFrescoVitoDrawable, vitoImageRequest, closeableReference, z);
                        }

                        private final boolean setActualImage(KFrescoVitoDrawable $this$setActualImage, VitoImageRequest imageRequest, CloseableReference<CloseableImage> closeableReference, boolean isIntermediateImage) throws Throwable {
                            CloseableImage image;
                            CloseableReference<CloseableImage> closeableReference2;
                            CloseableImage image2;
                            KFrescoVitoDrawable kFrescoVitoDrawable;
                            FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
                            if (FrescoSystrace.isTracing()) {
                                FrescoSystrace.beginSection("KFrescoController#setActualImage");
                                try {
                                    try {
                                        if (CloseableReference.isValid(closeableReference) && closeableReference != null && (image = closeableReference.get()) != null) {
                                            $this$setActualImage.setFetchSubmitted(true);
                                            $this$setActualImage.setCloseable(closeableReference.mo152clone());
                                            ActualImageHandlerKt.setActualImage($this$setActualImage.getActualImageLayer(), imageRequest.resources, imageRequest.imageOptions, image, this.imageToDataModelMapper);
                                            $this$setActualImage.invalidateSelf();
                                            ImageInfo imageInfo = image.getImageInfo();
                                            $this$setActualImage.getListenerManager().onImageSet(closeableReference, $this$setActualImage.getViewportDimensions());
                                            if (isIntermediateImage) {
                                                $this$setActualImage.getListenerManager().onIntermediateImageSet($this$setActualImage.get_imageId(), imageRequest, imageInfo);
                                            } else {
                                                try {
                                                    $this$setActualImage.getListenerManager().onFinalImageSet($this$setActualImage.get_imageId(), imageRequest, 6, imageInfo, ExtrasUtilsKt.obtainExtras$default($this$setActualImage, null, closeableReference, null, 5, null), $this$setActualImage.getActualImageDrawable());
                                                } catch (Throwable th) {
                                                    th = th;
                                                    CloseableReference.closeSafely(closeableReference);
                                                    throw th;
                                                }
                                            }
                                            DebugOverlayHandler debugOverlayHandler = this.debugOverlayHandler;
                                            if (debugOverlayHandler != null) {
                                                debugOverlayHandler.update($this$setActualImage);
                                            }
                                            CloseableReference.closeSafely(closeableReference);
                                            FrescoSystrace.endSection();
                                            return true;
                                        }
                                        CloseableReference.closeSafely(closeableReference);
                                        FrescoSystrace.endSection();
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (Throwable th3) {
                                    FrescoSystrace.endSection();
                                    throw th3;
                                }
                            } else {
                                try {
                                    if (!CloseableReference.isValid(closeableReference)) {
                                        CloseableReference.closeSafely(closeableReference);
                                        return false;
                                    }
                                    if (closeableReference == null || (image2 = closeableReference.get()) == null) {
                                        CloseableReference.closeSafely(closeableReference);
                                        return false;
                                    }
                                    $this$setActualImage.setFetchSubmitted(true);
                                    $this$setActualImage.setCloseable(closeableReference.mo152clone());
                                    ActualImageHandlerKt.setActualImage($this$setActualImage.getActualImageLayer(), imageRequest.resources, imageRequest.imageOptions, image2, this.imageToDataModelMapper);
                                    $this$setActualImage.invalidateSelf();
                                    ImageInfo imageInfo2 = image2.getImageInfo();
                                    $this$setActualImage.getListenerManager().onImageSet(closeableReference, $this$setActualImage.getViewportDimensions());
                                    if (isIntermediateImage) {
                                        $this$setActualImage.getListenerManager().onIntermediateImageSet($this$setActualImage.get_imageId(), imageRequest, imageInfo2);
                                        kFrescoVitoDrawable = $this$setActualImage;
                                        closeableReference2 = closeableReference;
                                    } else {
                                        try {
                                            kFrescoVitoDrawable = $this$setActualImage;
                                            closeableReference2 = closeableReference;
                                            try {
                                                $this$setActualImage.getListenerManager().onFinalImageSet($this$setActualImage.get_imageId(), imageRequest, 6, imageInfo2, ExtrasUtilsKt.obtainExtras$default($this$setActualImage, null, closeableReference, null, 5, null), $this$setActualImage.getActualImageDrawable());
                                            } catch (Throwable th4) {
                                                th = th4;
                                                CloseableReference.closeSafely(closeableReference2);
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            closeableReference2 = closeableReference;
                                        }
                                    }
                                    try {
                                        DebugOverlayHandler debugOverlayHandler2 = this.debugOverlayHandler;
                                        if (debugOverlayHandler2 != null) {
                                            debugOverlayHandler2.update(kFrescoVitoDrawable);
                                        }
                                        CloseableReference.closeSafely(closeableReference2);
                                        return 1;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        CloseableReference.closeSafely(closeableReference2);
                                        throw th;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    closeableReference2 = closeableReference;
                                }
                            }
                        }

                        private final boolean isAlreadyLoadingImage(VitoImageRequest imageRequest, KFrescoVitoDrawable drawable) {
                            boolean zAreEqual;
                            FrescoSystrace frescoSystrace = FrescoSystrace.INSTANCE;
                            if (!FrescoSystrace.isTracing()) {
                                if (this.config.useSmartPropertyDiffing()) {
                                    return imageRequest.equalsIfHasImage(drawable.getImageRequest(), drawable.hasImage());
                                }
                                return Intrinsics.areEqual(imageRequest, drawable.getImageRequest());
                            }
                            FrescoSystrace.beginSection("KFrescoController#isAlreadyLoadingImage");
                            try {
                                if (this.config.useSmartPropertyDiffing()) {
                                    zAreEqual = imageRequest.equalsIfHasImage(drawable.getImageRequest(), drawable.hasImage());
                                } else {
                                    zAreEqual = Intrinsics.areEqual(imageRequest, drawable.getImageRequest());
                                }
                                return zAreEqual;
                            } finally {
                                FrescoSystrace.endSection();
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private final ImageDataModel createDrawableModel(Drawable drawable, ImageOptions options) {
                            if (drawable instanceof Animatable) {
                                return new AnimatedDrawableImageDataModel(drawable, (Animatable) drawable, options.get_autoPlay());
                            }
                            return new DrawableImageDataModel(drawable, Intrinsics.areEqual(options.getActualImageScaleType(), ScalingUtils.ScaleType.DISABLED));
                        }
                    }
