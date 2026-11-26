package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrientedDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\nH\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/facebook/drawee/drawable/OrientedDrawable;", "Lcom/facebook/drawee/drawable/ForwardingDrawable;", "drawable", "Landroid/graphics/drawable/Drawable;", "rotationAngle", "", "exifOrientation", "<init>", "(Landroid/graphics/drawable/Drawable;II)V", "rotationMatrix", "Landroid/graphics/Matrix;", "getRotationMatrix$annotations", "()V", "tempMatrix", "tempRectF", "Landroid/graphics/RectF;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getIntrinsicWidth", "getIntrinsicHeight", "onBoundsChange", "bounds", "Landroid/graphics/Rect;", "getTransform", ViewProps.TRANSFORM, "drawee_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrientedDrawable extends ForwardingDrawable {
    private final int exifOrientation;
    private final int rotationAngle;
    public final Matrix rotationMatrix;
    private final Matrix tempMatrix;
    private final RectF tempRectF;

    public OrientedDrawable(Drawable drawable, int i) {
        this(drawable, i, 0, 4, null);
    }

    public static /* synthetic */ void getRotationMatrix$annotations() {
    }

    public /* synthetic */ OrientedDrawable(Drawable drawable, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, i, (i3 & 4) != 0 ? 0 : i2);
    }

    public OrientedDrawable(Drawable drawable, int rotationAngle, int exifOrientation) {
        super(drawable);
        this.rotationMatrix = new Matrix();
        this.rotationAngle = rotationAngle - (rotationAngle % 90);
        this.exifOrientation = (exifOrientation < 0 || exifOrientation > 8) ? 0 : exifOrientation;
        this.tempMatrix = new Matrix();
        this.tempRectF = new RectF();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.rotationAngle <= 0 && (this.exifOrientation == 0 || this.exifOrientation == 1)) {
            super.draw(canvas);
            return;
        }
        int saveCount = canvas.save();
        canvas.concat(this.rotationMatrix);
        super.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.exifOrientation == 5 || this.exifOrientation == 7 || this.rotationAngle % RotationOptions.ROTATE_180 != 0) {
            return super.getIntrinsicHeight();
        }
        return super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.exifOrientation == 5 || this.exifOrientation == 7 || this.rotationAngle % RotationOptions.ROTATE_180 != 0) {
            return super.getIntrinsicWidth();
        }
        return super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Drawable underlyingDrawable = getCurrent();
        if (underlyingDrawable == null) {
            return;
        }
        if (this.rotationAngle > 0 || (this.exifOrientation != 0 && this.exifOrientation != 1)) {
            switch (this.exifOrientation) {
                case 2:
                    this.rotationMatrix.setScale(-1.0f, 1.0f);
                    break;
                case 3:
                case 6:
                default:
                    this.rotationMatrix.setRotate(this.rotationAngle, bounds.centerX(), bounds.centerY());
                    break;
                case 4:
                    this.rotationMatrix.setScale(1.0f, -1.0f);
                    break;
                case 5:
                    this.rotationMatrix.setRotate(270.0f, bounds.centerX(), bounds.centerY());
                    this.rotationMatrix.postScale(1.0f, -1.0f);
                    break;
                case 7:
                    this.rotationMatrix.setRotate(270.0f, bounds.centerX(), bounds.centerY());
                    this.rotationMatrix.postScale(-1.0f, 1.0f);
                    break;
            }
            this.tempMatrix.reset();
            this.rotationMatrix.invert(this.tempMatrix);
            this.tempRectF.set(bounds);
            this.tempMatrix.mapRect(this.tempRectF);
            underlyingDrawable.setBounds((int) this.tempRectF.left, (int) this.tempRectF.top, (int) this.tempRectF.right, (int) this.tempRectF.bottom);
            return;
        }
        underlyingDrawable.setBounds(bounds);
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, com.facebook.drawee.drawable.TransformCallback
    public void getTransform(Matrix transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        getParentTransform(transform);
        if (!this.rotationMatrix.isIdentity()) {
            transform.preConcat(this.rotationMatrix);
        }
    }
}
