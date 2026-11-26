package com.facebook.react.common.mapbuffer;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.jni.HybridClassBase;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.ViewProps;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UShort;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Typography;

/* JADX INFO: compiled from: ReadableMapBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0002GHB\u0019\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0016H\u0002J\u0017\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0006H\u0002J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000,2\u0006\u0010*\u001a\u00020\u0006H\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u00101\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0010\u00102\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u00103\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u00104\u001a\u0002052\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0010\u00106\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u00107\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u00108\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u00109\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010:\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010;\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010<\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00000,2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010>\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010?\u001a\u0002002\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010@\u001a\u00020\u0006H\u0016J\u0013\u0010A\u001a\u00020&2\b\u0010B\u001a\u0004\u0018\u00010CH\u0096\u0002J\b\u0010D\u001a\u00020(H\u0016J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u0002050FH\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006I"}, d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "Lcom/facebook/jni/HybridClassBase;", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "buffer", "Ljava/nio/ByteBuffer;", "offsetToMapBuffer", "", "<init>", "(Ljava/nio/ByteBuffer;I)V", "value", "count", "getCount", "()I", "offsetForDynamicData", "getOffsetForDynamicData", "cloneWithOffset", TypedValues.Cycle.S_WAVE_OFFSET, "readHeader", "", "getBucketIndexForKey", "intKey", "readDataType", "Lcom/facebook/react/common/mapbuffer/MapBuffer$DataType;", "bucketIndex", "getTypedValueOffsetForKey", "key", "expected", "readUnsignedShort", "Lkotlin/UShort;", "bufferPosition", "readUnsignedShort-BwKQO78", "(I)S", "readDoubleValue", "", "readIntValue", "readLongValue", "", "readBooleanValue", "", "readStringValue", "", "readMapBufferValue", ViewProps.POSITION, "readMapBufferListValue", "", "readIntBufferValue", "", "readDoubleBufferValue", "", "getKeyOffsetForBucketIndex", "contains", "getKeyOffset", "entryAt", "Lcom/facebook/react/common/mapbuffer/MapBuffer$Entry;", "getType", "getInt", "getLong", "getDouble", "getString", "getBoolean", "getMapBuffer", "getMapBufferList", "getIntBuffer", "getDoubleBuffer", "hashCode", "equals", "other", "", "toString", "iterator", "", "MapBufferEntry", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReadableMapBuffer extends HybridClassBase implements MapBuffer {
    private static final int BUCKET_SIZE = 12;
    private static final MapBuffer.DataType[] DATA_TYPES = MapBuffer.DataType.values();
    private static final int HEADER_SIZE = 2;
    private static final int TYPE_OFFSET = 2;
    private static final int VALUE_OFFSET = 4;
    private final ByteBuffer buffer;
    private int count;
    private final int offsetToMapBuffer;

    /* JADX INFO: compiled from: ReadableMapBuffer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MapBuffer.DataType.values().length];
            try {
                iArr[MapBuffer.DataType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MapBuffer.DataType.INT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MapBuffer.DataType.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MapBuffer.DataType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MapBuffer.DataType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[MapBuffer.DataType.MAP.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[MapBuffer.DataType.INT_BUFFER.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[MapBuffer.DataType.DOUBLE_BUFFER.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[MapBuffer.DataType.MAP_BUFFER_LIST.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReadableMapBuffer(ByteBuffer buffer, int offsetToMapBuffer) {
        this.buffer = buffer;
        this.offsetToMapBuffer = offsetToMapBuffer;
        readHeader();
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getCount() {
        return this.count;
    }

    private final int getOffsetForDynamicData() {
        return getKeyOffsetForBucketIndex(getCount());
    }

    private final ReadableMapBuffer cloneWithOffset(int offset) {
        ByteBuffer $this$cloneWithOffset_u24lambda_u240 = this.buffer.duplicate();
        $this$cloneWithOffset_u24lambda_u240.position(offset);
        Intrinsics.checkNotNullExpressionValue($this$cloneWithOffset_u24lambda_u240, "apply(...)");
        return new ReadableMapBuffer($this$cloneWithOffset_u24lambda_u240, offset);
    }

    private final void readHeader() {
        this.buffer.order(ByteOrder.LITTLE_ENDIAN);
        this.count = m269readUnsignedShortBwKQO78(this.offsetToMapBuffer) & UShort.MAX_VALUE;
    }

    private final int getBucketIndexForKey(int intKey) {
        IntRange kEY_RANGE$ReactAndroid = MapBuffer.INSTANCE.getKEY_RANGE$ReactAndroid();
        int first = kEY_RANGE$ReactAndroid.getFirst();
        boolean z = false;
        if (intKey <= kEY_RANGE$ReactAndroid.getLast() && first <= intKey) {
            z = true;
        }
        if (!z) {
            return -1;
        }
        short key = UShort.m1033constructorimpl((short) intKey);
        int lo = 0;
        int hi = getCount() - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            short midVal = m269readUnsignedShortBwKQO78(getKeyOffsetForBucketIndex(mid));
            if (Intrinsics.compare(midVal & UShort.MAX_VALUE, key & UShort.MAX_VALUE) < 0) {
                lo = mid + 1;
            } else {
                if (Intrinsics.compare(midVal & UShort.MAX_VALUE, 65535 & key) <= 0) {
                    return mid;
                }
                hi = mid - 1;
            }
        }
        return -1;
    }

    private final MapBuffer.DataType readDataType(int bucketIndex) {
        int value = m269readUnsignedShortBwKQO78(getKeyOffsetForBucketIndex(bucketIndex) + 2) & 65535;
        if (ReactNativeFeatureFlags.enableAndroidTextMeasurementOptimizations()) {
            return DATA_TYPES[value];
        }
        return MapBuffer.DataType.values()[value];
    }

    private final int getTypedValueOffsetForKey(int key, MapBuffer.DataType expected) {
        int bucketIndex = getBucketIndexForKey(key);
        if (!(bucketIndex != -1)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        MapBuffer.DataType dataType = readDataType(bucketIndex);
        if (!(dataType == expected)) {
            throw new IllegalStateException(("Expected " + expected + " for key: " + key + ", found " + dataType + " instead.").toString());
        }
        return getKeyOffsetForBucketIndex(bucketIndex) + 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: readUnsignedShort-BwKQO78, reason: not valid java name */
    public final short m269readUnsignedShortBwKQO78(int bufferPosition) {
        return UShort.m1033constructorimpl(this.buffer.getShort(bufferPosition));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double readDoubleValue(int bufferPosition) {
        return this.buffer.getDouble(bufferPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int readIntValue(int bufferPosition) {
        return this.buffer.getInt(bufferPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long readLongValue(int bufferPosition) {
        return this.buffer.getLong(bufferPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readBooleanValue(int bufferPosition) {
        return readIntValue(bufferPosition) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readStringValue(int bufferPosition) {
        int offset = getOffsetForDynamicData() + this.buffer.getInt(bufferPosition);
        int sizeOfString = this.buffer.getInt(bufferPosition + 4);
        byte[] result = new byte[sizeOfString];
        this.buffer.position(offset);
        this.buffer.get(result, 0, sizeOfString);
        return new String(result, Charsets.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReadableMapBuffer readMapBufferValue(int position) {
        int offset = getOffsetForDynamicData() + this.buffer.getInt(position);
        return cloneWithOffset(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ReadableMapBuffer> readMapBufferListValue(int position) {
        ArrayList readMapBufferList = new ArrayList();
        int offset = getOffsetForDynamicData() + this.buffer.getInt(position);
        int sizeMapBufferList = this.buffer.getInt(position + 4);
        int curLen = 0;
        while (curLen < sizeMapBufferList) {
            int sizeMapBuffer = this.buffer.getInt(offset + curLen);
            int curLen2 = curLen + 4;
            readMapBufferList.add(cloneWithOffset(offset + curLen2));
            curLen = curLen2 + sizeMapBuffer;
        }
        return readMapBufferList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] readIntBufferValue(int bufferPosition) {
        int offset = getOffsetForDynamicData() + this.buffer.getInt(bufferPosition);
        int byteLength = this.buffer.getInt(bufferPosition + 4);
        int count = byteLength / 4;
        int[] result = new int[count];
        ByteBuffer $this$readIntBufferValue_u24lambda_u243 = this.buffer.duplicate().order(this.buffer.order());
        $this$readIntBufferValue_u24lambda_u243.position(offset);
        $this$readIntBufferValue_u24lambda_u243.asIntBuffer().get(result);
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double[] readDoubleBufferValue(int bufferPosition) {
        int offset = getOffsetForDynamicData() + this.buffer.getInt(bufferPosition);
        int byteLength = this.buffer.getInt(bufferPosition + 4);
        int count = byteLength / 8;
        double[] result = new double[count];
        ByteBuffer $this$readDoubleBufferValue_u24lambda_u244 = this.buffer.duplicate().order(this.buffer.order());
        $this$readDoubleBufferValue_u24lambda_u244.position(offset);
        $this$readDoubleBufferValue_u24lambda_u244.asDoubleBuffer().get(result);
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getKeyOffsetForBucketIndex(int bucketIndex) {
        return this.offsetToMapBuffer + 2 + (bucketIndex * 12);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public boolean contains(int key) {
        return getBucketIndexForKey(key) != -1;
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getKeyOffset(int key) {
        return getBucketIndexForKey(key);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public MapBuffer.Entry entryAt(int offset) {
        return new MapBufferEntry(getKeyOffsetForBucketIndex(offset));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public MapBuffer.DataType getType(int key) {
        int bucketIndex = getBucketIndexForKey(key);
        if (!(bucketIndex != -1)) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        return readDataType(bucketIndex);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getInt(int key) {
        return readIntValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.INT));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public long getLong(int key) {
        return readLongValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.LONG));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public double getDouble(int key) {
        return readDoubleValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.DOUBLE));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public String getString(int key) {
        return readStringValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.STRING));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public boolean getBoolean(int key) {
        return readBooleanValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.BOOL));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public ReadableMapBuffer getMapBuffer(int key) {
        return readMapBufferValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.MAP));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public List<ReadableMapBuffer> getMapBufferList(int key) {
        return readMapBufferListValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.MAP_BUFFER_LIST));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int[] getIntBuffer(int key) {
        return readIntBufferValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.INT_BUFFER));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public double[] getDoubleBuffer(int key) {
        return readDoubleBufferValue(getTypedValueOffsetForKey(key, MapBuffer.DataType.DOUBLE_BUFFER));
    }

    public int hashCode() {
        this.buffer.rewind();
        return this.buffer.hashCode();
    }

    public boolean equals(Object other) {
        if (!(other instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer thisByteBuffer = this.buffer;
        ByteBuffer otherByteBuffer = ((ReadableMapBuffer) other).buffer;
        if (thisByteBuffer == otherByteBuffer) {
            return true;
        }
        thisByteBuffer.rewind();
        otherByteBuffer.rewind();
        return Intrinsics.areEqual(thisByteBuffer, otherByteBuffer);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("{");
        CollectionsKt.joinTo(this, builder, (112 & 2) != 0 ? ", " : null, (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : new Function1() { // from class: com.facebook.react.common.mapbuffer.ReadableMapBuffer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadableMapBuffer.toString$lambda$7((MapBuffer.Entry) obj);
            }
        });
        builder.append('}');
        String string = builder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    static final CharSequence toString$lambda$7(MapBuffer.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        StringBuilder $this$toString_u24lambda_u247_u24lambda_u246 = new StringBuilder();
        $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getKey());
        $this$toString_u24lambda_u247_u24lambda_u246.append('=');
        switch (WhenMappings.$EnumSwitchMapping$0[entry.getType().ordinal()]) {
            case 1:
                $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getBooleanValue());
                break;
            case 2:
                $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getIntValue());
                break;
            case 3:
                $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getLongValue());
                break;
            case 4:
                $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getDoubleValue());
                break;
            case 5:
                $this$toString_u24lambda_u247_u24lambda_u246.append(Typography.quote);
                $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getStringValue());
                $this$toString_u24lambda_u247_u24lambda_u246.append(Typography.quote);
                break;
            case 6:
                $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getMapBufferValue().toString());
                break;
            case 7:
                String string = Arrays.toString(entry.getIntBufferValue());
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                $this$toString_u24lambda_u247_u24lambda_u246.append(string);
                break;
            case 8:
                String string2 = Arrays.toString(entry.getDoubleBufferValue());
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                $this$toString_u24lambda_u247_u24lambda_u246.append(string2);
                break;
            case 9:
                $this$toString_u24lambda_u247_u24lambda_u246.append(entry.getMapBufferListValue().toString());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return $this$toString_u24lambda_u247_u24lambda_u246;
    }

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.ReadableMapBuffer$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadableMapBuffer.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u000b\u001a\u00020\fH\u0096\u0002J\t\u0010\r\u001a\u00020\u0002H\u0096\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000e"}, d2 = {"com/facebook/react/common/mapbuffer/ReadableMapBuffer$iterator$1", "", "Lcom/facebook/react/common/mapbuffer/MapBuffer$Entry;", "current", "", "getCurrent", "()I", "setCurrent", "(I)V", "last", "getLast", "hasNext", "", "next", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<MapBuffer.Entry>, KMappedMarker {
        private int current;
        private final int last;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        AnonymousClass1() {
            this.last = ReadableMapBuffer.this.getCount() - 1;
        }

        public final int getCurrent() {
            return this.current;
        }

        public final void setCurrent(int i) {
            this.current = i;
        }

        public final int getLast() {
            return this.last;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current <= this.last;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MapBuffer.Entry next() {
            ReadableMapBuffer readableMapBuffer = ReadableMapBuffer.this;
            ReadableMapBuffer readableMapBuffer2 = ReadableMapBuffer.this;
            int i = this.current;
            this.current = i + 1;
            return readableMapBuffer.new MapBufferEntry(readableMapBuffer2.getKeyOffsetForBucketIndex(i));
        }
    }

    @Override // java.lang.Iterable
    public Iterator<MapBuffer.Entry> iterator() {
        return new AnonymousClass1();
    }

    /* JADX INFO: compiled from: ReadableMapBuffer.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020#0/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$MapBufferEntry;", "Lcom/facebook/react/common/mapbuffer/MapBuffer$Entry;", "bucketOffset", "", "<init>", "(Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;I)V", "assertType", "", "expected", "Lcom/facebook/react/common/mapbuffer/MapBuffer$DataType;", "key", "getKey", "()I", "type", "getType", "()Lcom/facebook/react/common/mapbuffer/MapBuffer$DataType;", "doubleValue", "", "getDoubleValue", "()D", "intValue", "getIntValue", "longValue", "", "getLongValue", "()J", "booleanValue", "", "getBooleanValue", "()Z", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "mapBufferValue", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "getMapBufferValue", "()Lcom/facebook/react/common/mapbuffer/MapBuffer;", "intBufferValue", "", "getIntBufferValue", "()[I", "doubleBufferValue", "", "getDoubleBufferValue", "()[D", "mapBufferListValue", "", "getMapBufferListValue", "()Ljava/util/List;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class MapBufferEntry implements MapBuffer.Entry {
        private final int bucketOffset;

        public MapBufferEntry(int bucketOffset) {
            this.bucketOffset = bucketOffset;
        }

        private final void assertType(MapBuffer.DataType expected) {
            MapBuffer.DataType dataType = getType();
            if (!(expected == dataType)) {
                throw new IllegalStateException(("Expected " + expected + " for key: " + getKey() + " found " + dataType + " instead.").toString());
            }
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int getKey() {
            return ReadableMapBuffer.this.m269readUnsignedShortBwKQO78(this.bucketOffset) & UShort.MAX_VALUE;
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public MapBuffer.DataType getType() {
            return ReactNativeFeatureFlags.enableAndroidTextMeasurementOptimizations() ? ReadableMapBuffer.DATA_TYPES[65535 & ReadableMapBuffer.this.m269readUnsignedShortBwKQO78(this.bucketOffset + 2)] : MapBuffer.DataType.values()[65535 & ReadableMapBuffer.this.m269readUnsignedShortBwKQO78(this.bucketOffset + 2)];
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public double getDoubleValue() {
            assertType(MapBuffer.DataType.DOUBLE);
            return ReadableMapBuffer.this.readDoubleValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int getIntValue() {
            assertType(MapBuffer.DataType.INT);
            return ReadableMapBuffer.this.readIntValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public long getLongValue() {
            assertType(MapBuffer.DataType.LONG);
            return ReadableMapBuffer.this.readLongValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public boolean getBooleanValue() {
            assertType(MapBuffer.DataType.BOOL);
            return ReadableMapBuffer.this.readBooleanValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public String getStringValue() {
            assertType(MapBuffer.DataType.STRING);
            return ReadableMapBuffer.this.readStringValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public MapBuffer getMapBufferValue() {
            assertType(MapBuffer.DataType.MAP);
            return ReadableMapBuffer.this.readMapBufferValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int[] getIntBufferValue() {
            assertType(MapBuffer.DataType.INT_BUFFER);
            return ReadableMapBuffer.this.readIntBufferValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public double[] getDoubleBufferValue() {
            assertType(MapBuffer.DataType.DOUBLE_BUFFER);
            return ReadableMapBuffer.this.readDoubleBufferValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public List<MapBuffer> getMapBufferListValue() {
            assertType(MapBuffer.DataType.MAP_BUFFER_LIST);
            return ReadableMapBuffer.this.readMapBufferListValue(this.bucketOffset + 4);
        }
    }
}
