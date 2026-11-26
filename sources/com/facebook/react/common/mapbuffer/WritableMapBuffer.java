package com.facebook.react.common.mapbuffer;

import android.util.SparseArray;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: WritableMapBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\u0010\u0015\n\u0002\u0010\u0013\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\fJ\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rJ\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000eJ\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001J\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000fJ\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010!\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010&\u001a\u0002H'\"\u0006\b\u0000\u0010'\u0018\u00012\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0082\b¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020\u001b*\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180+H\u0096\u0002J\b\u0010,\u001a\u00020\u000fH\u0003J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060.H\u0003¢\u0006\u0002\u0010/R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u00061"}, d2 = {"Lcom/facebook/react/common/mapbuffer/WritableMapBuffer;", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "<init>", "()V", "values", "Landroid/util/SparseArray;", "", "put", "key", "", "value", "", "", "", "", "", "", "putInternal", "count", "getCount", "()I", "contains", "getKeyOffset", "entryAt", "Lcom/facebook/react/common/mapbuffer/MapBuffer$Entry;", TypedValues.Cycle.S_WAVE_OFFSET, "getType", "Lcom/facebook/react/common/mapbuffer/MapBuffer$DataType;", "getBoolean", "getInt", "getLong", "getDouble", "getString", "getMapBuffer", "getMapBufferList", "", "getIntBuffer", "getDoubleBuffer", "verifyValue", "T", "(ILjava/lang/Object;)Ljava/lang/Object;", "dataType", "iterator", "", "getKeys", "getValues", "", "()[Ljava/lang/Object;", "MapBufferEntry", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WritableMapBuffer implements MapBuffer {
    private final SparseArray<Object> values = new SparseArray<>();

    public final WritableMapBuffer put(int key, boolean value) {
        return putInternal(key, Boolean.valueOf(value));
    }

    public final WritableMapBuffer put(int key, int value) {
        return putInternal(key, Integer.valueOf(value));
    }

    public final WritableMapBuffer put(int key, long value) {
        return putInternal(key, Long.valueOf(value));
    }

    public final WritableMapBuffer put(int key, double value) {
        return putInternal(key, Double.valueOf(value));
    }

    public final WritableMapBuffer put(int key, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return putInternal(key, value);
    }

    public final WritableMapBuffer put(int key, MapBuffer value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return putInternal(key, value);
    }

    public final WritableMapBuffer put(int key, int[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return putInternal(key, value);
    }

    public final WritableMapBuffer put(int key, double[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return putInternal(key, value);
    }

    private final WritableMapBuffer putInternal(int key, Object value) {
        IntRange kEY_RANGE$ReactAndroid = MapBuffer.INSTANCE.getKEY_RANGE$ReactAndroid();
        int first = kEY_RANGE$ReactAndroid.getFirst();
        boolean z = false;
        if (key <= kEY_RANGE$ReactAndroid.getLast() && first <= key) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException("Only integers in [0;65535] range are allowed for keys.".toString());
        }
        this.values.put(key, value);
        return this;
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getCount() {
        return this.values.size();
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public boolean contains(int key) {
        return this.values.get(key) != null;
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getKeyOffset(int key) {
        return this.values.indexOfKey(key);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public MapBuffer.Entry entryAt(int offset) {
        return new MapBufferEntry(offset);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public MapBuffer.DataType getType(int key) {
        Object value = this.values.get(key);
        if (!(value != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        return dataType(value, key);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public boolean getBoolean(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof Boolean) {
            return ((Boolean) value$iv).booleanValue();
        }
        throw new IllegalStateException(("Expected " + Boolean.class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getInt(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof Integer) {
            return ((Number) value$iv).intValue();
        }
        throw new IllegalStateException(("Expected " + Integer.class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public long getLong(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof Long) {
            return ((Number) value$iv).longValue();
        }
        throw new IllegalStateException(("Expected " + Long.class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public double getDouble(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof Double) {
            return ((Number) value$iv).doubleValue();
        }
        throw new IllegalStateException(("Expected " + Double.class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public String getString(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof String) {
            return (String) value$iv;
        }
        throw new IllegalStateException(("Expected " + String.class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public MapBuffer getMapBuffer(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof MapBuffer) {
            return (MapBuffer) value$iv;
        }
        throw new IllegalStateException(("Expected " + MapBuffer.class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public List<MapBuffer> getMapBufferList(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof List) {
            return (List) value$iv;
        }
        throw new IllegalStateException(("Expected " + List.class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int[] getIntBuffer(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof int[]) {
            return (int[]) value$iv;
        }
        throw new IllegalStateException(("Expected " + int[].class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public double[] getDoubleBuffer(int key) {
        Object value$iv = this.values.get(key);
        if (!(value$iv != null)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        if (value$iv instanceof double[]) {
            return (double[]) value$iv;
        }
        throw new IllegalStateException(("Expected " + double[].class + " for key: " + key + ", found " + value$iv.getClass() + " instead.").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final /* synthetic */ <T> T verifyValue(int key, Object value) {
        if (!(value != 0)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        Intrinsics.reifiedOperationMarker(3, "T");
        if (!(value instanceof Object)) {
            Intrinsics.reifiedOperationMarker(4, "T");
            throw new IllegalStateException(("Expected " + Object.class + " for key: " + key + ", found " + value.getClass() + " instead.").toString());
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MapBuffer.DataType dataType(Object $this$dataType, int key) {
        if ($this$dataType instanceof Boolean) {
            return MapBuffer.DataType.BOOL;
        }
        if ($this$dataType instanceof Integer) {
            return MapBuffer.DataType.INT;
        }
        if ($this$dataType instanceof Long) {
            return MapBuffer.DataType.LONG;
        }
        if ($this$dataType instanceof Double) {
            return MapBuffer.DataType.DOUBLE;
        }
        if ($this$dataType instanceof String) {
            return MapBuffer.DataType.STRING;
        }
        if ($this$dataType instanceof MapBuffer) {
            return MapBuffer.DataType.MAP;
        }
        if ($this$dataType instanceof int[]) {
            return MapBuffer.DataType.INT_BUFFER;
        }
        if ($this$dataType instanceof double[]) {
            return MapBuffer.DataType.DOUBLE_BUFFER;
        }
        throw new IllegalStateException("Key " + key + " has value of unknown type: " + $this$dataType.getClass());
    }

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.WritableMapBuffer$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: WritableMapBuffer.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\t\u001a\u00020\nH\u0096\u0002J\t\u0010\u000b\u001a\u00020\u0002H\u0096\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"com/facebook/react/common/mapbuffer/WritableMapBuffer$iterator$1", "", "Lcom/facebook/react/common/mapbuffer/MapBuffer$Entry;", "count", "", "getCount", "()I", "setCount", "(I)V", "hasNext", "", "next", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<MapBuffer.Entry>, KMappedMarker {
        private int count;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        AnonymousClass1() {
        }

        public final int getCount() {
            return this.count;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.count < WritableMapBuffer.this.values.size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MapBuffer.Entry next() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int i = this.count;
            this.count = i + 1;
            return writableMapBuffer.new MapBufferEntry(i);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<MapBuffer.Entry> iterator() {
        return new AnonymousClass1();
    }

    /* JADX INFO: compiled from: WritableMapBuffer.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020 0,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/facebook/react/common/mapbuffer/WritableMapBuffer$MapBufferEntry;", "Lcom/facebook/react/common/mapbuffer/MapBuffer$Entry;", "index", "", "<init>", "(Lcom/facebook/react/common/mapbuffer/WritableMapBuffer;I)V", "key", "getKey", "()I", "type", "Lcom/facebook/react/common/mapbuffer/MapBuffer$DataType;", "getType", "()Lcom/facebook/react/common/mapbuffer/MapBuffer$DataType;", "booleanValue", "", "getBooleanValue", "()Z", "intValue", "getIntValue", "longValue", "", "getLongValue", "()J", "doubleValue", "", "getDoubleValue", "()D", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "mapBufferValue", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "getMapBufferValue", "()Lcom/facebook/react/common/mapbuffer/MapBuffer;", "intBufferValue", "", "getIntBufferValue", "()[I", "doubleBufferValue", "", "getDoubleBufferValue", "()[D", "mapBufferListValue", "", "getMapBufferListValue", "()Ljava/util/List;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class MapBufferEntry implements MapBuffer.Entry {
        private final int index;
        private final int key;
        private final MapBuffer.DataType type;

        public MapBufferEntry(int index) {
            this.index = index;
            this.key = WritableMapBuffer.this.values.keyAt(this.index);
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            Object objValueAt = WritableMapBuffer.this.values.valueAt(this.index);
            Intrinsics.checkNotNullExpressionValue(objValueAt, "valueAt(...)");
            this.type = writableMapBuffer.dataType(objValueAt, getKey());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int getKey() {
            return this.key;
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public MapBuffer.DataType getType() {
            return this.type;
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public boolean getBooleanValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof Boolean) {
                return ((Boolean) value$iv).booleanValue();
            }
            throw new IllegalStateException(("Expected " + Boolean.class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int getIntValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof Integer) {
                return ((Number) value$iv).intValue();
            }
            throw new IllegalStateException(("Expected " + Integer.class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public long getLongValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof Long) {
                return ((Number) value$iv).longValue();
            }
            throw new IllegalStateException(("Expected " + Long.class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public double getDoubleValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof Double) {
                return ((Number) value$iv).doubleValue();
            }
            throw new IllegalStateException(("Expected " + Double.class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public String getStringValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof String) {
                return (String) value$iv;
            }
            throw new IllegalStateException(("Expected " + String.class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public MapBuffer getMapBufferValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof MapBuffer) {
                return (MapBuffer) value$iv;
            }
            throw new IllegalStateException(("Expected " + MapBuffer.class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int[] getIntBufferValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof int[]) {
                return (int[]) value$iv;
            }
            throw new IllegalStateException(("Expected " + int[].class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public double[] getDoubleBufferValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof double[]) {
                return (double[]) value$iv;
            }
            throw new IllegalStateException(("Expected " + double[].class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public List<MapBuffer> getMapBufferListValue() {
            WritableMapBuffer writableMapBuffer = WritableMapBuffer.this;
            int key$iv = getKey();
            Object value$iv = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(value$iv != null)) {
                throw new IllegalArgumentException(("Key not found: " + key$iv).toString());
            }
            if (value$iv instanceof List) {
                return (List) value$iv;
            }
            throw new IllegalStateException(("Expected " + List.class + " for key: " + key$iv + ", found " + value$iv.getClass() + " instead.").toString());
        }
    }

    private final int[] getKeys() {
        int size = this.values.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.values.keyAt(i);
        }
        return iArr;
    }

    private final Object[] getValues() {
        int size = this.values.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            Object objValueAt = this.values.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(objValueAt, "valueAt(...)");
            objArr[i] = objValueAt;
        }
        return objArr;
    }
}
