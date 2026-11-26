package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: JavaTypeResolver.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class JavaTypeResolver {
    private final LazyJavaResolverContext c;
    private final RawProjectionComputer projectionComputer;
    private final TypeParameterResolver typeParameterResolver;
    private final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser;

    public JavaTypeResolver(LazyJavaResolverContext c, TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        this.c = c;
        this.typeParameterResolver = typeParameterResolver;
        this.projectionComputer = new RawProjectionComputer();
        this.typeParameterUpperBoundEraser = new TypeParameterUpperBoundEraser(this.projectionComputer, null, 2, 0 == true ? 1 : 0);
    }

    public final KotlinType transformJavaType(JavaType javaType, JavaTypeAttributes attr) {
        KotlinType kotlinTypeTransformJavaType;
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (javaType instanceof JavaPrimitiveType) {
            PrimitiveType primitiveType = ((JavaPrimitiveType) javaType).getType();
            LazyJavaResolverContext lazyJavaResolverContext = this.c;
            SimpleType primitiveKotlinType = primitiveType != null ? lazyJavaResolverContext.getModule().getBuiltIns().getPrimitiveKotlinType(primitiveType) : lazyJavaResolverContext.getModule().getBuiltIns().getUnitType();
            Intrinsics.checkNotNull(primitiveKotlinType);
            return primitiveKotlinType;
        }
        if (javaType instanceof JavaClassifierType) {
            return transformJavaClassifierType((JavaClassifierType) javaType, attr);
        }
        if (javaType instanceof JavaArrayType) {
            return transformArrayType$default(this, (JavaArrayType) javaType, attr, false, 4, null);
        }
        if (!(javaType instanceof JavaWildcardType)) {
            if (javaType != null) {
                throw new UnsupportedOperationException("Unsupported type: " + javaType);
            }
            SimpleType defaultBound = this.c.getModule().getBuiltIns().getDefaultBound();
            Intrinsics.checkNotNullExpressionValue(defaultBound, "getDefaultBound(...)");
            return defaultBound;
        }
        JavaType it = ((JavaWildcardType) javaType).getBound();
        if (it != null && (kotlinTypeTransformJavaType = transformJavaType(it, attr)) != null) {
            return kotlinTypeTransformJavaType;
        }
        SimpleType defaultBound2 = this.c.getModule().getBuiltIns().getDefaultBound();
        Intrinsics.checkNotNullExpressionValue(defaultBound2, "getDefaultBound(...)");
        return defaultBound2;
    }

    public static /* synthetic */ KotlinType transformArrayType$default(JavaTypeResolver javaTypeResolver, JavaArrayType javaArrayType, JavaTypeAttributes javaTypeAttributes, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return javaTypeResolver.transformArrayType(javaArrayType, javaTypeAttributes, z);
    }

    public final KotlinType transformArrayType(JavaArrayType arrayType, JavaTypeAttributes attr, boolean isVararg) {
        Intrinsics.checkNotNullParameter(arrayType, "arrayType");
        Intrinsics.checkNotNullParameter(attr, "attr");
        JavaType javaComponentType = arrayType.getComponentType();
        JavaPrimitiveType javaPrimitiveType = javaComponentType instanceof JavaPrimitiveType ? (JavaPrimitiveType) javaComponentType : null;
        PrimitiveType primitiveType = javaPrimitiveType != null ? javaPrimitiveType.getType() : null;
        LazyJavaAnnotations annotations = new LazyJavaAnnotations(this.c, arrayType, true);
        if (primitiveType != null) {
            SimpleType it = this.c.getModule().getBuiltIns().getPrimitiveArrayKotlinType(primitiveType);
            Intrinsics.checkNotNull(it);
            KotlinType kotlinTypeReplaceAnnotations = TypeUtilsKt.replaceAnnotations(it, new CompositeAnnotations(it.getAnnotations(), annotations));
            Intrinsics.checkNotNull(kotlinTypeReplaceAnnotations, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            SimpleType kotlinType = (SimpleType) kotlinTypeReplaceAnnotations;
            if (attr.isForAnnotationParameter()) {
                return kotlinType;
            }
            return KotlinTypeFactory.flexibleType(kotlinType, kotlinType.makeNullableAsSpecified(true));
        }
        KotlinType componentType = transformJavaType(javaComponentType, JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, attr.isForAnnotationParameter(), false, null, 6, null));
        if (attr.isForAnnotationParameter()) {
            Variance projectionKind = isVararg ? Variance.OUT_VARIANCE : Variance.INVARIANT;
            SimpleType arrayType2 = this.c.getModule().getBuiltIns().getArrayType(projectionKind, componentType, annotations);
            Intrinsics.checkNotNullExpressionValue(arrayType2, "getArrayType(...)");
            return arrayType2;
        }
        SimpleType arrayType3 = this.c.getModule().getBuiltIns().getArrayType(Variance.INVARIANT, componentType, annotations);
        Intrinsics.checkNotNullExpressionValue(arrayType3, "getArrayType(...)");
        return KotlinTypeFactory.flexibleType(arrayType3, this.c.getModule().getBuiltIns().getArrayType(Variance.OUT_VARIANCE, componentType, annotations).makeNullableAsSpecified(true));
    }

    private static final ErrorType transformJavaClassifierType$errorType(JavaClassifierType $javaType) {
        return ErrorUtils.createErrorType(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, $javaType.getPresentableText());
    }

    private final KotlinType transformJavaClassifierType(JavaClassifierType javaType, JavaTypeAttributes attr) {
        boolean useFlexible = (attr.isForAnnotationParameter() || attr.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) ? false : true;
        boolean isRaw = javaType.isRaw();
        if (isRaw || useFlexible) {
            SimpleType lower = computeSimpleJavaClassifierType(javaType, attr.withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
            if (lower == null) {
                return transformJavaClassifierType$errorType(javaType);
            }
            SimpleType upper = computeSimpleJavaClassifierType(javaType, attr.withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), lower);
            if (upper == null) {
                return transformJavaClassifierType$errorType(javaType);
            }
            if (isRaw) {
                return new RawTypeImpl(lower, upper);
            }
            return KotlinTypeFactory.flexibleType(lower, upper);
        }
        SimpleType simpleTypeComputeSimpleJavaClassifierType = computeSimpleJavaClassifierType(javaType, attr, null);
        if (simpleTypeComputeSimpleJavaClassifierType == null) {
            simpleTypeComputeSimpleJavaClassifierType = transformJavaClassifierType$errorType(javaType);
        }
        return simpleTypeComputeSimpleJavaClassifierType;
    }

    private final SimpleType computeSimpleJavaClassifierType(JavaClassifierType javaType, JavaTypeAttributes attr, SimpleType lowerResult) {
        TypeAttributes defaultAttributes;
        if (lowerResult == null || (defaultAttributes = lowerResult.getAttributes()) == null) {
            defaultAttributes = TypeAttributesKt.toDefaultAttributes(new LazyJavaAnnotations(this.c, javaType, false, 4, null));
        }
        TypeAttributes attributes = defaultAttributes;
        TypeConstructor constructor = computeTypeConstructor(javaType, attr);
        if (constructor == null) {
            return null;
        }
        boolean isNullable = isNullable(attr);
        if (Intrinsics.areEqual(lowerResult != null ? lowerResult.getConstructor() : null, constructor) && !javaType.isRaw() && isNullable) {
            return lowerResult.makeNullableAsSpecified(true);
        }
        return KotlinTypeFactory.simpleType$default(attributes, constructor, computeArguments(javaType, attr, constructor), isNullable, (KotlinTypeRefiner) null, 16, (Object) null);
    }

    private final TypeConstructor computeTypeConstructor(JavaClassifierType javaType, JavaTypeAttributes attr) {
        TypeConstructor typeConstructor;
        JavaClassifier classifier = javaType.getClassifier();
        if (classifier == null) {
            return createNotFoundClass(javaType);
        }
        if (classifier instanceof JavaClass) {
            FqName fqName = ((JavaClass) classifier).getFqName();
            if (fqName != null) {
                ClassDescriptor classData = mapKotlinClass(javaType, attr, fqName);
                if (classData == null) {
                    classData = this.c.getComponents().getModuleClassResolver().resolveClass((JavaClass) classifier);
                }
                return (classData == null || (typeConstructor = classData.getTypeConstructor()) == null) ? createNotFoundClass(javaType) : typeConstructor;
            }
            throw new AssertionError("Class type should have a FQ name: " + classifier);
        }
        if (classifier instanceof JavaTypeParameter) {
            TypeParameterDescriptor typeParameterDescriptorResolveTypeParameter = this.typeParameterResolver.resolveTypeParameter((JavaTypeParameter) classifier);
            if (typeParameterDescriptorResolveTypeParameter != null) {
                return typeParameterDescriptorResolveTypeParameter.getTypeConstructor();
            }
            return null;
        }
        throw new IllegalStateException("Unknown classifier kind: " + classifier);
    }

    private final TypeConstructor createNotFoundClass(JavaClassifierType javaType) {
        ClassId classId = ClassId.Companion.topLevel(new FqName(javaType.getClassifierQualifiedName()));
        TypeConstructor typeConstructor = this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses().getClass(classId, CollectionsKt.listOf(0)).getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        return typeConstructor;
    }

    private final ClassDescriptor mapKotlinClass(JavaClassifierType javaType, JavaTypeAttributes attr, FqName fqName) {
        if (attr.isForAnnotationParameter() && Intrinsics.areEqual(fqName, JavaTypeResolverKt.JAVA_LANG_CLASS_FQ_NAME)) {
            return this.c.getComponents().getReflectionTypes().getKClass();
        }
        JavaToKotlinClassMapper javaToKotlin = JavaToKotlinClassMapper.INSTANCE;
        ClassDescriptor kotlinDescriptor = JavaToKotlinClassMapper.mapJavaToKotlin$default(javaToKotlin, fqName, this.c.getModule().getBuiltIns(), null, 4, null);
        if (kotlinDescriptor == null) {
            return null;
        }
        if (javaToKotlin.isReadOnly(kotlinDescriptor) && (attr.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || attr.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE || argumentsMakeSenseOnlyForMutableContainer(javaType, kotlinDescriptor))) {
            return javaToKotlin.convertReadOnlyToMutable(kotlinDescriptor);
        }
        return kotlinDescriptor;
    }

    private final boolean argumentsMakeSenseOnlyForMutableContainer(JavaClassifierType $this$argumentsMakeSenseOnlyForMutableContainer, ClassDescriptor readOnlyContainer) {
        Variance mutableLastParameterVariance;
        if (!JavaTypesKt.isSuperWildcard((JavaType) CollectionsKt.lastOrNull((List) $this$argumentsMakeSenseOnlyForMutableContainer.getTypeArguments()))) {
            return false;
        }
        List<TypeParameterDescriptor> parameters = JavaToKotlinClassMapper.INSTANCE.convertReadOnlyToMutable(readOnlyContainer).getTypeConstructor().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt.lastOrNull((List) parameters);
        return (typeParameterDescriptor == null || (mutableLastParameterVariance = typeParameterDescriptor.getVariance()) == null || mutableLastParameterVariance == Variance.OUT_VARIANCE) ? false : true;
    }

    private final List<TypeProjection> computeRawTypeArguments(final JavaClassifierType javaType, List<? extends TypeParameterDescriptor> list, final TypeConstructor constructor, final JavaTypeAttributes attr) {
        TypeProjection typeProjectionComputeProjection;
        List<? extends TypeParameterDescriptor> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            final TypeParameterDescriptor parameter = (TypeParameterDescriptor) item$iv$iv;
            if (TypeUtilsKt.hasTypeParameterRecursiveBounds(parameter, null, attr.getVisitedTypeParameters())) {
                typeProjectionComputeProjection = TypeUtils.makeStarProjection(parameter, attr);
            } else {
                LazyWrappedType erasedUpperBound = new LazyWrappedType(this.c.getStorageManager(), new Function0(this, parameter, attr, constructor, javaType) { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver$$Lambda$0
                    private final JavaTypeResolver arg$0;
                    private final TypeParameterDescriptor arg$1;
                    private final JavaTypeAttributes arg$2;
                    private final TypeConstructor arg$3;
                    private final JavaClassifierType arg$4;

                    {
                        this.arg$0 = this;
                        this.arg$1 = parameter;
                        this.arg$2 = attr;
                        this.arg$3 = constructor;
                        this.arg$4 = javaType;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public Object invoke() {
                        return JavaTypeResolver.computeRawTypeArguments$lambda$4$lambda$3(this.arg$0, this.arg$1, this.arg$2, this.arg$3, this.arg$4);
                    }
                });
                typeProjectionComputeProjection = this.projectionComputer.computeProjection(parameter, attr.markIsRaw(javaType.isRaw()), this.typeParameterUpperBoundEraser, erasedUpperBound);
            }
            destination$iv$iv.add(typeProjectionComputeProjection);
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType computeRawTypeArguments$lambda$4$lambda$3(JavaTypeResolver this$0, TypeParameterDescriptor $parameter, JavaTypeAttributes $attr, TypeConstructor $constructor, JavaClassifierType $javaType) {
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = this$0.typeParameterUpperBoundEraser;
        ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = $constructor.mo2047getDeclarationDescriptor();
        return typeParameterUpperBoundEraser.getErasedUpperBound($parameter, $attr.withDefaultType(classifierDescriptorMo2047getDeclarationDescriptor != null ? classifierDescriptorMo2047getDeclarationDescriptor.getDefaultType() : null).markIsRaw($javaType.isRaw()));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    private final List<TypeProjection> computeArguments(JavaClassifierType javaType, JavaTypeAttributes attr, TypeConstructor constructor) {
        boolean eraseTypeParameters;
        boolean isRaw = javaType.isRaw();
        if (!isRaw) {
            if (javaType.getTypeArguments().isEmpty()) {
                List<TypeParameterDescriptor> parameters = constructor.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                eraseTypeParameters = parameters.isEmpty() ? false : true;
            }
        }
        List<TypeParameterDescriptor> parameters2 = constructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
        if (eraseTypeParameters) {
            return computeRawTypeArguments(javaType, parameters2, constructor, attr);
        }
        if (parameters2.size() != javaType.getTypeArguments().size()) {
            List<TypeParameterDescriptor> $this$map$iv = parameters2;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                TypeParameterDescriptor p = (TypeParameterDescriptor) item$iv$iv;
                destination$iv$iv.add(new TypeProjectionImpl(ErrorUtils.createErrorType(ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, p.getName().asString())));
                isRaw = isRaw;
            }
            return CollectionsKt.toList((List) destination$iv$iv);
        }
        Iterable $this$map$iv2 = CollectionsKt.withIndex(javaType.getTypeArguments());
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            IndexedValue indexedArgument = (IndexedValue) item$iv$iv2;
            int i = indexedArgument.getIndex();
            JavaType javaTypeArgument = (JavaType) indexedArgument.component2();
            Iterable $this$map$iv3 = $this$map$iv2;
            if (!(i < parameters2.size())) {
                throw new AssertionError("Argument index should be less then type parameters count, but " + i + " > " + parameters2.size());
            }
            TypeParameterDescriptor parameter = parameters2.get(i);
            int $i$f$map2 = $i$f$map;
            JavaTypeAttributes attributes$default = JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null);
            Intrinsics.checkNotNull(parameter);
            destination$iv$iv2.add(transformToTypeProjection(javaTypeArgument, attributes$default, parameter));
            $this$map$iv2 = $this$map$iv3;
            $i$f$map = $i$f$map2;
        }
        return CollectionsKt.toList((List) destination$iv$iv2);
    }

    private final TypeProjection transformToTypeProjection(JavaType javaType, JavaTypeAttributes attr, TypeParameterDescriptor typeParameter) {
        if (javaType instanceof JavaWildcardType) {
            JavaType bound = ((JavaWildcardType) javaType).getBound();
            Variance projectionKind = ((JavaWildcardType) javaType).isExtends() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
            if (bound == null || isConflictingArgumentFor(projectionKind, typeParameter)) {
                TypeProjection typeProjectionMakeStarProjection = TypeUtils.makeStarProjection(typeParameter, attr);
                Intrinsics.checkNotNullExpressionValue(typeProjectionMakeStarProjection, "makeStarProjection(...)");
                return typeProjectionMakeStarProjection;
            }
            AnnotationDescriptor nullabilityAnnotationOnWildcard = UtilsKt.extractNullabilityAnnotationOnBoundedWildcard(this.c, (JavaWildcardType) javaType);
            KotlinType it = transformJavaType(bound, JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null));
            if (nullabilityAnnotationOnWildcard != null) {
                it = TypeUtilsKt.replaceAnnotations(it, Annotations.Companion.create(CollectionsKt.plus(it.getAnnotations(), nullabilityAnnotationOnWildcard)));
            }
            return TypeUtilsKt.createProjection(it, projectionKind, typeParameter);
        }
        return new TypeProjectionImpl(Variance.INVARIANT, transformJavaType(javaType, attr));
    }

    private final boolean isConflictingArgumentFor(Variance $this$isConflictingArgumentFor, TypeParameterDescriptor typeParameter) {
        return (typeParameter.getVariance() == Variance.INVARIANT || $this$isConflictingArgumentFor == typeParameter.getVariance()) ? false : true;
    }

    private final boolean isNullable(JavaTypeAttributes $this$isNullable) {
        return ($this$isNullable.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || $this$isNullable.isForAnnotationParameter() || $this$isNullable.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) ? false : true;
    }
}
