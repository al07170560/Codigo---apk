package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class JavaTypeEnhancement {
    private final JavaResolverSettings javaResolverSettings;

    /* JADX INFO: compiled from: typeEnhancement.kt */
    private static final class Result {
        private final int subtreeSize;
        private final KotlinType type;

        public Result(KotlinType type, int subtreeSize) {
            this.type = type;
            this.subtreeSize = subtreeSize;
        }

        public final int getSubtreeSize() {
            return this.subtreeSize;
        }

        public final KotlinType getType() {
            return this.type;
        }
    }

    public JavaTypeEnhancement(JavaResolverSettings javaResolverSettings) {
        Intrinsics.checkNotNullParameter(javaResolverSettings, "javaResolverSettings");
        this.javaResolverSettings = javaResolverSettings;
    }

    /* JADX INFO: compiled from: typeEnhancement.kt */
    private static final class SimpleResult {
        private final boolean forWarnings;
        private final int subtreeSize;
        private final SimpleType type;

        public SimpleResult(SimpleType type, int subtreeSize, boolean forWarnings) {
            this.type = type;
            this.subtreeSize = subtreeSize;
            this.forWarnings = forWarnings;
        }

        public final boolean getForWarnings() {
            return this.forWarnings;
        }

        public final int getSubtreeSize() {
            return this.subtreeSize;
        }

        public final SimpleType getType() {
            return this.type;
        }
    }

    public final KotlinType enhance(KotlinType $this$enhance, Function1<? super Integer, JavaTypeQualifiers> qualifiers, boolean isSuperTypesEnhancement) {
        Intrinsics.checkNotNullParameter($this$enhance, "<this>");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return enhancePossiblyFlexible($this$enhance.unwrap(), qualifiers, 0, isSuperTypesEnhancement).getType();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    private final Result enhancePossiblyFlexible(UnwrappedType $this$enhancePossiblyFlexible, Function1<? super Integer, JavaTypeQualifiers> function1, int index, boolean isSuperTypesEnhancement) {
        UnwrappedType enhancement;
        RawTypeImpl type = null;
        if (KotlinTypeKt.isError($this$enhancePossiblyFlexible)) {
            return new Result(null, 1);
        }
        if (!($this$enhancePossiblyFlexible instanceof FlexibleType)) {
            if (!($this$enhancePossiblyFlexible instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleResult result = enhanceInflexible$default(this, (SimpleType) $this$enhancePossiblyFlexible, function1, index, TypeComponentPosition.INFLEXIBLE, false, isSuperTypesEnhancement, 8, null);
            return new Result(result.getForWarnings() ? TypeWithEnhancementKt.wrapEnhancement($this$enhancePossiblyFlexible, result.getType()) : result.getType(), result.getSubtreeSize());
        }
        boolean isRawType = $this$enhancePossiblyFlexible instanceof RawType;
        SimpleResult lowerResult = enhanceInflexible(((FlexibleType) $this$enhancePossiblyFlexible).getLowerBound(), function1, index, TypeComponentPosition.FLEXIBLE_LOWER, isRawType, isSuperTypesEnhancement);
        SimpleResult upperResult = enhanceInflexible(((FlexibleType) $this$enhancePossiblyFlexible).getUpperBound(), function1, index, TypeComponentPosition.FLEXIBLE_UPPER, isRawType, isSuperTypesEnhancement);
        if (!(lowerResult.getSubtreeSize() == upperResult.getSubtreeSize())) {
            throw new AssertionError("Different tree sizes of bounds: lower = (" + ((FlexibleType) $this$enhancePossiblyFlexible).getLowerBound() + ", " + lowerResult.getSubtreeSize() + "), upper = (" + ((FlexibleType) $this$enhancePossiblyFlexible).getUpperBound() + ", " + upperResult.getSubtreeSize() + ')');
        }
        if (lowerResult.getType() != null || upperResult.getType() != null) {
            if (lowerResult.getForWarnings() || upperResult.getForWarnings()) {
                SimpleType it = upperResult.getType();
                if (it == null) {
                    UnwrappedType type2 = lowerResult.getType();
                    Intrinsics.checkNotNull(type2);
                    enhancement = type2;
                } else {
                    SimpleType type3 = lowerResult.getType();
                    if (type3 == null) {
                        type3 = it;
                    }
                    enhancement = KotlinTypeFactory.flexibleType(type3, it);
                    if (enhancement == null) {
                        UnwrappedType type4 = lowerResult.getType();
                        Intrinsics.checkNotNull(type4);
                        enhancement = type4;
                    }
                }
                type = TypeWithEnhancementKt.wrapEnhancement($this$enhancePossiblyFlexible, enhancement);
            } else if (isRawType) {
                SimpleType type5 = lowerResult.getType();
                if (type5 == null) {
                    type5 = ((FlexibleType) $this$enhancePossiblyFlexible).getLowerBound();
                }
                SimpleType type6 = upperResult.getType();
                if (type6 == null) {
                    type6 = ((FlexibleType) $this$enhancePossiblyFlexible).getUpperBound();
                }
                type = new RawTypeImpl(type5, type6);
            } else {
                SimpleType type7 = lowerResult.getType();
                if (type7 == null) {
                    type7 = ((FlexibleType) $this$enhancePossiblyFlexible).getLowerBound();
                }
                SimpleType type8 = upperResult.getType();
                if (type8 == null) {
                    type8 = ((FlexibleType) $this$enhancePossiblyFlexible).getUpperBound();
                }
                type = KotlinTypeFactory.flexibleType(type7, type8);
            }
        }
        return new Result(type, lowerResult.getSubtreeSize());
    }

    static /* synthetic */ SimpleResult enhanceInflexible$default(JavaTypeEnhancement javaTypeEnhancement, SimpleType simpleType, Function1 function1, int i, TypeComponentPosition typeComponentPosition, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        return javaTypeEnhancement.enhanceInflexible(simpleType, function1, i, typeComponentPosition, z, z2);
    }

    private final SimpleResult enhanceInflexible(SimpleType $this$enhanceInflexible, Function1<? super Integer, JavaTypeQualifiers> function1, int index, TypeComponentPosition position, boolean isBoundOfRawType, boolean isSuperTypesEnhancement) {
        TypeConstructor constructor;
        boolean z;
        TypeProjection arg;
        Iterable other$iv;
        Result enhanced;
        TypeProjection typeProjectionMakeStarProjection;
        Function1<? super Integer, JavaTypeQualifiers> function2 = function1;
        boolean z2 = isSuperTypesEnhancement;
        boolean shouldEnhance = TypeComponentPositionKt.shouldEnhance(position);
        boolean shouldEnhanceArguments = (z2 && isBoundOfRawType) ? false : true;
        if (!shouldEnhance && $this$enhanceInflexible.getArguments().isEmpty()) {
            return new SimpleResult(null, 1, false);
        }
        ClassifierDescriptor originalClass = $this$enhanceInflexible.getConstructor().mo2047getDeclarationDescriptor();
        if (originalClass == null) {
            return new SimpleResult(null, 1, false);
        }
        JavaTypeQualifiers effectiveQualifiers = function2.invoke(Integer.valueOf(index));
        ClassifierDescriptor enhancedClassifier = TypeEnhancementKt.enhanceMutability(originalClass, effectiveQualifiers, position);
        Boolean enhancedNullability = TypeEnhancementKt.getEnhancedNullability(effectiveQualifiers, position);
        if (enhancedClassifier == null || (constructor = enhancedClassifier.getTypeConstructor()) == null) {
            constructor = $this$enhanceInflexible.getConstructor();
        }
        TypeConstructor typeConstructor = constructor;
        int globalArgIndex = index + 1;
        Iterable $this$zip$iv = $this$enhanceInflexible.getArguments();
        Iterable parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        Iterable other$iv2 = parameters;
        Iterator first$iv = $this$zip$iv.iterator();
        Iterator second$iv = other$iv2.iterator();
        int iCollectionSizeOrDefault = CollectionsKt.collectionSizeOrDefault($this$zip$iv, 10);
        int $i$f$zip = CollectionsKt.collectionSizeOrDefault(other$iv2, 10);
        ArrayList list$iv = new ArrayList(Math.min(iCollectionSizeOrDefault, $i$f$zip));
        while (first$iv.hasNext() && second$iv.hasNext()) {
            Object next = first$iv.next();
            TypeParameterDescriptor parameter = (TypeParameterDescriptor) second$iv.next();
            TypeProjection arg2 = (TypeProjection) next;
            if (shouldEnhanceArguments) {
                arg = arg2;
                other$iv = other$iv2;
                if (!arg.isStarProjection()) {
                    enhanced = enhancePossiblyFlexible(arg.getType().unwrap(), function2, globalArgIndex, z2);
                } else if (function2.invoke(Integer.valueOf(globalArgIndex)).getNullability() == NullabilityQualifier.FORCE_FLEXIBILITY) {
                    UnwrappedType it = arg.getType().unwrap();
                    enhanced = new Result(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible(it).makeNullableAsSpecified(false), FlexibleTypesKt.upperIfFlexible(it).makeNullableAsSpecified(true)), 1);
                } else {
                    enhanced = new Result(null, 1);
                }
            } else {
                arg = arg2;
                other$iv = other$iv2;
                enhanced = new Result(null, 0);
            }
            globalArgIndex += enhanced.getSubtreeSize();
            if (enhanced.getType() != null) {
                KotlinType type = enhanced.getType();
                Variance projectionKind = arg.getProjectionKind();
                Intrinsics.checkNotNullExpressionValue(projectionKind, "getProjectionKind(...)");
                typeProjectionMakeStarProjection = TypeUtilsKt.createProjection(type, projectionKind, parameter);
            } else if (enhancedClassifier == null || arg.isStarProjection()) {
                typeProjectionMakeStarProjection = enhancedClassifier != null ? TypeUtils.makeStarProjection(parameter) : null;
            } else {
                KotlinType type2 = arg.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                Variance projectionKind2 = arg.getProjectionKind();
                Intrinsics.checkNotNullExpressionValue(projectionKind2, "getProjectionKind(...)");
                typeProjectionMakeStarProjection = TypeUtilsKt.createProjection(type2, projectionKind2, parameter);
            }
            list$iv.add(typeProjectionMakeStarProjection);
            function2 = function1;
            z2 = isSuperTypesEnhancement;
            other$iv2 = other$iv;
        }
        ArrayList enhancedArguments = list$iv;
        int subtreeSize = globalArgIndex - index;
        if (enhancedClassifier == null && enhancedNullability == null) {
            ArrayList $this$all$iv = enhancedArguments;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it2 = $this$all$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it2.next();
                    if (!(((TypeProjection) element$iv) == null)) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                return new SimpleResult(null, subtreeSize, false);
            }
        }
        Annotations[] annotationsArr = new Annotations[3];
        annotationsArr[0] = $this$enhanceInflexible.getAnnotations();
        EnhancedTypeAnnotations enhancedTypeAnnotations = TypeEnhancementKt.ENHANCED_MUTABILITY_ANNOTATIONS;
        if (!(enhancedClassifier != null)) {
            enhancedTypeAnnotations = null;
        }
        annotationsArr[1] = enhancedTypeAnnotations;
        annotationsArr[2] = enhancedNullability != null ? TypeEnhancementKt.getENHANCED_NULLABILITY_ANNOTATIONS() : null;
        Annotations newAnnotations = TypeEnhancementKt.compositeAnnotationsOrSingle(CollectionsKt.listOfNotNull((Object[]) annotationsArr));
        TypeAttributes defaultAttributes = TypeAttributesKt.toDefaultAttributes(newAnnotations);
        ArrayList $this$zip$iv2 = enhancedArguments;
        Iterable other$iv3 = $this$enhanceInflexible.getArguments();
        Iterator first$iv2 = $this$zip$iv2.iterator();
        Iterator second$iv2 = other$iv3.iterator();
        int $i$f$zip2 = CollectionsKt.collectionSizeOrDefault($this$zip$iv2, 10);
        ArrayList list$iv2 = new ArrayList(Math.min($i$f$zip2, CollectionsKt.collectionSizeOrDefault(other$iv3, 10)));
        while (first$iv2.hasNext() && second$iv2.hasNext()) {
            Object next2 = first$iv2.next();
            TypeProjection original = (TypeProjection) second$iv2.next();
            TypeProjection enhanced2 = (TypeProjection) next2;
            if (enhanced2 != null) {
                original = enhanced2;
            }
            list$iv2.add(original);
        }
        SimpleType enhancedType = KotlinTypeFactory.simpleType$default(defaultAttributes, typeConstructor, list$iv2, enhancedNullability != null ? enhancedNullability.booleanValue() : $this$enhanceInflexible.isMarkedNullable(), (KotlinTypeRefiner) null, 16, (Object) null);
        SimpleType enhancement = effectiveQualifiers.getDefinitelyNotNull() ? notNullTypeParameter(enhancedType) : enhancedType;
        boolean nullabilityForWarning = enhancedNullability != null && effectiveQualifiers.isNullabilityQualifierForWarning();
        return new SimpleResult(enhancement, subtreeSize, nullabilityForWarning);
    }

    private final SimpleType notNullTypeParameter(SimpleType enhancedType) {
        if (this.javaResolverSettings.getCorrectNullabilityForNotNullTypeParameter()) {
            return SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull(enhancedType, true);
        }
        return new NotNullTypeParameterImpl(enhancedType);
    }
}
