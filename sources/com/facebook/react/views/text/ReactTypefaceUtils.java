package com.facebook.react.views.text;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ReactTypefaceUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J4\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u0005H\u0007J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u001eJ\u001f\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/facebook/react/views/text/ReactTypefaceUtils;", "", "<init>", "()V", "FONT_WEIGHT_MIN", "", "FONT_WEIGHT_MAX", "parseFontWeight", "fontWeightString", "", "parseFontStyle", "fontStyleString", "parseFontVariant", "fontVariantArray", "Lcom/facebook/react/bridge/ReadableArray;", "applyStyles", "Landroid/graphics/Typeface;", "typeface", "style", "weight", "fontFamilyName", "assetManager", "Landroid/content/res/AssetManager;", "getFontWeightAdjustment", "context", "Landroid/content/Context;", "applyFontWeightAdjustment", "fontWeightAdjustment", "parseFontVariationSettings", ViewProps.FONT_VARIATION_SETTINGS, "parseFontVariationSettings$ReactAndroid", "applyFontVariationSettings", "", "paint", "Landroid/graphics/Paint;", "applyFontVariationSettings$ReactAndroid", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactTypefaceUtils {
    private static final int FONT_WEIGHT_MAX = 1000;
    private static final int FONT_WEIGHT_MIN = 1;
    public static final ReactTypefaceUtils INSTANCE = new ReactTypefaceUtils();

    private ReactTypefaceUtils() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final int parseFontWeight(String fontWeightString) {
        if (fontWeightString != null) {
            switch (fontWeightString.hashCode()) {
                case -1039745817:
                    if (fontWeightString.equals("normal")) {
                        return 400;
                    }
                    break;
                case 48625:
                    if (fontWeightString.equals("100")) {
                        return 100;
                    }
                    break;
                case 49586:
                    if (fontWeightString.equals("200")) {
                        return ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
                    }
                    break;
                case 50547:
                    if (fontWeightString.equals("300")) {
                        return 300;
                    }
                    break;
                case 51508:
                    if (fontWeightString.equals("400")) {
                        return 400;
                    }
                    break;
                case 52469:
                    if (fontWeightString.equals("500")) {
                        return 500;
                    }
                    break;
                case 53430:
                    if (fontWeightString.equals("600")) {
                        return 600;
                    }
                    break;
                case 54391:
                    if (fontWeightString.equals("700")) {
                        return com.facebook.react.common.assets.ReactFontManager.TypefaceStyle.BOLD;
                    }
                    break;
                case 55352:
                    if (fontWeightString.equals("800")) {
                        return 800;
                    }
                    break;
                case 56313:
                    if (fontWeightString.equals("900")) {
                        return 900;
                    }
                    break;
                case 3029637:
                    if (fontWeightString.equals("bold")) {
                        return com.facebook.react.common.assets.ReactFontManager.TypefaceStyle.BOLD;
                    }
                    break;
            }
        }
        return -1;
    }

    @JvmStatic
    public static final int parseFontStyle(String fontStyleString) {
        if (Intrinsics.areEqual(fontStyleString, "italic")) {
            return 2;
        }
        return Intrinsics.areEqual(fontStyleString, "normal") ? 0 : -1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final String parseFontVariant(ReadableArray fontVariantArray) {
        if (fontVariantArray == null || fontVariantArray.size() == 0) {
            return null;
        }
        List features = new ArrayList();
        int size = fontVariantArray.size();
        for (int i = 0; i < size; i++) {
            String fontVariant = fontVariantArray.getString(i);
            if (fontVariant != null) {
                switch (fontVariant.hashCode()) {
                    case -1983120972:
                        if (fontVariant.equals("stylistic-thirteen")) {
                            features.add("'ss13'");
                        }
                        break;
                    case -1933522176:
                        if (fontVariant.equals("stylistic-fifteen")) {
                            features.add("'ss15'");
                        }
                        break;
                    case -1534462052:
                        if (fontVariant.equals("stylistic-eighteen")) {
                            features.add("'ss18'");
                        }
                        break;
                    case -1195362251:
                        if (fontVariant.equals("proportional-nums")) {
                            features.add("'pnum'");
                        }
                        break;
                    case -1061392823:
                        if (fontVariant.equals("lining-nums")) {
                            features.add("'lnum'");
                        }
                        break;
                    case -899039099:
                        if (fontVariant.equals("historical-ligatures")) {
                            features.add("'hlig'");
                        }
                        break;
                    case -771984547:
                        if (fontVariant.equals("tabular-nums")) {
                            features.add("'tnum'");
                        }
                        break;
                    case -672279417:
                        if (fontVariant.equals("discretionary-ligatures")) {
                            features.add("'dlig'");
                        }
                        break;
                    case -659678800:
                        if (fontVariant.equals("oldstyle-nums")) {
                            features.add("'onum'");
                        }
                        break;
                    case 249095901:
                        if (fontVariant.equals("no-contextual")) {
                            features.add("'calt' off");
                        }
                        break;
                    case 273808209:
                        if (fontVariant.equals("contextual")) {
                            features.add("'calt'");
                        }
                        break;
                    case 289909490:
                        if (fontVariant.equals("no-common-ligatures")) {
                            features.add("'liga' off");
                            features.add("'clig' off");
                        }
                        break;
                    case 296506098:
                        if (fontVariant.equals("stylistic-eight")) {
                            features.add("'ss08'");
                        }
                        break;
                    case 309330544:
                        if (fontVariant.equals("stylistic-seven")) {
                            features.add("'ss07'");
                        }
                        break;
                    case 310339585:
                        if (fontVariant.equals("stylistic-three")) {
                            features.add("'ss03'");
                        }
                        break;
                    case 604478526:
                        if (fontVariant.equals("stylistic-eleven")) {
                            features.add("'ss11'");
                        }
                        break;
                    case 915975441:
                        if (fontVariant.equals("no-historical-ligatures")) {
                            features.add("'hlig' off");
                        }
                        break;
                    case 979426287:
                        if (fontVariant.equals("stylistic-five")) {
                            features.add("'ss05'");
                        }
                        break;
                    case 979432035:
                        if (fontVariant.equals("stylistic-four")) {
                            features.add("'ss04'");
                        }
                        break;
                    case 979664367:
                        if (fontVariant.equals("stylistic-nine")) {
                            features.add("'ss09'");
                        }
                        break;
                    case 1001434505:
                        if (fontVariant.equals("stylistic-one")) {
                            features.add("'ss01'");
                        }
                        break;
                    case 1001438213:
                        if (fontVariant.equals("stylistic-six")) {
                            features.add("'ss06'");
                        }
                        break;
                    case 1001439040:
                        if (fontVariant.equals("stylistic-ten")) {
                            features.add("'ss10'");
                        }
                        break;
                    case 1001439599:
                        if (fontVariant.equals("stylistic-two")) {
                            features.add("'ss02'");
                        }
                        break;
                    case 1030714463:
                        if (fontVariant.equals("stylistic-sixteen")) {
                            features.add("'ss16'");
                        }
                        break;
                    case 1044065430:
                        if (fontVariant.equals("stylistic-twelve")) {
                            features.add("'ss12'");
                        }
                        break;
                    case 1044067310:
                        if (fontVariant.equals("stylistic-twenty")) {
                            features.add("'ss20'");
                        }
                        break;
                    case 1082592379:
                        if (fontVariant.equals("no-discretionary-ligatures")) {
                            features.add("'dlig' off");
                        }
                        break;
                    case 1183323111:
                        if (fontVariant.equals("small-caps")) {
                            features.add("'smcp'");
                        }
                        break;
                    case 1223989350:
                        if (fontVariant.equals("common-ligatures")) {
                            features.add("'liga'");
                            features.add("'clig'");
                        }
                        break;
                    case 1463562569:
                        if (fontVariant.equals("stylistic-nineteen")) {
                            features.add("'ss19'");
                        }
                        break;
                    case 1648446397:
                        if (fontVariant.equals("stylistic-fourteen")) {
                            features.add("'ss14'");
                        }
                        break;
                    case 2097122634:
                        if (fontVariant.equals("stylistic-seventeen")) {
                            features.add("'ss17'");
                        }
                        break;
                }
            }
        }
        return CollectionsKt.joinToString$default(features, ", ", null, null, 0, null, null, 62, null);
    }

    @JvmStatic
    public static final Typeface applyStyles(Typeface typeface, int style, int weight, String fontFamilyName, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        com.facebook.react.common.assets.ReactFontManager.TypefaceStyle typefaceStyle = new com.facebook.react.common.assets.ReactFontManager.TypefaceStyle(style, weight);
        if (fontFamilyName == null) {
            return typefaceStyle.apply(typeface == null ? Typeface.DEFAULT : typeface);
        }
        return com.facebook.react.common.assets.ReactFontManager.INSTANCE.getInstance().getTypeface(fontFamilyName, typefaceStyle, assetManager);
    }

    @JvmStatic
    public static final int getFontWeightAdjustment(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 31) {
            return context.getResources().getConfiguration().fontWeightAdjustment;
        }
        return 0;
    }

    @JvmStatic
    public static final Typeface applyFontWeightAdjustment(Typeface typeface, int fontWeightAdjustment) {
        if (Build.VERSION.SDK_INT < 31 || fontWeightAdjustment == 0 || fontWeightAdjustment == Integer.MAX_VALUE) {
            return typeface;
        }
        Typeface baseTypeface = typeface == null ? Typeface.DEFAULT : typeface;
        int adjustedWeight = Math.min(Math.max(baseTypeface.getWeight() + fontWeightAdjustment, 1), 1000);
        boolean italic = (baseTypeface.getStyle() & 2) != 0;
        return Typeface.create(baseTypeface, adjustedWeight, italic);
    }

    public final String parseFontVariationSettings$ReactAndroid(String fontVariationSettings) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        String str = fontVariationSettings;
        if (str == null || str.length() == 0) {
            return fontVariationSettings;
        }
        if (StringsKt.equals(StringsKt.trim((CharSequence) fontVariationSettings).toString(), "normal", true)) {
            return "";
        }
        try {
            FontVariationAxis.fromFontVariationSettings(fontVariationSettings);
            return fontVariationSettings;
        } catch (IllegalArgumentException e) {
            FLog.w(ReactConstants.TAG, "Invalid fontVariationSettings: " + fontVariationSettings);
            return null;
        }
    }

    public final void applyFontVariationSettings$ReactAndroid(Paint paint, String fontVariationSettings) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            paint.setFontVariationSettings(fontVariationSettings);
        } catch (IllegalArgumentException exception) {
            paint.setFontVariationSettings(null);
            FLog.w(ReactConstants.TAG, "Invalid fontVariationSettings: " + fontVariationSettings, exception);
        }
    }
}
