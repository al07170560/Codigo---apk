package com.facebook.react.uimanager;

import android.graphics.Matrix;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SkewMatrixHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J \u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¨\u0006\u001e"}, d2 = {"Lcom/facebook/react/uimanager/SkewMatrixHelper;", "", "<init>", "()V", "isAffine2DTransformWithSkew", "", "transforms", "Lcom/facebook/react/bridge/ReadableArray;", "buildAffine2DMatrix", "Landroid/graphics/Matrix;", "viewWidthDip", "", "viewHeightDip", ViewProps.TRANSFORM_ORIGIN, "isRawMatrixShorthand", "resolveOriginAxis", "origin", "axis", "", "dimensionDip", "defaultDip", "parseTranslateValue", "", "value", "index", "parseScalarTranslate", "map", "Lcom/facebook/react/bridge/ReadableMap;", "key", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SkewMatrixHelper {
    public static final SkewMatrixHelper INSTANCE = new SkewMatrixHelper();

    /* JADX INFO: compiled from: SkewMatrixHelper.kt */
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
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SkewMatrixHelper() {
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final boolean isAffine2DTransformWithSkew(ReadableArray transforms) {
        ReadableMap map;
        ReadableArray value;
        Intrinsics.checkNotNullParameter(transforms, "transforms");
        if (INSTANCE.isRawMatrixShorthand(transforms)) {
            return false;
        }
        boolean hasSkewTransform = false;
        int size = transforms.size();
        for (int i = 0; i < size; i++) {
            if (transforms.getType(i) == ReadableType.Map && (map = transforms.getMap(i)) != null) {
                ReadableMapKeySetIterator iterator = map.keySetIterator();
                if (iterator.hasNextKey()) {
                    String type = iterator.nextKey();
                    switch (type.hashCode()) {
                        case -1081239615:
                            if (type.equals("matrix")) {
                                return false;
                            }
                            break;
                            break;
                        case 109493390:
                            if (type.equals("skewX")) {
                                hasSkewTransform = true;
                            }
                            break;
                        case 109493391:
                            if (type.equals("skewY")) {
                                hasSkewTransform = true;
                            }
                            break;
                        case 207960636:
                            if (type.equals("perspective")) {
                                return false;
                            }
                            break;
                            break;
                        case 1052832078:
                            if (type.equals("translate") && (value = map.getArray(type)) != null && value.size() > 2 && value.getType(2) == ReadableType.Number) {
                                if (!(value.getDouble(2) == 0.0d)) {
                                    return false;
                                }
                            }
                            break;
                        case 1384173149:
                            if (type.equals("rotateX")) {
                                return false;
                            }
                            break;
                            break;
                        case 1384173150:
                            if (type.equals("rotateY")) {
                                return false;
                            }
                            break;
                            break;
                        default:
                            continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return hasSkewTransform;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    @JvmStatic
    public static final Matrix buildAffine2DMatrix(ReadableArray transforms, float viewWidthDip, float viewHeightDip, ReadableArray transformOrigin) {
        float pivotXPx;
        float pivotYPx;
        Matrix matrix;
        int i;
        ReadableArray transforms2 = transforms;
        Intrinsics.checkNotNullParameter(transforms2, "transforms");
        int i2 = 0;
        int i3 = 1;
        if (transformOrigin == null) {
            pivotXPx = PixelUtil.toPixelFromDIP(viewWidthDip / 2.0f);
            pivotYPx = PixelUtil.toPixelFromDIP(viewHeightDip / 2.0f);
        } else {
            pivotXPx = PixelUtil.toPixelFromDIP(INSTANCE.resolveOriginAxis(transformOrigin, 0, viewWidthDip, viewWidthDip / 2.0f));
            pivotYPx = PixelUtil.toPixelFromDIP(INSTANCE.resolveOriginAxis(transformOrigin, 1, viewHeightDip, viewHeightDip / 2.0f));
        }
        Matrix matrix2 = new Matrix();
        int i4 = 0;
        int size = transforms2.size();
        while (i4 < size) {
            if (transforms2.getType(i4) == ReadableType.Map) {
                ReadableMap map = transforms2.getMap(i4);
                if (map == null) {
                    matrix = matrix2;
                    i = i4;
                } else {
                    ReadableMapKeySetIterator iterator = map.keySetIterator();
                    if (iterator.hasNextKey()) {
                        String type = iterator.nextKey();
                        switch (type.hashCode()) {
                            case -1721943862:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals(ViewProps.TRANSLATE_X)) {
                                    matrix.preTranslate(PixelUtil.toPixelFromDIP((float) INSTANCE.parseScalarTranslate(map, type, viewWidthDip)), 0.0f);
                                }
                                break;
                            case -1721943861:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals(ViewProps.TRANSLATE_Y)) {
                                    matrix.preTranslate(0.0f, PixelUtil.toPixelFromDIP((float) INSTANCE.parseScalarTranslate(map, type, viewHeightDip)));
                                }
                                break;
                            case -925180581:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals("rotate")) {
                                    matrix.preRotate((float) Math.toDegrees(TransformHelper.INSTANCE.convertToRadians$ReactAndroid(map, type)), pivotXPx, pivotYPx);
                                }
                                break;
                            case -908189618:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals("scaleX")) {
                                    matrix.preScale((float) map.getDouble(type), 1.0f, pivotXPx, pivotYPx);
                                }
                                break;
                            case -908189617:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals("scaleY")) {
                                    matrix.preScale(1.0f, (float) map.getDouble(type), pivotXPx, pivotYPx);
                                }
                                break;
                            case 109250890:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals("scale")) {
                                    float s = (float) map.getDouble(type);
                                    matrix.preScale(s, s, pivotXPx, pivotYPx);
                                }
                                break;
                            case 109493390:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals("skewX")) {
                                    matrix.preSkew((float) Math.tan(TransformHelper.INSTANCE.convertToRadians$ReactAndroid(map, type)), 0.0f, pivotXPx, pivotYPx);
                                }
                                break;
                            case 109493391:
                                matrix = matrix2;
                                i = i4;
                                if (type.equals("skewY")) {
                                    matrix.preSkew(0.0f, (float) Math.tan(TransformHelper.INSTANCE.convertToRadians$ReactAndroid(map, type)), pivotXPx, pivotYPx);
                                }
                                break;
                            case 1052832078:
                                if (!type.equals("translate")) {
                                    matrix = matrix2;
                                    i = i4;
                                } else {
                                    ReadableArray value = map.getArray(type);
                                    if (value != null && value.size() >= i3) {
                                        i = i4;
                                        double tx = INSTANCE.parseTranslateValue(value, i2, viewWidthDip);
                                        double ty = value.size() > 1 ? INSTANCE.parseTranslateValue(value, 1, viewHeightDip) : 0.0d;
                                        matrix = matrix2;
                                        matrix.preTranslate(PixelUtil.toPixelFromDIP((float) tx), PixelUtil.toPixelFromDIP((float) ty));
                                    } else {
                                        matrix = matrix2;
                                        i = i4;
                                    }
                                }
                                break;
                            case 1384173151:
                                if (!type.equals("rotateZ")) {
                                    matrix = matrix2;
                                    i = i4;
                                } else {
                                    matrix = matrix2;
                                    i = i4;
                                    matrix.preRotate((float) Math.toDegrees(TransformHelper.INSTANCE.convertToRadians$ReactAndroid(map, type)), pivotXPx, pivotYPx);
                                }
                                break;
                            default:
                                matrix = matrix2;
                                i = i4;
                                break;
                        }
                    } else {
                        matrix = matrix2;
                        i = i4;
                    }
                }
            } else {
                matrix = matrix2;
                i = i4;
            }
            i4 = i + 1;
            transforms2 = transforms;
            matrix2 = matrix;
            i2 = 0;
            i3 = 1;
        }
        return matrix2;
    }

    private final boolean isRawMatrixShorthand(ReadableArray transforms) {
        return transforms.size() == 16 && transforms.getType(0) == ReadableType.Number;
    }

    private final float resolveOriginAxis(ReadableArray origin, int axis, float dimensionDip, float defaultDip) {
        if (origin.size() <= axis) {
            return defaultDip;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[origin.getType(axis).ordinal()]) {
            case 1:
                return (float) origin.getDouble(axis);
            case 2:
                String part = origin.getString(axis);
                if (part == null || !StringsKt.endsWith$default(part, "%", false, 2, (Object) null)) {
                    return defaultDip;
                }
                try {
                    return (float) ((Double.parseDouble(StringsKt.dropLast(part, 1)) * ((double) dimensionDip)) / 100.0d);
                } catch (NumberFormatException e) {
                    return defaultDip;
                }
            default:
                return defaultDip;
        }
    }

    private final double parseTranslateValue(ReadableArray value, int index, float dimensionDip) {
        if (value.getType(index) != ReadableType.String) {
            return value.getDouble(index);
        }
        String s = value.getString(index);
        if (s == null) {
            return 0.0d;
        }
        return TransformHelper.INSTANCE.parseTranslateValue$ReactAndroid(s, dimensionDip);
    }

    private final double parseScalarTranslate(ReadableMap map, String key, float dimensionDip) {
        if (map.getType(key) != ReadableType.String) {
            return map.getDouble(key);
        }
        String s = map.getString(key);
        if (s == null) {
            return 0.0d;
        }
        return TransformHelper.INSTANCE.parseTranslateValue$ReactAndroid(s, dimensionDip);
    }
}
