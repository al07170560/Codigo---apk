package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ClassId.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ClassId {
    public static final Companion Companion = new Companion(null);
    private final boolean isLocal;
    private final FqName packageFqName;
    private final FqName relativeClassName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassId)) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return Intrinsics.areEqual(this.packageFqName, classId.packageFqName) && Intrinsics.areEqual(this.relativeClassName, classId.relativeClassName) && this.isLocal == classId.isLocal;
    }

    public int hashCode() {
        return (((this.packageFqName.hashCode() * 31) + this.relativeClassName.hashCode()) * 31) + Boolean.hashCode(this.isLocal);
    }

    public ClassId(FqName packageFqName, FqName relativeClassName, boolean isLocal) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        this.packageFqName = packageFqName;
        this.relativeClassName = relativeClassName;
        this.isLocal = isLocal;
        if (this.relativeClassName.isRoot()) {
            throw new AssertionError("Class name must not be root: " + this.packageFqName + (this.isLocal ? " (local)" : ""));
        }
    }

    public final FqName getPackageFqName() {
        return this.packageFqName;
    }

    public final FqName getRelativeClassName() {
        return this.relativeClassName;
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClassId(FqName packageFqName, Name topLevelName) {
        this(packageFqName, FqName.Companion.topLevel(topLevelName), false);
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
    }

    public final Name getShortClassName() {
        return this.relativeClassName.shortName();
    }

    public final ClassId getOuterClassId() {
        FqName parent = this.relativeClassName.parent();
        boolean condition$iv = !parent.isRoot();
        if (condition$iv) {
            return new ClassId(this.packageFqName, parent, this.isLocal);
        }
        return null;
    }

    public final boolean isNestedClass() {
        return !this.relativeClassName.parent().isRoot();
    }

    public final ClassId createNestedClassId(Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ClassId(this.packageFqName, this.relativeClassName.child(name), this.isLocal);
    }

    public final FqName asSingleFqName() {
        return this.packageFqName.isRoot() ? this.relativeClassName : new FqName(this.packageFqName.asString() + FilenameUtils.EXTENSION_SEPARATOR + this.relativeClassName.asString());
    }

    private static final String asString$escapeSlashes(FqName $this$asString_u24escapeSlashes) {
        String res = $this$asString_u24escapeSlashes.asString();
        if (StringsKt.contains$default((CharSequence) res, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return '`' + res + '`';
        }
        return res;
    }

    public final String asString() {
        if (this.packageFqName.isRoot()) {
            return asString$escapeSlashes(this.relativeClassName);
        }
        StringBuilder $this$asString_u24lambda_u243 = new StringBuilder();
        $this$asString_u24lambda_u243.append(StringsKt.replace$default(this.packageFqName.asString(), FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null));
        $this$asString_u24lambda_u243.append("/");
        $this$asString_u24lambda_u243.append(asString$escapeSlashes(this.relativeClassName));
        return $this$asString_u24lambda_u243.toString();
    }

    public String toString() {
        return this.packageFqName.isRoot() ? IOUtils.DIR_SEPARATOR_UNIX + asString() : asString();
    }

    /* JADX INFO: compiled from: ClassId.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ClassId topLevel(FqName topLevelFqName) {
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            return new ClassId(topLevelFqName.parent(), topLevelFqName.shortName());
        }

        public static /* synthetic */ ClassId fromString$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.fromString(str, z);
        }

        @JvmStatic
        public final ClassId fromString(String string, boolean isLocal) {
            String packageName;
            String string2;
            Intrinsics.checkNotNullParameter(string, "string");
            int tickIndex = StringsKt.indexOf$default((CharSequence) string, '`', 0, false, 6, (Object) null);
            int lastSlashIndex = StringsKt.lastIndexOf$default((CharSequence) string, "/", tickIndex == -1 ? string.length() : tickIndex, false, 4, (Object) null);
            if (lastSlashIndex == -1) {
                packageName = "";
                string2 = StringsKt.replace$default(string, "`", "", false, 4, (Object) null);
            } else {
                String strSubstring = string.substring(0, lastSlashIndex);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                packageName = StringsKt.replace$default(strSubstring, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, false, 4, (Object) null);
                String strSubstring2 = string.substring(lastSlashIndex + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                string2 = StringsKt.replace$default(strSubstring2, "`", "", false, 4, (Object) null);
            }
            return new ClassId(new FqName(packageName), new FqName(string2), isLocal);
        }
    }

    @JvmStatic
    public static final ClassId topLevel(FqName topLevelFqName) {
        return Companion.topLevel(topLevelFqName);
    }
}
