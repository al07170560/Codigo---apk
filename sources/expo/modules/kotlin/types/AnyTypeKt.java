package expo.modules.kotlin.types;

import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.TypeDescriptorOfKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: AnyType.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0086\b\u001a\u0015\u0010\u0005\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0001H\u0086\b¨\u0006\u0007"}, d2 = {"toAnyType", "Lexpo/modules/kotlin/types/AnyType;", "T", "converterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "inheritFrom", "", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnyTypeKt {
    public static /* synthetic */ AnyType toAnyType$default(TypeConverterProvider converterProvider, int i, Object obj) {
        Object objM752constructorimpl;
        if ((i & 1) != 0) {
            converterProvider = null;
        }
        AnyTypeCache $this$cachedAnyType$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "T");
        Pair key$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType = $this$cachedAnyType$iv.getTypesMap().get(key$iv);
        if (cachedAnyType != null) {
            return cachedAnyType;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv = AnyTypeKt$toAnyType$$inlined$typeDescriptorOf$1.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv, kTypeProvider$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor$iv = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor$iv == null) {
            Intrinsics.reifiedOperationMarker(6, "T");
            typeDescriptor$iv = TypeDescriptorKt.toTypeDescriptor(null);
        }
        return new AnyType(typeDescriptor$iv, converterProvider);
    }

    public static final /* synthetic */ <T> AnyType toAnyType(TypeConverterProvider converterProvider) {
        Object objM752constructorimpl;
        AnyTypeCache $this$cachedAnyType$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "T");
        Pair key$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType = $this$cachedAnyType$iv.getTypesMap().get(key$iv);
        if (cachedAnyType != null) {
            return cachedAnyType;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv = AnyTypeKt$toAnyType$$inlined$typeDescriptorOf$1.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv, kTypeProvider$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor$iv = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor$iv == null) {
            Intrinsics.reifiedOperationMarker(6, "T");
            typeDescriptor$iv = TypeDescriptorKt.toTypeDescriptor(null);
        }
        return new AnyType(typeDescriptor$iv, converterProvider);
    }

    public static final /* synthetic */ <T> boolean inheritFrom(AnyType $this$inheritFrom) {
        Intrinsics.checkNotNullParameter($this$inheritFrom, "<this>");
        TypeDescriptor this_$iv = $this$inheritFrom.getTypeDescriptor();
        Class<?> jClass = this_$iv.getTypeInfo().getJClass();
        Intrinsics.reifiedOperationMarker(4, "T");
        return Object.class.isAssignableFrom(jClass);
    }
}
