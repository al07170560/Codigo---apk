package com.facebook.fresco.vito.renderer;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import com.facebook.fresco.vito.renderer.util.ColorUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageRenderer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J9\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e*\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0086\bJ-\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e*\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\bJ9\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e*\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0086\bJ3\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0086\bJ)\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\bJ!\u0010\u001f\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0016H\u0086\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lcom/facebook/fresco/vito/renderer/ImageRenderer;", "", "<init>", "()V", "optimizeAlphaHandling", "", "getOptimizeAlphaHandling", "()Z", "setOptimizeAlphaHandling", "(Z)V", "createImageDataModelRenderCommand", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "", "Lcom/facebook/fresco/vito/renderer/RenderCommand;", "model", "Lcom/facebook/fresco/vito/renderer/ImageDataModel;", "shape", "Lcom/facebook/fresco/vito/renderer/Shape;", "paint", "Landroid/graphics/Paint;", "imageTransformation", "Landroid/graphics/Matrix;", "createRenderCommand", "Lcom/facebook/fresco/vito/renderer/BitmapImageDataModel;", "Lcom/facebook/fresco/vito/renderer/ColorIntImageDataModel;", "Lcom/facebook/fresco/vito/renderer/DrawableImageDataModel;", "bitmapRenderCommand", "bitmap", "Landroid/graphics/Bitmap;", "paintRenderCommand", "setBitmap", "shaderTransformation", "renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageRenderer {
    public static final ImageRenderer INSTANCE = new ImageRenderer();
    private static boolean optimizeAlphaHandling;

    private ImageRenderer() {
    }

    public final boolean getOptimizeAlphaHandling() {
        return optimizeAlphaHandling;
    }

    public final void setOptimizeAlphaHandling(boolean z) {
        optimizeAlphaHandling = z;
    }

    public static /* synthetic */ Function1 createImageDataModelRenderCommand$default(ImageRenderer imageRenderer, ImageDataModel imageDataModel, Shape shape, Paint paint, Matrix matrix, int i, Object obj) {
        if ((i & 8) != 0) {
            matrix = null;
        }
        return imageRenderer.createImageDataModelRenderCommand(imageDataModel, shape, paint, matrix);
    }

    public final Function1<Canvas, Unit> createImageDataModelRenderCommand(ImageDataModel model, Shape shape, Paint paint, Matrix imageTransformation) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!(model instanceof BitmapImageDataModel)) {
            if (!(model instanceof ColorIntImageDataModel)) {
                if (!(model instanceof DrawableImageDataModel)) {
                    throw new NoWhenBranchMatchedException();
                }
                DrawableImageDataModel $this$createRenderCommand$iv = (DrawableImageDataModel) model;
                return shape instanceof RectShape ? new C00391($this$createRenderCommand$iv, imageTransformation, shape, paint) : new AnonymousClass2($this$createRenderCommand$iv, paint, imageTransformation, shape);
            }
            paint.setColor(ColorUtils.INSTANCE.multiplyColorAlpha(((ColorIntImageDataModel) model).getColorInt(), paint.getAlpha()));
            return new C00401(shape, paint);
        }
        BitmapImageDataModel $this$createRenderCommand$iv2 = (BitmapImageDataModel) model;
        if (shape instanceof RectShape) {
            Bitmap bitmap$iv$iv = $this$createRenderCommand$iv2.getBitmap();
            return new AnonymousClass1(imageTransformation, bitmap$iv$iv, paint);
        }
        if (shape instanceof CircleShape) {
            if (!$this$createRenderCommand$iv2.getIsBitmapCircular()) {
                Bitmap bitmap$iv$iv2 = $this$createRenderCommand$iv2.getBitmap();
                paint.setShader(new BitmapShader(bitmap$iv$iv2, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
                paint.getShader().setLocalMatrix(imageTransformation);
                return new C00401(shape, paint);
            }
            Bitmap bitmap$iv$iv3 = $this$createRenderCommand$iv2.getBitmap();
            return new AnonymousClass1(imageTransformation, bitmap$iv$iv3, paint);
        }
        Bitmap bitmap$iv$iv4 = $this$createRenderCommand$iv2.getBitmap();
        paint.setShader(new BitmapShader(bitmap$iv$iv4, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        paint.getShader().setLocalMatrix(imageTransformation);
        return new C00401(shape, paint);
    }

    public static /* synthetic */ Function1 createRenderCommand$default(ImageRenderer $this, BitmapImageDataModel $receiver, Shape shape, Paint paint, Matrix imageTransformation, int i, Object obj) {
        if ((i & 4) != 0) {
            imageTransformation = null;
        }
        Intrinsics.checkNotNullParameter($receiver, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!(shape instanceof RectShape)) {
            if (shape instanceof CircleShape) {
                if (!$receiver.getIsBitmapCircular()) {
                    Bitmap bitmap$iv = $receiver.getBitmap();
                    Matrix shaderTransformation$iv = imageTransformation;
                    paint.setShader(new BitmapShader(bitmap$iv, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
                    paint.getShader().setLocalMatrix(shaderTransformation$iv);
                    return new C00401(shape, paint);
                }
                Bitmap bitmap$iv2 = $receiver.getBitmap();
                Matrix imageTransformation$iv = imageTransformation;
                return new AnonymousClass1(imageTransformation$iv, bitmap$iv2, paint);
            }
            Bitmap bitmap$iv3 = $receiver.getBitmap();
            Matrix shaderTransformation$iv2 = imageTransformation;
            paint.setShader(new BitmapShader(bitmap$iv3, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            paint.getShader().setLocalMatrix(shaderTransformation$iv2);
            return new C00401(shape, paint);
        }
        Bitmap bitmap$iv4 = $receiver.getBitmap();
        Matrix imageTransformation$iv2 = imageTransformation;
        return new AnonymousClass1(imageTransformation$iv2, bitmap$iv4, paint);
    }

    public final Function1<Canvas, Unit> createRenderCommand(BitmapImageDataModel $this$createRenderCommand, Shape shape, Paint paint, Matrix imageTransformation) {
        Intrinsics.checkNotNullParameter($this$createRenderCommand, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!(shape instanceof RectShape)) {
            if (shape instanceof CircleShape) {
                if (!$this$createRenderCommand.getIsBitmapCircular()) {
                    Bitmap bitmap$iv = $this$createRenderCommand.getBitmap();
                    paint.setShader(new BitmapShader(bitmap$iv, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
                    paint.getShader().setLocalMatrix(imageTransformation);
                    return new C00401(shape, paint);
                }
                Bitmap bitmap$iv2 = $this$createRenderCommand.getBitmap();
                return new AnonymousClass1(imageTransformation, bitmap$iv2, paint);
            }
            Bitmap bitmap$iv3 = $this$createRenderCommand.getBitmap();
            paint.setShader(new BitmapShader(bitmap$iv3, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            paint.getShader().setLocalMatrix(imageTransformation);
            return new C00401(shape, paint);
        }
        Bitmap bitmap$iv4 = $this$createRenderCommand.getBitmap();
        return new AnonymousClass1(imageTransformation, bitmap$iv4, paint);
    }

    public final Function1<Canvas, Unit> createRenderCommand(ColorIntImageDataModel $this$createRenderCommand, Shape shape, Paint paint) {
        Intrinsics.checkNotNullParameter($this$createRenderCommand, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(paint, "paint");
        paint.setColor(ColorUtils.INSTANCE.multiplyColorAlpha($this$createRenderCommand.getColorInt(), paint.getAlpha()));
        return new C00401(shape, paint);
    }

    public static /* synthetic */ Function1 createRenderCommand$default(ImageRenderer $this, DrawableImageDataModel $receiver, Shape shape, Paint paint, Matrix imageTransformation, int i, Object obj) {
        if ((i & 4) != 0) {
            imageTransformation = null;
        }
        Intrinsics.checkNotNullParameter($receiver, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(paint, "paint");
        return shape instanceof RectShape ? new C00391($receiver, imageTransformation, shape, paint) : new AnonymousClass2($receiver, paint, imageTransformation, shape);
    }

    /* JADX INFO: renamed from: com.facebook.fresco.vito.renderer.ImageRenderer$createRenderCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    public static final class C00391 implements Function1<Canvas, Unit> {
        final /* synthetic */ Matrix $imageTransformation;
        final /* synthetic */ Paint $paint;
        final /* synthetic */ Shape $shape;
        final /* synthetic */ DrawableImageDataModel $this_createRenderCommand;

        public C00391(DrawableImageDataModel drawableImageDataModel, Matrix matrix, Shape shape, Paint paint) {
            this.$this_createRenderCommand = drawableImageDataModel;
            this.$imageTransformation = matrix;
            this.$shape = shape;
            this.$paint = paint;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            invoke2(canvas);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (this.$this_createRenderCommand.getWidth() > 0 && this.$this_createRenderCommand.getHeight() > 0) {
                this.$this_createRenderCommand.getDrawable().setBounds(0, 0, this.$this_createRenderCommand.getWidth(), this.$this_createRenderCommand.getHeight());
                canvas.concat(this.$imageTransformation);
            } else {
                this.$this_createRenderCommand.getDrawable().setBounds((int) ((RectShape) this.$shape).getRect().left, (int) ((RectShape) this.$shape).getRect().top, (int) ((RectShape) this.$shape).getRect().right, (int) ((RectShape) this.$shape).getRect().bottom);
            }
            if (!Intrinsics.areEqual(this.$this_createRenderCommand.getDrawable().getColorFilter(), this.$paint.getColorFilter())) {
                this.$this_createRenderCommand.getDrawable().setColorFilter(this.$paint.getColorFilter());
            }
            int paintAlpha = this.$paint.getAlpha();
            if (!ImageRenderer.INSTANCE.getOptimizeAlphaHandling() || this.$this_createRenderCommand.getDrawable().getAlpha() != paintAlpha) {
                this.$this_createRenderCommand.getDrawable().setAlpha(paintAlpha);
            }
            this.$this_createRenderCommand.getDrawable().draw(canvas);
        }
    }

    public final Function1<Canvas, Unit> createRenderCommand(DrawableImageDataModel $this$createRenderCommand, Shape shape, Paint paint, Matrix imageTransformation) {
        Intrinsics.checkNotNullParameter($this$createRenderCommand, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(paint, "paint");
        return shape instanceof RectShape ? new C00391($this$createRenderCommand, imageTransformation, shape, paint) : new AnonymousClass2($this$createRenderCommand, paint, imageTransformation, shape);
    }

    /* JADX INFO: renamed from: com.facebook.fresco.vito.renderer.ImageRenderer$createRenderCommand$2, reason: invalid class name */
    /* JADX INFO: compiled from: ImageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    public static final class AnonymousClass2 implements Function1<Canvas, Unit> {
        final /* synthetic */ Matrix $imageTransformation;
        final /* synthetic */ Paint $paint;
        final /* synthetic */ Shape $shape;
        final /* synthetic */ DrawableImageDataModel $this_createRenderCommand;

        public AnonymousClass2(DrawableImageDataModel drawableImageDataModel, Paint paint, Matrix matrix, Shape shape) {
            this.$this_createRenderCommand = drawableImageDataModel;
            this.$paint = paint;
            this.$imageTransformation = matrix;
            this.$shape = shape;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            invoke2(canvas);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.$this_createRenderCommand.getDrawable().setBounds(0, 0, this.$this_createRenderCommand.getWidth(), this.$this_createRenderCommand.getHeight());
            if (this.$this_createRenderCommand.getDrawable().getColorFilter() != null) {
                this.$this_createRenderCommand.getDrawable().setColorFilter(null);
            }
            Bitmap bitmap = Bitmap.createBitmap(this.$this_createRenderCommand.getWidth(), this.$this_createRenderCommand.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            this.$this_createRenderCommand.getDrawable().draw(new Canvas(bitmap));
            ImageRenderer imageRenderer = ImageRenderer.INSTANCE;
            Paint $this$setBitmap$iv = this.$paint;
            Matrix shaderTransformation$iv = this.$imageTransformation;
            $this$setBitmap$iv.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            $this$setBitmap$iv.getShader().setLocalMatrix(shaderTransformation$iv);
            this.$shape.draw(canvas, this.$paint);
        }
    }

    /* JADX INFO: renamed from: com.facebook.fresco.vito.renderer.ImageRenderer$bitmapRenderCommand$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    public static final class AnonymousClass1 implements Function1<Canvas, Unit> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Matrix $imageTransformation;
        final /* synthetic */ Paint $paint;

        public AnonymousClass1(Matrix matrix, Bitmap bitmap, Paint paint) {
            this.$imageTransformation = matrix;
            this.$bitmap = bitmap;
            this.$paint = paint;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            invoke2(canvas);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            canvas.concat(this.$imageTransformation);
            canvas.drawBitmap(this.$bitmap, 0.0f, 0.0f, this.$paint);
        }
    }

    public final Function1<Canvas, Unit> bitmapRenderCommand(Paint paint, Bitmap bitmap, Matrix imageTransformation) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new AnonymousClass1(imageTransformation, bitmap, paint);
    }

    /* JADX INFO: renamed from: com.facebook.fresco.vito.renderer.ImageRenderer$paintRenderCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    public static final class C00401 implements Function1<Canvas, Unit> {
        final /* synthetic */ Paint $paint;
        final /* synthetic */ Shape $shape;

        public C00401(Shape shape, Paint paint) {
            this.$shape = shape;
            this.$paint = paint;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            invoke2(canvas);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.$shape.draw(canvas, this.$paint);
        }
    }

    public final Function1<Canvas, Unit> paintRenderCommand(Shape shape, Paint paint) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(paint, "paint");
        return new C00401(shape, paint);
    }

    public static /* synthetic */ Paint setBitmap$default(ImageRenderer $this, Paint $receiver, Bitmap bitmap, Matrix shaderTransformation, int i, Object obj) {
        if ((i & 2) != 0) {
            shaderTransformation = null;
        }
        Intrinsics.checkNotNullParameter($receiver, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        $receiver.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        $receiver.getShader().setLocalMatrix(shaderTransformation);
        return $receiver;
    }

    public final Paint setBitmap(Paint $this$setBitmap, Bitmap bitmap, Matrix shaderTransformation) {
        Intrinsics.checkNotNullParameter($this$setBitmap, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        $this$setBitmap.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        $this$setBitmap.getShader().setLocalMatrix(shaderTransformation);
        return $this$setBitmap;
    }
}
