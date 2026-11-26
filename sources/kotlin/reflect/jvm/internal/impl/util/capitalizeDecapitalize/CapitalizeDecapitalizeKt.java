package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: capitalizeDecapitalize.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class CapitalizeDecapitalizeKt {
    public static final String decapitalizeSmartForCompiler(String $this$decapitalizeSmartForCompiler, boolean asciiOnly) {
        Object element$iv;
        int it;
        Intrinsics.checkNotNullParameter($this$decapitalizeSmartForCompiler, "<this>");
        if (($this$decapitalizeSmartForCompiler.length() == 0) || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 0, asciiOnly)) {
            return $this$decapitalizeSmartForCompiler;
        }
        if ($this$decapitalizeSmartForCompiler.length() == 1 || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 1, asciiOnly)) {
            if (asciiOnly) {
                return decapitalizeAsciiOnly($this$decapitalizeSmartForCompiler);
            }
            if (!($this$decapitalizeSmartForCompiler.length() > 0)) {
                return $this$decapitalizeSmartForCompiler;
            }
            char p0 = $this$decapitalizeSmartForCompiler.charAt(0);
            char lowerCase = Character.toLowerCase(p0);
            String strSubstring = $this$decapitalizeSmartForCompiler.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return lowerCase + strSubstring;
        }
        Iterable $this$firstOrNull$iv = StringsKt.getIndices($this$decapitalizeSmartForCompiler);
        Iterator<Integer> it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = ((Number) element$iv).intValue();
        } while (isUpperCaseCharAt($this$decapitalizeSmartForCompiler, it, asciiOnly));
        Integer num = (Integer) element$iv;
        if (num == null) {
            return toLowerCase($this$decapitalizeSmartForCompiler, asciiOnly);
        }
        int secondWordStart = num.intValue() - 1;
        StringBuilder sb = new StringBuilder();
        String strSubstring2 = $this$decapitalizeSmartForCompiler.substring(0, secondWordStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        StringBuilder sbAppend = sb.append(toLowerCase(strSubstring2, asciiOnly));
        String strSubstring3 = $this$decapitalizeSmartForCompiler.substring(secondWordStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return sbAppend.append(strSubstring3).toString();
    }

    private static final boolean isUpperCaseCharAt(String $this$isUpperCaseCharAt, int index, boolean asciiOnly) {
        char c = $this$isUpperCaseCharAt.charAt(index);
        if (asciiOnly) {
            return 'A' <= c && c < '[';
        }
        return Character.isUpperCase(c);
    }

    private static final String toLowerCase(String string, boolean asciiOnly) {
        if (asciiOnly) {
            return toLowerCaseAsciiOnly(string);
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final String capitalizeAsciiOnly(String $this$capitalizeAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$capitalizeAsciiOnly, "<this>");
        boolean z = false;
        if ($this$capitalizeAsciiOnly.length() == 0) {
            return $this$capitalizeAsciiOnly;
        }
        char c = $this$capitalizeAsciiOnly.charAt(0);
        if ('a' <= c && c < '{') {
            z = true;
        }
        if (z) {
            StringBuilder $this$capitalizeAsciiOnly_u24lambda_u244 = new StringBuilder($this$capitalizeAsciiOnly.length());
            $this$capitalizeAsciiOnly_u24lambda_u244.append(Character.toUpperCase(c));
            $this$capitalizeAsciiOnly_u24lambda_u244.append((CharSequence) $this$capitalizeAsciiOnly, 1, $this$capitalizeAsciiOnly.length());
            return $this$capitalizeAsciiOnly_u24lambda_u244.toString();
        }
        return $this$capitalizeAsciiOnly;
    }

    public static final String decapitalizeAsciiOnly(String $this$decapitalizeAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$decapitalizeAsciiOnly, "<this>");
        boolean z = false;
        if ($this$decapitalizeAsciiOnly.length() == 0) {
            return $this$decapitalizeAsciiOnly;
        }
        char c = $this$decapitalizeAsciiOnly.charAt(0);
        if ('A' <= c && c < '[') {
            z = true;
        }
        if (z) {
            char lowerCase = Character.toLowerCase(c);
            String strSubstring = $this$decapitalizeAsciiOnly.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return lowerCase + strSubstring;
        }
        return $this$decapitalizeAsciiOnly;
    }

    public static final String toLowerCaseAsciiOnly(String $this$toLowerCaseAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$toLowerCaseAsciiOnly, "<this>");
        StringBuilder builder = new StringBuilder($this$toLowerCaseAsciiOnly.length());
        int length = $this$toLowerCaseAsciiOnly.length();
        for (int i = 0; i < length; i++) {
            char c = $this$toLowerCaseAsciiOnly.charAt(i);
            builder.append('A' <= c && c < '[' ? Character.toLowerCase(c) : c);
        }
        String string = builder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
