package com.facebook.hermes.intl;

/* JADX INFO: loaded from: classes.dex */
public class IntlTextUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public static boolean isASCIILetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    public static boolean isASCIIDigit(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean isASCIILetterOrDigit(char c) {
        return isASCIILetter(c) || isASCIIDigit(c);
    }

    public static boolean isAlphaNum(CharSequence name, int start, int end, int min, int max) {
        int length;
        if (start < 0 || end < 0 || start > name.length() || end > name.length()) {
            throw new AssertionError();
        }
        if (end >= name.length() || (length = (end - start) + 1) < min || length > max) {
            return false;
        }
        for (int idx = start; idx <= end; idx++) {
            char c = name.charAt(idx);
            if (!isASCIILetterOrDigit(c)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAlpha(CharSequence name, int start, int end, int min, int max) {
        int length;
        if (start < 0 || end < 0 || start > name.length() || end > name.length()) {
            throw new AssertionError();
        }
        if (end >= name.length() || (length = (end - start) + 1) < min || length > max) {
            return false;
        }
        for (int idx = start; idx <= end; idx++) {
            char c = name.charAt(idx);
            if (!isASCIILetter(c)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isDigit(CharSequence name, int start, int end, int min, int max) {
        int length;
        if (start < 0 || end < 0 || start > name.length() || end > name.length()) {
            throw new AssertionError();
        }
        if (end >= name.length() || (length = (end - start) + 1) < min || length > max) {
            return false;
        }
        for (int idx = start; idx <= end; idx++) {
            char c = name.charAt(idx);
            if (!isASCIIDigit(c)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isDigitAlphanum3(CharSequence token, int start, int end) {
        return (end - start) + 1 == 4 && isASCIILetter(token.charAt(start)) && isAlphaNum(token, start + 1, end, 3, 3);
    }

    public static boolean isUnicodeLanguageSubtag(CharSequence token, int start, int end) {
        if (isAlpha(token, start, end, 2, 3) || isAlpha(token, start, end, 5, 8)) {
            return true;
        }
        return (end - start) + 1 == 4 && token.charAt(start) == 'r' && token.charAt(start + 1) == 'o' && token.charAt(start + 2) == 'o' && token.charAt(start + 3) == 't';
    }

    public static boolean isExtensionSingleton(CharSequence token, int start, int end) {
        return isAlphaNum(token, start, end, 1, 1);
    }

    public static boolean isUnicodeScriptSubtag(CharSequence token, int start, int end) {
        return isAlpha(token, start, end, 4, 4);
    }

    public static boolean isUnicodeRegionSubtag(CharSequence token, int start, int end) {
        return isAlpha(token, start, end, 2, 2) || isDigit(token, start, end, 3, 3);
    }

    public static boolean isUnicodeVariantSubtag(CharSequence token, int start, int end) {
        return isAlphaNum(token, start, end, 5, 8) || isDigitAlphanum3(token, start, end);
    }

    public static boolean isUnicodeExtensionAttribute(CharSequence token, int start, int end) {
        return isAlphaNum(token, start, end, 3, 8);
    }

    public static boolean isUnicodeExtensionKey(CharSequence token, int start, int end) {
        return end == start + 1 && isASCIILetterOrDigit(token.charAt(start)) && isASCIILetter(token.charAt(end));
    }

    public static boolean isUnicodeExtensionKeyTypeItem(CharSequence token, int start, int end) {
        return isAlphaNum(token, start, end, 3, 8);
    }

    public static boolean isTranformedExtensionTKey(CharSequence token, int start, int end) {
        return end == start + 1 && isASCIILetter(token.charAt(start)) && isASCIIDigit(token.charAt(end));
    }

    public static boolean isTranformedExtensionTValueItem(CharSequence token, int start, int end) {
        return isAlphaNum(token, start, end, 3, 8);
    }

    public static boolean isPrivateUseExtension(CharSequence token, int start, int end) {
        return isAlphaNum(token, start, end, 1, 8);
    }

    public static boolean isOtherExtension(CharSequence token, int start, int end) {
        return isAlphaNum(token, start, end, 2, 8);
    }
}
