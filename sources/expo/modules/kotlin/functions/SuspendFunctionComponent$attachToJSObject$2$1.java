package expo.modules.kotlin.functions;

import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.FunctionCallException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: SuspendFunctionComponent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.kotlin.functions.SuspendFunctionComponent$attachToJSObject$2$1", f = "SuspendFunctionComponent.kt", i = {0, 0, 0, 0, 0, 0}, l = {47}, m = "invokeSuspend", n = {"$this$launch", "$this$exceptionDecorator$iv", "$completion", "$this$invokeSuspend_u24lambda_u241", "$i$f$exceptionDecorator", "$i$a$-exceptionDecorator-SuspendFunctionComponent$attachToJSObject$2$1$2"}, s = {"L$0", "L$1", "L$5", "L$6", "I$0", "I$1"})
final class SuspendFunctionComponent$attachToJSObject$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppContext $appContext;
    final /* synthetic */ Object[] $args;
    final /* synthetic */ String $moduleName;
    final /* synthetic */ PromiseImpl $promiseImpl;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ SuspendFunctionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SuspendFunctionComponent$attachToJSObject$2$1(PromiseImpl promiseImpl, SuspendFunctionComponent suspendFunctionComponent, String str, Object[] objArr, AppContext appContext, Continuation<? super SuspendFunctionComponent$attachToJSObject$2$1> continuation) {
        super(2, continuation);
        this.$promiseImpl = promiseImpl;
        this.this$0 = suspendFunctionComponent;
        this.$moduleName = str;
        this.$args = objArr;
        this.$appContext = appContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SuspendFunctionComponent$attachToJSObject$2$1 suspendFunctionComponent$attachToJSObject$2$1 = new SuspendFunctionComponent$attachToJSObject$2$1(this.$promiseImpl, this.this$0, this.$moduleName, this.$args, this.$appContext, continuation);
        suspendFunctionComponent$attachToJSObject$2$1.L$0 = obj;
        return suspendFunctionComponent$attachToJSObject$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SuspendFunctionComponent$attachToJSObject$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b1 A[Catch: all -> 0x00ba, TryCatch #3 {all -> 0x00ba, blocks: (B:21:0x00ab, B:23:0x00b1, B:24:0x00b4), top: B:65:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:33:0x00c9, B:35:0x00cd, B:37:0x00d1, B:40:0x00f7, B:41:0x0106, B:38:0x00ec, B:39:0x00f4), top: B:61:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1 A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:33:0x00c9, B:35:0x00cd, B:37:0x00d1, B:40:0x00f7, B:41:0x0106, B:38:0x00ec, B:39:0x00f4), top: B:61:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:33:0x00c9, B:35:0x00cd, B:37:0x00d1, B:40:0x00f7, B:41:0x0106, B:38:0x00ec, B:39:0x00f4), top: B:61:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f4 A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:33:0x00c9, B:35:0x00cd, B:37:0x00d1, B:40:0x00f7, B:41:0x0106, B:38:0x00ec, B:39:0x00f4), top: B:61:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        SuspendFunctionComponent suspendFunctionComponent;
        String str;
        PromiseImpl promiseImpl;
        Object result;
        CoroutineScope $this$invokeSuspend_u24lambda_u241;
        Throwable $this$toCodedException$iv;
        UnexpectedException unexpectedException;
        Throwable $this$toCodedException$iv$iv;
        UnexpectedException it;
        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    suspendFunctionComponent = this.this$0;
                    str = this.$moduleName;
                    SuspendFunctionComponent suspendFunctionComponent2 = this.this$0;
                    Object[] objArr = this.$args;
                    AppContext appContext = this.$appContext;
                    promiseImpl = this.$promiseImpl;
                    try {
                        SuspendFunctionComponent$attachToJSObject$2$1 $completion = this;
                        Function3 function3 = suspendFunctionComponent2.body;
                        try {
                            Object[] objArrConvertArgs$default = AnyFunction.convertArgs$default(suspendFunctionComponent2, objArr, appContext, false, 4, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$2 = suspendFunctionComponent;
                            this.L$3 = str;
                            this.L$4 = promiseImpl;
                            this.L$5 = SpillingKt.nullOutSpilledVariable($completion);
                            this.L$6 = $this$launch;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 1;
                            result = function3.invoke($this$launch, objArrConvertArgs$default, this);
                            if (result == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$invokeSuspend_u24lambda_u241 = $this$launch;
                            try {
                                if (CoroutineScopeKt.isActive($this$invokeSuspend_u24lambda_u241)) {
                                    promiseImpl.resolve(result);
                                }
                                Unit unit = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                e$iv = th;
                                $this$toCodedException$iv$iv = e$iv;
                                try {
                                    if ($this$toCodedException$iv$iv instanceof CodedException) {
                                        it = (CodedException) $this$toCodedException$iv$iv;
                                    } else if ($this$toCodedException$iv$iv instanceof expo.modules.core.errors.CodedException) {
                                        it = new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCause());
                                    } else {
                                        it = new UnexpectedException($this$toCodedException$iv$iv);
                                    }
                                    throw new FunctionCallException(suspendFunctionComponent.getName(), str, it);
                                } catch (Throwable th2) {
                                    e$iv = th2;
                                    if (!this.$promiseImpl.getWasSettled$expo_modules_core_debug()) {
                                        throw e$iv;
                                    }
                                    PromiseImpl promiseImpl2 = this.$promiseImpl;
                                    $this$toCodedException$iv = e$iv;
                                    if ($this$toCodedException$iv instanceof CodedException) {
                                        unexpectedException = (CodedException) $this$toCodedException$iv;
                                    } else if ($this$toCodedException$iv instanceof expo.modules.core.errors.CodedException) {
                                        unexpectedException = new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getCause());
                                    } else {
                                        unexpectedException = new UnexpectedException($this$toCodedException$iv);
                                    }
                                    promiseImpl2.reject(unexpectedException);
                                    return Unit.INSTANCE;
                                }
                            }
                        } catch (Throwable th3) {
                            e$iv = th3;
                            $this$toCodedException$iv$iv = e$iv;
                            if ($this$toCodedException$iv$iv instanceof CodedException) {
                                it = (CodedException) $this$toCodedException$iv$iv;
                            } else if ($this$toCodedException$iv$iv instanceof expo.modules.core.errors.CodedException) {
                                it = new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCause());
                            } else {
                                it = new UnexpectedException($this$toCodedException$iv$iv);
                            }
                            throw new FunctionCallException(suspendFunctionComponent.getName(), str, it);
                        }
                    } catch (Throwable th4) {
                        e$iv = th4;
                    }
                } catch (Throwable th5) {
                    e$iv = th5;
                    if (!this.$promiseImpl.getWasSettled$expo_modules_core_debug()) {
                        throw e$iv;
                    }
                    PromiseImpl promiseImpl3 = this.$promiseImpl;
                    $this$toCodedException$iv = e$iv;
                    if ($this$toCodedException$iv instanceof CodedException) {
                        unexpectedException = (CodedException) $this$toCodedException$iv;
                    } else if ($this$toCodedException$iv instanceof expo.modules.core.errors.CodedException) {
                        unexpectedException = new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv).getCause());
                    } else {
                        unexpectedException = new UnexpectedException($this$toCodedException$iv);
                    }
                    promiseImpl3.reject(unexpectedException);
                }
                break;
            case 1:
                int i = this.I$1;
                int i2 = this.I$0;
                $this$invokeSuspend_u24lambda_u241 = (CoroutineScope) this.L$6;
                promiseImpl = (PromiseImpl) this.L$4;
                str = (String) this.L$3;
                suspendFunctionComponent = (SuspendFunctionComponent) this.L$2;
                try {
                    ResultKt.throwOnFailure($result);
                    result = $result;
                    if (CoroutineScopeKt.isActive($this$invokeSuspend_u24lambda_u241)) {
                        promiseImpl.resolve(result);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                } catch (Throwable th6) {
                    e$iv = th6;
                    $this$toCodedException$iv$iv = e$iv;
                    if ($this$toCodedException$iv$iv instanceof CodedException) {
                        it = (CodedException) $this$toCodedException$iv$iv;
                    } else if ($this$toCodedException$iv$iv instanceof expo.modules.core.errors.CodedException) {
                        it = new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException$iv$iv).getCause());
                    } else {
                        it = new UnexpectedException($this$toCodedException$iv$iv);
                    }
                    throw new FunctionCallException(suspendFunctionComponent.getName(), str, it);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
