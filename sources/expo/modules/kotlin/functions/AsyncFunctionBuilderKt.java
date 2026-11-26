package expo.modules.kotlin.functions;

import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.TypeDescriptorOfKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u001e\b\u0004\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\b\u001aK\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001*\u00020\u00032$\b\u0004\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\f\u001aY\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001*\u00020\u00032*\b\u0004\u0010\u0004\u001a$\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000eH\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001ag\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001\"\u0006\b\u0003\u0010\u0010\u0018\u0001*\u00020\u000320\b\u0004\u0010\u0004\u001a*\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011H\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001au\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001\"\u0006\b\u0003\u0010\u0010\u0018\u0001\"\u0006\b\u0004\u0010\u0013\u0018\u0001*\u00020\u000326\b\u0004\u0010\u0004\u001a0\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0014H\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a\u0083\u0001\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001\"\u0006\b\u0003\u0010\u0010\u0018\u0001\"\u0006\b\u0004\u0010\u0013\u0018\u0001\"\u0006\b\u0005\u0010\u0016\u0018\u0001*\u00020\u00032<\b\u0004\u0010\u0004\u001a6\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u0002H\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0017H\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a\u0091\u0001\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001\"\u0006\b\u0003\u0010\u0010\u0018\u0001\"\u0006\b\u0004\u0010\u0013\u0018\u0001\"\u0006\b\u0005\u0010\u0016\u0018\u0001\"\u0006\b\u0006\u0010\u0019\u0018\u0001*\u00020\u00032B\b\u0004\u0010\u0004\u001a<\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001aH\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\u001b\u001a\u009f\u0001\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001\"\u0006\b\u0003\u0010\u0010\u0018\u0001\"\u0006\b\u0004\u0010\u0013\u0018\u0001\"\u0006\b\u0005\u0010\u0016\u0018\u0001\"\u0006\b\u0006\u0010\u0019\u0018\u0001\"\u0006\b\u0007\u0010\u001c\u0018\u0001*\u00020\u00032H\b\u0004\u0010\u0004\u001aB\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u0019\u0012\u0004\u0012\u0002H\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001dH\u0086\fø\u0001\u0000¢\u0006\u0002\u0010\u001e\u001a\u00ad\u0001\u0010\u0000\u001a\u00020\t\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001\"\u0006\b\u0003\u0010\u0010\u0018\u0001\"\u0006\b\u0004\u0010\u0013\u0018\u0001\"\u0006\b\u0005\u0010\u0016\u0018\u0001\"\u0006\b\u0006\u0010\u0019\u0018\u0001\"\u0006\b\u0007\u0010\u001c\u0018\u0001\"\u0006\b\b\u0010\u001f\u0018\u0001*\u00020\u00032N\b\u0004\u0010\u0004\u001aH\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u0019\u0012\u0004\u0012\u0002H\u001c\u0012\u0004\u0012\u0002H\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070 H\u0086\fø\u0001\u0000¢\u0006\u0002\u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\""}, d2 = {"Coroutine", "Lexpo/modules/kotlin/functions/BaseAsyncFunctionComponent;", "R", "Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function1;)Lexpo/modules/kotlin/functions/BaseAsyncFunctionComponent;", "Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P0", "Lkotlin/Function2;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function2;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P1", "Lkotlin/Function3;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function3;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P2", "Lkotlin/Function4;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function4;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P3", "Lkotlin/Function5;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function5;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P4", "Lkotlin/Function6;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function6;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P5", "Lkotlin/Function7;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function7;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P6", "Lkotlin/Function8;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function8;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P7", "Lkotlin/Function9;", "(Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;Lkotlin/jvm/functions/Function9;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AsyncFunctionBuilderKt {
    public static final /* synthetic */ <R> BaseAsyncFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SuspendFunctionComponent it$iv = new SuspendFunctionComponent($this$Coroutine.getName(), new AnyType[0], new AsyncFunctionBuilder.C01011(block, null));
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return it$iv;
    }

    public static final /* synthetic */ <R, P0> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function2<? super P0, ? super Continuation<? super R>, ? extends Object> block) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        AnyType[] anyTypeArr = new AnyType[1];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv$iv;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.C01023(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }

    public static final /* synthetic */ <R, P0, P1> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function3<? super P0, ? super P1, ? super Continuation<? super R>, ? extends Object> block) {
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        AnyType[] anyTypeArr = new AnyType[2];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv != null) {
            anyType = cachedAnyType$iv$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.C01035(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }

    public static final /* synthetic */ <R, P0, P1, P2> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function4<? super P0, ? super P1, ? super P2, ? super Continuation<? super R>, ? extends Object> block) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        AnyType[] anyTypeArr = new AnyType[3];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$5
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
        if (cachedAnyType$iv$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv$iv3, converterProvider$iv$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv$iv3;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.AnonymousClass7(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }

    public static final /* synthetic */ <R, P0, P1, P2, P3> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super Continuation<? super R>, ? extends Object> block) {
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        AnyType[] anyTypeArr = new AnyType[4];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv != null) {
            anyType = cachedAnyType$iv$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
        if (cachedAnyType$iv$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv$iv3, converterProvider$iv$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv$iv4 = $this$cachedAnyType$iv$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv$iv4);
        if (cachedAnyType$iv$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv$iv4));
            } catch (Throwable th8) {
                Result.Companion companion8 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th8));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv$iv4, converterProvider$iv$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv$iv4;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.AnonymousClass9(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }

    public static final /* synthetic */ <R, P0, P1, P2, P3, P4> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super Continuation<? super R>, ? extends Object> block) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        AnyType[] anyTypeArr = new AnyType[5];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$12
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
        if (cachedAnyType$iv$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv$iv3, converterProvider$iv$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv$iv4 = $this$cachedAnyType$iv$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv$iv4);
        if (cachedAnyType$iv$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv$iv4));
                } catch (Throwable th8) {
                    th = th8;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th9) {
                th = th9;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv$iv4, converterProvider$iv$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv$iv5 = $this$cachedAnyType$iv$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv$iv5);
        if (cachedAnyType$iv$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv$iv5));
            } catch (Throwable th10) {
                Result.Companion companion10 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th10));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv$iv5, converterProvider$iv$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv$iv5;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.AnonymousClass11(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }

    public static final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super Continuation<? super R>, ? extends Object> block) {
        Object obj;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        AnyType[] anyTypeArr = new AnyType[6];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$16
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P0");
                            return null;
                        }
                    };
                    obj = "io.github.expo.pika.typeDescriptorOf";
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = "io.github.expo.pika.typeDescriptorOf";
                }
            } catch (Throwable th3) {
                th = th3;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$17
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                    } catch (Throwable th4) {
                        th = th4;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
        if (cachedAnyType$iv$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                } catch (Throwable th7) {
                    th = th7;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv$iv3, converterProvider$iv$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv$iv4 = $this$cachedAnyType$iv$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv$iv4);
        if (cachedAnyType$iv$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv$iv4, converterProvider$iv$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv$iv5 = $this$cachedAnyType$iv$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv$iv5);
        if (cachedAnyType$iv$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv$iv5));
            } catch (Throwable th11) {
                Result.Companion companion10 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th11));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv$iv5, converterProvider$iv$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv$iv6 = $this$cachedAnyType$iv$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv$iv6);
        if (cachedAnyType$iv$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$21
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv$iv6));
            } catch (Throwable th12) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th12));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv$iv6, converterProvider$iv$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv$iv6;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.AnonymousClass13(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }

    public static final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super Continuation<? super R>, ? extends Object> block) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        AnyType[] anyTypeArr = new AnyType[7];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$23
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
        if (cachedAnyType$iv$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$24
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv$iv3, converterProvider$iv$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv$iv4 = $this$cachedAnyType$iv$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv$iv4);
        if (cachedAnyType$iv$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$25
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv$iv4, converterProvider$iv$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv$iv5 = $this$cachedAnyType$iv$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv$iv5);
        if (cachedAnyType$iv$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$26
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv$iv5, converterProvider$iv$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv$iv6 = $this$cachedAnyType$iv$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv$iv6);
        if (cachedAnyType$iv$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$27
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv$iv6, converterProvider$iv$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv$iv7 = $this$cachedAnyType$iv$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv$iv7);
        if (cachedAnyType$iv$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$28
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv$iv7, converterProvider$iv$iv);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv$iv7;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.AnonymousClass15(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }

    public static final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> SuspendFunctionComponent Coroutine(AsyncFunctionBuilder $this$Coroutine, Function9<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? super Continuation<? super R>, ? extends Object> block) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Object objM752constructorimpl8;
        Intrinsics.checkNotNullParameter($this$Coroutine, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String name = $this$Coroutine.getName();
        TypeConverterProvider converterProvider$iv$iv = $this$Coroutine.getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        Intrinsics.reifiedOperationMarker(4, "P7");
        AnyType[] anyTypeArr = new AnyType[8];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$29
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$30
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl8 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl8 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl8)) {
                objM752constructorimpl8 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl8;
            if (typeDescriptor$iv$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
        if (cachedAnyType$iv$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$31
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv$iv3, converterProvider$iv$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv$iv4 = $this$cachedAnyType$iv$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv$iv4);
        if (cachedAnyType$iv$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$32
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv$iv4, converterProvider$iv$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv$iv5 = $this$cachedAnyType$iv$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv$iv5);
        if (cachedAnyType$iv$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$33
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv$iv5, converterProvider$iv$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv$iv6 = $this$cachedAnyType$iv$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv$iv6);
        if (cachedAnyType$iv$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$34
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv$iv6, converterProvider$iv$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv$iv7 = $this$cachedAnyType$iv$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv$iv7);
        if (cachedAnyType$iv$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$35
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv$iv7, converterProvider$iv$iv);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv$iv7;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P7");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P7");
        Pair key$iv$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        AnyType cachedAnyType$iv$iv$iv8 = $this$cachedAnyType$iv$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv$iv8);
        if (cachedAnyType$iv$iv$iv8 == null) {
            try {
                Result.Companion companion15 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P7");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv8 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilderKt$Coroutine$$inlined$SuspendBody$36
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P7");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv$iv8));
            } catch (Throwable th15) {
                Result.Companion companion16 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th15));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv8 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv8 == null) {
                Intrinsics.reifiedOperationMarker(6, "P7");
                typeDescriptor$iv$iv$iv$iv8 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv8 = new AnyType(typeDescriptor$iv$iv$iv$iv8, converterProvider$iv$iv);
        }
        anyTypeArr[7] = cachedAnyType$iv$iv$iv8;
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AsyncFunctionBuilder.AnonymousClass17(block, null));
        SuspendFunctionComponent it$iv = suspendFunctionComponent;
        $this$Coroutine.setAsyncFunctionComponent(it$iv);
        return suspendFunctionComponent;
    }
}
