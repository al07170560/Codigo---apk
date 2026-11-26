package com.facebook.fresco.vito.draweesupport;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.drawee.drawable.AutoRotateDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyInflater;
import com.facebook.fresco.vito.options.BorderOptions;
import com.facebook.fresco.vito.options.ImageOptions;
import com.facebook.fresco.vito.options.RoundingOptions;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VitoViewInflater.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\"\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0012"}, d2 = {"Lcom/facebook/fresco/vito/draweesupport/VitoViewInflater;", "", "<init>", "()V", "inflateImageOptionsBuilder", "Lcom/facebook/fresco/vito/options/ImageOptions$Builder;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "getScaleType", "Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;", "attrs", "Landroid/content/res/TypedArray;", "attrId", "", "getDrawable", "Landroid/graphics/drawable/Drawable;", "drawee-support_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VitoViewInflater {
    public static final VitoViewInflater INSTANCE = new VitoViewInflater();

    private VitoViewInflater() {
    }

    @JvmStatic
    public static final ImageOptions.Builder inflateImageOptionsBuilder(Context context, AttributeSet attributeSet) {
        ImageOptions.Builder builder;
        boolean roundTopLeft;
        boolean roundTopRight;
        boolean roundBottomRight;
        boolean roundBottomLeft;
        AutoRotateDrawable autoRotateDrawable;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        if (attributeSet == null) {
            return ImageOptions.INSTANCE.create();
        }
        TypedArray attrs = context2.obtainStyledAttributes(attributeSet, com.facebook.drawee.R.styleable.GenericDraweeHierarchy);
        Intrinsics.checkNotNullExpressionValue(attrs, "obtainStyledAttributes(...)");
        try {
            ImageOptions.Builder $this$inflateImageOptionsBuilder_u24lambda_u240 = ImageOptions.INSTANCE.create();
            int i = 0;
            int indexCount = attrs.getIndexCount();
            int i2 = 0;
            while (i2 < indexCount) {
                int attr = attrs.getIndex(i2);
                if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_actualImageScaleType) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.scale(INSTANCE.getScaleType(attrs, attr));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_placeholderImage) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.placeholder(GenericDraweeHierarchyInflater.getDrawable(context2, attrs, attr));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_progressBarImage) {
                    Drawable progressBarDrawable = INSTANCE.getDrawable(context2, attrs, attr);
                    if (progressBarDrawable == null) {
                        builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                        i = i;
                    } else {
                        int progressBarAutoRotateInterval = attrs.getInteger(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_progressBarAutoRotateInterval, 0);
                        if (progressBarAutoRotateInterval > 0) {
                            autoRotateDrawable = new AutoRotateDrawable(progressBarDrawable, progressBarAutoRotateInterval);
                        } else {
                            autoRotateDrawable = progressBarDrawable;
                        }
                        $this$inflateImageOptionsBuilder_u24lambda_u240.progress(autoRotateDrawable);
                        builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                        i = i;
                    }
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_fadeDuration) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.fadeDurationMs(attrs.getInt(attr, 0));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_placeholderImageScaleType) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.placeholderScaleType(INSTANCE.getScaleType(attrs, attr));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_failureImage) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.errorDrawable(INSTANCE.getDrawable(context2, attrs, attr));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_failureImageScaleType) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.errorScaleType(INSTANCE.getScaleType(attrs, attr));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_progressBarImageScaleType) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.progressScaleType(INSTANCE.getScaleType(attrs, attr));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_overlayImage) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.overlay(INSTANCE.getDrawable(context2, attrs, attr));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundAsCircle) {
                    $this$inflateImageOptionsBuilder_u24lambda_u240.round(RoundingOptions.INSTANCE.asCircle(true, true));
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundedCornerRadius) {
                    int roundedCornerRadius = attrs.getDimensionPixelSize(attr, 0);
                    if (roundedCornerRadius <= 0) {
                        builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                        i = i;
                    } else {
                        float radius = roundedCornerRadius;
                        boolean roundTopLeft2 = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundTopLeft, true);
                        boolean roundTopRight2 = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundTopRight, true);
                        boolean roundBottomLeft2 = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundBottomLeft, true);
                        boolean roundBottomRight2 = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundBottomRight, true);
                        builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                        boolean roundTopStart = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundTopStart, true);
                        boolean roundTopEnd = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundTopEnd, true);
                        boolean roundBottomStart = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundBottomStart, true);
                        boolean roundBottomEnd = attrs.getBoolean(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundBottomEnd, true);
                        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
                            roundTopLeft = roundTopLeft2 && roundTopEnd;
                            roundTopRight = roundTopRight2 && roundTopStart;
                            roundBottomRight = roundBottomRight2 && roundBottomStart;
                            roundBottomLeft = roundBottomLeft2 && roundBottomEnd;
                        } else {
                            roundTopLeft = roundTopLeft2 && roundTopStart;
                            roundTopRight = roundTopRight2 && roundTopEnd;
                            roundBottomRight = roundBottomRight2 && roundBottomEnd;
                            roundBottomLeft = roundBottomLeft2 && roundBottomStart;
                        }
                        $this$inflateImageOptionsBuilder_u24lambda_u240.round(RoundingOptions.INSTANCE.forCornerRadii(roundTopLeft ? radius : 0.0f, roundTopRight ? radius : 0.0f, roundBottomRight ? radius : 0.0f, roundBottomLeft ? radius : 0.0f));
                    }
                } else {
                    builder = $this$inflateImageOptionsBuilder_u24lambda_u240;
                    i = i;
                    boolean z = true;
                    if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundingBorderWidth) {
                        float borderWidth = attrs.getDimensionPixelSize(attr, 0);
                        if (borderWidth != 0.0f) {
                            z = false;
                        }
                        if (!z) {
                            $this$inflateImageOptionsBuilder_u24lambda_u240.borders(BorderOptions.Companion.create$default(BorderOptions.INSTANCE, attrs.getColor(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundingBorderColor, 0), borderWidth, attrs.getDimensionPixelSize(com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundingBorderPadding, 0), false, 8, null));
                        }
                    } else if (attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_retryImage || attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_retryImageScaleType || attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_roundWithOverlayColor || attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_pressedStateOverlayImage || attr == com.facebook.drawee.R.styleable.GenericDraweeHierarchy_backgroundImage) {
                        throw new UnsupportedOperationException("Not supported for Vito");
                    }
                }
                i2++;
                context2 = context;
                i = i;
                $this$inflateImageOptionsBuilder_u24lambda_u240 = builder;
            }
            ImageOptions.Builder builder2 = $this$inflateImageOptionsBuilder_u24lambda_u240;
            attrs.recycle();
            return builder2;
        } catch (Throwable th) {
            attrs.recycle();
            throw th;
        }
    }

    private final ScalingUtils.ScaleType getScaleType(TypedArray attrs, int attrId) {
        return GenericDraweeHierarchyInflater.getScaleTypeFromXml(attrs, attrId);
    }

    private final Drawable getDrawable(Context context, TypedArray attrs, int attrId) {
        return GenericDraweeHierarchyInflater.getDrawable(context, attrs, attrId);
    }
}
