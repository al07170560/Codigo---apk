package com.facebook.react.uimanager.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.FloatUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.style.BackgroundImageLayer;
import com.facebook.react.uimanager.style.BackgroundPosition;
import com.facebook.react.uimanager.style.BackgroundRepeat;
import com.facebook.react.uimanager.style.BackgroundRepeatKeyword;
import com.facebook.react.uimanager.style.BackgroundSize;
import com.facebook.react.uimanager.style.BorderInsets;
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.facebook.react.uimanager.style.CornerRadii;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundImageDrawable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u0002002\u0006\u00102\u001a\u000203H\u0014J\u0010\u00104\u001a\u0002002\u0006\u00105\u001a\u000206H\u0016J\u0012\u00107\u001a\u0002002\b\u00108\u001a\u0004\u0018\u000109H\u0016J\b\u0010:\u001a\u000206H\u0017J\u0010\u0010;\u001a\u0002002\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020\u0017H\u0002J\u0018\u0010?\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u0017H\u0002J\b\u0010B\u001a\u000200H\u0002J\u0018\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020DH\u0002JH\u0010H\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0I2\u0006\u0010J\u001a\u00020D2\u0006\u0010K\u001a\u00020D2\u0006\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020D2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010N\u001a\u0004\u0018\u00010)H\u0002J.\u0010O\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0I2\u0006\u0010P\u001a\u00020D2\u0006\u0010Q\u001a\u00020D2\b\u0010R\u001a\u0004\u0018\u00010%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R4\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R4\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R4\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/facebook/react/uimanager/drawable/BackgroundImageDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", ViewProps.BORDER_RADIUS, "Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "borderInsets", "Lcom/facebook/react/uimanager/style/BorderInsets;", "<init>", "(Landroid/content/Context;Lcom/facebook/react/uimanager/style/BorderRadiusStyle;Lcom/facebook/react/uimanager/style/BorderInsets;)V", "getBorderRadius", "()Lcom/facebook/react/uimanager/style/BorderRadiusStyle;", "setBorderRadius", "(Lcom/facebook/react/uimanager/style/BorderRadiusStyle;)V", "getBorderInsets", "()Lcom/facebook/react/uimanager/style/BorderInsets;", "setBorderInsets", "(Lcom/facebook/react/uimanager/style/BorderInsets;)V", "needUpdatePath", "", "backgroundImageClipPath", "Landroid/graphics/Path;", "backgroundPositioningArea", "Landroid/graphics/RectF;", "backgroundPaintingArea", "value", "", "Lcom/facebook/react/uimanager/style/BackgroundImageLayer;", "backgroundImageLayers", "getBackgroundImageLayers", "()Ljava/util/List;", "setBackgroundImageLayers", "(Ljava/util/List;)V", "Lcom/facebook/react/uimanager/style/BackgroundSize;", ViewProps.BACKGROUND_SIZE, "getBackgroundSize", "setBackgroundSize", "Lcom/facebook/react/uimanager/style/BackgroundPosition;", ViewProps.BACKGROUND_POSITION, "getBackgroundPosition", "setBackgroundPosition", "Lcom/facebook/react/uimanager/style/BackgroundRepeat;", ViewProps.BACKGROUND_REPEAT, "getBackgroundRepeat", "setBackgroundRepeat", "backgroundPaint", "Landroid/graphics/Paint;", "invalidateSelf", "", "onBoundsChange", "bounds", "Landroid/graphics/Rect;", "setAlpha", "alpha", "", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "draw", "canvas", "Landroid/graphics/Canvas;", "computeBorderInsets", "hasInvalidDimensions", "positioningArea", "paintingArea", "updatePath", "positionToPixels", "", "lengthPercentage", "Lcom/facebook/react/uimanager/LengthPercentage;", "availableSpace", "calculateBackgroundImageSize", "Lkotlin/Pair;", "containerWidth", "containerHeight", "imageWidth", "imageHeight", "repeat", "calculateBackgroundPosition", "tileWidth", "tileHeight", ViewProps.POSITION, "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BackgroundImageDrawable extends Drawable {
    private Path backgroundImageClipPath;
    private List<BackgroundImageLayer> backgroundImageLayers;
    private final Paint backgroundPaint;
    private RectF backgroundPaintingArea;
    private List<BackgroundPosition> backgroundPosition;
    private RectF backgroundPositioningArea;
    private List<BackgroundRepeat> backgroundRepeat;
    private List<? extends BackgroundSize> backgroundSize;
    private BorderInsets borderInsets;
    private BorderRadiusStyle borderRadius;
    private final Context context;
    private boolean needUpdatePath;

    public /* synthetic */ BackgroundImageDrawable(Context context, BorderRadiusStyle borderRadiusStyle, BorderInsets borderInsets, int i, DefaultConstructorMarker defaultConstructorMarker) {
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

    public BackgroundImageDrawable(Context context, BorderRadiusStyle borderRadius, BorderInsets borderInsets) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.borderRadius = borderRadius;
        this.borderInsets = borderInsets;
        this.needUpdatePath = true;
        Paint $this$backgroundPaint_u24lambda_u240 = new Paint(1);
        $this$backgroundPaint_u24lambda_u240.setStyle(Paint.Style.FILL);
        this.backgroundPaint = $this$backgroundPaint_u24lambda_u240;
    }

    public final List<BackgroundImageLayer> getBackgroundImageLayers() {
        return this.backgroundImageLayers;
    }

    public final void setBackgroundImageLayers(List<BackgroundImageLayer> list) {
        if (!Intrinsics.areEqual(this.backgroundImageLayers, list)) {
            this.backgroundImageLayers = list;
            invalidateSelf();
        }
    }

    public final List<BackgroundSize> getBackgroundSize() {
        return this.backgroundSize;
    }

    public final void setBackgroundSize(List<? extends BackgroundSize> list) {
        if (!Intrinsics.areEqual(this.backgroundSize, list)) {
            this.backgroundSize = list;
            invalidateSelf();
        }
    }

    public final List<BackgroundPosition> getBackgroundPosition() {
        return this.backgroundPosition;
    }

    public final void setBackgroundPosition(List<BackgroundPosition> list) {
        if (!Intrinsics.areEqual(this.backgroundPosition, list)) {
            this.backgroundPosition = list;
            invalidateSelf();
        }
    }

    public final List<BackgroundRepeat> getBackgroundRepeat() {
        return this.backgroundRepeat;
    }

    public final void setBackgroundRepeat(List<BackgroundRepeat> list) {
        if (!Intrinsics.areEqual(this.backgroundRepeat, list)) {
            this.backgroundRepeat = list;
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
        this.backgroundPaint.setAlpha(alpha);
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

    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        RectF rectF;
        BackgroundSize size;
        BackgroundRepeat repeat;
        RectF backgroundPositioningArea;
        List<BackgroundImageLayer> list;
        BackgroundRepeatKeyword repeatX;
        float roundedTileWidth;
        int xTilesCount;
        BackgroundRepeatKeyword y;
        float ySpacing;
        float tileWidth;
        int tilesAfterY;
        int yTilesCount;
        float roundedTileHeight;
        float availableWidthForCenterImages;
        BackgroundImageDrawable backgroundImageDrawable = this;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        if (backgroundImageDrawable.backgroundImageLayers != null) {
            List<BackgroundImageLayer> list2 = backgroundImageDrawable.backgroundImageLayers;
            if (list2 != null) {
                z = list2.isEmpty();
            }
            if (z) {
                return;
            }
            backgroundImageDrawable.updatePath();
            RectF backgroundPaintingArea = backgroundImageDrawable.backgroundPaintingArea;
            if (backgroundPaintingArea == null || (rectF = backgroundImageDrawable.backgroundPositioningArea) == null) {
                return;
            }
            RectF backgroundPositioningArea2 = rectF;
            if (backgroundImageDrawable.hasInvalidDimensions(backgroundPositioningArea2, backgroundPaintingArea)) {
                return;
            }
            canvas2.save();
            Path it = backgroundImageDrawable.backgroundImageClipPath;
            if (it != null) {
                canvas2.clipPath(it);
            }
            List<BackgroundImageLayer> list3 = backgroundImageDrawable.backgroundImageLayers;
            if (list3 != null) {
                List<BackgroundImageLayer> list4 = list3;
                int i = 0;
                int size2 = list4.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int index = size2;
                        int i2 = size2 - 1;
                        BackgroundImageLayer backgroundImageLayer = list4.get(index);
                        List<? extends BackgroundSize> list5 = backgroundImageDrawable.backgroundSize;
                        BackgroundPosition position = null;
                        if (list5 == null) {
                            size = null;
                        } else {
                            if (list5.isEmpty()) {
                                list5 = null;
                            }
                            if (list5 != null) {
                                size = (BackgroundSize) CollectionsKt.getOrNull(list5, index % list5.size());
                            } else {
                                size = null;
                            }
                        }
                        List<BackgroundRepeat> list6 = backgroundImageDrawable.backgroundRepeat;
                        if (list6 == null) {
                            repeat = null;
                        } else {
                            if (list6.isEmpty()) {
                                list6 = null;
                            }
                            if (list6 != null) {
                                repeat = (BackgroundRepeat) CollectionsKt.getOrNull(list6, index % list6.size());
                            } else {
                                repeat = null;
                            }
                        }
                        List<BackgroundPosition> list7 = backgroundImageDrawable.backgroundPosition;
                        if (list7 != null) {
                            if (list7.isEmpty()) {
                                list7 = null;
                            }
                            if (list7 != null) {
                                position = (BackgroundPosition) CollectionsKt.getOrNull(list7, index % list7.size());
                            }
                        }
                        BackgroundPosition position2 = position;
                        Pair<Float, Float> pairCalculateBackgroundImageSize = backgroundImageDrawable.calculateBackgroundImageSize(backgroundPositioningArea2.width(), backgroundPositioningArea2.height(), backgroundPositioningArea2.width(), backgroundPositioningArea2.height(), size, repeat);
                        BackgroundRepeat repeat2 = repeat;
                        BackgroundImageDrawable backgroundImageDrawable2 = backgroundImageDrawable;
                        float tileWidth2 = pairCalculateBackgroundImageSize.component1().floatValue();
                        float tileHeight = pairCalculateBackgroundImageSize.component2().floatValue();
                        if (tileWidth2 <= 0.0f || tileHeight <= 0.0f) {
                            backgroundPositioningArea = backgroundPositioningArea2;
                            list = list4;
                            i = i;
                        } else {
                            backgroundImageDrawable2.backgroundPaint.setShader(backgroundImageLayer.getShader(tileWidth2, tileHeight));
                            Pair<Float, Float> pairCalculateBackgroundPosition = backgroundImageDrawable2.calculateBackgroundPosition(tileWidth2, tileHeight, position2);
                            float initialX = pairCalculateBackgroundPosition.component1().floatValue();
                            float initialY = pairCalculateBackgroundPosition.component2().floatValue();
                            if (repeat2 == null || (repeatX = repeat2.getX()) == null) {
                                repeatX = BackgroundRepeatKeyword.Repeat;
                            }
                            int xTilesCount2 = 1;
                            float xSpacing = 0.0f;
                            if (repeatX == BackgroundRepeatKeyword.Space) {
                                float widthOfEdgePinnedImages = tileWidth2 * 2.0f;
                                float availableWidthForCenterImages2 = backgroundPaintingArea.width() - widthOfEdgePinnedImages;
                                backgroundPositioningArea = backgroundPositioningArea2;
                                list = list4;
                                float roundedTileWidth2 = (float) Math.rint(tileWidth2);
                                if (roundedTileWidth2 > 0.0f) {
                                    if (availableWidthForCenterImages2 <= 0.0f) {
                                        availableWidthForCenterImages = availableWidthForCenterImages2;
                                        if (FloatUtil.floatsEqual(availableWidthForCenterImages, 0.0f)) {
                                        }
                                    } else {
                                        availableWidthForCenterImages = availableWidthForCenterImages2;
                                    }
                                    i = i;
                                    int centerImagesCount = (int) Math.floor(((float) Math.rint(availableWidthForCenterImages)) / roundedTileWidth2);
                                    float centerImagesWidth = centerImagesCount * tileWidth2;
                                    float totalFreeSpace = availableWidthForCenterImages - centerImagesWidth;
                                    int totalInstances = centerImagesCount + 2;
                                    xSpacing = totalFreeSpace / (totalInstances - 1);
                                    roundedTileWidth = backgroundPaintingArea.left;
                                    xTilesCount = totalInstances;
                                }
                                roundedTileWidth = initialX;
                                xTilesCount = 1;
                            } else {
                                backgroundPositioningArea = backgroundPositioningArea2;
                                list = list4;
                                i = i;
                                if (repeatX == BackgroundRepeatKeyword.Round || repeatX == BackgroundRepeatKeyword.Repeat) {
                                    float roundedTileWidth3 = (float) Math.rint(tileWidth2);
                                    if (roundedTileWidth3 > 0.0f) {
                                        int tilesBeforeX = (int) Math.ceil(((float) Math.rint(initialX)) / roundedTileWidth3);
                                        int tilesAfterX = (int) Math.ceil(((float) Math.rint(backgroundPaintingArea.width() - initialX)) / roundedTileWidth3);
                                        xTilesCount2 = tilesBeforeX + tilesAfterX;
                                        initialX -= tilesBeforeX * tileWidth2;
                                    }
                                    xSpacing = 0.0f;
                                    roundedTileWidth = initialX;
                                    xTilesCount = xTilesCount2;
                                } else {
                                    roundedTileWidth = initialX;
                                    xTilesCount = 1;
                                }
                            }
                            if (repeat2 == null || (y = repeat2.getY()) == null) {
                                y = BackgroundRepeatKeyword.Repeat;
                            }
                            BackgroundRepeatKeyword repeatY = y;
                            if (repeatY == BackgroundRepeatKeyword.Space) {
                                float heightOfEdgePinnedImages = 2.0f * tileHeight;
                                float availableHeightForCenterImages = backgroundPaintingArea.height() - heightOfEdgePinnedImages;
                                ySpacing = 0.0f;
                                tileWidth = tileWidth2;
                                float roundedTileHeight2 = (float) Math.rint(tileHeight);
                                if (roundedTileHeight2 <= 0.0f || (availableHeightForCenterImages <= 0.0f && !FloatUtil.floatsEqual(availableHeightForCenterImages, 0.0f))) {
                                    yTilesCount = 1;
                                    roundedTileHeight = initialY;
                                } else {
                                    int centerImagesCount2 = (int) Math.floor(((float) Math.rint(availableHeightForCenterImages)) / roundedTileHeight2);
                                    float centerImagesHeight = centerImagesCount2 * tileHeight;
                                    float totalFreeSpace2 = availableHeightForCenterImages - centerImagesHeight;
                                    int totalInstances2 = centerImagesCount2 + 2;
                                    int yTilesCount2 = totalInstances2 - 1;
                                    float ySpacing2 = totalFreeSpace2 / yTilesCount2;
                                    roundedTileHeight = backgroundPaintingArea.top;
                                    yTilesCount = totalInstances2;
                                    ySpacing = ySpacing2;
                                }
                            } else {
                                ySpacing = 0.0f;
                                tileWidth = tileWidth2;
                                if (repeatY == BackgroundRepeatKeyword.Round || repeatY == BackgroundRepeatKeyword.Repeat) {
                                    float roundedTileHeight3 = (float) Math.rint(tileHeight);
                                    if (roundedTileHeight3 > 0.0f) {
                                        int tilesBeforeY = (int) Math.ceil(((float) Math.rint(initialY)) / roundedTileHeight3);
                                        int tilesAfterY2 = (int) Math.ceil(((float) Math.rint(backgroundPaintingArea.height() - initialY)) / roundedTileHeight3);
                                        int yTilesCount3 = tilesBeforeY + tilesAfterY2;
                                        tilesAfterY = yTilesCount3;
                                        initialY -= tilesBeforeY * tileHeight;
                                    } else {
                                        tilesAfterY = 1;
                                    }
                                    yTilesCount = tilesAfterY;
                                    roundedTileHeight = initialY;
                                    ySpacing = 0.0f;
                                } else {
                                    roundedTileHeight = initialY;
                                    yTilesCount = 1;
                                }
                            }
                            float translateX = roundedTileWidth;
                            int i3 = 0;
                            while (i3 < xTilesCount) {
                                float translateY = roundedTileHeight;
                                int i4 = 0;
                                while (i4 < yTilesCount) {
                                    canvas2.save();
                                    canvas2.translate(translateX, translateY);
                                    float tileWidth3 = tileWidth;
                                    canvas2.drawRect(0.0f, 0.0f, tileWidth3, tileHeight, backgroundImageDrawable2.backgroundPaint);
                                    canvas.restore();
                                    translateY += tileHeight + ySpacing;
                                    tileWidth = tileWidth3;
                                    i3 = i3;
                                    repeatX = repeatX;
                                    i4++;
                                    translateX = translateX;
                                    canvas2 = canvas;
                                }
                                float translateX2 = translateX;
                                float translateX3 = tileWidth + xSpacing;
                                translateX = translateX3 + translateX2;
                                i3++;
                                canvas2 = canvas;
                            }
                        }
                        if (i2 < 0) {
                            break;
                        }
                        canvas2 = canvas;
                        backgroundImageDrawable = backgroundImageDrawable2;
                        size2 = i2;
                        backgroundPositioningArea2 = backgroundPositioningArea;
                        list4 = list;
                        i = i;
                    }
                }
            }
            canvas.restore();
        }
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

    private final boolean hasInvalidDimensions(RectF positioningArea, RectF paintingArea) {
        return FloatUtil.floatsEqual(positioningArea.width(), 0.0f) || positioningArea.width() < 0.0f || FloatUtil.floatsEqual(positioningArea.height(), 0.0f) || positioningArea.height() < 0.0f || FloatUtil.floatsEqual(paintingArea.width(), 0.0f) || paintingArea.width() < 0.0f || FloatUtil.floatsEqual(paintingArea.height(), 0.0f) || paintingArea.height() < 0.0f;
    }

    private final void updatePath() {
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
            RectF computedBorderInsets = computeBorderInsets();
            this.backgroundPositioningArea = new RectF(getBounds().left + computedBorderInsets.left, getBounds().top + computedBorderInsets.top, getBounds().right - computedBorderInsets.right, getBounds().bottom - computedBorderInsets.bottom);
            this.backgroundPaintingArea = new RectF(getBounds());
            BorderRadiusStyle borderRadiusStyle = this.borderRadius;
            ComputedBorderRadius computedBorderRadius = borderRadiusStyle != null ? borderRadiusStyle.resolve(getLayoutDirection(), this.context, PixelUtil.INSTANCE.pxToDp(getBounds().width()), PixelUtil.INSTANCE.pxToDp(getBounds().height())) : null;
            BorderRadiusStyle borderRadiusStyle2 = this.borderRadius;
            boolean z = borderRadiusStyle2 != null && borderRadiusStyle2.hasRoundedBorders();
            RectF paintingArea = this.backgroundPaintingArea;
            if (!z) {
                if (paintingArea == null) {
                    return;
                }
                this.backgroundImageClipPath = new Path();
                Path path = this.backgroundImageClipPath;
                if (path != null) {
                    path.addRect(paintingArea, Path.Direction.CW);
                    return;
                }
                return;
            }
            if (paintingArea == null) {
                return;
            }
            this.backgroundImageClipPath = new Path();
            Path path2 = this.backgroundImageClipPath;
            if (path2 != null) {
                float fDpToPx = 0.0f;
                float fDpToPx2 = (computedBorderRadius == null || (topLeft2 = computedBorderRadius.getTopLeft()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topLeft2.getHorizontal());
                float fDpToPx3 = (computedBorderRadius == null || (topLeft = computedBorderRadius.getTopLeft()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topLeft.getVertical());
                float fDpToPx4 = (computedBorderRadius == null || (topRight2 = computedBorderRadius.getTopRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topRight2.getHorizontal());
                float fDpToPx5 = (computedBorderRadius == null || (topRight = computedBorderRadius.getTopRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(topRight.getVertical());
                float fDpToPx6 = (computedBorderRadius == null || (bottomRight2 = computedBorderRadius.getBottomRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(bottomRight2.getHorizontal());
                float fDpToPx7 = (computedBorderRadius == null || (bottomRight = computedBorderRadius.getBottomRight()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(bottomRight.getVertical());
                float fDpToPx8 = (computedBorderRadius == null || (bottomLeft2 = computedBorderRadius.getBottomLeft()) == null) ? 0.0f : PixelUtil.INSTANCE.dpToPx(bottomLeft2.getHorizontal());
                if (computedBorderRadius != null && (bottomLeft = computedBorderRadius.getBottomLeft()) != null) {
                    fDpToPx = PixelUtil.INSTANCE.dpToPx(bottomLeft.getVertical());
                }
                path2.addRoundRect(paintingArea, new float[]{fDpToPx2, fDpToPx3, fDpToPx4, fDpToPx5, fDpToPx6, fDpToPx7, fDpToPx8, fDpToPx}, Path.Direction.CW);
            }
        }
    }

    private final float positionToPixels(LengthPercentage lengthPercentage, float availableSpace) {
        if (lengthPercentage.getType() == LengthPercentageType.PERCENT) {
            return lengthPercentage.resolve(availableSpace);
        }
        return PixelUtil.INSTANCE.dpToPx(lengthPercentage.resolve(availableSpace));
    }

    private final Pair<Float, Float> calculateBackgroundImageSize(float containerWidth, float containerHeight, float imageWidth, float imageHeight, BackgroundSize backgroundSize, BackgroundRepeat repeat) {
        float finalWidth = imageWidth;
        float finalHeight = imageHeight;
        if (backgroundSize instanceof BackgroundSize.LengthPercentageAuto) {
            LengthPercentage w = ((BackgroundSize.LengthPercentageAuto) backgroundSize).getLengthPercentage().getX();
            LengthPercentage h = ((BackgroundSize.LengthPercentageAuto) backgroundSize).getLengthPercentage().getY();
            if (w != null && h != null) {
                finalWidth = positionToPixels(w, containerWidth);
                finalHeight = positionToPixels(h, containerHeight);
            }
        }
        if ((repeat != null ? repeat.getX() : null) == BackgroundRepeatKeyword.Round && finalWidth > 0.0f && !FloatUtil.floatsEqual(containerWidth % finalWidth, 0.0f)) {
            float numRepeats = (float) Math.rint(containerWidth / finalWidth);
            if (numRepeats > 0.0f) {
                finalWidth = containerWidth / numRepeats;
            }
        }
        if ((repeat != null ? repeat.getY() : null) == BackgroundRepeatKeyword.Round && finalHeight > 0.0f && !FloatUtil.floatsEqual(containerHeight % finalHeight, 0.0f)) {
            float numRepeats2 = (float) Math.rint(containerHeight / finalHeight);
            if (numRepeats2 > 0.0f) {
                finalHeight = containerHeight / numRepeats2;
            }
        }
        return TuplesKt.to(Float.valueOf(finalWidth), Float.valueOf(finalHeight));
    }

    private final Pair<Float, Float> calculateBackgroundPosition(float tileWidth, float tileHeight, BackgroundPosition position) {
        float fPositionToPixels;
        RectF backgroundPositioningArea = this.backgroundPositioningArea;
        float fPositionToPixels2 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (backgroundPositioningArea == null) {
            return TuplesKt.to(fValueOf, fValueOf);
        }
        float availableSpaceX = backgroundPositioningArea.width() - tileWidth;
        float availableSpaceY = backgroundPositioningArea.height() - tileHeight;
        if ((position != null ? position.getLeft() : null) != null) {
            fPositionToPixels = positionToPixels(position.getLeft(), availableSpaceX);
        } else {
            if ((position != null ? position.getRight() : null) != null) {
                fPositionToPixels = availableSpaceX - positionToPixels(position.getRight(), availableSpaceX);
            } else {
                fPositionToPixels = 0.0f;
            }
        }
        float translateX = fPositionToPixels + backgroundPositioningArea.left;
        if ((position != null ? position.getTop() : null) != null) {
            fPositionToPixels2 = positionToPixels(position.getTop(), availableSpaceY);
        } else {
            if ((position != null ? position.getBottom() : null) != null) {
                fPositionToPixels2 = availableSpaceY - positionToPixels(position.getBottom(), availableSpaceY);
            }
        }
        float translateY = fPositionToPixels2 + backgroundPositioningArea.top;
        return TuplesKt.to(Float.valueOf(translateX), Float.valueOf(translateY));
    }
}
