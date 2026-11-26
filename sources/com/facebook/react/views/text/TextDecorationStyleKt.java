package com.facebook.react.views.text;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import androidx.window.reflection.WindowExtensionsConstants;
import com.facebook.react.uimanager.ViewProps;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: TextDecorationStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u0005\b\u001aP\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0002\u001a\u0085\u0001\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162K\u0010\u001f\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00100 H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006$"}, d2 = {"scratchPath", "Landroid/graphics/Path;", "decorationPaint", "Landroid/graphics/Paint;", "dottedEffects", "com/facebook/react/views/text/TextDecorationStyleKt$dottedEffects$1", "Lcom/facebook/react/views/text/TextDecorationStyleKt$dottedEffects$1;", "dashedEffects", "com/facebook/react/views/text/TextDecorationStyleKt$dashedEffects$1", "Lcom/facebook/react/views/text/TextDecorationStyleKt$dashedEffects$1;", "drawDecorationLine", "", "canvas", "Landroid/graphics/Canvas;", "paint", "x1", "", "x2", "y", "thickness", "density", "style", "Lcom/facebook/react/views/text/TextDecorationStyle;", "reusablePath", "drawSpannedDecoration", ViewProps.START, "", ViewProps.END, WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroid/text/Layout;", "color", "yOffsetForLine", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "baseline", "ReactAndroid"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TextDecorationStyleKt {
    private static final Path scratchPath = new Path();
    private static final Paint decorationPaint = new Paint();
    private static final TextDecorationStyleKt$dottedEffects$1 dottedEffects = new LinkedHashMap<Float, DashPathEffect>() { // from class: com.facebook.react.views.text.TextDecorationStyleKt$dottedEffects$1
        public /* bridge */ boolean containsKey(Float p0) {
            return super.containsKey((Object) p0);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object key) {
            if (key instanceof Float) {
                return containsKey((Float) key);
            }
            return false;
        }

        public /* bridge */ boolean containsValue(DashPathEffect p0) {
            return super.containsValue((Object) p0);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object value) {
            if (value instanceof DashPathEffect) {
                return containsValue((DashPathEffect) value);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Float, DashPathEffect>> entrySet() {
            return getEntries();
        }

        public /* bridge */ DashPathEffect get(Float p0) {
            return (DashPathEffect) super.get((Object) p0);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ DashPathEffect get(Object key) {
            if (key instanceof Float) {
                return get((Float) key);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object key) {
            if (key instanceof Float) {
                return get((Float) key);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<Float, DashPathEffect>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Float> getKeys() {
            return super.keySet();
        }

        public /* bridge */ DashPathEffect getOrDefault(Float p0, DashPathEffect p1) {
            return (DashPathEffect) super.getOrDefault((Object) p0, p1);
        }

        public final /* bridge */ DashPathEffect getOrDefault(Object key, DashPathEffect defaultValue) {
            return !(key instanceof Float) ? defaultValue : getOrDefault((Float) key, defaultValue);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object key, Object defaultValue) {
            return !(key instanceof Float) ? defaultValue : getOrDefault((Float) key, (DashPathEffect) defaultValue);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<DashPathEffect> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Float> keySet() {
            return getKeys();
        }

        public /* bridge */ DashPathEffect remove(Float p0) {
            return (DashPathEffect) super.remove((Object) p0);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ DashPathEffect remove(Object key) {
            if (key instanceof Float) {
                return remove((Float) key);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object key) {
            if (key instanceof Float) {
                return remove((Float) key);
            }
            return null;
        }

        public /* bridge */ boolean remove(Float p0, DashPathEffect p1) {
            return super.remove((Object) p0, (Object) p1);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object key, Object value) {
            if ((key instanceof Float) && (value instanceof DashPathEffect)) {
                return remove((Float) key, (DashPathEffect) value);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<DashPathEffect> values() {
            return getValues();
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Float, DashPathEffect> eldest) {
            return size() > 4;
        }
    };
    private static final TextDecorationStyleKt$dashedEffects$1 dashedEffects = new LinkedHashMap<Float, DashPathEffect>() { // from class: com.facebook.react.views.text.TextDecorationStyleKt$dashedEffects$1
        public /* bridge */ boolean containsKey(Float p0) {
            return super.containsKey((Object) p0);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object key) {
            if (key instanceof Float) {
                return containsKey((Float) key);
            }
            return false;
        }

        public /* bridge */ boolean containsValue(DashPathEffect p0) {
            return super.containsValue((Object) p0);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object value) {
            if (value instanceof DashPathEffect) {
                return containsValue((DashPathEffect) value);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Float, DashPathEffect>> entrySet() {
            return getEntries();
        }

        public /* bridge */ DashPathEffect get(Float p0) {
            return (DashPathEffect) super.get((Object) p0);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ DashPathEffect get(Object key) {
            if (key instanceof Float) {
                return get((Float) key);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object key) {
            if (key instanceof Float) {
                return get((Float) key);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<Float, DashPathEffect>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Float> getKeys() {
            return super.keySet();
        }

        public /* bridge */ DashPathEffect getOrDefault(Float p0, DashPathEffect p1) {
            return (DashPathEffect) super.getOrDefault((Object) p0, p1);
        }

        public final /* bridge */ DashPathEffect getOrDefault(Object key, DashPathEffect defaultValue) {
            return !(key instanceof Float) ? defaultValue : getOrDefault((Float) key, defaultValue);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object key, Object defaultValue) {
            return !(key instanceof Float) ? defaultValue : getOrDefault((Float) key, (DashPathEffect) defaultValue);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<DashPathEffect> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Float> keySet() {
            return getKeys();
        }

        public /* bridge */ DashPathEffect remove(Float p0) {
            return (DashPathEffect) super.remove((Object) p0);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ DashPathEffect remove(Object key) {
            if (key instanceof Float) {
                return remove((Float) key);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object key) {
            if (key instanceof Float) {
                return remove((Float) key);
            }
            return null;
        }

        public /* bridge */ boolean remove(Float p0, DashPathEffect p1) {
            return super.remove((Object) p0, (Object) p1);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object key, Object value) {
            if ((key instanceof Float) && (value instanceof DashPathEffect)) {
                return remove((Float) key, (DashPathEffect) value);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<DashPathEffect> values() {
            return getValues();
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Float, DashPathEffect> eldest) {
            return size() > 4;
        }
    };

    /* JADX INFO: compiled from: TextDecorationStyle.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextDecorationStyle.values().length];
            try {
                iArr[TextDecorationStyle.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TextDecorationStyle.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TextDecorationStyle.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[TextDecorationStyle.DASHED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[TextDecorationStyle.WAVY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void drawDecorationLine(Canvas canvas, Paint paint, float x1, float x2, float y, float thickness, float density, TextDecorationStyle style, Path reusablePath) {
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                canvas.drawLine(x1, y, x2, y, paint);
                return;
            case 2:
                float gap = thickness + (2.0f * density);
                canvas.drawLine(x1, y, x2, y, paint);
                canvas.drawLine(x1, y + gap, x2, y + gap, paint);
                return;
            case 3:
            case 4:
                reusablePath.reset();
                reusablePath.moveTo(x1, y);
                reusablePath.lineTo(x2, y);
                canvas.drawPath(reusablePath, paint);
                return;
            case 5:
                float clamped = Math.max(1.0f, thickness);
                float wavelength = 1.0f + (MathKt.roundToInt((clamped * 2.0f) + 0.5f) * 2.0f);
                float cpDistance = MathKt.roundToInt((3.0f * clamped) + 0.5f) + 0.5f;
                reusablePath.reset();
                reusablePath.moveTo(x1, y);
                float x = x1;
                while (x < x2) {
                    float midX = x + (wavelength / 2.0f);
                    float endX = x + wavelength;
                    reusablePath.cubicTo(midX, y + cpDistance, midX, y - cpDistance, endX, y);
                    x = endX;
                }
                canvas.drawPath(reusablePath, paint);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    public static final void drawSpannedDecoration(int start, int end, Canvas canvas, Layout layout, int color, TextDecorationStyle style, Function3<? super Paint, ? super Float, ? super Float, Float> yOffsetForLine) {
        int color2;
        float thickness;
        Object answer$iv;
        int endLine = start;
        int line = end;
        Layout layout2 = layout;
        TextDecorationStyle style2 = style;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(layout2, "layout");
        Intrinsics.checkNotNullParameter(style2, "style");
        Intrinsics.checkNotNullParameter(yOffsetForLine, "yOffsetForLine");
        TextPaint textPaint = layout2.getPaint();
        Intrinsics.checkNotNullExpressionValue(textPaint, "getPaint(...)");
        if (color != 0) {
            color2 = color;
        } else {
            CharSequence text = layout2.getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            ForegroundColorSpan[] fgSpans = spanned != null ? (ForegroundColorSpan[]) spanned.getSpans(endLine, endLine + 1, ForegroundColorSpan.class) : null;
            if (fgSpans != null) {
                if (fgSpans.length == 0) {
                    color2 = textPaint.getColor();
                } else {
                    color2 = ((ForegroundColorSpan) ArraysKt.last(fgSpans)).getForegroundColor();
                }
            } else {
                color2 = textPaint.getColor();
            }
        }
        int effectiveColor = color2;
        if (style2 == TextDecorationStyle.SOLID || style2 == TextDecorationStyle.DOUBLE) {
            if (Build.VERSION.SDK_INT >= 29) {
                thickness = textPaint.underlineThickness;
            } else {
                thickness = textPaint.getFontMetrics().descent * 0.1f;
            }
        } else {
            float minThickness = textPaint.density * 1.5f;
            if (Build.VERSION.SDK_INT >= 29) {
                thickness = Math.max(textPaint.underlineThickness, minThickness);
            } else {
                thickness = Math.max(textPaint.getFontMetrics().descent * 0.1f, minThickness);
            }
        }
        decorationPaint.set(textPaint);
        decorationPaint.setColor(effectiveColor);
        decorationPaint.setStrokeWidth(thickness);
        decorationPaint.setStyle(Paint.Style.STROKE);
        decorationPaint.setAntiAlias(true);
        if (style2 == TextDecorationStyle.DOTTED || style2 == TextDecorationStyle.DASHED) {
            Map cache = (LinkedHashMap) (style2 == TextDecorationStyle.DOTTED ? dottedEffects : dashedEffects);
            Paint paint = decorationPaint;
            Map $this$getOrPut$iv = cache;
            Float fValueOf = Float.valueOf(thickness);
            Object value$iv = $this$getOrPut$iv.get(fValueOf);
            if (value$iv == null) {
                float[] intervals = style2 == TextDecorationStyle.DOTTED ? new float[]{thickness, 2.0f * thickness} : new float[]{4.0f * thickness, 2.0f * thickness};
                answer$iv = new DashPathEffect(intervals, 0.0f);
                $this$getOrPut$iv.put(fValueOf, answer$iv);
            } else {
                answer$iv = value$iv;
            }
            paint.setPathEffect((PathEffect) answer$iv);
        }
        int startLine = layout2.getLineForOffset(endLine);
        int endLine2 = layout2.getLineForOffset(line);
        int line2 = startLine;
        if (line2 > endLine2) {
            return;
        }
        while (true) {
            float baseline = layout2.getLineBaseline(line2);
            float rawX1 = line2 == startLine ? layout2.getPrimaryHorizontal(endLine) : layout2.getLineLeft(line2);
            float rawX2 = line2 == endLine2 ? layout2.getPrimaryHorizontal(line) : layout2.getLineRight(line2);
            float x1 = Math.min(rawX1, rawX2);
            float x2 = Math.max(rawX1, rawX2);
            float y = yOffsetForLine.invoke(decorationPaint, Float.valueOf(baseline), Float.valueOf(thickness)).floatValue();
            int line3 = line2;
            Paint paint2 = decorationPaint;
            float baseline2 = textPaint.density;
            int endLine3 = endLine2;
            drawDecorationLine(canvas, paint2, x1, x2, y, thickness, baseline2, style2, scratchPath);
            if (line3 == endLine3) {
                return;
            }
            line2 = line3 + 1;
            line = end;
            layout2 = layout;
            style2 = style;
            endLine2 = endLine3;
            endLine = start;
        }
    }
}
