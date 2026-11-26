package expo.modules.kotlin.types.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: TypeDescriptor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toTypeDescriptor", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "Lkotlin/reflect/KType;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TypeDescriptorKt {
    public static final TypeDescriptor toTypeDescriptor(final KType $this$toTypeDescriptor) {
        RawTypeDescriptor.Parameterized rawTypeDescriptor;
        TypeDescriptor typeDescriptor;
        Intrinsics.checkNotNullParameter($this$toTypeDescriptor, "<this>");
        KClassifier classifier = $this$toTypeDescriptor.getClassifier();
        KClass classifier2 = classifier instanceof KClass ? (KClass) classifier : null;
        if (classifier2 == null) {
            throw new IllegalStateException(("Unsupported type: " + $this$toTypeDescriptor).toString());
        }
        boolean isNullable = $this$toTypeDescriptor.isMarkedNullable();
        Iterable $this$map$iv = $this$toTypeDescriptor.getArguments();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            KTypeProjection arg = (KTypeProjection) item$iv$iv;
            if (arg.getVariance() == null) {
                typeDescriptor = new TypeDescriptor(RawTypeDescriptor.Star.INSTANCE, new Function0() { // from class: expo.modules.kotlin.types.descriptors.TypeDescriptorKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TypeDescriptorKt.toTypeDescriptor$lambda$1$lambda$0();
                    }
                });
            } else {
                KType argType = arg.getType();
                if (argType == null) {
                    throw new IllegalStateException(("Type argument is missing for " + $this$toTypeDescriptor).toString());
                }
                typeDescriptor = toTypeDescriptor(argType);
            }
            destination$iv$iv.add(typeDescriptor);
        }
        List params = (List) destination$iv$iv;
        if (params.isEmpty()) {
            rawTypeDescriptor = new RawTypeDescriptor.Simple(JvmClassMappingKt.getJavaClass(classifier2), isNullable, null);
        } else {
            Class javaClass = JvmClassMappingKt.getJavaClass(classifier2);
            List $this$map$iv2 = params;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                TypeDescriptor it = (TypeDescriptor) item$iv$iv2;
                destination$iv$iv2.add(it.getTypeInfo());
            }
            rawTypeDescriptor = new RawTypeDescriptor.Parameterized(javaClass, isNullable, null, (List) destination$iv$iv2);
        }
        return new TypeDescriptor(rawTypeDescriptor, new Function0() { // from class: expo.modules.kotlin.types.descriptors.TypeDescriptorKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeDescriptorKt.toTypeDescriptor$lambda$3($this$toTypeDescriptor);
            }
        });
    }

    static final KType toTypeDescriptor$lambda$1$lambda$0() {
        throw new IllegalStateException("Star projection doesn't have type".toString());
    }

    static final KType toTypeDescriptor$lambda$3(KType $this_toTypeDescriptor) {
        return $this_toTypeDescriptor;
    }
}
