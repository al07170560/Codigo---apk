package expo.modules.kotlin.types.descriptors;

import io.github.expo.pika.PIntrospectionData;
import io.github.expo.pika.PTypeDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: typeDescriptorOf.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001\u001a\u0011\u0010\u0003\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0005\u0018\u0001H\u0081\b\u001a\u0011\u0010\u0006\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0005\u0018\u0001H\u0086\b¨\u0006\u0007"}, d2 = {"toRawTypeDescriptor", "Lexpo/modules/kotlin/types/descriptors/RawTypeDescriptor;", "Lio/github/expo/pika/PTypeDescriptor;", "ctTypeDescriptorOf", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "T", "typeDescriptorOf", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TypeDescriptorOfKt {
    public static final RawTypeDescriptor toRawTypeDescriptor(PTypeDescriptor $this$toRawTypeDescriptor) {
        Intrinsics.checkNotNullParameter($this$toRawTypeDescriptor, "<this>");
        if (!($this$toRawTypeDescriptor instanceof PTypeDescriptor.Concrete)) {
            if (Intrinsics.areEqual($this$toRawTypeDescriptor, PTypeDescriptor.Star.INSTANCE)) {
                return RawTypeDescriptor.Star.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!($this$toRawTypeDescriptor instanceof PTypeDescriptor.Concrete.Parameterized)) {
            return new RawTypeDescriptor.Simple(((PTypeDescriptor.Concrete) $this$toRawTypeDescriptor).getPType().getJClass(), ((PTypeDescriptor.Concrete) $this$toRawTypeDescriptor).getIsNullable(), ((PTypeDescriptor.Concrete) $this$toRawTypeDescriptor).getIntrospection());
        }
        Class<?> jClass = ((PTypeDescriptor.Concrete.Parameterized) $this$toRawTypeDescriptor).getPType().getJClass();
        boolean zIsNullable = ((PTypeDescriptor.Concrete.Parameterized) $this$toRawTypeDescriptor).getIsNullable();
        PIntrospectionData<?> introspection = ((PTypeDescriptor.Concrete.Parameterized) $this$toRawTypeDescriptor).getIntrospection();
        Iterable $this$map$iv = ((PTypeDescriptor.Concrete.Parameterized) $this$toRawTypeDescriptor).getParameters();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            PTypeDescriptor it = (PTypeDescriptor) item$iv$iv;
            destination$iv$iv.add(toRawTypeDescriptor(it));
        }
        return new RawTypeDescriptor.Parameterized(jClass, zIsNullable, introspection, (List) destination$iv$iv);
    }

    public static final /* synthetic */ <T> TypeDescriptor ctTypeDescriptorOf() {
        Intrinsics.reifiedOperationMarker(6, "T");
        PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
        MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
        RawTypeDescriptor typeDescriptor = toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
        Intrinsics.needClassReification();
        Function0 kTypeProvider = new Function0<KType>() { // from class: expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt$ctTypeDescriptorOf$kTypeProvider$1
            @Override // kotlin.jvm.functions.Function0
            public final KType invoke() {
                Intrinsics.reifiedOperationMarker(6, "T");
                return null;
            }
        };
        return new TypeDescriptor(typeDescriptor, kTypeProvider);
    }

    public static final /* synthetic */ <T> TypeDescriptor typeDescriptorOf() {
        Object objM752constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv = toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv = new Function0<KType>() { // from class: expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt$typeDescriptorOf$$inlined$runCatching$lambda$1
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "T");
                    return null;
                }
            };
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv, kTypeProvider$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor != null) {
            return typeDescriptor;
        }
        Intrinsics.reifiedOperationMarker(6, "T");
        return TypeDescriptorKt.toTypeDescriptor(null);
    }
}
