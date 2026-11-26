package com.facebook.react.bridge;

import android.os.Bundle;
import android.os.Parcelable;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Arguments.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH\u0007J\u0018\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0007J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0002J \u0010\u0011\u001a\u00020\u000e2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012H\u0007J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0007J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0007J\u001d\u0010\u0019\u001a\u00020\u00072\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bH\u0007¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0001H\u0007J\u0014\u0010\u001f\u001a\u00020\u00162\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\tH\u0007J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J*\u0010\"\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010#j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0007J\u0014\u0010'\u001a\u0004\u0018\u00010\u00142\b\u0010(\u001a\u0004\u0018\u00010)H\u0007¨\u0006*"}, d2 = {"Lcom/facebook/react/bridge/Arguments;", "", "<init>", "()V", "makeNativeObject", "value", "makeNativeArray", "Lcom/facebook/react/bridge/WritableNativeArray;", "objects", "", "T", "addEntry", "", "nativeMap", "Lcom/facebook/react/bridge/WritableNativeMap;", "key", "", "makeNativeMap", "", "bundle", "Landroid/os/Bundle;", "createArray", "Lcom/facebook/react/bridge/WritableArray;", "createMap", "Lcom/facebook/react/bridge/WritableMap;", "fromJavaArgs", "args", "", "([Ljava/lang/Object;)Lcom/facebook/react/bridge/WritableNativeArray;", "fromArray", "array", "fromList", "list", "fromBundle", "toList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "readableArray", "Lcom/facebook/react/bridge/ReadableArray;", "toBundle", "readableMap", "Lcom/facebook/react/bridge/ReadableMap;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Arguments {
    public static final Arguments INSTANCE = new Arguments();

    /* JADX INFO: compiled from: Arguments.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private Arguments() {
    }

    private final Object makeNativeObject(Object value) {
        if (value == null) {
            return null;
        }
        if ((value instanceof Float) || (value instanceof Long) || (value instanceof Byte) || (value instanceof Short)) {
            return Double.valueOf(((Number) value).doubleValue());
        }
        if (value.getClass().isArray()) {
            return makeNativeArray(value);
        }
        if (value instanceof List) {
            return makeNativeArray((List<?>) value);
        }
        if (value instanceof Map) {
            return makeNativeMap((Map<String, ? extends Object>) value);
        }
        if (value instanceof Bundle) {
            return makeNativeMap((Bundle) value);
        }
        if (value instanceof JavaOnlyMap) {
            return makeNativeMap(((JavaOnlyMap) value).toHashMap());
        }
        return value instanceof JavaOnlyArray ? makeNativeArray((List<?>) ((JavaOnlyArray) value).toArrayList()) : value;
    }

    @JvmStatic
    public static final WritableNativeArray makeNativeArray(List<?> objects) {
        WritableNativeArray nativeArray = new WritableNativeArray();
        if (objects == null) {
            return nativeArray;
        }
        for (Object elem : objects) {
            Object value = INSTANCE.makeNativeObject(elem);
            if (value == null) {
                nativeArray.pushNull();
            } else if (value instanceof Boolean) {
                nativeArray.pushBoolean(((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                nativeArray.pushInt(((Number) value).intValue());
            } else if (value instanceof Double) {
                nativeArray.pushDouble(((Number) value).doubleValue());
            } else if (value instanceof String) {
                nativeArray.pushString((String) value);
            } else if (value instanceof WritableNativeArray) {
                nativeArray.pushArray((ReadableArray) value);
            } else {
                if (!(value instanceof WritableNativeMap)) {
                    throw new IllegalArgumentException("Could not convert " + value.getClass());
                }
                nativeArray.pushMap((ReadableMap) value);
            }
        }
        return nativeArray;
    }

    @JvmStatic
    public static final <T> WritableNativeArray makeNativeArray(final Object objects) {
        if (objects == null) {
            return new WritableNativeArray();
        }
        return makeNativeArray((List<?>) new AbstractList<Object>() { // from class: com.facebook.react.bridge.Arguments.makeNativeArray.1
            @Override // java.util.AbstractList, java.util.List
            public final /* bridge */ Object remove(int index) {
                return removeAt(index);
            }

            public /* bridge */ Object removeAt(int p0) {
                return super.remove(p0);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ int size() {
                return getSize();
            }

            public int getSize() {
                return Array.getLength(objects);
            }

            @Override // java.util.AbstractList, java.util.List
            public Object get(int index) {
                return Array.get(objects, index);
            }
        });
    }

    private final void addEntry(WritableNativeMap nativeMap, String key, Object value) {
        Object nativeObjectValue = makeNativeObject(value);
        if (nativeObjectValue != null) {
            if (!(nativeObjectValue instanceof Boolean)) {
                if (!(nativeObjectValue instanceof Integer)) {
                    if (!(nativeObjectValue instanceof Number)) {
                        if (!(nativeObjectValue instanceof String)) {
                            if (!(nativeObjectValue instanceof WritableNativeArray)) {
                                if (!(nativeObjectValue instanceof WritableNativeMap)) {
                                    throw new IllegalArgumentException("Could not convert " + nativeObjectValue.getClass());
                                }
                                nativeMap.putMap(key, (ReadableMap) nativeObjectValue);
                                return;
                            }
                            nativeMap.putArray(key, (ReadableArray) nativeObjectValue);
                            return;
                        }
                        nativeMap.putString(key, (String) nativeObjectValue);
                        return;
                    }
                    nativeMap.putDouble(key, ((Number) nativeObjectValue).doubleValue());
                    return;
                }
                nativeMap.putInt(key, ((Number) nativeObjectValue).intValue());
                return;
            }
            nativeMap.putBoolean(key, ((Boolean) nativeObjectValue).booleanValue());
            return;
        }
        nativeMap.putNull(key);
    }

    @JvmStatic
    public static final WritableNativeMap makeNativeMap(Map<String, ? extends Object> objects) {
        WritableNativeMap nativeMap = new WritableNativeMap();
        if (objects == null) {
            return nativeMap;
        }
        for (Map.Entry<String, ? extends Object> entry : objects.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            INSTANCE.addEntry(nativeMap, key, value);
        }
        return nativeMap;
    }

    @JvmStatic
    public static final WritableNativeMap makeNativeMap(Bundle bundle) {
        WritableNativeMap nativeMap = new WritableNativeMap();
        if (bundle == null) {
            return nativeMap;
        }
        for (String key : bundle.keySet()) {
            Arguments arguments = INSTANCE;
            Intrinsics.checkNotNull(key);
            arguments.addEntry(nativeMap, key, bundle.get(key));
        }
        return nativeMap;
    }

    @JvmStatic
    public static final WritableArray createArray() {
        return new WritableNativeArray();
    }

    @JvmStatic
    public static final WritableMap createMap() {
        return new WritableNativeMap();
    }

    @Deprecated(message = "Use fromJavaArgs(Array<Any?>) instead. This method is added only to retain compatibility with Java consumers.")
    @JvmStatic
    public static final WritableNativeArray fromJavaArgs(Object args) {
        Intrinsics.checkNotNull(args, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return fromJavaArgs((Object[]) args);
    }

    @JvmStatic
    public static final WritableNativeArray fromJavaArgs(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        WritableNativeArray arguments = new WritableNativeArray();
        int length = args.length;
        for (int i = 0; i < length; i++) {
            Object argument = args[i];
            Class<?> cls = argument != null ? argument.getClass() : null;
            if (cls == null) {
                arguments.pushNull();
            } else if (Intrinsics.areEqual(cls, Boolean.TYPE) || Intrinsics.areEqual(cls, Boolean.class)) {
                Intrinsics.checkNotNull(argument, "null cannot be cast to non-null type kotlin.Boolean");
                arguments.pushBoolean(((Boolean) argument).booleanValue());
            } else if (Intrinsics.areEqual(cls, Integer.TYPE) || Intrinsics.areEqual(cls, Integer.class)) {
                Intrinsics.checkNotNull(argument, "null cannot be cast to non-null type kotlin.Number");
                arguments.pushDouble(((Number) argument).doubleValue());
            } else if (Intrinsics.areEqual(cls, Double.TYPE) || Intrinsics.areEqual(cls, Double.class)) {
                Intrinsics.checkNotNull(argument, "null cannot be cast to non-null type kotlin.Double");
                arguments.pushDouble(((Double) argument).doubleValue());
            } else if (Intrinsics.areEqual(cls, Float.TYPE)) {
                Intrinsics.checkNotNull(argument, "null cannot be cast to non-null type kotlin.Float");
                arguments.pushDouble(((Float) argument).floatValue());
            } else if (Intrinsics.areEqual(cls, Float.class)) {
                Intrinsics.checkNotNull(argument, "null cannot be cast to non-null type kotlin.Float");
                arguments.pushDouble(((Float) argument).floatValue());
            } else if (Intrinsics.areEqual(cls, String.class)) {
                arguments.pushString(argument.toString());
            } else if (Intrinsics.areEqual(cls, WritableNativeMap.class)) {
                Intrinsics.checkNotNull(argument, "null cannot be cast to non-null type com.facebook.react.bridge.WritableNativeMap");
                arguments.pushMap((WritableNativeMap) argument);
            } else {
                if (!Intrinsics.areEqual(cls, WritableNativeArray.class)) {
                    throw new RuntimeException("Cannot convert argument of type " + cls);
                }
                Intrinsics.checkNotNull(argument, "null cannot be cast to non-null type com.facebook.react.bridge.WritableNativeArray");
                arguments.pushArray((WritableNativeArray) argument);
            }
        }
        return arguments;
    }

    @JvmStatic
    public static final WritableArray fromArray(Object array) {
        Intrinsics.checkNotNullParameter(array, "array");
        WritableArray catalystArray = createArray();
        int i = 0;
        if ((array instanceof Object[]) && (((Object[]) array) instanceof String[])) {
            String[] strArr = (String[]) array;
            int length = strArr.length;
            while (i < length) {
                catalystArray.pushString(strArr[i]);
                i++;
            }
        } else if ((array instanceof Object[]) && (((Object[]) array) instanceof Bundle[])) {
            Bundle[] bundleArr = (Bundle[]) array;
            int length2 = bundleArr.length;
            while (i < length2) {
                catalystArray.pushMap(fromBundle(bundleArr[i]));
                i++;
            }
        } else if (array instanceof int[]) {
            int[] iArr = (int[]) array;
            int length3 = iArr.length;
            while (i < length3) {
                catalystArray.pushInt(iArr[i]);
                i++;
            }
        } else if (array instanceof float[]) {
            float[] fArr = (float[]) array;
            int length4 = fArr.length;
            while (i < length4) {
                catalystArray.pushDouble(fArr[i]);
                i++;
            }
        } else if (array instanceof double[]) {
            double[] dArr = (double[]) array;
            int length5 = dArr.length;
            while (i < length5) {
                catalystArray.pushDouble(dArr[i]);
                i++;
            }
        } else if (array instanceof boolean[]) {
            boolean[] zArr = (boolean[]) array;
            int length6 = zArr.length;
            while (i < length6) {
                catalystArray.pushBoolean(zArr[i]);
                i++;
            }
        } else if ((array instanceof Object[]) && (((Object[]) array) instanceof Parcelable[])) {
            Parcelable[] parcelableArr = (Parcelable[]) array;
            int length7 = parcelableArr.length;
            while (i < length7) {
                Parcelable v = parcelableArr[i];
                if (v instanceof Bundle) {
                    catalystArray.pushMap(fromBundle((Bundle) v));
                    i++;
                } else {
                    throw new IllegalArgumentException("Unexpected array member type " + v.getClass());
                }
            }
        } else {
            throw new IllegalArgumentException("Unknown array type " + array.getClass());
        }
        return catalystArray;
    }

    @JvmStatic
    public static final WritableArray fromList(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        WritableArray catalystArray = createArray();
        for (Object obj : list) {
            if (obj == null) {
                catalystArray.pushNull();
            } else if (obj.getClass().isArray()) {
                catalystArray.pushArray(fromArray(obj));
            } else if (obj instanceof Bundle) {
                catalystArray.pushMap(fromBundle((Bundle) obj));
            } else if (obj instanceof List) {
                catalystArray.pushArray(fromList((List) obj));
            } else if (obj instanceof String) {
                catalystArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                catalystArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Number) {
                catalystArray.pushDouble(((Number) obj).doubleValue());
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Unknown value type " + obj.getClass());
                }
                catalystArray.pushBoolean(((Boolean) obj).booleanValue());
            }
        }
        return catalystArray;
    }

    @JvmStatic
    public static final WritableMap fromBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        WritableMap map = createMap();
        for (String key : bundle.keySet()) {
            Object value = bundle.get(key);
            if (value == null) {
                Intrinsics.checkNotNull(key);
                map.putNull(key);
            } else if (value.getClass().isArray()) {
                Intrinsics.checkNotNull(key);
                map.putArray(key, fromArray(value));
            } else if (value instanceof String) {
                Intrinsics.checkNotNull(key);
                map.putString(key, (String) value);
            } else if (value instanceof Number) {
                if (value instanceof Integer) {
                    Intrinsics.checkNotNull(key);
                    map.putInt(key, ((Number) value).intValue());
                } else {
                    Intrinsics.checkNotNull(key);
                    map.putDouble(key, ((Number) value).doubleValue());
                }
            } else if (value instanceof Boolean) {
                Intrinsics.checkNotNull(key);
                map.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Bundle) {
                Intrinsics.checkNotNull(key);
                map.putMap(key, fromBundle((Bundle) value));
            } else {
                if (!(value instanceof List)) {
                    throw new IllegalArgumentException("Could not convert " + value.getClass());
                }
                Intrinsics.checkNotNull(key);
                map.putArray(key, fromList((List) value));
            }
        }
        return map;
    }

    @JvmStatic
    public static final ArrayList<Object> toList(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        ArrayList<Object> arrayList = new ArrayList<>();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            switch (WhenMappings.$EnumSwitchMapping$0[readableArray.getType(i).ordinal()]) {
                case 1:
                    arrayList.add(null);
                    break;
                case 2:
                    arrayList.add(Boolean.valueOf(readableArray.getBoolean(i)));
                    break;
                case 3:
                    double number = readableArray.getDouble(i);
                    if (number == Math.rint(number)) {
                        arrayList.add(Integer.valueOf((int) number));
                    } else {
                        arrayList.add(Double.valueOf(number));
                    }
                    break;
                case 4:
                    arrayList.add(readableArray.getString(i));
                    break;
                case 5:
                    arrayList.add(toBundle(readableArray.getMap(i)));
                    break;
                case 6:
                    arrayList.add(toList(readableArray.getArray(i)));
                    break;
                default:
                    throw new IllegalArgumentException("Could not convert object in array.");
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Bundle toBundle(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator iterator = readableMap.keySetIterator();
        Bundle bundle = new Bundle();
        while (iterator.hasNextKey()) {
            String key = iterator.nextKey();
            switch (WhenMappings.$EnumSwitchMapping$0[readableMap.getType(key).ordinal()]) {
                case 1:
                    bundle.putString(key, null);
                    break;
                case 2:
                    bundle.putBoolean(key, readableMap.getBoolean(key));
                    break;
                case 3:
                    bundle.putDouble(key, readableMap.getDouble(key));
                    break;
                case 4:
                    bundle.putString(key, readableMap.getString(key));
                    break;
                case 5:
                    bundle.putBundle(key, toBundle(readableMap.getMap(key)));
                    break;
                case 6:
                    bundle.putSerializable(key, toList(readableMap.getArray(key)));
                    break;
                default:
                    throw new IllegalArgumentException("Could not convert object with key: " + key + ".");
            }
        }
        return bundle;
    }
}
