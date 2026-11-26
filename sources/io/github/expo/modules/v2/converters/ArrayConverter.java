package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayConverter.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\t2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0017J'\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\"\u001a\u00020#H\u0002¢\u0006\u0002\u0010$R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006%"}, d2 = {"Lio/github/expo/modules/v2/converters/ArrayConverter;", "T", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "<init>", "(Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;)V", "elementConverter", "", "elementClass", "Ljava/lang/Class;", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "isPassthrough", "", "()Z", "fromJni", "value", "(Ljava/lang/Object;)[Ljava/lang/Object;", "toJni", "([Ljava/lang/Object;)Ljava/lang/Object;", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;[Ljava/lang/Object;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)[Ljava/lang/Object;", "newArray", "size", "", "(I)[Ljava/lang/Object;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArrayConverter<T> extends TypeConverter<T[]> {
    private final Class<?> elementClass;
    private final TypeConverter<Object> elementConverter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayConverter(TypeDescriptor.Parametrized typeDescriptor) {
        super(typeDescriptor.isNullable());
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        TypeDescriptor $this$anyConverter$iv = typeDescriptor.getParams()[0];
        TypeConverter<?> converter = $this$anyConverter$iv.getConverter();
        Intrinsics.checkNotNull(converter, "null cannot be cast to non-null type io.github.expo.modules.v2.converters.TypeConverter<kotlin.Any>");
        this.elementConverter = converter;
        Class<?> componentType = typeDescriptor.getJavaClass().getComponentType();
        componentType = (componentType == null || componentType.isPrimitive()) ? null : componentType;
        if (componentType == null) {
            throw new IllegalArgumentException((typeDescriptor.getJavaClass().getName() + " is not an object-array class, so it declares no element type").toString());
        }
        this.elementClass = componentType;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: getCodes-pj4Pta4, reason: not valid java name */
    public int[] getCodes() {
        return CppType.m698pluswHJnekk(CppType.m695nullableIpqU398(CppType.INSTANCE.m720getLISTz4oZPQ(), getIsNullable()), this.elementConverter.getCodes());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public T[] fromJni(Object value) {
        ArrayConverter<T> arrayConverter = this;
        if (value != null) {
            T[] tArrNewArray = newArray(((List) value).size());
            int i = 0;
            if (this.elementConverter.isPassthrough()) {
                Iterator<T> it = ((Iterable) value).iterator();
                while (it.hasNext()) {
                    int i2 = i;
                    i++;
                    tArrNewArray[i2] = it.next();
                }
            } else {
                Iterator<T> it2 = ((Iterable) value).iterator();
                while (it2.hasNext()) {
                    int i3 = i;
                    i++;
                    tArrNewArray[i3] = this.elementConverter.fromJni(it2.next());
                }
            }
            return tArrNewArray;
        }
        if (!arrayConverter.getIsNullable()) {
            throw new IllegalArgumentException("A non-nullable " + CppType.m700toStringimpl(TypeCodes.m735getHeadz4oZPQ(arrayConverter.getCodes())) + " bridge value arrived as null");
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(T[] value) {
        if (this.elementConverter.isPassthrough()) {
            if (value != null) {
                return ArraysKt.toList(value);
            }
            return null;
        }
        if (value == null) {
            return null;
        }
        Collection destination$iv$iv = new ArrayList(value.length);
        for (T t : value) {
            Object it = this.elementConverter.toJni(t);
            destination$iv$iv.add(it);
        }
        return (List) destination$iv$iv;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: writeToBuffer-uOnPpUM, reason: not valid java name and merged with bridge method [inline-methods] */
    public void mo616writeToBufferuOnPpUM(ByteBuffer buf, T[] value) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        ArrayConverter<T> this_$iv = this;
        if (this_$iv.getIsNullable()) {
            BinaryBuffer.m538putBooleanWPjWIpM(buf, value != null);
            if (value == null) {
                return;
            }
        } else if (value == null) {
            throw new IllegalArgumentException("Cannot encode null into a non-nullable slot");
        }
        BinaryBuffer.m549putIntWPjWIpM(buf, value.length);
        for (T t : value) {
            this.elementConverter.mo616writeToBufferuOnPpUM(buf, t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* JADX INFO: renamed from: readFromBuffer-R_h_rCc */
    public T[] mo615readFromBufferR_h_rCc(ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (!getIsNullable() || BinaryBuffer.m511getBooleanimpl(buf)) {
            int iM522getIntimpl = BinaryBuffer.m522getIntimpl(buf);
            T[] tArrNewArray = newArray(iM522getIntimpl);
            for (int i = 0; i < iM522getIntimpl; i++) {
                tArrNewArray[i] = this.elementConverter.mo615readFromBufferR_h_rCc(buf);
            }
            return tArrNewArray;
        }
        return null;
    }

    private final T[] newArray(int size) {
        Object objNewInstance = Array.newInstance(this.elementClass, size);
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of io.github.expo.modules.v2.converters.ArrayConverter>");
        return (T[]) ((Object[]) objNewInstance);
    }
}
