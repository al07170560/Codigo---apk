package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;

/* JADX INFO: compiled from: KCallables.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\u001a\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0007\u001a6\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u00022\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00160\u0015\"\u0004\u0018\u00010\u0016H\u0087@¢\u0006\u0002\u0010\u0017\u001a4\u0010\u0018\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u00022\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0019H\u0087@¢\u0006\u0002\u0010\u001a\"$\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"$\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"instanceParameter", "Lkotlin/reflect/KParameter;", "Lkotlin/reflect/KCallable;", "getInstanceParameter$annotations", "(Lkotlin/reflect/KCallable;)V", "getInstanceParameter", "(Lkotlin/reflect/KCallable;)Lkotlin/reflect/KParameter;", "extensionReceiverParameter", "getExtensionReceiverParameter$annotations", "getExtensionReceiverParameter", "valueParameters", "", "getValueParameters$annotations", "getValueParameters", "(Lkotlin/reflect/KCallable;)Ljava/util/List;", "findParameterByName", "name", "", "callSuspend", "R", "args", "", "", "(Lkotlin/reflect/KCallable;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callSuspendBy", "", "(Lkotlin/reflect/KCallable;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class KCallables {

    /* JADX INFO: renamed from: kotlin.reflect.full.KCallables$callSuspend$1, reason: invalid class name */
    /* JADX INFO: compiled from: KCallables.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class AnonymousClass1<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KCallables.callSuspend(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.full.KCallables$callSuspendBy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KCallables.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class C01421<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01421(Continuation<? super C01421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KCallables.callSuspendBy(null, null, this);
        }
    }

    public static /* synthetic */ void getExtensionReceiverParameter$annotations(KCallable kCallable) {
    }

    public static /* synthetic */ void getInstanceParameter$annotations(KCallable kCallable) {
    }

    public static /* synthetic */ void getValueParameters$annotations(KCallable kCallable) {
    }

    public static final KParameter getInstanceParameter(KCallable<?> kCallable) {
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        Iterable $this$singleOrNull$iv = kCallable.getParameters();
        Object single$iv = null;
        boolean found$iv = false;
        for (Object element$iv : $this$singleOrNull$iv) {
            KParameter it = (KParameter) element$iv;
            if (it.getKind() == KParameter.Kind.INSTANCE) {
                if (found$iv) {
                    single$iv = null;
                    return (KParameter) single$iv;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        if (!found$iv) {
            single$iv = null;
        }
        return (KParameter) single$iv;
    }

    public static final KParameter getExtensionReceiverParameter(KCallable<?> kCallable) {
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        Iterable $this$singleOrNull$iv = kCallable.getParameters();
        Object single$iv = null;
        boolean found$iv = false;
        for (Object element$iv : $this$singleOrNull$iv) {
            KParameter it = (KParameter) element$iv;
            if (it.getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                if (found$iv) {
                    single$iv = null;
                    return (KParameter) single$iv;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        if (!found$iv) {
            single$iv = null;
        }
        return (KParameter) single$iv;
    }

    public static final List<KParameter> getValueParameters(KCallable<?> kCallable) {
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        Iterable $this$filter$iv = kCallable.getParameters();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            KParameter it = (KParameter) element$iv$iv;
            if (it.getKind() == KParameter.Kind.VALUE) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public static final KParameter findParameterByName(KCallable<?> kCallable, String name) {
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable $this$singleOrNull$iv = kCallable.getParameters();
        Object single$iv = null;
        boolean found$iv = false;
        for (Object element$iv : $this$singleOrNull$iv) {
            KParameter it = (KParameter) element$iv;
            if (Intrinsics.areEqual(it.getName(), name)) {
                if (found$iv) {
                    single$iv = null;
                    return (KParameter) single$iv;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        if (!found$iv) {
            single$iv = null;
        }
        return (KParameter) single$iv;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <R> Object callSuspend(KCallable<? extends R> kCallable, Object[] args, Continuation<? super R> continuation) {
        AnonymousClass1 anonymousClass1;
        Object result;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!kCallable.isSuspend()) {
                    return kCallable.call(Arrays.copyOf(args, args.length));
                }
                if (!(kCallable instanceof KFunction)) {
                    throw new IllegalArgumentException("Cannot callSuspend on a property " + kCallable + ": suspend properties are not supported yet");
                }
                anonymousClass1.L$0 = kCallable;
                anonymousClass1.L$1 = args;
                anonymousClass1.label = 1;
                Continuation it = anonymousClass1;
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.addSpread(args);
                spreadBuilder.add(it);
                result = kCallable.call(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                kCallable = (KCallable) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                result = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (!Intrinsics.areEqual(((KFunction) kCallable).getReturnType().getClassifier(), Reflection.getOrCreateKotlinClass(Unit.class)) || ((KFunction) kCallable).getReturnType().isMarkedNullable()) ? result : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <R> Object callSuspendBy(KCallable<? extends R> kCallable, Map<KParameter, ? extends Object> map, Continuation<? super R> continuation) throws IllegalCallableAccessException {
        C01421 c01421;
        Object result;
        if (continuation instanceof C01421) {
            c01421 = (C01421) continuation;
            if ((c01421.label & Integer.MIN_VALUE) != 0) {
                c01421.label -= Integer.MIN_VALUE;
            } else {
                c01421 = new C01421(continuation);
            }
        } else {
            c01421 = new C01421(continuation);
        }
        Object $result = c01421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01421.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!kCallable.isSuspend()) {
                    return kCallable.callBy(map);
                }
                if (!(kCallable instanceof KFunction)) {
                    throw new IllegalArgumentException("Cannot callSuspendBy on a property " + kCallable + ": suspend properties are not supported yet");
                }
                KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(kCallable);
                if (kCallableImplAsKCallableImpl == null) {
                    throw new KotlinReflectionInternalError("This callable does not support a default call: " + kCallable);
                }
                c01421.L$0 = kCallable;
                c01421.L$1 = map;
                c01421.L$2 = kCallableImplAsKCallableImpl;
                c01421.label = 1;
                Continuation it = c01421;
                result = kCallableImplAsKCallableImpl.callDefaultMethod$kotlin_reflection(map, it);
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(c01421);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
                break;
            case 1:
                kCallable = (KCallable) c01421.L$0;
                ResultKt.throwOnFailure($result);
                result = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (!Intrinsics.areEqual(((KFunction) kCallable).getReturnType().getClassifier(), Reflection.getOrCreateKotlinClass(Unit.class)) || ((KFunction) kCallable).getReturnType().isMarkedNullable()) ? result : Unit.INSTANCE;
    }
}
