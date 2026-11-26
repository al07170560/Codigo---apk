package com.facebook.react.uimanager.drawable;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.FilterHelper;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.style.BorderInsets;
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.facebook.react.uimanager.style.CornerRadii;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: InsetBoxShadowDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0012\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0005H\u0017J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\n\u0010%\u001a\u0004\u0018\u00010&H\u0002J\n\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u001f\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/facebook/react/uimanager/drawable/InsetBoxShadowDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", ViewProps.SHADOW_COLOR, "", "offsetX", "", "offsetY", "blurRadius", "spread", "borderInsets", "Lcom/facebook/react/uimanager/style/BorderInsets;", ViewProps.BORDER_RADIUS, "Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "<init>", "(Landroid/content/Context;IFFFFLcom/facebook/react/uimanager/style/BorderInsets;Lcom/facebook/react/uimanager/style/BorderRadiusStyle;)V", "getBorderInsets", "()Lcom/facebook/react/uimanager/style/BorderInsets;", "setBorderInsets", "(Lcom/facebook/react/uimanager/style/BorderInsets;)V", "getBorderRadius", "()Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "setBorderRadius", "(Lcom/facebook/react/uimanager/style/BorderRadiusStyle;)V", "shadowPaint", "Landroid/graphics/Paint;", "setAlpha", "", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "draw", "canvas", "Landroid/graphics/Canvas;", "computeBorderRadii", "Lcom/facebook/react/uimanager/style/ComputedBorderRadius;", "computeBorderInsets", "Landroid/graphics/RectF;", "innerRadius", "radius", "borderInset", "(FLjava/lang/Float;)F", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InsetBoxShadowDrawable extends Drawable {
    private final float blurRadius;
    private BorderInsets borderInsets;
    private BorderRadiusStyle borderRadius;
    private final Context context;
    private final float offsetX;
    private final float offsetY;
    private final int shadowColor;
    private final Paint shadowPaint;
    private final float spread;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsetBoxShadowDrawable(Context context, int i, float f, float f2, float f3, float f4, BorderInsets borderInsets, BorderRadiusStyle borderRadiusStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        BorderRadiusStyle borderRadiusStyle2;
        borderInsets = (i2 & 64) != 0 ? null : borderInsets;
        if ((i2 & 128) == 0) {
            borderRadiusStyle2 = borderRadiusStyle;
        } else {
            borderRadiusStyle2 = null;
        }
        this(context, i, f, f2, f3, f4, borderInsets, borderRadiusStyle2);
    }

    public final BorderInsets getBorderInsets() {
        return this.borderInsets;
    }

    public final void setBorderInsets(BorderInsets borderInsets) {
        this.borderInsets = borderInsets;
    }

    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    public final void setBorderRadius(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    public InsetBoxShadowDrawable(Context context, int shadowColor, float offsetX, float offsetY, float blurRadius, float spread, BorderInsets borderInsets, BorderRadiusStyle borderRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.shadowColor = shadowColor;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.blurRadius = blurRadius;
        this.spread = spread;
        this.borderInsets = borderInsets;
        this.borderRadius = borderRadius;
        Paint $this$shadowPaint_u24lambda_u240 = new Paint();
        $this$shadowPaint_u24lambda_u240.setColor(this.shadowColor);
        float convertedBlurRadius = FilterHelper.INSTANCE.sigmaToRadius$ReactAndroid(this.blurRadius * 0.5f);
        if (convertedBlurRadius > 0.0f) {
            $this$shadowPaint_u24lambda_u240.setMaskFilter(new BlurMaskFilter(convertedBlurRadius, BlurMaskFilter.Blur.NORMAL));
        }
        this.shadowPaint = $this$shadowPaint_u24lambda_u240;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.shadowPaint.setAlpha(MathKt.roundToInt((alpha / 255.0f) * (Color.alpha(this.shadowColor) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.shadowPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        int alpha = this.shadowPaint.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        boolean z = false;
        if (1 <= alpha && alpha < 255) {
            z = true;
        }
        return z ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        Float fValueOf;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        ComputedBorderRadius computedBorderRadiusComputeBorderRadii = computeBorderRadii();
        RectF rectFComputeBorderInsets = computeBorderInsets();
        RectF rectF = new RectF(getBounds().left + (rectFComputeBorderInsets != null ? rectFComputeBorderInsets.left : 0.0f), getBounds().top + (rectFComputeBorderInsets != null ? rectFComputeBorderInsets.top : 0.0f), getBounds().right - (rectFComputeBorderInsets != null ? rectFComputeBorderInsets.right : 0.0f), getBounds().bottom - (rectFComputeBorderInsets != null ? rectFComputeBorderInsets.bottom : 0.0f));
        float[] fArr = null;
        if (computedBorderRadiusComputeBorderRadii != null) {
            float fInnerRadius = innerRadius(computedBorderRadiusComputeBorderRadii.getTopLeft().getHorizontal(), rectFComputeBorderInsets != null ? Float.valueOf(rectFComputeBorderInsets.left) : null);
            float fInnerRadius2 = innerRadius(computedBorderRadiusComputeBorderRadii.getTopLeft().getVertical(), rectFComputeBorderInsets != null ? Float.valueOf(rectFComputeBorderInsets.top) : null);
            float fInnerRadius3 = innerRadius(computedBorderRadiusComputeBorderRadii.getTopRight().getHorizontal(), rectFComputeBorderInsets != null ? Float.valueOf(rectFComputeBorderInsets.right) : null);
            float fInnerRadius4 = innerRadius(computedBorderRadiusComputeBorderRadii.getTopRight().getVertical(), rectFComputeBorderInsets != null ? Float.valueOf(rectFComputeBorderInsets.top) : null);
            float fInnerRadius5 = innerRadius(computedBorderRadiusComputeBorderRadii.getBottomRight().getHorizontal(), rectFComputeBorderInsets != null ? Float.valueOf(rectFComputeBorderInsets.right) : null);
            float fInnerRadius6 = innerRadius(computedBorderRadiusComputeBorderRadii.getBottomRight().getVertical(), rectFComputeBorderInsets != null ? Float.valueOf(rectFComputeBorderInsets.bottom) : null);
            float horizontal = computedBorderRadiusComputeBorderRadii.getBottomLeft().getHorizontal();
            if (rectFComputeBorderInsets != null) {
                i = 0;
                fValueOf = Float.valueOf(rectFComputeBorderInsets.left);
            } else {
                i = 0;
                fValueOf = null;
            }
            float fInnerRadius7 = innerRadius(horizontal, fValueOf);
            float fInnerRadius8 = innerRadius(computedBorderRadiusComputeBorderRadii.getBottomLeft().getVertical(), rectFComputeBorderInsets != null ? Float.valueOf(rectFComputeBorderInsets.bottom) : null);
            float[] fArr2 = new float[8];
            fArr2[i] = fInnerRadius;
            fArr2[1] = fInnerRadius2;
            fArr2[2] = fInnerRadius3;
            fArr2[3] = fInnerRadius4;
            fArr2[4] = fInnerRadius5;
            fArr2[5] = fInnerRadius6;
            fArr2[6] = fInnerRadius7;
            fArr2[7] = fInnerRadius8;
            fArr = fArr2;
        } else {
            i = 0;
        }
        float[] fArr3 = fArr;
        float fDpToPx = PixelUtil.INSTANCE.dpToPx(this.offsetX);
        float fDpToPx2 = PixelUtil.INSTANCE.dpToPx(this.offsetY);
        float fDpToPx3 = PixelUtil.INSTANCE.dpToPx(this.spread);
        RectF rectF2 = new RectF(rectF);
        if (2.0f * fDpToPx3 > rectF.width()) {
            rectF2.setEmpty();
        } else {
            rectF2.inset(fDpToPx3, fDpToPx3);
        }
        rectF2.offset(fDpToPx, fDpToPx2);
        float fSigmaToRadius$ReactAndroid = FilterHelper.INSTANCE.sigmaToRadius$ReactAndroid(this.blurRadius);
        RectF rectF3 = new RectF(rectF2);
        rectF3.set(rectF);
        rectF3.inset(-fSigmaToRadius$ReactAndroid, -fSigmaToRadius$ReactAndroid);
        rectF3.union(new RectF(rectF2));
        int iSave = canvas2.save();
        if (fArr3 != null) {
            Path path = new Path();
            path.addRoundRect(rectF, fArr3, Path.Direction.CW);
            canvas2.clipPath(path);
            ArrayList arrayList = new ArrayList(fArr3.length);
            int i2 = i;
            for (int length = fArr3.length; i2 < length; length = length) {
                arrayList.add(Float.valueOf(BoxShadowBorderRadiusKt.adjustRadiusForSpread(fArr3[i2], -fDpToPx3)));
                i2++;
            }
            canvas2 = canvas;
            canvas2.drawDoubleRoundRect(rectF3, InsetBoxShadowDrawableKt.ZERO_RADII, rectF2, CollectionsKt.toFloatArray(arrayList), this.shadowPaint);
        } else {
            canvas2.clipRect(rectF);
            canvas2.drawDoubleRoundRect(rectF3, InsetBoxShadowDrawableKt.ZERO_RADII, rectF2, InsetBoxShadowDrawableKt.ZERO_RADII, this.shadowPaint);
        }
        canvas2.restoreToCount(iSave);
    }

    private final ComputedBorderRadius computeBorderRadii() {
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        ComputedBorderRadius resolvedBorderRadii = borderRadiusStyle != null ? borderRadiusStyle.resolve(getLayoutDirection(), this.context, PixelUtil.INSTANCE.pxToDp(getBounds().width()), PixelUtil.INSTANCE.pxToDp(getBounds().height())) : null;
        boolean z = false;
        if (resolvedBorderRadii != null && resolvedBorderRadii.hasRoundedBorders()) {
            z = true;
        }
        if (z) {
            return new ComputedBorderRadius(new CornerRadii(PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getTopLeft().getHorizontal()), PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getTopLeft().getVertical())), new CornerRadii(PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getTopRight().getHorizontal()), PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getTopRight().getVertical())), new CornerRadii(PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getBottomLeft().getHorizontal()), PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getBottomLeft().getVertical())), new CornerRadii(PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getBottomRight().getHorizontal()), PixelUtil.INSTANCE.dpToPx(resolvedBorderRadii.getBottomRight().getVertical())));
        }
        return null;
    }

    private final RectF computeBorderInsets() {
        RectF it;
        BorderInsets borderInsets = this.borderInsets;
        if (borderInsets == null || (it = borderInsets.resolve(getLayoutDirection(), this.context)) == null) {
            return null;
        }
        return new RectF(PixelUtil.INSTANCE.dpToPx(it.left), PixelUtil.INSTANCE.dpToPx(it.top), PixelUtil.INSTANCE.dpToPx(it.right), PixelUtil.INSTANCE.dpToPx(it.bottom));
    }

    private final float innerRadius(float radius, Float borderInset) {
        return RangesKt.coerceAtLeast(radius - (borderInset != null ? borderInset.floatValue() : 0.0f), 0.0f);
    }
}
