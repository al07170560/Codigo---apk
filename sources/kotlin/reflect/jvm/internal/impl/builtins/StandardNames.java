package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: StandardNames.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class StandardNames {
    public static final FqName ANNOTATION_PACKAGE_FQ_NAME;
    public static final Name BACKING_FIELD;
    public static final FqName BUILT_INS_PACKAGE_FQ_NAME;
    public static final Set<FqName> BUILT_INS_PACKAGE_FQ_NAMES;
    public static final Name BUILT_INS_PACKAGE_NAME;
    public static final Name CHAR_CODE;
    public static final FqName COLLECTIONS_PACKAGE_FQ_NAME;
    public static final FqName CONCURRENT_ATOMICS_PACKAGE_FQ_NAME;
    public static final FqName CONCURRENT_PACKAGE_FQ_NAME;
    public static final Name CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME;
    public static final FqName CONTINUATION_INTERFACE_FQ_NAME;
    public static final FqName COROUTINES_INTRINSICS_PACKAGE_FQ_NAME;
    public static final FqName COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME;
    public static final FqName COROUTINES_PACKAGE_FQ_NAME;
    public static final Name COROUTINE_SUSPENDED_NAME;
    public static final String DATA_CLASS_COMPONENT_PREFIX;
    public static final Name DATA_CLASS_COPY;
    public static final Name DEFAULT_VALUE_PARAMETER;
    public static final FqName DYNAMIC_FQ_NAME;
    public static final Name ENUM_ENTRIES;
    public static final Name ENUM_VALUES;
    public static final Name ENUM_VALUE_OF;
    public static final Name EQUALS_NAME;
    public static final Name HASHCODE_NAME;
    public static final Name IMPLICIT_LAMBDA_PARAMETER_NAME;
    public static final StandardNames INSTANCE = new StandardNames();
    public static final FqName KOTLIN_INTERNAL_FQ_NAME;
    public static final FqName KOTLIN_REFLECT_FQ_NAME;
    public static final Name MAIN;
    public static final Name NAME;
    public static final Name NEXT_CHAR;
    private static final FqName NON_EXISTENT_CLASS;
    public static final List<String> PREFIXES;
    public static final FqName RANGES_PACKAGE_FQ_NAME;
    public static final FqName RESULT_FQ_NAME;
    public static final FqName TEXT_PACKAGE_FQ_NAME;
    public static final Name TO_STRING_NAME;

    private StandardNames() {
    }

    static {
        Name nameIdentifier = Name.identifier("field");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
        BACKING_FIELD = nameIdentifier;
        Name nameIdentifier2 = Name.identifier("value");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier2, "identifier(...)");
        DEFAULT_VALUE_PARAMETER = nameIdentifier2;
        Name nameIdentifier3 = Name.identifier("values");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier3, "identifier(...)");
        ENUM_VALUES = nameIdentifier3;
        Name nameIdentifier4 = Name.identifier("entries");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier4, "identifier(...)");
        ENUM_ENTRIES = nameIdentifier4;
        Name nameIdentifier5 = Name.identifier("valueOf");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier5, "identifier(...)");
        ENUM_VALUE_OF = nameIdentifier5;
        Name nameIdentifier6 = Name.identifier("copy");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier6, "identifier(...)");
        DATA_CLASS_COPY = nameIdentifier6;
        DATA_CLASS_COMPONENT_PREFIX = "component";
        Name nameIdentifier7 = Name.identifier("hashCode");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier7, "identifier(...)");
        HASHCODE_NAME = nameIdentifier7;
        Name nameIdentifier8 = Name.identifier("toString");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier8, "identifier(...)");
        TO_STRING_NAME = nameIdentifier8;
        Name nameIdentifier9 = Name.identifier("equals");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier9, "identifier(...)");
        EQUALS_NAME = nameIdentifier9;
        Name nameIdentifier10 = Name.identifier("code");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier10, "identifier(...)");
        CHAR_CODE = nameIdentifier10;
        Name nameIdentifier11 = Name.identifier("name");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier11, "identifier(...)");
        NAME = nameIdentifier11;
        Name nameIdentifier12 = Name.identifier("main");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier12, "identifier(...)");
        MAIN = nameIdentifier12;
        Name nameIdentifier13 = Name.identifier("nextChar");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier13, "identifier(...)");
        NEXT_CHAR = nameIdentifier13;
        Name nameIdentifier14 = Name.identifier("it");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier14, "identifier(...)");
        IMPLICIT_LAMBDA_PARAMETER_NAME = nameIdentifier14;
        Name nameIdentifier15 = Name.identifier("count");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier15, "identifier(...)");
        CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME = nameIdentifier15;
        DYNAMIC_FQ_NAME = new FqName("<dynamic>");
        COROUTINES_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines");
        COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.jvm.internal");
        COROUTINES_INTRINSICS_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.intrinsics");
        Name nameIdentifier16 = Name.identifier("COROUTINE_SUSPENDED");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier16, "identifier(...)");
        COROUTINE_SUSPENDED_NAME = nameIdentifier16;
        FqName fqName = COROUTINES_PACKAGE_FQ_NAME;
        Name nameIdentifier17 = Name.identifier("Continuation");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier17, "identifier(...)");
        CONTINUATION_INTERFACE_FQ_NAME = fqName.child(nameIdentifier17);
        RESULT_FQ_NAME = new FqName("kotlin.Result");
        KOTLIN_REFLECT_FQ_NAME = new FqName("kotlin.reflect");
        PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"KProperty", "KMutableProperty", "KFunction", "KSuspendFunction"});
        Name nameIdentifier18 = Name.identifier("kotlin");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier18, "identifier(...)");
        BUILT_INS_PACKAGE_NAME = nameIdentifier18;
        BUILT_INS_PACKAGE_FQ_NAME = FqName.Companion.topLevel(BUILT_INS_PACKAGE_NAME);
        FqName fqName2 = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier19 = Name.identifier("annotation");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier19, "identifier(...)");
        ANNOTATION_PACKAGE_FQ_NAME = fqName2.child(nameIdentifier19);
        FqName fqName3 = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier20 = Name.identifier("collections");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier20, "identifier(...)");
        COLLECTIONS_PACKAGE_FQ_NAME = fqName3.child(nameIdentifier20);
        FqName fqName4 = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier21 = Name.identifier("ranges");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier21, "identifier(...)");
        RANGES_PACKAGE_FQ_NAME = fqName4.child(nameIdentifier21);
        FqName fqName5 = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier22 = Name.identifier("text");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier22, "identifier(...)");
        TEXT_PACKAGE_FQ_NAME = fqName5.child(nameIdentifier22);
        FqName fqName6 = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier23 = Name.identifier("internal");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier23, "identifier(...)");
        KOTLIN_INTERNAL_FQ_NAME = fqName6.child(nameIdentifier23);
        FqName fqName7 = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier24 = Name.identifier("concurrent");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier24, "identifier(...)");
        CONCURRENT_PACKAGE_FQ_NAME = fqName7.child(nameIdentifier24);
        FqName fqName8 = CONCURRENT_PACKAGE_FQ_NAME;
        Name nameIdentifier25 = Name.identifier("atomics");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier25, "identifier(...)");
        CONCURRENT_ATOMICS_PACKAGE_FQ_NAME = fqName8.child(nameIdentifier25);
        NON_EXISTENT_CLASS = new FqName("error.NonExistentClass");
        BUILT_INS_PACKAGE_FQ_NAMES = SetsKt.setOf((Object[]) new FqName[]{BUILT_INS_PACKAGE_FQ_NAME, COLLECTIONS_PACKAGE_FQ_NAME, RANGES_PACKAGE_FQ_NAME, ANNOTATION_PACKAGE_FQ_NAME, KOTLIN_REFLECT_FQ_NAME, KOTLIN_INTERNAL_FQ_NAME, COROUTINES_PACKAGE_FQ_NAME, CONCURRENT_ATOMICS_PACKAGE_FQ_NAME});
    }

    /* JADX INFO: compiled from: StandardNames.kt */
    public static final class FqNames {
        public static final Map<FqNameUnsafe, PrimitiveType> arrayClassFqNameToPrimitiveType;
        public static final FqName atomicArray;
        public static final FqName atomicBoolean;
        public static final FqName atomicInt;
        public static final FqName atomicIntArray;
        public static final FqName atomicLong;
        public static final FqName atomicLongArray;
        public static final FqName atomicReference;
        public static final FqNameUnsafe findAssociatedObject;
        public static final Map<FqNameUnsafe, PrimitiveType> fqNameToPrimitiveType;
        public static final FqNameUnsafe kCallable;
        public static final FqNameUnsafe kClass;
        public static final FqNameUnsafe kDeclarationContainer;
        public static final FqNameUnsafe kMutableProperty0;
        public static final FqNameUnsafe kMutableProperty1;
        public static final FqNameUnsafe kMutableProperty2;
        public static final FqNameUnsafe kMutablePropertyFqName;
        public static final ClassId kProperty;
        public static final FqNameUnsafe kProperty0;
        public static final FqNameUnsafe kProperty1;
        public static final FqNameUnsafe kProperty2;
        public static final FqNameUnsafe kPropertyFqName;
        public static final FqNameUnsafe kType;
        public static final FqName mapEntry;
        public static final FqName mutableCollection;
        public static final FqName mutableIterable;
        public static final FqName mutableIterator;
        public static final FqName mutableList;
        public static final FqName mutableListIterator;
        public static final FqName mutableMap;
        public static final FqName mutableMapEntry;
        public static final FqName mutableSet;
        public static final Set<Name> primitiveArrayTypeShortNames;
        public static final Set<Name> primitiveTypeShortNames;
        public static final ClassId uByte;
        public static final FqName uByteArrayFqName;
        public static final FqName uByteFqName;
        public static final ClassId uInt;
        public static final FqName uIntArrayFqName;
        public static final FqName uIntFqName;
        public static final ClassId uLong;
        public static final FqName uLongArrayFqName;
        public static final FqName uLongFqName;
        public static final ClassId uShort;
        public static final FqName uShortArrayFqName;
        public static final FqName uShortFqName;
        public static final FqNames INSTANCE = new FqNames();
        public static final FqNameUnsafe any = INSTANCE.fqNameUnsafe("Any");
        public static final FqNameUnsafe nothing = INSTANCE.fqNameUnsafe("Nothing");
        public static final FqNameUnsafe cloneable = INSTANCE.fqNameUnsafe("Cloneable");
        public static final FqName suppress = INSTANCE.fqName("Suppress");
        public static final FqNameUnsafe unit = INSTANCE.fqNameUnsafe("Unit");
        public static final FqNameUnsafe charSequence = INSTANCE.fqNameUnsafe("CharSequence");
        public static final FqNameUnsafe string = INSTANCE.fqNameUnsafe("String");
        public static final FqNameUnsafe array = INSTANCE.fqNameUnsafe("Array");
        public static final FqNameUnsafe _boolean = INSTANCE.fqNameUnsafe("Boolean");
        public static final FqNameUnsafe _char = INSTANCE.fqNameUnsafe("Char");
        public static final FqNameUnsafe _byte = INSTANCE.fqNameUnsafe("Byte");
        public static final FqNameUnsafe _short = INSTANCE.fqNameUnsafe("Short");
        public static final FqNameUnsafe _int = INSTANCE.fqNameUnsafe("Int");
        public static final FqNameUnsafe _long = INSTANCE.fqNameUnsafe("Long");
        public static final FqNameUnsafe _float = INSTANCE.fqNameUnsafe("Float");
        public static final FqNameUnsafe _double = INSTANCE.fqNameUnsafe("Double");
        public static final FqNameUnsafe number = INSTANCE.fqNameUnsafe("Number");
        public static final FqNameUnsafe _enum = INSTANCE.fqNameUnsafe("Enum");
        public static final FqNameUnsafe functionSupertype = INSTANCE.fqNameUnsafe("Function");
        public static final FqName throwable = INSTANCE.fqName("Throwable");
        public static final FqName comparable = INSTANCE.fqName("Comparable");
        public static final FqNameUnsafe intRange = INSTANCE.rangesFqName("IntRange");
        public static final FqNameUnsafe longRange = INSTANCE.rangesFqName("LongRange");
        public static final FqName deprecated = INSTANCE.fqName("Deprecated");
        public static final FqName deprecatedSinceKotlin = INSTANCE.fqName("DeprecatedSinceKotlin");
        public static final FqName deprecationLevel = INSTANCE.fqName("DeprecationLevel");
        public static final FqName replaceWith = INSTANCE.fqName("ReplaceWith");
        public static final FqName extensionFunctionType = INSTANCE.fqName("ExtensionFunctionType");
        public static final FqName contextFunctionTypeParams = INSTANCE.fqName("ContextFunctionTypeParams");
        public static final FqName parameterName = INSTANCE.fqName("ParameterName");
        public static final ClassId parameterNameClassId = ClassId.Companion.topLevel(parameterName);
        public static final FqName annotation = INSTANCE.fqName("Annotation");
        public static final FqName target = INSTANCE.annotationName("Target");
        public static final ClassId targetClassId = ClassId.Companion.topLevel(target);
        public static final FqName annotationTarget = INSTANCE.annotationName("AnnotationTarget");
        public static final FqName annotationRetention = INSTANCE.annotationName("AnnotationRetention");
        public static final FqName retention = INSTANCE.annotationName("Retention");
        public static final ClassId retentionClassId = ClassId.Companion.topLevel(retention);
        public static final FqName repeatable = INSTANCE.annotationName("Repeatable");
        public static final ClassId repeatableClassId = ClassId.Companion.topLevel(repeatable);
        public static final FqName mustBeDocumented = INSTANCE.annotationName("MustBeDocumented");
        public static final FqName unsafeVariance = INSTANCE.fqName("UnsafeVariance");
        public static final FqName publishedApi = INSTANCE.fqName("PublishedApi");
        public static final FqName accessibleLateinitPropertyLiteral = INSTANCE.internalName("AccessibleLateinitPropertyLiteral");
        public static final FqName platformDependent = new FqName("kotlin.internal.PlatformDependent");
        public static final ClassId platformDependentClassId = ClassId.Companion.topLevel(platformDependent);
        public static final FqName iterator = INSTANCE.collectionsFqName("Iterator");
        public static final FqName iterable = INSTANCE.collectionsFqName("Iterable");
        public static final FqName collection = INSTANCE.collectionsFqName("Collection");
        public static final FqName list = INSTANCE.collectionsFqName("List");
        public static final FqName listIterator = INSTANCE.collectionsFqName("ListIterator");
        public static final FqName set = INSTANCE.collectionsFqName("Set");
        public static final FqName map = INSTANCE.collectionsFqName("Map");

        private FqNames() {
        }

        static {
            FqName fqName = map;
            Name nameIdentifier = Name.identifier("Entry");
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            mapEntry = fqName.child(nameIdentifier);
            mutableIterator = INSTANCE.collectionsFqName("MutableIterator");
            mutableIterable = INSTANCE.collectionsFqName("MutableIterable");
            mutableCollection = INSTANCE.collectionsFqName("MutableCollection");
            mutableList = INSTANCE.collectionsFqName("MutableList");
            mutableListIterator = INSTANCE.collectionsFqName("MutableListIterator");
            mutableSet = INSTANCE.collectionsFqName("MutableSet");
            mutableMap = INSTANCE.collectionsFqName("MutableMap");
            FqName fqName2 = mutableMap;
            Name nameIdentifier2 = Name.identifier("MutableEntry");
            Intrinsics.checkNotNullExpressionValue(nameIdentifier2, "identifier(...)");
            mutableMapEntry = fqName2.child(nameIdentifier2);
            kClass = reflect("KClass");
            kType = reflect("KType");
            kCallable = reflect("KCallable");
            kProperty0 = reflect("KProperty0");
            kProperty1 = reflect("KProperty1");
            kProperty2 = reflect("KProperty2");
            kMutableProperty0 = reflect("KMutableProperty0");
            kMutableProperty1 = reflect("KMutableProperty1");
            kMutableProperty2 = reflect("KMutableProperty2");
            kPropertyFqName = reflect("KProperty");
            kMutablePropertyFqName = reflect("KMutableProperty");
            kProperty = ClassId.Companion.topLevel(kPropertyFqName.toSafe());
            kDeclarationContainer = reflect("KDeclarationContainer");
            findAssociatedObject = reflect("findAssociatedObject");
            uByteFqName = INSTANCE.fqName("UByte");
            uShortFqName = INSTANCE.fqName("UShort");
            uIntFqName = INSTANCE.fqName("UInt");
            uLongFqName = INSTANCE.fqName("ULong");
            uByte = ClassId.Companion.topLevel(uByteFqName);
            uShort = ClassId.Companion.topLevel(uShortFqName);
            uInt = ClassId.Companion.topLevel(uIntFqName);
            uLong = ClassId.Companion.topLevel(uLongFqName);
            uByteArrayFqName = INSTANCE.fqName("UByteArray");
            uShortArrayFqName = INSTANCE.fqName("UShortArray");
            uIntArrayFqName = INSTANCE.fqName("UIntArray");
            uLongArrayFqName = INSTANCE.fqName("ULongArray");
            atomicInt = INSTANCE.concurrentAtomics("AtomicInt");
            atomicLong = INSTANCE.concurrentAtomics("AtomicLong");
            atomicBoolean = INSTANCE.concurrentAtomics("AtomicBoolean");
            atomicReference = INSTANCE.concurrentAtomics("AtomicReference");
            atomicIntArray = INSTANCE.concurrentAtomics("AtomicIntArray");
            atomicLongArray = INSTANCE.concurrentAtomics("AtomicLongArray");
            atomicArray = INSTANCE.concurrentAtomics("AtomicArray");
            HashSet $this$primitiveTypeShortNames_u24lambda_u241 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                $this$primitiveTypeShortNames_u24lambda_u241.add(primitiveType.getTypeName());
            }
            primitiveTypeShortNames = $this$primitiveTypeShortNames_u24lambda_u241;
            HashSet $this$primitiveArrayTypeShortNames_u24lambda_u243 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType2 : PrimitiveType.values()) {
                $this$primitiveArrayTypeShortNames_u24lambda_u243.add(primitiveType2.getArrayTypeName());
            }
            primitiveArrayTypeShortNames = $this$primitiveArrayTypeShortNames_u24lambda_u243;
            HashMap $this$fqNameToPrimitiveType_u24lambda_u244 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType3 : PrimitiveType.values()) {
                FqNames fqNames = INSTANCE;
                String strAsString = primitiveType3.getTypeName().asString();
                Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
                $this$fqNameToPrimitiveType_u24lambda_u244.put(fqNames.fqNameUnsafe(strAsString), primitiveType3);
            }
            fqNameToPrimitiveType = $this$fqNameToPrimitiveType_u24lambda_u244;
            HashMap $this$arrayClassFqNameToPrimitiveType_u24lambda_u245 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType4 : PrimitiveType.values()) {
                FqNames fqNames2 = INSTANCE;
                String strAsString2 = primitiveType4.getArrayTypeName().asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
                $this$arrayClassFqNameToPrimitiveType_u24lambda_u245.put(fqNames2.fqNameUnsafe(strAsString2), primitiveType4);
            }
            arrayClassFqNameToPrimitiveType = $this$arrayClassFqNameToPrimitiveType_u24lambda_u245;
        }

        private final FqNameUnsafe fqNameUnsafe(String simpleName) {
            return fqName(simpleName).toUnsafe();
        }

        private final FqName fqName(String simpleName) {
            FqName fqName = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier);
        }

        private final FqName collectionsFqName(String simpleName) {
            FqName fqName = StandardNames.COLLECTIONS_PACKAGE_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier);
        }

        private final FqNameUnsafe rangesFqName(String simpleName) {
            FqName fqName = StandardNames.RANGES_PACKAGE_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier).toUnsafe();
        }

        @JvmStatic
        public static final FqNameUnsafe reflect(String simpleName) {
            Intrinsics.checkNotNullParameter(simpleName, "simpleName");
            FqName fqName = StandardNames.KOTLIN_REFLECT_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier).toUnsafe();
        }

        private final FqName annotationName(String simpleName) {
            FqName fqName = StandardNames.ANNOTATION_PACKAGE_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier);
        }

        private final FqName internalName(String simpleName) {
            FqName fqName = StandardNames.KOTLIN_INTERNAL_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier);
        }

        private final FqName concurrentAtomics(String simpleName) {
            FqName fqName = StandardNames.CONCURRENT_ATOMICS_PACKAGE_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier);
        }
    }

    @JvmStatic
    public static final String getFunctionName(int parameterCount) {
        return "Function" + parameterCount;
    }

    @JvmStatic
    public static final ClassId getFunctionClassId(int parameterCount) {
        FqName fqName = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier = Name.identifier(getFunctionName(parameterCount));
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
        return new ClassId(fqName, nameIdentifier);
    }

    @JvmStatic
    public static final String getSuspendFunctionName(int parameterCount) {
        return FunctionTypeKind.SuspendFunction.INSTANCE.getClassNamePrefix() + parameterCount;
    }

    @JvmStatic
    public static final boolean isPrimitiveArray(FqNameUnsafe arrayFqName) {
        Intrinsics.checkNotNullParameter(arrayFqName, "arrayFqName");
        return FqNames.arrayClassFqNameToPrimitiveType.get(arrayFqName) != null;
    }

    @JvmStatic
    public static final FqName getPrimitiveFqName(PrimitiveType primitiveType) {
        Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
        return BUILT_INS_PACKAGE_FQ_NAME.child(primitiveType.getTypeName());
    }
}
