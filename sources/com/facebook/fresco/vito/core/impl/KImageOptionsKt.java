package com.facebook.fresco.vito.core.impl;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.fresco.vito.options.ImageOptions;
import com.facebook.fresco.vito.renderer.CanvasTransformation;
import com.facebook.fresco.vito.renderer.ColorIntImageDataModel;
import com.facebook.fresco.vito.renderer.DrawableImageDataModel;
import com.facebook.fresco.vito.renderer.ImageDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KImageOptions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\f\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u0004\u001a\n\u0010\u000f\u001a\u00020\u000e*\u00020\u0004\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\u000e*\u00020\u0004\u001a\f\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u0004\u001a$\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002\u001a3\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010\u0019\u001a\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0015H\u0002\u001a\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u000b*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\u0016\u0010\u001c\u001a\u00020\u000e*\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"TAG", "", "createPlaceholderModel", "Lcom/facebook/fresco/vito/renderer/ImageDataModel;", "Lcom/facebook/fresco/vito/options/ImageOptions;", "resources", "Landroid/content/res/Resources;", "createOverlayModel", "createErrorModel", "createBackgroundModel", "createProgressDrawable", "Landroid/graphics/drawable/Drawable;", "createOverlayDrawable", "createPlaceholderCanvasTransformation", "Lcom/facebook/fresco/vito/renderer/CanvasTransformation;", "createActualImageCanvasTransformation", "createProgressCanvasTransformation", "createErrorCanvasTransformation", "create", "drawable", "drawableRes", "", "toModel", "colorOrDrawableRes", "colorInt", "(Landroid/content/res/Resources;Landroid/graphics/drawable/Drawable;ILjava/lang/Integer;)Lcom/facebook/fresco/vito/renderer/ImageDataModel;", "getColorOrDrawableModel", "getNullableDrawable", "getCanvasTransformation", "Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;", "focusPoint", "Landroid/graphics/PointF;", "core-impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class KImageOptionsKt {
    private static final String TAG = "KImageOptions";

    public static final ImageDataModel createPlaceholderModel(ImageOptions $this$createPlaceholderModel, Resources resources) {
        Intrinsics.checkNotNullParameter($this$createPlaceholderModel, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return toModel(resources, $this$createPlaceholderModel.getPlaceholderDrawable(), $this$createPlaceholderModel.getPlaceholderRes(), $this$createPlaceholderModel.getPlaceholderColor());
    }

    public static final ImageDataModel createOverlayModel(ImageOptions $this$createOverlayModel, Resources resources) {
        Intrinsics.checkNotNullParameter($this$createOverlayModel, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return toModel(createOverlayDrawable($this$createOverlayModel, resources));
    }

    public static final ImageDataModel createErrorModel(ImageOptions $this$createErrorModel, Resources resources) {
        Intrinsics.checkNotNullParameter($this$createErrorModel, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return toModel(resources, $this$createErrorModel.getErrorDrawable(), $this$createErrorModel.getErrorRes(), $this$createErrorModel.getErrorColor());
    }

    public static final ImageDataModel createBackgroundModel(ImageOptions $this$createBackgroundModel, Resources resources) {
        Intrinsics.checkNotNullParameter($this$createBackgroundModel, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return toModel($this$createBackgroundModel.getBackgroundDrawable());
    }

    public static final Drawable createProgressDrawable(ImageOptions $this$createProgressDrawable, Resources resources) {
        Intrinsics.checkNotNullParameter($this$createProgressDrawable, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return create(resources, $this$createProgressDrawable.getProgressDrawable(), $this$createProgressDrawable.getProgressRes());
    }

    public static final Drawable createOverlayDrawable(ImageOptions $this$createOverlayDrawable, Resources resources) {
        Intrinsics.checkNotNullParameter($this$createOverlayDrawable, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return create(resources, $this$createOverlayDrawable.getOverlayDrawable(), $this$createOverlayDrawable.getOverlayRes());
    }

    public static final CanvasTransformation createPlaceholderCanvasTransformation(ImageOptions $this$createPlaceholderCanvasTransformation) {
        Intrinsics.checkNotNullParameter($this$createPlaceholderCanvasTransformation, "<this>");
        ScalingUtils.ScaleType placeholderScaleType = $this$createPlaceholderCanvasTransformation.getPlaceholderScaleType();
        if (placeholderScaleType != null) {
            return getCanvasTransformation(placeholderScaleType, $this$createPlaceholderCanvasTransformation.getPlaceholderFocusPoint());
        }
        return null;
    }

    public static final CanvasTransformation createActualImageCanvasTransformation(ImageOptions $this$createActualImageCanvasTransformation) {
        Intrinsics.checkNotNullParameter($this$createActualImageCanvasTransformation, "<this>");
        return getCanvasTransformation($this$createActualImageCanvasTransformation.getActualImageScaleType(), $this$createActualImageCanvasTransformation.getActualImageFocusPoint());
    }

    public static final CanvasTransformation createProgressCanvasTransformation(ImageOptions $this$createProgressCanvasTransformation) {
        Intrinsics.checkNotNullParameter($this$createProgressCanvasTransformation, "<this>");
        ScalingUtils.ScaleType progressScaleType = $this$createProgressCanvasTransformation.getProgressScaleType();
        if (progressScaleType != null) {
            return getCanvasTransformation$default(progressScaleType, null, 1, null);
        }
        return null;
    }

    public static final CanvasTransformation createErrorCanvasTransformation(ImageOptions $this$createErrorCanvasTransformation) {
        Intrinsics.checkNotNullParameter($this$createErrorCanvasTransformation, "<this>");
        ScalingUtils.ScaleType errorScaleType = $this$createErrorCanvasTransformation.getErrorScaleType();
        if (errorScaleType != null) {
            return getCanvasTransformation(errorScaleType, $this$createErrorCanvasTransformation.getErrorFocusPoint());
        }
        return null;
    }

    private static final Drawable create(Resources resources, Drawable drawable, int drawableRes) {
        if (drawable != null) {
            return drawable;
        }
        if (drawableRes != 0) {
            return getNullableDrawable(resources, drawableRes);
        }
        return null;
    }

    private static final ImageDataModel toModel(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        return drawable instanceof ColorDrawable ? new ColorIntImageDataModel(((ColorDrawable) drawable).getColor()) : new DrawableImageDataModel(drawable, false, 2, null);
    }

    private static final ImageDataModel toModel(Resources resources, Drawable drawable, int colorOrDrawableRes, Integer colorInt) {
        if (drawable != null) {
            return toModel(drawable);
        }
        if (colorOrDrawableRes != 0) {
            return getColorOrDrawableModel(resources, colorOrDrawableRes);
        }
        if (colorInt != null) {
            return new ColorIntImageDataModel(colorInt.intValue());
        }
        return null;
    }

    private static final ImageDataModel getColorOrDrawableModel(Resources $this$getColorOrDrawableModel, int colorOrDrawableRes) {
        if (colorOrDrawableRes != 0) {
            TypedValue value = new TypedValue();
            $this$getColorOrDrawableModel.getValue(colorOrDrawableRes, value, true);
            if (value.type >= 28 && value.type <= 31) {
                return new ColorIntImageDataModel(value.data);
            }
            return toModel(getNullableDrawable($this$getColorOrDrawableModel, colorOrDrawableRes));
        }
        return null;
    }

    private static final Drawable getNullableDrawable(Resources $this$getNullableDrawable, int drawableRes) {
        try {
            return $this$getNullableDrawable.getDrawable(drawableRes);
        } catch (Resources.NotFoundException e) {
            FLog.e(TAG, "Drawable not found in Resources " + drawableRes, e);
            return null;
        }
    }

    public static /* synthetic */ CanvasTransformation getCanvasTransformation$default(ScalingUtils.ScaleType scaleType, PointF pointF, int i, Object obj) {
        if ((i & 1) != 0) {
            pointF = null;
        }
        return getCanvasTransformation(scaleType, pointF);
    }

    public static final CanvasTransformation getCanvasTransformation(final ScalingUtils.ScaleType $this$getCanvasTransformation, final PointF focusPoint) {
        Intrinsics.checkNotNullParameter($this$getCanvasTransformation, "<this>");
        return new CanvasTransformation() { // from class: com.facebook.fresco.vito.core.impl.KImageOptionsKt.getCanvasTransformation.1
            @Override // com.facebook.fresco.vito.renderer.CanvasTransformation
            public Matrix calculateTransformation(Matrix outTransform, Rect parentBounds, int childWidth, int childHeight) {
                Intrinsics.checkNotNullParameter(outTransform, "outTransform");
                Intrinsics.checkNotNullParameter(parentBounds, "parentBounds");
                ScalingUtils.ScaleType scaleType = $this$getCanvasTransformation;
                PointF pointF = focusPoint;
                float f = pointF != null ? pointF.x : 0.5f;
                PointF pointF2 = focusPoint;
                scaleType.getTransform(outTransform, parentBounds, childWidth, childHeight, f, pointF2 != null ? pointF2.y : 0.5f);
                return outTransform;
            }
        };
    }
}
