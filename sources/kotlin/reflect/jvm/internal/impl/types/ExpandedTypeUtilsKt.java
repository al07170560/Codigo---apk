package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

/* JADX INFO: compiled from: expandedTypeUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ExpandedTypeUtilsKt {
    public static final KotlinTypeMarker computeExpandedTypeForInlineClass(TypeSystemCommonBackendContext $this$computeExpandedTypeForInlineClass, KotlinTypeMarker inlineClassType) {
        Intrinsics.checkNotNullParameter($this$computeExpandedTypeForInlineClass, "<this>");
        Intrinsics.checkNotNullParameter(inlineClassType, "inlineClassType");
        return computeExpandedTypeInner($this$computeExpandedTypeForInlineClass, inlineClassType, new HashSet());
    }

    private static final KotlinTypeMarker computeExpandedTypeInner(TypeSystemCommonBackendContext $this$computeExpandedTypeInner, KotlinTypeMarker kotlinType, HashSet<TypeConstructorMarker> hashSet) {
        KotlinTypeMarker expandedUnderlyingType;
        KotlinTypeMarker kotlinTypeMarkerMakeNullable;
        TypeConstructorMarker classifier = $this$computeExpandedTypeInner.typeConstructor(kotlinType);
        if (!hashSet.add(classifier)) {
            return null;
        }
        TypeParameterMarker typeParameter = $this$computeExpandedTypeInner.getTypeParameterClassifier(classifier);
        if (typeParameter != null) {
            KotlinTypeMarker upperBound = $this$computeExpandedTypeInner.getRepresentativeUpperBound(typeParameter);
            KotlinTypeMarker expandedUpperBound = computeExpandedTypeInner($this$computeExpandedTypeInner, upperBound, hashSet);
            if (expandedUpperBound == null) {
                return null;
            }
            boolean upperBoundIsPrimitiveOrInlineClass = $this$computeExpandedTypeInner.isInlineClass($this$computeExpandedTypeInner.typeConstructor(upperBound)) || ((upperBound instanceof SimpleTypeMarker) && $this$computeExpandedTypeInner.isPrimitiveType((SimpleTypeMarker) upperBound));
            if ((expandedUpperBound instanceof SimpleTypeMarker) && $this$computeExpandedTypeInner.isPrimitiveType((SimpleTypeMarker) expandedUpperBound) && $this$computeExpandedTypeInner.isNullableType(kotlinType) && upperBoundIsPrimitiveOrInlineClass) {
                kotlinTypeMarkerMakeNullable = $this$computeExpandedTypeInner.makeNullable(upperBound);
            } else if ($this$computeExpandedTypeInner.isNullableType(expandedUpperBound) || !$this$computeExpandedTypeInner.isMarkedNullable(kotlinType)) {
                kotlinTypeMarkerMakeNullable = expandedUpperBound;
            } else {
                kotlinTypeMarkerMakeNullable = $this$computeExpandedTypeInner.makeNullable(expandedUpperBound);
            }
            return kotlinTypeMarkerMakeNullable;
        }
        if ($this$computeExpandedTypeInner.isInlineClass(classifier)) {
            KotlinTypeMarker underlyingType = $this$computeExpandedTypeInner.getUnsubstitutedUnderlyingType(kotlinType);
            if (underlyingType == null || (expandedUnderlyingType = computeExpandedTypeInner($this$computeExpandedTypeInner, underlyingType, hashSet)) == null) {
                return null;
            }
            if (!$this$computeExpandedTypeInner.isNullableType(kotlinType)) {
                return expandedUnderlyingType;
            }
            if (!$this$computeExpandedTypeInner.isNullableType(expandedUnderlyingType) && (!(expandedUnderlyingType instanceof SimpleTypeMarker) || !$this$computeExpandedTypeInner.isPrimitiveType((SimpleTypeMarker) expandedUnderlyingType))) {
                return $this$computeExpandedTypeInner.makeNullable(expandedUnderlyingType);
            }
        }
        return kotlinType;
    }
}
