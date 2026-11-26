package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ClassMapperLite.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ClassMapperLite {
    public static final ClassMapperLite INSTANCE = new ClassMapperLite();

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    private static final String f10kotlin = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), "", null, null, 0, null, null, 62, null);
    private static final Map<String, String> map;

    private ClassMapperLite() {
    }

    static {
        char c;
        char c2;
        char c3;
        char c4 = 6;
        char c5 = 0;
        char c6 = 2;
        char c7 = 5;
        Map $this$map_u24lambda_u240 = new LinkedHashMap();
        char c8 = '\b';
        List primitives = CollectionsKt.listOf((Object[]) new String[]{"Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D"});
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, primitives.size() - 1, 2);
        if (0 <= progressionLastElement) {
            while (true) {
                c = c5;
                c2 = c6;
                c3 = c7;
                $this$map_u24lambda_u240.put(f10kotlin + IOUtils.DIR_SEPARATOR_UNIX + ((String) primitives.get(i)), primitives.get(i + 1));
                $this$map_u24lambda_u240.put(f10kotlin + IOUtils.DIR_SEPARATOR_UNIX + ((String) primitives.get(i)) + "Array", '[' + ((String) primitives.get(i + 1)));
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
                c5 = c;
                c6 = c2;
                c7 = c3;
            }
        } else {
            c = 0;
            c2 = 2;
            c3 = 5;
        }
        $this$map_u24lambda_u240.put(f10kotlin + "/Unit", "V");
        map$lambda$0$add($this$map_u24lambda_u240, "Any", "java/lang/Object");
        map$lambda$0$add($this$map_u24lambda_u240, "Nothing", "java/lang/Void");
        map$lambda$0$add($this$map_u24lambda_u240, "Annotation", "java/lang/annotation/Annotation");
        String[] strArr = new String[7];
        strArr[c] = "String";
        strArr[1] = "CharSequence";
        strArr[c2] = "Throwable";
        strArr[3] = "Cloneable";
        strArr[4] = "Number";
        strArr[c3] = "Comparable";
        strArr[6] = "Enum";
        for (String klass : CollectionsKt.listOf((Object[]) strArr)) {
            map$lambda$0$add($this$map_u24lambda_u240, klass, "java/lang/" + klass);
            c8 = c8;
        }
        char c9 = c8;
        String[] strArr2 = new String[6];
        strArr2[c] = "Iterator";
        strArr2[1] = "Collection";
        strArr2[c2] = "List";
        strArr2[3] = "Set";
        strArr2[4] = "Map";
        strArr2[c3] = "ListIterator";
        for (String klass2 : CollectionsKt.listOf((Object[]) strArr2)) {
            map$lambda$0$add($this$map_u24lambda_u240, "collections/" + klass2, "java/util/" + klass2);
            map$lambda$0$add($this$map_u24lambda_u240, "collections/Mutable" + klass2, "java/util/" + klass2);
            c4 = c4;
        }
        char c10 = c4;
        map$lambda$0$add($this$map_u24lambda_u240, "collections/Iterable", "java/lang/Iterable");
        map$lambda$0$add($this$map_u24lambda_u240, "collections/MutableIterable", "java/lang/Iterable");
        map$lambda$0$add($this$map_u24lambda_u240, "collections/Map.Entry", "java/util/Map$Entry");
        map$lambda$0$add($this$map_u24lambda_u240, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i2 = 0; i2 < 23; i2++) {
            map$lambda$0$add($this$map_u24lambda_u240, "Function" + i2, f10kotlin + "/jvm/functions/Function" + i2);
            map$lambda$0$add($this$map_u24lambda_u240, "reflect/KFunction" + i2, f10kotlin + "/reflect/KFunction");
        }
        String[] strArr3 = new String[9];
        strArr3[c] = "Char";
        strArr3[1] = "Byte";
        strArr3[c2] = "Short";
        strArr3[3] = "Int";
        strArr3[4] = "Float";
        strArr3[c3] = "Long";
        strArr3[c10] = "Double";
        strArr3[7] = "String";
        strArr3[c9] = "Enum";
        for (String klass3 : CollectionsKt.listOf((Object[]) strArr3)) {
            map$lambda$0$add($this$map_u24lambda_u240, klass3 + ".Companion", f10kotlin + "/jvm/internal/" + klass3 + "CompanionObject");
        }
        map = $this$map_u24lambda_u240;
    }

    private static final void map$lambda$0$add(Map<String, String> map2, String kotlinSimpleName, String javaInternalName) {
        map2.put(f10kotlin + IOUtils.DIR_SEPARATOR_UNIX + kotlinSimpleName, 'L' + javaInternalName + ';');
    }

    @JvmStatic
    public static final String mapClass(String classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        String str = map.get(classId);
        return str == null ? 'L' + StringsKt.replace$default(classId, FilenameUtils.EXTENSION_SEPARATOR, Typography.dollar, false, 4, (Object) null) + ';' : str;
    }
}
