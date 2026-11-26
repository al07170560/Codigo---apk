package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EitherTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a&\u0010\f\u001a\u0004\u0018\u00010\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001aJ\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u001c\u0010\u000f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00100\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0002¨\u0006\u0013"}, d2 = {"createDeferredValue", "Lexpo/modules/kotlin/types/DeferredValue;", "value", "", "wasConverted", "", "typeConverter", "Lexpo/modules/kotlin/types/TypeConverter;", "expectedType", "Lexpo/modules/kotlin/jni/ExpectedType;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "tryToConvert", "createDeferredValues", "", "list", "Lkotlin/Pair;", "typeList", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class EitherTypeConverterKt {
    private static final DeferredValue createDeferredValue(Object value, boolean wasConverted, TypeConverter<?> typeConverter, ExpectedType expectedType, ConverterContext context) {
        Object convertedValue;
        for (SingleType type : expectedType.getInnerPossibleTypes()) {
            if (wasConverted) {
                return new UnconvertedValue(value, typeConverter, context);
            }
            if ((type.getExpectedCppType().getClazz().isInstance(value) || (value instanceof Dynamic)) && (convertedValue = tryToConvert(typeConverter, value, context)) != null) {
                return new ConvertedValue(convertedValue);
            }
        }
        return IncompatibleValue.INSTANCE;
    }

    private static final Object tryToConvert(TypeConverter<?> typeConverter, Object value, ConverterContext context) {
        try {
            if (typeConverter.isTrivial() && !(value instanceof Dynamic)) {
                return value;
            }
            return typeConverter.convert(value, context, true);
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<DeferredValue> createDeferredValues(Object value, ConverterContext context, List<? extends Pair<ExpectedType, ? extends TypeConverter<?>>> list, List<TypeDescriptor> list2) {
        boolean wasConverted = false;
        List<? extends Pair<ExpectedType, ? extends TypeConverter<?>>> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            ExpectedType expectedType = (ExpectedType) pair.component1();
            TypeConverter converter = (TypeConverter) pair.component2();
            DeferredValue deferredValue = createDeferredValue(value, wasConverted, converter, expectedType, context);
            if (deferredValue instanceof ConvertedValue) {
                wasConverted = true;
            }
            destination$iv$iv.add(deferredValue);
        }
        List result = (List) destination$iv$iv;
        if (!wasConverted) {
            throw new TypeCastException("Cannot cast '" + value + "' to 'Either<" + CollectionsKt.joinToString$default(list2, ", ", null, null, 0, null, new Function1() { // from class: expo.modules.kotlin.types.EitherTypeConverterKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EitherTypeConverterKt.createDeferredValues$lambda$1((TypeDescriptor) obj);
                }
            }, 30, null) + ">'");
        }
        return result;
    }

    static final CharSequence createDeferredValues$lambda$1(TypeDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }
}
