package expo.modules.fetch;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import expo.modules.core.logging.LoggerUtilsKt;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: NativeResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010+\u001a\u00020,H\u0016J\u0006\u0010-\u001a\u00020,J\b\u0010.\u001a\u0004\u0018\u00010/J\u0006\u00100\u001a\u00020,J\u0006\u00101\u001a\u00020,J(\u00102\u001a\u00020,2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e042\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020,0\u0016J\u0018\u00106\u001a\u00020,2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\u0018\u0010;\u001a\u00020,2\u0006\u00107\u001a\u0002082\u0006\u0010<\u001a\u00020=H\u0016J!\u0010>\u001a\u00020\u00172\u0012\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0@\"\u00020\u000eH\u0002¢\u0006\u0002\u0010AJ\u0010\u0010B\u001a\u00020\u00192\u0006\u0010<\u001a\u00020=H\u0002J\u0016\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020EH\u0082@¢\u0006\u0002\u0010FR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8B@BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170\u0016j\u0002`\u00180\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR.\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\u000e\u0010\r\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006H"}, d2 = {"Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Lokhttp3/Callback;", "appContext", "Lexpo/modules/kotlin/AppContext;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lexpo/modules/kotlin/AppContext;Lkotlinx/coroutines/CoroutineScope;)V", "sink", "Lexpo/modules/fetch/ResponseSink;", "getSink", "()Lexpo/modules/fetch/ResponseSink;", "value", "Lexpo/modules/fetch/ResponseState;", "state", "getState", "()Lexpo/modules/fetch/ResponseState;", "setState", "(Lexpo/modules/fetch/ResponseState;)V", "stateChangeOnceListeners", "", "Lkotlin/Function1;", "", "Lexpo/modules/fetch/StateChangeListener;", "Lexpo/modules/fetch/NativeResponseInit;", "responseInit", "getResponseInit", "()Lexpo/modules/fetch/NativeResponseInit;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "getError", "()Ljava/lang/Exception;", "redirectMode", "Lexpo/modules/fetch/NativeRequestRedirect;", "getRedirectMode", "()Lexpo/modules/fetch/NativeRequestRedirect;", "setRedirectMode", "(Lexpo/modules/fetch/NativeRequestRedirect;)V", "bodyUsed", "getBodyUsed", "()Z", "deallocate", "", "onStarted", "startStreaming", "", "cancelStreaming", "emitRequestCanceled", "waitForStates", "states", "", "callback", "onFailure", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lokhttp3/Response;", "isInvalidState", "validStates", "", "([Lexpo/modules/fetch/ResponseState;)Z", "createResponseInit", "pumpResponseBodyStream", "stream", "Lokio/BufferedSource;", "(Lokio/BufferedSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "expo_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeResponse extends SharedObject implements Callback {
    private static final String TAG = NativeResponse.class.getSimpleName();
    private final CoroutineScope coroutineScope;
    private Exception error;
    private NativeRequestRedirect redirectMode;
    private NativeResponseInit responseInit;
    private final ResponseSink sink;
    private ResponseState state;
    private final List<Function1<ResponseState, Boolean>> stateChangeOnceListeners;

    /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$pumpResponseBodyStream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NativeResponse.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.fetch.NativeResponse", f = "NativeResponse.kt", i = {0}, l = {197}, m = "pumpResponseBodyStream", n = {"stream"}, s = {"L$0"})
    static final class C00881 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00881(Continuation<? super C00881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NativeResponse.this.pumpResponseBodyStream(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeResponse(AppContext appContext, CoroutineScope coroutineScope) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.sink = new ResponseSink();
        this.state = ResponseState.INITIALIZED;
        this.stateChangeOnceListeners = new ArrayList();
    }

    public final ResponseSink getSink() {
        return this.sink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResponseState getState() {
        ResponseState responseState;
        synchronized (this) {
            responseState = this.state;
        }
        return responseState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(ResponseState value) {
        synchronized (this) {
            this.state = value;
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new NativeResponse$state$3(this, value, null), 3, null);
    }

    public final NativeResponseInit getResponseInit() {
        return this.responseInit;
    }

    public final Exception getError() {
        return this.error;
    }

    public final NativeRequestRedirect getRedirectMode() {
        return this.redirectMode;
    }

    public final void setRedirectMode(NativeRequestRedirect nativeRequestRedirect) {
        this.redirectMode = nativeRequestRedirect;
    }

    public final boolean getBodyUsed() {
        return this.sink.getBodyUsed();
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void deallocate() {
        this.sink.finalize(false);
        super.deallocate();
    }

    public final void onStarted() {
        if (isInvalidState(ResponseState.INITIALIZED)) {
            return;
        }
        setState(ResponseState.STARTED);
    }

    public final byte[] startStreaming() {
        if (isInvalidState(ResponseState.RESPONSE_RECEIVED, ResponseState.BODY_COMPLETED)) {
            return null;
        }
        if (getState() == ResponseState.RESPONSE_RECEIVED) {
            setState(ResponseState.BODY_STREAMING_STARTED);
            byte[] queuedData = this.sink.finalize(false).array();
            emit("didReceiveResponseData", queuedData);
        } else if (getState() == ResponseState.BODY_COMPLETED) {
            byte[] queuedData2 = this.sink.finalize(false).array();
            return queuedData2;
        }
        return null;
    }

    public final void cancelStreaming() {
        if (isInvalidState(ResponseState.BODY_STREAMING_STARTED)) {
            return;
        }
        setState(ResponseState.BODY_STREAMING_CANCELED);
    }

    public final void emitRequestCanceled() {
        FetchRequestCanceledException error = new FetchRequestCanceledException();
        this.error = error;
        if (getState() == ResponseState.BODY_STREAMING_STARTED) {
            emit("didFailWithError", LoggerUtilsKt.localizedMessageWithCauseLocalizedMessage(error));
        }
        setState(ResponseState.ERROR_RECEIVED);
    }

    public final void waitForStates(final List<? extends ResponseState> states, final Function1<? super ResponseState, Unit> callback) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (states.contains(getState())) {
            callback.invoke(getState());
        } else {
            this.stateChangeOnceListeners.add(new Function1() { // from class: expo.modules.fetch.NativeResponse$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(NativeResponse.waitForStates$lambda$2(states, callback, (ResponseState) obj));
                }
            });
        }
    }

    static final boolean waitForStates$lambda$2(List $states, Function1 $callback, ResponseState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if ($states.contains(newState)) {
            $callback.invoke(newState);
            return true;
        }
        return false;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(e, "e");
        if (Intrinsics.areEqual(e.getMessage(), "Canceled") || isInvalidState(ResponseState.STARTED, ResponseState.RESPONSE_RECEIVED, ResponseState.BODY_STREAMING_STARTED, ResponseState.BODY_STREAMING_CANCELED)) {
            return;
        }
        if (getState() == ResponseState.BODY_STREAMING_STARTED) {
            emit("didFailWithError", LoggerUtilsKt.localizedMessageWithCauseLocalizedMessage(e));
        }
        this.error = e;
        setState(ResponseState.ERROR_RECEIVED);
        emit("readyForJSFinalization");
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isRedirect() && this.redirectMode == NativeRequestRedirect.ERROR) {
            response.close();
            FetchRedirectException error = new FetchRedirectException();
            this.error = error;
            if (getState() == ResponseState.BODY_STREAMING_STARTED) {
                emit("didFailWithError", LoggerUtilsKt.localizedMessageWithCauseLocalizedMessage(error));
            }
            setState(ResponseState.ERROR_RECEIVED);
            emit("readyForJSFinalization");
            return;
        }
        this.responseInit = createResponseInit(response);
        setState(ResponseState.RESPONSE_RECEIVED);
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(response, this, null), 3, null);
    }

    /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$onResponse$1, reason: invalid class name */
    /* JADX INFO: compiled from: NativeResponse.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.fetch.NativeResponse$onResponse$1", f = "NativeResponse.kt", i = {0, 1, 2}, l = {146, 150, 150}, m = "invokeSuspend", n = {"stream", "stream", "stream"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Response $response;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ NativeResponse this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Response response, NativeResponse nativeResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = response;
            this.this$0 = nativeResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0082 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0083  */
        /* JADX WARN: Code duplicated, block: B:28:0x008f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            BufferedSource source;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            ?? WithContext = 0;
            try {
                switch (r1) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ResponseBody responseBodyBody = this.$response.body();
                        if (responseBodyBody == null || (source = responseBodyBody.getSource()) == null) {
                            return Unit.INSTANCE;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(source);
                        this.label = 1;
                        Object objPumpResponseBodyStream = this.this$0.pumpResponseBodyStream(source, this);
                        r1 = source;
                        if (objPumpResponseBodyStream == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(r1);
                        this.label = 2;
                        WithContext = BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getIO()), new C00061(this.$response, null), this);
                        if (WithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.this$0.getState() == ResponseState.BODY_STREAMING_STARTED) {
                            this.this$0.emit("didComplete");
                        }
                        this.this$0.setState(ResponseState.BODY_COMPLETED);
                        this.this$0.emit("readyForJSFinalization");
                        return Unit.INSTANCE;
                    case 1:
                        BufferedSource bufferedSource = (BufferedSource) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r1 = bufferedSource;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(r1);
                        this.label = 2;
                        WithContext = BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getIO()), new C00061(this.$response, null), this);
                        if (WithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.this$0.getState() == ResponseState.BODY_STREAMING_STARTED) {
                            this.this$0.emit("didComplete");
                        }
                        this.this$0.setState(ResponseState.BODY_COMPLETED);
                        this.this$0.emit("readyForJSFinalization");
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        if (this.this$0.getState() == ResponseState.BODY_STREAMING_STARTED) {
                            this.this$0.emit("didComplete");
                        }
                        this.this$0.setState(ResponseState.BODY_COMPLETED);
                        this.this$0.emit("readyForJSFinalization");
                        return Unit.INSTANCE;
                    case 3:
                        Throwable th = (Throwable) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(r1);
                this.L$1 = th2;
                this.label = 3;
                if (BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getIO()), new C00061(this.$response, WithContext), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th2;
            }
        }

        /* JADX INFO: renamed from: expo.modules.fetch.NativeResponse$onResponse$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: NativeResponse.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "expo.modules.fetch.NativeResponse$onResponse$1$1", f = "NativeResponse.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Response $response;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00061(Response response, Continuation<? super C00061> continuation) {
                super(2, continuation);
                this.$response = response;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00061(this.$response, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.$response.close();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    private final boolean isInvalidState(ResponseState... validStates) {
        if (ArraysKt.contains(validStates, getState())) {
            return false;
        }
        String validStatesString = ArraysKt.joinToString$default(validStates, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: expo.modules.fetch.NativeResponse$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NativeResponse.isInvalidState$lambda$3((ResponseState) obj);
            }
        }, 30, (Object) null);
        Log.w(TAG, "Invalid state - currentState[" + getState().getIntValue() + "] validStates[" + validStatesString + "]");
        return true;
    }

    static final CharSequence isInvalidState$lambda$3(ResponseState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getIntValue());
    }

    private final NativeResponseInit createResponseInit(Response response) {
        int status = response.code();
        String statusText = response.message();
        Iterable $this$map$iv = response.headers();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair<? extends String, ? extends String> pair = (Pair) item$iv$iv;
            Pair header = TuplesKt.to(pair.getFirst(), pair.getSecond());
            destination$iv$iv.add(header);
        }
        List headers = (List) destination$iv$iv;
        boolean redirected = response.isRedirect();
        String url = response.request().url().getUrl();
        return new NativeResponseInit(headers, status, statusText, url, redirected);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[Catch: IOException -> 0x00a1, TryCatch #2 {IOException -> 0x00a1, blocks: (B:23:0x0060, B:26:0x0066, B:29:0x0081, B:31:0x0089, B:32:0x008f, B:34:0x0097), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: IOException -> 0x00a1, TryCatch #2 {IOException -> 0x00a1, blocks: (B:23:0x0060, B:26:0x0066, B:29:0x0081, B:31:0x0089, B:32:0x008f, B:34:0x0097), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f A[Catch: IOException -> 0x00a1, TryCatch #2 {IOException -> 0x00a1, blocks: (B:23:0x0060, B:26:0x0066, B:29:0x0081, B:31:0x0089, B:32:0x008f, B:34:0x0097), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097 A[Catch: IOException -> 0x00a1, TRY_LEAVE, TryCatch #2 {IOException -> 0x00a1, blocks: (B:23:0x0060, B:26:0x0066, B:29:0x0081, B:31:0x0089, B:32:0x008f, B:34:0x0097), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005b -> B:50:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object pumpResponseBodyStream(okio.BufferedSource r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.NativeResponse.pumpResponseBodyStream(okio.BufferedSource, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
