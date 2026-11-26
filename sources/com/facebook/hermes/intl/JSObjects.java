package com.facebook.hermes.intl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JSObjects {
    private static Object s_null;
    private static Object s_undefined;

    private static class UndefinedObject {
        private UndefinedObject() {
        }
    }

    private static class NullObject {
        private NullObject() {
        }
    }

    static {
        s_undefined = new UndefinedObject();
        s_null = new NullObject();
    }

    public static Object Undefined() {
        return s_undefined;
    }

    public static boolean isUndefined(Object object) {
        return object instanceof UndefinedObject;
    }

    public static Object Null() {
        return s_null;
    }

    public static boolean isNull(Object object) {
        return object instanceof NullObject;
    }

    public static boolean isString(Object object) {
        return object instanceof String;
    }

    public static Object newString() {
        return new String();
    }

    public static Object newString(String str) {
        return str;
    }

    public static boolean isBoolean(Object object) {
        return object instanceof Boolean;
    }

    public static Object newBoolean() {
        return Boolean.FALSE;
    }

    public static Object newBoolean(boolean b) {
        return Boolean.valueOf(b);
    }

    public static Object newBoolean(String str) {
        return Boolean.valueOf(str);
    }

    public static boolean getJavaBoolean(Object object) {
        return ((Boolean) object).booleanValue();
    }

    public static boolean isNumber(Object object) {
        return object instanceof Double;
    }

    public static Object newNumber(double d) {
        return Double.valueOf(d);
    }

    public static double getJavaDouble(Object object) {
        return ((Double) object).doubleValue();
    }

    public static String getJavaString(Object object) {
        return (String) object;
    }

    public static boolean isArray(Object object) {
        return object instanceof Object[];
    }

    public static boolean isObject(Object object) {
        return object instanceof HashMap;
    }

    public static Map<String, Object> getJavaMap(Object object) {
        return (HashMap) object;
    }

    public static Object newObject() {
        return new HashMap();
    }

    public static Object Get(Object options, String property) {
        HashMap<String, Object> javaObject = (HashMap) options;
        if (javaObject.containsKey(property)) {
            Object value = javaObject.get(property);
            return value == null ? Null() : value;
        }
        return Undefined();
    }

    public static void Put(Object options, String property, Object value) {
        HashMap<String, Object> javaObject = (HashMap) options;
        javaObject.put(property, value);
    }
}
