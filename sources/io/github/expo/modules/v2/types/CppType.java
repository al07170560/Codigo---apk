package io.github.expo.modules.v2.types;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.infer.annotation.ThreadConfined;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Languages;

/* JADX INFO: compiled from: CppType.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087@\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0080\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0080\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\"\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b+\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\u0088\u0001\u0002¨\u0006-"}, d2 = {"Lio/github/expo/modules/v2/types/CppType;", "", "code", "", "constructor-impl", "(I)I", "getCode", "()I", "nullable", "isNullable", "", "nullable-IpqU398", "(IZ)I", "plus", "Lio/github/expo/modules/v2/types/TypeCodes;", "tail", "plus-wHJnekk", "(I[I)[I", "schemaId", "Lio/github/expo/modules/v2/records/SchemaId;", "plus-xzi7F-U$react_release", "(II)[I", "classId", "Lio/github/expo/modules/v2/sharedobjects/SharedClassId;", "plus-SrtlfEY$react_release", "toTypeCodes", "toTypeCodes-pj4Pta4", "(I)[I", "codeWithoutHeader", "getCodeWithoutHeader-impl", "isNullable-impl", "(I)Z", "usesBuffer", "getUsesBuffer-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class CppType {
    public static final int HEAD_FLAGS = 768;
    public static final int NULLABLE = 256;
    public static final int USES_BUFFER = 512;
    private final int code;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int BOOLEAN = m688constructorimpl(0);
    private static final int STRING = m688constructorimpl(1);
    private static final int INT = m688constructorimpl(2);
    private static final int LONG = m688constructorimpl(3);
    private static final int FLOAT = m688constructorimpl(4);
    private static final int DOUBLE = m688constructorimpl(5);
    private static final int LIST = m688constructorimpl(6);
    private static final int MAP = m688constructorimpl(7);
    private static final int ANY = m688constructorimpl(8);
    private static final int DOUBLE_ARRAY = m688constructorimpl(9);
    private static final int INT_ARRAY = m688constructorimpl(10);
    private static final int LONG_ARRAY = m688constructorimpl(11);
    private static final int FLOAT_ARRAY = m688constructorimpl(12);
    private static final int BOOLEAN_ARRAY = m688constructorimpl(13);
    private static final int BYTE_ARRAY = m688constructorimpl(14);
    private static final int RECORD = m688constructorimpl(15);
    private static final int JS_VALUE = m688constructorimpl(16);
    private static final int JS_OBJECT = m688constructorimpl(17);
    private static final int UNIT = m688constructorimpl(18);
    private static final int BOX_INT = m688constructorimpl(19);
    private static final int BOX_BOOLEAN = m688constructorimpl(20);
    private static final int BOX_LONG = m688constructorimpl(21);
    private static final int BOX_FLOAT = m688constructorimpl(22);
    private static final int BOX_DOUBLE = m688constructorimpl(23);
    private static final int SHARED_OBJECT = m688constructorimpl(24);

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ CppType m687boximpl(int i) {
        return new CppType(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m688constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m689equalsimpl(int i, Object obj) {
        return (obj instanceof CppType) && i == ((CppType) obj).m702unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m690equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m693hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public boolean equals(Object obj) {
        return m689equalsimpl(this.code, obj);
    }

    public int hashCode() {
        return m693hashCodeimpl(this.code);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m702unboximpl() {
        return this.code;
    }

    private /* synthetic */ CppType(int code) {
        this.code = code;
    }

    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: nullable-IpqU398$default, reason: not valid java name */
    public static /* synthetic */ int m696nullableIpqU398$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return m695nullableIpqU398(i, z);
    }

    /* JADX INFO: renamed from: nullable-IpqU398, reason: not valid java name */
    public static final int m695nullableIpqU398(int arg0, boolean isNullable) {
        if (isNullable) {
            return m688constructorimpl(arg0 | 256);
        }
        return arg0;
    }

    /* JADX INFO: renamed from: plus-wHJnekk, reason: not valid java name */
    public static final int[] m698pluswHJnekk(int arg0, int[] tail) {
        Intrinsics.checkNotNullParameter(tail, "tail");
        int[] out = new int[TypeCodes.m736getSizeimpl(tail) + 1];
        out[0] = arg0;
        ArraysKt.copyInto$default(tail, out, 1, 0, 0, 12, (Object) null);
        return TypeCodes.m729constructorimpl(out);
    }

    /* JADX INFO: renamed from: toTypeCodes-pj4Pta4, reason: not valid java name */
    public static final int[] m701toTypeCodespj4Pta4(int arg0) {
        return TypeCodes.INSTANCE.m745ofDWjln38(arg0);
    }

    /* JADX INFO: renamed from: getCodeWithoutHeader-impl, reason: not valid java name */
    public static final int m691getCodeWithoutHeaderimpl(int arg0) {
        return arg0 & (-769);
    }

    /* JADX INFO: renamed from: isNullable-impl, reason: not valid java name */
    public static final boolean m694isNullableimpl(int arg0) {
        return (arg0 & 256) != 0;
    }

    /* JADX INFO: renamed from: getUsesBuffer-impl, reason: not valid java name */
    public static final boolean m692getUsesBufferimpl(int arg0) {
        return (arg0 & 512) != 0;
    }

    public String toString() {
        return m700toStringimpl(this.code);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m700toStringimpl(int arg0) {
        String name;
        int iM688constructorimpl = m688constructorimpl(m691getCodeWithoutHeaderimpl(arg0));
        if (m690equalsimpl0(iM688constructorimpl, BOOLEAN)) {
            name = TypedValues.Custom.S_BOOLEAN;
        } else if (m690equalsimpl0(iM688constructorimpl, STRING)) {
            name = TypedValues.Custom.S_STRING;
        } else if (m690equalsimpl0(iM688constructorimpl, INT)) {
            name = "int";
        } else if (m690equalsimpl0(iM688constructorimpl, LONG)) {
            name = "long";
        } else if (m690equalsimpl0(iM688constructorimpl, FLOAT)) {
            name = TypedValues.Custom.S_FLOAT;
        } else if (m690equalsimpl0(iM688constructorimpl, DOUBLE)) {
            name = "double";
        } else if (m690equalsimpl0(iM688constructorimpl, LIST)) {
            name = "list";
        } else if (m690equalsimpl0(iM688constructorimpl, MAP)) {
            name = "map";
        } else if (m690equalsimpl0(iM688constructorimpl, ANY)) {
            name = Languages.ANY;
        } else if (m690equalsimpl0(iM688constructorimpl, DOUBLE_ARRAY)) {
            name = "double_array";
        } else if (m690equalsimpl0(iM688constructorimpl, INT_ARRAY)) {
            name = "int_array";
        } else if (m690equalsimpl0(iM688constructorimpl, LONG_ARRAY)) {
            name = "long_array";
        } else if (m690equalsimpl0(iM688constructorimpl, FLOAT_ARRAY)) {
            name = "float_array";
        } else if (m690equalsimpl0(iM688constructorimpl, BOOLEAN_ARRAY)) {
            name = "boolean_array";
        } else if (m690equalsimpl0(iM688constructorimpl, BYTE_ARRAY)) {
            name = "byte_array";
        } else if (m690equalsimpl0(iM688constructorimpl, RECORD)) {
            name = "record";
        } else if (m690equalsimpl0(iM688constructorimpl, JS_VALUE)) {
            name = "js_value";
        } else if (m690equalsimpl0(iM688constructorimpl, JS_OBJECT)) {
            name = "js_object";
        } else if (m690equalsimpl0(iM688constructorimpl, UNIT)) {
            name = "unit";
        } else if (m690equalsimpl0(iM688constructorimpl, BOX_INT)) {
            name = "box_int";
        } else if (m690equalsimpl0(iM688constructorimpl, BOX_BOOLEAN)) {
            name = "box_boolean";
        } else if (m690equalsimpl0(iM688constructorimpl, BOX_LONG)) {
            name = "box_long";
        } else if (m690equalsimpl0(iM688constructorimpl, BOX_FLOAT)) {
            name = "box_float";
        } else if (m690equalsimpl0(iM688constructorimpl, BOX_DOUBLE)) {
            name = "box_double";
        } else {
            name = m690equalsimpl0(iM688constructorimpl, SHARED_OBJECT) ? "shared_object" : "unknown(code=" + arg0 + ")";
        }
        return name + (m694isNullableimpl(arg0) ? "?" : "") + (m692getUsesBufferimpl(arg0) ? " (buffered)" : "");
    }

    /* JADX INFO: compiled from: CppType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007R\u0013\u0010\u001f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b \u0010\u0007R\u0013\u0010!\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\"\u0010\u0007R\u0013\u0010#\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b$\u0010\u0007R\u0013\u0010%\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b&\u0010\u0007R\u0013\u0010'\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b(\u0010\u0007R\u0013\u0010)\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b*\u0010\u0007R\u0013\u0010+\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b,\u0010\u0007R\u0013\u0010-\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b.\u0010\u0007R\u0013\u0010/\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b0\u0010\u0007R\u0013\u00101\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b2\u0010\u0007R\u0013\u00103\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b4\u0010\u0007R\u0013\u00105\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b6\u0010\u0007R\u0013\u00107\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b8\u0010\u0007R\u000e\u00109\u001a\u00020:X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020:X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020:X\u0080T¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lio/github/expo/modules/v2/types/CppType$Companion;", "", "<init>", "()V", "BOOLEAN", "Lio/github/expo/modules/v2/types/CppType;", "getBOOLEAN-z4oZP-Q", "()I", "I", "STRING", "getSTRING-z4oZP-Q", "INT", "getINT-z4oZP-Q", "LONG", "getLONG-z4oZP-Q", "FLOAT", "getFLOAT-z4oZP-Q", "DOUBLE", "getDOUBLE-z4oZP-Q", "LIST", "getLIST-z4oZP-Q", "MAP", "getMAP-z4oZP-Q", ThreadConfined.ANY, "getANY-z4oZP-Q", "DOUBLE_ARRAY", "getDOUBLE_ARRAY-z4oZP-Q", "INT_ARRAY", "getINT_ARRAY-z4oZP-Q", "LONG_ARRAY", "getLONG_ARRAY-z4oZP-Q", "FLOAT_ARRAY", "getFLOAT_ARRAY-z4oZP-Q", "BOOLEAN_ARRAY", "getBOOLEAN_ARRAY-z4oZP-Q", "BYTE_ARRAY", "getBYTE_ARRAY-z4oZP-Q", "RECORD", "getRECORD-z4oZP-Q", "JS_VALUE", "getJS_VALUE-z4oZP-Q", "JS_OBJECT", "getJS_OBJECT-z4oZP-Q", "UNIT", "getUNIT-z4oZP-Q", "BOX_INT", "getBOX_INT-z4oZP-Q", "BOX_BOOLEAN", "getBOX_BOOLEAN-z4oZP-Q", "BOX_LONG", "getBOX_LONG-z4oZP-Q", "BOX_FLOAT", "getBOX_FLOAT-z4oZP-Q", "BOX_DOUBLE", "getBOX_DOUBLE-z4oZP-Q", "SHARED_OBJECT", "getSHARED_OBJECT-z4oZP-Q", "NULLABLE", "", "USES_BUFFER", "HEAD_FLAGS", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getBOOLEAN-z4oZP-Q, reason: not valid java name */
        public final int m704getBOOLEANz4oZPQ() {
            return CppType.BOOLEAN;
        }

        /* JADX INFO: renamed from: getSTRING-z4oZP-Q, reason: not valid java name */
        public final int m726getSTRINGz4oZPQ() {
            return CppType.STRING;
        }

        /* JADX INFO: renamed from: getINT-z4oZP-Q, reason: not valid java name */
        public final int m716getINTz4oZPQ() {
            return CppType.INT;
        }

        /* JADX INFO: renamed from: getLONG-z4oZP-Q, reason: not valid java name */
        public final int m721getLONGz4oZPQ() {
            return CppType.LONG;
        }

        /* JADX INFO: renamed from: getFLOAT-z4oZP-Q, reason: not valid java name */
        public final int m714getFLOATz4oZPQ() {
            return CppType.FLOAT;
        }

        /* JADX INFO: renamed from: getDOUBLE-z4oZP-Q, reason: not valid java name */
        public final int m712getDOUBLEz4oZPQ() {
            return CppType.DOUBLE;
        }

        /* JADX INFO: renamed from: getLIST-z4oZP-Q, reason: not valid java name */
        public final int m720getLISTz4oZPQ() {
            return CppType.LIST;
        }

        /* JADX INFO: renamed from: getMAP-z4oZP-Q, reason: not valid java name */
        public final int m723getMAPz4oZPQ() {
            return CppType.MAP;
        }

        /* JADX INFO: renamed from: getANY-z4oZP-Q, reason: not valid java name */
        public final int m703getANYz4oZPQ() {
            return CppType.ANY;
        }

        /* JADX INFO: renamed from: getDOUBLE_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m713getDOUBLE_ARRAYz4oZPQ() {
            return CppType.DOUBLE_ARRAY;
        }

        /* JADX INFO: renamed from: getINT_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m717getINT_ARRAYz4oZPQ() {
            return CppType.INT_ARRAY;
        }

        /* JADX INFO: renamed from: getLONG_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m722getLONG_ARRAYz4oZPQ() {
            return CppType.LONG_ARRAY;
        }

        /* JADX INFO: renamed from: getFLOAT_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m715getFLOAT_ARRAYz4oZPQ() {
            return CppType.FLOAT_ARRAY;
        }

        /* JADX INFO: renamed from: getBOOLEAN_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m705getBOOLEAN_ARRAYz4oZPQ() {
            return CppType.BOOLEAN_ARRAY;
        }

        /* JADX INFO: renamed from: getBYTE_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m711getBYTE_ARRAYz4oZPQ() {
            return CppType.BYTE_ARRAY;
        }

        /* JADX INFO: renamed from: getRECORD-z4oZP-Q, reason: not valid java name */
        public final int m724getRECORDz4oZPQ() {
            return CppType.RECORD;
        }

        /* JADX INFO: renamed from: getJS_VALUE-z4oZP-Q, reason: not valid java name */
        public final int m719getJS_VALUEz4oZPQ() {
            return CppType.JS_VALUE;
        }

        /* JADX INFO: renamed from: getJS_OBJECT-z4oZP-Q, reason: not valid java name */
        public final int m718getJS_OBJECTz4oZPQ() {
            return CppType.JS_OBJECT;
        }

        /* JADX INFO: renamed from: getUNIT-z4oZP-Q, reason: not valid java name */
        public final int m727getUNITz4oZPQ() {
            return CppType.UNIT;
        }

        /* JADX INFO: renamed from: getBOX_INT-z4oZP-Q, reason: not valid java name */
        public final int m709getBOX_INTz4oZPQ() {
            return CppType.BOX_INT;
        }

        /* JADX INFO: renamed from: getBOX_BOOLEAN-z4oZP-Q, reason: not valid java name */
        public final int m706getBOX_BOOLEANz4oZPQ() {
            return CppType.BOX_BOOLEAN;
        }

        /* JADX INFO: renamed from: getBOX_LONG-z4oZP-Q, reason: not valid java name */
        public final int m710getBOX_LONGz4oZPQ() {
            return CppType.BOX_LONG;
        }

        /* JADX INFO: renamed from: getBOX_FLOAT-z4oZP-Q, reason: not valid java name */
        public final int m708getBOX_FLOATz4oZPQ() {
            return CppType.BOX_FLOAT;
        }

        /* JADX INFO: renamed from: getBOX_DOUBLE-z4oZP-Q, reason: not valid java name */
        public final int m707getBOX_DOUBLEz4oZPQ() {
            return CppType.BOX_DOUBLE;
        }

        /* JADX INFO: renamed from: getSHARED_OBJECT-z4oZP-Q, reason: not valid java name */
        public final int m725getSHARED_OBJECTz4oZPQ() {
            return CppType.SHARED_OBJECT;
        }
    }
}
