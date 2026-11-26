package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class AbstractTypeChecker {
    public static final AbstractTypeChecker INSTANCE = new AbstractTypeChecker();
    public static boolean RUN_SLOW_ASSERTIONS;

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final boolean isSubtypeOf(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return isSubtypeOf$default(this, state, subType, superType, false, 8, null);
    }

    private AbstractTypeChecker() {
    }

    public static /* synthetic */ boolean isSubtypeOf$default(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return abstractTypeChecker.isSubtypeOf(typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, z);
    }

    public final boolean isSubtypeOf(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType, boolean isFromNullabilityConstraint) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.customIsSubtypeOf(subType, superType)) {
            return completeIsSubTypeOf(state, subType, superType, isFromNullabilityConstraint);
        }
        return false;
    }

    public final boolean equalTypes(TypeCheckerState state, KotlinTypeMarker a, KotlinTypeMarker b) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        TypeSystemContext $this$equalTypes_u24lambda_u241 = state.getTypeSystemContext();
        if (a == b) {
            return true;
        }
        if (INSTANCE.isCommonDenotableType($this$equalTypes_u24lambda_u241, a) && INSTANCE.isCommonDenotableType($this$equalTypes_u24lambda_u241, b)) {
            KotlinTypeMarker refinedA = state.prepareType(state.refineType(a));
            KotlinTypeMarker refinedB = state.prepareType(state.refineType(b));
            RigidTypeMarker simpleA = $this$equalTypes_u24lambda_u241.lowerBoundIfFlexible(refinedA);
            if (!$this$equalTypes_u24lambda_u241.areEqualTypeConstructors($this$equalTypes_u24lambda_u241.typeConstructor(refinedA), $this$equalTypes_u24lambda_u241.typeConstructor(refinedB))) {
                return false;
            }
            if ($this$equalTypes_u24lambda_u241.argumentsCount(simpleA) == 0) {
                return $this$equalTypes_u24lambda_u241.hasFlexibleNullability(refinedA) || $this$equalTypes_u24lambda_u241.hasFlexibleNullability(refinedB) || $this$equalTypes_u24lambda_u241.isMarkedNullable(simpleA) == $this$equalTypes_u24lambda_u241.isMarkedNullable($this$equalTypes_u24lambda_u241.lowerBoundIfFlexible(refinedB));
            }
        }
        return isSubtypeOf$default(INSTANCE, state, a, b, false, 8, null) && isSubtypeOf$default(INSTANCE, state, b, a, false, 8, null);
    }

    private final boolean completeIsSubTypeOf(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType, boolean isFromNullabilityConstraint) {
        TypeSystemContext $this$completeIsSubTypeOf_u24lambda_u244 = state.getTypeSystemContext();
        KotlinTypeMarker preparedSubType = state.prepareType(state.refineType(subType));
        KotlinTypeMarker preparedSuperType = state.prepareType(state.refineType(superType));
        if (state.isDnnTypesEqualToFlexible() && $this$completeIsSubTypeOf_u24lambda_u244.isFlexible(preparedSubType) && $this$completeIsSubTypeOf_u24lambda_u244.isDefinitelyNotNullType(preparedSuperType)) {
            AbstractTypeChecker abstractTypeChecker = INSTANCE;
            FlexibleTypeMarker flexibleTypeMarkerAsFlexibleType = $this$completeIsSubTypeOf_u24lambda_u244.asFlexibleType(preparedSubType);
            Intrinsics.checkNotNull(flexibleTypeMarkerAsFlexibleType);
            RigidTypeMarker rigidTypeMarkerLowerBound = $this$completeIsSubTypeOf_u24lambda_u244.lowerBound(flexibleTypeMarkerAsFlexibleType);
            RigidTypeMarker rigidTypeMarkerAsRigidType = $this$completeIsSubTypeOf_u24lambda_u244.asRigidType(preparedSuperType);
            Intrinsics.checkNotNull(rigidTypeMarkerAsRigidType);
            return abstractTypeChecker.completeIsSubTypeOf(state, rigidTypeMarkerLowerBound, $this$completeIsSubTypeOf_u24lambda_u244.originalIfDefinitelyNotNullable(rigidTypeMarkerAsRigidType), isFromNullabilityConstraint);
        }
        Boolean boolCheckSubtypeForSpecialCases = INSTANCE.checkSubtypeForSpecialCases(state, $this$completeIsSubTypeOf_u24lambda_u244.lowerBoundIfFlexible(preparedSubType), $this$completeIsSubTypeOf_u24lambda_u244.upperBoundIfFlexible(preparedSuperType));
        if (boolCheckSubtypeForSpecialCases != null) {
            boolean it = boolCheckSubtypeForSpecialCases.booleanValue();
            state.addSubtypeConstraint(preparedSubType, preparedSuperType, isFromNullabilityConstraint);
            return it;
        }
        Boolean boolAddSubtypeConstraint = state.addSubtypeConstraint(preparedSubType, preparedSuperType, isFromNullabilityConstraint);
        if (boolAddSubtypeConstraint != null) {
            boolean it2 = boolAddSubtypeConstraint.booleanValue();
            return it2;
        }
        return INSTANCE.isSubtypeOfForSingleClassifierType(state, $this$completeIsSubTypeOf_u24lambda_u244.lowerBoundIfFlexible(preparedSubType), $this$completeIsSubTypeOf_u24lambda_u244.upperBoundIfFlexible(preparedSuperType));
    }

    private final Boolean checkSubtypeForIntegerLiteralType(TypeCheckerState state, RigidTypeMarker subType, RigidTypeMarker superType) {
        TypeSystemContext $this$checkSubtypeForIntegerLiteralType_u24lambda_u247 = state.getTypeSystemContext();
        if (!$this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(subType) && !$this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(superType)) {
            return null;
        }
        if (checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeOrCapturedOne($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, subType) && checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeOrCapturedOne($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, superType)) {
            return true;
        }
        if ($this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(subType)) {
            if (checkSubtypeForIntegerLiteralType$lambda$7$isTypeInIntegerLiteralType($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, state, subType, superType, false)) {
                return true;
            }
        } else if ($this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(superType) && (checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeInIntersectionComponents($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, subType) || checkSubtypeForIntegerLiteralType$lambda$7$isTypeInIntegerLiteralType($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, state, superType, subType, true))) {
            return true;
        }
        return null;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isTypeInIntegerLiteralType(TypeSystemContext $this_with, TypeCheckerState $state, RigidTypeMarker integerLiteralType, RigidTypeMarker type, boolean checkSupertypes) {
        Iterable $this$any$iv = $this_with.possibleIntegerTypes(integerLiteralType);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            KotlinTypeMarker possibleType = (KotlinTypeMarker) element$iv;
            if (Intrinsics.areEqual($this_with.typeConstructor(possibleType), $this_with.typeConstructor(type)) || (checkSupertypes && isSubtypeOf$default(INSTANCE, $state, type, possibleType, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeInIntersectionComponents(TypeSystemContext $this_with, RigidTypeMarker type) {
        boolean z;
        TypeConstructorMarker typeConstructor = $this_with.typeConstructor(type);
        if (!(typeConstructor instanceof IntersectionTypeConstructorMarker)) {
            return false;
        }
        Iterable $this$any$iv = $this_with.supertypes(typeConstructor);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                KotlinTypeMarker it = (KotlinTypeMarker) element$iv;
                RigidTypeMarker rigidTypeMarkerAsRigidType = $this_with.asRigidType(it);
                if (rigidTypeMarkerAsRigidType != null && $this_with.isIntegerLiteralType(rigidTypeMarkerAsRigidType)) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isCapturedIntegerLiteralType(TypeSystemContext $this_with, RigidTypeMarker type) {
        RigidTypeMarker rigidTypeMarkerUpperBoundIfFlexible;
        if (!(type instanceof CapturedTypeMarker)) {
            return false;
        }
        TypeArgumentMarker projection = $this_with.projection($this_with.typeConstructor((CapturedTypeMarker) type));
        KotlinTypeMarker type2 = $this_with.getType(projection);
        return (type2 == null || (rigidTypeMarkerUpperBoundIfFlexible = $this_with.upperBoundIfFlexible(type2)) == null || !$this_with.isIntegerLiteralType(rigidTypeMarkerUpperBoundIfFlexible)) ? false : true;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeOrCapturedOne(TypeSystemContext $this_with, RigidTypeMarker type) {
        return $this_with.isIntegerLiteralType(type) || checkSubtypeForIntegerLiteralType$lambda$7$isCapturedIntegerLiteralType($this_with, type);
    }

    private final boolean hasNothingSupertype(TypeCheckerState state, RigidTypeMarker type) {
        TypeSystemContext $this$hasNothingSupertype_u24lambda_u2410 = state.getTypeSystemContext();
        TypeConstructorMarker typeConstructor = $this$hasNothingSupertype_u24lambda_u2410.typeConstructor(type);
        if ($this$hasNothingSupertype_u24lambda_u2410.isClassTypeConstructor(typeConstructor)) {
            return $this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor(typeConstructor);
        }
        if ($this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2410.typeConstructor(type))) {
            return true;
        }
        state.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(type);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker current$iv = supertypesDeque.pop();
            Intrinsics.checkNotNull(current$iv);
            if (supertypesSet.add(current$iv)) {
                TypeCheckerState.SupertypesPolicy.LowerIfFlexible policy$iv = $this$hasNothingSupertype_u24lambda_u2410.isClassType(current$iv) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                TypeCheckerState.SupertypesPolicy it$iv = policy$iv;
                if (Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    policy$iv = null;
                }
                if (policy$iv == null) {
                    continue;
                } else {
                    TypeSystemContext $this$anySupertype_u24lambda_u243$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv))) {
                        RigidTypeMarker newType$iv = policy$iv.mo2051transformType(state, supertype$iv);
                        if ($this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2410.typeConstructor(newType$iv))) {
                            state.clear();
                            return true;
                        }
                        supertypesDeque.add(newType$iv);
                    }
                }
            }
        }
        state.clear();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:67:0x0153  */
    private final boolean isSubtypeOfForSingleClassifierType(final TypeCheckerState state, RigidTypeMarker subType, final RigidTypeMarker superType) {
        Collection destination$iv$iv;
        boolean z;
        final ArrayList destination$iv;
        RigidTypeMarker it;
        RigidTypeMarker rigidTypeMarkerAsRigidType;
        TypeConstructorMarker superConstructor;
        boolean anyNonOutParameter;
        KotlinTypeMarker type;
        final TypeSystemContext $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421 = state.getTypeSystemContext();
        boolean z2 = true;
        if (RUN_SLOW_ASSERTIONS) {
            if (!($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.isSingleClassifierType(subType) || $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.isIntersection($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.typeConstructor(subType)) || state.isAllowedTypeVariable(subType))) {
                throw new AssertionError("Not singleClassifierType and not intersection subType: " + subType);
            }
            if (!($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.isSingleClassifierType(superType) || state.isAllowedTypeVariable(superType))) {
                throw new AssertionError("Not singleClassifierType superType: " + superType);
            }
        }
        if (!AbstractNullabilityChecker.INSTANCE.isPossibleSubtype(state, subType, superType)) {
            return false;
        }
        Boolean boolCheckSubtypeForIntegerLiteralType = INSTANCE.checkSubtypeForIntegerLiteralType(state, subType, superType);
        if (boolCheckSubtypeForIntegerLiteralType != null) {
            boolean it2 = boolCheckSubtypeForIntegerLiteralType.booleanValue();
            TypeCheckerState.addSubtypeConstraint$default(state, subType, superType, false, 4, null);
            return it2;
        }
        TypeConstructorMarker superConstructor2 = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.typeConstructor(superType);
        if (($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.areEqualTypeConstructors($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.typeConstructor(subType), superConstructor2) && $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.parametersCount(superConstructor2) == 0) || $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.isAnyConstructor($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.typeConstructor(superType))) {
            return true;
        }
        List<RigidTypeMarker> listFindCorrespondingSupertypes = INSTANCE.findCorrespondingSupertypes(state, subType, superConstructor2);
        int i = 10;
        if (listFindCorrespondingSupertypes.size() > 1) {
            TypeSystemContext typeSystemContext = state.getTypeSystemContext();
            TypeSystemInferenceExtensionContext typeSystemInferenceExtensionContext = typeSystemContext instanceof TypeSystemInferenceExtensionContext ? (TypeSystemInferenceExtensionContext) typeSystemContext : null;
            if (typeSystemInferenceExtensionContext != null && typeSystemInferenceExtensionContext.isK2()) {
                List<RigidTypeMarker> $this$mapTo$iv = listFindCorrespondingSupertypes;
                destination$iv = new LinkedHashSet();
                for (Object item$iv : $this$mapTo$iv) {
                    RigidTypeMarker it3 = (RigidTypeMarker) item$iv;
                    RigidTypeMarker rigidTypeMarkerAsRigidType2 = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.asRigidType(state.prepareType(it3));
                    if (rigidTypeMarkerAsRigidType2 == null) {
                        rigidTypeMarkerAsRigidType2 = it3;
                    }
                    destination$iv.add(rigidTypeMarkerAsRigidType2);
                }
                z = true;
            } else {
                List<RigidTypeMarker> $this$map$iv = listFindCorrespondingSupertypes;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    it = (RigidTypeMarker) item$iv$iv;
                    boolean z3 = z2;
                    rigidTypeMarkerAsRigidType = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.asRigidType(state.prepareType(it));
                    if (rigidTypeMarkerAsRigidType == null) {
                        rigidTypeMarkerAsRigidType = it;
                    }
                    destination$iv$iv.add(rigidTypeMarkerAsRigidType);
                    z2 = z3;
                }
                z = z2;
                destination$iv = (List) destination$iv$iv;
            }
        } else {
            List<RigidTypeMarker> $this$map$iv2 = listFindCorrespondingSupertypes;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            while (r16.hasNext()) {
                it = (RigidTypeMarker) item$iv$iv;
                boolean z4 = z2;
                rigidTypeMarkerAsRigidType = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.asRigidType(state.prepareType(it));
                if (rigidTypeMarkerAsRigidType == null) {
                    rigidTypeMarkerAsRigidType = it;
                }
                destination$iv$iv.add(rigidTypeMarkerAsRigidType);
                z2 = z4;
            }
            z = z2;
            destination$iv = (List) destination$iv$iv;
        }
        switch (destination$iv.size()) {
            case 0:
                return INSTANCE.hasNothingSupertype(state, subType);
            case 1:
                return INSTANCE.isSubtypeForSameConstructor(state, $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.asArgumentList((RigidTypeMarker) CollectionsKt.first(destination$iv)), superType);
            default:
                ArgumentList newArguments = new ArgumentList($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.parametersCount(superConstructor2));
                boolean anyNonOutParameter2 = false;
                int index = 0;
                int iParametersCount = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.parametersCount(superConstructor2);
                while (index < iParametersCount) {
                    boolean anyNonOutParameter3 = (anyNonOutParameter2 || $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.getVariance($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.getParameter(superConstructor2, index)) != TypeVariance.OUT) ? z : false;
                    if (anyNonOutParameter3) {
                        superConstructor = superConstructor2;
                        anyNonOutParameter = anyNonOutParameter3;
                    } else {
                        Iterable $this$map$iv3 = destination$iv;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, i));
                        for (Object item$iv$iv2 : $this$map$iv3) {
                            RigidTypeMarker it4 = (RigidTypeMarker) item$iv$iv2;
                            TypeArgumentMarker it5 = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.getArgumentOrNull(it4, index);
                            if (it5 != null) {
                                TypeConstructorMarker superConstructor3 = superConstructor2;
                                boolean anyNonOutParameter4 = anyNonOutParameter3;
                                TypeArgumentMarker typeArgumentMarker = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.getVariance(it5) == TypeVariance.INV ? z : false ? it5 : null;
                                if (typeArgumentMarker != null && (type = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.getType(typeArgumentMarker)) != null) {
                                    destination$iv$iv2.add(type);
                                    anyNonOutParameter3 = anyNonOutParameter4;
                                    superConstructor2 = superConstructor3;
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + it4 + ", subType: " + subType + ", superType: " + superType).toString());
                        }
                        superConstructor = superConstructor2;
                        anyNonOutParameter = anyNonOutParameter3;
                        List allProjections = (List) destination$iv$iv2;
                        TypeArgumentMarker intersection = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.asTypeArgument($this$isSubtypeOfForSingleClassifierType_u24lambda_u2421.intersectTypes(allProjections));
                        newArguments.add(intersection);
                    }
                    index++;
                    anyNonOutParameter2 = anyNonOutParameter;
                    superConstructor2 = superConstructor;
                    i = 10;
                }
                return (anyNonOutParameter2 || !INSTANCE.isSubtypeForSameConstructor(state, newArguments, superType)) ? state.runForkingPoint(new Function1(destination$iv, state, $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421, superType) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$$Lambda$0
                    private final Collection arg$0;
                    private final TypeCheckerState arg$1;
                    private final TypeSystemContext arg$2;
                    private final RigidTypeMarker arg$3;

                    {
                        this.arg$0 = destination$iv;
                        this.arg$1 = state;
                        this.arg$2 = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421;
                        this.arg$3 = superType;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public Object invoke(Object obj) {
                        return AbstractTypeChecker.isSubtypeOfForSingleClassifierType$lambda$21$lambda$20(this.arg$0, this.arg$1, this.arg$2, this.arg$3, (TypeCheckerState.ForkPointContext) obj);
                    }
                }) : z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit isSubtypeOfForSingleClassifierType$lambda$21$lambda$20(Collection $supertypesWithSameConstructor, final TypeCheckerState $state, final TypeSystemContext $this_with, final RigidTypeMarker $superType, TypeCheckerState.ForkPointContext runForkingPoint) {
        Intrinsics.checkNotNullParameter(runForkingPoint, "$this$runForkingPoint");
        Iterator it = $supertypesWithSameConstructor.iterator();
        while (it.hasNext()) {
            final RigidTypeMarker subTypeArguments = (RigidTypeMarker) it.next();
            runForkingPoint.fork(new Function0($state, $this_with, subTypeArguments, $superType) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$$Lambda$1
                private final TypeCheckerState arg$0;
                private final TypeSystemContext arg$1;
                private final RigidTypeMarker arg$2;
                private final RigidTypeMarker arg$3;

                {
                    this.arg$0 = $state;
                    this.arg$1 = $this_with;
                    this.arg$2 = subTypeArguments;
                    this.arg$3 = $superType;
                }

                @Override // kotlin.jvm.functions.Function0
                public Object invoke() {
                    return Boolean.valueOf(AbstractTypeChecker.isSubtypeOfForSingleClassifierType$lambda$21$lambda$20$lambda$19(this.arg$0, this.arg$1, this.arg$2, this.arg$3));
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSubtypeOfForSingleClassifierType$lambda$21$lambda$20$lambda$19(TypeCheckerState $state, TypeSystemContext $this_with, RigidTypeMarker $subTypeArguments, RigidTypeMarker $superType) {
        return INSTANCE.isSubtypeForSameConstructor($state, $this_with.asArgumentList($subTypeArguments), $superType);
    }

    private final boolean isTypeVariableAgainstStarProjectionForSelfType(TypeSystemContext $this$isTypeVariableAgainstStarProjectionForSelfType, KotlinTypeMarker subArgumentType, KotlinTypeMarker superArgumentType, TypeConstructorMarker selfConstructor) {
        TypeParameterMarker typeParameter;
        RigidTypeMarker simpleSubArgumentType = $this$isTypeVariableAgainstStarProjectionForSelfType.asRigidType(subArgumentType);
        if (!(simpleSubArgumentType instanceof CapturedTypeMarker) || $this$isTypeVariableAgainstStarProjectionForSelfType.isOldCapturedType((CapturedTypeMarker) simpleSubArgumentType) || !$this$isTypeVariableAgainstStarProjectionForSelfType.isStarProjection($this$isTypeVariableAgainstStarProjectionForSelfType.projection($this$isTypeVariableAgainstStarProjectionForSelfType.typeConstructor((CapturedTypeMarker) simpleSubArgumentType))) || $this$isTypeVariableAgainstStarProjectionForSelfType.captureStatus((CapturedTypeMarker) simpleSubArgumentType) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = $this$isTypeVariableAgainstStarProjectionForSelfType.typeConstructor(superArgumentType);
        TypeVariableTypeConstructorMarker typeVariableConstructor = typeConstructorMarkerTypeConstructor instanceof TypeVariableTypeConstructorMarker ? (TypeVariableTypeConstructorMarker) typeConstructorMarkerTypeConstructor : null;
        return (typeVariableConstructor == null || (typeParameter = $this$isTypeVariableAgainstStarProjectionForSelfType.getTypeParameter(typeVariableConstructor)) == null || !$this$isTypeVariableAgainstStarProjectionForSelfType.hasRecursiveBounds(typeParameter, selfConstructor)) ? false : true;
    }

    public final boolean isSubtypeForSameConstructor(TypeCheckerState $this$isSubtypeForSameConstructor, TypeArgumentListMarker capturedSubArguments, RigidTypeMarker superType) {
        boolean z;
        TypeCheckerState this_$iv;
        boolean correctArgument;
        TypeArgumentListMarker capturedSubArguments2 = capturedSubArguments;
        Intrinsics.checkNotNullParameter($this$isSubtypeForSameConstructor, "<this>");
        Intrinsics.checkNotNullParameter(capturedSubArguments2, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(superType, "superType");
        TypeSystemContext $this$isSubtypeForSameConstructor_u24lambda_u2425 = $this$isSubtypeForSameConstructor.getTypeSystemContext();
        TypeConstructorMarker superTypeConstructor = $this$isSubtypeForSameConstructor_u24lambda_u2425.typeConstructor(superType);
        int argumentsCount = $this$isSubtypeForSameConstructor_u24lambda_u2425.size(capturedSubArguments2);
        int parametersCount = $this$isSubtypeForSameConstructor_u24lambda_u2425.parametersCount(superTypeConstructor);
        if (argumentsCount != parametersCount || argumentsCount != $this$isSubtypeForSameConstructor_u24lambda_u2425.argumentsCount(superType)) {
            return false;
        }
        int index = 0;
        while (index < parametersCount) {
            TypeArgumentMarker superProjection = $this$isSubtypeForSameConstructor_u24lambda_u2425.getArgument(superType, index);
            KotlinTypeMarker superArgumentType = $this$isSubtypeForSameConstructor_u24lambda_u2425.getType(superProjection);
            if (superArgumentType != null) {
                TypeArgumentMarker it = $this$isSubtypeForSameConstructor_u24lambda_u2425.get(capturedSubArguments2, index);
                if (!($this$isSubtypeForSameConstructor_u24lambda_u2425.getVariance(it) == TypeVariance.INV)) {
                    throw new AssertionError("Incorrect sub argument: " + it);
                }
                KotlinTypeMarker subArgumentType = $this$isSubtypeForSameConstructor_u24lambda_u2425.getType(it);
                Intrinsics.checkNotNull(subArgumentType);
                TypeVariance variance = INSTANCE.effectiveVariance($this$isSubtypeForSameConstructor_u24lambda_u2425.getVariance($this$isSubtypeForSameConstructor_u24lambda_u2425.getParameter(superTypeConstructor, index)), $this$isSubtypeForSameConstructor_u24lambda_u2425.getVariance(superProjection));
                if (variance == null) {
                    return $this$isSubtypeForSameConstructor.isErrorTypeEqualsToAnything();
                }
                if (variance == TypeVariance.INV) {
                    z = INSTANCE.isTypeVariableAgainstStarProjectionForSelfType($this$isSubtypeForSameConstructor_u24lambda_u2425, subArgumentType, superArgumentType, superTypeConstructor) || INSTANCE.isTypeVariableAgainstStarProjectionForSelfType($this$isSubtypeForSameConstructor_u24lambda_u2425, superArgumentType, subArgumentType, superTypeConstructor);
                } else {
                    z = false;
                }
                boolean isTypeVariableAgainstStarProjectionForSelfType = z;
                if (isTypeVariableAgainstStarProjectionForSelfType) {
                    continue;
                } else if ($this$isSubtypeForSameConstructor.argumentsDepth <= 100) {
                    $this$isSubtypeForSameConstructor.argumentsDepth++;
                    switch (WhenMappings.$EnumSwitchMapping$0[variance.ordinal()]) {
                        case 1:
                            this_$iv = $this$isSubtypeForSameConstructor;
                            correctArgument = INSTANCE.equalTypes($this$isSubtypeForSameConstructor, subArgumentType, superArgumentType);
                            break;
                        case 2:
                            this_$iv = $this$isSubtypeForSameConstructor;
                            correctArgument = isSubtypeOf$default(INSTANCE, $this$isSubtypeForSameConstructor, subArgumentType, superArgumentType, false, 8, null);
                            break;
                        case 3:
                            this_$iv = $this$isSubtypeForSameConstructor;
                            correctArgument = isSubtypeOf$default(INSTANCE, $this$isSubtypeForSameConstructor, superArgumentType, subArgumentType, false, 8, null);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    this_$iv.argumentsDepth--;
                    if (!correctArgument) {
                        return false;
                    }
                } else {
                    throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + subArgumentType).toString());
                }
            }
            index++;
            capturedSubArguments2 = capturedSubArguments;
        }
        return true;
    }

    private final boolean isCommonDenotableType(TypeSystemContext $this$isCommonDenotableType, KotlinTypeMarker type) {
        return (!$this$isCommonDenotableType.isDenotable($this$isCommonDenotableType.typeConstructor(type)) || $this$isCommonDenotableType.isDynamic(type) || $this$isCommonDenotableType.isDefinitelyNotNullType(type) || $this$isCommonDenotableType.isNotNullTypeParameter(type) || $this$isCommonDenotableType.isFlexibleWithDifferentTypeConstructors(type)) ? false : true;
    }

    public final TypeVariance effectiveVariance(TypeVariance declared, TypeVariance useSite) {
        Intrinsics.checkNotNullParameter(declared, "declared");
        Intrinsics.checkNotNullParameter(useSite, "useSite");
        if (declared == TypeVariance.INV) {
            return useSite;
        }
        if (useSite == TypeVariance.INV || declared == useSite) {
            return declared;
        }
        return null;
    }

    private final boolean isStubTypeSubtypeOfAnother(TypeSystemContext $this$isStubTypeSubtypeOfAnother, RigidTypeMarker a, RigidTypeMarker b) {
        if ($this$isStubTypeSubtypeOfAnother.typeConstructor(a) != $this$isStubTypeSubtypeOfAnother.typeConstructor(b)) {
            return false;
        }
        if ($this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(a) || !$this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(b)) {
            return !$this$isStubTypeSubtypeOfAnother.isMarkedNullable(a) || $this$isStubTypeSubtypeOfAnother.isMarkedNullable(b);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    private final Boolean checkSubtypeForSpecialCases(TypeCheckerState state, RigidTypeMarker subType, RigidTypeMarker superType) {
        TypeParameterMarker typeParameter;
        KotlinTypeMarker it;
        KotlinTypeMarker kotlinTypeMarkerMakeDefinitelyNotNullOrNotNull;
        TypeSystemContext $this$checkSubtypeForSpecialCases_u24lambda_u2429 = state.getTypeSystemContext();
        boolean z = false;
        if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isError(subType) || $this$checkSubtypeForSpecialCases_u24lambda_u2429.isError(superType)) {
            if (state.isErrorTypeEqualsToAnything()) {
                return true;
            }
            if (!$this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(subType) || $this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(superType)) {
                return Boolean.valueOf(AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes($this$checkSubtypeForSpecialCases_u24lambda_u2429, $this$checkSubtypeForSpecialCases_u24lambda_u2429.withNullability(subType, false), $this$checkSubtypeForSpecialCases_u24lambda_u2429.withNullability(superType, false)));
            }
            return false;
        }
        if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubTypeForBuilderInference(subType) && $this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubTypeForBuilderInference(superType)) {
            return Boolean.valueOf(INSTANCE.isStubTypeSubtypeOfAnother($this$checkSubtypeForSpecialCases_u24lambda_u2429, subType, superType) || state.isStubTypeEqualsToAnything());
        }
        if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubType(subType) || $this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubType(superType)) {
            return Boolean.valueOf(state.isStubTypeEqualsToAnything());
        }
        CapturedTypeMarker superTypeCaptured = $this$checkSubtypeForSpecialCases_u24lambda_u2429.asCapturedTypeUnwrappingDnn(superType);
        KotlinTypeMarker lowerType = superTypeCaptured != null ? $this$checkSubtypeForSpecialCases_u24lambda_u2429.lowerType(superTypeCaptured) : null;
        if (superTypeCaptured != null && lowerType != null) {
            if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(superType)) {
                kotlinTypeMarkerMakeDefinitelyNotNullOrNotNull = $this$checkSubtypeForSpecialCases_u24lambda_u2429.withNullability(lowerType, true);
            } else {
                kotlinTypeMarkerMakeDefinitelyNotNullOrNotNull = $this$checkSubtypeForSpecialCases_u24lambda_u2429.isDefinitelyNotNullType(superType) ? $this$checkSubtypeForSpecialCases_u24lambda_u2429.makeDefinitelyNotNullOrNotNull(lowerType) : lowerType;
            }
            KotlinTypeMarker nullableLowerType = kotlinTypeMarkerMakeDefinitelyNotNullOrNotNull;
            switch (WhenMappings.$EnumSwitchMapping$1[state.getLowerCapturedTypePolicy(subType, superTypeCaptured).ordinal()]) {
                case 1:
                    return Boolean.valueOf(isSubtypeOf$default(INSTANCE, state, subType, nullableLowerType, false, 8, null));
                case 2:
                    if (isSubtypeOf$default(INSTANCE, state, subType, nullableLowerType, false, 8, null)) {
                        return true;
                    }
                    break;
                case 3:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        TypeConstructorMarker superTypeConstructor = $this$checkSubtypeForSpecialCases_u24lambda_u2429.typeConstructor(superType);
        if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isIntersection(superTypeConstructor)) {
            if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(superType)) {
                throw new AssertionError("Intersection type should not be marked nullable!: " + superType);
            }
            Iterable $this$all$iv = $this$checkSubtypeForSpecialCases_u24lambda_u2429.supertypes(superTypeConstructor);
            if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
                z = true;
            } else {
                for (Object element$iv : $this$all$iv) {
                    KotlinTypeMarker it2 = (KotlinTypeMarker) element$iv;
                    if (!isSubtypeOf$default(INSTANCE, state, subType, it2, false, 8, null)) {
                    }
                }
                z = true;
            }
            return Boolean.valueOf(z);
        }
        TypeConstructorMarker subTypeConstructor = $this$checkSubtypeForSpecialCases_u24lambda_u2429.typeConstructor(subType);
        if (subType instanceof CapturedTypeMarker) {
            typeParameter = INSTANCE.getTypeParameterForArgumentInBaseIfItEqualToTarget(state.getTypeSystemContext(), superType, subType);
            if (typeParameter == null && $this$checkSubtypeForSpecialCases_u24lambda_u2429.hasRecursiveBounds(typeParameter, $this$checkSubtypeForSpecialCases_u24lambda_u2429.typeConstructor(superType))) {
                return true;
            }
        } else if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isIntersection(subTypeConstructor)) {
            Iterable $this$all$iv2 = $this$checkSubtypeForSpecialCases_u24lambda_u2429.supertypes(subTypeConstructor);
            if (($this$all$iv2 instanceof Collection) && ((Collection) $this$all$iv2).isEmpty()) {
                z = true;
            } else {
                Iterator it3 = $this$all$iv2.iterator();
                do {
                    if (it3.hasNext()) {
                        Object element$iv2 = it3.next();
                        it = (KotlinTypeMarker) element$iv2;
                    } else {
                        z = true;
                    }
                } while (it instanceof CapturedTypeMarker);
            }
            if (z) {
                typeParameter = INSTANCE.getTypeParameterForArgumentInBaseIfItEqualToTarget(state.getTypeSystemContext(), superType, subType);
                if (typeParameter == null) {
                }
            }
        }
        return null;
    }

    private final TypeParameterMarker getTypeParameterForArgumentInBaseIfItEqualToTarget(TypeSystemContext $this$getTypeParameterForArgumentInBaseIfItEqualToTarget, KotlinTypeMarker baseType, KotlinTypeMarker targetType) {
        KotlinTypeMarker typeArgument;
        int i = 0;
        int iArgumentsCount = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.argumentsCount(baseType);
        while (true) {
            if (i >= iArgumentsCount) {
                return null;
            }
            TypeArgumentMarker it = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.getArgument(baseType, i);
            TypeArgumentMarker typeArgumentMarker = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isStarProjection(it) ? null : it;
            if (typeArgumentMarker != null && (typeArgument = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.getType(typeArgumentMarker)) != null) {
                boolean areBothTypesCaptured = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isCapturedType($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.lowerBoundIfFlexible(typeArgument)) && $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isCapturedType($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.lowerBoundIfFlexible(targetType));
                if (Intrinsics.areEqual(typeArgument, targetType) || (areBothTypesCaptured && Intrinsics.areEqual($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.typeConstructor(typeArgument), $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.typeConstructor(targetType)))) {
                    return $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.getParameter($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.typeConstructor(baseType), i);
                }
                TypeParameterMarker it2 = getTypeParameterForArgumentInBaseIfItEqualToTarget($this$getTypeParameterForArgumentInBaseIfItEqualToTarget, typeArgument, targetType);
                if (it2 != null) {
                    return it2;
                }
            }
            i++;
        }
    }

    private final List<RigidTypeMarker> collectAllSupertypesWithGivenTypeConstructor(TypeCheckerState state, RigidTypeMarker subType, TypeConstructorMarker superConstructor) {
        TypeCheckerState.SupertypesPolicy.LowerIfFlexible policy$iv;
        TypeSystemContext $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435 = state.getTypeSystemContext();
        List<SimpleTypeMarker> listFastCorrespondingSupertypes = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.fastCorrespondingSupertypes(subType, superConstructor);
        if (listFastCorrespondingSupertypes != null) {
            return listFastCorrespondingSupertypes;
        }
        if (!$this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.isClassTypeConstructor(superConstructor) && $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.isClassType(subType)) {
            return CollectionsKt.emptyList();
        }
        if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.isCommonFinalClassConstructor(superConstructor)) {
            if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.typeConstructor(subType), superConstructor)) {
                RigidTypeMarker rigidTypeMarkerCaptureFromArguments = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.captureFromArguments(subType, CaptureStatus.FOR_SUBTYPING);
                if (rigidTypeMarkerCaptureFromArguments == null) {
                    rigidTypeMarkerCaptureFromArguments = subType;
                }
                return CollectionsKt.listOf(rigidTypeMarkerCaptureFromArguments);
            }
            return CollectionsKt.emptyList();
        }
        List result = new SmartList();
        state.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(subType);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker current$iv = supertypesDeque.pop();
            Intrinsics.checkNotNull(current$iv);
            if (supertypesSet.add(current$iv)) {
                RigidTypeMarker current = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.captureFromArguments(current$iv, CaptureStatus.FOR_SUBTYPING);
                if (current == null) {
                    current = current$iv;
                }
                if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.typeConstructor(current), superConstructor)) {
                    result.add(current);
                    policy$iv = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                } else if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.argumentsCount(current) == 0) {
                    policy$iv = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                } else {
                    policy$iv = state.getTypeSystemContext().substitutionSupertypePolicy(current);
                }
                TypeCheckerState.SupertypesPolicy it$iv = policy$iv;
                if (Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    policy$iv = null;
                }
                if (policy$iv != null) {
                    TypeSystemContext $this$anySupertype_u24lambda_u243$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv))) {
                        RigidTypeMarker newType$iv = policy$iv.mo2051transformType(state, supertype$iv);
                        supertypesDeque.add(newType$iv);
                    }
                }
            }
        }
        state.clear();
        return result;
    }

    private final List<RigidTypeMarker> collectAndFilter(TypeCheckerState state, RigidTypeMarker classType, TypeConstructorMarker constructor) {
        return selectOnlyPureKotlinSupertypes(state, collectAllSupertypesWithGivenTypeConstructor(state, classType, constructor));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<RigidTypeMarker> selectOnlyPureKotlinSupertypes(TypeCheckerState state, List<? extends RigidTypeMarker> list) {
        Iterable $this$filter$iv;
        TypeSystemContext $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 = state.getTypeSystemContext();
        int i = 0;
        if (list.size() < 2) {
            return list;
        }
        List<? extends RigidTypeMarker> $this$filter$iv2 = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            RigidTypeMarker it = (RigidTypeMarker) element$iv$iv;
            TypeArgumentListMarker $this$all$iv = $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438.asArgumentList(it);
            int size = $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438.size($this$all$iv);
            boolean z = false;
            int i2 = i;
            int index$iv = 0;
            while (true) {
                if (index$iv < size) {
                    int i3 = index$iv;
                    $this$filter$iv = $this$filter$iv2;
                    TypeArgumentMarker it2 = $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438.get($this$all$iv, index$iv);
                    KotlinTypeMarker type = $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438.getType(it2);
                    if (!((type != null ? $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438.asFlexibleType(type) : null) == null)) {
                        break;
                    }
                    index$iv = i3 + 1;
                    $this$filter$iv2 = $this$filter$iv;
                } else {
                    $this$filter$iv = $this$filter$iv2;
                    z = true;
                    break;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            i = i2;
            $this$filter$iv2 = $this$filter$iv;
        }
        List allPureSupertypes = (List) destination$iv$iv;
        return !allPureSupertypes.isEmpty() ? allPureSupertypes : list;
    }

    public final List<RigidTypeMarker> findCorrespondingSupertypes(TypeCheckerState state, RigidTypeMarker subType, TypeConstructorMarker superConstructor) {
        TypeCheckerState.SupertypesPolicy.LowerIfFlexible policy$iv;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superConstructor, "superConstructor");
        TypeSystemContext $this$findCorrespondingSupertypes_u24lambda_u2442 = state.getTypeSystemContext();
        if ($this$findCorrespondingSupertypes_u24lambda_u2442.isClassType(subType)) {
            return INSTANCE.collectAndFilter(state, subType, superConstructor);
        }
        if (!$this$findCorrespondingSupertypes_u24lambda_u2442.isClassTypeConstructor(superConstructor) && !$this$findCorrespondingSupertypes_u24lambda_u2442.isIntegerLiteralTypeConstructor(superConstructor)) {
            return INSTANCE.collectAllSupertypesWithGivenTypeConstructor(state, subType, superConstructor);
        }
        SmartList classTypeSupertypes = new SmartList();
        state.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(subType);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker current$iv = supertypesDeque.pop();
            Intrinsics.checkNotNull(current$iv);
            if (supertypesSet.add(current$iv)) {
                if ($this$findCorrespondingSupertypes_u24lambda_u2442.isClassType(current$iv)) {
                    classTypeSupertypes.add(current$iv);
                    policy$iv = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                } else {
                    policy$iv = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                }
                TypeCheckerState.SupertypesPolicy it$iv = policy$iv;
                if (Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    policy$iv = null;
                }
                if (policy$iv != null) {
                    TypeSystemContext $this$anySupertype_u24lambda_u243$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv))) {
                        RigidTypeMarker newType$iv = policy$iv.mo2051transformType(state, supertype$iv);
                        supertypesDeque.add(newType$iv);
                    }
                }
            }
        }
        state.clear();
        SmartList $this$flatMap$iv = classTypeSupertypes;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            RigidTypeMarker it = (RigidTypeMarker) element$iv$iv;
            AbstractTypeChecker abstractTypeChecker = INSTANCE;
            Intrinsics.checkNotNull(it);
            Iterable list$iv$iv = abstractTypeChecker.collectAndFilter(state, it, superConstructor);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return (List) destination$iv$iv;
    }
}
