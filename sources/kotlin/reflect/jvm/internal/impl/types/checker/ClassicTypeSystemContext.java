package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedType;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.DynamicType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SimpleTypeWithEnhancement;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContextKt;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface ClassicTypeSystemContext extends TypeSystemCommonBackendContext, TypeSystemInferenceExtensionContext {
    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    CapturedTypeMarker asCapturedType(SimpleTypeMarker simpleTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    SimpleTypeMarker asRigidType(KotlinTypeMarker kotlinTypeMarker);

    KotlinTypeMarker createFlexibleType(RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    boolean isSingleClassifierType(RigidTypeMarker rigidTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    boolean isStarProjection(TypeArgumentMarker typeArgumentMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    SimpleTypeMarker lowerBound(FlexibleTypeMarker flexibleTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    TypeConstructorMarker typeConstructor(RigidTypeMarker rigidTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    SimpleTypeMarker upperBound(FlexibleTypeMarker flexibleTypeMarker);

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    SimpleTypeMarker withNullability(RigidTypeMarker rigidTypeMarker, boolean z);

    /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
    public static final class DefaultImpls {
        public static boolean isDenotable(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((TypeConstructor) receiver).isDenotable();
        }

        public static boolean isIntegerLiteralTypeConstructor(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return receiver instanceof IntegerLiteralTypeConstructor;
        }

        public static TypeParameterMarker getTypeParameter(ClassicTypeSystemContext $this, TypeVariableTypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof NewTypeVariableConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((NewTypeVariableConstructor) receiver).getOriginalTypeParameter();
        }

        public static Collection<KotlinTypeMarker> possibleIntegerTypes(ClassicTypeSystemContext $this, RigidTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            TypeConstructorMarker typeConstructor = $this.typeConstructor(receiver);
            if (!(typeConstructor instanceof IntegerLiteralTypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((IntegerLiteralTypeConstructor) typeConstructor).getPossibleTypes();
        }

        public static SimpleTypeMarker withNullability(ClassicTypeSystemContext $this, RigidTypeMarker receiver, boolean nullable) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((SimpleType) receiver).makeNullableAsSpecified(nullable);
        }

        public static boolean isError(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return KotlinTypeKt.isError((KotlinType) receiver);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean isStubType(ClassicTypeSystemContext $this, RigidTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return TypeUtilsKt.isStubType((KotlinType) receiver);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean isStubTypeForBuilderInference(ClassicTypeSystemContext $this, RigidTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return TypeUtilsKt.isStubTypeForBuilderInference((KotlinType) receiver);
        }

        public static KotlinTypeMarker lowerType(ClassicTypeSystemContext $this, CapturedTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof NewCapturedType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((NewCapturedType) receiver).getLowerType();
        }

        public static boolean isIntersection(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return receiver instanceof IntersectionTypeConstructor;
        }

        public static boolean identicalArguments(ClassicTypeSystemContext $this, RigidTypeMarker a, RigidTypeMarker b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            if (!(a instanceof SimpleType)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a + ", " + Reflection.getOrCreateKotlinClass(a.getClass())).toString());
            }
            if (b instanceof SimpleType) {
                return ((SimpleType) a).getArguments() == ((SimpleType) b).getArguments();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b + ", " + Reflection.getOrCreateKotlinClass(b.getClass())).toString());
        }

        public static SimpleTypeMarker asRigidType(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            UnwrappedType unwrappedTypeUnwrap = ((KotlinType) receiver).unwrap();
            return unwrappedTypeUnwrap instanceof SimpleType ? (SimpleType) unwrappedTypeUnwrap : null;
        }

        public static FlexibleTypeMarker asFlexibleType(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            UnwrappedType unwrappedTypeUnwrap = ((KotlinType) receiver).unwrap();
            return unwrappedTypeUnwrap instanceof FlexibleType ? (FlexibleType) unwrappedTypeUnwrap : null;
        }

        public static DynamicTypeMarker asDynamicType(ClassicTypeSystemContext $this, FlexibleTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof FlexibleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return receiver instanceof DynamicType ? (DynamicType) receiver : null;
        }

        public static boolean isRawType(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return receiver instanceof RawType;
        }

        public static SimpleTypeMarker upperBound(ClassicTypeSystemContext $this, FlexibleTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof FlexibleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((FlexibleType) receiver).getUpperBound();
        }

        public static SimpleTypeMarker lowerBound(ClassicTypeSystemContext $this, FlexibleTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof FlexibleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((FlexibleType) receiver).getLowerBound();
        }

        public static CapturedTypeMarker asCapturedType(ClassicTypeSystemContext $this, SimpleTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            if (receiver instanceof SimpleTypeWithEnhancement) {
                return $this.asCapturedType(((SimpleTypeWithEnhancement) receiver).getOrigin());
            }
            return receiver instanceof NewCapturedType ? (NewCapturedType) receiver : null;
        }

        public static DefinitelyNotNullTypeMarker asDefinitelyNotNullType(ClassicTypeSystemContext $this, RigidTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return receiver instanceof DefinitelyNotNullType ? (DefinitelyNotNullType) receiver : null;
        }

        public static boolean isNotNullTypeParameter(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return receiver instanceof NotNullTypeParameter;
        }

        public static boolean isMarkedNullable(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return (receiver instanceof SimpleType) && ((SimpleType) receiver).isMarkedNullable();
        }

        public static TypeConstructorMarker typeConstructor(ClassicTypeSystemContext $this, RigidTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((SimpleType) receiver).getConstructor();
        }

        public static CapturedTypeConstructorMarker typeConstructor(ClassicTypeSystemContext $this, CapturedTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof NewCapturedType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((NewCapturedType) receiver).getConstructor();
        }

        public static TypeArgumentMarker projection(ClassicTypeSystemContext $this, CapturedTypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof NewCapturedTypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((NewCapturedTypeConstructor) receiver).getProjection();
        }

        public static int argumentsCount(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((KotlinType) receiver).getArguments().size();
        }

        public static TypeArgumentMarker getArgument(ClassicTypeSystemContext $this, KotlinTypeMarker receiver, int index) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((KotlinType) receiver).getArguments().get(index);
        }

        public static List<TypeArgumentMarker> getArguments(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((KotlinType) receiver).getArguments();
        }

        public static boolean isStarProjection(ClassicTypeSystemContext $this, TypeArgumentMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeProjection)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((TypeProjection) receiver).isStarProjection();
        }

        public static TypeVariance getVariance(ClassicTypeSystemContext $this, TypeArgumentMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeProjection)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            Variance projectionKind = ((TypeProjection) receiver).getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(projectionKind, "getProjectionKind(...)");
            return TypeSystemContextKt.convertVariance(projectionKind);
        }

        public static KotlinTypeMarker getType(ClassicTypeSystemContext $this, TypeArgumentMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if ($this.isStarProjection(receiver)) {
                return null;
            }
            if (!(receiver instanceof TypeProjection)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((TypeProjection) receiver).getType().unwrap();
        }

        public static int parametersCount(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((TypeConstructor) receiver).getParameters().size();
        }

        public static TypeParameterMarker getParameter(ClassicTypeSystemContext $this, TypeConstructorMarker receiver, int index) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            TypeParameterDescriptor typeParameterDescriptor = ((TypeConstructor) receiver).getParameters().get(index);
            Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "get(...)");
            return typeParameterDescriptor;
        }

        public static List<TypeParameterMarker> getParameters(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            List<TypeParameterDescriptor> parameters = ((TypeConstructor) receiver).getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            return parameters;
        }

        public static Collection<KotlinTypeMarker> supertypes(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            Collection<KotlinType> collectionMo2048getSupertypes = ((TypeConstructor) receiver).mo2048getSupertypes();
            Intrinsics.checkNotNullExpressionValue(collectionMo2048getSupertypes, "getSupertypes(...)");
            return collectionMo2048getSupertypes;
        }

        public static TypeVariance getVariance(ClassicTypeSystemContext $this, TypeParameterMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeParameterDescriptor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            Variance variance = ((TypeParameterDescriptor) receiver).getVariance();
            Intrinsics.checkNotNullExpressionValue(variance, "getVariance(...)");
            return TypeSystemContextKt.convertVariance(variance);
        }

        public static List<KotlinTypeMarker> getUpperBounds(ClassicTypeSystemContext $this, TypeParameterMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeParameterDescriptor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            List<KotlinType> upperBounds = ((TypeParameterDescriptor) receiver).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            return upperBounds;
        }

        public static boolean hasRecursiveBounds(ClassicTypeSystemContext $this, TypeParameterMarker receiver, TypeConstructorMarker selfConstructor) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeParameterDescriptor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
            }
            Object $this$errorMessage$iv = (TypeParameterDescriptor) receiver;
            if (selfConstructor == null ? true : selfConstructor instanceof TypeConstructor) {
                return TypeUtilsKt.hasTypeParameterRecursiveBounds$default((TypeParameterDescriptor) receiver, (TypeConstructor) selfConstructor, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
        }

        public static boolean areEqualTypeConstructors(ClassicTypeSystemContext $this, TypeConstructorMarker c1, TypeConstructorMarker c2) {
            Intrinsics.checkNotNullParameter(c1, "c1");
            Intrinsics.checkNotNullParameter(c2, "c2");
            if (!(c1 instanceof TypeConstructor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c1 + ", " + Reflection.getOrCreateKotlinClass(c1.getClass())).toString());
            }
            if (!(c2 instanceof TypeConstructor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c2 + ", " + Reflection.getOrCreateKotlinClass(c2.getClass())).toString());
            }
            return Intrinsics.areEqual(c1, c2);
        }

        public static boolean isClassTypeConstructor(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((TypeConstructor) receiver).mo2047getDeclarationDescriptor() instanceof ClassDescriptor;
        }

        public static boolean isCommonFinalClassConstructor(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = ((TypeConstructor) receiver).mo2047getDeclarationDescriptor();
            ClassDescriptor classDescriptor = classifierDescriptorMo2047getDeclarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo2047getDeclarationDescriptor : null;
            return (classDescriptor == null || !ModalityUtilsKt.isFinalClass(classDescriptor) || classDescriptor.getKind() == ClassKind.ENUM_ENTRY || classDescriptor.getKind() == ClassKind.ANNOTATION_CLASS) ? false : true;
        }

        public static TypeArgumentListMarker asArgumentList(ClassicTypeSystemContext $this, RigidTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return (TypeArgumentListMarker) receiver;
        }

        public static SimpleType captureFromArguments(ClassicTypeSystemContext $this, RigidTypeMarker type, CaptureStatus status) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, "status");
            if (!(type instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.getOrCreateKotlinClass(type.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return NewCapturedTypeKt.captureFromArguments((SimpleType) type, status);
        }

        public static boolean isAnyConstructor(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor) receiver, StandardNames.FqNames.any);
        }

        public static boolean isNothingConstructor(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor) receiver, StandardNames.FqNames.nothing);
        }

        public static TypeArgumentMarker asTypeArgument(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return TypeUtilsKt.asTypeProjection((KotlinType) receiver);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean isSingleClassifierType(ClassicTypeSystemContext $this, RigidTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof SimpleType) {
                return (KotlinTypeKt.isError((KotlinType) receiver) || (((SimpleType) receiver).getConstructor().mo2047getDeclarationDescriptor() instanceof TypeAliasDescriptor) || (((SimpleType) receiver).getConstructor().mo2047getDeclarationDescriptor() == null && !(receiver instanceof CapturedType) && !(receiver instanceof NewCapturedType) && !(receiver instanceof DefinitelyNotNullType) && !(((SimpleType) receiver).getConstructor() instanceof IntegerLiteralTypeConstructor) && !isSingleClassifierTypeWithEnhancement($this, (SimpleTypeMarker) receiver))) ? false : true;
            }
            Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
            throw new IllegalArgumentException($this$errorMessage$iv.toString());
        }

        private static boolean isSingleClassifierTypeWithEnhancement(ClassicTypeSystemContext $this, SimpleTypeMarker $receiver) {
            return ($receiver instanceof SimpleTypeWithEnhancement) && $this.isSingleClassifierType(((SimpleTypeWithEnhancement) $receiver).getOrigin());
        }

        public static KotlinTypeMarker intersectTypes(ClassicTypeSystemContext $this, Collection<? extends KotlinTypeMarker> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return IntersectionTypeKt.intersectTypes(types);
        }

        public static KotlinTypeMarker createFlexibleType(ClassicTypeSystemContext $this, RigidTypeMarker lowerBound, RigidTypeMarker upperBound) {
            Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
            Intrinsics.checkNotNullParameter(upperBound, "upperBound");
            if (!(lowerBound instanceof SimpleType)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this + ", " + Reflection.getOrCreateKotlinClass($this.getClass())).toString());
            }
            if (!(upperBound instanceof SimpleType)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this + ", " + Reflection.getOrCreateKotlinClass($this.getClass())).toString());
            }
            return KotlinTypeFactory.flexibleType((SimpleType) lowerBound, (SimpleType) upperBound);
        }

        public static KotlinTypeMarker withNullability(ClassicTypeSystemContext $this, KotlinTypeMarker receiver, boolean nullable) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof RigidTypeMarker) {
                return $this.withNullability((RigidTypeMarker) receiver, nullable);
            }
            if (receiver instanceof FlexibleTypeMarker) {
                return $this.createFlexibleType($this.withNullability((RigidTypeMarker) $this.lowerBound((FlexibleTypeMarker) receiver), nullable), $this.withNullability((RigidTypeMarker) $this.upperBound((FlexibleTypeMarker) receiver), nullable));
            }
            throw new IllegalStateException("sealed".toString());
        }

        public static TypeCheckerState newTypeCheckerState(ClassicTypeSystemContext $this, boolean errorTypesEqualToAnything, boolean stubTypesEqualToAnything, boolean dnnTypesEqualToFlexible) {
            return ClassicTypeCheckerStateKt.createClassicTypeCheckerState$default(errorTypesEqualToAnything, stubTypesEqualToAnything, $this, null, null, 24, null);
        }

        public static KotlinTypeMarker makeDefinitelyNotNullOrNotNull(ClassicTypeSystemContext $this, KotlinTypeMarker receiver, boolean preserveAttributes) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof UnwrappedType) {
                return ClassicTypeSystemContextKt.makeDefinitelyNotNullOrNotNullInternal((UnwrappedType) receiver);
            }
            Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
            throw new IllegalArgumentException($this$errorMessage$iv.toString());
        }

        public static boolean isProjectionNotNull(ClassicTypeSystemContext $this, CapturedTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof NewCapturedType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((NewCapturedType) receiver).isProjectionNotNull();
        }

        public static CaptureStatus captureStatus(ClassicTypeSystemContext $this, CapturedTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof NewCapturedType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((NewCapturedType) receiver).getCaptureStatus();
        }

        public static boolean isOldCapturedType(ClassicTypeSystemContext $this, CapturedTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return receiver instanceof CapturedType;
        }

        public static boolean isNullableType(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return TypeUtils.isNullableType((KotlinType) receiver);
        }

        public static SimpleTypeMarker original(ClassicTypeSystemContext $this, DefinitelyNotNullTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof DefinitelyNotNullType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((DefinitelyNotNullType) receiver).getOriginal();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean isPrimitiveType(ClassicTypeSystemContext $this, SimpleTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return KotlinBuiltIns.isPrimitiveType((KotlinType) receiver);
        }

        public static boolean hasAnnotation(ClassicTypeSystemContext $this, KotlinTypeMarker receiver, FqName fqName) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return ((KotlinType) receiver).getAnnotations().hasAnnotation(fqName);
        }

        public static TypeParameterMarker getTypeParameterClassifier(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = ((TypeConstructor) receiver).mo2047getDeclarationDescriptor();
            return classifierDescriptorMo2047getDeclarationDescriptor instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo2047getDeclarationDescriptor : null;
        }

        public static boolean isInlineClass(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = ((TypeConstructor) receiver).mo2047getDeclarationDescriptor();
            ClassDescriptor classDescriptor = classifierDescriptorMo2047getDeclarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo2047getDeclarationDescriptor : null;
            return (classDescriptor != null ? classDescriptor.getValueClassRepresentation() : null) instanceof InlineClassRepresentation;
        }

        public static KotlinTypeMarker getRepresentativeUpperBound(ClassicTypeSystemContext $this, TypeParameterMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeParameterDescriptor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor) receiver);
        }

        public static KotlinTypeMarker getUnsubstitutedUnderlyingType(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof KotlinType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            return InlineClassesUtilsKt.unsubstitutedUnderlyingType((KotlinType) receiver);
        }

        public static PrimitiveType getPrimitiveType(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = ((TypeConstructor) receiver).mo2047getDeclarationDescriptor();
            Intrinsics.checkNotNull(classifierDescriptorMo2047getDeclarationDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return KotlinBuiltIns.getPrimitiveType((ClassDescriptor) classifierDescriptorMo2047getDeclarationDescriptor);
        }

        public static PrimitiveType getPrimitiveArrayType(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = ((TypeConstructor) receiver).mo2047getDeclarationDescriptor();
            Intrinsics.checkNotNull(classifierDescriptorMo2047getDeclarationDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return KotlinBuiltIns.getPrimitiveArrayType((ClassDescriptor) classifierDescriptorMo2047getDeclarationDescriptor);
        }

        public static boolean isUnderKotlinPackage(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            DeclarationDescriptor declarationDescriptorMo2047getDeclarationDescriptor = ((TypeConstructor) receiver).mo2047getDeclarationDescriptor();
            if (declarationDescriptorMo2047getDeclarationDescriptor == null) {
                return false;
            }
            DeclarationDescriptor p0 = declarationDescriptorMo2047getDeclarationDescriptor;
            return KotlinBuiltIns.isUnderKotlinPackage(p0);
        }

        public static FqNameUnsafe getClassFqNameUnsafe(ClassicTypeSystemContext $this, TypeConstructorMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof TypeConstructor)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = ((TypeConstructor) receiver).mo2047getDeclarationDescriptor();
            Intrinsics.checkNotNull(classifierDescriptorMo2047getDeclarationDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return DescriptorUtilsKt.getFqNameUnsafe((ClassDescriptor) classifierDescriptorMo2047getDeclarationDescriptor);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(final ClassicTypeSystemContext $this, RigidTypeMarker type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (!(type instanceof SimpleType)) {
                Object $this$errorMessage$iv = "ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.getOrCreateKotlinClass(type.getClass());
                throw new IllegalArgumentException($this$errorMessage$iv.toString());
            }
            final TypeSubstitutor substitutor = TypeConstructorSubstitution.Companion.create((KotlinType) type).buildSubstitutor();
            return new TypeCheckerState.SupertypesPolicy.DoCustomTransform() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext$substitutionSupertypePolicy$2
                @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
                /* JADX INFO: renamed from: transformType */
                public SimpleTypeMarker mo2051transformType(TypeCheckerState state, KotlinTypeMarker type2) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(type2, "type");
                    ClassicTypeSystemContext classicTypeSystemContext = $this;
                    TypeSubstitutor typeSubstitutor = substitutor;
                    Object objLowerBoundIfFlexible = $this.lowerBoundIfFlexible(type2);
                    Intrinsics.checkNotNull(objLowerBoundIfFlexible, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                    KotlinType kotlinTypeSafeSubstitute = typeSubstitutor.safeSubstitute((KotlinType) objLowerBoundIfFlexible, Variance.INVARIANT);
                    Intrinsics.checkNotNullExpressionValue(kotlinTypeSafeSubstitute, "safeSubstitute(...)");
                    SimpleTypeMarker simpleTypeMarkerAsRigidType = classicTypeSystemContext.asRigidType((KotlinTypeMarker) kotlinTypeSafeSubstitute);
                    Intrinsics.checkNotNull(simpleTypeMarkerAsRigidType);
                    return simpleTypeMarkerAsRigidType;
                }
            };
        }

        public static boolean isTypeVariableType(ClassicTypeSystemContext $this, KotlinTypeMarker receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return (receiver instanceof UnwrappedType) && (((UnwrappedType) receiver).getConstructor() instanceof NewTypeVariableConstructor);
        }

        public static boolean isK2(ClassicTypeSystemContext $this) {
            return false;
        }
    }
}
