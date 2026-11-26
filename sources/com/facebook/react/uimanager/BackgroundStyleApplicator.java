package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.drawable.BackgroundDrawable;
import com.facebook.react.uimanager.drawable.BackgroundImageDrawable;
import com.facebook.react.uimanager.drawable.BorderDrawable;
import com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawable;
import com.facebook.react.uimanager.drawable.OutlineDrawable;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawable;
import com.facebook.react.uimanager.style.BackgroundImageLayer;
import com.facebook.react.uimanager.style.BackgroundPosition;
import com.facebook.react.uimanager.style.BackgroundRepeat;
import com.facebook.react.uimanager.style.BackgroundSize;
import com.facebook.react.uimanager.style.BorderInsets;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.BoxShadow;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.facebook.react.uimanager.style.CornerRadii;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.style.OutlineStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BackgroundStyleApplicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0007J%\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\rH\u0001¢\u0006\u0002\b\u0012J%\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\rH\u0001¢\u0006\u0002\b\u0016J%\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\rH\u0001¢\u0006\u0002\b\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u001cJ'\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0002\u0010\"J\u001f\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0007¢\u0006\u0002\u0010$J)\u0010%\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010&J\u001f\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0007¢\u0006\u0002\u0010(J\"\u0010)\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0007J\u001a\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+H\u0007J\u001a\u0010/\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u000101H\u0007J\u0012\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J!\u00103\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u00104\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\nJ\u0017\u00105\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u001cJ\u0018\u00106\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00107\u001a\u00020!H\u0007J\u0015\u00108\u001a\u0004\u0018\u00010!2\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u00109J\u001a\u0010:\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010<H\u0007J\u0010\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010>\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!H\u0007J\u0015\u0010?\u001a\u0004\u0018\u00010!2\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u00109J\u001e\u0010@\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\rH\u0007J\u001a\u0010@\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010CH\u0007J\u001a\u0010D\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010FH\u0007J\u0018\u0010G\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010H\u001a\u00020IH\u0007J\u001d\u0010J\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010K\u001a\u00020LH\u0000¢\u0006\u0002\bMJ(\u0010N\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010H\u001a\u00020I2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010PH\u0007J.\u0010Q\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010H\u001a\u00020I2\u0006\u0010R\u001a\u00020S2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050PH\u0002J\u0010\u0010T\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010U\u001a\u00020V2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010X\u001a\u00020Y2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010[\u001a\u00020\\2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010]\u001a\u0004\u0018\u00010\\2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010`\u001a\u00020_2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010a\u001a\u00020b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J!\u0010d\u001a\u00020!2\b\u0010e\u001a\u0004\u0018\u00010!2\b\u0010f\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0002\u0010gJ*\u0010h\u001a\u00020S2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010i\u001a\u00020V2\u0006\u0010j\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¨\u0006m"}, d2 = {"Lcom/facebook/react/uimanager/BackgroundStyleApplicator;", "", "<init>", "()V", "setBackgroundColor", "", "view", "Landroid/view/View;", "color", "", "(Landroid/view/View;Ljava/lang/Integer;)V", "setBackgroundImage", "backgroundImageLayers", "", "Lcom/facebook/react/uimanager/style/BackgroundImageLayer;", "setBackgroundSize", "backgroundSizes", "Lcom/facebook/react/uimanager/style/BackgroundSize;", "setBackgroundSize$ReactAndroid", "setBackgroundPosition", "backgroundPositions", "Lcom/facebook/react/uimanager/style/BackgroundPosition;", "setBackgroundPosition$ReactAndroid", "setBackgroundRepeat", "backgroundRepeats", "Lcom/facebook/react/uimanager/style/BackgroundRepeat;", "setBackgroundRepeat$ReactAndroid", "getBackgroundColor", "(Landroid/view/View;)Ljava/lang/Integer;", "setBorderWidth", "edge", "Lcom/facebook/react/uimanager/style/LogicalEdge;", ViewProps.WIDTH, "", "(Landroid/view/View;Lcom/facebook/react/uimanager/style/LogicalEdge;Ljava/lang/Float;)V", "getBorderWidth", "(Landroid/view/View;Lcom/facebook/react/uimanager/style/LogicalEdge;)Ljava/lang/Float;", "setBorderColor", "(Landroid/view/View;Lcom/facebook/react/uimanager/style/LogicalEdge;Ljava/lang/Integer;)V", "getBorderColor", "(Landroid/view/View;Lcom/facebook/react/uimanager/style/LogicalEdge;)Ljava/lang/Integer;", "setBorderRadius", "corner", "Lcom/facebook/react/uimanager/style/BorderRadiusProp;", "radius", "Lcom/facebook/react/uimanager/LengthPercentage;", "getBorderRadius", "setBorderStyle", "borderStyle", "Lcom/facebook/react/uimanager/style/BorderStyle;", "getBorderStyle", "setOutlineColor", ViewProps.OUTLINE_COLOR, "getOutlineColor", "setOutlineOffset", ViewProps.OUTLINE_OFFSET, "getOutlineOffset", "(Landroid/view/View;)Ljava/lang/Float;", "setOutlineStyle", ViewProps.OUTLINE_STYLE, "Lcom/facebook/react/uimanager/style/OutlineStyle;", "getOutlineStyle", "setOutlineWidth", "getOutlineWidth", "setBoxShadow", "shadows", "Lcom/facebook/react/uimanager/style/BoxShadow;", "Lcom/facebook/react/bridge/ReadableArray;", "setFeedbackUnderlay", "drawable", "Landroid/graphics/drawable/Drawable;", "clipToPaddingBox", "canvas", "Landroid/graphics/Canvas;", "getPaddingBoxRect", "outRect", "Landroid/graphics/Rect;", "getPaddingBoxRect$ReactAndroid", "clipToPaddingBoxWithAntiAliasing", "drawContent", "Lkotlin/Function0;", "clipWithAntiAliasing", "paddingBoxPath", "Landroid/graphics/Path;", "reset", "ensureCompositeBackgroundDrawable", "Lcom/facebook/react/uimanager/drawable/CompositeBackgroundDrawable;", "getCompositeBackgroundDrawable", "ensureBackgroundDrawable", "Lcom/facebook/react/uimanager/drawable/BackgroundDrawable;", "getBackground", "ensureBackgroundImageDrawable", "Lcom/facebook/react/uimanager/drawable/BackgroundImageDrawable;", "getBackgroundImage", "getBorder", "Lcom/facebook/react/uimanager/drawable/BorderDrawable;", "ensureBorderDrawable", "ensureOutlineDrawable", "Lcom/facebook/react/uimanager/drawable/OutlineDrawable;", "getOutlineDrawable", "getInnerBorderRadius", "computedRadius", ViewProps.BORDER_WIDTH, "(Ljava/lang/Float;Ljava/lang/Float;)F", "createPaddingBoxPath", "composite", "paddingBoxRect", "Landroid/graphics/RectF;", "computedBorderInsets", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BackgroundStyleApplicator {
    public static final BackgroundStyleApplicator INSTANCE = new BackgroundStyleApplicator();

    private BackgroundStyleApplicator() {
    }

    @JvmStatic
    public static final void setBackgroundColor(View view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((color == null || color.intValue() == 0) && !(view.getBackground() instanceof CompositeBackgroundDrawable)) {
            return;
        }
        INSTANCE.ensureBackgroundDrawable(view).setBackgroundColor(color != null ? color.intValue() : 0);
    }

    @JvmStatic
    public static final void setBackgroundImage(View view, List<BackgroundImageLayer> backgroundImageLayers) {
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.ensureBackgroundImageDrawable(view).setBackgroundImageLayers(backgroundImageLayers);
    }

    @JvmStatic
    public static final void setBackgroundSize$ReactAndroid(View view, List<? extends BackgroundSize> backgroundSizes) {
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.ensureBackgroundImageDrawable(view).setBackgroundSize(backgroundSizes);
    }

    @JvmStatic
    public static final void setBackgroundPosition$ReactAndroid(View view, List<BackgroundPosition> backgroundPositions) {
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.ensureBackgroundImageDrawable(view).setBackgroundPosition(backgroundPositions);
    }

    @JvmStatic
    public static final void setBackgroundRepeat$ReactAndroid(View view, List<BackgroundRepeat> backgroundRepeats) {
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.ensureBackgroundImageDrawable(view).setBackgroundRepeat(backgroundRepeats);
    }

    @JvmStatic
    public static final Integer getBackgroundColor(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundDrawable background = INSTANCE.getBackground(view);
        if (background != null) {
            return Integer.valueOf(background.getBackgroundColor());
        }
        return null;
    }

    @JvmStatic
    public static final void setBorderWidth(View view, LogicalEdge edge, Float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(edge, "edge");
        CompositeBackgroundDrawable composite = INSTANCE.ensureCompositeBackgroundDrawable(view);
        BorderInsets borderInsets = composite.getBorderInsets();
        if (borderInsets == null) {
            borderInsets = new BorderInsets();
        }
        composite.setBorderInsets(borderInsets);
        BorderInsets borderInsets2 = composite.getBorderInsets();
        if (borderInsets2 != null) {
            borderInsets2.setBorderWidth(edge, width);
        }
        INSTANCE.ensureBorderDrawable(view).setBorderWidth(edge.toSpacingType(), width != null ? PixelUtil.INSTANCE.dpToPx(width.floatValue()) : Float.NaN);
        BackgroundDrawable background = composite.getBackground();
        if (background != null) {
            background.setBorderInsets(composite.getBorderInsets());
        }
        BackgroundImageDrawable backgroundImage = composite.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.setBorderInsets(composite.getBorderInsets());
        }
        BorderDrawable border = composite.getBorder();
        if (border != null) {
            border.setBorderInsets(composite.getBorderInsets());
        }
        BackgroundDrawable background2 = composite.getBackground();
        if (background2 != null) {
            background2.invalidateSelf();
        }
        BackgroundImageDrawable backgroundImage2 = composite.getBackgroundImage();
        if (backgroundImage2 != null) {
            backgroundImage2.invalidateSelf();
        }
        BorderDrawable border2 = composite.getBorder();
        if (border2 != null) {
            border2.invalidateSelf();
        }
        BorderInsets borderInsets3 = composite.getBorderInsets();
        if (borderInsets3 == null) {
            borderInsets3 = new BorderInsets();
        }
        composite.setBorderInsets(borderInsets3);
        BorderInsets borderInsets4 = composite.getBorderInsets();
        if (borderInsets4 != null) {
            borderInsets4.setBorderWidth(edge, width);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Iterable $this$filterIsInstance$iv = composite.getInnerShadows();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof InsetBoxShadowDrawable) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (InsetBoxShadowDrawable shadow : (List) destination$iv$iv) {
                shadow.setBorderInsets(composite.getBorderInsets());
            }
        }
    }

    @JvmStatic
    public static final Float getBorderWidth(View view, LogicalEdge edge) {
        Spacing borderWidth;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(edge, "edge");
        BorderDrawable border = INSTANCE.getBorder(view);
        Float width = (border == null || (borderWidth = border.getBorderWidth()) == null) ? null : Float.valueOf(borderWidth.getRaw(edge.toSpacingType()));
        if (width == null || Float.isNaN(width.floatValue())) {
            return null;
        }
        return Float.valueOf(PixelUtil.INSTANCE.pxToDp(width.floatValue()));
    }

    @JvmStatic
    public static final void setBorderColor(View view, LogicalEdge edge, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(edge, "edge");
        INSTANCE.ensureBorderDrawable(view).setBorderColor(edge, color);
    }

    @JvmStatic
    public static final Integer getBorderColor(View view, LogicalEdge edge) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(edge, "edge");
        BorderDrawable border = INSTANCE.getBorder(view);
        if (border != null) {
            return Integer.valueOf(border.getBorderColor(edge));
        }
        return null;
    }

    @JvmStatic
    public static final void setBorderRadius(View view, BorderRadiusProp corner, LengthPercentage radius) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(corner, "corner");
        CompositeBackgroundDrawable compositeBackgroundDrawable = INSTANCE.ensureCompositeBackgroundDrawable(view);
        BorderRadiusStyle borderRadius = compositeBackgroundDrawable.getBorderRadius();
        if (borderRadius == null) {
            borderRadius = new BorderRadiusStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }
        compositeBackgroundDrawable.setBorderRadius(borderRadius);
        BorderRadiusStyle borderRadius2 = compositeBackgroundDrawable.getBorderRadius();
        if (borderRadius2 != null) {
            borderRadius2.set(corner, radius);
        }
        if (view instanceof ImageView) {
            INSTANCE.ensureBackgroundDrawable(view);
        }
        BackgroundDrawable background = compositeBackgroundDrawable.getBackground();
        if (background != null) {
            background.setBorderRadius(compositeBackgroundDrawable.getBorderRadius());
        }
        BackgroundImageDrawable backgroundImage = compositeBackgroundDrawable.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.setBorderRadius(compositeBackgroundDrawable.getBorderRadius());
        }
        BorderDrawable border = compositeBackgroundDrawable.getBorder();
        if (border != null) {
            border.setBorderRadius(compositeBackgroundDrawable.getBorderRadius());
        }
        BackgroundDrawable background2 = compositeBackgroundDrawable.getBackground();
        if (background2 != null) {
            background2.invalidateSelf();
        }
        BackgroundImageDrawable backgroundImage2 = compositeBackgroundDrawable.getBackgroundImage();
        if (backgroundImage2 != null) {
            backgroundImage2.invalidateSelf();
        }
        BorderDrawable border2 = compositeBackgroundDrawable.getBorder();
        if (border2 != null) {
            border2.invalidateSelf();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Iterable $this$filterIsInstance$iv = compositeBackgroundDrawable.getOuterShadows();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof OutsetBoxShadowDrawable) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (OutsetBoxShadowDrawable shadow : (List) destination$iv$iv) {
                shadow.setBorderRadius(compositeBackgroundDrawable.getBorderRadius());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Iterable $this$filterIsInstance$iv2 = compositeBackgroundDrawable.getInnerShadows();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
                if (element$iv$iv2 instanceof InsetBoxShadowDrawable) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            for (InsetBoxShadowDrawable shadow2 : (List) destination$iv$iv2) {
                shadow2.setBorderRadius(compositeBackgroundDrawable.getBorderRadius());
            }
        }
        OutlineDrawable outline = compositeBackgroundDrawable.getOutline();
        if (outline != null) {
            outline.setBorderRadius(compositeBackgroundDrawable.getBorderRadius());
        }
        compositeBackgroundDrawable.invalidateSelf();
    }

    @JvmStatic
    public static final LengthPercentage getBorderRadius(View view, BorderRadiusProp corner) {
        BorderRadiusStyle borderRadius;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(corner, "corner");
        CompositeBackgroundDrawable compositeBackgroundDrawable = INSTANCE.getCompositeBackgroundDrawable(view);
        if (compositeBackgroundDrawable == null || (borderRadius = compositeBackgroundDrawable.getBorderRadius()) == null) {
            return null;
        }
        return borderRadius.get(corner);
    }

    @JvmStatic
    public static final void setBorderStyle(View view, BorderStyle borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.ensureBorderDrawable(view).setBorderStyle(borderStyle);
    }

    @JvmStatic
    public static final BorderStyle getBorderStyle(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        BorderDrawable border = INSTANCE.getBorder(view);
        if (border != null) {
            return border.getBorderStyle();
        }
        return null;
    }

    @JvmStatic
    public static final void setOutlineColor(View view, Integer outlineColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outline = INSTANCE.ensureOutlineDrawable(view);
        if (outlineColor != null) {
            outline.setOutlineColor(outlineColor.intValue());
        }
    }

    @JvmStatic
    public static final Integer getOutlineColor(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outlineDrawable = INSTANCE.getOutlineDrawable(view);
        if (outlineDrawable != null) {
            return Integer.valueOf(outlineDrawable.getOutlineColor());
        }
        return null;
    }

    @JvmStatic
    public static final void setOutlineOffset(View view, float outlineOffset) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outline = INSTANCE.ensureOutlineDrawable(view);
        outline.setOutlineOffset(PixelUtil.INSTANCE.dpToPx(outlineOffset));
    }

    public final Float getOutlineOffset(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outlineDrawable = getOutlineDrawable(view);
        if (outlineDrawable != null) {
            return Float.valueOf(outlineDrawable.getOutlineOffset());
        }
        return null;
    }

    @JvmStatic
    public static final void setOutlineStyle(View view, OutlineStyle outlineStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outline = INSTANCE.ensureOutlineDrawable(view);
        if (outlineStyle != null) {
            outline.setOutlineStyle(outlineStyle);
        }
    }

    public final OutlineStyle getOutlineStyle(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outlineDrawable = getOutlineDrawable(view);
        if (outlineDrawable != null) {
            return outlineDrawable.getOutlineStyle();
        }
        return null;
    }

    @JvmStatic
    public static final void setOutlineWidth(View view, float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outline = INSTANCE.ensureOutlineDrawable(view);
        outline.setOutlineWidth(PixelUtil.INSTANCE.dpToPx(width));
    }

    public final Float getOutlineWidth(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OutlineDrawable outlineDrawable = getOutlineDrawable(view);
        if (outlineDrawable != null) {
            return Float.valueOf(outlineDrawable.getOutlineOffset());
        }
        return null;
    }

    @JvmStatic
    public static final void setBoxShadow(View view, List<BoxShadow> shadows) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(shadows, "shadows");
        List innerShadows = new ArrayList();
        List outerShadows = new ArrayList();
        CompositeBackgroundDrawable compositeBackgroundDrawable = INSTANCE.ensureCompositeBackgroundDrawable(view);
        BorderInsets borderInsets = compositeBackgroundDrawable.getBorderInsets();
        BorderRadiusStyle borderRadius = compositeBackgroundDrawable.getBorderRadius();
        for (BoxShadow boxShadow : shadows) {
            float offsetX = boxShadow.getOffsetX();
            float offsetY = boxShadow.getOffsetY();
            Integer color = boxShadow.getColor();
            int color2 = color != null ? color.intValue() : -16777216;
            Float blurRadius = boxShadow.getBlurRadius();
            float blurRadius2 = blurRadius != null ? blurRadius.floatValue() : 0.0f;
            Float spreadDistance = boxShadow.getSpreadDistance();
            float spreadDistance2 = spreadDistance != null ? spreadDistance.floatValue() : 0.0f;
            Boolean inset = boxShadow.getInset();
            boolean inset2 = inset != null ? inset.booleanValue() : false;
            if (inset2 && Build.VERSION.SDK_INT >= 29) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                innerShadows.add(new InsetBoxShadowDrawable(context, color2, offsetX, offsetY, blurRadius2, spreadDistance2, borderInsets, borderRadius));
            } else if (!inset2 && Build.VERSION.SDK_INT >= 28) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                outerShadows.add(new OutsetBoxShadowDrawable(context2, color2, offsetX, offsetY, blurRadius2, spreadDistance2, borderRadius));
            }
        }
        view.setBackground(INSTANCE.ensureCompositeBackgroundDrawable(view).withNewShadows(outerShadows, innerShadows));
    }

    @JvmStatic
    public static final void setBoxShadow(View view, ReadableArray shadows) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (shadows == null) {
            setBoxShadow(view, (List<BoxShadow>) CollectionsKt.emptyList());
            return;
        }
        List shadowStyles = new ArrayList();
        int size = shadows.size();
        for (int i = 0; i < size; i++) {
            BoxShadow.Companion companion = BoxShadow.INSTANCE;
            ReadableMap map = shadows.getMap(i);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BoxShadow boxShadow = companion.parse(map, context);
            if (boxShadow != null) {
                shadowStyles.add(boxShadow);
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        setBoxShadow(view, (List<BoxShadow>) shadowStyles);
    }

    @JvmStatic
    public static final void setFeedbackUnderlay(View view, Drawable drawable) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackground(INSTANCE.ensureCompositeBackgroundDrawable(view).withNewFeedbackUnderlay(drawable));
    }

    @JvmStatic
    public static final void clipToPaddingBox(View view, Canvas canvas) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        clipToPaddingBoxWithAntiAliasing(view, canvas, null);
    }

    public final void getPaddingBoxRect$ReactAndroid(View view, Rect outRect) {
        RectF computedBorderInsets;
        BorderInsets borderInsets;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        CompositeBackgroundDrawable composite = getCompositeBackgroundDrawable(view);
        if (composite == null || (borderInsets = composite.getBorderInsets()) == null) {
            computedBorderInsets = null;
        } else {
            int layoutDirection = composite.getLayoutDirection();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            computedBorderInsets = borderInsets.resolve(layoutDirection, context);
        }
        if (computedBorderInsets == null) {
            outRect.set(0, 0, view.getWidth(), view.getHeight());
            return;
        }
        int left = (int) PixelUtil.INSTANCE.dpToPx(computedBorderInsets.left);
        int top = (int) PixelUtil.INSTANCE.dpToPx(computedBorderInsets.top);
        int right = (int) (view.getWidth() - PixelUtil.INSTANCE.dpToPx(computedBorderInsets.right));
        int bottom = (int) (view.getHeight() - PixelUtil.INSTANCE.dpToPx(computedBorderInsets.bottom));
        outRect.set(left, top, right, bottom);
    }

    @JvmStatic
    public static final void clipToPaddingBoxWithAntiAliasing(View view, Canvas canvas, Function0<Unit> drawContent) {
        RectF computedBorderInsets;
        float fDpToPx;
        float fDpToPx2;
        float fDpToPx3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect drawingRect = new Rect();
        view.getDrawingRect(drawingRect);
        CompositeBackgroundDrawable composite = INSTANCE.getCompositeBackgroundDrawable(view);
        if (composite == null) {
            canvas.clipRect(drawingRect);
            if (drawContent != null) {
                drawContent.invoke();
                return;
            }
            return;
        }
        RectF paddingBoxRect = new RectF();
        BorderInsets borderInsets = composite.getBorderInsets();
        if (borderInsets != null) {
            int layoutDirection = composite.getLayoutDirection();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            computedBorderInsets = borderInsets.resolve(layoutDirection, context);
        } else {
            computedBorderInsets = null;
        }
        float f = composite.getBounds().left;
        float fDpToPx4 = 0.0f;
        if (computedBorderInsets != null) {
            fDpToPx = PixelUtil.INSTANCE.dpToPx(computedBorderInsets.left);
        } else {
            fDpToPx = 0.0f;
        }
        paddingBoxRect.left = f + fDpToPx;
        float f2 = composite.getBounds().top;
        if (computedBorderInsets != null) {
            fDpToPx2 = PixelUtil.INSTANCE.dpToPx(computedBorderInsets.top);
        } else {
            fDpToPx2 = 0.0f;
        }
        paddingBoxRect.top = f2 + fDpToPx2;
        float f3 = composite.getBounds().right;
        if (computedBorderInsets != null) {
            fDpToPx3 = PixelUtil.INSTANCE.dpToPx(computedBorderInsets.right);
        } else {
            fDpToPx3 = 0.0f;
        }
        paddingBoxRect.right = f3 - fDpToPx3;
        float f4 = composite.getBounds().bottom;
        if (computedBorderInsets != null) {
            fDpToPx4 = PixelUtil.INSTANCE.dpToPx(computedBorderInsets.bottom);
        }
        paddingBoxRect.bottom = f4 - fDpToPx4;
        BorderRadiusStyle borderRadius = composite.getBorderRadius();
        boolean z = false;
        if (borderRadius != null && borderRadius.hasRoundedBorders()) {
            z = true;
        }
        if (z) {
            Path paddingBoxPath = INSTANCE.createPaddingBoxPath(view, composite, paddingBoxRect, computedBorderInsets);
            paddingBoxPath.offset(drawingRect.left, drawingRect.top);
            if (Build.VERSION.SDK_INT <= 28 && view.getWidth() > 0 && view.getHeight() > 0 && drawContent != null) {
                INSTANCE.clipWithAntiAliasing(view, canvas, paddingBoxPath, drawContent);
                return;
            }
            canvas.clipPath(paddingBoxPath);
            if (drawContent != null) {
                drawContent.invoke();
                return;
            }
            return;
        }
        paddingBoxRect.offset(drawingRect.left, drawingRect.top);
        canvas.clipRect(paddingBoxRect);
        if (drawContent != null) {
            drawContent.invoke();
        }
    }

    private final void clipWithAntiAliasing(View view, Canvas canvas, Path paddingBoxPath, Function0<Unit> drawContent) {
        int saveCount = canvas.saveLayer(0.0f, 0.0f, view.getWidth(), view.getHeight(), null);
        canvas.clipRect(0, 0, view.getWidth(), view.getHeight());
        drawContent.invoke();
        Paint maskPaint = new Paint(1);
        maskPaint.setStyle(Paint.Style.FILL);
        if (Build.VERSION.SDK_INT >= 28) {
            maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            maskPaint.setColor(0);
            paddingBoxPath.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(paddingBoxPath, maskPaint);
        } else {
            Paint dstInPaint = new Paint();
            dstInPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            int maskSave = canvas.saveLayer(0.0f, 0.0f, view.getWidth(), view.getHeight(), dstInPaint);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            maskPaint.setXfermode(null);
            maskPaint.setColor(-16777216);
            canvas.drawPath(paddingBoxPath, maskPaint);
            canvas.restoreToCount(maskSave);
        }
        canvas.restoreToCount(saveCount);
    }

    @JvmStatic
    public static final void reset(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getBackground() instanceof CompositeBackgroundDrawable) {
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            view.setBackground(((CompositeBackgroundDrawable) background).getOriginalBackground());
        }
    }

    private final CompositeBackgroundDrawable ensureCompositeBackgroundDrawable(View view) {
        if (view.getBackground() instanceof CompositeBackgroundDrawable) {
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            return (CompositeBackgroundDrawable) background;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CompositeBackgroundDrawable compositeDrawable = new CompositeBackgroundDrawable(context, view.getBackground(), null, null, null, null, null, null, null, null, null, 2044, null);
        view.setBackground(compositeDrawable);
        return compositeDrawable;
    }

    private final CompositeBackgroundDrawable getCompositeBackgroundDrawable(View view) {
        Drawable background = view.getBackground();
        if (background instanceof CompositeBackgroundDrawable) {
            return (CompositeBackgroundDrawable) background;
        }
        return null;
    }

    private final BackgroundDrawable ensureBackgroundDrawable(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = ensureCompositeBackgroundDrawable(view);
        BackgroundDrawable background = compositeBackgroundDrawable.getBackground();
        if (background != null) {
            return background;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BackgroundDrawable background2 = new BackgroundDrawable(context, compositeBackgroundDrawable.getBorderRadius(), compositeBackgroundDrawable.getBorderInsets());
        view.setBackground(compositeBackgroundDrawable.withNewBackground(background2));
        return background2;
    }

    private final BackgroundDrawable getBackground(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = getCompositeBackgroundDrawable(view);
        if (compositeBackgroundDrawable != null) {
            return compositeBackgroundDrawable.getBackground();
        }
        return null;
    }

    private final BackgroundImageDrawable ensureBackgroundImageDrawable(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = ensureCompositeBackgroundDrawable(view);
        BackgroundImageDrawable backgroundImage = compositeBackgroundDrawable.getBackgroundImage();
        if (backgroundImage != null) {
            return backgroundImage;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BackgroundImageDrawable backgroundImage2 = new BackgroundImageDrawable(context, compositeBackgroundDrawable.getBorderRadius(), compositeBackgroundDrawable.getBorderInsets());
        view.setBackground(compositeBackgroundDrawable.withNewBackgroundImage(backgroundImage2));
        return backgroundImage2;
    }

    private final BackgroundImageDrawable getBackgroundImage(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = getCompositeBackgroundDrawable(view);
        if (compositeBackgroundDrawable != null) {
            return compositeBackgroundDrawable.getBackgroundImage();
        }
        return null;
    }

    private final BorderDrawable getBorder(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = getCompositeBackgroundDrawable(view);
        if (compositeBackgroundDrawable != null) {
            return compositeBackgroundDrawable.getBorder();
        }
        return null;
    }

    private final BorderDrawable ensureBorderDrawable(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = ensureCompositeBackgroundDrawable(view);
        BorderDrawable border = compositeBackgroundDrawable.getBorder();
        if (border == null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BorderRadiusStyle borderRadius = compositeBackgroundDrawable.getBorderRadius();
            BorderDrawable border2 = new BorderDrawable(context, new Spacing(0.0f), borderRadius, compositeBackgroundDrawable.getBorderInsets(), BorderStyle.SOLID);
            view.setBackground(compositeBackgroundDrawable.withNewBorder(border2));
            return border2;
        }
        return border;
    }

    private final OutlineDrawable ensureOutlineDrawable(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = ensureCompositeBackgroundDrawable(view);
        OutlineDrawable outline = compositeBackgroundDrawable.getOutline();
        if (outline == null) {
            BorderRadiusStyle borderRadius = compositeBackgroundDrawable.getBorderRadius();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            OutlineDrawable outline2 = new OutlineDrawable(context, borderRadius, -16777216, 0.0f, OutlineStyle.SOLID, 0.0f);
            view.setBackground(compositeBackgroundDrawable.withNewOutline(outline2));
            return outline2;
        }
        return outline;
    }

    private final OutlineDrawable getOutlineDrawable(View view) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = getCompositeBackgroundDrawable(view);
        if (compositeBackgroundDrawable != null) {
            return compositeBackgroundDrawable.getOutline();
        }
        return null;
    }

    private final float getInnerBorderRadius(Float computedRadius, Float borderWidth) {
        return RangesKt.coerceAtLeast((computedRadius != null ? computedRadius.floatValue() : 0.0f) - (borderWidth != null ? borderWidth.floatValue() : 0.0f), 0.0f);
    }

    private final Path createPaddingBoxPath(View view, CompositeBackgroundDrawable composite, RectF paddingBoxRect, RectF computedBorderInsets) {
        ComputedBorderRadius computedBorderRadius;
        CornerRadii bottomLeft;
        CornerRadii bottomLeft2;
        CornerRadii bottomRight;
        CornerRadii bottomRight2;
        CornerRadii topRight;
        CornerRadii topRight2;
        CornerRadii topLeft;
        CornerRadii topLeft2;
        BorderRadiusStyle borderRadius = composite.getBorderRadius();
        if (borderRadius != null) {
            int layoutDirection = composite.getLayoutDirection();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            computedBorderRadius = borderRadius.resolve(layoutDirection, context, PixelUtil.toDIPFromPixel(composite.getBounds().width()), PixelUtil.toDIPFromPixel(composite.getBounds().height()));
        } else {
            computedBorderRadius = null;
        }
        Path paddingBoxPath = new Path();
        float innerTopLeftRadiusX = getInnerBorderRadius((computedBorderRadius == null || (topLeft2 = computedBorderRadius.getTopLeft()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(topLeft2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.left)) : null);
        float innerTopLeftRadiusY = getInnerBorderRadius((computedBorderRadius == null || (topLeft = computedBorderRadius.getTopLeft()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(topLeft.getVertical())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.top)) : null);
        float innerTopRightRadiusX = getInnerBorderRadius((computedBorderRadius == null || (topRight2 = computedBorderRadius.getTopRight()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(topRight2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.right)) : null);
        float innerTopRightRadiusY = getInnerBorderRadius((computedBorderRadius == null || (topRight = computedBorderRadius.getTopRight()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(topRight.getVertical())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.top)) : null);
        float innerBottomRightRadiusX = getInnerBorderRadius((computedBorderRadius == null || (bottomRight2 = computedBorderRadius.getBottomRight()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(bottomRight2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.right)) : null);
        float innerBottomRightRadiusY = getInnerBorderRadius((computedBorderRadius == null || (bottomRight = computedBorderRadius.getBottomRight()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(bottomRight.getVertical())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.bottom)) : null);
        float innerBottomLeftRadiusX = getInnerBorderRadius((computedBorderRadius == null || (bottomLeft2 = computedBorderRadius.getBottomLeft()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(bottomLeft2.getHorizontal())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.left)) : null);
        float innerBottomLeftRadiusY = getInnerBorderRadius((computedBorderRadius == null || (bottomLeft = computedBorderRadius.getBottomLeft()) == null) ? null : Float.valueOf(PixelUtil.INSTANCE.dpToPx(bottomLeft.getVertical())), computedBorderInsets != null ? Float.valueOf(PixelUtil.INSTANCE.dpToPx(computedBorderInsets.bottom)) : null);
        paddingBoxPath.addRoundRect(paddingBoxRect, new float[]{innerTopLeftRadiusX, innerTopLeftRadiusY, innerTopRightRadiusX, innerTopRightRadiusY, innerBottomRightRadiusX, innerBottomRightRadiusY, innerBottomLeftRadiusX, innerBottomLeftRadiusY}, Path.Direction.CW);
        return paddingBoxPath;
    }
}
