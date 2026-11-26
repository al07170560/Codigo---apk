package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* JADX INFO: compiled from: AbstractSignatureParts.kt */
/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractSignatureParts<TAnnotation> {
    public abstract boolean forceWarning(TAnnotation tannotation, KotlinTypeMarker kotlinTypeMarker);

    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> getAnnotationTypeQualifierResolver();

    public abstract Iterable<TAnnotation> getAnnotations(KotlinTypeMarker kotlinTypeMarker);

    public abstract Iterable<TAnnotation> getContainerAnnotations();

    public abstract AnnotationQualifierApplicabilityType getContainerApplicabilityType();

    public abstract JavaTypeQualifiersByElementType getContainerDefaultTypeQualifiers();

    public abstract boolean getContainerIsVarargParameter();

    protected abstract NullabilityQualifierWithMigrationStatus getDefaultNullability(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, JavaDefaultQualifiers javaDefaultQualifiers);

    public abstract boolean getEnableImprovementsInStrictMode();

    public abstract KotlinTypeMarker getEnhancedForWarnings(KotlinTypeMarker kotlinTypeMarker);

    public abstract FqNameUnsafe getFqNameUnsafe(KotlinTypeMarker kotlinTypeMarker);

    public abstract boolean getSkipRawTypeArguments();

    public abstract TypeSystemContext getTypeSystem();

    public abstract boolean isArrayOrPrimitiveArray(KotlinTypeMarker kotlinTypeMarker);

    public abstract boolean isCovariant();

    public abstract boolean isEqual(KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2);

    public abstract boolean isFromJava(TypeParameterMarker typeParameterMarker);

    public boolean getForceOnlyHeadTypeConstructor() {
        return false;
    }

    public boolean isNotNullTypeParameterCompat(KotlinTypeMarker $this$isNotNullTypeParameterCompat) {
        Intrinsics.checkNotNullParameter($this$isNotNullTypeParameterCompat, "<this>");
        return false;
    }

    private final NullabilityQualifier getNullabilityQualifier(KotlinTypeMarker $this$nullabilityQualifier) {
        TypeSystemContext $this$_get_nullabilityQualifier__u24lambda_u240 = getTypeSystem();
        if ($this$_get_nullabilityQualifier__u24lambda_u240.isMarkedNullable($this$_get_nullabilityQualifier__u24lambda_u240.lowerBoundIfFlexible($this$nullabilityQualifier))) {
            return NullabilityQualifier.NULLABLE;
        }
        if ($this$_get_nullabilityQualifier__u24lambda_u240.isMarkedNullable($this$_get_nullabilityQualifier__u24lambda_u240.upperBoundIfFlexible($this$nullabilityQualifier))) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    private final JavaTypeQualifiers extractQualifiers(KotlinTypeMarker $this$extractQualifiers) {
        NullabilityQualifier forErrorsOrWarnings;
        NullabilityQualifier forErrors = getNullabilityQualifier($this$extractQualifiers);
        MutabilityQualifier mutability = null;
        if (forErrors == null) {
            KotlinTypeMarker enhancedForWarnings = getEnhancedForWarnings($this$extractQualifiers);
            forErrorsOrWarnings = enhancedForWarnings != null ? getNullabilityQualifier(enhancedForWarnings) : null;
        } else {
            forErrorsOrWarnings = forErrors;
        }
        TypeSystemContext $this$extractQualifiers_u24lambda_u241 = getTypeSystem();
        if (JavaToKotlinClassMap.INSTANCE.isReadOnly(getFqNameUnsafe($this$extractQualifiers_u24lambda_u241.lowerBoundIfFlexible($this$extractQualifiers)))) {
            mutability = MutabilityQualifier.READ_ONLY;
        } else if (JavaToKotlinClassMap.INSTANCE.isMutable(getFqNameUnsafe($this$extractQualifiers_u24lambda_u241.upperBoundIfFlexible($this$extractQualifiers)))) {
            mutability = MutabilityQualifier.MUTABLE;
        }
        TypeSystemContext $this$extractQualifiers_u24lambda_u242 = getTypeSystem();
        boolean isNotNullTypeParameter = $this$extractQualifiers_u24lambda_u242.isDefinitelyNotNullType($this$extractQualifiers) || isNotNullTypeParameterCompat($this$extractQualifiers);
        return new JavaTypeQualifiers(forErrorsOrWarnings, mutability, isNotNullTypeParameter, forErrorsOrWarnings != forErrors);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0198  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX WARN: Multi-variable type inference failed */
    private final JavaTypeQualifiers extractQualifiersFromAnnotations(final TypeAndDefaultQualifiers typeAndDefaultQualifiers) {
        List listEmptyList;
        List listPlus;
        AnnotationQualifierApplicabilityType containerApplicabilityType;
        boolean z;
        NullabilityQualifier qualifier;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusCopy$default;
        boolean z2;
        NullabilityQualifierWithMigrationStatus boundsNullability;
        TypeConstructorMarker typeConstructorMarkerTypeConstructor;
        if (typeAndDefaultQualifiers.getType() == null) {
            TypeSystemContext typeSystem = getTypeSystem();
            TypeParameterMarker typeParameterForArgument = typeAndDefaultQualifiers.getTypeParameterForArgument();
            if ((typeParameterForArgument != null ? typeSystem.getVariance(typeParameterForArgument) : null) == TypeVariance.IN) {
                return JavaTypeQualifiers.Companion.getNONE();
            }
        }
        boolean z3 = typeAndDefaultQualifiers.getTypeParameterForArgument() == null;
        KotlinTypeMarker type = typeAndDefaultQualifiers.getType();
        if (type == null || (listEmptyList = getAnnotations(type)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        TypeSystemContext typeSystem2 = getTypeSystem();
        KotlinTypeMarker type2 = typeAndDefaultQualifiers.getType();
        TypeParameterMarker typeParameterClassifier = (type2 == null || (typeConstructorMarkerTypeConstructor = typeSystem2.typeConstructor(type2)) == null) ? null : typeSystem2.getTypeParameterClassifier(typeConstructorMarkerTypeConstructor);
        boolean z4 = getContainerApplicabilityType() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        if (!z3) {
            listPlus = listEmptyList;
        } else if (!z4 && getEnableImprovementsInStrictMode()) {
            KotlinTypeMarker type3 = typeAndDefaultQualifiers.getType();
            if (type3 != null && isArrayOrPrimitiveArray(type3)) {
                Iterable<TAnnotation> containerAnnotations = getContainerAnnotations();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : containerAnnotations) {
                    if (!getAnnotationTypeQualifierResolver().isTypeUseAnnotation(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) listEmptyList);
            } else {
                listPlus = CollectionsKt.plus((Iterable) getContainerAnnotations(), (Iterable) listEmptyList);
            }
        } else {
            listPlus = CollectionsKt.plus((Iterable) getContainerAnnotations(), (Iterable) listEmptyList);
        }
        MutabilityQualifier mutabilityQualifierExtractMutability = getAnnotationTypeQualifierResolver().extractMutability(listPlus);
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusExtractNullability = getAnnotationTypeQualifierResolver().extractNullability((Iterable) listPlus, (Function1) new Function1(this, typeAndDefaultQualifiers) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$0
            private final AbstractSignatureParts arg$0;
            private final AbstractSignatureParts.TypeAndDefaultQualifiers arg$1;

            {
                this.arg$0 = this;
                this.arg$1 = typeAndDefaultQualifiers;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return Boolean.valueOf(AbstractSignatureParts.extractQualifiersFromAnnotations$lambda$6(this.arg$0, this.arg$1, obj));
            }
        });
        if (nullabilityQualifierWithMigrationStatusExtractNullability != null) {
            return new JavaTypeQualifiers(nullabilityQualifierWithMigrationStatusExtractNullability.getQualifier(), mutabilityQualifierExtractMutability, nullabilityQualifierWithMigrationStatusExtractNullability.getQualifier() == NullabilityQualifier.NOT_NULL && typeParameterClassifier != null, nullabilityQualifierWithMigrationStatusExtractNullability.isForWarningOnly());
        }
        if (z3 || z4) {
            containerApplicabilityType = getContainerApplicabilityType();
        } else {
            containerApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_USE;
        }
        JavaTypeQualifiersByElementType defaultQualifiers = typeAndDefaultQualifiers.getDefaultQualifiers();
        JavaDefaultQualifiers javaDefaultQualifiers = defaultQualifiers != null ? defaultQualifiers.get(containerApplicabilityType) : null;
        NullabilityQualifierWithMigrationStatus boundsNullability2 = typeParameterClassifier != null ? getBoundsNullability(typeParameterClassifier) : null;
        NullabilityQualifierWithMigrationStatus defaultNullability = getDefaultNullability(boundsNullability2, javaDefaultQualifiers);
        if ((boundsNullability2 != null ? boundsNullability2.getQualifier() : null) != NullabilityQualifier.NOT_NULL) {
            if (typeParameterClassifier != null) {
                z = javaDefaultQualifiers != null && javaDefaultQualifiers.getDefinitelyNotNull();
            }
        }
        TypeParameterMarker typeParameterForArgument2 = typeAndDefaultQualifiers.getTypeParameterForArgument();
        if (typeParameterForArgument2 == null || (boundsNullability = getBoundsNullability(typeParameterForArgument2)) == null) {
            qualifier = null;
            nullabilityQualifierWithMigrationStatusCopy$default = qualifier;
        } else if (boundsNullability.getQualifier() == NullabilityQualifier.NULLABLE) {
            qualifier = null;
            nullabilityQualifierWithMigrationStatusCopy$default = NullabilityQualifierWithMigrationStatus.copy$default(boundsNullability, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
        } else {
            qualifier = null;
            nullabilityQualifierWithMigrationStatusCopy$default = boundsNullability;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusMostSpecific = mostSpecific(nullabilityQualifierWithMigrationStatusCopy$default, defaultNullability);
        if (nullabilityQualifierWithMigrationStatusMostSpecific != null) {
            qualifier = nullabilityQualifierWithMigrationStatusMostSpecific.getQualifier();
        }
        if (nullabilityQualifierWithMigrationStatusMostSpecific != null) {
            z2 = nullabilityQualifierWithMigrationStatusMostSpecific.isForWarningOnly();
        }
        return new JavaTypeQualifiers(qualifier, mutabilityQualifierExtractMutability, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean extractQualifiersFromAnnotations$lambda$6(AbstractSignatureParts this$0, TypeAndDefaultQualifiers $this_extractQualifiersFromAnnotations, Object extractNullability) {
        Intrinsics.checkNotNullParameter(extractNullability, "$this$extractNullability");
        return this$0.forceWarning(extractNullability, $this_extractQualifiersFromAnnotations.getType());
    }

    private final NullabilityQualifierWithMigrationStatus mostSpecific(NullabilityQualifierWithMigrationStatus a, NullabilityQualifierWithMigrationStatus b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        if (a.isForWarningOnly() && !b.isForWarningOnly()) {
            return b;
        }
        if (a.isForWarningOnly() || !b.isForWarningOnly()) {
            return (a.getQualifier().compareTo(b.getQualifier()) >= 0 && a.getQualifier().compareTo(b.getQualifier()) > 0) ? a : b;
        }
        return a;
    }

    private final NullabilityQualifierWithMigrationStatus getBoundsNullability(TypeParameterMarker $this$boundsNullability) {
        boolean z;
        boolean z2;
        boolean z3;
        Iterable enhancedBounds;
        boolean z4;
        TypeSystemContext $this$_get_boundsNullability__u24lambda_u2413 = getTypeSystem();
        if (!isFromJava($this$boundsNullability)) {
            return null;
        }
        Iterable upperBounds = $this$_get_boundsNullability__u24lambda_u2413.getUpperBounds($this$boundsNullability);
        Iterable $this$all$iv = upperBounds;
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv = it.next();
                KotlinTypeMarker it2 = (KotlinTypeMarker) element$iv;
                if (!$this$_get_boundsNullability__u24lambda_u2413.isError(it2)) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Iterable $this$any$iv = upperBounds;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it3 = $this$any$iv.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv2 = it3.next();
                KotlinTypeMarker it4 = (KotlinTypeMarker) element$iv2;
                if (getNullabilityQualifier(it4) != null) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            enhancedBounds = upperBounds;
        } else {
            Iterable $this$any$iv2 = upperBounds;
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it5 = $this$any$iv2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Object element$iv3 = it5.next();
                    KotlinTypeMarker it6 = (KotlinTypeMarker) element$iv3;
                    if (getEnhancedForWarnings(it6) != null) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
            }
            if (!z3) {
                return null;
            }
            Iterable $this$mapNotNull$iv = upperBounds;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                KotlinTypeMarker it7 = (KotlinTypeMarker) element$iv$iv$iv;
                KotlinTypeMarker it8 = getEnhancedForWarnings(it7);
                if (it8 != null) {
                    destination$iv$iv.add(it8);
                }
            }
            enhancedBounds = (List) destination$iv$iv;
        }
        Iterable $this$all$iv2 = enhancedBounds;
        if (!($this$all$iv2 instanceof Collection) || !((Collection) $this$all$iv2).isEmpty()) {
            Iterator it9 = $this$all$iv2.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    z4 = true;
                    break;
                }
                Object element$iv4 = it9.next();
                KotlinTypeMarker it10 = (KotlinTypeMarker) element$iv4;
                if (!$this$_get_boundsNullability__u24lambda_u2413.isNullableType(it10)) {
                    z4 = false;
                    break;
                }
            }
        } else {
            z4 = true;
        }
        NullabilityQualifier qualifier = z4 ? NullabilityQualifier.NULLABLE : NullabilityQualifier.NOT_NULL;
        return new NullabilityQualifierWithMigrationStatus(qualifier, enhancedBounds != upperBounds);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    public final Function1<Integer, JavaTypeQualifiers> computeIndexedQualifiers(KotlinTypeMarker $this$computeIndexedQualifiers, Iterable<? extends KotlinTypeMarker> overrides, final TypeEnhancementInfo predefined, boolean ignoreDeclarationNullabilityAnnotations) {
        boolean onlyHeadTypeConstructor;
        KotlinTypeMarker type;
        boolean z;
        Intrinsics.checkNotNullParameter($this$computeIndexedQualifiers, "<this>");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        List<TypeAndDefaultQualifiers> indexed = toIndexed($this$computeIndexedQualifiers);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(overrides, 10));
        for (Object item$iv$iv : overrides) {
            KotlinTypeMarker it = (KotlinTypeMarker) item$iv$iv;
            destination$iv$iv.add(toIndexed(it));
        }
        Iterable indexedFromSupertypes = (List) destination$iv$iv;
        if (!getForceOnlyHeadTypeConstructor()) {
            if (isCovariant()) {
                if (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty()) {
                    Iterator<? extends KotlinTypeMarker> it2 = overrides.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        KotlinTypeMarker it3 = (KotlinTypeMarker) element$iv;
                        if (!isEqual($this$computeIndexedQualifiers, it3)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                onlyHeadTypeConstructor = z;
            }
        }
        int treeSize = onlyHeadTypeConstructor ? 1 : indexed.size();
        final JavaTypeQualifiers[] computedResult = new JavaTypeQualifiers[treeSize];
        int i = 0;
        while (i < treeSize) {
            JavaTypeQualifiers qualifiers = extractQualifiersFromAnnotations(indexed.get(i));
            Iterable $this$mapNotNull$iv = indexedFromSupertypes;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                List it4 = (List) element$iv$iv$iv;
                TypeAndDefaultQualifiers typeAndDefaultQualifiers = (TypeAndDefaultQualifiers) CollectionsKt.getOrNull(it4, i);
                JavaTypeQualifiers javaTypeQualifiersExtractQualifiers = (typeAndDefaultQualifiers == null || (type = typeAndDefaultQualifiers.getType()) == null) ? null : extractQualifiers(type);
                if (javaTypeQualifiersExtractQualifiers != null) {
                    destination$iv$iv2.add(javaTypeQualifiersExtractQualifiers);
                }
            }
            List superQualifiers = (List) destination$iv$iv2;
            computedResult[i] = TypeEnhancementUtilsKt.computeQualifiersForOverride(qualifiers, superQualifiers, i == 0 && isCovariant(), i == 0 && getContainerIsVarargParameter(), ignoreDeclarationNullabilityAnnotations);
            i++;
        }
        return new Function1(predefined, computedResult) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$1
            private final TypeEnhancementInfo arg$0;
            private final JavaTypeQualifiers[] arg$1;

            {
                this.arg$0 = predefined;
                this.arg$1 = computedResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return AbstractSignatureParts.computeIndexedQualifiers$lambda$18(this.arg$0, this.arg$1, ((Number) obj).intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JavaTypeQualifiers computeIndexedQualifiers$lambda$18(TypeEnhancementInfo $predefined, JavaTypeQualifiers[] $computedResult, int index) {
        Map<Integer, JavaTypeQualifiers> map;
        JavaTypeQualifiers javaTypeQualifiers;
        if ($predefined != null && (map = $predefined.getMap()) != null && (javaTypeQualifiers = map.get(Integer.valueOf(index))) != null) {
            return javaTypeQualifiers;
        }
        boolean z = false;
        if (index >= 0 && index < $computedResult.length) {
            z = true;
        }
        return z ? $computedResult[index] : JavaTypeQualifiers.Companion.getNONE();
    }

    private final <T> void flattenTree(T t, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        list.add(t);
        Iterable<? extends T> iterableInvoke = function1.invoke(t);
        if (iterableInvoke == null) {
            return;
        }
        Iterator<? extends T> it = iterableInvoke.iterator();
        while (it.hasNext()) {
            flattenTree(it.next(), list, function1);
        }
    }

    private final <T> List<T> flattenTree(T t, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        ArrayList it = new ArrayList(1);
        flattenTree(t, it, function1);
        return it;
    }

    private final JavaTypeQualifiersByElementType extractAndMergeDefaultQualifiers(KotlinTypeMarker $this$extractAndMergeDefaultQualifiers, JavaTypeQualifiersByElementType oldQualifiers) {
        return getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(oldQualifiers, getAnnotations($this$extractAndMergeDefaultQualifiers));
    }

    private final List<TypeAndDefaultQualifiers> toIndexed(KotlinTypeMarker $this$toIndexed) {
        final TypeSystemContext $this$toIndexed_u24lambda_u2423 = getTypeSystem();
        return flattenTree(new TypeAndDefaultQualifiers($this$toIndexed, extractAndMergeDefaultQualifiers($this$toIndexed, getContainerDefaultTypeQualifiers()), null), new Function1(this, $this$toIndexed_u24lambda_u2423) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$2
            private final AbstractSignatureParts arg$0;
            private final TypeSystemContext arg$1;

            {
                this.arg$0 = this;
                this.arg$1 = $this$toIndexed_u24lambda_u2423;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return AbstractSignatureParts.toIndexed$lambda$23$lambda$22(this.arg$0, this.arg$1, (AbstractSignatureParts.TypeAndDefaultQualifiers) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable toIndexed$lambda$23$lambda$22(AbstractSignatureParts this$0, TypeSystemContext $this_with, TypeAndDefaultQualifiers it) {
        TypeConstructorMarker typeConstructorMarkerTypeConstructor;
        Iterable parameters;
        TypeAndDefaultQualifiers typeAndDefaultQualifiers;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = null;
        if (this$0.getSkipRawTypeArguments()) {
            KotlinTypeMarker type = it.getType();
            boolean z = false;
            if (type != null && $this_with.isRawType(type)) {
                z = true;
            }
            if (z) {
                return null;
            }
        }
        KotlinTypeMarker type2 = it.getType();
        if (type2 != null && (typeConstructorMarkerTypeConstructor = $this_with.typeConstructor(type2)) != null && (parameters = $this_with.getParameters(typeConstructorMarkerTypeConstructor)) != null) {
            Iterable $this$zip$iv = parameters;
            Iterable other$iv = $this_with.getArguments(it.getType());
            Iterator first$iv = $this$zip$iv.iterator();
            Iterator second$iv = other$iv.iterator();
            ArrayList list$iv = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault($this$zip$iv, 10), CollectionsKt.collectionSizeOrDefault(other$iv, 10)));
            while (first$iv.hasNext() && second$iv.hasNext()) {
                Object next = first$iv.next();
                TypeArgumentMarker arg = (TypeArgumentMarker) second$iv.next();
                TypeParameterMarker parameter = (TypeParameterMarker) next;
                KotlinTypeMarker type3 = $this_with.getType(arg);
                if (type3 == null) {
                    typeAndDefaultQualifiers = new TypeAndDefaultQualifiers(null, it.getDefaultQualifiers(), parameter);
                } else {
                    typeAndDefaultQualifiers = new TypeAndDefaultQualifiers(type3, this$0.extractAndMergeDefaultQualifiers(type3, it.getDefaultQualifiers()), parameter);
                }
                list$iv.add(typeAndDefaultQualifiers);
            }
            arrayList = list$iv;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    static final class TypeAndDefaultQualifiers {
        private final JavaTypeQualifiersByElementType defaultQualifiers;
        private final KotlinTypeMarker type;
        private final TypeParameterMarker typeParameterForArgument;

        public TypeAndDefaultQualifiers(KotlinTypeMarker type, JavaTypeQualifiersByElementType defaultQualifiers, TypeParameterMarker typeParameterForArgument) {
            this.type = type;
            this.defaultQualifiers = defaultQualifiers;
            this.typeParameterForArgument = typeParameterForArgument;
        }

        public final KotlinTypeMarker getType() {
            return this.type;
        }

        public final JavaTypeQualifiersByElementType getDefaultQualifiers() {
            return this.defaultQualifiers;
        }

        public final TypeParameterMarker getTypeParameterForArgument() {
            return this.typeParameterForArgument;
        }
    }
}
