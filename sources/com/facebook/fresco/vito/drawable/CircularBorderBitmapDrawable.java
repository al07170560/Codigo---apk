package com.facebook.fresco.vito.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.drawable.DrawableUtils;
import com.facebook.fresco.vito.options.BorderOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircularBorderBitmapDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\rH\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/facebook/fresco/vito/drawable/CircularBorderBitmapDrawable;", "Landroid/graphics/drawable/BitmapDrawable;", UriUtil.LOCAL_RESOURCE_SCHEME, "Landroid/content/res/Resources;", "bitmap", "Landroid/graphics/Bitmap;", "borderOptions", "Lcom/facebook/fresco/vito/options/BorderOptions;", "<init>", "(Landroid/content/res/Resources;Landroid/graphics/Bitmap;Lcom/facebook/fresco/vito/options/BorderOptions;)V", "borderPaint", "Landroid/graphics/Paint;", "radius", "", "_alpha", "draw", "", "canvas", "Landroid/graphics/Canvas;", "onBoundsChange", "bounds", "Landroid/graphics/Rect;", "border", "getBorder", "()Lcom/facebook/fresco/vito/options/BorderOptions;", "setBorder", "(Lcom/facebook/fresco/vito/options/BorderOptions;)V", "setAlpha", "alpha", "ensureBorderPaint", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CircularBorderBitmapDrawable extends BitmapDrawable {
    private int _alpha;
    private BorderOptions borderOptions;
    private final Paint borderPaint;
    private int radius;

    public /* synthetic */ CircularBorderBitmapDrawable(Resources resources, Bitmap bitmap, BorderOptions borderOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(resources, bitmap, (i & 4) != 0 ? null : borderOptions);
    }

    public CircularBorderBitmapDrawable(Resources res, Bitmap bitmap, BorderOptions borderOptions) {
        super(res, bitmap);
        this.borderOptions = borderOptions;
        this.borderPaint = new Paint(1);
        this._alpha = 255;
        this.borderPaint.setStyle(Paint.Style.STROKE);
        ensureBorderPaint();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.radius == 0) {
            return;
        }
        BorderOptions border = this.borderOptions;
        if (border == null || border.padding < 0.0f || border.width < 0.0f) {
            super.draw(canvas);
            return;
        }
        float widthReduction = border.scaleDownInsideBorders ? border.width + border.padding : border.padding;
        if (widthReduction > this.radius) {
            return;
        }
        float centerX = getBounds().exactCenterX();
        float centerY = getBounds().exactCenterY();
        if (widthReduction > 0.0f) {
            float scale = (this.radius - widthReduction) / this.radius;
            canvas.save();
            canvas.scale(scale, scale, centerX, centerY);
            super.draw(canvas);
            canvas.restore();
        } else {
            super.draw(canvas);
        }
        if (border.width > 0.0f) {
            canvas.drawCircle(centerX, centerY, this.radius - (border.width / 2.0f), this.borderPaint);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.radius = Math.min(bounds.width(), bounds.height()) / 2;
    }

    /* JADX INFO: renamed from: getBorder, reason: from getter */
    public final BorderOptions getBorderOptions() {
        return this.borderOptions;
    }

    public final void setBorder(BorderOptions borderOptions) {
        if (this.borderOptions == null || !Intrinsics.areEqual(this.borderOptions, borderOptions)) {
            this.borderOptions = borderOptions;
            ensureBorderPaint();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        super.setAlpha(alpha);
        this._alpha = alpha;
        ensureBorderPaint();
    }

    private final void ensureBorderPaint() {
        BorderOptions options = this.borderOptions;
        if (options != null) {
            this.borderPaint.setStrokeWidth(options.width);
            this.borderPaint.setColor(DrawableUtils.multiplyColorAlpha(options.color, this._alpha));
        }
    }
}
