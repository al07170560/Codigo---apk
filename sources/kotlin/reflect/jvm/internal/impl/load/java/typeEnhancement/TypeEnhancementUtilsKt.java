package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: compiled from: typeEnhancementUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class TypeEnhancementUtilsKt {
    private static final <T> T select(Set<? extends T> set, T t, T t2, T t3, boolean z) {
        Set<? extends T> set2;
        T t4;
        if (z) {
            if (set.contains(t)) {
                t4 = t;
            } else {
                t4 = set.contains(t2) ? t2 : null;
            }
            if (Intrinsics.areEqual(t4, t) && Intrinsics.areEqual(t3, t2)) {
                return null;
            }
            return t3 == null ? t4 : t3;
        }
        if (t3 == null || (set2 = CollectionsKt.toSet(SetsKt.plus(set, t3))) == null) {
            set2 = set;
        }
        return (T) CollectionsKt.singleOrNull(set2);
    }

    private static final NullabilityQualifier select(Set<? extends NullabilityQualifier> set, NullabilityQualifier own, boolean isCovariant) {
        if (own == NullabilityQualifier.FORCE_FLEXIBILITY) {
            return NullabilityQualifier.FORCE_FLEXIBILITY;
        }
        return (NullabilityQualifier) select(set, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, own, isCovariant);
    }

    private static final NullabilityQualifier getNullabilityForErrors(JavaTypeQualifiers $this$nullabilityForErrors) {
        if ($this$nullabilityForErrors.isNullabilityQualifierForWarning()) {
            return null;
        }
        return $this$nullabilityForErrors.getNullability();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0144  */
    public static final JavaTypeQualifiers computeQualifiersForOverride(JavaTypeQualifiers $this$computeQualifiersForOverride, Collection<JavaTypeQualifiers> superQualifiers, boolean isCovariant, boolean isForVarargParameter, boolean ignoreDeclarationNullabilityAnnotations) {
        NullabilityQualifier newNullability;
        boolean z;
        Intrinsics.checkNotNullParameter($this$computeQualifiersForOverride, "<this>");
        Intrinsics.checkNotNullParameter(superQualifiers, "superQualifiers");
        Collection<JavaTypeQualifiers> $this$mapNotNull$iv = superQualifiers;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            JavaTypeQualifiers it = (JavaTypeQualifiers) element$iv$iv$iv;
            NullabilityQualifier nullabilityForErrors = getNullabilityForErrors(it);
            if (nullabilityForErrors != null) {
                destination$iv$iv.add(nullabilityForErrors);
            }
        }
        NullabilityQualifier newNullabilityForErrors = select(CollectionsKt.toSet((List) destination$iv$iv), getNullabilityForErrors($this$computeQualifiersForOverride), isCovariant);
        if (newNullabilityForErrors == null) {
            Collection<JavaTypeQualifiers> $this$mapNotNull$iv2 = superQualifiers;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                JavaTypeQualifiers it2 = (JavaTypeQualifiers) element$iv$iv$iv2;
                NullabilityQualifier nullability = it2.getNullability();
                if (nullability != null) {
                    destination$iv$iv2.add(nullability);
                }
            }
            newNullability = select(CollectionsKt.toSet((List) destination$iv$iv2), $this$computeQualifiersForOverride.getNullability(), isCovariant);
        } else {
            newNullability = newNullabilityForErrors;
        }
        Collection<JavaTypeQualifiers> $this$mapNotNull$iv3 = superQualifiers;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv3 : $this$mapNotNull$iv3) {
            JavaTypeQualifiers it3 = (JavaTypeQualifiers) element$iv$iv$iv3;
            MutabilityQualifier mutability = it3.getMutability();
            if (mutability != null) {
                destination$iv$iv3.add(mutability);
            }
        }
        MutabilityQualifier newMutability = (MutabilityQualifier) select(CollectionsKt.toSet((List) destination$iv$iv3), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, $this$computeQualifiersForOverride.getMutability(), isCovariant);
        NullabilityQualifier realNullability = null;
        boolean definitelyNotNull = true;
        if (newNullability != null) {
            NullabilityQualifier it4 = newNullability;
            if (!(ignoreDeclarationNullabilityAnnotations || (isForVarargParameter && it4 == NullabilityQualifier.NULLABLE))) {
                realNullability = newNullability;
            }
        }
        boolean isForWarning = realNullability != null && newNullabilityForErrors == null;
        if (realNullability != NullabilityQualifier.NOT_NULL) {
            definitelyNotNull = false;
        } else if (!isDefinitelyNotNullAndSameSeverity($this$computeQualifiersForOverride, isForWarning)) {
            Collection<JavaTypeQualifiers> $this$any$iv = superQualifiers;
            if (!$this$any$iv.isEmpty()) {
                Iterator it5 = $this$any$iv.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it5.next();
                    JavaTypeQualifiers it6 = (JavaTypeQualifiers) element$iv;
                    if (isDefinitelyNotNullAndSameSeverity(it6, isForWarning)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                definitelyNotNull = false;
            }
        }
        return new JavaTypeQualifiers(realNullability, newMutability, definitelyNotNull, isForWarning);
    }

    private static final boolean isDefinitelyNotNullAndSameSeverity(JavaTypeQualifiers $this$isDefinitelyNotNullAndSameSeverity, boolean isForWarning) {
        return $this$isDefinitelyNotNullAndSameSeverity.isNullabilityQualifierForWarning() == isForWarning && $this$isDefinitelyNotNullAndSameSeverity.getDefinitelyNotNull();
    }

    public static final boolean hasEnhancedNullability(TypeSystemCommonBackendContext $this$hasEnhancedNullability, KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter($this$hasEnhancedNullability, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return $this$hasEnhancedNullability.hasAnnotation(type, ENHANCED_NULLABILITY_ANNOTATION);
    }
}
