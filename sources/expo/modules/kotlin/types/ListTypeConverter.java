package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.CollectionElementCastException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor$params$1$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ListTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lexpo/modules/kotlin/types/ListTypeConverter;", "Lexpo/modules/kotlin/types/DynamicAwareTypeConverters;", "", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "listType", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "elementConverter", "Lexpo/modules/kotlin/types/TypeConverter;", "convertFromDynamic", "value", "Lcom/facebook/react/bridge/Dynamic;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "", "convertFromAny", "", "convertFromReadableArray", "jsArray", "Lcom/facebook/react/bridge/ReadableArray;", "getCppRequiredTypes", "Lexpo/modules/kotlin/jni/ExpectedType;", "isTrivial", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ListTypeConverter extends DynamicAwareTypeConverters<List<?>> {
    private final TypeConverter<?> elementConverter;
    private final TypeDescriptor listType;

    public ListTypeConverter(TypeConverterProvider converterProvider, TypeDescriptor listType) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(listType, "listType");
        this.listType = listType;
        TypeDescriptor this_$iv = this.listType;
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
        Object objFirst = CollectionsKt.first((List<? extends Object>) listEmptyList);
        if (objFirst == null) {
            throw new IllegalArgumentException("The list type should contain the type of elements.".toString());
        }
        this.elementConverter = converterProvider.obtainTypeConverter((TypeDescriptor) objFirst);
    }

    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public List<?> convertFromDynamic(Dynamic value, ConverterContext context, boolean forceConversion) throws CollectionElementCastException, DynamicCastException {
        UnexpectedException cause;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        if (value.getType() != ReadableType.Array) {
            int $i$f$exceptionDecorator = 0;
            try {
                return CollectionsKt.listOf(this.elementConverter.convert(value, context, forceConversion));
            } catch (Throwable th) {
                e$iv = th;
                if (e$iv instanceof CodedException) {
                    cause = (CodedException) e$iv;
                } else {
                    cause = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
                }
                TypeDescriptor typeDescriptor = this.listType;
                TypeDescriptor this_$iv = this.listType;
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
                        Throwable e$iv = e$iv;
                        RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                        destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv$iv$iv)));
                        index$iv$iv$iv = index$iv$iv$iv2;
                        e$iv = e$iv;
                        $i$f$exceptionDecorator = $i$f$exceptionDecorator;
                    }
                    listEmptyList = (List) destination$iv$iv$iv;
                } else {
                    if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    listEmptyList = CollectionsKt.emptyList();
                }
                throw new CollectionElementCastException(typeDescriptor, (TypeDescriptor) CollectionsKt.first(listEmptyList), (KClass<?>) Reflection.getOrCreateKotlinClass(value.getClass()), cause);
            }
        }
        ReadableArray jsArray = value.asArray();
        if (jsArray != null) {
            return convertFromReadableArray(jsArray, context, forceConversion);
        }
        throw new DynamicCastException((KClass<?>) Reflection.getOrCreateKotlinClass(ReadableArray.class));
    }

    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public List<?> convertFromAny(Object value, ConverterContext context, boolean forceConversion) throws CollectionElementCastException {
        UnexpectedException cause;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.elementConverter.isTrivial() && !forceConversion) {
            return (List) value;
        }
        Iterable $this$map$iv = (List) value;
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            try {
                destination$iv$iv.add(this.elementConverter.convert(item$iv$iv, context, forceConversion));
            } catch (Throwable e$iv) {
                if (e$iv instanceof CodedException) {
                    cause = (CodedException) e$iv;
                } else {
                    cause = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
                }
                TypeDescriptor typeDescriptor = this.listType;
                TypeDescriptor this_$iv = this.listType;
                int $i$f$getParams = 0;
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
                        int $i$f$getParams2 = $i$f$getParams;
                        int $i$f$getParams3 = index$iv$iv$iv;
                        destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, $i$f$getParams3)));
                        index$iv$iv$iv = index$iv$iv$iv2;
                        $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv2;
                        $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv;
                        $i$f$map = $i$f$map;
                        $i$f$getParams = $i$f$getParams2;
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
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095 A[Catch: all -> 0x0149, TryCatch #3 {all -> 0x0149, blocks: (B:14:0x0041, B:26:0x007e, B:28:0x0095, B:30:0x0099, B:20:0x0052, B:25:0x0076), top: B:65:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0149, TRY_LEAVE, TryCatch #3 {all -> 0x0149, blocks: (B:14:0x0041, B:26:0x007e, B:28:0x0095, B:30:0x0099, B:20:0x0052, B:25:0x0076), top: B:65:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6 A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:34:0x00ae, B:35:0x00c0, B:37:0x00c6, B:39:0x00ce, B:40:0x00d1, B:41:0x00ff, B:50:0x0131, B:51:0x0146, B:44:0x010e, B:46:0x011c, B:47:0x0121, B:48:0x0126, B:49:0x0127), top: B:62:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:34:0x00ae, B:35:0x00c0, B:37:0x00c6, B:39:0x00ce, B:40:0x00d1, B:41:0x00ff, B:50:0x0131, B:51:0x0146, B:44:0x010e, B:46:0x011c, B:47:0x0121, B:48:0x0126, B:49:0x0127), top: B:62:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x010e A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:34:0x00ae, B:35:0x00c0, B:37:0x00c6, B:39:0x00ce, B:40:0x00d1, B:41:0x00ff, B:50:0x0131, B:51:0x0146, B:44:0x010e, B:46:0x011c, B:47:0x0121, B:48:0x0126, B:49:0x0127), top: B:62:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x011c A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:34:0x00ae, B:35:0x00c0, B:37:0x00c6, B:39:0x00ce, B:40:0x00d1, B:41:0x00ff, B:50:0x0131, B:51:0x0146, B:44:0x010e, B:46:0x011c, B:47:0x0121, B:48:0x0126, B:49:0x0127), top: B:62:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0121 A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:34:0x00ae, B:35:0x00c0, B:37:0x00c6, B:39:0x00ce, B:40:0x00d1, B:41:0x00ff, B:50:0x0131, B:51:0x0146, B:44:0x010e, B:46:0x011c, B:47:0x0121, B:48:0x0126, B:49:0x0127), top: B:62:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0127 A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:34:0x00ae, B:35:0x00c0, B:37:0x00c6, B:39:0x00ce, B:40:0x00d1, B:41:0x00ff, B:50:0x0131, B:51:0x0146, B:44:0x010e, B:46:0x011c, B:47:0x0121, B:48:0x0126, B:49:0x0127), top: B:62:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1 A[SYNTHETIC] */
    private final List<?> convertFromReadableArray(ReadableArray jsArray, ConverterContext context, boolean forceConversion) throws Throwable {
        UnexpectedException cause;
        TypeDescriptor this_$iv;
        RawTypeDescriptor typeInfo;
        List listEmptyList;
        Iterable $this$mapIndexed$iv$iv;
        Collection destination$iv$iv$iv;
        Iterable $this$mapIndexedTo$iv$iv$iv;
        int index$iv$iv$iv;
        int size = jsArray.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            int index = i;
            Dynamic $this$recycle$iv = jsArray.getDynamic(index);
            try {
                try {
                    Object objConvert = this.elementConverter.convert($this$recycle$iv, context, forceConversion);
                    $this$recycle$iv.recycle();
                    arrayList.add(objConvert);
                } catch (Throwable th) {
                    e$iv = th;
                    Throwable $this$toCodedException$iv$iv = e$iv;
                    try {
                        try {
                            try {
                                if (!($this$toCodedException$iv$iv instanceof CodedException)) {
                                    if ($this$toCodedException$iv$iv instanceof expo.modules.core.errors.CodedException) {
                                        String code = ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCode();
                                        String message = ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getMessage();
                                        Throwable e$iv = ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCause();
                                        cause = new CodedException(code, message, e$iv);
                                    } else {
                                        cause = new UnexpectedException($this$toCodedException$iv$iv);
                                    }
                                    TypeDescriptor typeDescriptor = this.listType;
                                    this_$iv = this.listType;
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
                                                    CollectionsKt.throwIndexOverflow();
                                                }
                                                RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                                                int index$iv = index$iv$iv$iv;
                                                destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv)));
                                                index$iv$iv$iv = index$iv$iv$iv2;
                                                $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv;
                                                $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv;
                                                this_$iv = this_$iv;
                                            }
                                            listEmptyList = (List) destination$iv$iv$iv;
                                        } catch (Throwable th2) {
                                            e$iv = th2;
                                            $this$recycle$iv.recycle();
                                            throw e$iv;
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
                                    while (r22.hasNext()) {
                                        int index$iv$iv$iv3 = index$iv$iv$iv + 1;
                                        if (index$iv$iv$iv < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        RawTypeDescriptor descriptor$iv2 = (RawTypeDescriptor) item$iv$iv$iv;
                                        int index$iv2 = index$iv$iv$iv;
                                        destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv2, new TypeDescriptor$params$1$1(this_$iv, index$iv2)));
                                        index$iv$iv$iv = index$iv$iv$iv3;
                                        $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv;
                                        $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv;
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
                            } catch (Throwable th3) {
                                e$iv = th3;
                            }
                            TypeDescriptor typeDescriptor2 = this.listType;
                            this_$iv = this.listType;
                            typeInfo = this_$iv.getTypeInfo();
                        } catch (Throwable th4) {
                            e$iv = th4;
                        }
                    } catch (Throwable th5) {
                        e$iv = th5;
                    }
                }
            } catch (Throwable th6) {
                e$iv = th6;
            }
        }
        return arrayList;
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    /* JADX INFO: renamed from: getCppRequiredTypes */
    public ExpectedType get$cppRequireType() {
        return ExpectedType.INSTANCE.forList(this.elementConverter.get$cppRequireType());
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    public boolean isTrivial() {
        return this.elementConverter.isTrivial();
    }
}
