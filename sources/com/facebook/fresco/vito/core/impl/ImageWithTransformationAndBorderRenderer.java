package com.facebook.fresco.vito.core.impl;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.fresco.vito.options.BorderOptions;
import com.facebook.fresco.vito.options.RoundingOptions;
import com.facebook.fresco.vito.renderer.ImageDataModel;
import com.facebook.fresco.vito.renderer.ImageRenderer;
import com.facebook.fresco.vito.renderer.Shape;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageWithTransformationAndBorderRenderer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/ImageWithTransformationAndBorderRenderer;", "", "<init>", "()V", "Companion", "core-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageWithTransformationAndBorderRenderer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ImageWithTransformationAndBorderRenderer.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/fresco/vito/core/impl/ImageWithTransformationAndBorderRenderer$Companion;", "", "<init>", "()V", "createRenderCommand", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "", "Lcom/facebook/fresco/vito/renderer/RenderCommand;", "model", "Lcom/facebook/fresco/vito/renderer/ImageDataModel;", "roundingOptions", "Lcom/facebook/fresco/vito/options/RoundingOptions;", "borderOptions", "Lcom/facebook/fresco/vito/options/BorderOptions;", "canvasTransform", "Landroid/graphics/Matrix;", "bounds", "Landroid/graphics/Rect;", "paint", "Landroid/graphics/Paint;", "alpha", "", "core-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ Function1 createRenderCommand$default(Companion companion, ImageDataModel imageDataModel, RoundingOptions roundingOptions, BorderOptions borderOptions, Matrix matrix, Rect rect, Paint paint, int i, int i2, Object obj) {
            int i3;
            if ((i2 & 64) == 0) {
                i3 = i;
            } else {
                i3 = 255;
            }
            return companion.createRenderCommand(imageDataModel, roundingOptions, borderOptions, matrix, rect, paint, i3);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
        public final Function1<Canvas, Unit> createRenderCommand(ImageDataModel model, RoundingOptions roundingOptions, final BorderOptions borderOptions, Matrix canvasTransform, final Rect bounds, Paint paint, final int alpha) {
            Matrix imageTransform;
            Shape imageShape;
            RectF imageRect;
            Shape borderShape;
            RectF $this$createRenderCommand_u24lambda_u240;
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            Intrinsics.checkNotNullParameter(paint, "paint");
            float borderPadding = borderOptions != null ? borderOptions.padding : 0.0f;
            float borderWidth = borderOptions != null ? borderOptions.width : 0.0f;
            boolean hasBorders = borderWidth > 0.0f;
            boolean scaleDownInsideBorders = borderOptions != null ? borderOptions.scaleDownInsideBorders : false;
            RectF layerBounds = new RectF(bounds);
            float cornerRadiusAdjustment = borderWidth + borderPadding;
            if (hasBorders) {
                if (!scaleDownInsideBorders) {
                    if (!(borderPadding == 0.0f)) {
                    }
                    final Function1<Canvas, Unit> function1CreateImageDataModelRenderCommand = ImageRenderer.INSTANCE.createImageDataModelRenderCommand(model, imageShape, paint, imageTransform);
                    if (model.getWidth() > 0 || model.getHeight() <= 0) {
                        imageRect = null;
                    } else {
                        imageRect = new RectF(0.0f, 0.0f, model.getWidth(), model.getHeight());
                        if (imageTransform != null) {
                            imageTransform.mapRect(imageRect);
                        }
                    }
                    if (hasBorders) {
                        float halfBorder = borderWidth / 2.0f;
                        RectF borderBounds = new RectF(layerBounds);
                        borderBounds.inset(halfBorder, halfBorder);
                        borderShape = ShapeCalculator.INSTANCE.getShape(borderBounds, roundingOptions, -halfBorder);
                    } else {
                        borderShape = null;
                    }
                    final RectF imageClipRect = imageRect;
                    final Shape borderShape2 = borderShape;
                    return new Function1() { // from class: com.facebook.fresco.vito.core.impl.ImageWithTransformationAndBorderRenderer$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ImageWithTransformationAndBorderRenderer.Companion.createRenderCommand$lambda$6(bounds, imageClipRect, function1CreateImageDataModelRenderCommand, borderShape2, borderOptions, alpha, (Canvas) obj);
                        }
                    };
                }
                if (scaleDownInsideBorders) {
                    $this$createRenderCommand_u24lambda_u240 = new RectF(layerBounds);
                    $this$createRenderCommand_u24lambda_u240.inset(cornerRadiusAdjustment, cornerRadiusAdjustment);
                } else {
                    $this$createRenderCommand_u24lambda_u240 = new RectF(layerBounds);
                    $this$createRenderCommand_u24lambda_u240.inset(borderWidth, borderWidth);
                }
                Matrix insideBorderTransform = new Matrix();
                insideBorderTransform.setRectToRect(layerBounds, $this$createRenderCommand_u24lambda_u240, Matrix.ScaleToFit.FILL);
                Matrix $this$createRenderCommand_u24lambda_u243 = new Matrix(canvasTransform);
                $this$createRenderCommand_u24lambda_u243.postConcat(insideBorderTransform);
                imageShape = ShapeCalculator.INSTANCE.getShape($this$createRenderCommand_u24lambda_u240, roundingOptions, -cornerRadiusAdjustment);
                imageTransform = $this$createRenderCommand_u24lambda_u243;
                final Function1 function1CreateImageDataModelRenderCommand2 = ImageRenderer.INSTANCE.createImageDataModelRenderCommand(model, imageShape, paint, imageTransform);
                if (model.getWidth() > 0) {
                    imageRect = null;
                } else {
                    imageRect = null;
                }
                if (hasBorders) {
                    float halfBorder2 = borderWidth / 2.0f;
                    RectF borderBounds2 = new RectF(layerBounds);
                    borderBounds2.inset(halfBorder2, halfBorder2);
                    borderShape = ShapeCalculator.INSTANCE.getShape(borderBounds2, roundingOptions, -halfBorder2);
                } else {
                    borderShape = null;
                }
                final RectF imageClipRect2 = imageRect;
                final Shape borderShape3 = borderShape;
                return new Function1() { // from class: com.facebook.fresco.vito.core.impl.ImageWithTransformationAndBorderRenderer$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ImageWithTransformationAndBorderRenderer.Companion.createRenderCommand$lambda$6(bounds, imageClipRect2, function1CreateImageDataModelRenderCommand2, borderShape3, borderOptions, alpha, (Canvas) obj);
                    }
                };
            }
            imageShape = ShapeCalculator.INSTANCE.getShape(layerBounds, roundingOptions, -cornerRadiusAdjustment);
            imageTransform = canvasTransform;
            final Function1 function1CreateImageDataModelRenderCommand3 = ImageRenderer.INSTANCE.createImageDataModelRenderCommand(model, imageShape, paint, imageTransform);
            if (model.getWidth() > 0) {
                imageRect = null;
            } else {
                imageRect = null;
            }
            if (hasBorders) {
                float halfBorder3 = borderWidth / 2.0f;
                RectF borderBounds3 = new RectF(layerBounds);
                borderBounds3.inset(halfBorder3, halfBorder3);
                borderShape = ShapeCalculator.INSTANCE.getShape(borderBounds3, roundingOptions, -halfBorder3);
            } else {
                borderShape = null;
            }
            final RectF imageClipRect3 = imageRect;
            final Shape borderShape4 = borderShape;
            return new Function1() { // from class: com.facebook.fresco.vito.core.impl.ImageWithTransformationAndBorderRenderer$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageWithTransformationAndBorderRenderer.Companion.createRenderCommand$lambda$6(bounds, imageClipRect3, function1CreateImageDataModelRenderCommand3, borderShape4, borderOptions, alpha, (Canvas) obj);
                }
            };
        }

        static final Unit createRenderCommand$lambda$6(Rect $bounds, RectF $imageClipRect, Function1 $imageRenderCommand, Shape $borderShape, BorderOptions $borderOptions, int $alpha, Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            int saveCount = canvas.save();
            canvas.clipRect($bounds);
            if ($imageClipRect != null) {
                canvas.clipRect($imageClipRect);
            }
            $imageRenderCommand.invoke(canvas);
            canvas.restoreToCount(saveCount);
            if ($borderShape != null && $borderOptions != null) {
                BorderRenderer.INSTANCE.renderBorder(canvas, $borderOptions, $borderShape, $alpha);
            }
            return Unit.INSTANCE;
        }
    }
}
