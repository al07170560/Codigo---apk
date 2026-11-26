package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.types.checker.IntersectionTypeKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class TypeParameterUpperBoundEraser {
    public static final Companion Companion = new Companion(null);
    private final Lazy erroneousErasedBound$delegate;
    private final MemoizedFunctionToNotNull<DataToEraseUpperBound, KotlinType> getErasedUpperBound;
    private final TypeParameterErasureOptions options;
    private final ErasureProjectionComputer projectionComputer;
    private final LockBasedStorageManager storage;

    public TypeParameterUpperBoundEraser(ErasureProjectionComputer projectionComputer, TypeParameterErasureOptions options) {
        Intrinsics.checkNotNullParameter(projectionComputer, "projectionComputer");
        Intrinsics.checkNotNullParameter(options, "options");
        this.projectionComputer = projectionComputer;
        this.options = options;
        this.storage = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.erroneousErasedBound$delegate = LazyKt.lazy(new Function0(this) { // from class: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$$Lambda$0
            private final TypeParameterUpperBoundEraser arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return TypeParameterUpperBoundEraser.erroneousErasedBound_delegate$lambda$0(this.arg$0);
            }
        });
        MemoizedFunctionToNotNull<DataToEraseUpperBound, KotlinType> memoizedFunctionToNotNullCreateMemoizedFunction = this.storage.createMemoizedFunction(new Function1(this) { // from class: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$$Lambda$1
            private final TypeParameterUpperBoundEraser arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return TypeParameterUpperBoundEraser.getErasedUpperBound$lambda$2(this.arg$0, (TypeParameterUpperBoundEraser.DataToEraseUpperBound) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(memoizedFunctionToNotNullCreateMemoizedFunction, "createMemoizedFunction(...)");
        this.getErasedUpperBound = memoizedFunctionToNotNullCreateMemoizedFunction;
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(ErasureProjectionComputer erasureProjectionComputer, TypeParameterErasureOptions typeParameterErasureOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(erasureProjectionComputer, (i & 2) != 0 ? new TypeParameterErasureOptions(false, false) : typeParameterErasureOptions);
    }

    private final ErrorType getErroneousErasedBound() {
        return (ErrorType) this.erroneousErasedBound$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ErrorType erroneousErasedBound_delegate$lambda$0(TypeParameterUpperBoundEraser this$0) {
        return ErrorUtils.createErrorType(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, this$0.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    static final class DataToEraseUpperBound {
        private final ErasureTypeAttributes typeAttr;
        private final TypeParameterDescriptor typeParameter;

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.typeParameter + ", typeAttr=" + this.typeAttr + ')';
        }

        public DataToEraseUpperBound(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
            this.typeParameter = typeParameter;
            this.typeAttr = typeAttr;
        }

        public final TypeParameterDescriptor getTypeParameter() {
            return this.typeParameter;
        }

        public final ErasureTypeAttributes getTypeAttr() {
            return this.typeAttr;
        }

        public boolean equals(Object other) {
            return (other instanceof DataToEraseUpperBound) && Intrinsics.areEqual(((DataToEraseUpperBound) other).typeParameter, this.typeParameter) && Intrinsics.areEqual(((DataToEraseUpperBound) other).typeAttr, this.typeAttr);
        }

        public int hashCode() {
            int result = this.typeParameter.hashCode();
            return result + (result * 31) + this.typeAttr.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType getErasedUpperBound$lambda$2(TypeParameterUpperBoundEraser this$0, DataToEraseUpperBound it) {
        return this$0.getErasedUpperBoundInternal(it.getTypeParameter(), it.getTypeAttr());
    }

    public final KotlinType getErasedUpperBound(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        KotlinType kotlinTypeInvoke = this.getErasedUpperBound.invoke(new DataToEraseUpperBound(typeParameter, typeAttr));
        Intrinsics.checkNotNullExpressionValue(kotlinTypeInvoke, "invoke(...)");
        return kotlinTypeInvoke;
    }

    private final KotlinType getDefaultType(ErasureTypeAttributes typeAttr) {
        KotlinType kotlinTypeReplaceArgumentsWithStarProjections;
        SimpleType defaultType = typeAttr.getDefaultType();
        return (defaultType == null || (kotlinTypeReplaceArgumentsWithStarProjections = TypeUtilsKt.replaceArgumentsWithStarProjections(defaultType)) == null) ? getErroneousErasedBound() : kotlinTypeReplaceArgumentsWithStarProjections;
    }

    private final KotlinType getErasedUpperBoundInternal(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
        TypeProjection boundProjection;
        Set<TypeParameterDescriptor> visitedTypeParameters = typeAttr.getVisitedTypeParameters();
        if (visitedTypeParameters != null && visitedTypeParameters.contains(typeParameter.getOriginal())) {
            return getDefaultType(typeAttr);
        }
        SimpleType defaultType = typeParameter.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        Iterable $this$associate$iv = TypeUtilsKt.extractTypeParametersFromUpperBounds(defaultType, visitedTypeParameters);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map erasedTypeParameters = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            TypeParameterDescriptor it = (TypeParameterDescriptor) element$iv$iv;
            if (visitedTypeParameters == null || !visitedTypeParameters.contains(it)) {
                boundProjection = this.projectionComputer.computeProjection(it, typeAttr, this, getErasedUpperBound(it, typeAttr.withNewVisitedTypeParameter(typeParameter)));
            } else {
                boundProjection = TypeUtils.makeStarProjection(it, typeAttr);
                Intrinsics.checkNotNullExpressionValue(boundProjection, "makeStarProjection(...)");
            }
            Pair pair = TuplesKt.to(it.getTypeConstructor(), boundProjection);
            erasedTypeParameters.put(pair.getFirst(), pair.getSecond());
        }
        TypeSubstitutor erasedTypeParametersSubstitutor = TypeSubstitutor.create(TypeConstructorSubstitution.Companion.createByConstructorsMap$default(TypeConstructorSubstitution.Companion, erasedTypeParameters, false, 2, null));
        Intrinsics.checkNotNullExpressionValue(erasedTypeParametersSubstitutor, "create(...)");
        List<KotlinType> upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        Set<KotlinType> setSubstituteErasedUpperBounds = substituteErasedUpperBounds(erasedTypeParametersSubstitutor, upperBounds, typeAttr);
        if (!setSubstituteErasedUpperBounds.isEmpty()) {
            if (!this.options.getIntersectUpperBounds()) {
                if (setSubstituteErasedUpperBounds.size() == 1) {
                    return (KotlinType) CollectionsKt.single(setSubstituteErasedUpperBounds);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds".toString());
            }
            Iterable $this$map$iv = CollectionsKt.toList(setSubstituteErasedUpperBounds);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(((KotlinType) item$iv$iv).unwrap());
            }
            return IntersectionTypeKt.intersectTypes((List) destination$iv$iv);
        }
        return getDefaultType(typeAttr);
    }

    private final Set<KotlinType> substituteErasedUpperBounds(TypeSubstitutor $this$substituteErasedUpperBounds, List<? extends KotlinType> list, ErasureTypeAttributes typeAttr) {
        Set $this$substituteErasedUpperBounds_u24lambda_u246 = SetsKt.createSetBuilder();
        for (KotlinType upperBound : list) {
            ClassifierDescriptor declaration = upperBound.getConstructor().mo2047getDeclarationDescriptor();
            if (declaration instanceof ClassDescriptor) {
                $this$substituteErasedUpperBounds_u24lambda_u246.add(Companion.replaceArgumentsOfUpperBound(upperBound, $this$substituteErasedUpperBounds, typeAttr.getVisitedTypeParameters(), this.options.getLeaveNonTypeParameterTypes()));
            } else if (declaration instanceof TypeParameterDescriptor) {
                Set<TypeParameterDescriptor> visitedTypeParameters = typeAttr.getVisitedTypeParameters();
                boolean z = false;
                if (visitedTypeParameters != null && visitedTypeParameters.contains(declaration)) {
                    z = true;
                }
                if (z) {
                    $this$substituteErasedUpperBounds_u24lambda_u246.add(getDefaultType(typeAttr));
                } else {
                    List<KotlinType> upperBounds = ((TypeParameterDescriptor) declaration).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                    $this$substituteErasedUpperBounds_u24lambda_u246.addAll(substituteErasedUpperBounds($this$substituteErasedUpperBounds, upperBounds, typeAttr));
                }
            }
            if (!this.options.getIntersectUpperBounds()) {
                break;
            }
        }
        return SetsKt.build($this$substituteErasedUpperBounds_u24lambda_u246);
    }

    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0244  */
        /* JADX WARN: Code duplicated, block: B:109:0x0260  */
        /* JADX WARN: Code duplicated, block: B:23:0x009e  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:59:0x0166  */
        /* JADX WARN: Code duplicated, block: B:63:0x0170  */
        /* JADX WARN: Code duplicated, block: B:70:0x018e  */
        /* JADX WARN: Code duplicated, block: B:98:0x023a  */
        public final KotlinType replaceArgumentsOfUpperBound(KotlinType $this$replaceArgumentsOfUpperBound, TypeSubstitutor substitutor, Set<? extends TypeParameterDescriptor> set, boolean leaveNonTypeParameterTypes) {
            SimpleType simpleTypeFlexibleType;
            boolean isTypeParameterVisited;
            StarProjectionImpl starProjectionImpl;
            KotlinType type;
            boolean isTypeParameterVisited2;
            KotlinType type2;
            boolean isTypeParameterVisited3;
            KotlinType $this$replaceArgumentsByParametersWith$iv;
            StarProjectionImpl starProjectionImpl2;
            KotlinType type3;
            Set<? extends TypeParameterDescriptor> set2 = set;
            KotlinType kotlinType = $this$replaceArgumentsOfUpperBound;
            Intrinsics.checkNotNullParameter(kotlinType, "<this>");
            Intrinsics.checkNotNullParameter(substitutor, "substitutor");
            KotlinType $this$replaceArgumentsByParametersWith$iv2 = $this$replaceArgumentsOfUpperBound;
            int $i$f$replaceArgumentsByParametersWith = 0;
            UnwrappedType unwrapped$iv = $this$replaceArgumentsByParametersWith$iv2.unwrap();
            if (unwrapped$iv instanceof FlexibleType) {
                SimpleType $this$replaceArgumentsByParametersWith$iv$iv = ((FlexibleType) unwrapped$iv).getLowerBound();
                if (!$this$replaceArgumentsByParametersWith$iv$iv.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv.getConstructor().mo2047getDeclarationDescriptor() != null) {
                    Iterable parameters = $this$replaceArgumentsByParametersWith$iv$iv.getConstructor().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                    Iterable $this$map$iv$iv$iv = parameters;
                    Collection destination$iv$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv, 10));
                    for (Object item$iv$iv$iv$iv : $this$map$iv$iv$iv) {
                        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) item$iv$iv$iv$iv;
                        TypeProjection argument = (TypeProjection) CollectionsKt.getOrNull(kotlinType.getArguments(), typeParameterDescriptor.getIndex());
                        if (!leaveNonTypeParameterTypes) {
                            if (set2 == null && set2.contains(typeParameterDescriptor)) {
                                isTypeParameterVisited3 = true;
                            } else {
                                isTypeParameterVisited3 = false;
                            }
                            if (argument != null || isTypeParameterVisited3) {
                                $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsByParametersWith$iv2;
                            } else {
                                $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsByParametersWith$iv2;
                                TypeSubstitution substitution = substitutor.getSubstitution();
                                KotlinType type4 = argument.getType();
                                Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                                if (substitution.mo2052get(type4) != null) {
                                    starProjectionImpl2 = argument;
                                }
                                argument = starProjectionImpl2;
                            }
                            starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor);
                            argument = starProjectionImpl2;
                        } else if ((argument == null || (type3 = argument.getType()) == null || TypeUtilsKt.containsTypeParameter(type3)) ? false : true) {
                            $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsByParametersWith$iv2;
                        } else {
                            if (set2 == null) {
                                isTypeParameterVisited3 = false;
                            } else {
                                isTypeParameterVisited3 = false;
                            }
                            if (argument != null) {
                                $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsByParametersWith$iv2;
                                starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor);
                            } else {
                                $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsByParametersWith$iv2;
                                starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor);
                            }
                            argument = starProjectionImpl2;
                        }
                        destination$iv$iv$iv$iv.add(argument);
                        kotlinType = $this$replaceArgumentsOfUpperBound;
                        $this$replaceArgumentsByParametersWith$iv2 = $this$replaceArgumentsByParametersWith$iv;
                    }
                    List newArguments$iv$iv = (List) destination$iv$iv$iv$iv;
                    $this$replaceArgumentsByParametersWith$iv$iv = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv, newArguments$iv$iv, null, 2, null);
                }
                SimpleType $this$replaceArgumentsByParametersWith$iv$iv2 = ((FlexibleType) unwrapped$iv).getUpperBound();
                int $i$f$replaceArgumentsByParametersWith2 = 0;
                if (!$this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().mo2047getDeclarationDescriptor() != null) {
                    Iterable parameters2 = $this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                    Iterable $this$map$iv$iv$iv2 = parameters2;
                    Collection destination$iv$iv$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv2, 10));
                    for (Object item$iv$iv$iv$iv2 : $this$map$iv$iv$iv2) {
                        TypeParameterDescriptor typeParameterDescriptor2 = (TypeParameterDescriptor) item$iv$iv$iv$iv2;
                        int $i$f$replaceArgumentsByParametersWith3 = $i$f$replaceArgumentsByParametersWith2;
                        List<TypeProjection> arguments = $this$replaceArgumentsOfUpperBound.getArguments();
                        int $i$f$replaceArgumentsByParametersWith4 = $i$f$replaceArgumentsByParametersWith;
                        int $i$f$replaceArgumentsByParametersWith5 = typeParameterDescriptor2.getIndex();
                        StarProjectionImpl argument2 = (TypeProjection) CollectionsKt.getOrNull(arguments, $i$f$replaceArgumentsByParametersWith5);
                        if (!leaveNonTypeParameterTypes) {
                            if (set2 == null && set2.contains(typeParameterDescriptor2)) {
                                isTypeParameterVisited2 = true;
                            } else {
                                isTypeParameterVisited2 = false;
                            }
                            if (argument2 == null && !isTypeParameterVisited2) {
                                TypeSubstitution substitution2 = substitutor.getSubstitution();
                                KotlinType type5 = argument2.getType();
                                Intrinsics.checkNotNullExpressionValue(type5, "getType(...)");
                                if (substitution2.mo2052get(type5) != null) {
                                    argument2 = argument2;
                                }
                            }
                        } else if (!((argument2 == null || (type2 = argument2.getType()) == null || TypeUtilsKt.containsTypeParameter(type2)) ? false : true)) {
                            if (set2 == null) {
                                isTypeParameterVisited2 = false;
                            } else {
                                isTypeParameterVisited2 = false;
                            }
                            argument2 = argument2 == null ? new StarProjectionImpl(typeParameterDescriptor2) : new StarProjectionImpl(typeParameterDescriptor2);
                        }
                        destination$iv$iv$iv$iv2.add(argument2);
                        $i$f$replaceArgumentsByParametersWith2 = $i$f$replaceArgumentsByParametersWith3;
                        $i$f$replaceArgumentsByParametersWith = $i$f$replaceArgumentsByParametersWith4;
                    }
                    List newArguments$iv$iv2 = (List) destination$iv$iv$iv$iv2;
                    $this$replaceArgumentsByParametersWith$iv$iv2 = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv2, newArguments$iv$iv2, null, 2, null);
                }
                simpleTypeFlexibleType = KotlinTypeFactory.flexibleType($this$replaceArgumentsByParametersWith$iv$iv, $this$replaceArgumentsByParametersWith$iv$iv2);
            } else {
                if (!(unwrapped$iv instanceof SimpleType)) {
                    throw new NoWhenBranchMatchedException();
                }
                SimpleType $this$replaceArgumentsByParametersWith$iv$iv3 = (SimpleType) unwrapped$iv;
                int $i$f$replaceArgumentsByParametersWith6 = 0;
                if (!$this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().mo2047getDeclarationDescriptor() != null) {
                    Iterable parameters3 = $this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                    Iterable $this$map$iv$iv$iv3 = parameters3;
                    Collection destination$iv$iv$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv3, 10));
                    for (Object item$iv$iv$iv$iv3 : $this$map$iv$iv$iv3) {
                        TypeParameterDescriptor typeParameterDescriptor3 = (TypeParameterDescriptor) item$iv$iv$iv$iv3;
                        List<TypeProjection> arguments2 = $this$replaceArgumentsOfUpperBound.getArguments();
                        int $i$f$replaceArgumentsByParametersWith7 = $i$f$replaceArgumentsByParametersWith6;
                        int $i$f$replaceArgumentsByParametersWith8 = typeParameterDescriptor3.getIndex();
                        TypeProjection argument3 = (TypeProjection) CollectionsKt.getOrNull(arguments2, $i$f$replaceArgumentsByParametersWith8);
                        if (!leaveNonTypeParameterTypes) {
                            if (set2 == null && set2.contains(typeParameterDescriptor3)) {
                                isTypeParameterVisited = true;
                            } else {
                                isTypeParameterVisited = false;
                            }
                            if (argument3 == null && !isTypeParameterVisited) {
                                TypeSubstitution substitution3 = substitutor.getSubstitution();
                                KotlinType type6 = argument3.getType();
                                Intrinsics.checkNotNullExpressionValue(type6, "getType(...)");
                                if (substitution3.mo2052get(type6) != null) {
                                    starProjectionImpl = argument3;
                                }
                                argument3 = starProjectionImpl;
                            }
                            argument3 = starProjectionImpl;
                        } else if (!((argument3 == null || (type = argument3.getType()) == null || TypeUtilsKt.containsTypeParameter(type)) ? false : true)) {
                            if (set2 == null) {
                                isTypeParameterVisited = false;
                            } else {
                                isTypeParameterVisited = false;
                            }
                            starProjectionImpl = argument3 == null ? new StarProjectionImpl(typeParameterDescriptor3) : new StarProjectionImpl(typeParameterDescriptor3);
                            argument3 = starProjectionImpl;
                        }
                        destination$iv$iv$iv$iv3.add(argument3);
                        set2 = set;
                        $i$f$replaceArgumentsByParametersWith6 = $i$f$replaceArgumentsByParametersWith7;
                    }
                    List newArguments$iv$iv3 = (List) destination$iv$iv$iv$iv3;
                    $this$replaceArgumentsByParametersWith$iv$iv3 = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv3, newArguments$iv$iv3, null, 2, null);
                }
                simpleTypeFlexibleType = $this$replaceArgumentsByParametersWith$iv$iv3;
            }
            KotlinType replacedArguments = TypeWithEnhancementKt.inheritEnhancement(simpleTypeFlexibleType, unwrapped$iv);
            KotlinType kotlinTypeSafeSubstitute = substitutor.safeSubstitute(replacedArguments, Variance.OUT_VARIANCE);
            Intrinsics.checkNotNullExpressionValue(kotlinTypeSafeSubstitute, "safeSubstitute(...)");
            return kotlinTypeSafeSubstitute;
        }
    }
}
