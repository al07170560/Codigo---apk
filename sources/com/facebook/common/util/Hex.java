package com.facebook.common.util;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Hex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0007J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/common/util/Hex;", "", "<init>", "()V", "HEX_DIGITS", "", "FIRST_CHAR", "SECOND_CHAR", "DIGITS", "", "byte2Hex", "", "value", "", "encodeHex", "array", "zeroTerminated", "", "decodeHex", "hexString", "hexStringToByteArray", "s", "fbcore_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Hex {
    private static final byte[] DIGITS;
    public static final Hex INSTANCE = new Hex();
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final char[] FIRST_CHAR = new char[256];
    private static final char[] SECOND_CHAR = new char[256];

    private Hex() {
    }

    static {
        for (int i = 0; i < 256; i++) {
            FIRST_CHAR[i] = HEX_DIGITS[(i >> 4) & 15];
            SECOND_CHAR[i] = HEX_DIGITS[i & 15];
        }
        DIGITS = new byte[103];
        Hex hex = INSTANCE;
        for (int i2 = 0; i2 <= 70; i2++) {
            DIGITS[i2] = -1;
        }
        for (int i3 = 0; i3 < 10; i3++) {
            DIGITS[i3 + 48] = (byte) i3;
        }
        for (int i4 = 0; i4 < 6; i4++) {
            DIGITS[i4 + 65] = (byte) (i4 + 10);
            DIGITS[i4 + 97] = (byte) (i4 + 10);
        }
    }

    @JvmStatic
    public static final String byte2Hex(int value) {
        if (!(value <= 255 && value >= 0)) {
            throw new IllegalArgumentException("The int converting to hex should be in range 0~255".toString());
        }
        return new StringBuilder().append(FIRST_CHAR[value]).append(SECOND_CHAR[value]).toString();
    }

    @JvmStatic
    public static final String encodeHex(byte[] array, boolean zeroTerminated) {
        Intrinsics.checkNotNullParameter(array, "array");
        char[] cArray = new char[array.length * 2];
        int j = 0;
        for (int i : array) {
            int index = i & 255;
            if (index == 0 && zeroTerminated) {
                break;
            }
            int j2 = j + 1;
            cArray[j] = FIRST_CHAR[index];
            j = j2 + 1;
            cArray[j2] = SECOND_CHAR[index];
        }
        return new String(cArray, 0, j);
    }

    @JvmStatic
    public static final byte[] decodeHex(String hexString) {
        Intrinsics.checkNotNullParameter(hexString, "hexString");
        int length = hexString.length();
        if (!((length & 1) == 0)) {
            throw new IllegalArgumentException("Odd number of characters.".toString());
        }
        boolean badHex = false;
        byte[] out = new byte[length >> 1];
        int i = 0;
        int j = 0;
        while (j < length) {
            int j2 = j + 1;
            int c1 = hexString.charAt(j);
            if (c1 > 102) {
                badHex = true;
                break;
            }
            byte d1 = DIGITS[c1];
            if (d1 == -1) {
                badHex = true;
                break;
            }
            int j3 = j2 + 1;
            int c2 = hexString.charAt(j2);
            if (c2 > 102) {
                badHex = true;
                break;
            }
            byte d2 = DIGITS[c2];
            if (d2 == -1) {
                badHex = true;
                break;
            }
            out[i] = (byte) ((d1 << 4) | d2);
            i++;
            j = j3;
        }
        if (badHex) {
            throw new IllegalArgumentException(("Invalid hexadecimal digit: " + hexString).toString());
        }
        return out;
    }

    @JvmStatic
    public static final byte[] hexStringToByteArray(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String noSpaceString = new Regex(" ").replace(s, "");
        byte[] data = decodeHex(noSpaceString);
        return data;
    }
}
