package com.facebook.react.views.view;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ReactDrawableHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/facebook/react/views/view/ReactDrawableHelper;", "", "<init>", "()V", "resolveOutValue", "Landroid/util/TypedValue;", "createDrawableFromJSDescription", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "drawableDescriptionDict", "Lcom/facebook/react/bridge/ReadableMap;", "getAttrId", "", "attr", "", "getDefaultThemeDrawable", "getRippleDrawable", "Landroid/graphics/drawable/RippleDrawable;", "setRadius", "drawable", "getColor", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/Integer;", "getFallbackColor", "getMask", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactDrawableHelper {
    public static final ReactDrawableHelper INSTANCE = new ReactDrawableHelper();
    private static final TypedValue resolveOutValue = new TypedValue();

    /* JADX INFO: compiled from: ReactDrawableHelper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReactDrawableHelper() {
    }

    @JvmStatic
    public static final Drawable createDrawableFromJSDescription(Context context, ReadableMap drawableDescriptionDict) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawableDescriptionDict, "drawableDescriptionDict");
        String type = drawableDescriptionDict.getString("type");
        if (Intrinsics.areEqual("ThemeAttrAndroid", type)) {
            String attr = drawableDescriptionDict.getString("attribute");
            if (attr == null) {
                throw new JSApplicationIllegalArgumentException("JS description missing 'attribute' field");
            }
            int attrId = INSTANCE.getAttrId(context, attr);
            if (!context.getTheme().resolveAttribute(attrId, resolveOutValue, true)) {
                throw new JSApplicationIllegalArgumentException("Attribute " + attr + " with id " + attrId + " couldn't be resolved into a drawable");
            }
            Drawable drawable = INSTANCE.getDefaultThemeDrawable(context);
            return INSTANCE.setRadius(drawableDescriptionDict, drawable);
        }
        if (Intrinsics.areEqual("RippleAndroid", type)) {
            RippleDrawable rd = INSTANCE.getRippleDrawable(context, drawableDescriptionDict);
            return INSTANCE.setRadius(drawableDescriptionDict, rd);
        }
        throw new JSApplicationIllegalArgumentException("Invalid type for android drawable: " + type);
    }

    private final int getAttrId(Context context, String attr) {
        if (Intrinsics.areEqual("selectableItemBackground", attr)) {
            return R.attr.selectableItemBackground;
        }
        if (Intrinsics.areEqual("selectableItemBackgroundBorderless", attr)) {
            return R.attr.selectableItemBackgroundBorderless;
        }
        return context.getResources().getIdentifier(attr, "attr", "android");
    }

    private final Drawable getDefaultThemeDrawable(Context context) {
        return context.getResources().getDrawable(resolveOutValue.resourceId, context.getTheme());
    }

    private final RippleDrawable getRippleDrawable(Context context, ReadableMap drawableDescriptionDict) {
        Integer resolvedColor = getColor(context, drawableDescriptionDict);
        int color = resolvedColor != null ? resolvedColor.intValue() : getFallbackColor(context);
        if (resolvedColor != null && drawableDescriptionDict.hasKey("alpha") && !drawableDescriptionDict.isNull("alpha")) {
            double alphaFactor = RangesKt.coerceIn(drawableDescriptionDict.getDouble("alpha"), 0.0d, 1.0d);
            int newAlpha = MathKt.roundToInt(((double) Color.alpha(color)) * alphaFactor);
            color = Color.argb(newAlpha, Color.red(color), Color.green(color), Color.blue(color));
        }
        Drawable mask = getMask(drawableDescriptionDict);
        return new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{color}), null, mask);
    }

    private final Drawable setRadius(ReadableMap drawableDescriptionDict, Drawable drawable) {
        if (drawableDescriptionDict.hasKey("rippleRadius") && (drawable instanceof RippleDrawable)) {
            double rippleRadius = drawableDescriptionDict.getDouble("rippleRadius");
            ((RippleDrawable) drawable).setRadius((int) PixelUtil.toPixelFromDIP(rippleRadius));
        }
        return drawable;
    }

    private final Integer getColor(Context context, ReadableMap drawableDescriptionDict) {
        Object rawColor;
        if (drawableDescriptionDict.hasKey("color") && !drawableDescriptionDict.isNull("color")) {
            switch (WhenMappings.$EnumSwitchMapping$0[drawableDescriptionDict.getType("color").ordinal()]) {
                case 1:
                    rawColor = Double.valueOf(drawableDescriptionDict.getDouble("color"));
                    break;
                case 2:
                    rawColor = drawableDescriptionDict.getMap("color");
                    break;
                default:
                    rawColor = null;
                    break;
            }
        } else {
            rawColor = null;
        }
        try {
            return ColorPropConverter.getColor(rawColor, context);
        } catch (JSApplicationCausedNativeException e) {
            FLog.w(ReactConstants.TAG, e, "android_ripple: color resource not found, using colorControlHighlight", new Object[0]);
            return null;
        }
    }

    private final int getFallbackColor(Context context) {
        if (context.getTheme().resolveAttribute(R.attr.colorControlHighlight, resolveOutValue, true)) {
            return context.getResources().getColor(resolveOutValue.resourceId, context.getTheme());
        }
        throw new JSApplicationIllegalArgumentException("Attribute colorControlHighlight couldn't be resolved into a drawable");
    }

    private final Drawable getMask(ReadableMap drawableDescriptionDict) {
        if (!drawableDescriptionDict.hasKey("borderless") || drawableDescriptionDict.isNull("borderless") || !drawableDescriptionDict.getBoolean("borderless")) {
            return new ColorDrawable(-1);
        }
        return null;
    }
}
