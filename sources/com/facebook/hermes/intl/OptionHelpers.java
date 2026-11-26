package com.facebook.hermes.intl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class OptionHelpers {

    public enum OptionType {
        BOOLEAN,
        STRING
    }

    public static Object DefaultNumberOption(String property, Object value, Object minimum, Object maximum, Object fallback) throws JSRangeErrorException {
        if (JSObjects.isUndefined(value)) {
            return fallback;
        }
        if (!JSObjects.isNumber(value)) {
            throw new JSRangeErrorException(property + " value is invalid.");
        }
        double d = JSObjects.getJavaDouble(value);
        if (Double.isNaN(d) || d > JSObjects.getJavaDouble(maximum) || d < JSObjects.getJavaDouble(minimum)) {
            throw new JSRangeErrorException(property + " value is invalid.");
        }
        return value;
    }

    public static Object GetNumberOption(Object options, String property, Object minimum, Object maximum, Object fallback) throws JSRangeErrorException {
        Object value = JSObjects.Get(options, property);
        return DefaultNumberOption(property, value, minimum, maximum, fallback);
    }

    public static Object GetOption(Object options, String property, OptionType type, Object validValues, Object fallback) throws JSRangeErrorException {
        Object value = JSObjects.Get(options, property);
        if (JSObjects.isUndefined(value)) {
            return fallback;
        }
        if (JSObjects.isNull(value)) {
            value = "";
        }
        if (type == OptionType.BOOLEAN && !JSObjects.isBoolean(value)) {
            throw new JSRangeErrorException("Boolean option expected but not found");
        }
        if (type == OptionType.STRING && !JSObjects.isString(value)) {
            throw new JSRangeErrorException("String option expected but not found");
        }
        if (!JSObjects.isUndefined(validValues) && !Arrays.asList((Object[]) validValues).contains(value)) {
            throw new JSRangeErrorException("String option expected but not found");
        }
        return value;
    }

    public static <T extends Enum<T>> T searchEnum(Class<T> cls, Object obj) {
        try {
            if (JSObjects.isUndefined(obj)) {
                return (T) Enum.valueOf(cls, "UNDEFINED");
            }
            if (JSObjects.isNull(obj)) {
                return null;
            }
            String javaString = JSObjects.getJavaString(obj);
            if (javaString.equals("2-digit")) {
                return (T) Enum.valueOf(cls, "DIGIT2");
            }
            for (T t : cls.getEnumConstants()) {
                if (t.name().compareToIgnoreCase(javaString) == 0) {
                    return t;
                }
            }
            return null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
