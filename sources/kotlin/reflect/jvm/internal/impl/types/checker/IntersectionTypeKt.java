package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class IntersectionTypeKt {
    public static final UnwrappedType intersectTypes(Collection<? extends UnwrappedType> types) {
        SimpleType lowerBound;
        Intrinsics.checkNotNullParameter(types, "types");
        switch (types.size()) {
            case 0:
                throw new IllegalStateException("Expected some types".toString());
            case 1:
                return (UnwrappedType) CollectionsKt.single(types);
            default:
                boolean hasFlexibleTypes = false;
                boolean hasErrorType = false;
                Collection<? extends UnwrappedType> $this$map$iv = types;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator it = $this$map$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        List lowerBounds = (List) destination$iv$iv;
                        if (hasErrorType) {
                            return ErrorUtils.createErrorType(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, types.toString());
                        }
                        if (!hasFlexibleTypes) {
                            return TypeIntersector.INSTANCE.intersectTypes$descriptors(lowerBounds);
                        }
                        Collection<? extends UnwrappedType> $this$map$iv2 = types;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv : $this$map$iv2) {
                            destination$iv$iv2.add(FlexibleTypesKt.upperIfFlexible((UnwrappedType) item$iv$iv));
                        }
                        List upperBounds = (List) destination$iv$iv2;
                        return KotlinTypeFactory.flexibleType(TypeIntersector.INSTANCE.intersectTypes$descriptors(lowerBounds), TypeIntersector.INSTANCE.intersectTypes$descriptors(upperBounds));
                    }
                    Object item$iv$iv2 = it.next();
                    UnwrappedType it2 = (UnwrappedType) item$iv$iv2;
                    hasErrorType = hasErrorType || KotlinTypeKt.isError(it2);
                    if (it2 instanceof SimpleType) {
                        lowerBound = (SimpleType) it2;
                    } else {
                        if (!(it2 instanceof FlexibleType)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (DynamicTypesKt.isDynamic(it2)) {
                            return it2;
                        }
                        hasFlexibleTypes = true;
                        lowerBound = ((FlexibleType) it2).getLowerBound();
                    }
                    destination$iv$iv.add(lowerBound);
                }
                break;
        }
    }
}
