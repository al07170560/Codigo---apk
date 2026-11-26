package io.github.expo.kolibri.binary;

import androidx.emoji2.text.flatbuffer.Utf8Old$$ExternalSyntheticThreadLocal0;
import com.facebook.react.uimanager.ViewProps;
import io.github.expo.kolibri.Kolibri;
import io.github.expo.kolibri.StringExtensionsKt;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: BinaryBuffer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087@\u0018\u0000 Ã\u00012\u00020\u0001:\u0002Ã\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0017J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b1\u0010/J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b3\u0010/J\u001f\u00104\u001a\u0002052\u0006\u0010\u0006\u001a\u00020-2\u0006\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020-2\u0006\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u001b¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\nJ\r\u0010A\u001a\u00020!¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020%¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020)¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020-¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020-¢\u0006\u0004\bN\u0010LJ\r\u0010O\u001a\u00020-¢\u0006\u0004\bP\u0010LJ\u0015\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020S¢\u0006\u0004\bT\u0010UJ\u0015\u0010V\u001a\u00020\u00002\u0006\u0010R\u001a\u00020W¢\u0006\u0004\bX\u0010YJ\u0015\u0010Z\u001a\u00020\u00002\u0006\u0010R\u001a\u00020[¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u00002\u0006\u0010R\u001a\u00020_¢\u0006\u0004\b`\u0010aJ\u0015\u0010b\u001a\u00020\u00002\u0006\u0010R\u001a\u00020c¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\u001b\u0010j\u001a\u00020\u00002\f\u0010R\u001a\b\u0012\u0004\u0012\u00020-0k¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020S¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020W¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020[¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020_¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020c¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020g¢\u0006\u0004\b~\u0010\u007fJ\u0017\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020S¢\u0006\u0005\b\u0081\u0001\u0010UJ\u0017\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020W¢\u0006\u0005\b\u0083\u0001\u0010YJ\u0017\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020[¢\u0006\u0005\b\u0085\u0001\u0010]J\u0017\u0010\u0086\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020_¢\u0006\u0005\b\u0087\u0001\u0010aJ\u0017\u0010\u0088\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0005\b\u0089\u0001\u0010iJ\u0019\u0010\u008a\u0001\u001a\u00020S2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\u00020W2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0019\u0010\u0091\u0001\u001a\u00020[2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0094\u0001\u001a\u00020_2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\u00020g2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\u0000¢\u0006\u0005\b\u009b\u0001\u0010\u0005J\u0017\u0010\u009c\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001b¢\u0006\u0005\b\u009d\u0001\u0010\u001dJ\u0017\u0010\u009e\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0005\b\u009f\u0001\u0010\u0017J\u0017\u0010 \u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020!¢\u0006\u0005\b¡\u0001\u0010#J\u0017\u0010¢\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020%¢\u0006\u0005\b£\u0001\u0010'J\u0017\u0010¤\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020)¢\u0006\u0005\b¥\u0001\u0010+J\u0017\u0010¦\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0005\b§\u0001\u0010/J\u0017\u0010¨\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0005\b©\u0001\u0010iJ\"\u0010ª\u0001\u001a\u00020\u00002\u0007\u0010\u008b\u0001\u001a\u00020\u00072\u0007\u0010«\u0001\u001a\u00020\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0011\u0010®\u0001\u001a\u00030¯\u0001¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0018\u0010²\u0001\u001a\u00020\u00002\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0005\b³\u0001\u0010\u0017J\u000f\u0010´\u0001\u001a\u00020\u0007¢\u0006\u0005\bµ\u0001\u0010\nJ\u0018\u0010¶\u0001\u001a\u00020\u00002\u0007\u0010·\u0001\u001a\u00020\u0007¢\u0006\u0005\b¸\u0001\u0010\u0017J\u000f\u0010¹\u0001\u001a\u00020\u0007¢\u0006\u0005\bº\u0001\u0010\nJ\u001e\u0010»\u0001\u001a\u00020\u001b2\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0012\u0010¿\u0001\u001a\u00020\u0007HÖ\u0001¢\u0006\u0005\bÀ\u0001\u0010\nJ\u0012\u0010Á\u0001\u001a\u00020-HÖ\u0001¢\u0006\u0005\bÂ\u0001\u0010LR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006Ä\u0001"}, d2 = {"Lio/github/expo/kolibri/binary/BinaryBuffer;", "", "buffer", "Ljava/nio/ByteBuffer;", "constructor-impl", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "value", "", ViewProps.POSITION, "getPosition-impl", "(Ljava/nio/ByteBuffer;)I", "setPosition-impl", "(Ljava/nio/ByteBuffer;I)V", "limit", "getLimit-impl", "setLimit-impl", "remaining", "getRemaining-impl", "duplicateView", "duplicateView-BdoBPnE", "putTag", "tag", "putTag-WPjWIpM", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "getTag", "getTag-impl", "putBoolean", "", "putBoolean-WPjWIpM", "(Ljava/nio/ByteBuffer;Z)Ljava/nio/ByteBuffer;", "putInt", "putInt-WPjWIpM", "putLong", "", "putLong-WPjWIpM", "(Ljava/nio/ByteBuffer;J)Ljava/nio/ByteBuffer;", "putFloat", "", "putFloat-WPjWIpM", "(Ljava/nio/ByteBuffer;F)Ljava/nio/ByteBuffer;", "putDouble", "", "putDouble-WPjWIpM", "(Ljava/nio/ByteBuffer;D)Ljava/nio/ByteBuffer;", "putString", "", "putString-WPjWIpM", "(Ljava/nio/ByteBuffer;Ljava/lang/String;)Ljava/nio/ByteBuffer;", "putAsciiString", "putAsciiString-WPjWIpM", "putUtf16String", "putUtf16String-WPjWIpM", "putUtf16", "", "size", "putUtf16-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/String;I)V", "tryPutAscii", "tryPutAscii-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I", "getBoolean", "getBoolean-impl", "(Ljava/nio/ByteBuffer;)Z", "getInt", "getInt-impl", "getLong", "getLong-impl", "(Ljava/nio/ByteBuffer;)J", "getFloat", "getFloat-impl", "(Ljava/nio/ByteBuffer;)F", "getDouble", "getDouble-impl", "(Ljava/nio/ByteBuffer;)D", "getString", "getString-impl", "(Ljava/nio/ByteBuffer;)Ljava/lang/String;", "getAsciiString", "getAsciiString-impl", "getUtf16String", "getUtf16String-impl", "putDoubleArray", "values", "", "putDoubleArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[D)Ljava/nio/ByteBuffer;", "putIntArray", "", "putIntArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[I)Ljava/nio/ByteBuffer;", "putLongArray", "", "putLongArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[J)Ljava/nio/ByteBuffer;", "putFloatArray", "", "putFloatArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[F)Ljava/nio/ByteBuffer;", "putBooleanArray", "", "putBooleanArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[Z)Ljava/nio/ByteBuffer;", "putByteArray", "", "putByteArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[B)Ljava/nio/ByteBuffer;", "putStringCollection", "", "putStringCollection-WPjWIpM", "(Ljava/nio/ByteBuffer;Ljava/util/Collection;)Ljava/nio/ByteBuffer;", "getDoubleArray", "getDoubleArray-impl", "(Ljava/nio/ByteBuffer;)[D", "getIntArray", "getIntArray-impl", "(Ljava/nio/ByteBuffer;)[I", "getLongArray", "getLongArray-impl", "(Ljava/nio/ByteBuffer;)[J", "getFloatArray", "getFloatArray-impl", "(Ljava/nio/ByteBuffer;)[F", "getBooleanArray", "getBooleanArray-impl", "(Ljava/nio/ByteBuffer;)[Z", "getByteArray", "getByteArray-impl", "(Ljava/nio/ByteBuffer;)[B", "putDoubles", "putDoubles-WPjWIpM", "putInts", "putInts-WPjWIpM", "putLongs", "putLongs-WPjWIpM", "putFloats", "putFloats-WPjWIpM", "putBytes", "putBytes-WPjWIpM", "getDoubles", "count", "getDoubles-impl", "(Ljava/nio/ByteBuffer;I)[D", "getInts", "getInts-impl", "(Ljava/nio/ByteBuffer;I)[I", "getLongs", "getLongs-impl", "(Ljava/nio/ByteBuffer;I)[J", "getFloats", "getFloats-impl", "(Ljava/nio/ByteBuffer;I)[F", "getBytes", "getBytes-impl", "(Ljava/nio/ByteBuffer;I)[B", "putTaggedNull", "putTaggedNull-BdoBPnE", "putTaggedBoolean", "putTaggedBoolean-WPjWIpM", "putTaggedInt", "putTaggedInt-WPjWIpM", "putTaggedLong", "putTaggedLong-WPjWIpM", "putTaggedFloat", "putTaggedFloat-WPjWIpM", "putTaggedDouble", "putTaggedDouble-WPjWIpM", "putTaggedString", "putTaggedString-WPjWIpM", "putTaggedByteArray", "putTaggedByteArray-WPjWIpM", "putListHeader", "elementTag", "putListHeader-cwiCPus", "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "getListHeader", "Lio/github/expo/kolibri/binary/ListHeader;", "getListHeader-impl", "(Ljava/nio/ByteBuffer;)Lio/github/expo/kolibri/binary/ListHeader;", "putMapHeader", "putMapHeader-WPjWIpM", "getMapSize", "getMapSize-impl", "putExternalSchemaHeader", "schemaId", "putExternalSchemaHeader-WPjWIpM", "getExternalSchemaId", "getExternalSchemaId-impl", "equals", "other", "equals-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "Companion", "runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class BinaryBuffer {
    private static final int FOUND_NON_ASCII = 1;
    private static final int NO_ROOM = 2;
    private static final int WROTE_ASCII = 0;
    private final ByteBuffer buffer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean LITTLE_ENDIAN = Intrinsics.areEqual(ByteOrder.nativeOrder(), ByteOrder.LITTLE_ENDIAN);
    private static final ThreadLocal<BinaryBuffer> threadBuffer = new Utf8Old$$ExternalSyntheticThreadLocal0(new Supplier() { // from class: io.github.expo.kolibri.binary.BinaryBuffer$Companion$threadBuffer$1
        @Override // java.util.function.Supplier
        public /* bridge */ /* synthetic */ Object get() {
            ByteBuffer byteBufferM577getOo0jTjA = m577getOo0jTjA();
            if (byteBufferM577getOo0jTjA != null) {
                return BinaryBuffer.m505boximpl(byteBufferM577getOo0jTjA);
            }
            return null;
        }

        /* JADX INFO: renamed from: get-Oo0jTjA, reason: not valid java name */
        public final ByteBuffer m577getOo0jTjA() {
            Kolibri.INSTANCE.load();
            ByteBuffer byteBufferOrder = BinaryBuffer.INSTANCE.nativeGetBuffer().order(ByteOrder.nativeOrder());
            Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "order(...)");
            return BinaryBuffer.m506constructorimpl(byteBufferOrder);
        }
    });

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BinaryBuffer m505boximpl(ByteBuffer byteBuffer) {
        return new BinaryBuffer(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static ByteBuffer m506constructorimpl(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m508equalsimpl(ByteBuffer byteBuffer, Object obj) {
        return (obj instanceof BinaryBuffer) && Intrinsics.areEqual(byteBuffer, ((BinaryBuffer) obj).getBuffer());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m509equalsimpl0(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        return Intrinsics.areEqual(byteBuffer, byteBuffer2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m536hashCodeimpl(ByteBuffer byteBuffer) {
        return byteBuffer.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final native ByteBuffer nativeGetBuffer();

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m572toStringimpl(ByteBuffer byteBuffer) {
        return "BinaryBuffer(buffer=" + byteBuffer + ")";
    }

    public boolean equals(Object obj) {
        return m508equalsimpl(this.buffer, obj);
    }

    public int hashCode() {
        return m536hashCodeimpl(this.buffer);
    }

    public String toString() {
        return m572toStringimpl(this.buffer);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ ByteBuffer getBuffer() {
        return this.buffer;
    }

    private /* synthetic */ BinaryBuffer(ByteBuffer buffer) {
        this.buffer = buffer;
    }

    /* JADX INFO: renamed from: getPosition-impl, reason: not valid java name */
    public static final int m531getPositionimpl(ByteBuffer arg0) {
        return arg0.position();
    }

    /* JADX INFO: renamed from: setPosition-impl, reason: not valid java name */
    public static final void m571setPositionimpl(ByteBuffer arg0, int value) {
    }

    /* JADX INFO: renamed from: getLimit-impl, reason: not valid java name */
    public static final int m525getLimitimpl(ByteBuffer arg0) {
        return arg0.limit();
    }

    /* JADX INFO: renamed from: setLimit-impl, reason: not valid java name */
    public static final void m570setLimitimpl(ByteBuffer arg0, int value) {
    }

    /* JADX INFO: renamed from: getRemaining-impl, reason: not valid java name */
    public static final int m532getRemainingimpl(ByteBuffer arg0) {
        return arg0.remaining();
    }

    /* JADX INFO: renamed from: duplicateView-BdoBPnE, reason: not valid java name */
    public static final ByteBuffer m507duplicateViewBdoBPnE(ByteBuffer arg0) {
        ByteBuffer copy = arg0.duplicate().order(ByteOrder.nativeOrder());
        Intrinsics.checkNotNull(copy);
        return m506constructorimpl(copy);
    }

    /* JADX INFO: renamed from: putTag-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m559putTagWPjWIpM(ByteBuffer arg0, int tag) {
        arg0.put((byte) tag);
        return arg0;
    }

    /* JADX INFO: renamed from: getTag-impl, reason: not valid java name */
    public static final int m534getTagimpl(ByteBuffer arg0) {
        return arg0.get() & UByte.MAX_VALUE;
    }

    /* JADX INFO: renamed from: putBoolean-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m538putBooleanWPjWIpM(ByteBuffer byteBuffer, boolean z) {
        byteBuffer.put(z ? (byte) 1 : (byte) 0);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: putInt-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m549putIntWPjWIpM(ByteBuffer arg0, int value) {
        arg0.putInt(value);
        return arg0;
    }

    /* JADX INFO: renamed from: putLong-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m553putLongWPjWIpM(ByteBuffer arg0, long value) {
        arg0.putLong(value);
        return arg0;
    }

    /* JADX INFO: renamed from: putFloat-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m546putFloatWPjWIpM(ByteBuffer arg0, float value) {
        arg0.putFloat(value);
        return arg0;
    }

    /* JADX INFO: renamed from: putDouble-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m542putDoubleWPjWIpM(ByteBuffer arg0, double value) {
        arg0.putDouble(value);
        return arg0;
    }

    /* JADX INFO: renamed from: putString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m557putStringWPjWIpM(ByteBuffer arg0, String value) {
        boolean isAscii;
        Intrinsics.checkNotNullParameter(value, "value");
        int size = value.length();
        boolean useScratch = size <= 4096;
        if (!useScratch) {
            isAscii = StringExtensionsKt.isAscii(value);
        } else {
            switch (m573tryPutAsciiimpl(arg0, value, size)) {
                case 0:
                    return arg0;
                case 1:
                    isAscii = false;
                    break;
                default:
                    isAscii = StringExtensionsKt.isAscii(value);
                    break;
            }
        }
        if (isAscii) {
            arg0.putInt(size);
            if (useScratch) {
                byte[] bytes = StringScratchKt.getStringScratch().get().bytes(size);
                value.getBytes(0, value.length(), bytes, 0);
                arg0.put(bytes, 0, size);
            } else {
                byte[] bytes2 = value.getBytes(Charsets.ISO_8859_1);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                arg0.put(bytes2);
            }
        } else {
            m568putUtf16impl(arg0, value, size);
            Unit unit = Unit.INSTANCE;
        }
        return arg0;
    }

    /* JADX INFO: renamed from: putAsciiString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m537putAsciiStringWPjWIpM(ByteBuffer arg0, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        switch (m573tryPutAsciiimpl(arg0, value, value.length())) {
            case 0:
                return arg0;
            case 1:
                throw new IllegalArgumentException("Not an ASCII string");
            default:
                throw new BufferOverflowException();
        }
    }

    /* JADX INFO: renamed from: putUtf16String-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m569putUtf16StringWPjWIpM(ByteBuffer arg0, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        m568putUtf16impl(arg0, value, value.length());
        return arg0;
    }

    /* JADX INFO: renamed from: putUtf16-impl, reason: not valid java name */
    private static final void m568putUtf16impl(ByteBuffer arg0, String value, int size) {
        arg0.putInt(-size);
        if (size <= 4096) {
            char[] chars = StringScratchKt.getStringScratch().get().chars(size);
            value.getChars(0, size, chars, 0);
            arg0.asCharBuffer().put(chars, 0, size);
        } else {
            arg0.asCharBuffer().put(value);
        }
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (size * 2));
    }

    /* JADX INFO: renamed from: tryPutAscii-impl, reason: not valid java name */
    private static final int m573tryPutAsciiimpl(ByteBuffer arg0, String value, int size) {
        int i;
        int start = arg0.position();
        if (size > (arg0.limit() - start) - 4) {
            return 2;
        }
        int index = start + 4;
        int i2 = 0;
        int i3 = 128;
        if (LITTLE_ENDIAN) {
            while (i2 + 8 <= size) {
                int c0 = value.charAt(i2);
                int c1 = value.charAt(i2 + 1);
                int c2 = value.charAt(i2 + 2);
                int c3 = value.charAt(i2 + 3);
                int c4 = value.charAt(i2 + 4);
                int c5 = value.charAt(i2 + 5);
                int c6 = value.charAt(i2 + 6);
                int c7 = value.charAt(i2 + 7);
                if ((c0 | c1 | c2 | c3 | c4 | c5 | c6 | c7) >= i3) {
                    return 1;
                }
                arg0.putLong(index, (((long) c1) << 8) | ((long) c0) | (((long) c2) << 16) | (((long) c3) << 24) | (((long) c4) << 32) | (((long) c5) << 40) | (((long) c6) << 48) | (((long) c7) << 56));
                i2 += 8;
                index += 8;
                i3 = 128;
            }
            i = 1;
        } else {
            i = 1;
        }
        while (i2 < size) {
            int c = value.charAt(i2);
            if (c >= 128) {
                return i;
            }
            arg0.put(index, (byte) c);
            i2++;
            index++;
        }
        arg0.putInt(start, size);
        return 0;
    }

    /* JADX INFO: renamed from: getBoolean-impl, reason: not valid java name */
    public static final boolean m511getBooleanimpl(ByteBuffer arg0) {
        return arg0.get() != 0;
    }

    /* JADX INFO: renamed from: getInt-impl, reason: not valid java name */
    public static final int m522getIntimpl(ByteBuffer arg0) {
        return arg0.getInt();
    }

    /* JADX INFO: renamed from: getLong-impl, reason: not valid java name */
    public static final long m527getLongimpl(ByteBuffer arg0) {
        return arg0.getLong();
    }

    /* JADX INFO: renamed from: getFloat-impl, reason: not valid java name */
    public static final float m519getFloatimpl(ByteBuffer arg0) {
        return arg0.getFloat();
    }

    /* JADX INFO: renamed from: getDouble-impl, reason: not valid java name */
    public static final double m515getDoubleimpl(ByteBuffer arg0) {
        return arg0.getDouble();
    }

    /* JADX INFO: renamed from: getString-impl, reason: not valid java name */
    public static final String m533getStringimpl(ByteBuffer arg0) {
        String value;
        int prefix = arg0.getInt();
        boolean isAscii = prefix >= 0;
        if (isAscii) {
            if (prefix <= 4096) {
                byte[] bytes = StringScratchKt.getStringScratch().get().bytes(prefix);
                arg0.get(bytes, 0, prefix);
                return new String(bytes, 0, prefix, Charsets.ISO_8859_1);
            }
            byte[] bytes2 = new byte[prefix];
            arg0.get(bytes2);
            return new String(bytes2, Charsets.ISO_8859_1);
        }
        int size = -prefix;
        if (size <= 4096) {
            char[] chars = StringScratchKt.getStringScratch().get().chars(size);
            arg0.asCharBuffer().get(chars, 0, size);
            value = new String(chars, 0, size);
        } else {
            char[] chars2 = new char[size];
            arg0.asCharBuffer().get(chars2);
            value = new String(chars2);
        }
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (size * 2));
        return value;
    }

    /* JADX INFO: renamed from: getAsciiString-impl, reason: not valid java name */
    public static final String m510getAsciiStringimpl(ByteBuffer arg0) {
        if (arg0.getInt(arg0.position()) >= 0) {
            return m533getStringimpl(arg0);
        }
        throw new IllegalStateException("Expected an ASCII string, found a UTF-16 one".toString());
    }

    /* JADX INFO: renamed from: getUtf16String-impl, reason: not valid java name */
    public static final String m535getUtf16Stringimpl(ByteBuffer arg0) {
        if (arg0.getInt(arg0.position()) <= 0) {
            return m533getStringimpl(arg0);
        }
        throw new IllegalStateException("Expected a UTF-16 string, found an ASCII one".toString());
    }

    /* JADX INFO: renamed from: putDoubleArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m543putDoubleArrayWPjWIpM(ByteBuffer arg0, double[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.putInt(values.length);
        m544putDoublesWPjWIpM(arg0, values);
        return arg0;
    }

    /* JADX INFO: renamed from: putIntArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m550putIntArrayWPjWIpM(ByteBuffer arg0, int[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.putInt(values.length);
        m551putIntsWPjWIpM(arg0, values);
        return arg0;
    }

    /* JADX INFO: renamed from: putLongArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m554putLongArrayWPjWIpM(ByteBuffer arg0, long[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.putInt(values.length);
        m555putLongsWPjWIpM(arg0, values);
        return arg0;
    }

    /* JADX INFO: renamed from: putFloatArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m547putFloatArrayWPjWIpM(ByteBuffer arg0, float[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.putInt(values.length);
        m548putFloatsWPjWIpM(arg0, values);
        return arg0;
    }

    /* JADX INFO: renamed from: putBooleanArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m539putBooleanArrayWPjWIpM(ByteBuffer arg0, boolean[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.putInt(values.length);
        for (boolean value : values) {
            m538putBooleanWPjWIpM(arg0, value);
        }
        return arg0;
    }

    /* JADX INFO: renamed from: putByteArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m540putByteArrayWPjWIpM(ByteBuffer arg0, byte[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.putInt(values.length);
        arg0.put(values);
        return arg0;
    }

    /* JADX INFO: renamed from: putStringCollection-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m558putStringCollectionWPjWIpM(ByteBuffer arg0, Collection<String> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.putInt(values.size());
        for (String value : values) {
            m557putStringWPjWIpM(arg0, value);
        }
        return arg0;
    }

    /* JADX INFO: renamed from: getDoubleArray-impl, reason: not valid java name */
    public static final double[] m516getDoubleArrayimpl(ByteBuffer arg0) {
        return m517getDoublesimpl(arg0, m522getIntimpl(arg0));
    }

    /* JADX INFO: renamed from: getIntArray-impl, reason: not valid java name */
    public static final int[] m523getIntArrayimpl(ByteBuffer arg0) {
        return m524getIntsimpl(arg0, m522getIntimpl(arg0));
    }

    /* JADX INFO: renamed from: getLongArray-impl, reason: not valid java name */
    public static final long[] m528getLongArrayimpl(ByteBuffer arg0) {
        return m529getLongsimpl(arg0, m522getIntimpl(arg0));
    }

    /* JADX INFO: renamed from: getFloatArray-impl, reason: not valid java name */
    public static final float[] m520getFloatArrayimpl(ByteBuffer arg0) {
        return m521getFloatsimpl(arg0, m522getIntimpl(arg0));
    }

    /* JADX INFO: renamed from: getBooleanArray-impl, reason: not valid java name */
    public static final boolean[] m512getBooleanArrayimpl(ByteBuffer arg0) {
        int iM522getIntimpl = m522getIntimpl(arg0);
        boolean[] zArr = new boolean[iM522getIntimpl];
        for (int i = 0; i < iM522getIntimpl; i++) {
            zArr[i] = m511getBooleanimpl(arg0);
        }
        return zArr;
    }

    /* JADX INFO: renamed from: getByteArray-impl, reason: not valid java name */
    public static final byte[] m513getByteArrayimpl(ByteBuffer arg0) {
        return m514getBytesimpl(arg0, m522getIntimpl(arg0));
    }

    /* JADX INFO: renamed from: putDoubles-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m544putDoublesWPjWIpM(ByteBuffer arg0, double[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.asDoubleBuffer().put(values);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (values.length * 8));
        return arg0;
    }

    /* JADX INFO: renamed from: putInts-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m551putIntsWPjWIpM(ByteBuffer arg0, int[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.asIntBuffer().put(values);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (values.length * 4));
        return arg0;
    }

    /* JADX INFO: renamed from: putLongs-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m555putLongsWPjWIpM(ByteBuffer arg0, long[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.asLongBuffer().put(values);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (values.length * 8));
        return arg0;
    }

    /* JADX INFO: renamed from: putFloats-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m548putFloatsWPjWIpM(ByteBuffer arg0, float[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.asFloatBuffer().put(values);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (values.length * 4));
        return arg0;
    }

    /* JADX INFO: renamed from: putBytes-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m541putBytesWPjWIpM(ByteBuffer arg0, byte[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        arg0.put(values);
        return arg0;
    }

    /* JADX INFO: renamed from: getDoubles-impl, reason: not valid java name */
    public static final double[] m517getDoublesimpl(ByteBuffer arg0, int count) {
        double[] it = new double[count];
        arg0.asDoubleBuffer().get(it);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (count * 8));
        return it;
    }

    /* JADX INFO: renamed from: getInts-impl, reason: not valid java name */
    public static final int[] m524getIntsimpl(ByteBuffer arg0, int count) {
        int[] it = new int[count];
        arg0.asIntBuffer().get(it);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (count * 4));
        return it;
    }

    /* JADX INFO: renamed from: getLongs-impl, reason: not valid java name */
    public static final long[] m529getLongsimpl(ByteBuffer arg0, int count) {
        long[] it = new long[count];
        arg0.asLongBuffer().get(it);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (count * 8));
        return it;
    }

    /* JADX INFO: renamed from: getFloats-impl, reason: not valid java name */
    public static final float[] m521getFloatsimpl(ByteBuffer arg0, int count) {
        float[] it = new float[count];
        arg0.asFloatBuffer().get(it);
        m571setPositionimpl(arg0, m531getPositionimpl(arg0) + (count * 4));
        return it;
    }

    /* JADX INFO: renamed from: getBytes-impl, reason: not valid java name */
    public static final byte[] m514getBytesimpl(ByteBuffer arg0, int count) {
        byte[] it = new byte[count];
        arg0.get(it);
        return it;
    }

    /* JADX INFO: renamed from: putTaggedNull-BdoBPnE, reason: not valid java name */
    public static final ByteBuffer m566putTaggedNullBdoBPnE(ByteBuffer arg0) {
        m559putTagWPjWIpM(arg0, 8);
        return arg0;
    }

    /* JADX INFO: renamed from: putTaggedBoolean-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m560putTaggedBooleanWPjWIpM(ByteBuffer arg0, boolean value) {
        m559putTagWPjWIpM(arg0, 0);
        m538putBooleanWPjWIpM(arg0, value);
        return arg0;
    }

    /* JADX INFO: renamed from: putTaggedInt-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m564putTaggedIntWPjWIpM(ByteBuffer arg0, int value) {
        m559putTagWPjWIpM(arg0, 2);
        m549putIntWPjWIpM(arg0, value);
        return arg0;
    }

    /* JADX INFO: renamed from: putTaggedLong-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m565putTaggedLongWPjWIpM(ByteBuffer arg0, long value) {
        m559putTagWPjWIpM(arg0, 3);
        m553putLongWPjWIpM(arg0, value);
        return arg0;
    }

    /* JADX INFO: renamed from: putTaggedFloat-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m563putTaggedFloatWPjWIpM(ByteBuffer arg0, float value) {
        m559putTagWPjWIpM(arg0, 4);
        m546putFloatWPjWIpM(arg0, value);
        return arg0;
    }

    /* JADX INFO: renamed from: putTaggedDouble-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m562putTaggedDoubleWPjWIpM(ByteBuffer arg0, double value) {
        m559putTagWPjWIpM(arg0, 5);
        m542putDoubleWPjWIpM(arg0, value);
        return arg0;
    }

    /* JADX INFO: renamed from: putTaggedString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m567putTaggedStringWPjWIpM(ByteBuffer arg0, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        m559putTagWPjWIpM(arg0, 1);
        m557putStringWPjWIpM(arg0, value);
        return arg0;
    }

    /* JADX INFO: renamed from: putTaggedByteArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m561putTaggedByteArrayWPjWIpM(ByteBuffer arg0, byte[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        m559putTagWPjWIpM(arg0, 9);
        m540putByteArrayWPjWIpM(arg0, values);
        return arg0;
    }

    /* JADX INFO: renamed from: putListHeader-cwiCPus, reason: not valid java name */
    public static final ByteBuffer m552putListHeadercwiCPus(ByteBuffer arg0, int count, int elementTag) {
        m559putTagWPjWIpM(arg0, 6);
        m549putIntWPjWIpM(arg0, count);
        m559putTagWPjWIpM(arg0, elementTag);
        return arg0;
    }

    /* JADX INFO: renamed from: getListHeader-impl, reason: not valid java name */
    public static final ListHeader m526getListHeaderimpl(ByteBuffer arg0) {
        return new ListHeader(m522getIntimpl(arg0), m534getTagimpl(arg0));
    }

    /* JADX INFO: renamed from: putMapHeader-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m556putMapHeaderWPjWIpM(ByteBuffer arg0, int count) {
        m559putTagWPjWIpM(arg0, 7);
        m549putIntWPjWIpM(arg0, count);
        return arg0;
    }

    /* JADX INFO: renamed from: getMapSize-impl, reason: not valid java name */
    public static final int m530getMapSizeimpl(ByteBuffer arg0) {
        return m522getIntimpl(arg0);
    }

    /* JADX INFO: renamed from: putExternalSchemaHeader-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m545putExternalSchemaHeaderWPjWIpM(ByteBuffer arg0, int schemaId) {
        m559putTagWPjWIpM(arg0, 10);
        m549putIntWPjWIpM(arg0, schemaId);
        return arg0;
    }

    /* JADX INFO: renamed from: getExternalSchemaId-impl, reason: not valid java name */
    public static final int m518getExternalSchemaIdimpl(ByteBuffer arg0) {
        return m522getIntimpl(arg0);
    }

    /* JADX INFO: compiled from: BinaryBuffer.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0015\u001a\u00020\u0016H\u0083 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R2\u0010\u0012\u001a&\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u000b0\u000b \u0014*\u0012\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;", "", "<init>", "()V", "LITTLE_ENDIAN", "", "WROTE_ASCII", "", "FOUND_NON_ASCII", "NO_ROOM", "shared", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "shared-BdoBPnE", "()Ljava/nio/ByteBuffer;", "allocate", "capacity", "allocate-WPjWIpM", "(I)Ljava/nio/ByteBuffer;", "threadBuffer", "Ljava/lang/ThreadLocal;", "kotlin.jvm.PlatformType", "nativeGetBuffer", "Ljava/nio/ByteBuffer;", "runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: shared-BdoBPnE, reason: not valid java name */
        public final ByteBuffer m576sharedBdoBPnE() {
            Object obj = BinaryBuffer.threadBuffer.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return ((BinaryBuffer) obj).getBuffer();
        }

        /* JADX INFO: renamed from: allocate-WPjWIpM, reason: not valid java name */
        public final ByteBuffer m575allocateWPjWIpM(int capacity) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(capacity).order(ByteOrder.nativeOrder());
            Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "order(...)");
            return BinaryBuffer.m506constructorimpl(byteBufferOrder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final ByteBuffer nativeGetBuffer() {
            return BinaryBuffer.nativeGetBuffer();
        }
    }
}
