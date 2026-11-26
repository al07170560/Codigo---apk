package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class AbstractNullabilityChecker {
    public static final AbstractNullabilityChecker INSTANCE = new AbstractNullabilityChecker();

    private AbstractNullabilityChecker() {
    }

    public final boolean isPossibleSubtype(TypeCheckerState state, RigidTypeMarker subType, RigidTypeMarker superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return runIsPossibleSubtype(state, subType, superType);
    }

    private final boolean runIsPossibleSubtype(TypeCheckerState state, RigidTypeMarker subType, RigidTypeMarker superType) {
        TypeSystemContext $this$runIsPossibleSubtype_u24lambda_u243 = state.getTypeSystemContext();
        if (AbstractTypeChecker.RUN_SLOW_ASSERTIONS) {
            if (!($this$runIsPossibleSubtype_u24lambda_u243.isSingleClassifierType(subType) || $this$runIsPossibleSubtype_u24lambda_u243.isIntersection($this$runIsPossibleSubtype_u24lambda_u243.typeConstructor(subType)) || state.isAllowedTypeVariable(subType))) {
                throw new AssertionError("Not singleClassifierType and not intersection subType: " + subType);
            }
            if (!($this$runIsPossibleSubtype_u24lambda_u243.isSingleClassifierType(superType) || state.isAllowedTypeVariable(superType))) {
                throw new AssertionError("Not singleClassifierType superType: " + superType);
            }
        }
        if ($this$runIsPossibleSubtype_u24lambda_u243.isMarkedNullable(superType) || $this$runIsPossibleSubtype_u24lambda_u243.isDefinitelyNotNullType(subType) || $this$runIsPossibleSubtype_u24lambda_u243.isNotNullTypeParameter(subType)) {
            return true;
        }
        if (((subType instanceof CapturedTypeMarker) && $this$runIsPossibleSubtype_u24lambda_u243.isProjectionNotNull((CapturedTypeMarker) subType)) || INSTANCE.hasNotNullSupertype(state, subType, TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE)) {
            return true;
        }
        if ($this$runIsPossibleSubtype_u24lambda_u243.isDefinitelyNotNullType(superType) || INSTANCE.hasNotNullSupertype(state, superType, TypeCheckerState.SupertypesPolicy.UpperIfFlexible.INSTANCE) || $this$runIsPossibleSubtype_u24lambda_u243.isClassType(subType)) {
            return false;
        }
        return INSTANCE.hasPathByNotMarkedNullableNodes(state, subType, $this$runIsPossibleSubtype_u24lambda_u243.typeConstructor(superType));
    }

    public final boolean hasNotNullSupertype(TypeCheckerState $this$hasNotNullSupertype, RigidTypeMarker type, TypeCheckerState.SupertypesPolicy supertypesPolicy) {
        Intrinsics.checkNotNullParameter($this$hasNotNullSupertype, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        TypeSystemContext $this$hasNotNullSupertype_u24lambda_u246 = $this$hasNotNullSupertype.getTypeSystemContext();
        if (($this$hasNotNullSupertype_u24lambda_u246.isClassType(type) && !$this$hasNotNullSupertype_u24lambda_u246.isMarkedNullable(type)) || $this$hasNotNullSupertype_u24lambda_u246.isDefinitelyNotNullType(type)) {
            return true;
        }
        $this$hasNotNullSupertype.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = $this$hasNotNullSupertype.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = $this$hasNotNullSupertype.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(type);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker current$iv = supertypesDeque.pop();
            Intrinsics.checkNotNull(current$iv);
            if (supertypesSet.add(current$iv)) {
                TypeCheckerState.SupertypesPolicy.None policy$iv = $this$hasNotNullSupertype_u24lambda_u246.isMarkedNullable(current$iv) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : supertypesPolicy;
                TypeCheckerState.SupertypesPolicy it$iv = policy$iv;
                if (Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    policy$iv = null;
                }
                if (policy$iv == null) {
                    continue;
                } else {
                    TypeSystemContext $this$anySupertype_u24lambda_u243$iv = $this$hasNotNullSupertype.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv))) {
                        RigidTypeMarker newType$iv = policy$iv.mo2051transformType($this$hasNotNullSupertype, supertype$iv);
                        if (($this$hasNotNullSupertype_u24lambda_u246.isClassType(newType$iv) && !$this$hasNotNullSupertype_u24lambda_u246.isMarkedNullable(newType$iv)) || $this$hasNotNullSupertype_u24lambda_u246.isDefinitelyNotNullType(newType$iv)) {
                            $this$hasNotNullSupertype.clear();
                            return true;
                        }
                        supertypesDeque.add(newType$iv);
                    }
                }
            }
        }
        $this$hasNotNullSupertype.clear();
        return false;
    }

    public final boolean hasPathByNotMarkedNullableNodes(TypeCheckerState state, RigidTypeMarker start, TypeConstructorMarker end) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        TypeSystemContext $this$hasPathByNotMarkedNullableNodes_u24lambda_u249 = state.getTypeSystemContext();
        if (INSTANCE.isApplicableAsEndNode(state, start, end)) {
            return true;
        }
        state.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(start);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker current$iv = supertypesDeque.pop();
            Intrinsics.checkNotNull(current$iv);
            if (supertypesSet.add(current$iv)) {
                TypeCheckerState.SupertypesPolicy policy$iv = $this$hasPathByNotMarkedNullableNodes_u24lambda_u249.isMarkedNullable(current$iv) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                if (Intrinsics.areEqual(policy$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    policy$iv = null;
                }
                if (policy$iv == null) {
                    continue;
                } else {
                    TypeSystemContext $this$anySupertype_u24lambda_u243$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv))) {
                        RigidTypeMarker newType$iv = policy$iv.mo2051transformType(state, supertype$iv);
                        if (INSTANCE.isApplicableAsEndNode(state, newType$iv, end)) {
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

    private final boolean isApplicableAsEndNode(TypeCheckerState state, RigidTypeMarker type, TypeConstructorMarker end) {
        TypeSystemContext $this$isApplicableAsEndNode_u24lambda_u2410 = state.getTypeSystemContext();
        if ($this$isApplicableAsEndNode_u24lambda_u2410.isNothing(type)) {
            return true;
        }
        if ($this$isApplicableAsEndNode_u24lambda_u2410.isMarkedNullable(type)) {
            return false;
        }
        if (state.isStubTypeEqualsToAnything() && $this$isApplicableAsEndNode_u24lambda_u2410.isStubType(type)) {
            return true;
        }
        return $this$isApplicableAsEndNode_u24lambda_u2410.areEqualTypeConstructors($this$isApplicableAsEndNode_u24lambda_u2410.typeConstructor(type), end);
    }
}
