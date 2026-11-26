package com.facebook.imagepipeline.filter;

import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NTSCDampeningFilterUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/facebook/imagepipeline/filter/NTSCDampeningFilterUtil;", "", "<init>", "()V", "process", "", "color", "reductionFactor", "", "DEFAULT_NTSC_REDUCTION_FACTOR", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NTSCDampeningFilterUtil {
    private static final float DEFAULT_NTSC_REDUCTION_FACTOR = 0.4f;
    public static final NTSCDampeningFilterUtil INSTANCE = new NTSCDampeningFilterUtil();

    private NTSCDampeningFilterUtil() {
    }

    public static /* synthetic */ int process$default(int i, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = DEFAULT_NTSC_REDUCTION_FACTOR;
        }
        return process(i, f);
    }

    @JvmStatic
    public static final int process(int color, float reductionFactor) {
        double red = ((double) Color.red(color)) / 255.0d;
        double green = ((double) Color.green(color)) / 255.0d;
        double blue = ((double) Color.blue(color)) / 255.0d;
        double brightness = (0.299d * red) + (0.587d * green) + (0.114d * blue);
        double maxChannel = Math.max(red, Math.max(green, blue));
        if (brightness <= 0.6d && maxChannel <= 0.5d) {
            return color;
        }
        float[] hsv = new float[3];
        Color.colorToHSV(color, hsv);
        float hue = hsv[0];
        float saturation = hsv[1];
        float brightnessHSB = hsv[2];
        double adjustmentFactor = RangesKt.coerceIn(Math.max((brightness - 0.6d) / (1.0d - 0.6d), (maxChannel - 0.5d) / (1.0d - 0.5d)), 0.0d, 1.0d);
        double brightnessReduction = ((double) reductionFactor) * adjustmentFactor;
        float brightnessHSB2 = ((float) (1.0d - brightnessReduction)) * brightnessHSB;
        if (saturation > 0.7d) {
            double saturationReduction = 0.2d * adjustmentFactor;
            saturation *= (float) (1.0d - saturationReduction);
        }
        if (brightnessHSB2 >= 0.8d || maxChannel >= 0.9d) {
            brightnessHSB2 *= 0.95f;
        }
        int colorToReturn = Color.HSVToColor(new float[]{hue, saturation, brightnessHSB2});
        return colorToReturn;
    }
}
