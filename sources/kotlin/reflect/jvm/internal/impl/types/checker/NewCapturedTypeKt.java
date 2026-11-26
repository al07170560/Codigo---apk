package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class NewCapturedTypeKt {
    public static final SimpleType captureFromArguments(SimpleType type, CaptureStatus status) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        List<TypeProjection> listCaptureArguments = captureArguments(type, status);
        if (listCaptureArguments != null) {
            return replaceArguments(type, listCaptureArguments);
        }
        return null;
    }

    private static final SimpleType replaceArguments(UnwrappedType $this$replaceArguments, List<? extends TypeProjection> list) {
        return KotlinTypeFactory.simpleType$default($this$replaceArguments.getAttributes(), $this$replaceArguments.getConstructor(), list, $this$replaceArguments.isMarkedNullable(), (KotlinTypeRefiner) null, 16, (Object) null);
    }

    private static final List<TypeProjection> captureArguments(UnwrappedType type, CaptureStatus status) {
        List<TypeProjection> list;
        UnwrappedType lowerType;
        if (type.getArguments().size() != type.getConstructor().getParameters().size()) {
            return null;
        }
        List<TypeProjection> arguments = type.getArguments();
        List<TypeProjection> $this$all$iv = arguments;
        boolean z = true;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            for (Object element$iv : $this$all$iv) {
                TypeProjection it = (TypeProjection) element$iv;
                if (!(it.getProjectionKind() == Variance.INVARIANT)) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return null;
        }
        List<TypeParameterDescriptor> parameters = type.getConstructor().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        Iterable $this$map$iv = CollectionsKt.zip(arguments, parameters);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            TypeProjection projection = (TypeProjection) pair.component1();
            TypeParameterDescriptor parameter = (TypeParameterDescriptor) pair.component2();
            if (projection.getProjectionKind() != Variance.INVARIANT) {
                if (!projection.isStarProjection() && projection.getProjectionKind() == Variance.IN_VARIANCE) {
                    lowerType = projection.getType().unwrap();
                } else {
                    lowerType = null;
                }
                Intrinsics.checkNotNull(parameter);
                projection = TypeUtilsKt.asTypeProjection(new NewCapturedType(status, lowerType, projection, parameter));
            }
            destination$iv$iv.add(projection);
        }
        List capturedArguments = (List) destination$iv$iv;
        TypeSubstitutor substitutor = TypeConstructorSubstitution.Companion.create(type.getConstructor(), capturedArguments).buildSubstitutor();
        int index = 0;
        int size = arguments.size();
        while (index < size) {
            TypeProjection oldProjection = arguments.get(index);
            TypeProjection newProjection = (TypeProjection) capturedArguments.get(index);
            if (oldProjection.getProjectionKind() == Variance.INVARIANT) {
                list = arguments;
            } else {
                Iterable upperBounds = type.getConstructor().getParameters().get(index).getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                Iterable $this$mapTo$iv = upperBounds;
                Collection destination$iv = (List) new ArrayList();
                for (Object item$iv : $this$mapTo$iv) {
                    KotlinType it2 = (KotlinType) item$iv;
                    destination$iv.add(KotlinTypePreparator.Default.INSTANCE.prepareType((KotlinTypeMarker) substitutor.safeSubstitute(it2, Variance.INVARIANT).unwrap()));
                    arguments = arguments;
                }
                list = arguments;
                List capturedTypeSupertypes = (List) destination$iv;
                if (!oldProjection.isStarProjection() && oldProjection.getProjectionKind() == Variance.OUT_VARIANCE) {
                    capturedTypeSupertypes.add(KotlinTypePreparator.Default.INSTANCE.prepareType((KotlinTypeMarker) oldProjection.getType().unwrap()));
                }
                KotlinType type2 = newProjection.getType();
                Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                NewCapturedType capturedType = (NewCapturedType) type2;
                capturedType.getConstructor().initializeSupertypes(capturedTypeSupertypes);
            }
            index++;
            arguments = list;
        }
        return capturedArguments;
    }
}
