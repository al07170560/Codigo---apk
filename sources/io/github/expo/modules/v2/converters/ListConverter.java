package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListConverter.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n2\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ>\u0010\u001f\u001a\u00020\u0017\"\u0004\b\u0000\u0010 2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\u00022!\u0010\"\u001a\u001d\u0012\u0013\u0012\u0011H ¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00170#H\u0082\bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006'"}, d2 = {"Lio/github/expo/modules/v2/converters/ListConverter;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "<init>", "(Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;)V", "elementDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$ObjectLike;", "elementConverter", "", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "[I", "isPassthrough", "", "()Z", "fromJni", "value", "toJni", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/List;", "iterateOver", "T", "values", "putElement", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "element", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ListConverter extends TypeConverter<List<?>> {
    private final int[] codes;
    private final TypeConverter<Object> elementConverter;
    private final TypeDescriptor.ObjectLike elementDescriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListConverter(TypeDescriptor.Parametrized typeDescriptor) {
        super(typeDescriptor.isNullable());
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.elementDescriptor = typeDescriptor.getParams()[0];
        TypeDescriptor $this$anyConverter$iv = this.elementDescriptor;
        TypeConverter<?> converter = $this$anyConverter$iv.getConverter();
        Intrinsics.checkNotNull(converter, "null cannot be cast to non-null type io.github.expo.modules.v2.converters.TypeConverter<kotlin.Any>");
        this.elementConverter = converter;
        this.codes = CppType.m698pluswHJnekk(CppType.m695nullableIpqU398(CppType.INSTANCE.m720getLISTz4oZPQ(), getIsNullable()), this.elementConverter.getCodes());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: getCodes-pj4Pta4, reason: from getter */
    public int[] getCodes() {
        return this.codes;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return this.elementConverter.isPassthrough();
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public List<?> fromJni(Object value) {
        ListConverter this_$iv = this;
        if (value != null) {
            if (this.elementConverter.isPassthrough()) {
                return (List) value;
            }
            Iterable $this$map$iv = (Iterable) value;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Object it = this.elementConverter.fromJni(item$iv$iv);
                destination$iv$iv.add(it);
            }
            return (List) destination$iv$iv;
        }
        if (!this_$iv.getIsNullable()) {
            throw new IllegalArgumentException("A non-nullable " + CppType.m700toStringimpl(TypeCodes.m735getHeadz4oZPQ(this_$iv.getCodes())) + " bridge value arrived as null");
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(List<?> value) {
        if (this.elementConverter.isPassthrough()) {
            return value;
        }
        if (value == null) {
            return null;
        }
        List<?> $this$map$iv = value;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Object it = this.elementConverter.toJni(item$iv$iv);
            destination$iv$iv.add(it);
        }
        return (List) destination$iv$iv;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM, reason: avoid collision after fix types in other method and not valid java name and merged with bridge method [inline-methods] */
    public void mo616writeToBufferuOnPpUM(ByteBuffer buf, List<?> value) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        ListConverter this_$iv = this;
        List<?> list = value;
        if (this_$iv.getIsNullable()) {
            BinaryBuffer.m538putBooleanWPjWIpM(buf, list != null);
            if (list == null) {
                return;
            }
        } else if (list == null) {
            throw new IllegalArgumentException("Cannot encode null into a non-nullable slot");
        }
        BinaryBuffer.m549putIntWPjWIpM(buf, list.size());
        boolean fastPath = !this.elementConverter.getIsNullable() && (this.elementConverter instanceof PassthroughConverter);
        if (fastPath) {
            int elementKind = ((PassthroughConverter) this.elementConverter).getKind();
            if (CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m707getBOX_DOUBLEz4oZPQ())) {
                List<?> $this$forEach$iv$iv = list;
                for (Object element$iv$iv : $this$forEach$iv$iv) {
                    TypeConverter this_$iv2 = this_$iv;
                    double it = ((Number) element$iv$iv).doubleValue();
                    BinaryBuffer.m542putDoubleWPjWIpM(buf, it);
                    this_$iv = this_$iv2;
                    list = list;
                }
                return;
            }
            if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m709getBOX_INTz4oZPQ())) {
                if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m710getBOX_LONGz4oZPQ())) {
                    if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m708getBOX_FLOATz4oZPQ())) {
                        if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m706getBOX_BOOLEANz4oZPQ())) {
                            if (CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m712getDOUBLEz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m716getINTz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m721getLONGz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m714getFLOATz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m704getBOOLEANz4oZPQ())) {
                                throw new IllegalStateException("List has to use boxed types".toString());
                            }
                        } else {
                            List values$iv = list;
                            List $this$forEach$iv$iv2 = values$iv;
                            for (Object element$iv$iv2 : $this$forEach$iv$iv2) {
                                List values$iv2 = values$iv;
                                boolean it2 = ((Boolean) element$iv$iv2).booleanValue();
                                BinaryBuffer.m538putBooleanWPjWIpM(buf, it2);
                                values$iv = values$iv2;
                            }
                            return;
                        }
                    } else {
                        List values$iv3 = list;
                        List $this$forEach$iv$iv3 = values$iv3;
                        for (Object element$iv$iv3 : $this$forEach$iv$iv3) {
                            List values$iv4 = values$iv3;
                            float it3 = ((Number) element$iv$iv3).floatValue();
                            BinaryBuffer.m546putFloatWPjWIpM(buf, it3);
                            values$iv3 = values$iv4;
                        }
                        return;
                    }
                } else {
                    List values$iv5 = list;
                    ListConverter this_$iv3 = this;
                    List $this$forEach$iv$iv4 = values$iv5;
                    for (Object element$iv$iv4 : $this$forEach$iv$iv4) {
                        List values$iv6 = values$iv5;
                        long it4 = ((Number) element$iv$iv4).longValue();
                        BinaryBuffer.m553putLongWPjWIpM(buf, it4);
                        values$iv5 = values$iv6;
                        this_$iv3 = this_$iv3;
                    }
                    return;
                }
            } else {
                List values$iv7 = list;
                List $this$forEach$iv$iv5 = values$iv7;
                for (Object element$iv$iv5 : $this$forEach$iv$iv5) {
                    List values$iv8 = values$iv7;
                    int it5 = ((Number) element$iv$iv5).intValue();
                    BinaryBuffer.m549putIntWPjWIpM(buf, it5);
                    values$iv7 = values$iv8;
                }
                return;
            }
        }
        for (Object item : list) {
            this.elementConverter.mo616writeToBufferuOnPpUM(buf, item);
        }
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: readFromBuffer-R_h_rCc, reason: avoid collision after fix types in other method */
    public List<?> mo615readFromBufferR_h_rCc(ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        ListConverter this_$iv = this;
        ArrayList list = null;
        if (this_$iv.getIsNullable() && !BinaryBuffer.m511getBooleanimpl(buf)) {
            return null;
        }
        int count = BinaryBuffer.m522getIntimpl(buf);
        boolean fastPath = !this.elementConverter.getIsNullable() && (this.elementConverter instanceof PassthroughConverter);
        if (fastPath) {
            int elementKind = ((PassthroughConverter) this.elementConverter).getKind();
            if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m707getBOX_DOUBLEz4oZPQ())) {
                if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m709getBOX_INTz4oZPQ())) {
                    if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m710getBOX_LONGz4oZPQ())) {
                        if (!CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m708getBOX_FLOATz4oZPQ())) {
                            if (CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m706getBOX_BOOLEANz4oZPQ())) {
                                ArrayList result = new ArrayList(count);
                                for (int i = 0; i < count; i++) {
                                    result.add(Boolean.valueOf(BinaryBuffer.m511getBooleanimpl(buf)));
                                }
                                list = result;
                            } else if (CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m712getDOUBLEz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m716getINTz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m721getLONGz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m714getFLOATz4oZPQ()) || CppType.m690equalsimpl0(elementKind, CppType.INSTANCE.m704getBOOLEANz4oZPQ())) {
                                throw new IllegalStateException("List has to use boxed types".toString());
                            }
                        } else {
                            list = ArraysKt.toList(BinaryBuffer.m521getFloatsimpl(buf, count));
                        }
                    } else {
                        list = ArraysKt.toList(BinaryBuffer.m529getLongsimpl(buf, count));
                    }
                } else {
                    list = ArraysKt.toList(BinaryBuffer.m524getIntsimpl(buf, count));
                }
            } else {
                list = ArraysKt.toList(BinaryBuffer.m517getDoublesimpl(buf, count));
            }
            if (list != null) {
                return list;
            }
        }
        ArrayList list2 = new ArrayList(count);
        for (int i2 = 0; i2 < count; i2++) {
            list2.add(this.elementConverter.mo615readFromBufferR_h_rCc(buf));
        }
        return list2;
    }

    private final <T> void iterateOver(List<?> values, Function1<? super T, Unit> putElement) {
        Intrinsics.checkNotNull(values, "null cannot be cast to non-null type kotlin.collections.List<T of io.github.expo.modules.v2.converters.ListConverter.iterateOver>");
        List<?> $this$forEach$iv = values;
        for (Object element$iv : $this$forEach$iv) {
            putElement.invoke(element$iv);
        }
    }
}
