package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class JvmBuiltInsCustomizer implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(JvmBuiltInsCustomizer.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0)), Reflection.property1(new PropertyReference1Impl(JvmBuiltInsCustomizer.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), Reflection.property1(new PropertyReference1Impl(JvmBuiltInsCustomizer.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0))};
    private final NotNullLazyValue cloneableType$delegate;
    private final MemoizedFunctionToNotNull<Pair<String, String>, Annotations> deprecationForSomeOfTheListMethods;
    private final JavaToKotlinClassMapper j2kClassMapper;
    private final CacheWithNotNullValues<FqName, ClassDescriptor> javaAnalogueClassesWithCustomSupertypeCache;
    private final KotlinType mockSerializableType;
    private final ModuleDescriptor moduleDescriptor;
    private final NotNullLazyValue notConsideredDeprecation$delegate;
    private final NotNullLazyValue settings$delegate;

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    private enum JDKMemberStatus {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JDKMemberStatus.values().length];
            try {
                iArr[JDKMemberStatus.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[JDKMemberStatus.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[JDKMemberStatus.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[JDKMemberStatus.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public JvmBuiltInsCustomizer(ModuleDescriptor moduleDescriptor, final StorageManager storageManager, Function0<JvmBuiltIns.Settings> settingsComputation) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(settingsComputation, "settingsComputation");
        this.moduleDescriptor = moduleDescriptor;
        this.j2kClassMapper = JavaToKotlinClassMapper.INSTANCE;
        this.settings$delegate = storageManager.createLazyValue(settingsComputation);
        this.mockSerializableType = createMockJavaIoSerializableType(storageManager);
        this.cloneableType$delegate = storageManager.createLazyValue(new Function0(this, storageManager) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$0
            private final JvmBuiltInsCustomizer arg$0;
            private final StorageManager arg$1;

            {
                this.arg$0 = this;
                this.arg$1 = storageManager;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return JvmBuiltInsCustomizer.cloneableType_delegate$lambda$0(this.arg$0, this.arg$1);
            }
        });
        this.javaAnalogueClassesWithCustomSupertypeCache = storageManager.createCacheWithNotNullValues();
        this.notConsideredDeprecation$delegate = storageManager.createLazyValue(new Function0(this) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$1
            private final JvmBuiltInsCustomizer arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return JvmBuiltInsCustomizer.notConsideredDeprecation_delegate$lambda$1(this.arg$0);
            }
        });
        this.deprecationForSomeOfTheListMethods = storageManager.createMemoizedFunction(new Function1(this) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$2
            private final JvmBuiltInsCustomizer arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return JvmBuiltInsCustomizer.deprecationForSomeOfTheListMethods$lambda$2(this.arg$0, (Pair) obj);
            }
        });
    }

    private final JvmBuiltIns.Settings getSettings() {
        return (JvmBuiltIns.Settings) StorageKt.getValue(this.settings$delegate, this, (KProperty<?>) $$delegatedProperties[0]);
    }

    private final SimpleType getCloneableType() {
        return (SimpleType) StorageKt.getValue(this.cloneableType$delegate, this, (KProperty<?>) $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType cloneableType_delegate$lambda$0(JvmBuiltInsCustomizer this$0, StorageManager $storageManager) {
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this$0.getSettings().getOwnerModuleDescriptor(), JvmBuiltInClassDescriptorFactory.Companion.getCLONEABLE_CLASS_ID(), new NotFoundClasses($storageManager, this$0.getSettings().getOwnerModuleDescriptor())).getDefaultType();
    }

    private final Annotations getNotConsideredDeprecation() {
        return (Annotations) StorageKt.getValue(this.notConsideredDeprecation$delegate, this, (KProperty<?>) $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Annotations notConsideredDeprecation_delegate$lambda$1(JvmBuiltInsCustomizer this$0) {
        AnnotationDescriptor annotation = AnnotationUtilKt.createDeprecatedAnnotation$default(this$0.moduleDescriptor.getBuiltIns(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null);
        return Annotations.Companion.create(CollectionsKt.listOf(annotation));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Annotations deprecationForSomeOfTheListMethods$lambda$2(JvmBuiltInsCustomizer this$0, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String methodName = (String) pair.component1();
        String extensionName = (String) pair.component2();
        AnnotationDescriptor annotation = AnnotationUtilKt.createDeprecatedAnnotation(this$0.moduleDescriptor.getBuiltIns(), '\'' + methodName + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + extensionName + "()' stdlib extension instead", extensionName + "()", "HIDDEN", false);
        return Annotations.Companion.create(CollectionsKt.listOf(annotation));
    }

    private final KotlinType createMockJavaIoSerializableType(StorageManager $this$createMockJavaIoSerializableType) {
        final ModuleDescriptor moduleDescriptor = this.moduleDescriptor;
        final FqName fqName = new FqName("java.io");
        PackageFragmentDescriptorImpl packageFragmentDescriptorImpl = new PackageFragmentDescriptorImpl(moduleDescriptor, fqName) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
            public MemberScope.Empty getMemberScope() {
                return MemberScope.Empty.INSTANCE;
            }
        };
        List superTypes = CollectionsKt.listOf(new LazyWrappedType($this$createMockJavaIoSerializableType, new Function0(this) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$3
            private final JvmBuiltInsCustomizer arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return JvmBuiltInsCustomizer.createMockJavaIoSerializableType$lambda$3(this.arg$0);
            }
        }));
        ClassDescriptorImpl mockSerializableClass = new ClassDescriptorImpl(packageFragmentDescriptorImpl, Name.identifier("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, superTypes, SourceElement.NO_SOURCE, false, $this$createMockJavaIoSerializableType);
        mockSerializableClass.initialize(MemberScope.Empty.INSTANCE, SetsKt.emptySet(), null);
        SimpleType defaultType = mockSerializableClass.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        return defaultType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType createMockJavaIoSerializableType$lambda$3(JvmBuiltInsCustomizer this$0) {
        SimpleType anyType = this$0.moduleDescriptor.getBuiltIns().getAnyType();
        Intrinsics.checkNotNullExpressionValue(anyType, "getAnyType(...)");
        return anyType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    public Collection<KotlinType> getSupertypes(ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        FqNameUnsafe fqName = DescriptorUtilsKt.getFqNameUnsafe(classDescriptor);
        if (JvmBuiltInsSignatures.INSTANCE.isArrayOrPrimitiveArray(fqName)) {
            return CollectionsKt.listOf((Object[]) new KotlinType[]{getCloneableType(), this.mockSerializableType});
        }
        return JvmBuiltInsSignatures.INSTANCE.isSerializableInJava(fqName) ? CollectionsKt.listOf(this.mockSerializableType) : CollectionsKt.emptyList();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f7 A[SYNTHETIC] */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    public Collection<SimpleFunctionDescriptor> getFunctions(final Name name, ClassDescriptor classDescriptor) {
        Annotations annotationsInvoke;
        ClassDescriptor classDescriptor2 = classDescriptor;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(classDescriptor2, "classDescriptor");
        if (Intrinsics.areEqual(name, CloneableClassScope.Companion.getCLONE_NAME()) && (classDescriptor2 instanceof DeserializedClassDescriptor) && KotlinBuiltIns.isArrayOrPrimitiveArray(classDescriptor2)) {
            Iterable functionList = ((DeserializedClassDescriptor) classDescriptor2).getClassProto().getFunctionList();
            Intrinsics.checkNotNullExpressionValue(functionList, "getFunctionList(...)");
            Iterable $this$any$iv = functionList;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    ProtoBuf.Function functionProto = (ProtoBuf.Function) element$iv;
                    if (Intrinsics.areEqual(NameResolverUtilKt.getName(((DeserializedClassDescriptor) classDescriptor2).getC().getNameResolver(), functionProto.getName()), CloneableClassScope.Companion.getCLONE_NAME())) {
                        z = true;
                        break;
                    }
                }
            }
            return z ? CollectionsKt.emptyList() : CollectionsKt.listOf(createCloneForArray((DeserializedClassDescriptor) classDescriptor2, (SimpleFunctionDescriptor) CollectionsKt.single(getCloneableType().getMemberScope().getContributedFunctions(name, NoLookupLocation.FROM_BUILTINS))));
        }
        if (!getSettings().isAdditionalBuiltInsFeatureSupported()) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = getAdditionalFunctions(classDescriptor2, new Function1(name) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$4
            private final Name arg$0;

            {
                this.arg$0 = name;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return JvmBuiltInsCustomizer.getFunctions$lambda$5(this.arg$0, (MemberScope) obj);
            }
        });
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            SimpleFunctionDescriptor additionalMember = (SimpleFunctionDescriptor) element$iv$iv$iv;
            DeclarationDescriptor containingDeclaration = additionalMember.getContainingDeclaration();
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            FunctionDescriptor functionDescriptorSubstitute = additionalMember.substitute(MappingUtilKt.createMappedTypeParametersSubstitution((ClassDescriptor) containingDeclaration, classDescriptor2).buildSubstitutor());
            Intrinsics.checkNotNull(functionDescriptorSubstitute, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            SimpleFunctionDescriptor substitutedWithKotlinTypeParameters = (SimpleFunctionDescriptor) functionDescriptorSubstitute;
            FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilderNewCopyBuilder = substitutedWithKotlinTypeParameters.newCopyBuilder();
            copyBuilderNewCopyBuilder.setOwner(classDescriptor2);
            copyBuilderNewCopyBuilder.setDispatchReceiverParameter(classDescriptor.getThisAsReceiverParameter());
            copyBuilderNewCopyBuilder.setPreserveSourceElement();
            JDKMemberStatus memberStatus = getJdkMethodStatus(additionalMember);
            SimpleFunctionDescriptor simpleFunctionDescriptor = null;
            switch (WhenMappings.$EnumSwitchMapping$0[memberStatus.ordinal()]) {
                case 1:
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    if (!ModalityUtilsKt.isFinalClass(classDescriptor)) {
                        copyBuilderNewCopyBuilder.setHiddenForResolutionEverywhereBesideSupercalls();
                        FunctionDescriptor functionDescriptorBuild = copyBuilderNewCopyBuilder.build();
                        Intrinsics.checkNotNull(functionDescriptorBuild);
                        simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptorBuild;
                    }
                    if (simpleFunctionDescriptor != null) {
                        destination$iv$iv.add(simpleFunctionDescriptor);
                    }
                    classDescriptor2 = classDescriptor;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    break;
                case 2:
                    Name name2 = additionalMember.getName();
                    if (Intrinsics.areEqual(name2, JvmBuiltInsCustomizerKt.GET_FIRST_LIST_NAME)) {
                        annotationsInvoke = this.deprecationForSomeOfTheListMethods.invoke(TuplesKt.to(additionalMember.getName().asString(), "first"));
                    } else {
                        if (!Intrinsics.areEqual(name2, JvmBuiltInsCustomizerKt.GET_LAST_LIST_NAME)) {
                            throw new IllegalStateException(("Unexpected name: " + additionalMember.getName()).toString());
                        }
                        annotationsInvoke = this.deprecationForSomeOfTheListMethods.invoke(TuplesKt.to(additionalMember.getName().asString(), "last"));
                    }
                    copyBuilderNewCopyBuilder.setAdditionalAnnotations(annotationsInvoke);
                    FunctionDescriptor functionDescriptorBuild2 = copyBuilderNewCopyBuilder.build();
                    Intrinsics.checkNotNull(functionDescriptorBuild2);
                    simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptorBuild2;
                    if (simpleFunctionDescriptor != null) {
                        destination$iv$iv.add(simpleFunctionDescriptor);
                    }
                    classDescriptor2 = classDescriptor;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    break;
                case 3:
                    copyBuilderNewCopyBuilder.setAdditionalAnnotations(getNotConsideredDeprecation());
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    FunctionDescriptor functionDescriptorBuild3 = copyBuilderNewCopyBuilder.build();
                    Intrinsics.checkNotNull(functionDescriptorBuild3);
                    simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptorBuild3;
                    if (simpleFunctionDescriptor != null) {
                        destination$iv$iv.add(simpleFunctionDescriptor);
                    }
                    classDescriptor2 = classDescriptor;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    break;
                case 4:
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    if (simpleFunctionDescriptor != null) {
                        destination$iv$iv.add(simpleFunctionDescriptor);
                    }
                    classDescriptor2 = classDescriptor;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    break;
                case 5:
                    Unit unit = Unit.INSTANCE;
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    FunctionDescriptor functionDescriptorBuild4 = copyBuilderNewCopyBuilder.build();
                    Intrinsics.checkNotNull(functionDescriptorBuild4);
                    simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptorBuild4;
                    if (simpleFunctionDescriptor != null) {
                        destination$iv$iv.add(simpleFunctionDescriptor);
                    }
                    classDescriptor2 = classDescriptor;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection getFunctions$lambda$5(Name $name, MemberScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContributedFunctions($name, NoLookupLocation.FROM_BUILTINS);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    public Set<Name> getFunctionsNames(ClassDescriptor classDescriptor) {
        LazyJavaClassMemberScope unsubstitutedMemberScope;
        Set<Name> functionNames;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!getSettings().isAdditionalBuiltInsFeatureSupported()) {
            return SetsKt.emptySet();
        }
        LazyJavaClassDescriptor javaAnalogue = getJavaAnalogue(classDescriptor);
        return (javaAnalogue == null || (unsubstitutedMemberScope = javaAnalogue.getUnsubstitutedMemberScope()) == null || (functionNames = unsubstitutedMemberScope.getFunctionNames()) == null) ? SetsKt.emptySet() : functionNames;
    }

    private final Collection<SimpleFunctionDescriptor> getAdditionalFunctions(ClassDescriptor classDescriptor, Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        boolean z;
        final LazyJavaClassDescriptor javaAnalogueDescriptor = getJavaAnalogue(classDescriptor);
        if (javaAnalogueDescriptor == null) {
            return CollectionsKt.emptyList();
        }
        Collection kotlinClassDescriptors = this.j2kClassMapper.mapPlatformClass(DescriptorUtilsKt.getFqNameSafe(javaAnalogueDescriptor), FallbackBuiltIns.Companion.getInstance());
        final ClassDescriptor kotlinMutableClassIfContainer = (ClassDescriptor) CollectionsKt.lastOrNull(kotlinClassDescriptors);
        if (kotlinMutableClassIfContainer == null) {
            return CollectionsKt.emptyList();
        }
        SmartSet.Companion companion = SmartSet.Companion;
        Collection $this$map$iv = kotlinClassDescriptors;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ClassDescriptor it = (ClassDescriptor) item$iv$iv;
            destination$iv$iv.add(DescriptorUtilsKt.getFqNameSafe(it));
        }
        SmartSet kotlinVersions = companion.create((List) destination$iv$iv);
        boolean isMutable = this.j2kClassMapper.isMutable(classDescriptor);
        ClassDescriptor fakeJavaClassDescriptor = this.javaAnalogueClassesWithCustomSupertypeCache.computeIfAbsent(DescriptorUtilsKt.getFqNameSafe(javaAnalogueDescriptor), new Function0(javaAnalogueDescriptor, kotlinMutableClassIfContainer) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$5
            private final LazyJavaClassDescriptor arg$0;
            private final ClassDescriptor arg$1;

            {
                this.arg$0 = javaAnalogueDescriptor;
                this.arg$1 = kotlinMutableClassIfContainer;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return JvmBuiltInsCustomizer.getAdditionalFunctions$lambda$9(this.arg$0, this.arg$1);
            }
        });
        MemberScope scope = fakeJavaClassDescriptor.getUnsubstitutedMemberScope();
        Intrinsics.checkNotNullExpressionValue(scope, "getUnsubstitutedMemberScope(...)");
        Iterable $this$filter$iv = function1.invoke(scope);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            LazyJavaClassDescriptor javaAnalogueDescriptor2 = javaAnalogueDescriptor;
            Collection kotlinClassDescriptors2 = kotlinClassDescriptors;
            SimpleFunctionDescriptor analogueMember = (SimpleFunctionDescriptor) element$iv$iv;
            ClassDescriptor kotlinMutableClassIfContainer2 = kotlinMutableClassIfContainer;
            boolean z2 = false;
            if (analogueMember.getKind() == CallableMemberDescriptor.Kind.DECLARATION && analogueMember.getVisibility().isPublicAPI() && !KotlinBuiltIns.isDeprecated(analogueMember)) {
                Iterable overriddenDescriptors = analogueMember.getOverriddenDescriptors();
                Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
                Iterable $this$any$iv = overriddenDescriptors;
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    z = false;
                } else {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        FunctionDescriptor it3 = (FunctionDescriptor) element$iv;
                        Iterable $this$any$iv2 = $this$any$iv;
                        DeclarationDescriptor containingDeclaration = it3.getContainingDeclaration();
                        Iterator it4 = it2;
                        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
                        if (kotlinVersions.contains(DescriptorUtilsKt.getFqNameSafe(containingDeclaration))) {
                            z = true;
                            break;
                        }
                        $this$any$iv = $this$any$iv2;
                        it2 = it4;
                    }
                }
                if (!z && !isMutabilityViolation(analogueMember, isMutable)) {
                    z2 = true;
                }
            }
            if (z2) {
                destination$iv$iv2.add(element$iv$iv);
            }
            javaAnalogueDescriptor = javaAnalogueDescriptor2;
            kotlinClassDescriptors = kotlinClassDescriptors2;
            kotlinMutableClassIfContainer = kotlinMutableClassIfContainer2;
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor getAdditionalFunctions$lambda$9(LazyJavaClassDescriptor $javaAnalogueDescriptor, ClassDescriptor $kotlinMutableClassIfContainer) {
        JavaResolverCache EMPTY = JavaResolverCache.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return $javaAnalogueDescriptor.copy$descriptors_jvm(EMPTY, $kotlinMutableClassIfContainer);
    }

    private final SimpleFunctionDescriptor createCloneForArray(DeserializedClassDescriptor arrayClassDescriptor, SimpleFunctionDescriptor cloneFromCloneable) {
        FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilderNewCopyBuilder = cloneFromCloneable.newCopyBuilder();
        copyBuilderNewCopyBuilder.setOwner(arrayClassDescriptor);
        copyBuilderNewCopyBuilder.setVisibility(DescriptorVisibilities.PUBLIC);
        copyBuilderNewCopyBuilder.setReturnType(arrayClassDescriptor.getDefaultType());
        copyBuilderNewCopyBuilder.setDispatchReceiverParameter(arrayClassDescriptor.getThisAsReceiverParameter());
        FunctionDescriptor functionDescriptorBuild = copyBuilderNewCopyBuilder.build();
        Intrinsics.checkNotNull(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    private final boolean isMutabilityViolation(SimpleFunctionDescriptor $this$isMutabilityViolation, boolean isMutable) {
        DeclarationDescriptor containingDeclaration = $this$isMutabilityViolation.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor owner = (ClassDescriptor) containingDeclaration;
        String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default($this$isMutabilityViolation, false, false, 3, null);
        if (JvmBuiltInsSignatures.INSTANCE.getMUTABLE_METHOD_SIGNATURES().contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, owner, jvmDescriptor)) ^ isMutable) {
            return true;
        }
        Boolean boolIfAny = DFS.ifAny(CollectionsKt.listOf($this$isMutabilityViolation), new DFS.Neighbors() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$6
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
            public Iterable getNeighbors(Object obj) {
                return JvmBuiltInsCustomizer.isMutabilityViolation$lambda$13((CallableMemberDescriptor) obj);
            }
        }, new Function1(this) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$7
            private final JvmBuiltInsCustomizer arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return JvmBuiltInsCustomizer.isMutabilityViolation$lambda$14(this.arg$0, (CallableMemberDescriptor) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(boolIfAny, "ifAny(...)");
        return boolIfAny.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable isMutabilityViolation$lambda$13(CallableMemberDescriptor it) {
        return it.getOriginal().getOverriddenDescriptors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final Boolean isMutabilityViolation$lambda$14(JvmBuiltInsCustomizer this$0, CallableMemberDescriptor overridden) {
        boolean z;
        if (overridden.getKind() == CallableMemberDescriptor.Kind.DECLARATION) {
            JavaToKotlinClassMapper javaToKotlinClassMapper = this$0.j2kClassMapper;
            DeclarationDescriptor containingDeclaration = overridden.getContainingDeclaration();
            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (javaToKotlinClassMapper.isMutable((ClassDescriptor) containingDeclaration)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private final JDKMemberStatus getJdkMethodStatus(FunctionDescriptor $this$getJdkMethodStatus) {
        DeclarationDescriptor containingDeclaration = $this$getJdkMethodStatus.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor owner = (ClassDescriptor) containingDeclaration;
        final String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default($this$getJdkMethodStatus, false, false, 3, null);
        final Ref.ObjectRef result = new Ref.ObjectRef();
        Object objDfs = DFS.dfs(CollectionsKt.listOf(owner), new DFS.Neighbors(this) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$8
            private final JvmBuiltInsCustomizer arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
            public Iterable getNeighbors(Object obj) {
                return JvmBuiltInsCustomizer.getJdkMethodStatus$lambda$16(this.arg$0, (ClassDescriptor) obj);
            }
        }, new DFS.AbstractNodeHandler<ClassDescriptor, JDKMemberStatus>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer.getJdkMethodStatus.2
            /* JADX WARN: Type inference failed for: r2v0, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
            /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
            /* JADX WARN: Type inference failed for: r2v3, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            public boolean beforeChildren(ClassDescriptor javaClassDescriptor) {
                Intrinsics.checkNotNullParameter(javaClassDescriptor, "javaClassDescriptor");
                String signature = MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, javaClassDescriptor, jvmDescriptor);
                if (JvmBuiltInsSignatures.INSTANCE.getHIDDEN_METHOD_SIGNATURES().contains(signature)) {
                    result.element = JDKMemberStatus.HIDDEN;
                } else if (JvmBuiltInsSignatures.INSTANCE.getVISIBLE_METHOD_SIGNATURES().contains(signature)) {
                    result.element = JDKMemberStatus.VISIBLE;
                } else if (JvmBuiltInsSignatures.INSTANCE.getDEPRECATED_LIST_METHODS().contains(signature)) {
                    result.element = JDKMemberStatus.DEPRECATED_LIST_METHODS;
                } else if (JvmBuiltInsSignatures.INSTANCE.getDROP_LIST_METHOD_SIGNATURES().contains(signature)) {
                    result.element = JDKMemberStatus.DROP;
                }
                return result.element == null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            public JDKMemberStatus result() {
                JDKMemberStatus jDKMemberStatus = result.element;
                return jDKMemberStatus == null ? JDKMemberStatus.NOT_CONSIDERED : jDKMemberStatus;
            }
        });
        Intrinsics.checkNotNullExpressionValue(objDfs, "dfs(...)");
        return (JDKMemberStatus) objDfs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable getJdkMethodStatus$lambda$16(JvmBuiltInsCustomizer this$0, ClassDescriptor it) {
        LazyJavaClassDescriptor javaAnalogue;
        Iterable iterableMo2048getSupertypes = it.getTypeConstructor().mo2048getSupertypes();
        Intrinsics.checkNotNullExpressionValue(iterableMo2048getSupertypes, "getSupertypes(...)");
        Iterable $this$mapNotNull$iv = iterableMo2048getSupertypes;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            KotlinType supertype = (KotlinType) element$iv$iv$iv;
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = supertype.getConstructor().mo2047getDeclarationDescriptor();
            ClassDescriptor superClassDescriptor = null;
            ClassifierDescriptor original = classifierDescriptorMo2047getDeclarationDescriptor != null ? classifierDescriptorMo2047getDeclarationDescriptor.getOriginal() : null;
            ClassDescriptor superClassDescriptor2 = original instanceof ClassDescriptor ? (ClassDescriptor) original : null;
            if (superClassDescriptor2 != null && (javaAnalogue = this$0.getJavaAnalogue((superClassDescriptor = superClassDescriptor2))) != null) {
                superClassDescriptor = javaAnalogue;
            }
            if (superClassDescriptor != null) {
                destination$iv$iv.add(superClassDescriptor);
            }
        }
        return (List) destination$iv$iv;
    }

    private final LazyJavaClassDescriptor getJavaAnalogue(ClassDescriptor $this$getJavaAnalogue) {
        ClassId classIdMapKotlinToJava;
        FqName javaAnalogueFqName;
        if (KotlinBuiltIns.isAny($this$getJavaAnalogue) || !KotlinBuiltIns.isUnderKotlinPackage($this$getJavaAnalogue)) {
            return null;
        }
        FqNameUnsafe fqName = DescriptorUtilsKt.getFqNameUnsafe($this$getJavaAnalogue);
        if (!fqName.isSafe() || (classIdMapKotlinToJava = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(fqName)) == null || (javaAnalogueFqName = classIdMapKotlinToJava.asSingleFqName()) == null) {
            return null;
        }
        ClassDescriptor classDescriptorResolveClassByFqName = DescriptorUtilKt.resolveClassByFqName(getSettings().getOwnerModuleDescriptor(), javaAnalogueFqName, NoLookupLocation.FROM_BUILTINS);
        if (classDescriptorResolveClassByFqName instanceof LazyJavaClassDescriptor) {
            return (LazyJavaClassDescriptor) classDescriptorResolveClassByFqName;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b A[SYNTHETIC] */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    public Collection<ClassConstructorDescriptor> getConstructors(ClassDescriptor classDescriptor) {
        ClassDescriptor defaultKotlinVersion;
        LazyJavaClassDescriptor javaAnalogueDescriptor;
        ClassDescriptor defaultKotlinVersion2;
        boolean z;
        boolean z2;
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer = this;
        ClassDescriptor classDescriptor2 = classDescriptor;
        Intrinsics.checkNotNullParameter(classDescriptor2, "classDescriptor");
        if (classDescriptor2.getKind() != ClassKind.CLASS || !jvmBuiltInsCustomizer.getSettings().isAdditionalBuiltInsFeatureSupported()) {
            return CollectionsKt.emptyList();
        }
        LazyJavaClassDescriptor javaAnalogueDescriptor2 = getJavaAnalogue(classDescriptor);
        if (javaAnalogueDescriptor2 != null && (defaultKotlinVersion = JavaToKotlinClassMapper.mapJavaToKotlin$default(jvmBuiltInsCustomizer.j2kClassMapper, DescriptorUtilsKt.getFqNameSafe(javaAnalogueDescriptor2), FallbackBuiltIns.Companion.getInstance(), null, 4, null)) != null) {
            TypeSubstitutor substitutor = MappingUtilKt.createMappedTypeParametersSubstitution(defaultKotlinVersion, javaAnalogueDescriptor2).buildSubstitutor();
            Iterable $this$filter$iv = javaAnalogueDescriptor2.getConstructors();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ClassConstructorDescriptor javaConstructor = (ClassConstructorDescriptor) element$iv$iv;
                if (!javaConstructor.getVisibility().isPublicAPI()) {
                    javaAnalogueDescriptor = javaAnalogueDescriptor2;
                    defaultKotlinVersion2 = defaultKotlinVersion;
                } else {
                    Iterable constructors = defaultKotlinVersion.getConstructors();
                    Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
                    Iterable $this$none$iv = constructors;
                    if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                        Iterator it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                ClassConstructorDescriptor it2 = (ClassConstructorDescriptor) element$iv;
                                Intrinsics.checkNotNull(it2);
                                javaAnalogueDescriptor = javaAnalogueDescriptor2;
                                defaultKotlinVersion2 = defaultKotlinVersion;
                                if (getConstructors$isEffectivelyTheSameAs(it2, substitutor, javaConstructor)) {
                                    z2 = false;
                                    break;
                                }
                                javaAnalogueDescriptor2 = javaAnalogueDescriptor;
                                defaultKotlinVersion = defaultKotlinVersion2;
                            } else {
                                javaAnalogueDescriptor = javaAnalogueDescriptor2;
                                defaultKotlinVersion2 = defaultKotlinVersion;
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        javaAnalogueDescriptor = javaAnalogueDescriptor2;
                        defaultKotlinVersion2 = defaultKotlinVersion;
                        z2 = true;
                    }
                    if (z2 && !jvmBuiltInsCustomizer.isTrivialCopyConstructorFor(javaConstructor, classDescriptor2) && !KotlinBuiltIns.isDeprecated(javaConstructor) && !JvmBuiltInsSignatures.INSTANCE.getHIDDEN_CONSTRUCTOR_SIGNATURES().contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, javaAnalogueDescriptor, MethodSignatureMappingKt.computeJvmDescriptor$default(javaConstructor, false, false, 3, null)))) {
                        z = true;
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    jvmBuiltInsCustomizer = this;
                    classDescriptor2 = classDescriptor;
                    javaAnalogueDescriptor2 = javaAnalogueDescriptor;
                    defaultKotlinVersion = defaultKotlinVersion2;
                }
                z = false;
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                jvmBuiltInsCustomizer = this;
                classDescriptor2 = classDescriptor;
                javaAnalogueDescriptor2 = javaAnalogueDescriptor;
                defaultKotlinVersion = defaultKotlinVersion2;
            }
            LazyJavaClassDescriptor javaAnalogueDescriptor3 = javaAnalogueDescriptor2;
            Iterable $this$map$iv = (List) destination$iv$iv;
            int $i$f$map = 0;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                ClassConstructorDescriptor javaConstructor2 = (ClassConstructorDescriptor) item$iv$iv;
                FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> copyBuilderNewCopyBuilder = javaConstructor2.newCopyBuilder();
                copyBuilderNewCopyBuilder.setOwner(classDescriptor);
                copyBuilderNewCopyBuilder.setReturnType(classDescriptor.getDefaultType());
                copyBuilderNewCopyBuilder.setPreserveSourceElement();
                copyBuilderNewCopyBuilder.setSubstitution(substitutor.getSubstitution());
                Iterable $this$map$iv2 = $this$map$iv;
                int $i$f$map2 = $i$f$map;
                Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                TypeSubstitutor substitutor2 = substitutor;
                if (!JvmBuiltInsSignatures.INSTANCE.getVISIBLE_CONSTRUCTOR_SIGNATURES().contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, javaAnalogueDescriptor3, MethodSignatureMappingKt.computeJvmDescriptor$default(javaConstructor2, false, false, 3, null)))) {
                    copyBuilderNewCopyBuilder.setAdditionalAnnotations(getNotConsideredDeprecation());
                }
                FunctionDescriptor functionDescriptorBuild = copyBuilderNewCopyBuilder.build();
                Intrinsics.checkNotNull(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                destination$iv$iv2.add((ClassConstructorDescriptor) functionDescriptorBuild);
                $this$map$iv = $this$map$iv2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                substitutor = substitutor2;
                $i$f$map = $i$f$map2;
            }
            return (List) destination$iv$iv2;
        }
        return CollectionsKt.emptyList();
    }

    private static final boolean getConstructors$isEffectivelyTheSameAs(ConstructorDescriptor $this$getConstructors_u24isEffectivelyTheSameAs, TypeSubstitutor substitutor, ConstructorDescriptor javaConstructor) {
        return OverridingUtil.getBothWaysOverridability($this$getConstructors_u24isEffectivelyTheSameAs, javaConstructor.substitute(substitutor)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
    public boolean isFunctionAvailable(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        LazyJavaClassDescriptor javaAnalogueClassDescriptor = getJavaAnalogue(classDescriptor);
        if (javaAnalogueClassDescriptor == null || !functionDescriptor.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME())) {
            return true;
        }
        if (!getSettings().isAdditionalBuiltInsFeatureSupported()) {
            return false;
        }
        String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default(functionDescriptor, false, false, 3, null);
        LazyJavaClassMemberScope unsubstitutedMemberScope = javaAnalogueClassDescriptor.getUnsubstitutedMemberScope();
        Name name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Iterable $this$any$iv = unsubstitutedMemberScope.getContributedFunctions(name, NoLookupLocation.FROM_BUILTINS);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            SimpleFunctionDescriptor it = (SimpleFunctionDescriptor) element$iv;
            if (Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmDescriptor$default(it, false, false, 3, null), jvmDescriptor)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isTrivialCopyConstructorFor(ConstructorDescriptor $this$isTrivialCopyConstructorFor, ClassDescriptor classDescriptor) {
        if ($this$isTrivialCopyConstructorFor.getValueParameters().size() == 1) {
            List<ValueParameterDescriptor> valueParameters = $this$isTrivialCopyConstructorFor.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = ((ValueParameterDescriptor) CollectionsKt.single((List) valueParameters)).getType().getConstructor().mo2047getDeclarationDescriptor();
            if (Intrinsics.areEqual(classifierDescriptorMo2047getDeclarationDescriptor != null ? DescriptorUtilsKt.getFqNameUnsafe(classifierDescriptorMo2047getDeclarationDescriptor) : null, DescriptorUtilsKt.getFqNameUnsafe(classDescriptor))) {
                return true;
            }
        }
        return false;
    }
}
