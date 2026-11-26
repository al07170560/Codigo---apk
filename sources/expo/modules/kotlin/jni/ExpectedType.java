package expo.modules.kotlin.jni;

import expo.modules.kotlin.exception.InvalidExpectedType;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor$params$1$1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpectedType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001b\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0003\"\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\b\u0010\r\u001a\u00020\fH\u0007J\u0015\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0004H\u0007J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0018\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lexpo/modules/kotlin/jni/ExpectedType;", "", "innerPossibleTypes", "", "Lexpo/modules/kotlin/jni/SingleType;", "<init>", "([Lexpo/modules/kotlin/jni/SingleType;)V", "expectedTypes", "Lexpo/modules/kotlin/jni/CppType;", "([Lexpo/modules/kotlin/jni/CppType;)V", "[Lexpo/modules/kotlin/jni/SingleType;", "innerCombinedTypes", "", "getCombinedTypes", "getPossibleTypes", "()[Lexpo/modules/kotlin/jni/SingleType;", "getFirstType", "hashCode", "equals", "", "other", "Companion", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpectedType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int innerCombinedTypes;
    private final SingleType[] innerPossibleTypes;

    public ExpectedType(SingleType... innerPossibleTypes) {
        Intrinsics.checkNotNullParameter(innerPossibleTypes, "innerPossibleTypes");
        this.innerPossibleTypes = innerPossibleTypes;
        int accumulator$iv = 0;
        for (SingleType singleType : this.innerPossibleTypes) {
            int acc = accumulator$iv;
            accumulator$iv = acc | singleType.getCppType();
        }
        this.innerCombinedTypes = accumulator$iv;
    }

    public ExpectedType(CppType... expectedTypes) {
        Intrinsics.checkNotNullParameter(expectedTypes, "expectedTypes");
        ArrayList arrayList = new ArrayList(expectedTypes.length);
        for (CppType cppType : expectedTypes) {
            arrayList.add(new SingleType(cppType, null, 2, 0 == true ? 1 : 0));
        }
        SingleType[] singleTypeArr = (SingleType[]) arrayList.toArray(new SingleType[0]);
        this((SingleType[]) Arrays.copyOf(singleTypeArr, singleTypeArr.length));
    }

    /* JADX INFO: renamed from: getCombinedTypes, reason: from getter */
    public final int getInnerCombinedTypes() {
        return this.innerCombinedTypes;
    }

    /* JADX INFO: renamed from: getPossibleTypes, reason: from getter */
    public final SingleType[] getInnerPossibleTypes() {
        return this.innerPossibleTypes;
    }

    public final SingleType getFirstType() {
        return (SingleType) ArraysKt.first(this.innerPossibleTypes);
    }

    public int hashCode() {
        int result = this.innerCombinedTypes;
        return (result * 31) + Arrays.hashCode(this.innerPossibleTypes);
    }

    public boolean equals(Object other) {
        if (!(other instanceof ExpectedType) || this.innerPossibleTypes.length != ((ExpectedType) other).innerPossibleTypes.length) {
            return false;
        }
        int length = this.innerPossibleTypes.length;
        for (int i = 0; i < length; i++) {
            if (this.innerPossibleTypes[i].getExpectedCppType() != ((ExpectedType) other).innerPossibleTypes[i].getExpectedCppType() || !Intrinsics.areEqual(this.innerPossibleTypes[i], ((ExpectedType) other).innerPossibleTypes[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: ExpectedType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u001f\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0012\"\u00020\u0005¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lexpo/modules/kotlin/jni/ExpectedType$Companion;", "", "<init>", "()V", "forPrimitiveArray", "Lexpo/modules/kotlin/jni/ExpectedType;", "parameterType", "Lexpo/modules/kotlin/jni/CppType;", "forArray", "forEnum", "forList", "forMap", "valueType", "fromTypeDescriptor", "typeDescriptor", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "merge", "types", "", "([Lexpo/modules/kotlin/jni/ExpectedType;)Lexpo/modules/kotlin/jni/ExpectedType;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ExpectedType forPrimitiveArray(CppType parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            return new ExpectedType(new SingleType(CppType.PRIMITIVE_ARRAY, new ExpectedType[]{new ExpectedType(parameterType)}));
        }

        public final ExpectedType forPrimitiveArray(ExpectedType parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            return new ExpectedType(new SingleType(CppType.PRIMITIVE_ARRAY, new ExpectedType[]{parameterType}));
        }

        public final ExpectedType forArray(CppType parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            return new ExpectedType(new SingleType(CppType.ARRAY, new ExpectedType[]{new ExpectedType(parameterType)}));
        }

        public final ExpectedType forArray(ExpectedType parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            return new ExpectedType(new SingleType(CppType.ARRAY, new ExpectedType[]{parameterType}));
        }

        public final ExpectedType forEnum() {
            return new ExpectedType(CppType.STRING, CppType.INT);
        }

        public final ExpectedType forList(CppType parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            return new ExpectedType(new SingleType(CppType.LIST, new ExpectedType[]{new ExpectedType(parameterType)}));
        }

        public final ExpectedType forList(ExpectedType parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            return new ExpectedType(new SingleType(CppType.LIST, new ExpectedType[]{parameterType}));
        }

        public final ExpectedType forMap(CppType valueType) {
            Intrinsics.checkNotNullParameter(valueType, "valueType");
            return new ExpectedType(new SingleType(CppType.MAP, new ExpectedType[]{new ExpectedType(valueType)}));
        }

        public final ExpectedType forMap(ExpectedType valueType) {
            Intrinsics.checkNotNullParameter(valueType, "valueType");
            return new ExpectedType(new SingleType(CppType.MAP, new ExpectedType[]{valueType}));
        }

        public final ExpectedType fromTypeDescriptor(TypeDescriptor typeDescriptor) throws InvalidExpectedType {
            List listEmptyList;
            List listEmptyList2;
            Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
            Class<?> jClass = typeDescriptor.getTypeInfo().getJClass();
            int i = 2;
            ExpectedType[] expectedTypeArr = null;
            byte b = 0;
            byte b2 = 0;
            byte b3 = 0;
            byte b4 = 0;
            byte b5 = 0;
            byte b6 = 0;
            byte b7 = 0;
            byte b8 = 0;
            byte b9 = 0;
            byte b10 = 0;
            byte b11 = 0;
            if (Intrinsics.areEqual(jClass, Integer.TYPE) || Intrinsics.areEqual(jClass, Integer.class)) {
                return new ExpectedType(new SingleType(CppType.INT, expectedTypeArr, i, b11 == true ? 1 : 0));
            }
            if (Intrinsics.areEqual(jClass, Long.TYPE) || Intrinsics.areEqual(jClass, Long.class)) {
                return new ExpectedType(new SingleType(CppType.LONG, b10 == true ? 1 : 0, i, b9 == true ? 1 : 0));
            }
            if (Intrinsics.areEqual(jClass, Double.TYPE) || Intrinsics.areEqual(jClass, Double.class)) {
                return new ExpectedType(new SingleType(CppType.DOUBLE, b8 == true ? 1 : 0, i, b7 == true ? 1 : 0));
            }
            if (Intrinsics.areEqual(jClass, Float.TYPE) || Intrinsics.areEqual(jClass, Float.class)) {
                return new ExpectedType(new SingleType(CppType.FLOAT, b6 == true ? 1 : 0, i, b5 == true ? 1 : 0));
            }
            if (Intrinsics.areEqual(jClass, Boolean.TYPE) || Intrinsics.areEqual(jClass, Boolean.class)) {
                return new ExpectedType(new SingleType(CppType.BOOLEAN, b4 == true ? 1 : 0, i, b3 == true ? 1 : 0));
            }
            if (Intrinsics.areEqual(jClass, String.class)) {
                return new ExpectedType(new SingleType(CppType.STRING, b2 == true ? 1 : 0, i, b == true ? 1 : 0));
            }
            if (jClass.isAssignableFrom(List.class)) {
                int i2 = 0;
                RawTypeDescriptor typeInfo = typeDescriptor.getTypeInfo();
                if (typeInfo instanceof RawTypeDescriptor.Simple) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                    List<RawTypeDescriptor> params = ((RawTypeDescriptor.Parameterized) typeDescriptor.getTypeInfo()).getParams();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(params, 10));
                    int i3 = 0;
                    for (Object obj : params) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(new TypeDescriptor((RawTypeDescriptor) obj, new TypeDescriptor$params$1$1(typeDescriptor, i3)));
                        i3 = i4;
                        i2 = i2;
                    }
                    listEmptyList2 = arrayList;
                } else {
                    if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                TypeDescriptor typeDescriptor2 = (TypeDescriptor) CollectionsKt.firstOrNull(listEmptyList2);
                if (typeDescriptor2 != null) {
                    return forList(fromTypeDescriptor(typeDescriptor2));
                }
            }
            if (jClass.isAssignableFrom(Map.class)) {
                int i5 = 0;
                RawTypeDescriptor typeInfo2 = typeDescriptor.getTypeInfo();
                if (typeInfo2 instanceof RawTypeDescriptor.Simple) {
                    listEmptyList = CollectionsKt.emptyList();
                } else if (typeInfo2 instanceof RawTypeDescriptor.Parameterized) {
                    List<RawTypeDescriptor> params2 = ((RawTypeDescriptor.Parameterized) typeDescriptor.getTypeInfo()).getParams();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(params2, 10));
                    int i6 = 0;
                    for (Object obj2 : params2) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList2.add(new TypeDescriptor((RawTypeDescriptor) obj2, new TypeDescriptor$params$1$1(typeDescriptor, i6)));
                        i6 = i7;
                        jClass = jClass;
                        i5 = i5;
                    }
                    listEmptyList = arrayList2;
                } else {
                    if (!Intrinsics.areEqual(typeInfo2, RawTypeDescriptor.Star.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    listEmptyList = CollectionsKt.emptyList();
                }
                TypeDescriptor typeDescriptor3 = (TypeDescriptor) CollectionsKt.getOrNull(listEmptyList, 1);
                if (typeDescriptor3 != null) {
                    return forMap(fromTypeDescriptor(typeDescriptor3));
                }
            }
            throw new InvalidExpectedType(typeDescriptor);
        }

        public final ExpectedType merge(ExpectedType... types) {
            ArrayList answer$iv$iv$iv;
            Intrinsics.checkNotNullParameter(types, "types");
            Collection destination$iv$iv = new ArrayList();
            for (ExpectedType expectedType : types) {
                Iterable list$iv$iv = ArraysKt.asIterable(expectedType.innerPossibleTypes);
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            Iterable $this$groupBy$iv = (List) destination$iv$iv;
            Map typesGroup = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupBy$iv) {
                SingleType it = (SingleType) element$iv$iv;
                CppType expectedCppType$expo_modules_core_debug = it.getExpectedCppType();
                Object value$iv$iv$iv = typesGroup.get(expectedCppType$expo_modules_core_debug);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    typesGroup.put(expectedCppType$expo_modules_core_debug, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv2 = (List) answer$iv$iv$iv;
                list$iv$iv2.add(element$iv$iv);
            }
            Map $this$map$iv = typesGroup;
            Collection destination$iv$iv2 = new ArrayList($this$map$iv.size());
            for (Map.Entry item$iv$iv : $this$map$iv.entrySet()) {
                Iterable $this$reduce$iv = (List) item$iv$iv.getValue();
                Iterator iterator$iv = $this$reduce$iv.iterator();
                if (!iterator$iv.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object accumulator$iv = iterator$iv.next();
                while (iterator$iv.hasNext()) {
                    SingleType b = (SingleType) iterator$iv.next();
                    Map $this$map$iv2 = $this$map$iv;
                    SingleType a = (SingleType) accumulator$iv;
                    accumulator$iv = SingleType.INSTANCE.merge(a, b);
                    $this$map$iv = $this$map$iv2;
                }
                destination$iv$iv2.add((SingleType) accumulator$iv);
                $this$map$iv = $this$map$iv;
            }
            Collection mergedTypes = (List) destination$iv$iv2;
            Collection $this$toTypedArray$iv = mergedTypes;
            SingleType[] singleTypeArr = (SingleType[]) $this$toTypedArray$iv.toArray(new SingleType[0]);
            return new ExpectedType((SingleType[]) Arrays.copyOf(singleTypeArr, singleTypeArr.length));
        }
    }
}
