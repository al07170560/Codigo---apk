package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class RenderingUtilsKt {
    public static final String render(Name $this$render) {
        Intrinsics.checkNotNullParameter($this$render, "<this>");
        if (!shouldBeEscaped($this$render)) {
            String strAsString = $this$render.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            return strAsString;
        }
        StringBuilder sb = new StringBuilder();
        String strAsString2 = $this$render.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
        return sb.append('`' + strAsString2).append('`').toString();
    }

    private static final boolean shouldBeEscaped(Name $this$shouldBeEscaped) {
        boolean z;
        String string = $this$shouldBeEscaped.asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        if (KeywordStringsGenerated.KEYWORDS.contains(string)) {
            return true;
        }
        String $this$any$iv = string;
        int i = 0;
        while (true) {
            if (i < $this$any$iv.length()) {
                char element$iv = $this$any$iv.charAt(i);
                char it = (Character.isLetterOrDigit(element$iv) || element$iv == '_') ? (char) 0 : (char) 1;
                if (it != 0) {
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            return true;
        }
        return (string.length() == 0) || !Character.isJavaIdentifierStart(string.codePointAt(0));
    }

    public static final String render(FqNameUnsafe $this$render) {
        Intrinsics.checkNotNullParameter($this$render, "<this>");
        return renderFqName($this$render.pathSegments());
    }

    public static final String renderFqName(List<Name> pathSegments) {
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        StringBuilder $this$renderFqName_u24lambda_u241 = new StringBuilder();
        for (Name element : pathSegments) {
            if ($this$renderFqName_u24lambda_u241.length() > 0) {
                $this$renderFqName_u24lambda_u241.append(".");
            }
            $this$renderFqName_u24lambda_u241.append(render(element));
        }
        return $this$renderFqName_u24lambda_u241.toString();
    }

    public static final String replacePrefixesInTypeRepresentations(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(lowerPrefix, "lowerPrefix");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(upperPrefix, "upperPrefix");
        Intrinsics.checkNotNullParameter(foldedPrefix, "foldedPrefix");
        if (StringsKt.startsWith$default(lowerRendered, lowerPrefix, false, 2, (Object) null) && StringsKt.startsWith$default(upperRendered, upperPrefix, false, 2, (Object) null)) {
            String lowerWithoutPrefix = lowerRendered.substring(lowerPrefix.length());
            Intrinsics.checkNotNullExpressionValue(lowerWithoutPrefix, "substring(...)");
            String upperWithoutPrefix = upperRendered.substring(upperPrefix.length());
            Intrinsics.checkNotNullExpressionValue(upperWithoutPrefix, "substring(...)");
            String flexibleCollectionName = foldedPrefix + lowerWithoutPrefix;
            if (Intrinsics.areEqual(lowerWithoutPrefix, upperWithoutPrefix)) {
                return flexibleCollectionName;
            }
            if (typeStringsDifferOnlyInNullability(lowerWithoutPrefix, upperWithoutPrefix)) {
                return flexibleCollectionName + '!';
            }
        }
        return null;
    }

    public static final boolean typeStringsDifferOnlyInNullability(String lower, String upper) {
        Intrinsics.checkNotNullParameter(lower, "lower");
        Intrinsics.checkNotNullParameter(upper, "upper");
        return Intrinsics.areEqual(lower, StringsKt.replace$default(upper, "?", "", false, 4, (Object) null)) || (StringsKt.endsWith$default(upper, "?", false, 2, (Object) null) && Intrinsics.areEqual(new StringBuilder().append(lower).append('?').toString(), upper)) || Intrinsics.areEqual(new StringBuilder().append('(').append(lower).append(")?").toString(), upper);
    }
}
