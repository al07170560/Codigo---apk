package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: classes21.dex */
public class JvmNameResolverBase implements NameResolver {
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;
    private final Set<Integer> localNameIndices;
    private final List<JvmProtoBuf.StringTableTypes.Record> records;
    private final String[] strings;
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    private static final String f11kotlin = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), "", null, null, 0, null, null, 62, null);
    private static final List<String> PREDEFINED_STRINGS = CollectionsKt.listOf((Object[]) new String[]{f11kotlin + "/Any", f11kotlin + "/Nothing", f11kotlin + "/Unit", f11kotlin + "/Throwable", f11kotlin + "/Number", f11kotlin + "/Byte", f11kotlin + "/Double", f11kotlin + "/Float", f11kotlin + "/Int", f11kotlin + "/Long", f11kotlin + "/Short", f11kotlin + "/Boolean", f11kotlin + "/Char", f11kotlin + "/CharSequence", f11kotlin + "/String", f11kotlin + "/Comparable", f11kotlin + "/Enum", f11kotlin + "/Array", f11kotlin + "/ByteArray", f11kotlin + "/DoubleArray", f11kotlin + "/FloatArray", f11kotlin + "/IntArray", f11kotlin + "/LongArray", f11kotlin + "/ShortArray", f11kotlin + "/BooleanArray", f11kotlin + "/CharArray", f11kotlin + "/Cloneable", f11kotlin + "/Annotation", f11kotlin + "/collections/Iterable", f11kotlin + "/collections/MutableIterable", f11kotlin + "/collections/Collection", f11kotlin + "/collections/MutableCollection", f11kotlin + "/collections/List", f11kotlin + "/collections/MutableList", f11kotlin + "/collections/Set", f11kotlin + "/collections/MutableSet", f11kotlin + "/collections/Map", f11kotlin + "/collections/MutableMap", f11kotlin + "/collections/Map.Entry", f11kotlin + "/collections/MutableMap.MutableEntry", f11kotlin + "/collections/Iterator", f11kotlin + "/collections/MutableIterator", f11kotlin + "/collections/ListIterator", f11kotlin + "/collections/MutableListIterator"});

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public JvmNameResolverBase(String[] strings, Set<Integer> localNameIndices, List<JvmProtoBuf.StringTableTypes.Record> records) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(localNameIndices, "localNameIndices");
        Intrinsics.checkNotNullParameter(records, "records");
        this.strings = strings;
        this.localNameIndices = localNameIndices;
        this.records = records;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int index) {
        String string;
        String string2;
        String string3;
        String string4;
        JvmProtoBuf.StringTableTypes.Record record = this.records.get(index);
        if (record.hasString()) {
            string = record.getString();
        } else if (record.hasPredefinedIndex()) {
            int size = PREDEFINED_STRINGS.size();
            int predefinedIndex = record.getPredefinedIndex();
            if (predefinedIndex >= 0 && predefinedIndex < size) {
                string = PREDEFINED_STRINGS.get(record.getPredefinedIndex());
            } else {
                string = this.strings[index];
            }
        } else {
            string = this.strings[index];
        }
        if (record.getSubstringIndexCount() >= 2) {
            List<Integer> substringIndexList = record.getSubstringIndexList();
            Intrinsics.checkNotNull(substringIndexList);
            Integer begin = substringIndexList.get(0);
            Integer end = substringIndexList.get(1);
            if (begin.intValue() >= 0 && begin.intValue() <= end.intValue() && end.intValue() <= string.length()) {
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNull(begin);
                int iIntValue = begin.intValue();
                Intrinsics.checkNotNull(end);
                string2 = string.substring(iIntValue, end.intValue());
                Intrinsics.checkNotNullExpressionValue(string2, "substring(...)");
            } else {
                string2 = string;
            }
        } else {
            string2 = string;
        }
        if (record.getReplaceCharCount() < 2) {
            string3 = string2;
        } else {
            List<Integer> replaceCharList = record.getReplaceCharList();
            Intrinsics.checkNotNull(replaceCharList);
            Integer from = replaceCharList.get(0);
            Integer to = replaceCharList.get(1);
            Intrinsics.checkNotNull(string2);
            string3 = StringsKt.replace$default(string2, (char) from.intValue(), (char) to.intValue(), false, 4, (Object) null);
        }
        JvmProtoBuf.StringTableTypes.Record.Operation operation = record.getOperation();
        if (operation == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[operation.ordinal()]) {
            case 1:
                break;
            case 2:
                Intrinsics.checkNotNull(string3);
                string3 = StringsKt.replace$default(string3, Typography.dollar, FilenameUtils.EXTENSION_SEPARATOR, false, 4, (Object) null);
                break;
            case 3:
                if (string3.length() < 2) {
                    string4 = string3;
                } else {
                    Intrinsics.checkNotNull(string3);
                    string4 = string3.substring(1, string3.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(string4, "substring(...)");
                }
                Intrinsics.checkNotNull(string4);
                string3 = StringsKt.replace$default(string4, Typography.dollar, FilenameUtils.EXTENSION_SEPARATOR, false, 4, (Object) null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getQualifiedClassName(int index) {
        return getString(index);
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public boolean isLocalClassName(int index) {
        return this.localNameIndices.contains(Integer.valueOf(index));
    }

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Iterable $this$associateBy$iv = CollectionsKt.withIndex(PREDEFINED_STRINGS);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            IndexedValue it = (IndexedValue) element$iv$iv;
            String str = (String) it.getValue();
            IndexedValue it2 = (IndexedValue) element$iv$iv;
            destination$iv$iv.put(str, Integer.valueOf(it2.getIndex()));
        }
        PREDEFINED_STRINGS_MAP = destination$iv$iv;
    }
}
