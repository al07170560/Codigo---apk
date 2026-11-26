package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.CollectionElementCastException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor$params$1$1;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ArrayTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012J)\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lexpo/modules/kotlin/types/ArrayTypeConverter;", "Lexpo/modules/kotlin/types/DynamicAwareTypeConverters;", "", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "arrayType", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "arrayElementConverter", "Lexpo/modules/kotlin/types/TypeConverter;", "convertFromDynamic", "value", "Lcom/facebook/react/bridge/Dynamic;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "", "(Lcom/facebook/react/bridge/Dynamic;Lexpo/modules/kotlin/types/ConverterContext;Z)[Ljava/lang/Object;", "convertFromAny", "", "(Ljava/lang/Object;Lexpo/modules/kotlin/types/ConverterContext;Z)[Ljava/lang/Object;", "createTypedArray", "size", "", "(I)[Ljava/lang/Object;", "getCppRequiredTypes", "Lexpo/modules/kotlin/jni/ExpectedType;", "isTrivial", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArrayTypeConverter extends DynamicAwareTypeConverters<Object[]> {
    private final TypeConverter<?> arrayElementConverter;
    private final TypeDescriptor arrayType;

    public ArrayTypeConverter(TypeConverterProvider converterProvider, TypeDescriptor arrayType) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(arrayType, "arrayType");
        this.arrayType = arrayType;
        TypeDescriptor this_$iv = this.arrayType;
        int $i$f$getParams = 0;
        RawTypeDescriptor typeInfo = this_$iv.getTypeInfo();
        if (typeInfo instanceof RawTypeDescriptor.Simple) {
            listEmptyList = CollectionsKt.emptyList();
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
                $i$f$getParams = $i$f$getParams;
            }
            listEmptyList = (List) destination$iv$iv$iv;
        } else {
            if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) listEmptyList);
        if (objFirstOrNull == null) {
            throw new IllegalArgumentException("The array type should contain the type of the elements.".toString());
        }
        this.arrayElementConverter = converterProvider.obtainTypeConverter((TypeDescriptor) objFirstOrNull);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:16:0x0054, B:28:0x0093, B:30:0x00a9, B:32:0x00ad, B:22:0x0065, B:27:0x008b), top: B:69:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #1 {all -> 0x0163, blocks: (B:16:0x0054, B:28:0x0093, B:30:0x00a9, B:32:0x00ad, B:22:0x0065, B:27:0x008b), top: B:69:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x00bc, B:35:0x00d2, B:37:0x00d8, B:44:0x00e9), top: B:73:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:50:0x012a A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:46:0x00fe, B:47:0x0119, B:56:0x014d, B:57:0x0160, B:50:0x012a, B:52:0x0138, B:53:0x013d, B:54:0x0142, B:55:0x0143), top: B:68:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0138 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:46:0x00fe, B:47:0x0119, B:56:0x014d, B:57:0x0160, B:50:0x012a, B:52:0x0138, B:53:0x013d, B:54:0x0142, B:55:0x0143), top: B:68:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x013d A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:46:0x00fe, B:47:0x0119, B:56:0x014d, B:57:0x0160, B:50:0x012a, B:52:0x0138, B:53:0x013d, B:54:0x0142, B:55:0x0143), top: B:68:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0143 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:46:0x00fe, B:47:0x0119, B:56:0x014d, B:57:0x0160, B:50:0x012a, B:52:0x0138, B:53:0x013d, B:54:0x0142, B:55:0x0143), top: B:68:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Object[] convertFromDynamic(Dynamic value, ConverterContext context, boolean forceConversion) throws Throwable {
        UnexpectedException cause;
        TypeDescriptor this_$iv;
        RawTypeDescriptor typeInfo;
        List listEmptyList;
        Iterable $this$mapIndexed$iv$iv;
        Collection destination$iv$iv$iv;
        Iterable $this$mapIndexedTo$iv$iv$iv;
        int index$iv$iv$iv;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        ReadableArray jsArray = value.asArray();
        if (jsArray == null) {
            throw new DynamicCastException((KClass<?>) Reflection.getOrCreateKotlinClass(ReadableArray.class));
        }
        Object[] array = createTypedArray(jsArray.size());
        int size = jsArray.size();
        for (int i = 0; i < size; i++) {
            Dynamic $this$recycle$iv = jsArray.getDynamic(i);
            try {
                try {
                    Object objConvert = this.arrayElementConverter.convert($this$recycle$iv, context, forceConversion);
                    $this$recycle$iv.recycle();
                    array[i] = objConvert;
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
                                    TypeDescriptor typeDescriptor = this.arrayType;
                                    this_$iv = this.arrayType;
                                    typeInfo = this_$iv.getTypeInfo();
                                    if (!(typeInfo instanceof RawTypeDescriptor.Simple)) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                                        $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) this_$iv.getTypeInfo()).getParams();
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
                                                Iterable $this$mapIndexed$iv$iv2 = $this$mapIndexed$iv$iv;
                                                Iterable $this$mapIndexedTo$iv$iv$iv2 = $this$mapIndexedTo$iv$iv$iv;
                                                Object[] array2 = array;
                                                int index$iv = index$iv$iv$iv;
                                                destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv)));
                                                index$iv$iv$iv = index$iv$iv$iv2;
                                                $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv2;
                                                $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv2;
                                                array = array2;
                                                this_$iv = this_$iv;
                                            }
                                            listEmptyList = (List) destination$iv$iv$iv;
                                        } catch (Throwable th3) {
                                            e$iv = th3;
                                        }
                                    } else {
                                        if (Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    throw new CollectionElementCastException(typeDescriptor, (TypeDescriptor) CollectionsKt.first(listEmptyList), $this$recycle$iv.getType(), cause);
                                }
                                cause = (CodedException) $this$toCodedException$iv$iv;
                                if (!(typeInfo instanceof RawTypeDescriptor.Simple)) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                                    $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) this_$iv.getTypeInfo()).getParams();
                                    destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv, 10));
                                    $this$mapIndexedTo$iv$iv$iv = $this$mapIndexed$iv$iv;
                                    index$iv$iv$iv = 0;
                                    while (r21.hasNext()) {
                                        int index$iv$iv$iv3 = index$iv$iv$iv + 1;
                                        if (index$iv$iv$iv < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        RawTypeDescriptor descriptor$iv2 = (RawTypeDescriptor) item$iv$iv$iv;
                                        Iterable $this$mapIndexed$iv$iv3 = $this$mapIndexed$iv$iv;
                                        Iterable $this$mapIndexedTo$iv$iv$iv3 = $this$mapIndexedTo$iv$iv$iv;
                                        Object[] array3 = array;
                                        int index$iv2 = index$iv$iv$iv;
                                        destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv2, new TypeDescriptor$params$1$1(this_$iv, index$iv2)));
                                        index$iv$iv$iv = index$iv$iv$iv3;
                                        $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv3;
                                        $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv3;
                                        array = array3;
                                        this_$iv = this_$iv;
                                    }
                                    listEmptyList = (List) destination$iv$iv$iv;
                                } else {
                                    if (Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                throw new CollectionElementCastException(typeDescriptor, (TypeDescriptor) CollectionsKt.first(listEmptyList), $this$recycle$iv.getType(), cause);
                            } catch (Throwable th4) {
                                e$iv = th4;
                            }
                            TypeDescriptor typeDescriptor2 = this.arrayType;
                            this_$iv = this.arrayType;
                            typeInfo = this_$iv.getTypeInfo();
                        } catch (Throwable th5) {
                            e$iv = th5;
                        }
                    } catch (Throwable th6) {
                        e$iv = th6;
                    }
                }
            } catch (Throwable th7) {
                e$iv = th7;
            }
        }
        return array;
    }

    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Object[] convertFromAny(Object value, ConverterContext context, boolean forceConversion) throws CollectionElementCastException {
        UnexpectedException cause;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.arrayElementConverter.isTrivial() && !forceConversion) {
            return (Object[]) value;
        }
        Object[] $this$map$iv = (Object[]) value;
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        Object[] $this$mapTo$iv$iv = $this$map$iv;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            try {
                destination$iv$iv.add(this.arrayElementConverter.convert(item$iv$iv, context, forceConversion));
            } catch (Throwable e$iv) {
                if (e$iv instanceof CodedException) {
                    cause = (CodedException) e$iv;
                } else {
                    cause = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
                }
                TypeDescriptor typeDescriptor = this.arrayType;
                TypeDescriptor this_$iv = this.arrayType;
                RawTypeDescriptor typeInfo = this_$iv.getTypeInfo();
                if (typeInfo instanceof RawTypeDescriptor.Simple) {
                    listEmptyList = CollectionsKt.emptyList();
                } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                    Iterable $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) this_$iv.getTypeInfo()).getParams();
                    Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv, 10));
                    Iterable $this$mapIndexedTo$iv$iv$iv = $this$mapIndexed$iv$iv;
                    int index$iv$iv$iv = 0;
                    for (Object item$iv$iv$iv : $this$mapIndexedTo$iv$iv$iv) {
                        int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                        if (index$iv$iv$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Iterable $this$mapIndexed$iv$iv2 = $this$mapIndexed$iv$iv;
                        RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                        Object[] $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                        int index$iv = index$iv$iv$iv;
                        destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv)));
                        index$iv$iv$iv = index$iv$iv$iv2;
                        $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv2;
                        $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv;
                        $i$f$map = $i$f$map;
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                    }
                    listEmptyList = (List) destination$iv$iv$iv;
                } else {
                    if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    listEmptyList = CollectionsKt.emptyList();
                }
                TypeDescriptor typeDescriptor2 = (TypeDescriptor) CollectionsKt.first(listEmptyList);
                Intrinsics.checkNotNull(item$iv$iv);
                throw new CollectionElementCastException(typeDescriptor, typeDescriptor2, (KClass<?>) Reflection.getOrCreateKotlinClass(item$iv$iv.getClass()), cause);
            }
        }
        Collection $this$toTypedArray$iv = (List) destination$iv$iv;
        return $this$toTypedArray$iv.toArray(new Object[0]);
    }

    private final Object[] createTypedArray(int size) {
        List listEmptyList;
        TypeDescriptor this_$iv = this.arrayType;
        RawTypeDescriptor typeInfo = this_$iv.getTypeInfo();
        if (typeInfo instanceof RawTypeDescriptor.Simple) {
            listEmptyList = CollectionsKt.emptyList();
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
            }
            listEmptyList = (List) destination$iv$iv$iv;
        } else {
            if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        Object objNewInstance = Array.newInstance(ClassExtensionsKt.toBoxedIfPrimitive(((TypeDescriptor) CollectionsKt.first(listEmptyList)).getTypeInfo().getJClass()), size);
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return (Object[]) objNewInstance;
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    /* JADX INFO: renamed from: getCppRequiredTypes */
    public ExpectedType get$cppRequireType() {
        return ExpectedType.INSTANCE.forArray(this.arrayElementConverter.get$cppRequireType());
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    public boolean isTrivial() {
        return this.arrayElementConverter.isTrivial();
    }
}
