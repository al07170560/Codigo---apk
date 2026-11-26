package io.github.expo.modules.v2.binary;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.ListHeader;
import io.github.expo.modules.v2.jsi.JavaScriptObject;
import io.github.expo.modules.v2.jsi.JavaScriptValue;
import io.github.expo.modules.v2.records.Record;
import io.github.expo.modules.v2.records.RecordCodec;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordType;
import io.github.expo.modules.v2.records.SchemaId;
import io.github.expo.modules.v2.records.readers.BufferRecordReader;
import io.github.expo.modules.v2.records.writers.BufferRecordWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BinaryValueCodec.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00152\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0002\u0010\u001aJ\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"H\u0002¢\u0006\u0004\b#\u0010$J7\u0010%\u001a\"\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010\u00010&j\u0010\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010\u0001`(2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b,\u0010\n¨\u0006-"}, d2 = {"Lio/github/expo/modules/v2/binary/BinaryValueCodec;", "", "<init>", "()V", "writeDynamic", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "value", "writeDynamic-uOnPpUM$react_release", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)V", "readDynamic", "readDynamic-R_h_rCc$react_release", "(Ljava/nio/ByteBuffer;)Ljava/lang/Object;", "writeDynamicList", "list", "", "writeDynamicList-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "readDynamicList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "readDynamicList-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;", "dynamicScalarTagOf", "", "(Ljava/util/List;)Ljava/lang/Integer;", "(Ljava/lang/Object;)Ljava/lang/Integer;", "writeDynamicScalar", "scalarTag", "writeDynamicScalar-i6ZDxrg", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;I)V", "writeDynamicMap", "map", "", "writeDynamicMap-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/Map;)V", "readDynamicMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "readDynamicMap-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/HashMap;", "writeDynamicExternalSchema", "writeDynamicExternalSchema-uOnPpUM", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BinaryValueCodec {
    public static final BinaryValueCodec INSTANCE = new BinaryValueCodec();

    private BinaryValueCodec() {
    }

    /* JADX INFO: renamed from: writeDynamic-uOnPpUM$react_release, reason: not valid java name */
    public final void m606writeDynamicuOnPpUM$react_release(ByteBuffer buf, Object value) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (value != null) {
            if (!(value instanceof Boolean)) {
                if (!(value instanceof Integer)) {
                    if (!(value instanceof Long)) {
                        if (!(value instanceof Float)) {
                            if (!(value instanceof Double)) {
                                if (!(value instanceof String)) {
                                    if (!(value instanceof List)) {
                                        if (!(value instanceof Map)) {
                                            if (!(value instanceof double[])) {
                                                if (!(value instanceof int[])) {
                                                    if (!(value instanceof long[])) {
                                                        if (!(value instanceof float[])) {
                                                            if (value instanceof boolean[]) {
                                                                BinaryBuffer.m552putListHeadercwiCPus(buf, ((boolean[]) value).length, 0);
                                                                for (boolean element : (boolean[]) value) {
                                                                    BinaryBuffer.m538putBooleanWPjWIpM(buf, element);
                                                                }
                                                                Unit unit = Unit.INSTANCE;
                                                                return;
                                                            }
                                                            if (!(value instanceof byte[])) {
                                                                if ((value instanceof JavaScriptValue) || (value instanceof JavaScriptObject) || Intrinsics.areEqual(value, Unit.INSTANCE)) {
                                                                    throw new SlotOnlyValueException();
                                                                }
                                                                m601writeDynamicExternalSchemauOnPpUM(buf, value);
                                                                Unit unit2 = Unit.INSTANCE;
                                                                return;
                                                            }
                                                            BinaryBuffer.m505boximpl(BinaryBuffer.m561putTaggedByteArrayWPjWIpM(buf, (byte[]) value));
                                                            return;
                                                        }
                                                        BinaryBuffer.m505boximpl(BinaryBuffer.m548putFloatsWPjWIpM(BinaryBuffer.m552putListHeadercwiCPus(buf, ((float[]) value).length, 4), (float[]) value));
                                                        return;
                                                    }
                                                    BinaryBuffer.m505boximpl(BinaryBuffer.m555putLongsWPjWIpM(BinaryBuffer.m552putListHeadercwiCPus(buf, ((long[]) value).length, 3), (long[]) value));
                                                    return;
                                                }
                                                BinaryBuffer.m505boximpl(BinaryBuffer.m551putIntsWPjWIpM(BinaryBuffer.m552putListHeadercwiCPus(buf, ((int[]) value).length, 2), (int[]) value));
                                                return;
                                            }
                                            BinaryBuffer.m505boximpl(BinaryBuffer.m544putDoublesWPjWIpM(BinaryBuffer.m552putListHeadercwiCPus(buf, ((double[]) value).length, 5), (double[]) value));
                                            return;
                                        }
                                        m603writeDynamicMapuOnPpUM(buf, (Map) value);
                                        Unit unit3 = Unit.INSTANCE;
                                        return;
                                    }
                                    m602writeDynamicListuOnPpUM(buf, (List) value);
                                    Unit unit4 = Unit.INSTANCE;
                                    return;
                                }
                                BinaryBuffer.m505boximpl(BinaryBuffer.m567putTaggedStringWPjWIpM(buf, (String) value));
                                return;
                            }
                            BinaryBuffer.m505boximpl(BinaryBuffer.m562putTaggedDoubleWPjWIpM(buf, ((Number) value).doubleValue()));
                            return;
                        }
                        BinaryBuffer.m505boximpl(BinaryBuffer.m563putTaggedFloatWPjWIpM(buf, ((Number) value).floatValue()));
                        return;
                    }
                    BinaryBuffer.m505boximpl(BinaryBuffer.m565putTaggedLongWPjWIpM(buf, ((Number) value).longValue()));
                    return;
                }
                BinaryBuffer.m505boximpl(BinaryBuffer.m564putTaggedIntWPjWIpM(buf, ((Number) value).intValue()));
                return;
            }
            BinaryBuffer.m505boximpl(BinaryBuffer.m560putTaggedBooleanWPjWIpM(buf, ((Boolean) value).booleanValue()));
            return;
        }
        BinaryBuffer.m505boximpl(BinaryBuffer.m566putTaggedNullBdoBPnE(buf));
    }

    /* JADX INFO: renamed from: readDynamic-R_h_rCc$react_release, reason: not valid java name */
    public final Object m605readDynamicR_h_rCc$react_release(ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        int tag = BinaryBuffer.m534getTagimpl(buf);
        DefaultConstructorMarker defaultConstructorMarker = null;
        switch (tag) {
            case 0:
                return Boolean.valueOf(BinaryBuffer.m511getBooleanimpl(buf));
            case 1:
                return BinaryBuffer.m533getStringimpl(buf);
            case 2:
                return Integer.valueOf(BinaryBuffer.m522getIntimpl(buf));
            case 3:
                return Long.valueOf(BinaryBuffer.m527getLongimpl(buf));
            case 4:
                return Float.valueOf(BinaryBuffer.m519getFloatimpl(buf));
            case 5:
                return Double.valueOf(BinaryBuffer.m515getDoubleimpl(buf));
            case 6:
                return m599readDynamicListR_h_rCc(buf);
            case 7:
                return m600readDynamicMapR_h_rCc(buf);
            case 8:
                return null;
            case 9:
                return BinaryBuffer.m513getByteArrayimpl(buf);
            case 10:
                int schemaId = SchemaId.m668constructorimpl(BinaryBuffer.m518getExternalSchemaIdimpl(buf));
                return RecordRegistry.INSTANCE.m662typeForvoaxQT4$react_release(schemaId).getCodec().decode(new BufferRecordReader(buf, defaultConstructorMarker));
            default:
                throw new IllegalStateException("Unknown binary tag: " + tag);
        }
    }

    /* JADX INFO: renamed from: writeDynamicList-uOnPpUM, reason: not valid java name */
    private final void m602writeDynamicListuOnPpUM(ByteBuffer buf, List<?> list) {
        Integer scalarTag = dynamicScalarTagOf(list);
        if (scalarTag == null) {
            BinaryBuffer.m552putListHeadercwiCPus(buf, list.size(), 255);
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                m606writeDynamicuOnPpUM$react_release(buf, it.next());
            }
            return;
        }
        BinaryBuffer.m552putListHeadercwiCPus(buf, list.size(), scalarTag.intValue());
        for (Object element : list) {
            Intrinsics.checkNotNull(element);
            m604writeDynamicScalari6ZDxrg(buf, element, scalarTag.intValue());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: readDynamicList-R_h_rCc, reason: not valid java name */
    private final ArrayList<Object> m599readDynamicListR_h_rCc(ByteBuffer buf) {
        ListHeader listHeaderM526getListHeaderimpl = BinaryBuffer.m526getListHeaderimpl(buf);
        int count = listHeaderM526getListHeaderimpl.getCount();
        int elementTag = listHeaderM526getListHeaderimpl.getElementTag();
        ArrayList<Object> arrayList = new ArrayList<>(count);
        int i = 0;
        switch (elementTag) {
            case 0:
                while (i < count) {
                    arrayList.add(Boolean.valueOf(BinaryBuffer.m511getBooleanimpl(buf)));
                    i++;
                }
                return arrayList;
            case 2:
                int[] $this$forEach$iv = BinaryBuffer.m524getIntsimpl(buf, count);
                int length = $this$forEach$iv.length;
                while (i < length) {
                    int element$iv = $this$forEach$iv[i];
                    arrayList.add(Integer.valueOf(element$iv));
                    i++;
                }
                return arrayList;
            case 3:
                long[] $this$forEach$iv2 = BinaryBuffer.m529getLongsimpl(buf, count);
                int length2 = $this$forEach$iv2.length;
                while (i < length2) {
                    long element$iv2 = $this$forEach$iv2[i];
                    arrayList.add(Long.valueOf(element$iv2));
                    i++;
                }
                return arrayList;
            case 4:
                float[] $this$forEach$iv3 = BinaryBuffer.m521getFloatsimpl(buf, count);
                int length3 = $this$forEach$iv3.length;
                while (i < length3) {
                    float element$iv3 = $this$forEach$iv3[i];
                    arrayList.add(Float.valueOf(element$iv3));
                    i++;
                }
                return arrayList;
            case 5:
                double[] $this$forEach$iv4 = BinaryBuffer.m517getDoublesimpl(buf, count);
                int length4 = $this$forEach$iv4.length;
                while (i < length4) {
                    double element$iv4 = $this$forEach$iv4[i];
                    arrayList.add(Double.valueOf(element$iv4));
                    i++;
                }
                return arrayList;
            case 255:
                while (i < count) {
                    arrayList.add(INSTANCE.m605readDynamicR_h_rCc$react_release(buf));
                    i++;
                }
                return arrayList;
            default:
                throw new IllegalStateException("Unknown list element tag: " + elementTag);
        }
    }

    private final Integer dynamicScalarTagOf(List<?> list) {
        Integer numDynamicScalarTagOf;
        Integer numDynamicScalarTagOf2;
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) list);
        if (objFirstOrNull == null || (numDynamicScalarTagOf = dynamicScalarTagOf(objFirstOrNull)) == null) {
            return null;
        }
        int tag = numDynamicScalarTagOf.intValue();
        Integer numValueOf = Integer.valueOf(tag);
        int candidate = numValueOf.intValue();
        List<?> $this$all$iv = list;
        boolean z = true;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (it.hasNext()) {
                Object element$iv = it.next();
                if (!((element$iv == null || (numDynamicScalarTagOf2 = INSTANCE.dynamicScalarTagOf(element$iv)) == null || numDynamicScalarTagOf2.intValue() != candidate) ? false : true)) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return numValueOf;
        }
        return null;
    }

    private final Integer dynamicScalarTagOf(Object value) {
        if (value instanceof Double) {
            return 5;
        }
        if (value instanceof Integer) {
            return 2;
        }
        if (value instanceof Long) {
            return 3;
        }
        if (value instanceof Float) {
            return 4;
        }
        return value instanceof Boolean ? 0 : null;
    }

    /* JADX INFO: renamed from: writeDynamicScalar-i6ZDxrg, reason: not valid java name */
    private final void m604writeDynamicScalari6ZDxrg(ByteBuffer buf, Object value, int scalarTag) {
        switch (scalarTag) {
            case 0:
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Boolean");
                BinaryBuffer.m538putBooleanWPjWIpM(buf, ((Boolean) value).booleanValue());
                return;
            case 1:
            default:
                throw new IllegalStateException("Not a bulk-run element tag: " + scalarTag);
            case 2:
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                BinaryBuffer.m549putIntWPjWIpM(buf, ((Integer) value).intValue());
                return;
            case 3:
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                BinaryBuffer.m553putLongWPjWIpM(buf, ((Long) value).longValue());
                return;
            case 4:
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Float");
                BinaryBuffer.m546putFloatWPjWIpM(buf, ((Float) value).floatValue());
                return;
            case 5:
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Double");
                BinaryBuffer.m542putDoubleWPjWIpM(buf, ((Double) value).doubleValue());
                return;
        }
    }

    /* JADX INFO: renamed from: writeDynamicMap-uOnPpUM, reason: not valid java name */
    private final void m603writeDynamicMapuOnPpUM(ByteBuffer buf, Map<?, ?> map) {
        BinaryBuffer.m556putMapHeaderWPjWIpM(buf, map.size());
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!(key instanceof String)) {
                throw new IllegalArgumentException("Cannot binary-encode a Map with non-String key".toString());
            }
            BinaryBuffer.m557putStringWPjWIpM(buf, (String) key);
            m606writeDynamicuOnPpUM$react_release(buf, value);
        }
    }

    /* JADX INFO: renamed from: readDynamicMap-R_h_rCc, reason: not valid java name */
    private final HashMap<String, Object> m600readDynamicMapR_h_rCc(ByteBuffer buf) {
        int count = BinaryBuffer.m530getMapSizeimpl(buf);
        HashMap<String, Object> map = new HashMap<>(((count * 4) / 3) + 1);
        for (int i = 0; i < count; i++) {
            map.put(BinaryBuffer.m533getStringimpl(buf), INSTANCE.m605readDynamicR_h_rCc$react_release(buf));
        }
        return map;
    }

    /* JADX INFO: renamed from: writeDynamicExternalSchema-uOnPpUM, reason: not valid java name */
    private final void m601writeDynamicExternalSchemauOnPpUM(ByteBuffer buf, Object value) {
        RecordType<?> recordTypeTypeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release(value.getClass());
        if (recordTypeTypeFor$react_release == null) {
            throw new IllegalArgumentException("No external schema registered for " + value.getClass().getName() + "; annotate the class with @io.github.expo.modules.v2.Record, or call RecordRegistry.register before the payload encode begins");
        }
        BinaryBuffer.m545putExternalSchemaHeaderWPjWIpM(buf, recordTypeTypeFor$react_release.m666getSchemaIdGvrSWAs());
        BufferRecordWriter writer = new BufferRecordWriter(buf, null);
        RecordCodec<Record> anyCodec = recordTypeTypeFor$react_release.getAnyCodec();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type io.github.expo.modules.v2.records.Record");
        anyCodec.encode((Record) value, writer);
    }
}
