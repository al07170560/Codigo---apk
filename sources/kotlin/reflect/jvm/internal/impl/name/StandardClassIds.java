package kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class StandardClassIds {
    private static final ClassId AbstractMap;
    private static final ClassId Annotation;
    private static final ClassId AnnotationRetention;
    private static final ClassId AnnotationTarget;
    private static final ClassId Any;
    private static final ClassId Array;
    private static final ClassId AtomicArray;
    private static final ClassId AtomicBoolean;
    private static final ClassId AtomicInt;
    private static final ClassId AtomicIntArray;
    private static final ClassId AtomicLong;
    private static final ClassId AtomicLongArray;
    private static final ClassId AtomicReference;
    private static final FqName BASE_ANNOTATIONS_JVM_PACKAGE;
    private static final FqName BASE_ANNOTATION_PACKAGE;
    private static final FqName BASE_COLLECTIONS_PACKAGE;
    private static final FqName BASE_CONCURRENT_ATOMICS_PACKAGE;
    private static final FqName BASE_CONCURRENT_PACKAGE;
    private static final FqName BASE_CONTRACTS_PACKAGE;
    private static final FqName BASE_COROUTINES_INTRINSICS_PACKAGE;
    private static final FqName BASE_COROUTINES_PACKAGE;
    private static final FqName BASE_ENUMS_PACKAGE;
    private static final FqName BASE_EXPERIMENTAL_PACKAGE;
    private static final FqName BASE_INTERNAL_IR_PACKAGE;
    private static final FqName BASE_INTERNAL_PACKAGE;
    private static final FqName BASE_JS_PACKAGE;
    private static final FqName BASE_JVM_FUNCTIONS_PACKAGE;
    private static final FqName BASE_JVM_INTERNAL_PACKAGE;
    private static final FqName BASE_JVM_PACKAGE;
    private static final FqName BASE_RANGES_PACKAGE;
    private static final FqName BASE_REFLECT_PACKAGE;
    private static final FqName BASE_SEQUENCES_PACKAGE;
    private static final FqName BASE_TEST_PACKAGE;
    private static final FqName BASE_TEXT_PACKAGE;
    private static final ClassId Boolean;
    private static final ClassId Byte;
    private static final ClassId Char;
    private static final ClassId CharIterator;
    private static final ClassId CharRange;
    private static final ClassId CharSequence;
    private static final ClassId Cloneable;
    private static final ClassId Collection;
    private static final ClassId Comparable;
    private static final ClassId Continuation;
    private static final ClassId DeprecationLevel;
    private static final ClassId Double;
    private static final ClassId Enum;
    private static final ClassId EnumEntries;
    private static final ClassId Float;
    private static final ClassId Function;
    private static final ClassId Int;
    private static final ClassId IntRange;
    private static final ClassId Iterable;
    private static final ClassId Iterator;
    private static final ClassId KCallable;
    private static final ClassId KClass;
    private static final ClassId KFunction;
    private static final ClassId KMutableProperty;
    private static final ClassId KMutableProperty0;
    private static final ClassId KMutableProperty1;
    private static final ClassId KMutableProperty2;
    private static final ClassId KProperty;
    private static final ClassId KProperty0;
    private static final ClassId KProperty1;
    private static final ClassId KProperty2;
    private static final ClassId KType;
    private static final ClassId List;
    private static final ClassId ListIterator;
    private static final ClassId Long;
    private static final ClassId LongRange;
    private static final ClassId Map;
    private static final ClassId MapEntry;
    private static final ClassId MutableCollection;
    private static final ClassId MutableIterable;
    private static final ClassId MutableIterator;
    private static final ClassId MutableList;
    private static final ClassId MutableListIterator;
    private static final ClassId MutableMap;
    private static final ClassId MutableMapEntry;
    private static final ClassId MutableSet;
    private static final ClassId Nothing;
    private static final ClassId Number;
    private static final ClassId Result;
    private static final ClassId Set;
    private static final ClassId Short;
    private static final ClassId String;
    private static final ClassId Throwable;
    private static final ClassId UByte;
    private static final ClassId UInt;
    private static final ClassId ULong;
    private static final ClassId UShort;
    private static final ClassId Unit;
    private static final Set<ClassId> allBuiltinTypes;
    private static final Map<ClassId, ClassId> atomicArrayByPrimitive;
    private static final Map<ClassId, ClassId> atomicByPrimitive;
    private static final Set<FqName> builtInsPackages;
    private static final Set<FqName> builtInsPackagesWithDefaultNamedImport;
    private static final Set<ClassId> constantAllowedTypes;
    private static final Map<ClassId, ClassId> elementTypeByPrimitiveArrayType;
    private static final Map<ClassId, ClassId> elementTypeByUnsignedArrayType;
    private static final Map<ClassId, ClassId> primitiveArrayTypeByElementType;
    private static final Set<ClassId> primitiveTypes;
    private static final Set<ClassId> signedIntegerTypes;
    private static final Map<ClassId, ClassId> unsignedArrayTypeByElementType;
    private static final Set<ClassId> unsignedTypes;
    public static final StandardClassIds INSTANCE = new StandardClassIds();
    private static final FqName BASE_KOTLIN_PACKAGE = new FqName("kotlin");

    private StandardClassIds() {
    }

    static {
        FqName fqName = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier = Name.identifier("reflect");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
        BASE_REFLECT_PACKAGE = fqName.child(nameIdentifier);
        FqName fqName2 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier2 = Name.identifier("experimental");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier2, "identifier(...)");
        BASE_EXPERIMENTAL_PACKAGE = fqName2.child(nameIdentifier2);
        FqName fqName3 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier3 = Name.identifier("collections");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier3, "identifier(...)");
        BASE_COLLECTIONS_PACKAGE = fqName3.child(nameIdentifier3);
        FqName fqName4 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier4 = Name.identifier("sequences");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier4, "identifier(...)");
        BASE_SEQUENCES_PACKAGE = fqName4.child(nameIdentifier4);
        FqName fqName5 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier5 = Name.identifier("ranges");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier5, "identifier(...)");
        BASE_RANGES_PACKAGE = fqName5.child(nameIdentifier5);
        FqName fqName6 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier6 = Name.identifier("jvm");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier6, "identifier(...)");
        BASE_JVM_PACKAGE = fqName6.child(nameIdentifier6);
        FqName fqName7 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier7 = Name.identifier("js");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier7, "identifier(...)");
        BASE_JS_PACKAGE = fqName7.child(nameIdentifier7);
        FqName fqName8 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier8 = Name.identifier("annotations");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier8, "identifier(...)");
        FqName fqNameChild = fqName8.child(nameIdentifier8);
        Name nameIdentifier9 = Name.identifier("jvm");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier9, "identifier(...)");
        BASE_ANNOTATIONS_JVM_PACKAGE = fqNameChild.child(nameIdentifier9);
        FqName fqName9 = BASE_JVM_PACKAGE;
        Name nameIdentifier10 = Name.identifier("internal");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier10, "identifier(...)");
        BASE_JVM_INTERNAL_PACKAGE = fqName9.child(nameIdentifier10);
        FqName fqName10 = BASE_JVM_PACKAGE;
        Name nameIdentifier11 = Name.identifier("functions");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier11, "identifier(...)");
        BASE_JVM_FUNCTIONS_PACKAGE = fqName10.child(nameIdentifier11);
        FqName fqName11 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier12 = Name.identifier("annotation");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier12, "identifier(...)");
        BASE_ANNOTATION_PACKAGE = fqName11.child(nameIdentifier12);
        FqName fqName12 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier13 = Name.identifier("internal");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier13, "identifier(...)");
        BASE_INTERNAL_PACKAGE = fqName12.child(nameIdentifier13);
        FqName fqName13 = BASE_INTERNAL_PACKAGE;
        Name nameIdentifier14 = Name.identifier("ir");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier14, "identifier(...)");
        BASE_INTERNAL_IR_PACKAGE = fqName13.child(nameIdentifier14);
        FqName fqName14 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier15 = Name.identifier("coroutines");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier15, "identifier(...)");
        BASE_COROUTINES_PACKAGE = fqName14.child(nameIdentifier15);
        FqName fqName15 = BASE_COROUTINES_PACKAGE;
        Name nameIdentifier16 = Name.identifier("intrinsics");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier16, "identifier(...)");
        BASE_COROUTINES_INTRINSICS_PACKAGE = fqName15.child(nameIdentifier16);
        FqName fqName16 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier17 = Name.identifier("enums");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier17, "identifier(...)");
        BASE_ENUMS_PACKAGE = fqName16.child(nameIdentifier17);
        FqName fqName17 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier18 = Name.identifier("contracts");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier18, "identifier(...)");
        BASE_CONTRACTS_PACKAGE = fqName17.child(nameIdentifier18);
        FqName fqName18 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier19 = Name.identifier("concurrent");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier19, "identifier(...)");
        BASE_CONCURRENT_PACKAGE = fqName18.child(nameIdentifier19);
        FqName fqName19 = BASE_CONCURRENT_PACKAGE;
        Name nameIdentifier20 = Name.identifier("atomics");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier20, "identifier(...)");
        BASE_CONCURRENT_ATOMICS_PACKAGE = fqName19.child(nameIdentifier20);
        FqName fqName20 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier21 = Name.identifier("test");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier21, "identifier(...)");
        BASE_TEST_PACKAGE = fqName20.child(nameIdentifier21);
        FqName fqName21 = BASE_KOTLIN_PACKAGE;
        Name nameIdentifier22 = Name.identifier("text");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier22, "identifier(...)");
        BASE_TEXT_PACKAGE = fqName21.child(nameIdentifier22);
        boolean z = false;
        builtInsPackagesWithDefaultNamedImport = SetsKt.setOf((Object[]) new FqName[]{BASE_KOTLIN_PACKAGE, BASE_COLLECTIONS_PACKAGE, BASE_RANGES_PACKAGE, BASE_ANNOTATION_PACKAGE});
        builtInsPackages = SetsKt.setOf((Object[]) new FqName[]{BASE_KOTLIN_PACKAGE, BASE_COLLECTIONS_PACKAGE, BASE_RANGES_PACKAGE, BASE_ANNOTATION_PACKAGE, BASE_REFLECT_PACKAGE, BASE_INTERNAL_PACKAGE, BASE_COROUTINES_PACKAGE, BASE_CONCURRENT_ATOMICS_PACKAGE});
        Nothing = StandardClassIdsKt.baseId("Nothing");
        Unit = StandardClassIdsKt.baseId("Unit");
        Any = StandardClassIdsKt.baseId("Any");
        Enum = StandardClassIdsKt.baseId("Enum");
        Annotation = StandardClassIdsKt.baseId("Annotation");
        Array = StandardClassIdsKt.baseId("Array");
        Boolean = StandardClassIdsKt.baseId("Boolean");
        Char = StandardClassIdsKt.baseId("Char");
        Byte = StandardClassIdsKt.baseId("Byte");
        Short = StandardClassIdsKt.baseId("Short");
        Int = StandardClassIdsKt.baseId("Int");
        Long = StandardClassIdsKt.baseId("Long");
        Float = StandardClassIdsKt.baseId("Float");
        Double = StandardClassIdsKt.baseId("Double");
        UByte = StandardClassIdsKt.unsignedId(Byte);
        UShort = StandardClassIdsKt.unsignedId(Short);
        UInt = StandardClassIdsKt.unsignedId(Int);
        ULong = StandardClassIdsKt.unsignedId(Long);
        CharSequence = StandardClassIdsKt.baseId("CharSequence");
        String = StandardClassIdsKt.baseId("String");
        Throwable = StandardClassIdsKt.baseId("Throwable");
        Cloneable = StandardClassIdsKt.baseId("Cloneable");
        KProperty = StandardClassIdsKt.reflectId("KProperty");
        KMutableProperty = StandardClassIdsKt.reflectId("KMutableProperty");
        KProperty0 = StandardClassIdsKt.reflectId("KProperty0");
        KMutableProperty0 = StandardClassIdsKt.reflectId("KMutableProperty0");
        KProperty1 = StandardClassIdsKt.reflectId("KProperty1");
        KMutableProperty1 = StandardClassIdsKt.reflectId("KMutableProperty1");
        KProperty2 = StandardClassIdsKt.reflectId("KProperty2");
        KMutableProperty2 = StandardClassIdsKt.reflectId("KMutableProperty2");
        KFunction = StandardClassIdsKt.reflectId("KFunction");
        KClass = StandardClassIdsKt.reflectId("KClass");
        KCallable = StandardClassIdsKt.reflectId("KCallable");
        KType = StandardClassIdsKt.reflectId("KType");
        Comparable = StandardClassIdsKt.baseId("Comparable");
        Number = StandardClassIdsKt.baseId("Number");
        Function = StandardClassIdsKt.baseId("Function");
        primitiveTypes = SetsKt.setOf((Object[]) new ClassId[]{Boolean, Char, Byte, Short, Int, Long, Float, Double});
        signedIntegerTypes = SetsKt.setOf((Object[]) new ClassId[]{Byte, Short, Int, Long});
        Set<ClassId> set = primitiveTypes;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        for (Object obj : set) {
            linkedHashMap.put(obj, StandardClassIdsKt.primitiveArrayId(((ClassId) obj).getShortClassName()));
            z = z;
        }
        boolean z2 = z;
        primitiveArrayTypeByElementType = linkedHashMap;
        elementTypeByPrimitiveArrayType = StandardClassIdsKt.inverseMap(primitiveArrayTypeByElementType);
        ClassId[] classIdArr = new ClassId[4];
        classIdArr[z2 ? 1 : 0] = UByte;
        classIdArr[1] = UShort;
        classIdArr[2] = UInt;
        classIdArr[3] = ULong;
        unsignedTypes = SetsKt.setOf((Object[]) classIdArr);
        Set<ClassId> set2 = unsignedTypes;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set2, 10)), 16));
        for (Object obj2 : set2) {
            linkedHashMap2.put(obj2, StandardClassIdsKt.primitiveArrayId(((ClassId) obj2).getShortClassName()));
        }
        unsignedArrayTypeByElementType = linkedHashMap2;
        elementTypeByUnsignedArrayType = StandardClassIdsKt.inverseMap(unsignedArrayTypeByElementType);
        constantAllowedTypes = SetsKt.plus((Set<? extends ClassId>) SetsKt.plus((Set) primitiveTypes, (Iterable) unsignedTypes), String);
        Continuation = StandardClassIdsKt.coroutinesId("Continuation");
        Iterator = StandardClassIdsKt.collectionsId("Iterator");
        Iterable = StandardClassIdsKt.collectionsId("Iterable");
        Collection = StandardClassIdsKt.collectionsId("Collection");
        List = StandardClassIdsKt.collectionsId("List");
        ListIterator = StandardClassIdsKt.collectionsId("ListIterator");
        Set = StandardClassIdsKt.collectionsId("Set");
        Map = StandardClassIdsKt.collectionsId("Map");
        AbstractMap = StandardClassIdsKt.collectionsId("AbstractMap");
        MutableIterator = StandardClassIdsKt.collectionsId("MutableIterator");
        CharIterator = StandardClassIdsKt.collectionsId("CharIterator");
        MutableIterable = StandardClassIdsKt.collectionsId("MutableIterable");
        MutableCollection = StandardClassIdsKt.collectionsId("MutableCollection");
        MutableList = StandardClassIdsKt.collectionsId("MutableList");
        MutableListIterator = StandardClassIdsKt.collectionsId("MutableListIterator");
        MutableSet = StandardClassIdsKt.collectionsId("MutableSet");
        MutableMap = StandardClassIdsKt.collectionsId("MutableMap");
        ClassId classId = Map;
        Name nameIdentifier23 = Name.identifier("Entry");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier23, "identifier(...)");
        MapEntry = classId.createNestedClassId(nameIdentifier23);
        ClassId classId2 = MutableMap;
        Name nameIdentifier24 = Name.identifier("MutableEntry");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier24, "identifier(...)");
        MutableMapEntry = classId2.createNestedClassId(nameIdentifier24);
        Result = StandardClassIdsKt.baseId("Result");
        IntRange = StandardClassIdsKt.rangesId("IntRange");
        LongRange = StandardClassIdsKt.rangesId("LongRange");
        CharRange = StandardClassIdsKt.rangesId("CharRange");
        AnnotationRetention = StandardClassIdsKt.annotationId("AnnotationRetention");
        AnnotationTarget = StandardClassIdsKt.annotationId("AnnotationTarget");
        DeprecationLevel = StandardClassIdsKt.baseId("DeprecationLevel");
        EnumEntries = StandardClassIdsKt.enumsId("EnumEntries");
        AtomicBoolean = StandardClassIdsKt.atomicsId("AtomicBoolean");
        AtomicInt = StandardClassIdsKt.atomicsId("AtomicInt");
        AtomicLong = StandardClassIdsKt.atomicsId("AtomicLong");
        AtomicReference = StandardClassIdsKt.atomicsId("AtomicReference");
        Pair[] pairArr = new Pair[3];
        pairArr[z2 ? 1 : 0] = TuplesKt.to(Boolean, AtomicBoolean);
        pairArr[1] = TuplesKt.to(Int, AtomicInt);
        pairArr[2] = TuplesKt.to(Long, AtomicLong);
        atomicByPrimitive = MapsKt.mapOf(pairArr);
        AtomicArray = StandardClassIdsKt.atomicsId("AtomicArray");
        AtomicIntArray = StandardClassIdsKt.atomicsId("AtomicIntArray");
        AtomicLongArray = StandardClassIdsKt.atomicsId("AtomicLongArray");
        Pair[] pairArr2 = new Pair[2];
        pairArr2[z2 ? 1 : 0] = TuplesKt.to(Int, AtomicIntArray);
        pairArr2[1] = TuplesKt.to(Long, AtomicLongArray);
        atomicArrayByPrimitive = MapsKt.mapOf(pairArr2);
        allBuiltinTypes = SetsKt.plus((Set<? extends ClassId>) SetsKt.plus((Set<? extends ClassId>) SetsKt.plus((Set<? extends ClassId>) SetsKt.plus((Set<? extends ClassId>) SetsKt.plus((Set) primitiveTypes, (Iterable) unsignedTypes), String), Unit), Any), Enum);
    }

    public final FqName getBASE_KOTLIN_PACKAGE() {
        return BASE_KOTLIN_PACKAGE;
    }

    public final FqName getBASE_REFLECT_PACKAGE() {
        return BASE_REFLECT_PACKAGE;
    }

    public final FqName getBASE_COLLECTIONS_PACKAGE() {
        return BASE_COLLECTIONS_PACKAGE;
    }

    public final FqName getBASE_RANGES_PACKAGE() {
        return BASE_RANGES_PACKAGE;
    }

    public final FqName getBASE_ANNOTATION_PACKAGE() {
        return BASE_ANNOTATION_PACKAGE;
    }

    public final FqName getBASE_COROUTINES_PACKAGE() {
        return BASE_COROUTINES_PACKAGE;
    }

    public final FqName getBASE_ENUMS_PACKAGE() {
        return BASE_ENUMS_PACKAGE;
    }

    public final FqName getBASE_CONCURRENT_ATOMICS_PACKAGE() {
        return BASE_CONCURRENT_ATOMICS_PACKAGE;
    }

    public final ClassId getArray() {
        return Array;
    }

    public final ClassId getKFunction() {
        return KFunction;
    }

    public final ClassId getKClass() {
        return KClass;
    }

    public final ClassId getMutableList() {
        return MutableList;
    }

    public final ClassId getMutableSet() {
        return MutableSet;
    }

    public final ClassId getMutableMap() {
        return MutableMap;
    }

    public final ClassId getEnumEntries() {
        return EnumEntries;
    }
}
