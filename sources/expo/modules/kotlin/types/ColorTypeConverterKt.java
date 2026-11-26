package expo.modules.kotlin.types;

import android.graphics.Color;
import androidx.core.location.LocationRequestCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ColorTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u001a\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0002\u001a \u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002\u001a(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002\u001a(\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002\u001a\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u001a\u0012\u0010 \u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\" \u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"namedColors", "", "", "", "", "NUM", "rgbCommaSeparated", "Lkotlin/text/Regex;", "rgbSpaceSeparated", "hslCommaSeparated", "hslSpaceSeparated", "hwbPattern", "hex3", "hex4", "hex8", "parseRgbComponent", "value", "parseAlpha", "hueToRgb", ContextChain.TAG_PRODUCT, "q", "t", "hslToColor", "Landroid/graphics/Color;", "h", "s", "l", "a", "hwbToColor", "w", "b", "parseHexColor", "parseCssColorFunction", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ColorTypeConverterKt {
    private static final String NUM = "[-+]?\\d*\\.?\\d+";
    private static final Regex hex3;
    private static final Regex hex4;
    private static final Regex hex8;
    private static final Regex hslCommaSeparated;
    private static final Regex hslSpaceSeparated;
    private static final Regex hwbPattern;
    private static final Map<String, List<Float>> namedColors;
    private static final Regex rgbCommaSeparated;
    private static final Regex rgbSpaceSeparated;

    static {
        Integer numValueOf = Integer.valueOf(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        Map $this$mapValues$iv = MapsKt.mapOf(TuplesKt.to("aliceblue", new Integer[]{240, 248, 255, 255}), TuplesKt.to("antiquewhite", new Integer[]{numValueOf, 235, Integer.valueOf(JfifUtil.MARKER_RST7), 255}), TuplesKt.to("aqua", new Integer[]{0, 255, 255, 255}), TuplesKt.to("aquamarine", new Integer[]{127, 255, 212, 255}), TuplesKt.to("azure", new Integer[]{240, 255, 255, 255}), TuplesKt.to("beige", new Integer[]{245, 245, 220, 255}), TuplesKt.to("bisque", new Integer[]{255, 228, 196, 255}), TuplesKt.to("black", new Integer[]{0, 0, 0, 255}), TuplesKt.to("blanchedalmond", new Integer[]{255, 235, 205, 255}), TuplesKt.to("blue", new Integer[]{0, 0, 255, 255}), TuplesKt.to("blueviolet", new Integer[]{138, 43, 226, 255}), TuplesKt.to("brown", new Integer[]{165, 42, 42, 255}), TuplesKt.to("burlywood", new Integer[]{222, 184, 135, 255}), TuplesKt.to("cadetblue", new Integer[]{95, 158, 160, 255}), TuplesKt.to("chartreuse", new Integer[]{127, 255, 0, 255}), TuplesKt.to("chocolate", new Integer[]{210, 105, 30, 255}), TuplesKt.to("coral", new Integer[]{255, 127, 80, 255}), TuplesKt.to("cornflowerblue", new Integer[]{100, 149, 237, 255}), TuplesKt.to("cornsilk", new Integer[]{255, 248, 220, 255}), TuplesKt.to("crimson", new Integer[]{220, 20, 60, 255}), TuplesKt.to("cyan", new Integer[]{0, 255, 255, 255}), TuplesKt.to("darkblue", new Integer[]{0, 0, 139, 255}), TuplesKt.to("darkcyan", new Integer[]{0, 139, 139, 255}), TuplesKt.to("darkgoldenrod", new Integer[]{184, 134, 11, 255}), TuplesKt.to("darkgray", new Integer[]{169, 169, 169, 255}), TuplesKt.to("darkgreen", new Integer[]{0, 100, 0, 255}), TuplesKt.to("darkgrey", new Integer[]{169, 169, 169, 255}), TuplesKt.to("darkkhaki", new Integer[]{189, 183, 107, 255}), TuplesKt.to("darkmagenta", new Integer[]{139, 0, 139, 255}), TuplesKt.to("darkolivegreen", new Integer[]{85, 107, 47, 255}), TuplesKt.to("darkorange", new Integer[]{255, 140, 0, 255}), TuplesKt.to("darkorchid", new Integer[]{153, 50, 204, 255}), TuplesKt.to("darkred", new Integer[]{139, 0, 0, 255}), TuplesKt.to("darksalmon", new Integer[]{233, 150, 122, 255}), TuplesKt.to("darkseagreen", new Integer[]{143, 188, 143, 255}), TuplesKt.to("darkslateblue", new Integer[]{72, 61, 139, 255}), TuplesKt.to("darkslategray", new Integer[]{47, 79, 79, 255}), TuplesKt.to("darkslategrey", new Integer[]{47, 79, 79, 255}), TuplesKt.to("darkturquoise", new Integer[]{0, 206, 209, 255}), TuplesKt.to("darkviolet", new Integer[]{148, 0, 211, 255}), TuplesKt.to("deeppink", new Integer[]{255, 20, 147, 255}), TuplesKt.to("deepskyblue", new Integer[]{0, 191, 255, 255}), TuplesKt.to("dimgray", new Integer[]{105, 105, 105, 255}), TuplesKt.to("dimgrey", new Integer[]{105, 105, 105, 255}), TuplesKt.to("dodgerblue", new Integer[]{30, 144, 255, 255}), TuplesKt.to("firebrick", new Integer[]{178, 34, 34, 255}), TuplesKt.to("floralwhite", new Integer[]{255, numValueOf, 240, 255}), TuplesKt.to("forestgreen", new Integer[]{34, 139, 34, 255}), TuplesKt.to("fuchsia", new Integer[]{255, 0, 255, 255}), TuplesKt.to("gainsboro", new Integer[]{220, 220, 220, 255}), TuplesKt.to("ghostwhite", new Integer[]{248, 248, 255, 255}), TuplesKt.to("gold", new Integer[]{255, Integer.valueOf(JfifUtil.MARKER_RST7), 0, 255}), TuplesKt.to("goldenrod", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), 165, 32, 255}), TuplesKt.to("gray", new Integer[]{128, 128, 128, 255}), TuplesKt.to("green", new Integer[]{0, 128, 0, 255}), TuplesKt.to("greenyellow", new Integer[]{173, 255, 47, 255}), TuplesKt.to("grey", new Integer[]{128, 128, 128, 255}), TuplesKt.to("honeydew", new Integer[]{240, 255, 240, 255}), TuplesKt.to("hotpink", new Integer[]{255, 105, Integer.valueOf(RotationOptions.ROTATE_180), 255}), TuplesKt.to("indianred", new Integer[]{205, 92, 92, 255}), TuplesKt.to("indigo", new Integer[]{75, 0, 130, 255}), TuplesKt.to("ivory", new Integer[]{255, 255, 240, 255}), TuplesKt.to("khaki", new Integer[]{240, 230, 140, 255}), TuplesKt.to("lavender", new Integer[]{230, 230, numValueOf, 255}), TuplesKt.to("lavenderblush", new Integer[]{255, 240, 245, 255}), TuplesKt.to("lawngreen", new Integer[]{124, 252, 0, 255}), TuplesKt.to("lemonchiffon", new Integer[]{255, numValueOf, 205, 255}), TuplesKt.to("lightblue", new Integer[]{173, Integer.valueOf(JfifUtil.MARKER_SOI), 230, 255}), TuplesKt.to("lightcoral", new Integer[]{240, 128, 128, 255}), TuplesKt.to("lightcyan", new Integer[]{224, 255, 255, 255}), TuplesKt.to("lightgoldenrodyellow", new Integer[]{numValueOf, numValueOf, 210, 255}), TuplesKt.to("lightgray", new Integer[]{211, 211, 211, 255}), TuplesKt.to("lightgreen", new Integer[]{144, 238, 144, 255}), TuplesKt.to("lightgrey", new Integer[]{211, 211, 211, 255}), TuplesKt.to("lightpink", new Integer[]{255, 182, 193, 255}), TuplesKt.to("lightsalmon", new Integer[]{255, 160, 122, 255}), TuplesKt.to("lightseagreen", new Integer[]{32, 178, 170, 255}), TuplesKt.to("lightskyblue", new Integer[]{135, 206, numValueOf, 255}), TuplesKt.to("lightslategray", new Integer[]{119, 136, 153, 255}), TuplesKt.to("lightslategrey", new Integer[]{119, 136, 153, 255}), TuplesKt.to("lightsteelblue", new Integer[]{176, 196, 222, 255}), TuplesKt.to("lightyellow", new Integer[]{255, 255, 224, 255}), TuplesKt.to("lime", new Integer[]{0, 255, 0, 255}), TuplesKt.to("limegreen", new Integer[]{50, 205, 50, 255}), TuplesKt.to("linen", new Integer[]{numValueOf, 240, 230, 255}), TuplesKt.to("magenta", new Integer[]{255, 0, 255, 255}), TuplesKt.to("maroon", new Integer[]{128, 0, 0, 255}), TuplesKt.to("mediumaquamarine", new Integer[]{Integer.valueOf(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY), 205, 170, 255}), TuplesKt.to("mediumblue", new Integer[]{0, 0, 205, 255}), TuplesKt.to("mediumorchid", new Integer[]{186, 85, 211, 255}), TuplesKt.to("mediumpurple", new Integer[]{147, 112, 219, 255}), TuplesKt.to("mediumseagreen", new Integer[]{60, 179, 113, 255}), TuplesKt.to("mediumslateblue", new Integer[]{123, Integer.valueOf(LocationRequestCompat.QUALITY_LOW_POWER), 238, 255}), TuplesKt.to("mediumspringgreen", new Integer[]{0, numValueOf, 154, 255}), TuplesKt.to("mediumturquoise", new Integer[]{72, 209, 204, 255}), TuplesKt.to("mediumvioletred", new Integer[]{199, 21, 133, 255}), TuplesKt.to("midnightblue", new Integer[]{25, 25, 112, 255}), TuplesKt.to("mintcream", new Integer[]{245, 255, numValueOf, 255}), TuplesKt.to("mistyrose", new Integer[]{255, 228, Integer.valueOf(JfifUtil.MARKER_APP1), 255}), TuplesKt.to("moccasin", new Integer[]{255, 228, 181, 255}), TuplesKt.to("navajowhite", new Integer[]{255, 222, 173, 255}), TuplesKt.to("navy", new Integer[]{0, 0, 128, 255}), TuplesKt.to("oldlace", new Integer[]{253, 245, 230, 255}), TuplesKt.to("olive", new Integer[]{128, 128, 0, 255}), TuplesKt.to("olivedrab", new Integer[]{107, 142, 35, 255}), TuplesKt.to("orange", new Integer[]{255, 165, 0, 255}), TuplesKt.to("orangered", new Integer[]{255, 69, 0, 255}), TuplesKt.to("orchid", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), 112, 214, 255}), TuplesKt.to("palegoldenrod", new Integer[]{238, 232, 170, 255}), TuplesKt.to("palegreen", new Integer[]{152, 251, 152, 255}), TuplesKt.to("paleturquoise", new Integer[]{175, 238, 238, 255}), TuplesKt.to("palevioletred", new Integer[]{219, 112, 147, 255}), TuplesKt.to("papayawhip", new Integer[]{255, 239, 213, 255}), TuplesKt.to("peachpuff", new Integer[]{255, Integer.valueOf(JfifUtil.MARKER_SOS), 185, 255}), TuplesKt.to("peru", new Integer[]{205, 133, 63, 255}), TuplesKt.to("pink", new Integer[]{255, Integer.valueOf(JfifUtil.MARKER_SOFn), 203, 255}), TuplesKt.to("plum", new Integer[]{221, 160, 221, 255}), TuplesKt.to("powderblue", new Integer[]{176, 224, 230, 255}), TuplesKt.to("purple", new Integer[]{128, 0, 128, 255}), TuplesKt.to("rebeccapurple", new Integer[]{Integer.valueOf(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY), 51, 153, 255}), TuplesKt.to("red", new Integer[]{255, 0, 0, 255}), TuplesKt.to("rosybrown", new Integer[]{188, 143, 143, 255}), TuplesKt.to("royalblue", new Integer[]{65, 105, Integer.valueOf(JfifUtil.MARKER_APP1), 255}), TuplesKt.to("saddlebrown", new Integer[]{139, 69, 19, 255}), TuplesKt.to("salmon", new Integer[]{numValueOf, 128, 114, 255}), TuplesKt.to("sandybrown", new Integer[]{244, 164, 96, 255}), TuplesKt.to("seagreen", new Integer[]{46, 139, 87, 255}), TuplesKt.to("seashell", new Integer[]{255, 245, 238, 255}), TuplesKt.to("sienna", new Integer[]{160, 82, 45, 255}), TuplesKt.to("silver", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOFn), Integer.valueOf(JfifUtil.MARKER_SOFn), Integer.valueOf(JfifUtil.MARKER_SOFn), 255}), TuplesKt.to("skyblue", new Integer[]{135, 206, 235, 255}), TuplesKt.to("slateblue", new Integer[]{106, 90, 205, 255}), TuplesKt.to("slategray", new Integer[]{112, 128, 144, 255}), TuplesKt.to("slategrey", new Integer[]{112, 128, 144, 255}), TuplesKt.to("snow", new Integer[]{255, numValueOf, numValueOf, 255}), TuplesKt.to("springgreen", new Integer[]{0, 255, 127, 255}), TuplesKt.to("steelblue", new Integer[]{70, 130, Integer.valueOf(RotationOptions.ROTATE_180), 255}), TuplesKt.to("tan", new Integer[]{210, Integer.valueOf(RotationOptions.ROTATE_180), 140, 255}), TuplesKt.to("teal", new Integer[]{0, 128, 128, 255}), TuplesKt.to("thistle", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOI), 191, Integer.valueOf(JfifUtil.MARKER_SOI), 255}), TuplesKt.to("tomato", new Integer[]{255, 99, 71, 255}), TuplesKt.to("transparent", new Integer[]{0, 0, 0, 0}), TuplesKt.to("turquoise", new Integer[]{64, 224, Integer.valueOf(JfifUtil.MARKER_RST0), 255}), TuplesKt.to("violet", new Integer[]{238, 130, 238, 255}), TuplesKt.to("wheat", new Integer[]{245, 222, 179, 255}), TuplesKt.to("white", new Integer[]{255, 255, 255, 255}), TuplesKt.to("whitesmoke", new Integer[]{245, 245, 245, 255}), TuplesKt.to("yellow", new Integer[]{255, 255, 0, 255}), TuplesKt.to("yellowgreen", new Integer[]{154, 205, 50, 255}));
        int $i$f$mapValues = 0;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Object[] value = (Integer[]) ((Map.Entry) element$iv$iv$iv).getValue();
            Collection destination$iv$iv2 = new ArrayList(value.length);
            Map $this$mapValues$iv2 = $this$mapValues$iv;
            int length = value.length;
            int $i$f$mapValues2 = $i$f$mapValues;
            int $i$f$mapValues3 = 0;
            while ($i$f$mapValues3 < length) {
                Object item$iv$iv = value[$i$f$mapValues3];
                int i = length;
                int it = ((Number) item$iv$iv).intValue();
                destination$iv$iv2.add(Float.valueOf(it / 255.0f));
                $i$f$mapValues3++;
                length = i;
            }
            destination$iv$iv.put(key, (List) destination$iv$iv2);
            $this$mapValues$iv = $this$mapValues$iv2;
            $i$f$mapValues = $i$f$mapValues2;
        }
        namedColors = destination$iv$iv;
        rgbCommaSeparated = new Regex("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", RegexOption.IGNORE_CASE);
        rgbSpaceSeparated = new Regex("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", RegexOption.IGNORE_CASE);
        hslCommaSeparated = new Regex("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", RegexOption.IGNORE_CASE);
        hslSpaceSeparated = new Regex("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", RegexOption.IGNORE_CASE);
        hwbPattern = new Regex("hwb\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", RegexOption.IGNORE_CASE);
        hex3 = new Regex("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        hex4 = new Regex("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        hex8 = new Regex("^#([0-9a-fA-F]{8})$");
    }

    private static final float parseRgbComponent(String value) {
        float f;
        if (StringsKt.endsWith$default(value, "%", false, 2, (Object) null)) {
            f = Float.parseFloat(StringsKt.dropLast(value, 1)) / 100.0f;
        } else {
            f = Float.parseFloat(value) / 255.0f;
        }
        return RangesKt.coerceIn(f, 0.0f, 1.0f);
    }

    private static final float parseAlpha(String value) {
        float f;
        if (value == null) {
            return 1.0f;
        }
        if (StringsKt.endsWith$default(value, "%", false, 2, (Object) null)) {
            f = Float.parseFloat(StringsKt.dropLast(value, 1)) / 100.0f;
        } else {
            f = Float.parseFloat(value);
        }
        return RangesKt.coerceIn(f, 0.0f, 1.0f);
    }

    private static final float hueToRgb(float p, float q, float t) {
        float tt;
        if (t < 0.0f) {
            tt = 1.0f + t;
        } else {
            tt = t > 1.0f ? t - 1.0f : t;
        }
        if (tt < 0.16666667f) {
            return ((q - p) * 6.0f * tt) + p;
        }
        if (tt < 0.5f) {
            return q;
        }
        if (tt < 0.6666667f) {
            return p + ((q - p) * (0.6666667f - tt) * 6.0f);
        }
        return p;
    }

    private static final Color hslToColor(float h, float s, float l, float a) {
        float q;
        float r;
        float g;
        float b;
        float hue = (((h % 360.0f) + 360.0f) % 360.0f) / 360.0f;
        if (s == 0.0f) {
            r = l;
            g = l;
            b = l;
        } else {
            if (l < 0.5f) {
                q = (s + 1.0f) * l;
            } else {
                q = (l + s) - (l * s);
            }
            float p = (2.0f * l) - q;
            r = hueToRgb(p, q, hue + 0.33333334f);
            g = hueToRgb(p, q, hue);
            b = hueToRgb(p, q, hue - 0.33333334f);
        }
        return ColorCompat.INSTANCE.valueOf(RangesKt.coerceIn(r, 0.0f, 1.0f), RangesKt.coerceIn(g, 0.0f, 1.0f), RangesKt.coerceIn(b, 0.0f, 1.0f), a);
    }

    private static final Color hwbToColor(float h, float w, float b, float a) {
        float white;
        float black;
        float ww = RangesKt.coerceIn(w, 0.0f, 1.0f);
        float bb = RangesKt.coerceIn(b, 0.0f, 1.0f);
        float sum = ww + bb;
        if (sum > 1.0f) {
            white = ww / sum;
        } else {
            white = ww;
        }
        if (sum > 1.0f) {
            black = bb / sum;
        } else {
            black = bb;
        }
        Color rgb = hslToColor(h, 1.0f, 0.5f, 1.0f);
        float r = (ColorCompat.INSTANCE.red(rgb) * ((1.0f - white) - black)) + white;
        float g = (ColorCompat.INSTANCE.green(rgb) * ((1.0f - white) - black)) + white;
        float bl = (ColorCompat.INSTANCE.blue(rgb) * ((1.0f - white) - black)) + white;
        return ColorCompat.INSTANCE.valueOf(RangesKt.coerceIn(r, 0.0f, 1.0f), RangesKt.coerceIn(g, 0.0f, 1.0f), RangesKt.coerceIn(bl, 0.0f, 1.0f), a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Color parseHexColor(String value) {
        MatchResult match = hex3.matchEntire(value);
        if (match != null) {
            int r = Integer.parseInt(StringsKt.repeat(match.getGroupValues().get(1), 2), CharsKt.checkRadix(16));
            int g = Integer.parseInt(StringsKt.repeat(match.getGroupValues().get(2), 2), CharsKt.checkRadix(16));
            int b = Integer.parseInt(StringsKt.repeat(match.getGroupValues().get(3), 2), CharsKt.checkRadix(16));
            return ColorCompat.INSTANCE.valueOf(r / 255.0f, g / 255.0f, b / 255.0f, 1.0f);
        }
        MatchResult match2 = hex4.matchEntire(value);
        if (match2 != null) {
            int r2 = Integer.parseInt(StringsKt.repeat(match2.getGroupValues().get(1), 2), CharsKt.checkRadix(16));
            int g2 = Integer.parseInt(StringsKt.repeat(match2.getGroupValues().get(2), 2), CharsKt.checkRadix(16));
            int b2 = Integer.parseInt(StringsKt.repeat(match2.getGroupValues().get(3), 2), CharsKt.checkRadix(16));
            int a = Integer.parseInt(StringsKt.repeat(match2.getGroupValues().get(4), 2), CharsKt.checkRadix(16));
            return ColorCompat.INSTANCE.valueOf(r2 / 255.0f, g2 / 255.0f, b2 / 255.0f, a / 255.0f);
        }
        MatchResult match3 = hex8.matchEntire(value);
        if (match3 != null) {
            long hex = Long.parseLong(match3.getGroupValues().get(1), CharsKt.checkRadix(16));
            int r3 = (int) ((hex >> 24) & 255);
            int g3 = (int) ((hex >> 16) & 255);
            int b3 = (int) ((hex >> 8) & 255);
            int a2 = (int) (hex & 255);
            return ColorCompat.INSTANCE.valueOf(r3 / 255.0f, g3 / 255.0f, b3 / 255.0f, a2 / 255.0f);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Color parseCssColorFunction(String value) {
        String trimmed = StringsKt.trim((CharSequence) value).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(trimmed, "toLowerCase(...)");
        MatchResult match = rgbCommaSeparated.matchEntire(trimmed);
        if (match == null) {
            match = rgbSpaceSeparated.matchEntire(trimmed);
        }
        String str = null;
        if (match != null) {
            float r = parseRgbComponent(match.getGroupValues().get(1));
            float g = parseRgbComponent(match.getGroupValues().get(2));
            float b = parseRgbComponent(match.getGroupValues().get(3));
            String str2 = match.getGroupValues().get(4);
            if (!(str2.length() == 0)) {
                str = str2;
            }
            float a = parseAlpha(str);
            return ColorCompat.INSTANCE.valueOf(r, g, b, a);
        }
        MatchResult match2 = hslCommaSeparated.matchEntire(trimmed);
        if (match2 == null) {
            match2 = hslSpaceSeparated.matchEntire(trimmed);
        }
        if (match2 != null) {
            float h = Float.parseFloat(match2.getGroupValues().get(1));
            float s = Float.parseFloat(match2.getGroupValues().get(2)) / 100.0f;
            float l = Float.parseFloat(match2.getGroupValues().get(3)) / 100.0f;
            String str3 = match2.getGroupValues().get(4);
            if (!(str3.length() == 0)) {
                str = str3;
            }
            float a2 = parseAlpha(str);
            return hslToColor(h, RangesKt.coerceIn(s, 0.0f, 1.0f), RangesKt.coerceIn(l, 0.0f, 1.0f), a2);
        }
        MatchResult match3 = hwbPattern.matchEntire(trimmed);
        if (match3 == null) {
            return null;
        }
        float h2 = Float.parseFloat(match3.getGroupValues().get(1));
        float w = Float.parseFloat(match3.getGroupValues().get(2)) / 100.0f;
        float b2 = Float.parseFloat(match3.getGroupValues().get(3)) / 100.0f;
        String str4 = match3.getGroupValues().get(4);
        if (!(str4.length() == 0)) {
            str = str4;
        }
        float a3 = parseAlpha(str);
        return hwbToColor(h2, w, b2, a3);
    }
}
