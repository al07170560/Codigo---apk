package org.apache.commons.codec.binary;

/* JADX INFO: loaded from: classes21.dex */
public class CharSequenceUtils {
    static boolean regionMatches(CharSequence cs, boolean ignoreCase, int thisStart, CharSequence substring, int start, int length) {
        if ((cs instanceof String) && (substring instanceof String)) {
            return ((String) cs).regionMatches(ignoreCase, thisStart, (String) substring, start, length);
        }
        int index1 = thisStart;
        int index2 = start;
        int index3 = length;
        while (true) {
            int tmpLen = index3 - 1;
            if (index3 > 0) {
                int index4 = index1 + 1;
                char c1 = cs.charAt(index1);
                int index5 = index2 + 1;
                char c2 = substring.charAt(index2);
                if (c1 != c2) {
                    if (!ignoreCase) {
                        return false;
                    }
                    if (Character.toUpperCase(c1) != Character.toUpperCase(c2) && Character.toLowerCase(c1) != Character.toLowerCase(c2)) {
                        return false;
                    }
                }
                index1 = index4;
                index3 = tmpLen;
                index2 = index5;
            } else {
                return true;
            }
        }
    }
}
