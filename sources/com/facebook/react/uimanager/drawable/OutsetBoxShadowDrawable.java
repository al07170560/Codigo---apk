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
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.facebook.react.uimanager.style.CornerRadii;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: OutsetBoxShadowDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0017J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J(\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010%\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/facebook/react/uimanager/drawable/OutsetBoxShadowDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", ViewProps.SHADOW_COLOR, "", "offsetX", "", "offsetY", "blurRadius", "spread", ViewProps.BORDER_RADIUS, "Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "<init>", "(Landroid/content/Context;IFFFFLcom/facebook/react/uimanager/style/BorderRadiusStyle;)V", "getBorderRadius", "()Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "setBorderRadius", "(Lcom/facebook/react/uimanager/style/BorderRadiusStyle;)V", "shadowPaint", "Landroid/graphics/Paint;", "setAlpha", "", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "draw", "canvas", "Landroid/graphics/Canvas;", "drawShadowRoundRect", "shadowRect", "Landroid/graphics/RectF;", "spreadExtent", "computedBorderRadii", "Lcom/facebook/react/uimanager/style/ComputedBorderRadius;", "drawShadowRect", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OutsetBoxShadowDrawable extends Drawable {
    private final float blurRadius;
    private BorderRadiusStyle borderRadius;
    private final Context context;
    private final float offsetX;
    private final float offsetY;
    private final int shadowColor;
    private final Paint shadowPaint;
    private final float spread;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OutsetBoxShadowDrawable(Context context, int i, float f, float f2, float f3, float f4, BorderRadiusStyle borderRadiusStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        BorderRadiusStyle borderRadiusStyle2;
        if ((i2 & 64) == 0) {
            borderRadiusStyle2 = borderRadiusStyle;
        } else {
            borderRadiusStyle2 = null;
        }
        this(context, i, f, f2, f3, f4, borderRadiusStyle2);
    }

    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    public final void setBorderRadius(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    public OutsetBoxShadowDrawable(Context context, int shadowColor, float offsetX, float offsetY, float blurRadius, float spread, BorderRadiusStyle borderRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.shadowColor = shadowColor;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.blurRadius = blurRadius;
        this.spread = spread;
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
        ComputedBorderRadius it;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float resolutionWidth = PixelUtil.INSTANCE.pxToDp(getBounds().width());
        float resolutionHeight = PixelUtil.INSTANCE.pxToDp(getBounds().height());
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        ComputedBorderRadius computedBorderRadii = (borderRadiusStyle == null || (it = borderRadiusStyle.resolve(getLayoutDirection(), this.context, resolutionWidth, resolutionHeight)) == null) ? null : new ComputedBorderRadius(new CornerRadii(PixelUtil.INSTANCE.dpToPx(it.getTopLeft().getHorizontal()), PixelUtil.INSTANCE.dpToPx(it.getTopLeft().getVertical())), new CornerRadii(PixelUtil.INSTANCE.dpToPx(it.getTopRight().getHorizontal()), PixelUtil.INSTANCE.dpToPx(it.getTopRight().getVertical())), new CornerRadii(PixelUtil.INSTANCE.dpToPx(it.getBottomLeft().getHorizontal()), PixelUtil.INSTANCE.dpToPx(it.getBottomLeft().getVertical())), new CornerRadii(PixelUtil.INSTANCE.dpToPx(it.getBottomRight().getHorizontal()), PixelUtil.INSTANCE.dpToPx(it.getBottomRight().getVertical())));
        float spreadExtent = PixelUtil.INSTANCE.dpToPx(this.spread);
        RectF shadowRect = new RectF(getBounds());
        shadowRect.inset(-spreadExtent, -spreadExtent);
        shadowRect.offset(PixelUtil.INSTANCE.dpToPx(this.offsetX), PixelUtil.INSTANCE.dpToPx(this.offsetY));
        int saveCount = canvas.save();
        boolean z = false;
        if (computedBorderRadii != null && computedBorderRadii.hasRoundedBorders()) {
            z = true;
        }
        if (z) {
            drawShadowRoundRect(canvas, shadowRect, spreadExtent, computedBorderRadii);
        } else {
            drawShadowRect(canvas, shadowRect);
        }
        canvas.restoreToCount(saveCount);
    }

    private final void drawShadowRoundRect(Canvas canvas, RectF shadowRect, float spreadExtent, ComputedBorderRadius computedBorderRadii) {
        RectF subpixelInsetBounds = new RectF(getBounds());
        subpixelInsetBounds.inset(0.4f, 0.4f);
        Path $this$drawShadowRoundRect_u24lambda_u245 = new Path();
        $this$drawShadowRoundRect_u24lambda_u245.addRoundRect(subpixelInsetBounds, new float[]{computedBorderRadii.getTopLeft().getHorizontal(), computedBorderRadii.getTopLeft().getVertical(), computedBorderRadii.getTopRight().getHorizontal(), computedBorderRadii.getTopRight().getVertical(), computedBorderRadii.getBottomRight().getHorizontal(), computedBorderRadii.getBottomRight().getVertical(), computedBorderRadii.getBottomLeft().getHorizontal(), computedBorderRadii.getBottomLeft().getVertical()}, Path.Direction.CW);
        canvas.clipOutPath($this$drawShadowRoundRect_u24lambda_u245);
        Path $this$drawShadowRoundRect_u24lambda_u246 = new Path();
        $this$drawShadowRoundRect_u24lambda_u246.addRoundRect(shadowRect, new float[]{BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getTopLeft().getHorizontal(), spreadExtent), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getTopLeft().getVertical(), spreadExtent), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getTopRight().getHorizontal(), spreadExtent), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getTopRight().getVertical(), spreadExtent), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getBottomRight().getHorizontal(), spreadExtent), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getBottomRight().getVertical(), spreadExtent), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getBottomLeft().getHorizontal(), spreadExtent), BoxShadowBorderRadiusKt.adjustRadiusForSpread(computedBorderRadii.getBottomLeft().getVertical(), spreadExtent)}, Path.Direction.CW);
        canvas.drawPath($this$drawShadowRoundRect_u24lambda_u246, this.shadowPaint);
    }

    private final void drawShadowRect(Canvas canvas, RectF shadowRect) {
        canvas.clipOutRect(getBounds());
        canvas.drawRect(shadowRect, this.shadowPaint);
    }
}
