package expo.modules.core.arguments;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class MapArguments implements ReadableArguments {
    private Map<String, Object> mMap;

    public MapArguments() {
        this.mMap = new HashMap();
    }

    public MapArguments(Map<String, Object> map) {
        this.mMap = map;
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public Collection<String> keys() {
        return this.mMap.keySet();
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public boolean containsKey(String key) {
        return this.mMap.containsKey(key);
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public Object get(String key) {
        return this.mMap.get(key);
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public boolean getBoolean(String key, boolean defaultValue) {
        Object value = this.mMap.get(key);
        if (value instanceof Boolean) {
            return ((Boolean) value).booleanValue();
        }
        return defaultValue;
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public double getDouble(String key, double defaultValue) {
        Object value = this.mMap.get(key);
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        return defaultValue;
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public int getInt(String key, int defaultValue) {
        Object value = this.mMap.get(key);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return defaultValue;
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public String getString(String key, String defaultValue) {
        Object value = this.mMap.get(key);
        if (value instanceof String) {
            return (String) value;
        }
        return defaultValue;
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public List getList(String key, List defaultValue) {
        Object value = this.mMap.get(key);
        if (value instanceof List) {
            return (List) value;
        }
        return defaultValue;
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public Map getMap(String key, Map defaultValue) {
        Object value = this.mMap.get(key);
        if (value instanceof Map) {
            return (Map) value;
        }
        return defaultValue;
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public boolean isEmpty() {
        return this.mMap.isEmpty();
    }

    @Override // expo.modules.core.arguments.ReadableArguments
    public int size() {
        return this.mMap.size();
    }
}
