package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.CollectionElementCastException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.CppType;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor$params$1$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: PairTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0015\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J*\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lexpo/modules/kotlin/types/PairTypeConverter;", "Lexpo/modules/kotlin/types/DynamicAwareTypeConverters;", "Lkotlin/Pair;", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "pairType", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "converters", "", "Lexpo/modules/kotlin/types/TypeConverter;", "", "convertFromDynamic", "value", "Lcom/facebook/react/bridge/Dynamic;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "", "convertFromAny", "convertFromReadableArray", "jsArray", "Lcom/facebook/react/bridge/ReadableArray;", "convertElement", "array", "index", "", "getCppRequiredTypes", "Lexpo/modules/kotlin/jni/ExpectedType;", "isTrivial", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PairTypeConverter extends DynamicAwareTypeConverters<Pair<?, ?>> {
    private final List<TypeConverter<? extends Object>> converters;
    private final TypeDescriptor pairType;

    public PairTypeConverter(TypeConverterProvider converterProvider, TypeDescriptor pairType) {
        TypeConverter[] typeConverterArr;
        List listEmptyList;
        List listEmptyList2;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(pairType, "pairType");
        this.pairType = pairType;
        TypeConverter[] typeConverterArr2 = new TypeConverter[2];
        TypeDescriptor this_$iv = this.pairType;
        RawTypeDescriptor typeInfo = this_$iv.getTypeInfo();
        if (typeInfo instanceof RawTypeDescriptor.Simple) {
            listEmptyList = CollectionsKt.emptyList();
            typeConverterArr = typeConverterArr2;
        } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) this_$iv.getTypeInfo()).getParams();
            Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv, 10));
            int index$iv$iv$iv = 0;
            for (Object item$iv$iv$iv : $this$mapIndexed$iv$iv) {
                int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                if (index$iv$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv$iv$iv)));
                index$iv$iv$iv = index$iv$iv$iv2;
                typeConverterArr2 = typeConverterArr2;
            }
            typeConverterArr = typeConverterArr2;
            listEmptyList = (List) destination$iv$iv$iv;
        } else {
            typeConverterArr = typeConverterArr2;
            if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        Object orNull = CollectionsKt.getOrNull(listEmptyList, 0);
        if (orNull == null) {
            throw new IllegalArgumentException("The pair type should contain the type of the first parameter.".toString());
        }
        typeConverterArr[0] = converterProvider.obtainTypeConverter((TypeDescriptor) orNull);
        TypeDescriptor this_$iv2 = this.pairType;
        int $i$f$getParams = 0;
        RawTypeDescriptor typeInfo2 = this_$iv2.getTypeInfo();
        if (typeInfo2 instanceof RawTypeDescriptor.Simple) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else if (typeInfo2 instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv2 = ((RawTypeDescriptor.Parameterized) this_$iv2.getTypeInfo()).getParams();
            Collection destination$iv$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv2, 10));
            int index$iv$iv$iv3 = 0;
            for (Object item$iv$iv$iv2 : $this$mapIndexed$iv$iv2) {
                int index$iv$iv$iv4 = index$iv$iv$iv3 + 1;
                if (index$iv$iv$iv3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv2 = (RawTypeDescriptor) item$iv$iv$iv2;
                destination$iv$iv$iv2.add(new TypeDescriptor(descriptor$iv2, new TypeDescriptor$params$1$1(this_$iv2, index$iv$iv$iv3)));
                index$iv$iv$iv3 = index$iv$iv$iv4;
                $i$f$getParams = $i$f$getParams;
            }
            listEmptyList2 = (List) destination$iv$iv$iv2;
        } else {
            if (!Intrinsics.areEqual(typeInfo2, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList2 = CollectionsKt.emptyList();
        }
        Object orNull2 = CollectionsKt.getOrNull(listEmptyList2, 1);
        if (orNull2 == null) {
            throw new IllegalArgumentException("The pair type should contain the type of the second parameter.".toString());
        }
        typeConverterArr[1] = converterProvider.obtainTypeConverter((TypeDescriptor) orNull2);
        this.converters = CollectionsKt.listOf((Object[]) typeConverterArr);
    }

    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Pair<?, ?> convertFromDynamic(Dynamic value, ConverterContext context, boolean forceConversion) throws DynamicCastException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        ReadableArray jsArray = value.asArray();
        if (jsArray == null) {
            throw new DynamicCastException((KClass<?>) Reflection.getOrCreateKotlinClass(ReadableArray.class));
        }
        return convertFromReadableArray(jsArray, context, forceConversion);
    }

    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Pair<?, ?> convertFromAny(Object value, ConverterContext context, boolean forceConversion) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        if (value instanceof ReadableArray) {
            return convertFromReadableArray((ReadableArray) value, context, forceConversion);
        }
        return (Pair) value;
    }

    private final Pair<?, ?> convertFromReadableArray(ReadableArray jsArray, ConverterContext context, boolean forceConversion) {
        return new Pair<>(convertElement(context, jsArray, 0, forceConversion), convertElement(context, jsArray, 1, forceConversion));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007c A[Catch: all -> 0x0137, TryCatch #2 {all -> 0x0137, blocks: (B:13:0x0033, B:24:0x0068, B:26:0x007c, B:28:0x0080, B:19:0x0042, B:23:0x0061), top: B:63:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0080 A[Catch: all -> 0x0137, TRY_LEAVE, TryCatch #2 {all -> 0x0137, blocks: (B:13:0x0033, B:24:0x0068, B:26:0x007c, B:28:0x0080, B:19:0x0042, B:23:0x0061), top: B:63:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad A[Catch: all -> 0x00f6, TRY_LEAVE, TryCatch #1 {all -> 0x00f6, blocks: (B:30:0x0095, B:31:0x00a7, B:33:0x00ad, B:40:0x00be), top: B:61:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:42:0x00cd, B:43:0x00ec, B:52:0x0121, B:53:0x0134, B:46:0x00fa, B:48:0x010a, B:49:0x010f, B:50:0x0114, B:51:0x0115), top: B:60:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x010a A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:42:0x00cd, B:43:0x00ec, B:52:0x0121, B:53:0x0134, B:46:0x00fa, B:48:0x010a, B:49:0x010f, B:50:0x0114, B:51:0x0115), top: B:60:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010f A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:42:0x00cd, B:43:0x00ec, B:52:0x0121, B:53:0x0134, B:46:0x00fa, B:48:0x010a, B:49:0x010f, B:50:0x0114, B:51:0x0115), top: B:60:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0115 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:42:0x00cd, B:43:0x00ec, B:52:0x0121, B:53:0x0134, B:46:0x00fa, B:48:0x010a, B:49:0x010f, B:50:0x0114, B:51:0x0115), top: B:60:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final Object convertElement(ConverterContext context, ReadableArray array, int index, boolean forceConversion) throws Throwable {
        Dynamic $this$recycle$iv;
        UnexpectedException cause;
        TypeDescriptor this_$iv;
        RawTypeDescriptor typeInfo;
        Dynamic $this$convertElement_u24lambda_u244;
        List listEmptyList;
        Collection destination$iv$iv$iv;
        Iterable $this$mapIndexedTo$iv$iv$iv;
        int index$iv$iv$iv;
        Dynamic $this$recycle$iv2 = array.getDynamic(index);
        int $i$f$recycle = 0;
        Dynamic $this$convertElement_u24lambda_u245 = $this$recycle$iv2;
        try {
            try {
                Object objConvert = ((TypeConverter) this.converters.get(index)).convert($this$convertElement_u24lambda_u245, context, forceConversion);
                $this$recycle$iv2.recycle();
                return objConvert;
            } catch (Throwable th) {
                e$iv = th;
                Throwable $this$toCodedException$iv$iv = e$iv;
                try {
                    try {
                        try {
                            if (!($this$toCodedException$iv$iv instanceof CodedException)) {
                                if ($this$toCodedException$iv$iv instanceof expo.modules.core.errors.CodedException) {
                                    cause = new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCause());
                                } else {
                                    cause = new UnexpectedException($this$toCodedException$iv$iv);
                                }
                                TypeDescriptor typeDescriptor = this.pairType;
                                this_$iv = this.pairType;
                                typeInfo = this_$iv.getTypeInfo();
                                if (!(typeInfo instanceof RawTypeDescriptor.Simple)) {
                                    $this$convertElement_u24lambda_u244 = $this$convertElement_u24lambda_u245;
                                    listEmptyList = CollectionsKt.emptyList();
                                } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                                    Iterable $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) this_$iv.getTypeInfo()).getParams();
                                    $this$recycle$iv = $this$recycle$iv2;
                                    try {
                                        destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv, 10));
                                        $this$mapIndexedTo$iv$iv$iv = $this$mapIndexed$iv$iv;
                                        index$iv$iv$iv = 0;
                                        for (Object item$iv$iv$iv : $this$mapIndexedTo$iv$iv$iv) {
                                            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                                            if (index$iv$iv$iv < 0) {
                                                try {
                                                    CollectionsKt.throwIndexOverflow();
                                                } catch (Throwable th2) {
                                                    e$iv = th2;
                                                    $this$recycle$iv.recycle();
                                                    throw e$iv;
                                                }
                                            }
                                            RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                                            Iterable $this$mapIndexedTo$iv$iv$iv2 = $this$mapIndexedTo$iv$iv$iv;
                                            int $i$f$recycle2 = $i$f$recycle;
                                            Dynamic $this$convertElement_u24lambda_u246 = $this$convertElement_u24lambda_u245;
                                            int index$iv = index$iv$iv$iv;
                                            destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv)));
                                            index$iv$iv$iv = index$iv$iv$iv2;
                                            $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv2;
                                            $i$f$recycle = $i$f$recycle2;
                                            $this$convertElement_u24lambda_u245 = $this$convertElement_u24lambda_u246;
                                        }
                                        $this$convertElement_u24lambda_u244 = $this$convertElement_u24lambda_u245;
                                        listEmptyList = (List) destination$iv$iv$iv;
                                    } catch (Throwable th3) {
                                        e$iv = th3;
                                    }
                                } else {
                                    $this$convertElement_u24lambda_u244 = $this$convertElement_u24lambda_u245;
                                    if (Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                throw new CollectionElementCastException(typeDescriptor, (TypeDescriptor) listEmptyList.get(index), $this$convertElement_u24lambda_u244.getType(), cause);
                            }
                            cause = (CodedException) $this$toCodedException$iv$iv;
                            if (!(typeInfo instanceof RawTypeDescriptor.Simple)) {
                                $this$convertElement_u24lambda_u244 = $this$convertElement_u24lambda_u245;
                                listEmptyList = CollectionsKt.emptyList();
                            } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                                Iterable $this$mapIndexed$iv$iv2 = ((RawTypeDescriptor.Parameterized) this_$iv.getTypeInfo()).getParams();
                                $this$recycle$iv = $this$recycle$iv2;
                                destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv2, 10));
                                $this$mapIndexedTo$iv$iv$iv = $this$mapIndexed$iv$iv2;
                                index$iv$iv$iv = 0;
                                while (r20.hasNext()) {
                                    int index$iv$iv$iv3 = index$iv$iv$iv + 1;
                                    if (index$iv$iv$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    RawTypeDescriptor descriptor$iv2 = (RawTypeDescriptor) item$iv$iv$iv;
                                    Iterable $this$mapIndexedTo$iv$iv$iv3 = $this$mapIndexedTo$iv$iv$iv;
                                    int $i$f$recycle3 = $i$f$recycle;
                                    Dynamic $this$convertElement_u24lambda_u247 = $this$convertElement_u24lambda_u245;
                                    int index$iv2 = index$iv$iv$iv;
                                    destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv2, new TypeDescriptor$params$1$1(this_$iv, index$iv2)));
                                    index$iv$iv$iv = index$iv$iv$iv3;
                                    $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv3;
                                    $i$f$recycle = $i$f$recycle3;
                                    $this$convertElement_u24lambda_u245 = $this$convertElement_u24lambda_u247;
                                }
                                $this$convertElement_u24lambda_u244 = $this$convertElement_u24lambda_u245;
                                listEmptyList = (List) destination$iv$iv$iv;
                            } else {
                                $this$convertElement_u24lambda_u244 = $this$convertElement_u24lambda_u245;
                                if (Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            throw new CollectionElementCastException(typeDescriptor, (TypeDescriptor) listEmptyList.get(index), $this$convertElement_u24lambda_u244.getType(), cause);
                        } catch (Throwable th4) {
                            e$iv = th4;
                        }
                        TypeDescriptor typeDescriptor2 = this.pairType;
                        this_$iv = this.pairType;
                        typeInfo = this_$iv.getTypeInfo();
                    } catch (Throwable th5) {
                        e$iv = th5;
                        $this$recycle$iv = $this$recycle$iv2;
                    }
                } catch (Throwable th6) {
                    e$iv = th6;
                    $this$recycle$iv = $this$recycle$iv2;
                }
            }
        } catch (Throwable th7) {
            e$iv = th7;
        }
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    /* JADX INFO: renamed from: getCppRequiredTypes */
    public ExpectedType get$cppRequireType() {
        return new ExpectedType(new SingleType(CppType.READABLE_ARRAY, null, 2, null));
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    public boolean isTrivial() {
        return false;
    }
}
