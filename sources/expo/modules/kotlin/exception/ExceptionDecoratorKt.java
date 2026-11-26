package expo.modules.kotlin.exception;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExceptionDecorator.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aL\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012#\b\u0004\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001ah\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\f2#\b\u0004\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032)\b\u0004\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r¢\u0006\u0002\b\u0010H\u0080H¢\u0006\u0002\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"exceptionDecorator", "T", "decoratorBlock", "Lkotlin/Function1;", "Lexpo/modules/kotlin/exception/CodedException;", "Lkotlin/ParameterName;", "name", "e", "", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ExceptionDecoratorKt {

    /* JADX INFO: renamed from: expo.modules.kotlin.exception.ExceptionDecoratorKt$exceptionDecorator$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExceptionDecorator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.exception.ExceptionDecoratorKt", f = "ExceptionDecorator.kt", i = {0, 0, 0, 0}, l = {23}, m = "exceptionDecorator", n = {"$this$exceptionDecorator", "decoratorBlock", "block", "$i$f$exceptionDecorator"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExceptionDecoratorKt.exceptionDecorator(null, null, null, this);
        }
    }

    public static final <T> T exceptionDecorator(Function1<? super CodedException, ? extends Throwable> decoratorBlock, Function0<? extends T> block) throws Throwable {
        UnexpectedException codedException;
        Intrinsics.checkNotNullParameter(decoratorBlock, "decoratorBlock");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke();
        } catch (Throwable e) {
            if (e instanceof CodedException) {
                codedException = (CodedException) e;
            } else {
                codedException = e instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e).getCode(), ((expo.modules.core.errors.CodedException) e).getMessage(), ((expo.modules.core.errors.CodedException) e).getCause()) : new UnexpectedException(e);
            }
            Throwable $this$toCodedException$iv = decoratorBlock.invoke(codedException);
            throw $this$toCodedException$iv;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object exceptionDecorator(CoroutineScope $this$exceptionDecorator, Function1<? super CodedException, ? extends Throwable> function1, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable e;
        UnexpectedException codedException;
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
                try {
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable($this$exceptionDecorator);
                    anonymousClass1.L$1 = function1;
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.label = 1;
                    Object objInvoke = function2.invoke($this$exceptionDecorator, anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objInvoke;
                } catch (Throwable th) {
                    e = th;
                }
                break;
            case 1:
                int i = anonymousClass1.I$0;
                function1 = (Function1) anonymousClass1.L$1;
                try {
                    ResultKt.throwOnFailure($result);
                    return $result;
                } catch (Throwable th2) {
                    e = th2;
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Throwable $this$toCodedException$iv = e;
        if ($this$toCodedException$iv instanceof CodedException) {
            codedException = (CodedException) $this$toCodedException$iv;
        } else {
            codedException = $this$toCodedException$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getCause()) : new UnexpectedException($this$toCodedException$iv);
        }
        throw function1.invoke(codedException);
    }

    private static final <T> Object exceptionDecorator$$forInline(CoroutineScope $this$exceptionDecorator, Function1<? super CodedException, ? extends Throwable> function1, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        UnexpectedException codedException;
        try {
            return function2.invoke($this$exceptionDecorator, continuation);
        } catch (Throwable e) {
            if (e instanceof CodedException) {
                codedException = (CodedException) e;
            } else {
                codedException = e instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e).getCode(), ((expo.modules.core.errors.CodedException) e).getMessage(), ((expo.modules.core.errors.CodedException) e).getCause()) : new UnexpectedException(e);
            }
            Throwable $this$toCodedException$iv = function1.invoke(codedException);
            throw $this$toCodedException$iv;
        }
    }
}
