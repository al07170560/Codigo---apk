package com.facebook.react.views.text;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextTransform.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\u0004"}, d2 = {"applyTextTransform", "", "textTransform", "Lcom/facebook/react/views/text/TextTransform;", "ReactAndroid"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TextTransformKt {

    /* JADX INFO: compiled from: TextTransform.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextTransform.values().length];
            try {
                iArr[TextTransform.UPPERCASE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TextTransform.LOWERCASE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TextTransform.CAPITALIZE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String applyTextTransform(String $this$applyTextTransform, TextTransform textTransform) {
        Intrinsics.checkNotNullParameter($this$applyTextTransform, "<this>");
        switch (textTransform == null ? -1 : WhenMappings.$EnumSwitchMapping$0[textTransform.ordinal()]) {
            case 1:
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = $this$applyTextTransform.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            case 2:
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase = $this$applyTextTransform.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            case 3:
                BreakIterator wordIterator = BreakIterator.getWordInstance();
                wordIterator.setText($this$applyTextTransform);
                StringBuilder res = new StringBuilder($this$applyTextTransform.length());
                int start = wordIterator.first();
                for (int end = wordIterator.next(); end != -1; end = wordIterator.next()) {
                    String strSubstring = $this$applyTextTransform.substring(start, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (strSubstring.length() > 0) {
                        char it = strSubstring.charAt(0);
                        char upperCase2 = Character.toUpperCase(it);
                        String strSubstring2 = strSubstring.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        strSubstring = upperCase2 + strSubstring2;
                    }
                    res.append(strSubstring);
                    start = end;
                }
                String string = res.toString();
                Intrinsics.checkNotNull(string);
                return string;
            default:
                return $this$applyTextTransform;
        }
    }
}
