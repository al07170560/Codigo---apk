package expo.modules.kotlin.types;

import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor$params$1$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"isPrimitiveArray", "", "typeDescriptor", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ArrayTypeConverterKt {
    public static final boolean isPrimitiveArray(TypeDescriptor typeDescriptor) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        Class<?> jClass = typeDescriptor.getTypeInfo().getJClass();
        if (!Intrinsics.areEqual(jClass, boolean[].class) && !Intrinsics.areEqual(jClass, byte[].class) && !Intrinsics.areEqual(jClass, char[].class) && !Intrinsics.areEqual(jClass, short[].class) && !Intrinsics.areEqual(jClass, int[].class) && !Intrinsics.areEqual(jClass, long[].class) && !Intrinsics.areEqual(jClass, float[].class) && !Intrinsics.areEqual(jClass, double[].class)) {
            return false;
        }
        RawTypeDescriptor typeInfo = typeDescriptor.getTypeInfo();
        if (typeInfo instanceof RawTypeDescriptor.Simple) {
            listEmptyList = CollectionsKt.emptyList();
        } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv = ((RawTypeDescriptor.Parameterized) typeDescriptor.getTypeInfo()).getParams();
            Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv, 10));
            int index$iv$iv$iv = 0;
            for (Object item$iv$iv$iv : $this$mapIndexed$iv$iv) {
                int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                if (index$iv$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(typeDescriptor, index$iv$iv$iv)));
                index$iv$iv$iv = index$iv$iv$iv2;
            }
            listEmptyList = (List) destination$iv$iv$iv;
        } else {
            if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        return listEmptyList.isEmpty();
    }
}
