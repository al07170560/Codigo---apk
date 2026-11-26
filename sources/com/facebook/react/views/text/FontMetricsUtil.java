package com.facebook.react.views.text;

import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import androidx.window.reflection.WindowExtensionsConstants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontMetricsUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/facebook/react/views/text/FontMetricsUtil;", "", "<init>", "()V", "CAP_HEIGHT_MEASUREMENT_TEXT", "", "X_HEIGHT_MEASUREMENT_TEXT", "AMPLIFICATION_FACTOR", "", "getFontMetrics", "Lcom/facebook/react/bridge/WritableArray;", "text", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroid/text/Layout;", "dm", "Landroid/util/DisplayMetrics;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FontMetricsUtil {
    private static final float AMPLIFICATION_FACTOR = 100.0f;
    private static final String CAP_HEIGHT_MEASUREMENT_TEXT = "T";
    public static final FontMetricsUtil INSTANCE = new FontMetricsUtil();
    private static final String X_HEIGHT_MEASUREMENT_TEXT = "x";

    private FontMetricsUtil() {
    }

    @JvmStatic
    public static final WritableArray getFontMetrics(CharSequence text, Layout layout, DisplayMetrics dm) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(dm, "dm");
        WritableArray lines = Arguments.createArray();
        TextPaint paintCopy = new TextPaint(layout.getPaint());
        paintCopy.setTextSize(paintCopy.getTextSize() * AMPLIFICATION_FACTOR);
        Rect capHeightBounds = new Rect();
        int i = 0;
        int i2 = 1;
        paintCopy.getTextBounds(CAP_HEIGHT_MEASUREMENT_TEXT, 0, 1, capHeightBounds);
        float capHeight = (capHeightBounds.height() / AMPLIFICATION_FACTOR) / dm.density;
        Rect xHeightBounds = new Rect();
        paintCopy.getTextBounds(X_HEIGHT_MEASUREMENT_TEXT, 0, 1, xHeightBounds);
        float xHeight = (xHeightBounds.height() / AMPLIFICATION_FACTOR) / dm.density;
        int i3 = 0;
        int lineCount = layout.getLineCount();
        while (i3 < lineCount) {
            float lineWidth = (((text.length() > 0 ? i2 : i) == 0 || text.charAt(layout.getLineEnd(i3) - i2) != '\n') ? 0 : i2) != 0 ? layout.getLineMax(i3) : layout.getLineWidth(i3);
            Rect bounds = new Rect();
            layout.getLineBounds(i3, bounds);
            TextPaint paintCopy2 = paintCopy;
            WritableMap map$iv = Arguments.createMap();
            Rect capHeightBounds2 = capHeightBounds;
            ReadableMapBuilder $this$getFontMetrics_u24lambda_u241 = new ReadableMapBuilder(map$iv);
            $this$getFontMetrics_u24lambda_u241.put(X_HEIGHT_MEASUREMENT_TEXT, layout.getLineLeft(i3) / dm.density);
            $this$getFontMetrics_u24lambda_u241.put("y", bounds.top / dm.density);
            $this$getFontMetrics_u24lambda_u241.put(ViewProps.WIDTH, lineWidth / dm.density);
            $this$getFontMetrics_u24lambda_u241.put(ViewProps.HEIGHT, bounds.height() / dm.density);
            $this$getFontMetrics_u24lambda_u241.put("descender", layout.getLineDescent(i3) / dm.density);
            $this$getFontMetrics_u24lambda_u241.put("ascender", (-layout.getLineAscent(i3)) / dm.density);
            $this$getFontMetrics_u24lambda_u241.put("baseline", layout.getLineBaseline(i3) / dm.density);
            $this$getFontMetrics_u24lambda_u241.put("capHeight", capHeight);
            $this$getFontMetrics_u24lambda_u241.put("xHeight", xHeight);
            $this$getFontMetrics_u24lambda_u241.put("text", text.subSequence(layout.getLineStart(i3), layout.getLineEnd(i3)).toString());
            WritableMap line = map$iv;
            lines.pushMap(line);
            i3++;
            paintCopy = paintCopy2;
            capHeightBounds = capHeightBounds2;
            lineCount = lineCount;
            i = 0;
            i2 = 1;
        }
        return lines;
    }
}
