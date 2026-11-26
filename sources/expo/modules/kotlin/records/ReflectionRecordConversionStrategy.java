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
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RecordTypeConverter.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u001fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016¢\u0006\u0002\u0010\u001aJ3\u0010\u001b\u001a\u00028\u00002\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016¢\u0006\u0002\u0010\u001eR3\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\r\u0012\u0002\b\u00030\f\u0012\u0004\u0012\u00020\u000e0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lexpo/modules/kotlin/records/ReflectionRecordConversionStrategy;", "T", "Lexpo/modules/kotlin/records/Record;", "Lexpo/modules/kotlin/records/RecordConversionStrategy;", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "typeDescriptor", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "propertyDescriptors", "", "Lkotlin/reflect/KProperty1;", "", "Lexpo/modules/kotlin/records/ReflectionRecordConversionStrategy$PropertyDescriptor;", "getPropertyDescriptors", "()Ljava/util/Map;", "propertyDescriptors$delegate", "Lkotlin/Lazy;", "convertFromReadableMap", "jsMap", "Lcom/facebook/react/bridge/ReadableMap;", "context", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "", "(Lcom/facebook/react/bridge/ReadableMap;Lexpo/modules/kotlin/types/ConverterContext;Z)Lexpo/modules/kotlin/records/Record;", "convertFromMap", "map", "", "(Ljava/util/Map;Lexpo/modules/kotlin/types/ConverterContext;Z)Lexpo/modules/kotlin/records/Record;", "PropertyDescriptor", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReflectionRecordConversionStrategy<T extends Record> extends RecordConversionStrategy<T> {

    /* JADX INFO: renamed from: propertyDescriptors$delegate, reason: from kotlin metadata */
    private final Lazy propertyDescriptors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectionRecordConversionStrategy(final TypeConverterProvider converterProvider, final TypeDescriptor typeDescriptor) {
        super(converterProvider, typeDescriptor);
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.propertyDescriptors = LazyKt.lazy(new Function0() { // from class: expo.modules.kotlin.records.ReflectionRecordConversionStrategy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReflectionRecordConversionStrategy.propertyDescriptors_delegate$lambda$2(typeDescriptor, converterProvider);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RecordTypeConverter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0018"}, d2 = {"Lexpo/modules/kotlin/records/ReflectionRecordConversionStrategy$PropertyDescriptor;", "", "typeConverter", "Lexpo/modules/kotlin/types/TypeConverter;", "key", "", "isRequired", "", "<init>", "(Lexpo/modules/kotlin/types/TypeConverter;Ljava/lang/String;Z)V", "getTypeConverter", "()Lexpo/modules/kotlin/types/TypeConverter;", "getKey", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PropertyDescriptor {
        private final boolean isRequired;
        private final String key;
        private final TypeConverter<?> typeConverter;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PropertyDescriptor copy$default(PropertyDescriptor propertyDescriptor, TypeConverter typeConverter, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                typeConverter = propertyDescriptor.typeConverter;
            }
            if ((i & 2) != 0) {
                str = propertyDescriptor.key;
            }
            if ((i & 4) != 0) {
                z = propertyDescriptor.isRequired;
            }
            return propertyDescriptor.copy(typeConverter, str, z);
        }

        public final TypeConverter<?> component1() {
            return this.typeConverter;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsRequired() {
            return this.isRequired;
        }

        public final PropertyDescriptor copy(TypeConverter<?> typeConverter, String key, boolean isRequired) {
            Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
            Intrinsics.checkNotNullParameter(key, "key");
            return new PropertyDescriptor(typeConverter, key, isRequired);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyDescriptor)) {
                return false;
            }
            PropertyDescriptor propertyDescriptor = (PropertyDescriptor) other;
            return Intrinsics.areEqual(this.typeConverter, propertyDescriptor.typeConverter) && Intrinsics.areEqual(this.key, propertyDescriptor.key) && this.isRequired == propertyDescriptor.isRequired;
        }

        public int hashCode() {
            return (((this.typeConverter.hashCode() * 31) + this.key.hashCode()) * 31) + Boolean.hashCode(this.isRequired);
        }

        public String toString() {
            return "PropertyDescriptor(typeConverter=" + this.typeConverter + ", key=" + this.key + ", isRequired=" + this.isRequired + ")";
        }

        public PropertyDescriptor(TypeConverter<?> typeConverter, String key, boolean isRequired) {
            Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
            Intrinsics.checkNotNullParameter(key, "key");
            this.typeConverter = typeConverter;
            this.key = key;
            this.isRequired = isRequired;
        }

        public final TypeConverter<?> getTypeConverter() {
            return this.typeConverter;
        }

        public final String getKey() {
            return this.key;
        }

        public final boolean isRequired() {
            return this.isRequired;
        }
    }

    private final Map<KProperty1<? extends Object, ?>, PropertyDescriptor> getPropertyDescriptors() {
        return (Map) this.propertyDescriptors.getValue();
    }

    static final Map propertyDescriptors_delegate$lambda$2(TypeDescriptor $typeDescriptor, TypeConverterProvider $converterProvider) {
        Object obj;
        Iterable $this$mapNotNull$iv;
        Object element$iv$iv;
        int $i$f$mapNotNull;
        Iterable $this$mapNotNull$iv2 = KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass($typeDescriptor.getTypeInfo().getJClass()));
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
            KProperty1 property = (KProperty1) element$iv$iv$iv;
            KProperty1 $this$findAnnotation$iv = property;
            Iterable $this$firstOrNull$iv$iv = $this$findAnnotation$iv.getAnnotations();
            Iterator it = $this$firstOrNull$iv$iv.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    element$iv$iv = null;
                    break;
                }
                element$iv$iv = it.next();
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                Annotation it$iv = (Annotation) element$iv$iv;
                if (it$iv instanceof Field) {
                    break;
                }
                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            }
            Field fieldAnnotation = (Field) element$iv$iv;
            if (fieldAnnotation == null) {
                $i$f$mapNotNull = $i$f$mapNotNull2;
            } else {
                TypeConverter<?> typeConverterObtainTypeConverter = $converterProvider.obtainTypeConverter(TypeDescriptorKt.toTypeDescriptor(property.getReturnType()));
                String key = fieldAnnotation.key();
                if (StringsKt.isBlank(key)) {
                    key = null;
                }
                if (key == null) {
                    key = property.getName();
                }
                KProperty1 $this$findAnnotation$iv2 = property;
                Iterable $this$firstOrNull$iv$iv2 = $this$findAnnotation$iv2.getAnnotations();
                Iterator it2 = $this$firstOrNull$iv$iv2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        break;
                    }
                    Object element$iv$iv2 = it2.next();
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    Annotation it$iv2 = (Annotation) element$iv$iv2;
                    if (it$iv2 instanceof Required) {
                        obj = element$iv$iv2;
                        break;
                    }
                    $i$f$mapNotNull2 = $i$f$mapNotNull;
                }
                obj = TuplesKt.to(property, new PropertyDescriptor(typeConverterObtainTypeConverter, key, ((Required) obj) != null));
            }
            if (obj != null) {
                Object it$iv$iv = obj;
                destination$iv$iv.add(it$iv$iv);
            }
            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
        }
        return MapsKt.toMap((List) destination$iv$iv);
    }

    @Override // expo.modules.kotlin.records.RecordConversionStrategy
    public T convertFromReadableMap(ReadableMap jsMap, ConverterContext context, boolean forceConversion) throws Throwable {
        UnexpectedException cause;
        ReadableMap jsMap2 = jsMap;
        ConverterContext context2 = context;
        Intrinsics.checkNotNullParameter(jsMap2, "jsMap");
        Intrinsics.checkNotNullParameter(context2, "context");
        TypeDescriptor this_$iv = getTypeDescriptor();
        Object instance = getObjectConstructor(JvmClassMappingKt.getKotlinClass(this_$iv.getTypeInfo().getJClass())).construct();
        for (Iterator<Map.Entry<KProperty1<? extends Object, ?>, PropertyDescriptor>> it = getPropertyDescriptors().entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry<KProperty1<? extends Object, ?>, PropertyDescriptor> next = it.next();
            KProperty1<? extends Object, ?> key = next.getKey();
            PropertyDescriptor descriptor = next.getValue();
            String jsKey = descriptor.getKey();
            if (!jsMap2.hasKey(jsKey)) {
                if (descriptor.isRequired()) {
                    throw new FieldRequiredException(key);
                }
            } else {
                Dynamic $this$recycle$iv = jsMap2.getDynamic(jsKey);
                try {
                    java.lang.reflect.Field javaField = ReflectJvmMapping.getJavaField(key);
                    Intrinsics.checkNotNull(javaField);
                    try {
                        Object casted = descriptor.getTypeConverter().convert($this$recycle$iv, context2, forceConversion);
                        try {
                            javaField.setAccessible(true);
                            javaField.set(instance, casted);
                            Object casted2 = Unit.INSTANCE;
                            $this$recycle$iv.recycle();
                        } catch (Throwable th) {
                            th = th;
                            $this$recycle$iv.recycle();
                            throw th;
                        }
                    } catch (Throwable e$iv) {
                        try {
                            if (e$iv instanceof CodedException) {
                                cause = (CodedException) e$iv;
                            } else if (e$iv instanceof expo.modules.core.errors.CodedException) {
                                cause = new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause());
                            } else {
                                cause = new UnexpectedException(e$iv);
                            }
                            throw new FieldCastException(key.getName(), key.getReturnType(), getTypeDescriptor(), cause);
                        } catch (Throwable th2) {
                            th = th2;
                            $this$recycle$iv.recycle();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            jsMap2 = jsMap;
            context2 = context;
        }
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type T of expo.modules.kotlin.records.ReflectionRecordConversionStrategy");
        return (Record) instance;
    }

    @Override // expo.modules.kotlin.records.RecordConversionStrategy
    public T convertFromMap(Map<String, ? extends Object> map, ConverterContext context, boolean forceConversion) throws IllegalAccessException, FieldCastException, FieldRequiredException {
        Double value;
        UnexpectedException cause;
        Map<String, ? extends Object> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        TypeDescriptor this_$iv = getTypeDescriptor();
        Object instance = getObjectConstructor(JvmClassMappingKt.getKotlinClass(this_$iv.getTypeInfo().getJClass())).construct();
        for (Iterator<Map.Entry<KProperty1<? extends Object, ?>, PropertyDescriptor>> it = getPropertyDescriptors().entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry<KProperty1<? extends Object, ?>, PropertyDescriptor> next = it.next();
            KProperty1<? extends Object, ?> key = next.getKey();
            PropertyDescriptor descriptor = next.getValue();
            String key2 = descriptor.getKey();
            if (!map2.containsKey(key2)) {
                if (descriptor.isRequired()) {
                    throw new FieldRequiredException(key);
                }
            } else {
                Object rawValue = map2.get(key2);
                if (rawValue instanceof Number) {
                    KClassifier classifier = key.getReturnType().getClassifier();
                    if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        value = Integer.valueOf(((Number) rawValue).intValue());
                    } else if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        value = Long.valueOf(((Number) rawValue).longValue());
                    } else if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        value = Float.valueOf(((Number) rawValue).floatValue());
                    } else {
                        value = Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Double.TYPE)) ? Double.valueOf(((Number) rawValue).doubleValue()) : (Number) rawValue;
                    }
                } else {
                    value = rawValue;
                }
                java.lang.reflect.Field javaField = ReflectJvmMapping.getJavaField(key);
                Intrinsics.checkNotNull(javaField);
                try {
                    Object casted = descriptor.getTypeConverter().convert(value, context, forceConversion);
                    javaField.setAccessible(true);
                    javaField.set(instance, casted);
                } catch (Throwable e$iv) {
                    if (e$iv instanceof CodedException) {
                        cause = (CodedException) e$iv;
                    } else {
                        cause = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
                    }
                    throw new FieldCastException(key.getName(), key.getReturnType(), getTypeDescriptor(), cause);
                }
            }
            map2 = map;
        }
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type T of expo.modules.kotlin.records.ReflectionRecordConversionStrategy");
        return (Record) instance;
    }
}
