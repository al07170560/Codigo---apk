package com.facebook.react.views.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.controller.ForwardingControllerListener;
import com.facebook.drawee.drawable.AutoRotateDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.fresco.ImageCacheControl;
import com.facebook.react.modules.fresco.ReactNetworkImageRequest;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.util.RNLog;
import com.facebook.react.views.imagehelper.ImageSource;
import com.facebook.react.views.imagehelper.MultiSourceHelper;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactImageView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 p2\u00020\u0001:\u0002opB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u00101\u001a\u0002022\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u001fJ\u000e\u00105\u001a\u0002022\u0006\u00106\u001a\u00020.J\u0010\u00107\u001a\u0002022\u0006\u00108\u001a\u00020\u0019H\u0016J\u000e\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020\u0019J\u000e\u0010;\u001a\u0002022\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010<\u001a\u0002022\u0006\u0010=\u001a\u00020.J\u000e\u0010>\u001a\u0002022\u0006\u0010?\u001a\u00020.J\u0016\u0010>\u001a\u0002022\u0006\u0010?\u001a\u00020.2\u0006\u0010@\u001a\u00020\u0019J\u000e\u0010A\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010B\u001a\u0002022\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010C\u001a\u0002022\u0006\u0010/\u001a\u000200J\u000e\u0010D\u001a\u0002022\u0006\u0010E\u001a\u00020.J\u0010\u0010F\u001a\u0002022\b\u0010\f\u001a\u0004\u0018\u00010GJ\u0012\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010KH\u0002J\u0010\u0010L\u001a\u00020M2\u0006\u0010J\u001a\u00020IH\u0002J\u0010\u0010N\u001a\u0002022\b\u0010O\u001a\u0004\u0018\u00010KJ\u0010\u0010P\u001a\u0002022\b\u0010O\u001a\u0004\u0018\u00010KJ\u000e\u0010Q\u001a\u0002022\u0006\u0010R\u001a\u00020\u001fJ\u000e\u0010S\u001a\u0002022\u0006\u0010T\u001a\u00020\u0019J\u0010\u0010U\u001a\u0002022\b\u0010+\u001a\u0004\u0018\u00010,J\b\u0010V\u001a\u00020\u001fH\u0016J\u0010\u0010W\u001a\u0002022\u0006\u0010X\u001a\u00020YH\u0016J\u0006\u0010Z\u001a\u000202J\u0010\u0010[\u001a\u0002022\u0006\u0010\\\u001a\u00020\u001fH\u0002J\u0018\u0010]\u001a\u0002022\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010(H\u0007J(\u0010_\u001a\u0002022\u0006\u0010`\u001a\u00020\u00192\u0006\u0010a\u001a\u00020\u00192\u0006\u0010b\u001a\u00020\u00192\u0006\u0010c\u001a\u00020\u0019H\u0014J\b\u0010d\u001a\u00020\u001fH\u0002J\b\u0010g\u001a\u000202H\u0002J\u0010\u0010h\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0012\u0010m\u001a\u0002022\b\u0010n\u001a\u0004\u0018\u00010KH\u0002R\u001e\u0010\u0004\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0018\u00010!R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010e\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0016\u0010i\u001a\u0004\u0018\u00010j8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006q"}, d2 = {"Lcom/facebook/react/views/image/ReactImageView;", "Lcom/facebook/drawee/view/GenericDraweeView;", "context", "Landroid/content/Context;", "draweeControllerBuilder", "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;", "globalImageLoadListener", "Lcom/facebook/react/views/image/GlobalImageLoadListener;", "callerContext", "", "<init>", "(Landroid/content/Context;Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;Lcom/facebook/react/views/image/GlobalImageLoadListener;Ljava/lang/Object;)V", "sources", "", "Lcom/facebook/react/views/imagehelper/ImageSource;", "imageSource", "getImageSource$ReactAndroid", "()Lcom/facebook/react/views/imagehelper/ImageSource;", "setImageSource$ReactAndroid", "(Lcom/facebook/react/views/imagehelper/ImageSource;)V", "cachedImageSource", "defaultImageDrawable", "Landroid/graphics/drawable/Drawable;", "loadingImageDrawable", "overlayColor", "", "scaleType", "Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;", "tileMode", "Landroid/graphics/Shader$TileMode;", "isDirty", "", "tilePostprocessor", "Lcom/facebook/react/views/image/ReactImageView$TilePostprocessor;", "iterativeBoxBlurPostProcessor", "Lcom/facebook/imagepipeline/postprocessors/IterativeBoxBlurPostProcessor;", "downloadListener", "Lcom/facebook/react/views/image/ReactImageDownloadListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "controllerForTesting", "Lcom/facebook/drawee/controller/ControllerListener;", "fadeDurationMs", "progressiveRenderingEnabled", "headers", "Lcom/facebook/react/bridge/ReadableMap;", "resizeMultiplier", "", ViewProps.RESIZE_METHOD, "Lcom/facebook/react/views/image/ImageResizeMethod;", "updateCallerContext", "", "setShouldNotifyLoadEvents", "shouldNotify", "setBlurRadius", "blurRadius", "setBackgroundColor", ViewProps.BACKGROUND_COLOR, "setBorderColor", ViewProps.BORDER_COLOR, "setOverlayColor", "setBorderWidth", ViewProps.BORDER_WIDTH, "setBorderRadius", ViewProps.BORDER_RADIUS, ViewProps.POSITION, "setScaleType", "setTileMode", "setResizeMethod", "setResizeMultiplier", "multiplier", "setSource", "Lcom/facebook/react/bridge/ReadableArray;", "computeCacheControl", "Lcom/facebook/react/modules/fresco/ImageCacheControl;", "cacheControl", "", "computeRequestLevel", "Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;", "setDefaultSource", "name", "setLoadingIndicatorSource", "setProgressiveRenderingEnabled", ViewProps.ENABLED, "setFadeDuration", "durationMs", "setHeaders", "hasOverlappingRendering", "onDraw", "canvas", "Landroid/graphics/Canvas;", "maybeUpdateView", "maybeUpdateViewFromRequest", "doResize", "setControllerListener", "controllerListener", "onSizeChanged", "w", "h", "oldw", "oldh", "hasMultipleSources", "isTiled", "()Z", "setSourceImage", "shouldResize", "resizeOptions", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "getResizeOptions", "()Lcom/facebook/imagepipeline/common/ResizeOptions;", "warnImageSource", "uri", "TilePostprocessor", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactImageView extends GenericDraweeView {
    public static final int REMOTE_IMAGE_FADE_DURATION_MS = 300;
    private ImageSource cachedImageSource;
    private Object callerContext;
    private ControllerListener<ImageInfo> controllerForTesting;
    private Drawable defaultImageDrawable;
    private ReactImageDownloadListener<ImageInfo> downloadListener;
    private final AbstractDraweeControllerBuilder<?, ?, ?, ?> draweeControllerBuilder;
    private int fadeDurationMs;
    private final GlobalImageLoadListener globalImageLoadListener;
    private ReadableMap headers;
    private ImageSource imageSource;
    private boolean isDirty;
    private IterativeBoxBlurPostProcessor iterativeBoxBlurPostProcessor;
    private Drawable loadingImageDrawable;
    private int overlayColor;
    private boolean progressiveRenderingEnabled;
    private ImageResizeMethod resizeMethod;
    private float resizeMultiplier;
    private ScalingUtils.ScaleType scaleType;
    private final List<ImageSource> sources;
    private Shader.TileMode tileMode;
    private TilePostprocessor tilePostprocessor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Matrix tileMatrix = new Matrix();

    /* JADX INFO: compiled from: ReactImageView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ImageCacheControl.values().length];
            try {
                iArr[ImageCacheControl.ONLY_IF_CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ImageResizeMethod.values().length];
            try {
                iArr2[ImageResizeMethod.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr2[ImageResizeMethod.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactImageView(Context context, AbstractDraweeControllerBuilder<?, ?, ?, ?> draweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object callerContext) {
        super(context, INSTANCE.buildHierarchy(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draweeControllerBuilder, "draweeControllerBuilder");
        this.draweeControllerBuilder = draweeControllerBuilder;
        this.globalImageLoadListener = globalImageLoadListener;
        this.callerContext = callerContext;
        this.sources = new ArrayList();
        this.scaleType = ImageResizeMode.defaultValue();
        this.tileMode = ImageResizeMode.defaultTileMode();
        this.fadeDurationMs = -1;
        this.resizeMultiplier = 1.0f;
        this.resizeMethod = ImageResizeMethod.AUTO;
        setLegacyVisibilityHandlingEnabled(true);
    }

    /* JADX INFO: renamed from: getImageSource$ReactAndroid, reason: from getter */
    public final ImageSource getImageSource() {
        return this.imageSource;
    }

    public final void setImageSource$ReactAndroid(ImageSource imageSource) {
        this.imageSource = imageSource;
    }

    public final void updateCallerContext(Object callerContext) {
        if (!Intrinsics.areEqual(this.callerContext, callerContext)) {
            this.callerContext = callerContext;
            this.isDirty = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean shouldNotify) {
        if (shouldNotify == (this.downloadListener != null)) {
            return;
        }
        if (!shouldNotify) {
            this.downloadListener = null;
        } else {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            final EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher((ReactContext) context);
            this.downloadListener = new ReactImageDownloadListener<ImageInfo>() { // from class: com.facebook.react.views.image.ReactImageView.setShouldNotifyLoadEvents.1
                @Override // com.facebook.react.views.image.ReactImageDownloadListener
                public void onProgressChange(int loaded, int total) {
                    if (eventDispatcher != null && this.getImageSource() != null) {
                        EventDispatcher eventDispatcher2 = eventDispatcher;
                        ImageLoadEvent.Companion companion = ImageLoadEvent.INSTANCE;
                        int surfaceId = UIManagerHelper.getSurfaceId(this);
                        int id = this.getId();
                        ImageSource imageSource = this.getImageSource();
                        eventDispatcher2.dispatchEvent(companion.createProgressEvent(surfaceId, id, imageSource != null ? imageSource.getSource() : null, loaded, total));
                    }
                }

                @Override // com.facebook.react.views.image.ReactImageDownloadListener, com.facebook.drawee.controller.ControllerListener
                public void onSubmit(String id, Object callerContext) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (eventDispatcher == null) {
                        return;
                    }
                    eventDispatcher.dispatchEvent(ImageLoadEvent.INSTANCE.createLoadStartEvent(UIManagerHelper.getSurfaceId(this), this.getId()));
                }

                @Override // com.facebook.react.views.image.ReactImageDownloadListener, com.facebook.drawee.controller.ControllerListener
                public void onFinalImageSet(String id, ImageInfo imageInfo, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (imageInfo != null && this.getImageSource() != null && eventDispatcher != null) {
                        EventDispatcher eventDispatcher2 = eventDispatcher;
                        ImageLoadEvent.Companion companion = ImageLoadEvent.INSTANCE;
                        int surfaceId = UIManagerHelper.getSurfaceId(this);
                        int id2 = this.getId();
                        ImageSource imageSource = this.getImageSource();
                        eventDispatcher2.dispatchEvent(companion.createLoadEvent(surfaceId, id2, imageSource != null ? imageSource.getSource() : null, imageInfo.getWidth(), imageInfo.getHeight()));
                        eventDispatcher.dispatchEvent(ImageLoadEvent.INSTANCE.createLoadEndEvent(UIManagerHelper.getSurfaceId(this), this.getId()));
                    }
                }

                @Override // com.facebook.react.views.image.ReactImageDownloadListener, com.facebook.drawee.controller.ControllerListener
                public void onFailure(String id, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    if (eventDispatcher == null) {
                        return;
                    }
                    eventDispatcher.dispatchEvent(ImageLoadEvent.INSTANCE.createErrorEvent(UIManagerHelper.getSurfaceId(this), this.getId(), throwable));
                }
            };
        }
        this.isDirty = true;
    }

    public final void setBlurRadius(float blurRadius) {
        IterativeBoxBlurPostProcessor iterativeBoxBlurPostProcessor;
        int pixelBlurRadius = ((int) PixelUtil.INSTANCE.dpToPx(blurRadius)) / 2;
        if (pixelBlurRadius == 0) {
            iterativeBoxBlurPostProcessor = null;
        } else {
            iterativeBoxBlurPostProcessor = new IterativeBoxBlurPostProcessor(2, pixelBlurRadius);
        }
        this.iterativeBoxBlurPostProcessor = iterativeBoxBlurPostProcessor;
        this.isDirty = true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int backgroundColor) {
        BackgroundStyleApplicator.setBackgroundColor(this, Integer.valueOf(backgroundColor));
    }

    public final void setBorderColor(int borderColor) {
        BackgroundStyleApplicator.setBorderColor(this, LogicalEdge.ALL, Integer.valueOf(borderColor));
    }

    public final void setOverlayColor(int overlayColor) {
        if (this.overlayColor != overlayColor) {
            this.overlayColor = overlayColor;
            this.isDirty = true;
        }
    }

    public final void setBorderWidth(float borderWidth) {
        BackgroundStyleApplicator.setBorderWidth(this, LogicalEdge.ALL, Float.valueOf(borderWidth));
    }

    public final void setBorderRadius(float borderRadius) {
        LengthPercentage radius = Float.isNaN(borderRadius) ? null : new LengthPercentage(PixelUtil.INSTANCE.pxToDp(borderRadius), LengthPercentageType.POINT);
        BackgroundStyleApplicator.setBorderRadius(this, BorderRadiusProp.BORDER_RADIUS, radius);
    }

    public final void setBorderRadius(float borderRadius, int position) {
        LengthPercentage radius = Float.isNaN(borderRadius) ? null : new LengthPercentage(PixelUtil.INSTANCE.pxToDp(borderRadius), LengthPercentageType.POINT);
        BackgroundStyleApplicator.setBorderRadius(this, BorderRadiusProp.values()[position], radius);
    }

    public final void setScaleType(ScalingUtils.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (this.scaleType != scaleType) {
            this.scaleType = scaleType;
            this.isDirty = true;
        }
    }

    public final void setTileMode(Shader.TileMode tileMode) {
        Intrinsics.checkNotNullParameter(tileMode, "tileMode");
        if (this.tileMode != tileMode) {
            this.tileMode = tileMode;
            this.tilePostprocessor = isTiled() ? new TilePostprocessor() : null;
            this.isDirty = true;
        }
    }

    public final void setResizeMethod(ImageResizeMethod resizeMethod) {
        Intrinsics.checkNotNullParameter(resizeMethod, "resizeMethod");
        if (this.resizeMethod != resizeMethod) {
            this.resizeMethod = resizeMethod;
            this.isDirty = true;
        }
    }

    public final void setResizeMultiplier(float multiplier) {
        boolean isNewMultiplier = Math.abs((double) (this.resizeMultiplier - multiplier)) > 9.999999747378752E-5d;
        if (isNewMultiplier) {
            this.resizeMultiplier = multiplier;
            this.isDirty = true;
        }
    }

    public final void setSource(ReadableArray sources) {
        List tmpSources = new ArrayList();
        if (sources != null && sources.size() != 0) {
            if (sources.size() == 1) {
                ReadableMap source = sources.getMap(0);
                if (source != null) {
                    ImageCacheControl cacheControl = computeCacheControl(source.getString("cache"));
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ImageSource imageSource = new ImageSource(context, source.getString("uri"), 0.0d, 0.0d, cacheControl, 12, null);
                    if (Intrinsics.areEqual(Uri.EMPTY, imageSource.getUri())) {
                        warnImageSource(source.getString("uri"));
                        ImageSource.Companion companion = ImageSource.INSTANCE;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        imageSource = companion.getTransparentBitmapImageSource(context2);
                    }
                    tmpSources.add(imageSource);
                } else {
                    throw new IllegalStateException("Required value was null.".toString());
                }
            } else {
                int size = sources.size();
                for (int idx = 0; idx < size; idx++) {
                    ReadableMap source2 = sources.getMap(idx);
                    if (source2 != null) {
                        ImageCacheControl cacheControl2 = computeCacheControl(source2.getString("cache"));
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        ImageSource imageSource2 = new ImageSource(context3, source2.getString("uri"), source2.getDouble(ViewProps.WIDTH), source2.getDouble(ViewProps.HEIGHT), cacheControl2);
                        if (Intrinsics.areEqual(Uri.EMPTY, imageSource2.getUri())) {
                            warnImageSource(source2.getString("uri"));
                            ImageSource.Companion companion2 = ImageSource.INSTANCE;
                            Context context4 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            imageSource2 = companion2.getTransparentBitmapImageSource(context4);
                        }
                        tmpSources.add(imageSource2);
                    }
                }
            }
        } else {
            ImageSource.Companion companion3 = ImageSource.INSTANCE;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            tmpSources.add(companion3.getTransparentBitmapImageSource(context5));
        }
        if (Intrinsics.areEqual(this.sources, tmpSources)) {
            return;
        }
        this.sources.clear();
        this.sources.addAll(tmpSources);
        this.isDirty = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r2.equals(com.facebook.hermes.intl.Constants.COLLATION_DEFAULT) == false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.facebook.react.modules.fresco.ImageCacheControl computeCacheControl(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L3c
            int r0 = r2.hashCode()
            switch(r0) {
                case -1564134880: goto L2d;
                case -934641255: goto L20;
                case 706834161: goto L13;
                case 1544803905: goto La;
                default: goto L9;
            }
        L9:
            goto L39
        La:
            java.lang.String r0 = "default"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L3c
            goto L9
        L13:
            java.lang.String r0 = "only-if-cached"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1d
            goto L9
        L1d:
            com.facebook.react.modules.fresco.ImageCacheControl r0 = com.facebook.react.modules.fresco.ImageCacheControl.ONLY_IF_CACHED
            goto L3e
        L20:
            java.lang.String r0 = "reload"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2a
            goto L9
        L2a:
            com.facebook.react.modules.fresco.ImageCacheControl r0 = com.facebook.react.modules.fresco.ImageCacheControl.RELOAD
            goto L3e
        L2d:
            java.lang.String r0 = "force-cache"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L36
            goto L9
        L36:
            com.facebook.react.modules.fresco.ImageCacheControl r0 = com.facebook.react.modules.fresco.ImageCacheControl.FORCE_CACHE
            goto L3e
        L39:
            com.facebook.react.modules.fresco.ImageCacheControl r0 = com.facebook.react.modules.fresco.ImageCacheControl.DEFAULT
            goto L3e
        L3c:
            com.facebook.react.modules.fresco.ImageCacheControl r0 = com.facebook.react.modules.fresco.ImageCacheControl.DEFAULT
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageView.computeCacheControl(java.lang.String):com.facebook.react.modules.fresco.ImageCacheControl");
    }

    private final ImageRequest.RequestLevel computeRequestLevel(ImageCacheControl cacheControl) {
        return WhenMappings.$EnumSwitchMapping$0[cacheControl.ordinal()] == 1 ? ImageRequest.RequestLevel.DISK_CACHE : ImageRequest.RequestLevel.FULL_FETCH;
    }

    public final void setDefaultSource(String name) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable newDefaultDrawable = ResourceDrawableIdHelper.getResourceDrawable(context, name);
        if (!Intrinsics.areEqual(this.defaultImageDrawable, newDefaultDrawable)) {
            this.defaultImageDrawable = newDefaultDrawable;
            this.isDirty = true;
        }
    }

    public final void setLoadingIndicatorSource(String name) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawable = ResourceDrawableIdHelper.getResourceDrawable(context, name);
        AutoRotateDrawable newLoadingIndicatorSource = drawable != null ? new AutoRotateDrawable(drawable, 1000) : null;
        if (!Intrinsics.areEqual(this.loadingImageDrawable, newLoadingIndicatorSource)) {
            this.loadingImageDrawable = newLoadingIndicatorSource;
            this.isDirty = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean enabled) {
        this.progressiveRenderingEnabled = enabled;
    }

    public final void setFadeDuration(int durationMs) {
        this.fadeDurationMs = durationMs;
    }

    public final void setHeaders(ReadableMap headers) {
        this.headers = headers;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(final Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        BackgroundStyleApplicator.clipToPaddingBoxWithAntiAliasing(this, canvas, new Function0() { // from class: com.facebook.react.views.image.ReactImageView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReactImageView.onDraw$lambda$1(this.f$0, canvas);
            }
        });
    }

    static final Unit onDraw$lambda$1(ReactImageView this$0, Canvas $canvas) {
        try {
            super.onDraw($canvas);
        } catch (RuntimeException e) {
            if (this$0.downloadListener != null) {
                Context context = this$0.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher((ReactContext) context);
                if (eventDispatcher != null) {
                    eventDispatcher.dispatchEvent(ImageLoadEvent.INSTANCE.createErrorEvent(UIManagerHelper.getSurfaceId(this$0), this$0.getId(), e));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void maybeUpdateView() {
        int i;
        if (!this.isDirty) {
            return;
        }
        if (hasMultipleSources() && (getWidth() <= 0 || getHeight() <= 0)) {
            return;
        }
        setSourceImage();
        ImageSource imageSourceSafe = this.imageSource;
        if (imageSourceSafe == null) {
            return;
        }
        boolean doResize = shouldResize(imageSourceSafe);
        if (doResize && (getWidth() <= 0 || getHeight() <= 0)) {
            return;
        }
        if (isTiled() && (getWidth() <= 0 || getHeight() <= 0)) {
            return;
        }
        GenericDraweeHierarchy hierarchy = getHierarchy();
        Intrinsics.checkNotNullExpressionValue(hierarchy, "getHierarchy(...)");
        GenericDraweeHierarchy hierarchy2 = hierarchy;
        hierarchy2.setActualImageScaleType(this.scaleType);
        Drawable defaultDrawable = this.defaultImageDrawable;
        if (defaultDrawable != null) {
            hierarchy2.setPlaceholderImage(defaultDrawable, this.scaleType);
        }
        Drawable loadingDrawable = this.loadingImageDrawable;
        if (loadingDrawable != null) {
            hierarchy2.setPlaceholderImage(loadingDrawable, ScalingUtils.ScaleType.CENTER);
        }
        RoundingParams roundingParams = hierarchy2.getRoundingParams();
        if (roundingParams != null) {
            if (this.overlayColor != 0) {
                roundingParams.setOverlayColor(this.overlayColor);
            } else {
                roundingParams.setRoundingMethod(RoundingParams.RoundingMethod.BITMAP_ONLY);
            }
            hierarchy2.setRoundingParams(roundingParams);
        }
        if (this.fadeDurationMs >= 0) {
            i = this.fadeDurationMs;
        } else {
            i = imageSourceSafe.get_isResource() ? 0 : 300;
        }
        hierarchy2.setFadeDuration(i);
        maybeUpdateViewFromRequest(doResize);
        this.isDirty = false;
    }

    private final void maybeUpdateViewFromRequest(boolean doResize) {
        ImageSource imageSource = this.imageSource;
        if (imageSource == null) {
            return;
        }
        Uri uri = imageSource.getUri();
        ImageCacheControl cacheControl = imageSource.getCacheControl();
        ImageRequest.RequestLevel requestLevel = computeRequestLevel(cacheControl);
        List postprocessorList = new ArrayList();
        IterativeBoxBlurPostProcessor it = this.iterativeBoxBlurPostProcessor;
        if (it != null) {
            postprocessorList.add(it);
        }
        TilePostprocessor it2 = this.tilePostprocessor;
        if (it2 != null) {
            postprocessorList.add(it2);
        }
        Postprocessor postprocessor = MultiPostprocessor.INSTANCE.from(postprocessorList);
        ResizeOptions resizeOptions = doResize ? getResizeOptions() : null;
        if (cacheControl == ImageCacheControl.RELOAD) {
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            Intrinsics.checkNotNullExpressionValue(imagePipeline, "getImagePipeline(...)");
            imagePipeline.evictFromCache(uri);
        }
        ImageRequestBuilder imageRequestBuilder = ImageRequestBuilder.newBuilderWithSource(uri).setPostprocessor(postprocessor).setResizeOptions(resizeOptions).setAutoRotateEnabled(true).setProgressiveRenderingEnabled(this.progressiveRenderingEnabled).setLowestPermittedRequestLevel(requestLevel);
        if (this.resizeMethod == ImageResizeMethod.NONE) {
            imageRequestBuilder.setDownsampleOverride(DownsampleMode.NEVER);
        }
        ReactNetworkImageRequest.Companion companion = ReactNetworkImageRequest.INSTANCE;
        Intrinsics.checkNotNull(imageRequestBuilder);
        ImageRequest imageRequest = companion.fromBuilderWithHeaders(imageRequestBuilder, this.headers, cacheControl);
        GlobalImageLoadListener globalImageLoadListener = this.globalImageLoadListener;
        if (globalImageLoadListener != null) {
            globalImageLoadListener.onLoadAttempt(uri);
        }
        AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder = this.draweeControllerBuilder;
        Intrinsics.checkNotNull(abstractDraweeControllerBuilder, "null cannot be cast to non-null type com.facebook.drawee.controller.AbstractDraweeControllerBuilder<*, com.facebook.imagepipeline.request.ImageRequest, com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>, com.facebook.imagepipeline.image.ImageInfo>");
        abstractDraweeControllerBuilder.reset();
        abstractDraweeControllerBuilder.setImageRequest(imageRequest).setAutoPlayAnimations(true).setOldController(getController());
        Object it3 = this.callerContext;
        if (it3 != null) {
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuilder.setCallerContext(it3), "setCallerContext(...)");
        }
        ImageSource cachedSource = this.cachedImageSource;
        if (cachedSource != null) {
            ImageRequestBuilder cachedImageRequestBuilder = ImageRequestBuilder.newBuilderWithSource(cachedSource.getUri()).setPostprocessor(postprocessor).setResizeOptions(resizeOptions).setAutoRotateEnabled(true).setProgressiveRenderingEnabled(this.progressiveRenderingEnabled);
            if (this.resizeMethod == ImageResizeMethod.NONE) {
                cachedImageRequestBuilder.setDownsampleOverride(DownsampleMode.NEVER);
            }
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuilder.setLowResImageRequest(cachedImageRequestBuilder.build()), "setLowResImageRequest(...)");
        }
        if (this.downloadListener != null && this.controllerForTesting != null) {
            ForwardingControllerListener combinedListener = new ForwardingControllerListener();
            combinedListener.addListener(this.downloadListener);
            combinedListener.addListener(this.controllerForTesting);
            abstractDraweeControllerBuilder.setControllerListener(combinedListener);
        } else if (this.controllerForTesting != null) {
            abstractDraweeControllerBuilder.setControllerListener(this.controllerForTesting);
        } else if (this.downloadListener != null) {
            abstractDraweeControllerBuilder.setControllerListener(this.downloadListener);
        }
        if (this.downloadListener != null) {
            getHierarchy().setProgressBarImage(this.downloadListener);
        }
        setController(abstractDraweeControllerBuilder.build());
        abstractDraweeControllerBuilder.reset();
    }

    @VisibleForTesting
    public final void setControllerListener(ControllerListener<ImageInfo> controllerListener) {
        this.controllerForTesting = controllerListener;
        this.isDirty = true;
        maybeUpdateView();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w > 0 && h > 0) {
            this.isDirty = this.isDirty || hasMultipleSources() || isTiled();
            maybeUpdateView();
        }
    }

    private final boolean hasMultipleSources() {
        return this.sources.size() > 1;
    }

    private final boolean isTiled() {
        return this.tileMode != Shader.TileMode.CLAMP;
    }

    private final void setSourceImage() {
        this.imageSource = null;
        if (this.sources.isEmpty()) {
            List<ImageSource> list = this.sources;
            ImageSource.Companion companion = ImageSource.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            list.add(companion.getTransparentBitmapImageSource(context));
        } else if (hasMultipleSources()) {
            MultiSourceHelper.MultiSourceResult multiSource = MultiSourceHelper.getBestSourceForSize(getWidth(), getHeight(), this.sources);
            this.imageSource = multiSource.bestResult;
            this.cachedImageSource = multiSource.bestResultInCache;
            return;
        }
        this.imageSource = this.sources.get(0);
    }

    private final boolean shouldResize(ImageSource imageSource) {
        switch (WhenMappings.$EnumSwitchMapping$1[this.resizeMethod.ordinal()]) {
            case 1:
                return UriUtil.isLocalContentUri(imageSource.getUri()) || UriUtil.isLocalFileUri(imageSource.getUri());
            case 2:
                return true;
            default:
                return false;
        }
    }

    private final ResizeOptions getResizeOptions() {
        int width = Math.round(getWidth() * this.resizeMultiplier);
        int height = Math.round(getHeight() * this.resizeMultiplier);
        if (width <= 0 || height <= 0) {
            return null;
        }
        return new ResizeOptions(width, height, 0.0f, 0.0f, 12, null);
    }

    private final void warnImageSource(String uri) {
        if (ReactBuildConfig.DEBUG && !ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            RNLog.w((ReactContext) context, "ReactImageView: Image source \"" + uri + "\" doesn't exist");
        }
    }

    /* JADX INFO: compiled from: ReactImageView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/facebook/react/views/image/ReactImageView$TilePostprocessor;", "Lcom/facebook/imagepipeline/request/BasePostprocessor;", "<init>", "(Lcom/facebook/react/views/image/ReactImageView;)V", "process", "Lcom/facebook/common/references/CloseableReference;", "Landroid/graphics/Bitmap;", "source", "bitmapFactory", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class TilePostprocessor extends BasePostprocessor {
        public TilePostprocessor() {
        }

        @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
        public CloseableReference<Bitmap> process(Bitmap source, PlatformBitmapFactory bitmapFactory) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
            Rect destRect = new Rect(0, 0, ReactImageView.this.getWidth(), ReactImageView.this.getHeight());
            ReactImageView.this.scaleType.getTransform(ReactImageView.tileMatrix, destRect, source.getWidth(), source.getHeight(), 0.0f, 0.0f);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader shader = new BitmapShader(source, ReactImageView.this.tileMode, ReactImageView.this.tileMode);
            shader.setLocalMatrix(ReactImageView.tileMatrix);
            paint.setShader(shader);
            CloseableReference<Bitmap> closeableReferenceCreateBitmap = bitmapFactory.createBitmap(ReactImageView.this.getWidth(), ReactImageView.this.getHeight());
            Intrinsics.checkNotNullExpressionValue(closeableReferenceCreateBitmap, "createBitmap(...)");
            try {
                Canvas canvas = new Canvas(closeableReferenceCreateBitmap.get());
                canvas.drawRect(destRect, paint);
                CloseableReference<Bitmap> closeableReferenceMo152clone = closeableReferenceCreateBitmap.mo152clone();
                Intrinsics.checkNotNullExpressionValue(closeableReferenceMo152clone, "clone(...)");
                return closeableReferenceMo152clone;
            } finally {
                CloseableReference.closeSafely(closeableReferenceCreateBitmap);
            }
        }
    }

    /* JADX INFO: compiled from: ReactImageView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/facebook/react/views/image/ReactImageView$Companion;", "", "<init>", "()V", "REMOTE_IMAGE_FADE_DURATION_MS", "", "tileMatrix", "Landroid/graphics/Matrix;", "buildHierarchy", "Lcom/facebook/drawee/generic/GenericDraweeHierarchy;", "context", "Landroid/content/Context;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GenericDraweeHierarchy buildHierarchy(Context context) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
            RoundingParams $this$buildHierarchy_u24lambda_u240 = RoundingParams.fromCornersRadius(0.0f);
            $this$buildHierarchy_u24lambda_u240.setPaintFilterBitmap(true);
            GenericDraweeHierarchy genericDraweeHierarchyBuild = genericDraweeHierarchyBuilder.setRoundingParams($this$buildHierarchy_u24lambda_u240).build();
            Intrinsics.checkNotNullExpressionValue(genericDraweeHierarchyBuild, "build(...)");
            return genericDraweeHierarchyBuild;
        }
    }
}
