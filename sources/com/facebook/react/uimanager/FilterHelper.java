package com.facebook.react.uimanager;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u001c\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001a\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J2\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eJ\u001a\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001a\u0010!\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001a\u0010#\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001a\u0010%\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001a\u0010'\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001a\u0010)\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001c\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00132\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b.¨\u0006/"}, d2 = {"Lcom/facebook/react/uimanager/FilterHelper;", "", "<init>", "()V", "parseFilters", "Landroid/graphics/RenderEffect;", "filters", "Lcom/facebook/react/bridge/ReadableArray;", "parseColorMatrixFilters", "Landroid/graphics/ColorMatrixColorFilter;", "isOnlyColorMatrixFilters", "", "createBlurEffect", "sigma", "", "chainedEffects", "createBrightnessEffect", "amount", "createBrightnessColorMatrix", "Landroid/graphics/ColorMatrix;", "createOpacityEffect", "createDropShadowEffect", "offsetX", "offsetY", "blurRadius", "color", "", "parseAndCreateDropShadowEffect", "filterValues", "Lcom/facebook/react/bridge/ReadableMap;", "createOpacityColorMatrix", "createContrastEffect", "createContrastColorMatrix", "createGrayscaleEffect", "createGrayscaleColorMatrix", "createSepiaEffect", "createSepiaColorMatrix", "createSaturateEffect", "createSaturateColorMatrix", "createHueRotateEffect", "createHueRotateColorMatrix", "createInvertEffect", "createInvertColorMatrix", "createColorMatrixEffect", "colorMatrix", "sigmaToRadius", "sigmaToRadius$ReactAndroid", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilterHelper {
    public static final FilterHelper INSTANCE = new FilterHelper();

    private FilterHelper() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final RenderEffect parseFilters(ReadableArray filters) {
        RenderEffect renderEffectCreateSaturateEffect;
        if (filters == null) {
            return null;
        }
        RenderEffect chainedEffects = null;
        int size = filters.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = filters.getMap(i);
            if (map == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String filterName = next.getKey();
            switch (filterName.hashCode()) {
                case -2114203985:
                    if (!filterName.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper = INSTANCE;
                    Object value = next.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper.createSaturateEffect((float) ((Double) value).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case -1267206133:
                    if (!filterName.equals(ViewProps.OPACITY)) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper2 = INSTANCE;
                    Object value2 = next.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper2.createOpacityEffect((float) ((Double) value2).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case -1183703082:
                    if (!filterName.equals("invert")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper3 = INSTANCE;
                    Object value3 = next.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper3.createInvertEffect((float) ((Double) value3).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case -905411385:
                    if (!filterName.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper4 = INSTANCE;
                    Object value4 = next.getValue();
                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper4.createGrayscaleEffect((float) ((Double) value4).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case -566947070:
                    if (!filterName.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper5 = INSTANCE;
                    Object value5 = next.getValue();
                    Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper5.createContrastEffect((float) ((Double) value5).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case 3027047:
                    if (!filterName.equals("blur")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper6 = INSTANCE;
                    Object value6 = next.getValue();
                    Intrinsics.checkNotNull(value6, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper6.createBlurEffect((float) ((Double) value6).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case 109324790:
                    if (!filterName.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper7 = INSTANCE;
                    Object value7 = next.getValue();
                    Intrinsics.checkNotNull(value7, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper7.createSepiaEffect((float) ((Double) value7).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case 648162385:
                    if (!filterName.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper8 = INSTANCE;
                    Object value8 = next.getValue();
                    Intrinsics.checkNotNull(value8, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper8.createBrightnessEffect((float) ((Double) value8).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case 650888307:
                    if (!filterName.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper9 = INSTANCE;
                    Object value9 = next.getValue();
                    Intrinsics.checkNotNull(value9, "null cannot be cast to non-null type kotlin.Double");
                    renderEffectCreateSaturateEffect = filterHelper9.createHueRotateEffect((float) ((Double) value9).doubleValue(), chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                case 906978543:
                    if (!filterName.equals("dropShadow")) {
                        throw new IllegalArgumentException("Invalid filter name: " + filterName);
                    }
                    FilterHelper filterHelper10 = INSTANCE;
                    Object value10 = next.getValue();
                    Intrinsics.checkNotNull(value10, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                    renderEffectCreateSaturateEffect = filterHelper10.parseAndCreateDropShadowEffect((ReadableMap) value10, chainedEffects);
                    chainedEffects = renderEffectCreateSaturateEffect;
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid filter name: " + filterName);
            }
        }
        return chainedEffects;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final ColorMatrixColorFilter parseColorMatrixFilters(ReadableArray filters) {
        ColorMatrix tempColorMatrix;
        if (filters == null) {
            return null;
        }
        ColorMatrix resultColorMatrix = new ColorMatrix();
        int size = filters.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = filters.getMap(i);
            if (map == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String filterName = next.getKey();
            Object value = next.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Double");
            float amount = (float) ((Double) value).doubleValue();
            switch (filterName.hashCode()) {
                case -2114203985:
                    if (!filterName.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createSaturateColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                case -1267206133:
                    if (!filterName.equals(ViewProps.OPACITY)) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createOpacityColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                case -1183703082:
                    if (!filterName.equals("invert")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createInvertColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                case -905411385:
                    if (!filterName.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createGrayscaleColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                case -566947070:
                    if (!filterName.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createContrastColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                case 109324790:
                    if (!filterName.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createSepiaColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                case 648162385:
                    if (!filterName.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createBrightnessColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                case 650888307:
                    if (!filterName.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
                    }
                    tempColorMatrix = INSTANCE.createHueRotateColorMatrix(amount);
                    resultColorMatrix.preConcat(tempColorMatrix);
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid color matrix filter: " + filterName);
            }
        }
        return new ColorMatrixColorFilter(resultColorMatrix);
    }

    @JvmStatic
    public static final boolean isOnlyColorMatrixFilters(ReadableArray filters) {
        if (filters == null || filters.size() == 0) {
            return false;
        }
        int size = filters.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = filters.getMap(i);
            if (map == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            String filterName = map.getEntryIterator().next().getKey();
            if (Intrinsics.areEqual(filterName, "blur") || Intrinsics.areEqual(filterName, "dropShadow")) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ RenderEffect createBlurEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createBlurEffect(f, renderEffect);
    }

    public final RenderEffect createBlurEffect(float sigma, RenderEffect chainedEffects) {
        if (sigma <= 0.5d) {
            return null;
        }
        float radius = sigmaToRadius$ReactAndroid(sigma);
        if (chainedEffects == null) {
            return RenderEffect.createBlurEffect(radius, radius, Shader.TileMode.DECAL);
        }
        return RenderEffect.createBlurEffect(radius, radius, chainedEffects, Shader.TileMode.DECAL);
    }

    public static /* synthetic */ RenderEffect createBrightnessEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createBrightnessEffect(f, renderEffect);
    }

    public final RenderEffect createBrightnessEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createBrightnessColorMatrix(amount), chainedEffects);
    }

    private final ColorMatrix createBrightnessColorMatrix(float amount) {
        ColorMatrix matrix = new ColorMatrix();
        matrix.setScale(amount, amount, amount, 1.0f);
        return matrix;
    }

    public static /* synthetic */ RenderEffect createOpacityEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createOpacityEffect(f, renderEffect);
    }

    public final RenderEffect createOpacityEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createOpacityColorMatrix(amount), chainedEffects);
    }

    public static /* synthetic */ RenderEffect createDropShadowEffect$default(FilterHelper filterHelper, float f, float f2, float f3, int i, RenderEffect renderEffect, int i2, Object obj) {
        RenderEffect renderEffect2;
        if ((i2 & 16) == 0) {
            renderEffect2 = renderEffect;
        } else {
            renderEffect2 = null;
        }
        return filterHelper.createDropShadowEffect(f, f2, f3, i, renderEffect2);
    }

    public final RenderEffect createDropShadowEffect(float offsetX, float offsetY, float blurRadius, int color, RenderEffect chainedEffects) {
        RenderEffect identity;
        RenderEffect identity2;
        if (chainedEffects == null) {
            identity = RenderEffect.createOffsetEffect(0.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(identity, "createOffsetEffect(...)");
            identity2 = RenderEffect.createOffsetEffect(offsetX, offsetY);
            Intrinsics.checkNotNullExpressionValue(identity2, "createOffsetEffect(...)");
        } else {
            identity = RenderEffect.createOffsetEffect(0.0f, 0.0f, chainedEffects);
            Intrinsics.checkNotNullExpressionValue(identity, "createOffsetEffect(...)");
            identity2 = RenderEffect.createOffsetEffect(offsetX, offsetY, chainedEffects);
            Intrinsics.checkNotNullExpressionValue(identity2, "createOffsetEffect(...)");
        }
        RenderEffect colorEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(color, BlendMode.SRC_IN), identity2);
        Intrinsics.checkNotNullExpressionValue(colorEffect, "createColorFilterEffect(...)");
        RenderEffect blurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, colorEffect, Shader.TileMode.DECAL);
        Intrinsics.checkNotNullExpressionValue(blurEffect, "createBlurEffect(...)");
        RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(blurEffect, identity, BlendMode.SRC_OVER);
        Intrinsics.checkNotNullExpressionValue(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
        return renderEffectCreateBlendModeEffect;
    }

    public static /* synthetic */ RenderEffect parseAndCreateDropShadowEffect$default(FilterHelper filterHelper, ReadableMap readableMap, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.parseAndCreateDropShadowEffect(readableMap, renderEffect);
    }

    public final RenderEffect parseAndCreateDropShadowEffect(ReadableMap filterValues, RenderEffect chainedEffects) {
        float radius;
        Intrinsics.checkNotNullParameter(filterValues, "filterValues");
        float offsetX = PixelUtil.INSTANCE.dpToPx(filterValues.getDouble("offsetX"));
        float offsetY = PixelUtil.INSTANCE.dpToPx(filterValues.getDouble("offsetY"));
        int color = filterValues.hasKey("color") ? filterValues.getInt("color") : -16777216;
        if (filterValues.hasKey("standardDeviation")) {
            radius = sigmaToRadius$ReactAndroid((float) filterValues.getDouble("standardDeviation"));
        } else {
            radius = 0.0f;
        }
        return createDropShadowEffect(offsetX, offsetY, radius, color, chainedEffects);
    }

    public final ColorMatrix createOpacityColorMatrix(float amount) {
        ColorMatrix matrix = new ColorMatrix();
        matrix.setScale(1.0f, 1.0f, 1.0f, amount);
        return matrix;
    }

    public static /* synthetic */ RenderEffect createContrastEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createContrastEffect(f, renderEffect);
    }

    public final RenderEffect createContrastEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createContrastColorMatrix(amount), chainedEffects);
    }

    private final ColorMatrix createContrastColorMatrix(float amount) {
        float intercept = 255.0f * ((-(amount / 2.0f)) + 0.5f);
        return new ColorMatrix(new float[]{amount, 0.0f, 0.0f, 0.0f, intercept, 0.0f, amount, 0.0f, 0.0f, intercept, 0.0f, 0.0f, amount, 0.0f, intercept, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createGrayscaleEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createGrayscaleEffect(f, renderEffect);
    }

    public final RenderEffect createGrayscaleEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createGrayscaleColorMatrix(amount), chainedEffects);
    }

    private final ColorMatrix createGrayscaleColorMatrix(float amount) {
        float inverseAmount = 1.0f - amount;
        return new ColorMatrix(new float[]{(0.7874f * inverseAmount) + 0.2126f, 0.7152f - (inverseAmount * 0.7152f), 0.0722f - (inverseAmount * 0.0722f), 0.0f, 0.0f, 0.2126f - (inverseAmount * 0.2126f), (0.2848f * inverseAmount) + 0.7152f, 0.0722f - (inverseAmount * 0.0722f), 0.0f, 0.0f, 0.2126f - (inverseAmount * 0.2126f), 0.7152f - (inverseAmount * 0.7152f), (0.9278f * inverseAmount) + 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createSepiaEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createSepiaEffect(f, renderEffect);
    }

    public final RenderEffect createSepiaEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createSepiaColorMatrix(amount), chainedEffects);
    }

    private final ColorMatrix createSepiaColorMatrix(float amount) {
        float inverseAmount = 1.0f - amount;
        return new ColorMatrix(new float[]{(0.607f * inverseAmount) + 0.393f, 0.769f - (inverseAmount * 0.769f), 0.189f - (inverseAmount * 0.189f), 0.0f, 0.0f, 0.349f - (inverseAmount * 0.349f), (0.314f * inverseAmount) + 0.686f, 0.168f - (inverseAmount * 0.168f), 0.0f, 0.0f, 0.272f - (inverseAmount * 0.272f), 0.534f - (inverseAmount * 0.534f), (0.869f * inverseAmount) + 0.131f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createSaturateEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createSaturateEffect(f, renderEffect);
    }

    public final RenderEffect createSaturateEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createSaturateColorMatrix(amount), chainedEffects);
    }

    private final ColorMatrix createSaturateColorMatrix(float amount) {
        ColorMatrix matrix = new ColorMatrix();
        matrix.setSaturation(amount);
        return matrix;
    }

    public static /* synthetic */ RenderEffect createHueRotateEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createHueRotateEffect(f, renderEffect);
    }

    public final RenderEffect createHueRotateEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createHueRotateColorMatrix(amount), chainedEffects);
    }

    private final ColorMatrix createHueRotateColorMatrix(float amount) {
        double amountRads = Math.toRadians(amount);
        float cos = (float) Math.cos(amountRads);
        float sin = (float) Math.sin(amountRads);
        return new ColorMatrix(new float[]{((cos * 0.787f) + 0.213f) - (sin * 0.213f), (0.715f - (cos * 0.715f)) - (sin * 0.715f), (0.072f - (cos * 0.072f)) + (sin * 0.928f), 0.0f, 0.0f, (0.213f - (cos * 0.213f)) + (0.143f * sin), (0.285f * cos) + 0.715f + (0.14f * sin), (0.072f - (cos * 0.072f)) - (0.283f * sin), 0.0f, 0.0f, (0.213f - (cos * 0.213f)) - (0.787f * sin), (0.715f - (cos * 0.715f)) + (0.715f * sin), (0.928f * cos) + 0.072f + (0.072f * sin), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static /* synthetic */ RenderEffect createInvertEffect$default(FilterHelper filterHelper, float f, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createInvertEffect(f, renderEffect);
    }

    public final RenderEffect createInvertEffect(float amount, RenderEffect chainedEffects) {
        return createColorMatrixEffect(createInvertColorMatrix(amount), chainedEffects);
    }

    private final ColorMatrix createInvertColorMatrix(float amount) {
        float slope = 1.0f - (2.0f * amount);
        float intercept = 255.0f * amount;
        return new ColorMatrix(new float[]{slope, 0.0f, 0.0f, 0.0f, intercept, 0.0f, slope, 0.0f, 0.0f, intercept, 0.0f, 0.0f, slope, 0.0f, intercept, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    static /* synthetic */ RenderEffect createColorMatrixEffect$default(FilterHelper filterHelper, ColorMatrix colorMatrix, RenderEffect renderEffect, int i, Object obj) {
        if ((i & 2) != 0) {
            renderEffect = null;
        }
        return filterHelper.createColorMatrixEffect(colorMatrix, renderEffect);
    }

    private final RenderEffect createColorMatrixEffect(ColorMatrix colorMatrix, RenderEffect chainedEffects) {
        if (chainedEffects == null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            Intrinsics.checkNotNull(renderEffectCreateColorFilterEffect);
            return renderEffectCreateColorFilterEffect;
        }
        RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), chainedEffects);
        Intrinsics.checkNotNull(renderEffectCreateColorFilterEffect2);
        return renderEffectCreateColorFilterEffect2;
    }

    public final float sigmaToRadius$ReactAndroid(float sigma) {
        float pxSigma = PixelUtil.toPixelFromDIP(sigma);
        if (pxSigma > 0.5f) {
            return (pxSigma - 0.5f) / 0.57735f;
        }
        return 0.0f;
    }
}
