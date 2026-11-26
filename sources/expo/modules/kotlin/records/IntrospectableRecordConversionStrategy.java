package expo.modules.kotlin.records;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.FieldCastException;
import expo.modules.kotlin.exception.FieldRequiredException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.types.ConverterContext;
import expo.modules.kotlin.types.TypeConverter;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.expo.pika.PAnnotation;
import io.github.expo.pika.PIntrospectionData;
import io.github.expo.pika.PProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: RecordTypeConverter.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001#B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010\u001cJ3\u0010\u001d\u001a\u00028\u00002\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010!0\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010\"R\u0015\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006$"}, d2 = {"Lexpo/modules/kotlin/records/IntrospectableRecordConversionStrategy;", "T", "Lexpo/modules/kotlin/records/Record;", "Lexpo/modules/kotlin/records/RecordConversionStrategy;", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "typeDescriptor", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "introspectableData", "Lio/github/expo/pika/PIntrospectionData;", "getIntrospectableData", "()Lio/github/expo/pika/PIntrospectionData;", "propertyDescriptors", "", "Lexpo/modules/kotlin/records/IntrospectableRecordConversionStrategy$PropertyDescriptor;", "getPropertyDescriptors", "()Ljava/util/List;", "propertyDescriptors$delegate", "Lkotlin/Lazy;", "convertFromReadableMap", "jsMap", "Lcom/facebook/react/bridge/ReadableMap;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "", "(Lcom/facebook/react/bridge/ReadableMap;Lexpo/modules/kotlin/types/ConverterContext;Z)Lexpo/modules/kotlin/records/Record;", "convertFromMap", "map", "", "", "", "(Ljava/util/Map;Lexpo/modules/kotlin/types/ConverterContext;Z)Lexpo/modules/kotlin/records/Record;", "PropertyDescriptor", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IntrospectableRecordConversionStrategy<T extends Record> extends RecordConversionStrategy<T> {

    /* JADX INFO: renamed from: propertyDescriptors$delegate, reason: from kotlin metadata */
    private final Lazy propertyDescriptors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntrospectableRecordConversionStrategy(final TypeConverterProvider converterProvider, TypeDescriptor typeDescriptor) {
        super(converterProvider, typeDescriptor);
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.propertyDescriptors = LazyKt.lazy(new Function0() { // from class: expo.modules.kotlin.records.IntrospectableRecordConversionStrategy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntrospectableRecordConversionStrategy.propertyDescriptors_delegate$lambda$6(this.f$0, converterProvider);
            }
        });
    }

    public final PIntrospectionData<?> getIntrospectableData() {
        PIntrospectionData<?> introspection = getTypeDescriptor().getTypeInfo().getIntrospection();
        if (introspection == null) {
            throw new IllegalArgumentException("Introspectable data is required for IntrospectableRecordConversionStrategy".toString());
        }
        return introspection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RecordTypeConverter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\r\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\fHÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\b0\u00072\f\b\u0002\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017¨\u0006#"}, d2 = {"Lexpo/modules/kotlin/records/IntrospectableRecordConversionStrategy$PropertyDescriptor;", "", "key", "", "typeDescriptor", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "setter", "Lkotlin/Function2;", "", "typeConverter", "Lexpo/modules/kotlin/types/TypeConverter;", "isRequired", "", "<init>", "(Ljava/lang/String;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;Lkotlin/jvm/functions/Function2;Lexpo/modules/kotlin/types/TypeConverter;Z)V", "getKey", "()Ljava/lang/String;", "getTypeDescriptor", "()Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "getSetter", "()Lkotlin/jvm/functions/Function2;", "getTypeConverter", "()Lexpo/modules/kotlin/types/TypeConverter;", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PropertyDescriptor {
        private final boolean isRequired;
        private final String key;
        private final Function2<Object, Object, Unit> setter;
        private final TypeConverter<?> typeConverter;
        private final TypeDescriptor typeDescriptor;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PropertyDescriptor copy$default(PropertyDescriptor propertyDescriptor, String str, TypeDescriptor typeDescriptor, Function2 function2, TypeConverter typeConverter, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = propertyDescriptor.key;
            }
            if ((i & 2) != 0) {
                typeDescriptor = propertyDescriptor.typeDescriptor;
            }
            if ((i & 4) != 0) {
                function2 = propertyDescriptor.setter;
            }
            if ((i & 8) != 0) {
                typeConverter = propertyDescriptor.typeConverter;
            }
            if ((i & 16) != 0) {
                z = propertyDescriptor.isRequired;
            }
            boolean z2 = z;
            Function2 function3 = function2;
            return propertyDescriptor.copy(str, typeDescriptor, function3, typeConverter, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TypeDescriptor getTypeDescriptor() {
            return this.typeDescriptor;
        }

        public final Function2<Object, Object, Unit> component3() {
            return this.setter;
        }

        public final TypeConverter<?> component4() {
            return this.typeConverter;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsRequired() {
            return this.isRequired;
        }

        public final PropertyDescriptor copy(String key, TypeDescriptor typeDescriptor, Function2<Object, Object, Unit> setter, TypeConverter<?> typeConverter, boolean isRequired) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
            Intrinsics.checkNotNullParameter(setter, "setter");
            Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
            return new PropertyDescriptor(key, typeDescriptor, setter, typeConverter, isRequired);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyDescriptor)) {
                return false;
            }
            PropertyDescriptor propertyDescriptor = (PropertyDescriptor) other;
            return Intrinsics.areEqual(this.key, propertyDescriptor.key) && Intrinsics.areEqual(this.typeDescriptor, propertyDescriptor.typeDescriptor) && Intrinsics.areEqual(this.setter, propertyDescriptor.setter) && Intrinsics.areEqual(this.typeConverter, propertyDescriptor.typeConverter) && this.isRequired == propertyDescriptor.isRequired;
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.typeDescriptor.hashCode()) * 31) + this.setter.hashCode()) * 31) + this.typeConverter.hashCode()) * 31) + Boolean.hashCode(this.isRequired);
        }

        public String toString() {
            return "PropertyDescriptor(key=" + this.key + ", typeDescriptor=" + this.typeDescriptor + ", setter=" + this.setter + ", typeConverter=" + this.typeConverter + ", isRequired=" + this.isRequired + ")";
        }

        public PropertyDescriptor(String key, TypeDescriptor typeDescriptor, Function2<Object, Object, Unit> setter, TypeConverter<?> typeConverter, boolean isRequired) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
            Intrinsics.checkNotNullParameter(setter, "setter");
            Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
            this.key = key;
            this.typeDescriptor = typeDescriptor;
            this.setter = setter;
            this.typeConverter = typeConverter;
            this.isRequired = isRequired;
        }

        public final String getKey() {
            return this.key;
        }

        public final TypeDescriptor getTypeDescriptor() {
            return this.typeDescriptor;
        }

        public final Function2<Object, Object, Unit> getSetter() {
            return this.setter;
        }

        public final TypeConverter<?> getTypeConverter() {
            return this.typeConverter;
        }

        public final boolean isRequired() {
            return this.isRequired;
        }
    }

    private final List<PropertyDescriptor> getPropertyDescriptors() {
        return (List) this.propertyDescriptors.getValue();
    }

    static final List propertyDescriptors_delegate$lambda$6(IntrospectableRecordConversionStrategy this$0, TypeConverterProvider $converterProvider) {
        PropertyDescriptor propertyDescriptor;
        int $i$f$mapNotNull;
        PAnnotation fieldAnnotation;
        boolean isRequired;
        PProperty<?, ?>[] properties = this$0.getIntrospectableData().getProperties();
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv = new ArrayList();
        int length = properties.length;
        int i = 0;
        while (i < length) {
            PProperty<?, ?> pProperty = properties[i];
            PAnnotation[] annotations = pProperty.getAnnotations();
            int length2 = annotations.length;
            PProperty<?, ?>[] pPropertyArr = properties;
            int i2 = 0;
            while (true) {
                propertyDescriptor = null;
                if (i2 >= length2) {
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    fieldAnnotation = null;
                    break;
                }
                fieldAnnotation = annotations[i2];
                int i3 = i2;
                $i$f$mapNotNull = $i$f$mapNotNull2;
                if (Intrinsics.areEqual(fieldAnnotation.getJClass(), Field.class)) {
                    break;
                }
                i2 = i3 + 1;
                $i$f$mapNotNull2 = $i$f$mapNotNull;
            }
            if (fieldAnnotation != null) {
                Object orDefault = fieldAnnotation.getArguments().getOrDefault("key", pProperty.getName());
                Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.String");
                String name = (String) orDefault;
                if (name.length() == 0) {
                    name = pProperty.getName();
                }
                String propertyName = name;
                PAnnotation[] annotations2 = pProperty.getAnnotations();
                int $i$f$any = 0;
                int length3 = annotations2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length3) {
                        isRequired = false;
                        break;
                    }
                    PAnnotation[] pAnnotationArr = annotations2;
                    int $i$f$any2 = $i$f$any;
                    if (Intrinsics.areEqual(annotations2[i4].getJClass(), Required.class)) {
                        isRequired = true;
                        break;
                    }
                    i4++;
                    annotations2 = pAnnotationArr;
                    $i$f$any = $i$f$any2;
                }
                RawTypeDescriptor propertyRawTypeDescriptor = TypeDescriptorOfKt.toRawTypeDescriptor(pProperty.getType());
                TypeDescriptor propertyTypeDescriptor = new TypeDescriptor(propertyRawTypeDescriptor, new Function0() { // from class: expo.modules.kotlin.records.IntrospectableRecordConversionStrategy$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return IntrospectableRecordConversionStrategy.propertyDescriptors_delegate$lambda$6$lambda$5$lambda$4();
                    }
                });
                propertyDescriptor = new PropertyDescriptor(propertyName, propertyTypeDescriptor, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(new IntrospectableRecordConversionStrategy$propertyDescriptors$2$1$1(pProperty), 2), $converterProvider.obtainTypeConverter(propertyTypeDescriptor), isRequired);
            }
            if (propertyDescriptor != null) {
                destination$iv$iv.add(propertyDescriptor);
            }
            i++;
            properties = pPropertyArr;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
        }
        return (List) destination$iv$iv;
    }

    static final KType propertyDescriptors_delegate$lambda$6$lambda$5$lambda$4() {
        throw new IllegalStateException("CT type can't be obtain as KType".toString());
    }

    @Override // expo.modules.kotlin.records.RecordConversionStrategy
    public T convertFromReadableMap(ReadableMap jsMap, ConverterContext context, boolean forceConversion) throws Throwable {
        UnexpectedException cause;
        ReadableMap jsMap2 = jsMap;
        Intrinsics.checkNotNullParameter(jsMap2, "jsMap");
        Intrinsics.checkNotNullParameter(context, "context");
        TypeDescriptor this_$iv = getTypeDescriptor();
        Object instance = getObjectConstructor(JvmClassMappingKt.getKotlinClass(this_$iv.getTypeInfo().getJClass())).construct();
        Iterable $this$forEach$iv = getPropertyDescriptors();
        for (Iterator it = $this$forEach$iv.iterator(); it.hasNext(); it = it) {
            Object element$iv = it.next();
            PropertyDescriptor property = (PropertyDescriptor) element$iv;
            String key = property.getKey();
            if (!jsMap2.hasKey(key)) {
                if (property.isRequired()) {
                    throw new FieldRequiredException(key);
                }
            } else {
                Dynamic $this$recycle$iv = jsMap2.getDynamic(key);
                try {
                    Object casted = property.getTypeConverter().convert($this$recycle$iv, context, forceConversion);
                    try {
                        property.getSetter().invoke(instance, casted);
                        Object casted2 = Unit.INSTANCE;
                        $this$recycle$iv.recycle();
                    } catch (Throwable th) {
                        th = th;
                        $this$recycle$iv.recycle();
                        throw th;
                    }
                } catch (Throwable e$iv) {
                    try {
                        try {
                            if (e$iv instanceof CodedException) {
                                cause = (CodedException) e$iv;
                            } else if (e$iv instanceof expo.modules.core.errors.CodedException) {
                                cause = new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause());
                            } else {
                                cause = new UnexpectedException(e$iv);
                            }
                            throw new FieldCastException(property.getKey(), property.getTypeDescriptor(), getTypeDescriptor(), cause);
                        } catch (Throwable th2) {
                            th = th2;
                            $this$recycle$iv.recycle();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
            jsMap2 = jsMap;
        }
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type T of expo.modules.kotlin.records.IntrospectableRecordConversionStrategy");
        return (Record) instance;
    }

    @Override // expo.modules.kotlin.records.RecordConversionStrategy
    public T convertFromMap(Map<String, ? extends Object> map, ConverterContext context, boolean forceConversion) throws FieldCastException, FieldRequiredException {
        Double value;
        UnexpectedException cause;
        Map<String, ? extends Object> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        TypeDescriptor this_$iv = getTypeDescriptor();
        Object instance = getObjectConstructor(JvmClassMappingKt.getKotlinClass(this_$iv.getTypeInfo().getJClass())).construct();
        Iterable $this$forEach$iv = getPropertyDescriptors();
        for (Iterator it = $this$forEach$iv.iterator(); it.hasNext(); it = it) {
            Object element$iv = it.next();
            PropertyDescriptor property = (PropertyDescriptor) element$iv;
            String key = property.getKey();
            if (!map2.containsKey(key)) {
                if (property.isRequired()) {
                    throw new FieldRequiredException(key);
                }
            } else {
                Object rawValue = map2.get(key);
                if (rawValue instanceof Number) {
                    TypeDescriptor this_$iv2 = property.getTypeDescriptor();
                    Class<?> jClass = this_$iv2.getTypeInfo().getJClass();
                    if (Intrinsics.areEqual(jClass, Integer.TYPE)) {
                        value = Integer.valueOf(((Number) rawValue).intValue());
                    } else if (Intrinsics.areEqual(jClass, Long.TYPE)) {
                        value = Long.valueOf(((Number) rawValue).longValue());
                    } else if (Intrinsics.areEqual(jClass, Float.TYPE)) {
                        value = Float.valueOf(((Number) rawValue).floatValue());
                    } else {
                        value = Intrinsics.areEqual(jClass, Double.TYPE) ? Double.valueOf(((Number) rawValue).doubleValue()) : (Number) rawValue;
                    }
                } else {
                    value = rawValue;
                }
                try {
                    try {
                        Object casted = property.getTypeConverter().convert(value, context, forceConversion);
                        property.getSetter().invoke(instance, casted);
                    } catch (Throwable th) {
                        e$iv = th;
                        Throwable $this$toCodedException$iv$iv = e$iv;
                        if ($this$toCodedException$iv$iv instanceof CodedException) {
                            cause = (CodedException) $this$toCodedException$iv$iv;
                        } else {
                            cause = $this$toCodedException$iv$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCause()) : new UnexpectedException($this$toCodedException$iv$iv);
                        }
                        throw new FieldCastException(property.getKey(), property.getTypeDescriptor(), value, cause);
                    }
                } catch (Throwable th2) {
                    e$iv = th2;
                }
            }
            map2 = map;
        }
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type T of expo.modules.kotlin.records.IntrospectableRecordConversionStrategy");
        return (Record) instance;
    }
}
