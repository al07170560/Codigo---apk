package kotlin.reflect.jvm.internal.impl.name;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: FqNameUnsafe.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class FqNameUnsafe {
    public static final Companion Companion = new Companion(null);
    private static final Name ROOT_NAME;
    private static final Pattern SPLIT_BY_DOTS;
    private final String fqName;
    private transient FqNameUnsafe parent;
    private transient FqName safe;
    private transient Name shortName;

    public /* synthetic */ FqNameUnsafe(String str, FqNameUnsafe fqNameUnsafe, Name name, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fqNameUnsafe, name);
    }

    public FqNameUnsafe(String fqName, FqName safe) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(safe, "safe");
        this.fqName = fqName;
        this.safe = safe;
    }

    public FqNameUnsafe(String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.fqName = fqName;
    }

    private FqNameUnsafe(String fqName, FqNameUnsafe parent, Name shortName) {
        this.fqName = fqName;
        this.parent = parent;
        this.shortName = shortName;
    }

    private final void compute() {
        int lastDot = indexOfLastDotWithBackticksSupport(this.fqName);
        String str = this.fqName;
        if (lastDot >= 0) {
            String strSubstring = str.substring(lastDot + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.shortName = Name.guessByFirstCharacter(strSubstring);
            String strSubstring2 = this.fqName.substring(0, lastDot);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            this.parent = new FqNameUnsafe(strSubstring2);
            return;
        }
        this.shortName = Name.guessByFirstCharacter(str);
        this.parent = FqName.ROOT.toUnsafe();
    }

    private final int indexOfLastDotWithBackticksSupport(String fqName) {
        int index = fqName.length() - 1;
        boolean isBacktick = false;
        while (index >= 0) {
            char cCharAt = fqName.charAt(index);
            if (cCharAt == '.' && !isBacktick) {
                return index;
            }
            if (cCharAt == '`') {
                isBacktick = !isBacktick;
            } else if (cCharAt == '\\') {
                index--;
            }
            index--;
        }
        return -1;
    }

    public final String asString() {
        return this.fqName;
    }

    public final boolean isSafe() {
        return this.safe != null || StringsKt.indexOf$default((CharSequence) asString(), Typography.less, 0, false, 6, (Object) null) < 0;
    }

    public final FqName toSafe() {
        FqName fqName = this.safe;
        if (fqName != null) {
            return fqName;
        }
        FqName it = new FqName(this);
        this.safe = it;
        return it;
    }

    public final boolean isRoot() {
        return this.fqName.length() == 0;
    }

    public final FqNameUnsafe parent() {
        FqNameUnsafe it = this.parent;
        if (it != null) {
            return it;
        }
        if (isRoot()) {
            throw new IllegalStateException("root".toString());
        }
        compute();
        FqNameUnsafe fqNameUnsafe = this.parent;
        Intrinsics.checkNotNull(fqNameUnsafe);
        return fqNameUnsafe;
    }

    public final FqNameUnsafe child(Name name) {
        String childFqName;
        Intrinsics.checkNotNullParameter(name, "name");
        if (isRoot()) {
            childFqName = name.asString();
        } else {
            childFqName = this.fqName + FilenameUtils.EXTENSION_SEPARATOR + name.asString();
        }
        Intrinsics.checkNotNull(childFqName);
        return new FqNameUnsafe(childFqName, this, name);
    }

    public final Name shortName() {
        Name it = this.shortName;
        if (it != null) {
            return it;
        }
        if (isRoot()) {
            throw new IllegalStateException("root".toString());
        }
        compute();
        Name name = this.shortName;
        Intrinsics.checkNotNull(name);
        return name;
    }

    public final Name shortNameOrSpecial() {
        if (isRoot()) {
            return ROOT_NAME;
        }
        return shortName();
    }

    private static final List<Name> pathSegments$collectSegmentsOf(FqNameUnsafe fqName) {
        if (fqName.isRoot()) {
            return new ArrayList();
        }
        List<Name> listPathSegments$collectSegmentsOf = pathSegments$collectSegmentsOf(fqName.parent());
        listPathSegments$collectSegmentsOf.add(fqName.shortName());
        return listPathSegments$collectSegmentsOf;
    }

    public final List<Name> pathSegments() {
        return pathSegments$collectSegmentsOf(this);
    }

    public final boolean startsWith(Name segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (isRoot()) {
            return false;
        }
        int firstDot = StringsKt.indexOf$default((CharSequence) this.fqName, FilenameUtils.EXTENSION_SEPARATOR, 0, false, 6, (Object) null);
        int fqNameFirstSegmentLength = firstDot == -1 ? this.fqName.length() : firstDot;
        String segmentAsString = segment.asString();
        Intrinsics.checkNotNullExpressionValue(segmentAsString, "asString(...)");
        return fqNameFirstSegmentLength == segmentAsString.length() && StringsKt.regionMatches$default(this.fqName, 0, segmentAsString, 0, fqNameFirstSegmentLength, false, 16, (Object) null);
    }

    public String toString() {
        if (!isRoot()) {
            return this.fqName;
        }
        String strAsString = ROOT_NAME.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
        return strAsString;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FqNameUnsafe) && Intrinsics.areEqual(this.fqName, ((FqNameUnsafe) other).fqName);
    }

    public int hashCode() {
        return this.fqName.hashCode();
    }

    /* JADX INFO: compiled from: FqNameUnsafe.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FqNameUnsafe topLevel(Name shortName) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            String strAsString = shortName.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            return new FqNameUnsafe(strAsString, FqName.ROOT.toUnsafe(), shortName, null);
        }
    }

    static {
        Name nameSpecial = Name.special("<root>");
        Intrinsics.checkNotNullExpressionValue(nameSpecial, "special(...)");
        ROOT_NAME = nameSpecial;
        Pattern patternCompile = Pattern.compile("\\.");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        SPLIT_BY_DOTS = patternCompile;
    }
}
