package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: utfEncoding.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class UtfEncodingKt {
    public static final byte[] stringsToBytes(String[] strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        int resultLength = 0;
        for (String it : strings) {
            resultLength += it.length();
        }
        byte[] result = new byte[resultLength];
        int i = 0;
        for (String s : strings) {
            int si = 0;
            int length = s.length();
            while (si < length) {
                result[i] = (byte) s.charAt(si);
                si++;
                i++;
            }
        }
        if (i == result.length) {
            return result;
        }
        throw new AssertionError("Should have reached the end");
    }
}
