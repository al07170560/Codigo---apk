package expo.modules.core.arguments;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface ReadableArguments {
    boolean containsKey(String str);

    Object get(String str);

    boolean getBoolean(String str, boolean z);

    double getDouble(String str, double d);

    int getInt(String str, int i);

    List getList(String str, List list);

    Map getMap(String str, Map map);

    String getString(String str, String str2);

    boolean isEmpty();

    Collection<String> keys();

    int size();

    default boolean getBoolean(String key) {
        return getBoolean(key, false);
    }

    default double getDouble(String key) {
        return getDouble(key, 0.0d);
    }

    default int getInt(String key) {
        return getInt(key, 0);
    }

    default String getString(String key) {
        return getString(key, null);
    }

    default List getList(String key) {
        return getList(key, null);
    }

    default Map getMap(String key) {
        return getMap(key, null);
    }

    default ReadableArguments getArguments(String key) {
        Object value = get(key);
        if (value instanceof Map) {
            return new MapArguments((Map) value);
        }
        return null;
    }

    default Bundle toBundle() {
        Bundle bundle = new Bundle();
        for (String key : keys()) {
            Object value = get(key);
            if (value == null) {
                bundle.putString(key, null);
            } else if (value instanceof String) {
                bundle.putString(key, (String) value);
            } else if (value instanceof Integer) {
                bundle.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Double) {
                bundle.putDouble(key, ((Double) value).doubleValue());
            } else if (value instanceof Long) {
                bundle.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Boolean) {
                bundle.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof ArrayList) {
                bundle.putParcelableArrayList(key, (ArrayList) value);
            } else if (value instanceof Map) {
                bundle.putBundle(key, new MapArguments((Map) value).toBundle());
            } else if (value instanceof Bundle) {
                bundle.putBundle(key, (Bundle) value);
            } else {
                throw new UnsupportedOperationException("Could not put a value of " + value.getClass() + " to bundle.");
            }
        }
        return bundle;
    }
}
