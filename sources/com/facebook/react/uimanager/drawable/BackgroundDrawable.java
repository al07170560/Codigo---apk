package com.facebook.react.uimanager.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.style.BorderInsets;
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.facebook.react.uimanager.style.CornerRadii;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: BackgroundDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020*H\u0014J\u0010\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u001bH\u0016J\u0012\u0010-\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020\u001bH\u0017J\u0010\u00101\u001a\u00020'2\u0006\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020\u0015H\u0002J\b\u00105\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/facebook/react/uimanager/drawable/BackgroundDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", ViewProps.BORDER_RADIUS, "Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "borderInsets", "Lcom/facebook/react/uimanager/style/BorderInsets;", "<init>", "(Landroid/content/Context;Lcom/facebook/react/uimanager/style/BorderRadiusStyle;Lcom/facebook/react/uimanager/style/BorderInsets;)V", "getBorderRadius", "()Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "setBorderRadius", "(Lcom/facebook/react/uimanager/style/BorderRadiusStyle;)V", "getBorderInsets", "()Lcom/facebook/react/uimanager/style/BorderInsets;", "setBorderInsets", "(Lcom/facebook/react/uimanager/style/BorderInsets;)V", "pathAdjustment", "", "computedBorderInsets", "Landroid/graphics/RectF;", "computedBorderRadius", "Lcom/facebook/react/uimanager/style/ComputedBorderRadius;", "needUpdatePath", "", "value", "", ViewProps.BACKGROUND_COLOR, "getBackgroundColor", "()I", "setBackgroundColor", "(I)V", "backgroundRect", "backgroundRenderPath", "Landroid/graphics/Path;", "backgroundPaint", "Landroid/graphics/Paint;", "invalidateSelf", "", "onBoundsChange", "bounds", "Landroid/graphics/Rect;", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "draw", "canvas", "Landroid/graphics/Canvas;", "computeBorderInsets", "updatePath", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BackgroundDrawable extends Drawable {
    private int backgroundColor;
    private final Paint backgroundPaint;
    private RectF backgroundRect;
    private Path backgroundRenderPath;
    private BorderInsets borderInsets;
    private BorderRadiusStyle borderRadius;
    private RectF computedBorderInsets;
    private ComputedBorderRadius computedBorderRadius;
    private final Context context;
    private boolean needUpdatePath;
    private final float pathAdjustment;

    public /* synthetic */ BackgroundDrawable(Context context, BorderRadiusStyle borderRadiusStyle, BorderInsets borderInsets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : borderRadiusStyle, (i & 4) != 0 ? null : borderInsets);
    }

    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    public final void setBorderRadius(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    public final BorderInsets getBorderInsets() {
        return this.borderInsets;
    }

    public final void setBorderInsets(BorderInsets borderInsets) {
        this.borderInsets = borderInsets;
    }

    public BackgroundDrawable(Context context, BorderRadiusStyle borderRadius, BorderInsets borderInsets) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.borderRadius = borderRadius;
        this.borderInsets = borderInsets;
        this.pathAdjustment = 0.8f;
        this.needUpdatePath = true;
        this.backgroundRect = new RectF();
        Paint $this$backgroundPaint_u24lambda_u240 = new Paint(1);
        $this$backgroundPaint_u24lambda_u240.setStyle(Paint.Style.FILL);
        $this$backgroundPaint_u24lambda_u240.setColor(this.backgroundColor);
        this.backgroundPaint = $this$backgroundPaint_u24lambda_u240;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final void setBackgroundColor(int value) {
        if (this.backgroundColor != value) {
            this.backgroundColor = value;
            this.backgroundPaint.setColor(value);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.needUpdatePath = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.needUpdatePath = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.backgroundPaint.setAlpha(MathKt.roundToInt((alpha / 255.0f) * (Color.alpha(this.backgroundColor) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        int alpha = this.backgroundPaint.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        boolean z = false;
        if (1 <= alpha && alpha < 255) {
            z = true;
        }
        return z ? -3 : -2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        BorderRadiusStyle borderRadiusStyle;
        Path path;
        CornerRadii topLeft;
        CornerRadii topLeft2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        updatePath();
        canvas.save();
        if (this.backgroundPaint.getAlpha() != 0) {
            ComputedBorderRadius computedBorderRadius = this.computedBorderRadius;
            if (computedBorderRadius != null && computedBorderRadius.isUniform()) {
                BorderRadiusStyle borderRadiusStyle2 = this.borderRadius;
                if (borderRadiusStyle2 != null && borderRadiusStyle2.hasRoundedBorders()) {
                    RectF rectF = this.backgroundRect;
                    ComputedBorderRadius computedBorderRadius2 = this.computedBorderRadius;
                    float fDpToPx = 0.0f;
                    float fDpToPx2 = (computedBorderRadius2 == null || (topLeft2 = computedBorderRadius2.getTopLeft()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topLeft2.getHorizontal());
                    ComputedBorderRadius computedBorderRadius3 = this.computedBorderRadius;
                    if (computedBorderRadius3 != null && (topLeft = computedBorderRadius3.getTopLeft()) != null) {
                        fDpToPx = PixelUtil.INSTANCE.dpToPx(topLeft.getVertical());
                    }
                    canvas.drawRoundRect(rectF, fDpToPx2, fDpToPx, this.backgroundPaint);
                } else {
                    borderRadiusStyle = this.borderRadius;
                    if (!(borderRadiusStyle == null && borderRadiusStyle.hasRoundedBorders())) {
                        canvas.drawRect(this.backgroundRect, this.backgroundPaint);
                    } else {
                        path = this.backgroundRenderPath;
                        if (path != null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        canvas.drawPath(path, this.backgroundPaint);
                    }
                }
            } else {
                borderRadiusStyle = this.borderRadius;
                if (!(borderRadiusStyle == null && borderRadiusStyle.hasRoundedBorders())) {
                    canvas.drawRect(this.backgroundRect, this.backgroundPaint);
                } else {
                    path = this.backgroundRenderPath;
                    if (path != null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    canvas.drawPath(path, this.backgroundPaint);
                }
            }
        }
        canvas.restore();
    }

    private final RectF computeBorderInsets() {
        float fDpToPx;
        float fDpToPx2;
        float fDpToPx3;
        BorderInsets borderInsets = this.borderInsets;
        RectF it = borderInsets != null ? borderInsets.resolve(getLayoutDirection(), this.context) : null;
        float fDpToPx4 = 0.0f;
        if (it != null) {
            fDpToPx = PixelUtil.INSTANCE.dpToPx(it.left);
        } else {
            fDpToPx = 0.0f;
        }
        if (it != null) {
            fDpToPx2 = PixelUtil.INSTANCE.dpToPx(it.top);
        } else {
            fDpToPx2 = 0.0f;
        }
        if (it != null) {
            fDpToPx3 = PixelUtil.INSTANCE.dpToPx(it.right);
        } else {
            fDpToPx3 = 0.0f;
        }
        if (it != null) {
            fDpToPx4 = PixelUtil.INSTANCE.dpToPx(it.bottom);
        }
        return new RectF(fDpToPx, fDpToPx2, fDpToPx3, fDpToPx4);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    private final void updatePath() {
        boolean hasBorder;
        Path path;
        CornerRadii bottomLeft;
        CornerRadii bottomLeft2;
        CornerRadii bottomRight;
        CornerRadii bottomRight2;
        CornerRadii topRight;
        CornerRadii topRight2;
        CornerRadii topLeft;
        CornerRadii topLeft2;
        if (this.needUpdatePath) {
            this.needUpdatePath = false;
            this.backgroundRect.set(getBounds());
            this.computedBorderInsets = computeBorderInsets();
            BorderRadiusStyle borderRadiusStyle = this.borderRadius;
            this.computedBorderRadius = borderRadiusStyle != null ? borderRadiusStyle.resolve(getLayoutDirection(), this.context, PixelUtil.INSTANCE.pxToDp(getBounds().width()), PixelUtil.INSTANCE.pxToDp(getBounds().height())) : null;
            RectF rectF = this.computedBorderInsets;
            float fDpToPx = 0.0f;
            if (Intrinsics.areEqual(rectF != null ? Float.valueOf(rectF.left) : null, 0.0f)) {
                RectF rectF2 = this.computedBorderInsets;
                if (Intrinsics.areEqual(rectF2 != null ? Float.valueOf(rectF2.top) : null, 0.0f)) {
                    RectF rectF3 = this.computedBorderInsets;
                    if (Intrinsics.areEqual(rectF3 != null ? Float.valueOf(rectF3.right) : null, 0.0f)) {
                        RectF rectF4 = this.computedBorderInsets;
                        if (Intrinsics.areEqual(rectF4 != null ? Float.valueOf(rectF4.bottom) : null, 0.0f)) {
                            hasBorder = false;
                        } else {
                            hasBorder = true;
                        }
                    } else {
                        hasBorder = true;
                    }
                } else {
                    hasBorder = true;
                }
            } else {
                hasBorder = true;
            }
            ComputedBorderRadius computedBorderRadius = this.computedBorderRadius;
            if (computedBorderRadius != null && computedBorderRadius.hasRoundedBorders()) {
                ComputedBorderRadius computedBorderRadius2 = this.computedBorderRadius;
                if ((computedBorderRadius2 == null || computedBorderRadius2.isUniform()) ? false : true) {
                    Path path2 = this.backgroundRenderPath;
                    if (path2 == null) {
                        path2 = new Path();
                    }
                    this.backgroundRenderPath = path2;
                    Path path3 = this.backgroundRenderPath;
                    if (path3 != null) {
                        path3.reset();
                    }
                }
            }
            if (hasBorder) {
                BorderRadiusStyle borderRadiusStyle2 = this.borderRadius;
                if (borderRadiusStyle2 != null && borderRadiusStyle2.hasRoundedBorders()) {
                    this.backgroundRect.left += this.pathAdjustment;
                    this.backgroundRect.top += this.pathAdjustment;
                    this.backgroundRect.right -= this.pathAdjustment;
                    this.backgroundRect.bottom -= this.pathAdjustment;
                }
            }
            BorderRadiusStyle borderRadiusStyle3 = this.borderRadius;
            if (borderRadiusStyle3 != null && borderRadiusStyle3.hasRoundedBorders()) {
                ComputedBorderRadius computedBorderRadius3 = this.computedBorderRadius;
                if ((computedBorderRadius3 != null && computedBorderRadius3.isUniform()) || (path = this.backgroundRenderPath) == null) {
                    return;
                }
                RectF rectF5 = this.backgroundRect;
                ComputedBorderRadius computedBorderRadius4 = this.computedBorderRadius;
                float fDpToPx2 = (computedBorderRadius4 == null || (topLeft2 = computedBorderRadius4.getTopLeft()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topLeft2.getHorizontal());
                ComputedBorderRadius computedBorderRadius5 = this.computedBorderRadius;
                float fDpToPx3 = (computedBorderRadius5 == null || (topLeft = computedBorderRadius5.getTopLeft()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topLeft.getVertical());
                ComputedBorderRadius computedBorderRadius6 = this.computedBorderRadius;
                float fDpToPx4 = (computedBorderRadius6 == null || (topRight2 = computedBorderRadius6.getTopRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topRight2.getHorizontal());
                ComputedBorderRadius computedBorderRadius7 = this.computedBorderRadius;
                float fDpToPx5 = (computedBorderRadius7 == null || (topRight = computedBorderRadius7.getTopRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topRight.getVertical());
                ComputedBorderRadius computedBorderRadius8 = this.computedBorderRadius;
                float fDpToPx6 = (computedBorderRadius8 == null || (bottomRight2 = computedBorderRadius8.getBottomRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(bottomRight2.getHorizontal());
                ComputedBorderRadius computedBorderRadius9 = this.computedBorderRadius;
                float fDpToPx7 = (computedBorderRadius9 == null || (bottomRight = computedBorderRadius9.getBottomRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(bottomRight.getVertical());
                ComputedBorderRadius computedBorderRadius10 = this.computedBorderRadius;
                float fDpToPx8 = (computedBorderRadius10 == null || (bottomLeft2 = computedBorderRadius10.getBottomLeft()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(bottomLeft2.getHorizontal());
                ComputedBorderRadius computedBorderRadius11 = this.computedBorderRadius;
                if (computedBorderRadius11 != null && (bottomLeft = computedBorderRadius11.getBottomLeft()) != null) {
                    fDpToPx = PixelUtil.INSTANCE.dpToPx(bottomLeft.getVertical());
                }
                path.addRoundRect(rectF5, new float[]{fDpToPx2, fDpToPx3, fDpToPx4, fDpToPx5, fDpToPx6, fDpToPx7, fDpToPx8, fDpToPx}, Path.Direction.CW);
            }
        }
    }
}
