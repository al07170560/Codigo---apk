package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: MapTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J(\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J(\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lexpo/modules/kotlin/types/MapTypeConverter;", "Lexpo/modules/kotlin/types/DynamicAwareTypeConverters;", "", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "mapType", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "valueConverter", "Lexpo/modules/kotlin/types/TypeConverter;", "convertFromDynamic", "value", "Lcom/facebook/react/bridge/Dynamic;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "", "convertFromAny", "", "convertFromReadableMap", "jsMap", "Lcom/facebook/react/bridge/ReadableMap;", "getCppRequiredTypes", "Lexpo/modules/kotlin/jni/ExpectedType;", "isTrivial", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MapTypeConverter extends DynamicAwareTypeConverters<Map<?, ?>> {
    private final TypeDescriptor mapType;
    private final TypeConverter<?> valueConverter;

    public MapTypeConverter(TypeConverterProvider converterProvider, TypeDescriptor mapType) {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.mapType = mapType;
        TypeDescriptor this_$iv = this.mapType;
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
        if (Intrinsics.areEqual(((TypeDescriptor) CollectionsKt.first(listEmptyList)).getTypeInfo().getJClass(), String.class)) {
            TypeDescriptor this_$iv2 = this.mapType;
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
            Object orNull = CollectionsKt.getOrNull(listEmptyList2, 1);
            if (orNull == null) {
                throw new IllegalArgumentException("The map type should contain the key type.".toString());
            }
            this.valueConverter = converterProvider.obtainTypeConverter((TypeDescriptor) orNull);
            return;
        }
        int i = 0;
        TypeDescriptor this_$iv3 = this.mapType;
        int $i$f$getParams2 = 0;
        RawTypeDescriptor typeInfo3 = this_$iv3.getTypeInfo();
        if (typeInfo3 instanceof RawTypeDescriptor.Simple) {
            listEmptyList3 = CollectionsKt.emptyList();
        } else if (typeInfo3 instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv3 = ((RawTypeDescriptor.Parameterized) this_$iv3.getTypeInfo()).getParams();
            Collection destination$iv$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv3, 10));
            int index$iv$iv$iv5 = 0;
            for (Object item$iv$iv$iv3 : $this$mapIndexed$iv$iv3) {
                int index$iv$iv$iv6 = index$iv$iv$iv5 + 1;
                if (index$iv$iv$iv5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv3 = (RawTypeDescriptor) item$iv$iv$iv3;
                destination$iv$iv$iv3.add(new TypeDescriptor(descriptor$iv3, new TypeDescriptor$params$1$1(this_$iv3, index$iv$iv$iv5)));
                index$iv$iv$iv5 = index$iv$iv$iv6;
                i = i;
                $i$f$getParams2 = $i$f$getParams2;
            }
            listEmptyList3 = (List) destination$iv$iv$iv3;
        } else {
            if (!Intrinsics.areEqual(typeInfo3, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList3 = CollectionsKt.emptyList();
        }
        throw new IllegalArgumentException(("The map key type should be String, but received " + CollectionsKt.first(listEmptyList3) + ".").toString());
    }

    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Map<?, ?> convertFromDynamic(Dynamic value, ConverterContext context, boolean forceConversion) throws DynamicCastException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        ReadableMap jsMap = value.asMap();
        if (jsMap == null) {
            throw new DynamicCastException((KClass<?>) Reflection.getOrCreateKotlinClass(ReadableMap.class));
        }
        return convertFromReadableMap(jsMap, context, forceConversion);
    }

    @Override // expo.modules.kotlin.types.DynamicAwareTypeConverters
    public Map<?, ?> convertFromAny(Object value, ConverterContext context, boolean forceConversion) throws CollectionElementCastException {
        UnexpectedException cause;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.valueConverter.isTrivial() && !forceConversion) {
            return (Map) value;
        }
        Map $this$mapValues$iv = (Map) value;
        int $i$f$mapValues = 0;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        Iterator it = $this$associateByTo$iv$iv$iv.iterator();
        while (it.hasNext()) {
            Object element$iv$iv$iv = it.next();
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Object v = ((Map.Entry) element$iv$iv$iv).getValue();
            Iterator it2 = it;
            try {
                destination$iv$iv.put(key, this.valueConverter.convert(v, context, forceConversion));
                it = it2;
            } catch (Throwable e$iv) {
                if (e$iv instanceof CodedException) {
                    cause = (CodedException) e$iv;
                } else {
                    cause = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
                }
                TypeDescriptor typeDescriptor = this.mapType;
                TypeDescriptor this_$iv = this.mapType;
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
                        Map $this$mapValuesTo$iv$iv2 = $this$mapValuesTo$iv$iv;
                        int index$iv = index$iv$iv$iv;
                        destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv)));
                        index$iv$iv$iv = index$iv$iv$iv2;
                        $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv2;
                        $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv;
                        $i$f$mapValues = $i$f$mapValues;
                        $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv2;
                    }
                    listEmptyList = (List) destination$iv$iv$iv;
                } else {
                    if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    listEmptyList = CollectionsKt.emptyList();
                }
                TypeDescriptor typeDescriptor2 = (TypeDescriptor) listEmptyList.get(1);
                Intrinsics.checkNotNull(v);
                throw new CollectionElementCastException(typeDescriptor, typeDescriptor2, (KClass<?>) Reflection.getOrCreateKotlinClass(v.getClass()), cause);
            }
        }
        return destination$iv$iv;
    }

    private final Map<?, ?> convertFromReadableMap(ReadableMap jsMap, ConverterContext context, boolean forceConversion) throws CodedException {
        UnexpectedException cause;
        List listEmptyList;
        Map result = new LinkedHashMap();
        Iterator<Map.Entry<String, Object>> entryIterator = jsMap.getEntryIterator();
        while (entryIterator.hasNext()) {
            Object element$iv = entryIterator.next();
            Map.Entry<String, Object> entry = (Map.Entry) element$iv;
            String key = entry.getKey();
            Object value = entry.getValue();
            Dynamic $this$recycle$iv = new DynamicFromObject(value);
            try {
                try {
                    result.put(key, this.valueConverter.convert($this$recycle$iv, context, forceConversion));
                    Unit unit = Unit.INSTANCE;
                    try {
                        Unit unit2 = Unit.INSTANCE;
                        $this$recycle$iv.recycle();
                    } catch (Throwable th) {
                        cause = th;
                        $this$recycle$iv.recycle();
                        throw cause;
                    }
                } catch (Throwable th2) {
                    e$iv = th2;
                    Throwable $this$toCodedException$iv$iv = e$iv;
                    try {
                        if ($this$toCodedException$iv$iv instanceof CodedException) {
                            cause = (CodedException) $this$toCodedException$iv$iv;
                        } else if ($this$toCodedException$iv$iv instanceof expo.modules.core.errors.CodedException) {
                            try {
                                try {
                                    try {
                                        try {
                                            cause = new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCause());
                                        } catch (Throwable th3) {
                                            cause = th3;
                                            $this$recycle$iv.recycle();
                                            throw cause;
                                        }
                                    } catch (Throwable th4) {
                                        cause = th4;
                                    }
                                } catch (Throwable th5) {
                                    cause = th5;
                                }
                            } catch (Throwable th6) {
                                cause = th6;
                            }
                        } else {
                            try {
                                cause = new UnexpectedException($this$toCodedException$iv$iv);
                            } catch (Throwable th7) {
                                cause = th7;
                                $this$recycle$iv.recycle();
                                throw cause;
                            }
                        }
                        TypeDescriptor typeDescriptor = this.mapType;
                        TypeDescriptor this_$iv = this.mapType;
                        RawTypeDescriptor typeInfo = this_$iv.getTypeInfo();
                        try {
                            try {
                                if (typeInfo instanceof RawTypeDescriptor.Simple) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                                    Iterable $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) this_$iv.getTypeInfo()).getParams();
                                    try {
                                        Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv, 10));
                                        Iterable $this$mapIndexedTo$iv$iv$iv = $this$mapIndexed$iv$iv;
                                        int index$iv$iv$iv = 0;
                                        for (Object item$iv$iv$iv : $this$mapIndexedTo$iv$iv$iv) {
                                            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                                            if (index$iv$iv$iv < 0) {
                                                try {
                                                    CollectionsKt.throwIndexOverflow();
                                                } catch (Throwable th8) {
                                                    cause = th8;
                                                    $this$recycle$iv.recycle();
                                                    throw cause;
                                                }
                                            }
                                            RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                                            Iterable $this$mapIndexed$iv$iv2 = $this$mapIndexed$iv$iv;
                                            Iterable $this$mapIndexedTo$iv$iv$iv2 = $this$mapIndexedTo$iv$iv$iv;
                                            String key2 = key;
                                            int index$iv = index$iv$iv$iv;
                                            destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this_$iv, index$iv)));
                                            index$iv$iv$iv = index$iv$iv$iv2;
                                            $this$mapIndexed$iv$iv = $this$mapIndexed$iv$iv2;
                                            $this$mapIndexedTo$iv$iv$iv = $this$mapIndexedTo$iv$iv$iv2;
                                            key = key2;
                                            this_$iv = this_$iv;
                                        }
                                        listEmptyList = (List) destination$iv$iv$iv;
                                    } catch (Throwable th9) {
                                        cause = th9;
                                    }
                                } else {
                                    if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                throw new CollectionElementCastException(typeDescriptor, (TypeDescriptor) listEmptyList.get(1), $this$recycle$iv.getType(), cause);
                            } catch (Throwable th10) {
                                cause = th10;
                            }
                        } catch (Throwable th11) {
                            cause = th11;
                        }
                    } catch (Throwable th12) {
                        cause = th12;
                    }
                }
            } catch (Throwable th13) {
                e$iv = th13;
            }
        }
        return result;
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    /* JADX INFO: renamed from: getCppRequiredTypes */
    public ExpectedType get$cppRequireType() {
        return ExpectedType.INSTANCE.forMap(this.valueConverter.get$cppRequireType());
    }

    @Override // expo.modules.kotlin.types.NonNullableTypeConverter, expo.modules.kotlin.types.TypeConverter
    public boolean isTrivial() {
        return this.valueConverter.isTrivial();
    }
}
