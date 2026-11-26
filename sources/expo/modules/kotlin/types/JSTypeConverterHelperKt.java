package expo.modules.kotlin.types;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.records.formatters.FormattedRecord;
import expo.modules.kotlin.records.formatters.ValueOrSkip;
import io.github.expo.pika.PAnnotation;
import io.github.expo.pika.PIntrospectionData;
import io.github.expo.pika.PIntrospectionProvider;
import io.github.expo.pika.PProperty;
import java.io.File;
import java.lang.annotation.Annotation;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.KCallablesJvm;

/* JADX INFO: compiled from: JSTypeConverterHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\u0010\u0016\n\u0002\u0010\u0014\n\u0002\u0010\u0013\n\u0002\u0010\u0018\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0014\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005*\u00020\u0003H\u0002\u001a*\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007*\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u001a\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007*\u0006\u0012\u0002\b\u00030\n\u001a$\u0010\u000b\u001a\u00020\f*\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u001a\u0018\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007*\u00020\u000f\u001a\u0012\u0010\u000b\u001a\u00020\f*\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000e\u001a0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0011*\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u0007\u001a*\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0011*\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u00072\u0006\u0010\r\u001a\u00020\u000e\u001a\u001e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0012\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u0012\u001a\u001e\u0010\u000b\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u00122\u0006\u0010\r\u001a\u00020\u000e\u001a#\u0010\u000b\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u00152\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u0016\u001a\u0012\u0010\u000b\u001a\u00020\u0014*\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\u000b\u001a\u00020\u0014*\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\u000b\u001a\u00020\u0014*\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\u000b\u001a\u00020\u0014*\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\u000b\u001a\u00020\u0014*\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e\u001a\u0010\u0010\u000b\u001a\u0004\u0018\u00010\b*\u0006\u0012\u0002\b\u00030\u001c\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u001d\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u001e\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u001f\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020 \u001a\u001a\u0010\u000b\u001a\u00020\u0014*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030!2\u0006\u0010\r\u001a\u00020\u000e\u001a\u001e\u0010\"\u001a\u00020#*\u00020\f2\u0006\u0010$\u001a\u00020\u00012\b\u0010%\u001a\u0004\u0018\u00010\bH\u0000\u001a\u0016\u0010\"\u001a\u00020#*\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\bH\u0000¨\u0006&"}, d2 = {"asFieldKey", "", "Lio/github/expo/pika/PProperty;", "Lexpo/modules/kotlin/records/Record;", "getIntrospectionData", "Lio/github/expo/pika/PIntrospectionData;", "toJSValueExperimental", "", "", "introspectionData", "Lexpo/modules/kotlin/records/formatters/FormattedRecord;", "toJSValue", "Lcom/facebook/react/bridge/WritableMap;", "containerProvider", "Lexpo/modules/kotlin/types/JSTypeConverterProvider$ContainerProvider;", "Landroid/os/Bundle;", "K", "V", "", "T", "Lcom/facebook/react/bridge/WritableArray;", "", "([Ljava/lang/Object;Lexpo/modules/kotlin/types/JSTypeConverterProvider$ContainerProvider;)Lcom/facebook/react/bridge/WritableArray;", "", "", "", "", "", "", "Ljava/net/URL;", "Landroid/net/Uri;", "Ljava/net/URI;", "Ljava/io/File;", "Lkotlin/Pair;", "putGeneric", "", "key", "value", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class JSTypeConverterHelperKt {
    private static final String asFieldKey(PProperty<Record, ?> pProperty) {
        PAnnotation fieldAnnotation;
        PAnnotation[] annotations = pProperty.getAnnotations();
        int length = annotations.length;
        int i = 0;
        while (true) {
            if (i < length) {
                fieldAnnotation = annotations[i];
                if (Intrinsics.areEqual(fieldAnnotation.getJClass(), Field.class)) {
                    break;
                }
                i++;
            } else {
                fieldAnnotation = null;
                break;
            }
        }
        if (fieldAnnotation == null) {
            return null;
        }
        Object orDefault = fieldAnnotation.getArguments().getOrDefault("key", pProperty.getName());
        Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.String");
        String name = (String) orDefault;
        if (name.length() == 0) {
            name = pProperty.getName();
        }
        String propertyName = name;
        return propertyName;
    }

    private static final PIntrospectionData<Record> getIntrospectionData(Record $this$getIntrospectionData) {
        if (!($this$getIntrospectionData instanceof PIntrospectionProvider)) {
            return null;
        }
        PIntrospectionData introspectionData = ((PIntrospectionProvider) $this$getIntrospectionData).getIntrospectionData();
        if (introspectionData instanceof PIntrospectionData) {
            return introspectionData;
        }
        return null;
    }

    public static /* synthetic */ Map toJSValueExperimental$default(Record record, PIntrospectionData pIntrospectionData, int i, Object obj) {
        if ((i & 1) != 0) {
            pIntrospectionData = getIntrospectionData(record);
        }
        return toJSValueExperimental(record, pIntrospectionData);
    }

    public static final Map<String, Object> toJSValueExperimental(Record $this$toJSValueExperimental, PIntrospectionData<Record> pIntrospectionData) {
        Object element$iv$iv;
        Annotation it$iv;
        Intrinsics.checkNotNullParameter($this$toJSValueExperimental, "<this>");
        Map result = new LinkedHashMap();
        if (pIntrospectionData == null) {
            Iterable $this$forEach$iv = KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass($this$toJSValueExperimental.getClass()));
            for (Object element$iv : $this$forEach$iv) {
                KProperty1 property = (KProperty1) element$iv;
                KProperty1 $this$findAnnotation$iv = property;
                Iterable $this$firstOrNull$iv$iv = $this$findAnnotation$iv.getAnnotations();
                Iterator it = $this$firstOrNull$iv$iv.iterator();
                do {
                    if (!it.hasNext()) {
                        element$iv$iv = null;
                        break;
                    }
                    element$iv$iv = it.next();
                    it$iv = (Annotation) element$iv$iv;
                } while (!(it$iv instanceof Field));
                Field fieldInformation = (Field) element$iv$iv;
                if (fieldInformation != null) {
                    String it2 = fieldInformation.key();
                    String jsKey = Intrinsics.areEqual(it2, "") ? null : it2;
                    if (jsKey == null) {
                        jsKey = property.getName();
                    }
                    KCallablesJvm.setAccessible(property, true);
                    Object value = property.get($this$toJSValueExperimental);
                    Object convertedValue = JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, value, null, true, 2, null);
                    result.put(jsKey, convertedValue);
                }
            }
        } else {
            for (PProperty<Record, ?> pProperty : pIntrospectionData.getProperties()) {
                String propertyKey = asFieldKey(pProperty);
                if (propertyKey != null) {
                    Object propValue = pProperty.get($this$toJSValueExperimental);
                    Object convertedValue2 = JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, propValue, null, true, 2, null);
                    result.put(propertyKey, convertedValue2);
                }
            }
        }
        return result;
    }

    public static final Map<String, Object> toJSValueExperimental(FormattedRecord<?> formattedRecord) {
        Object element$iv$iv;
        Object value;
        Object value2;
        Annotation it$iv;
        Intrinsics.checkNotNullParameter(formattedRecord, "<this>");
        Map result = new LinkedHashMap();
        Iterable $this$forEach$iv = KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass(formattedRecord.getRecord$expo_modules_core_debug().getClass()));
        for (Object element$iv : $this$forEach$iv) {
            KProperty1<Record, ?> property = (KProperty1) element$iv;
            KProperty1<Record, ?> $this$findAnnotation$iv = property;
            Iterable $this$firstOrNull$iv$iv = $this$findAnnotation$iv.getAnnotations();
            Iterator it = $this$firstOrNull$iv$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv$iv = null;
                    break;
                }
                element$iv$iv = it.next();
                it$iv = (Annotation) element$iv$iv;
            } while (!(it$iv instanceof Field));
            Field fieldInformation = (Field) element$iv$iv;
            if (fieldInformation != null) {
                String it2 = fieldInformation.key();
                String jsKey = Intrinsics.areEqual(it2, "") ? null : it2;
                if (jsKey == null) {
                    jsKey = property.getName();
                }
                KCallablesJvm.setAccessible(property, true);
                Function2<Record, Object, Object> action$expo_modules_core_debug = formattedRecord.getFormatter$expo_modules_core_debug().getAction$expo_modules_core_debug(property);
                Object rawProperty = property.get(formattedRecord.getRecord$expo_modules_core_debug());
                if (action$expo_modules_core_debug == null || (value = action$expo_modules_core_debug.invoke(formattedRecord.getRecord$expo_modules_core_debug(), rawProperty)) == null) {
                    value = rawProperty;
                }
                if (value instanceof ValueOrSkip) {
                    ValueOrSkip valueOrSkip = (ValueOrSkip) value;
                    if (valueOrSkip instanceof ValueOrSkip.Value) {
                        value2 = ((ValueOrSkip.Value) value).getValue();
                    } else if (!Intrinsics.areEqual(valueOrSkip, ValueOrSkip.Skip.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    value2 = value;
                }
                Object unwrappedValue = value2;
                Object convertedValue = JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, unwrappedValue, null, true, 2, null);
                result.put(jsKey, convertedValue);
            }
        }
        return result;
    }

    public static /* synthetic */ WritableMap toJSValue$default(Record record, JSTypeConverterProvider.ContainerProvider containerProvider, PIntrospectionData pIntrospectionData, int i, Object obj) {
        if ((i & 2) != 0) {
            pIntrospectionData = getIntrospectionData(record);
        }
        return toJSValue(record, containerProvider, pIntrospectionData);
    }

    public static final WritableMap toJSValue(Record $this$toJSValue, JSTypeConverterProvider.ContainerProvider containerProvider, PIntrospectionData<Record> pIntrospectionData) {
        Object element$iv$iv;
        Annotation it$iv;
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableMap result = containerProvider.createMap();
        if (pIntrospectionData == null) {
            Iterable $this$forEach$iv = KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass($this$toJSValue.getClass()));
            for (Object element$iv : $this$forEach$iv) {
                KProperty1 property = (KProperty1) element$iv;
                KProperty1 $this$findAnnotation$iv = property;
                Iterable $this$firstOrNull$iv$iv = $this$findAnnotation$iv.getAnnotations();
                Iterator it = $this$firstOrNull$iv$iv.iterator();
                do {
                    if (!it.hasNext()) {
                        element$iv$iv = null;
                        break;
                    }
                    element$iv$iv = it.next();
                    it$iv = (Annotation) element$iv$iv;
                } while (!(it$iv instanceof Field));
                Field fieldInformation = (Field) element$iv$iv;
                if (fieldInformation != null) {
                    String it2 = fieldInformation.key();
                    String jsKey = !Intrinsics.areEqual(it2, "") ? it2 : null;
                    if (jsKey == null) {
                        jsKey = property.getName();
                    }
                    KCallablesJvm.setAccessible(property, true);
                    Object value = property.get($this$toJSValue);
                    Object convertedValue = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(value, containerProvider);
                    putGeneric(result, jsKey, convertedValue);
                }
            }
        } else {
            for (PProperty<Record, ?> pProperty : pIntrospectionData.getProperties()) {
                String propertyKey = asFieldKey(pProperty);
                if (propertyKey != null) {
                    Object value2 = pProperty.get($this$toJSValue);
                    Object convertedValue2 = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(value2, containerProvider);
                    putGeneric(result, propertyKey, convertedValue2);
                }
            }
        }
        return result;
    }

    public static final Map<String, Object> toJSValueExperimental(Bundle $this$toJSValueExperimental) {
        Intrinsics.checkNotNullParameter($this$toJSValueExperimental, "<this>");
        Map result = new LinkedHashMap();
        for (String key : $this$toJSValueExperimental.keySet()) {
            Object value = $this$toJSValueExperimental.get(key);
            Object convertedValue = JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, value, null, true, 2, null);
            result.put(key, convertedValue);
        }
        return result;
    }

    public static final WritableMap toJSValue(Bundle $this$toJSValue, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableMap result = containerProvider.createMap();
        for (String key : $this$toJSValue.keySet()) {
            Object value = $this$toJSValue.get(key);
            Object convertedValue = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(value, containerProvider);
            Intrinsics.checkNotNull(key);
            putGeneric(result, key, convertedValue);
        }
        return result;
    }

    public static final <K, V> Map<String, Object> toJSValueExperimental(Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Map<K, ? extends V> map2 = map;
        Collection destination$iv$iv = new ArrayList(map2.size());
        for (Map.Entry<K, ? extends V> entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            destination$iv$iv.add(TuplesKt.to(String.valueOf(key), JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, value, null, true, 2, null)));
            map2 = map2;
        }
        return MapsKt.toMap((List) destination$iv$iv);
    }

    public static final <K, V> WritableMap toJSValue(Map<K, ? extends V> map, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableMap result = containerProvider.createMap();
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object convertedValue = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(value, containerProvider);
            putGeneric(result, String.valueOf(key), convertedValue);
        }
        return result;
    }

    public static final <T> Collection<Object> toJSValueExperimental(Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<? extends T> $this$map$iv = collection;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, item$iv$iv, null, true, 2, null));
        }
        return (List) destination$iv$iv;
    }

    public static final <T> WritableArray toJSValue(Collection<? extends T> collection, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray result = containerProvider.createArray();
        for (Object value : collection) {
            Object convertedValue = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(value, containerProvider);
            putGeneric(result, convertedValue);
        }
        return result;
    }

    public static final <T> WritableArray toJSValue(T[] tArr, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray result = containerProvider.createArray();
        for (T t : tArr) {
            Object convertedValue = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(t, containerProvider);
            putGeneric(result, convertedValue);
        }
        return result;
    }

    public static final WritableArray toJSValue(int[] $this$toJSValue, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray it = containerProvider.createArray();
        for (int value : $this$toJSValue) {
            it.pushInt(value);
        }
        return it;
    }

    public static final WritableArray toJSValue(long[] $this$toJSValue, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray it = containerProvider.createArray();
        for (long value : $this$toJSValue) {
            it.pushLong(value);
        }
        return it;
    }

    public static final WritableArray toJSValue(float[] $this$toJSValue, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray it = containerProvider.createArray();
        for (float value : $this$toJSValue) {
            it.pushDouble(value);
        }
        return it;
    }

    public static final WritableArray toJSValue(double[] $this$toJSValue, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray it = containerProvider.createArray();
        for (double value : $this$toJSValue) {
            it.pushDouble(value);
        }
        return it;
    }

    public static final WritableArray toJSValue(boolean[] $this$toJSValue, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray it = containerProvider.createArray();
        for (boolean value : $this$toJSValue) {
            it.pushBoolean(value);
        }
        return it;
    }

    public static final Object toJSValue(Enum<?> r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        KFunction primaryConstructor = KClasses.getPrimaryConstructor(Reflection.getOrCreateKotlinClass(r7.getClass()));
        if (primaryConstructor == null) {
            throw new IllegalArgumentException("Cannot convert enum without the primary constructor to js value".toString());
        }
        if (primaryConstructor.getParameters().isEmpty()) {
            return r7.name();
        }
        if (primaryConstructor.getParameters().size() == 1) {
            String parameterName = ((KParameter) CollectionsKt.first((List) primaryConstructor.getParameters())).getName();
            Intrinsics.checkNotNull(parameterName);
            for (Object obj : KClasses.getDeclaredMemberProperties(Reflection.getOrCreateKotlinClass(r7.getClass()))) {
                KProperty1 it = (KProperty1) obj;
                if (Intrinsics.areEqual(it.getName(), parameterName)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>");
                    KProperty1 parameterProperty = (KProperty1) obj;
                    return parameterProperty.get(r7);
                }
            }
            obj = null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>");
            KProperty1 parameterProperty2 = (KProperty1) obj;
            return parameterProperty2.get(r7);
        }
        throw new IllegalStateException("Enum '" + r7.getClass() + "' cannot be used as return type (incompatible with JS)");
    }

    public static final String toJSValue(URL $this$toJSValue) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        String string = $this$toJSValue.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String toJSValue(Uri $this$toJSValue) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        String string = $this$toJSValue.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String toJSValue(URI $this$toJSValue) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        String string = $this$toJSValue.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String toJSValue(File $this$toJSValue) {
        Intrinsics.checkNotNullParameter($this$toJSValue, "<this>");
        String absolutePath = $this$toJSValue.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static final WritableArray toJSValue(Pair<?, ?> pair, JSTypeConverterProvider.ContainerProvider containerProvider) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray it = containerProvider.createArray();
        Object convertedFirst = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(pair.getFirst(), containerProvider);
        Object convertedSecond = JSTypeConverterProvider.INSTANCE.legacyConvertToJSValue(pair.getSecond(), containerProvider);
        putGeneric(it, convertedFirst);
        putGeneric(it, convertedSecond);
        return it;
    }

    public static final void putGeneric(WritableMap $this$putGeneric, String key, Object value) {
        Intrinsics.checkNotNullParameter($this$putGeneric, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (value == null || (value instanceof Unit)) {
            $this$putGeneric.putNull(key);
            return;
        }
        if (!(value instanceof ReadableArray)) {
            if (!(value instanceof ReadableMap)) {
                if (!(value instanceof String)) {
                    if (!(value instanceof Integer)) {
                        if (!(value instanceof Long)) {
                            if (!(value instanceof Number)) {
                                if (!(value instanceof Boolean)) {
                                    throw new IllegalArgumentException("Could not put '" + value.getClass() + "' to WritableMap");
                                }
                                $this$putGeneric.putBoolean(key, ((Boolean) value).booleanValue());
                                return;
                            }
                            $this$putGeneric.putDouble(key, ((Number) value).doubleValue());
                            return;
                        }
                        $this$putGeneric.putLong(key, ((Number) value).longValue());
                        return;
                    }
                    $this$putGeneric.putInt(key, ((Number) value).intValue());
                    return;
                }
                $this$putGeneric.putString(key, (String) value);
                return;
            }
            $this$putGeneric.putMap(key, (ReadableMap) value);
            return;
        }
        $this$putGeneric.putArray(key, (ReadableArray) value);
    }

    public static final void putGeneric(WritableArray $this$putGeneric, Object value) {
        Intrinsics.checkNotNullParameter($this$putGeneric, "<this>");
        if (value == null || (value instanceof Unit)) {
            $this$putGeneric.pushNull();
            return;
        }
        if (!(value instanceof ReadableArray)) {
            if (!(value instanceof ReadableMap)) {
                if (!(value instanceof String)) {
                    if (!(value instanceof Integer)) {
                        if (!(value instanceof Long)) {
                            if (!(value instanceof Number)) {
                                if (!(value instanceof Boolean)) {
                                    throw new IllegalArgumentException("Could not put '" + value.getClass() + "' to WritableArray");
                                }
                                $this$putGeneric.pushBoolean(((Boolean) value).booleanValue());
                                return;
                            }
                            $this$putGeneric.pushDouble(((Number) value).doubleValue());
                            return;
                        }
                        $this$putGeneric.pushLong(((Number) value).longValue());
                        return;
                    }
                    $this$putGeneric.pushInt(((Number) value).intValue());
                    return;
                }
                $this$putGeneric.pushString((String) value);
                return;
            }
            $this$putGeneric.pushMap((ReadableMap) value);
            return;
        }
        $this$putGeneric.pushArray((ReadableArray) value);
    }
}
