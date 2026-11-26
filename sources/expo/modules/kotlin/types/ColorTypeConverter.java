package expo.modules.kotlin.types;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.CppType;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ColorTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tH\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0016¨\u0006\u001a"}, d2 = {"Lexpo/modules/kotlin/types/ColorTypeConverter;", "Lexpo/modules/kotlin/types/DynamicAwareTypeConverters;", "Landroid/graphics/Color;", "<init>", "()V", "convertFromDynamic", "value", "Lcom/facebook/react/bridge/Dynamic;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "", "convertFromAny", "", "colorFromDoubleArray", "", "colorFromInt", "", "colorFromString", "", "colorFromReadableMap", "Lcom/facebook/react/bridge/ReadableMap;", "converterContext", "getCppRequiredTypes", "Lexpo/modules/kotlin/jni/ExpectedType;", "isTrivial", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ColorTypeConverter extends DynamicAwareTypeConverters<Color> {

    /* JADX INFO: compiled from: ColorTypeConverter.kt */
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
            try {
                iArr[ReadableType.Array.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Color convertFromDynamic(Dynamic value, ConverterContext context, boolean forceConversion) throws UnexpectedException, DynamicCastException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (WhenMappings.$EnumSwitchMapping$0[value.getType().ordinal()]) {
            case 1:
                return colorFromInt((int) value.asDouble());
            case 2:
                String strAsString = value.asString();
                if (strAsString != null) {
                    return colorFromString(strAsString);
                }
                throw new DynamicCastException((KClass<?>) Reflection.getOrCreateKotlinClass(String.class));
            case 3:
                ReadableArray rawArray = value.asArray();
                if (rawArray == null) {
                    throw new DynamicCastException((KClass<?>) Reflection.getOrCreateKotlinClass(ReadableArray.class));
                }
                Iterable $this$map$iv = rawArray.toArrayList();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Intrinsics.checkNotNull(item$iv$iv, "null cannot be cast to non-null type kotlin.Double");
                    destination$iv$iv.add(Double.valueOf(((Double) item$iv$iv).doubleValue()));
                }
                double[] colorsArray = CollectionsKt.toDoubleArray((List) destination$iv$iv);
                return colorFromDoubleArray(colorsArray);
            case 4:
                ReadableMap colorMap = value.asMap();
                if (colorMap == null) {
                    throw new DynamicCastException((KClass<?>) Reflection.getOrCreateKotlinClass(ReadableMap.class));
                }
                return colorFromReadableMap(colorMap, context);
            default:
                throw new UnexpectedException("Unknown argument type: " + value.getType());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Color convertFromAny(Object value, ConverterContext context, boolean forceConversion) throws UnexpectedException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        if (value instanceof Integer) {
            return colorFromInt(((Number) value).intValue());
        }
        if (value instanceof String) {
            return colorFromString((String) value);
        }
        if (value instanceof double[]) {
            return colorFromDoubleArray((double[]) value);
        }
        if (value instanceof ReadableMap) {
            return colorFromReadableMap((ReadableMap) value, context);
        }
        throw new UnexpectedException("Unknown argument type: " + Reflection.getOrCreateKotlinClass(value.getClass()));
    }

    private final Color colorFromDoubleArray(double[] value) throws InvalidColorComponentsException {
        if (value.length < 3) {
            throw new InvalidColorComponentsException(value.length);
        }
        Double orNull = ArraysKt.getOrNull(value, 3);
        double alpha = orNull != null ? orNull.doubleValue() : 1.0d;
        return ColorCompat.INSTANCE.valueOf((float) value[0], (float) value[1], (float) value[2], (float) alpha);
    }

    private final Color colorFromInt(int value) {
        return ColorCompat.INSTANCE.valueOf(value);
    }

    private final Color colorFromString(String value) {
        String normalizedValue = StringsKt.trim((CharSequence) value).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalizedValue, "toLowerCase(...)");
        List colorFromString = (List) ColorTypeConverterKt.namedColors.get(normalizedValue);
        if (colorFromString == null) {
            if (StringsKt.startsWith$default((CharSequence) normalizedValue, '#', false, 2, (Object) null)) {
                Color it = ColorTypeConverterKt.parseHexColor(normalizedValue);
                if (it != null) {
                    return it;
                }
                return ColorCompat.INSTANCE.valueOf(Color.parseColor(normalizedValue));
            }
            Color it2 = ColorTypeConverterKt.parseCssColorFunction(normalizedValue);
            if (it2 != null) {
                return it2;
            }
            return ColorCompat.INSTANCE.valueOf(Color.parseColor(normalizedValue));
        }
        return ColorCompat.INSTANCE.valueOf(((Number) colorFromString.get(0)).floatValue(), ((Number) colorFromString.get(1)).floatValue(), ((Number) colorFromString.get(2)).floatValue(), ((Number) colorFromString.get(3)).floatValue());
    }

    private final Color colorFromReadableMap(ReadableMap value, ConverterContext converterContext) throws UnexpectedException {
        Context context = converterContext.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 26) {
            Color colorInstance = ColorPropConverter.getColorInstance(value, context);
            if (colorInstance != null) {
                return colorInstance;
            }
            throw new UnexpectedException("ColorPropConverter returned null for a non-null color value.");
        }
        Integer color = ColorPropConverter.getColor(value, context);
        if (color == null) {
            throw new UnexpectedException("ColorPropConverter returned null for a non-null color value.");
        }
        int colorInt = color.intValue();
        return ColorCompat.INSTANCE.valueOf(colorInt);
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    /* JADX INFO: renamed from: getCppRequiredTypes */
    public ExpectedType get$cppRequireType() {
        return new ExpectedType(new SingleType(CppType.INT, null, 2, null), new SingleType(CppType.STRING, null, 2, null), new SingleType(CppType.PRIMITIVE_ARRAY, new ExpectedType[]{new ExpectedType(CppType.DOUBLE)}), new SingleType(CppType.READABLE_MAP, null, 2, null));
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    public boolean isTrivial() {
        return false;
    }
}
