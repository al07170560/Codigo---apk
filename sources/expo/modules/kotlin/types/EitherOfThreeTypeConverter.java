package expo.modules.kotlin.types;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor$params$1$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EitherTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u0002*\b\b\u0002\u0010\u0004*\u00020\u00022\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00040\u00060\u0005B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J2\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lexpo/modules/kotlin/types/EitherOfThreeTypeConverter;", "FirstType", "", "SecondType", "ThirdType", "Lexpo/modules/kotlin/types/NonNullableTypeConverter;", "Lexpo/modules/kotlin/types/EitherOfThree;", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "eitherTypeDescriptor", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "firstJavaType", "secondJavaType", "thirdJavaType", "firstTypeConverter", "Lexpo/modules/kotlin/types/TypeConverter;", "secondTypeConverter", "thirdTypeConverter", "firstType", "Lexpo/modules/kotlin/jni/ExpectedType;", "secondType", "thirdType", "isTrivial", "", "convertNonNullable", "value", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "getCppRequiredTypes", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EitherOfThreeTypeConverter<FirstType, SecondType, ThirdType> extends NonNullableTypeConverter<EitherOfThree<FirstType, SecondType, ThirdType>> {
    private final TypeDescriptor firstJavaType;
    private final ExpectedType firstType;
    private final TypeConverter<?> firstTypeConverter;
    private final TypeDescriptor secondJavaType;
    private final ExpectedType secondType;
    private final TypeConverter<?> secondTypeConverter;
    private final TypeDescriptor thirdJavaType;
    private final ExpectedType thirdType;
    private final TypeConverter<?> thirdTypeConverter;

    public EitherOfThreeTypeConverter(TypeConverterProvider converterProvider, TypeDescriptor eitherTypeDescriptor) {
        List listEmptyList;
        String str;
        List listEmptyList2;
        List listEmptyList3;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(eitherTypeDescriptor, "eitherTypeDescriptor");
        RawTypeDescriptor typeInfo = eitherTypeDescriptor.getTypeInfo();
        if (typeInfo instanceof RawTypeDescriptor.Simple) {
            listEmptyList = CollectionsKt.emptyList();
        } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) eitherTypeDescriptor.getTypeInfo()).getParams();
            Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv, 10));
            int index$iv$iv$iv = 0;
            for (Object item$iv$iv$iv : $this$mapIndexed$iv$iv) {
                int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                if (index$iv$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(eitherTypeDescriptor, index$iv$iv$iv)));
                index$iv$iv$iv = index$iv$iv$iv2;
            }
            listEmptyList = (List) destination$iv$iv$iv;
        } else {
            if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        Object orNull = CollectionsKt.getOrNull(listEmptyList, 0);
        String str2 = "Required value was null.";
        if (orNull == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.firstJavaType = (TypeDescriptor) orNull;
        int $i$f$getParams = 0;
        RawTypeDescriptor typeInfo2 = eitherTypeDescriptor.getTypeInfo();
        if (typeInfo2 instanceof RawTypeDescriptor.Simple) {
            listEmptyList2 = CollectionsKt.emptyList();
            str = "Required value was null.";
        } else if (typeInfo2 instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv2 = ((RawTypeDescriptor.Parameterized) eitherTypeDescriptor.getTypeInfo()).getParams();
            Collection destination$iv$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv2, 10));
            int index$iv$iv$iv3 = 0;
            for (Object item$iv$iv$iv2 : $this$mapIndexed$iv$iv2) {
                int index$iv$iv$iv4 = index$iv$iv$iv3 + 1;
                if (index$iv$iv$iv3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv2 = (RawTypeDescriptor) item$iv$iv$iv2;
                destination$iv$iv$iv2.add(new TypeDescriptor(descriptor$iv2, new TypeDescriptor$params$1$1(eitherTypeDescriptor, index$iv$iv$iv3)));
                index$iv$iv$iv3 = index$iv$iv$iv4;
                str2 = str2;
                $i$f$getParams = $i$f$getParams;
            }
            str = str2;
            listEmptyList2 = (List) destination$iv$iv$iv2;
        } else {
            str = "Required value was null.";
            if (!Intrinsics.areEqual(typeInfo2, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList2 = CollectionsKt.emptyList();
        }
        Object orNull2 = CollectionsKt.getOrNull(listEmptyList2, 1);
        if (orNull2 == null) {
            throw new IllegalArgumentException(str.toString());
        }
        this.secondJavaType = (TypeDescriptor) orNull2;
        int $i$f$getParams2 = 0;
        RawTypeDescriptor typeInfo3 = eitherTypeDescriptor.getTypeInfo();
        if (typeInfo3 instanceof RawTypeDescriptor.Simple) {
            listEmptyList3 = CollectionsKt.emptyList();
        } else if (typeInfo3 instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv3 = ((RawTypeDescriptor.Parameterized) eitherTypeDescriptor.getTypeInfo()).getParams();
            Collection destination$iv$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv3, 10));
            int index$iv$iv$iv5 = 0;
            for (Object item$iv$iv$iv3 : $this$mapIndexed$iv$iv3) {
                int index$iv$iv$iv6 = index$iv$iv$iv5 + 1;
                if (index$iv$iv$iv5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv3 = (RawTypeDescriptor) item$iv$iv$iv3;
                destination$iv$iv$iv3.add(new TypeDescriptor(descriptor$iv3, new TypeDescriptor$params$1$1(eitherTypeDescriptor, index$iv$iv$iv5)));
                index$iv$iv$iv5 = index$iv$iv$iv6;
                $i$f$getParams2 = $i$f$getParams2;
            }
            listEmptyList3 = (List) destination$iv$iv$iv3;
        } else {
            if (!Intrinsics.areEqual(typeInfo3, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList3 = CollectionsKt.emptyList();
        }
        Object orNull3 = CollectionsKt.getOrNull(listEmptyList3, 2);
        if (orNull3 == null) {
            throw new IllegalArgumentException(str.toString());
        }
        this.thirdJavaType = (TypeDescriptor) orNull3;
        this.firstTypeConverter = converterProvider.obtainTypeConverter(this.firstJavaType);
        this.secondTypeConverter = converterProvider.obtainTypeConverter(this.secondJavaType);
        this.thirdTypeConverter = converterProvider.obtainTypeConverter(this.thirdJavaType);
        this.firstType = this.firstTypeConverter.get$cppRequireType();
        this.secondType = this.secondTypeConverter.get$cppRequireType();
        this.thirdType = this.thirdTypeConverter.get$cppRequireType();
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    public boolean isTrivial() {
        return false;
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter
    public EitherOfThree<FirstType, SecondType, ThirdType> convertNonNullable(Object value, ConverterContext context, boolean forceConversion) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        List typeList = CollectionsKt.listOf((Object[]) new TypeDescriptor[]{this.firstJavaType, this.secondJavaType, this.thirdJavaType});
        List deferredValues = EitherTypeConverterKt.createDeferredValues(value, context, CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(this.firstType, this.firstTypeConverter), TuplesKt.to(this.secondType, this.secondTypeConverter), TuplesKt.to(this.thirdType, this.thirdTypeConverter)}), typeList);
        return new EitherOfThree<>(value, CollectionsKt.toMutableList((Collection) deferredValues), typeList);
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    /* JADX INFO: renamed from: getCppRequiredTypes */
    public ExpectedType get$cppRequireType() {
        return ExpectedType.INSTANCE.merge(this.firstType, this.secondType, this.thirdType);
    }
}
