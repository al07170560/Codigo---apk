package io.github.expo.modules.v2.async;

import com.facebook.react.bridge.BaseJavaModule;
import io.github.expo.modules.v2.errors.ThrowableHelper;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: PromiseHandle.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0014\u001a\u00020\u0012H\u0082\bJ;\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u001e\u0010\u0017\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0018¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u00020\u001c2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J \u0010\u001f\u001a\u00020\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0017\u0010 \u001a\u00020\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$J\b\u0010%\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lio/github/expo/modules/v2/async/PromiseHandle;", "Ljava/lang/Runnable;", "id", "", "context", "Lio/github/expo/modules/v2/async/AsyncContext;", "<init>", "(JLio/github/expo/modules/v2/async/AsyncContext;)V", "_settled", "", "get_settled$react_release$annotations", "()V", "nextSubscriber", "value", "", "type", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "buffered", "", "rejected", "settled", "launch", "Lkotlinx/coroutines/Job;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lio/github/expo/modules/v2/types/TypeDescriptor;ZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", "subscribeTo", "", BaseJavaModule.METHOD_TYPE_PROMISE, "Lio/github/expo/modules/v2/async/Promise;", "resolve", "resolveFollowed", "resolveFollowed$react_release", "reject", "throwable", "", "run", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PromiseHandle implements Runnable {

    @Deprecated
    public static final String CANCELLED_CODE = "ERR_CANCELED";
    private static final Companion Companion = new Companion(null);
    private static final AtomicIntegerFieldUpdater<PromiseHandle> SETTLED;
    public volatile int _settled;
    private boolean buffered;
    private final AsyncContext context;
    private final long id;
    public PromiseHandle nextSubscriber;
    private boolean rejected;
    private TypeDescriptor type;
    private Object value;

    public static /* synthetic */ void get_settled$react_release$annotations() {
    }

    public PromiseHandle(long id, AsyncContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.id = id;
        this.context = context;
    }

    private final boolean settled() {
        return SETTLED.compareAndSet(this, 0, 1);
    }

    public final Job launch(TypeDescriptor type, boolean buffered, Function1<? super Continuation<Object>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(block, "block");
        AsyncContext this_$iv = this.context;
        this_$iv.inlineThread = Thread.currentThread();
        try {
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this_$iv.getExportScope(), null, null, new PromiseHandle$launch$1$1(this, block, type, buffered, null), 3, null);
            this_$iv.inlineThread = null;
            this_$iv.drainInlineSettle();
            return jobLaunch$default;
        } catch (Throwable th) {
            throwable$iv = th;
            try {
                this_$iv.inlineSettle = null;
                throw throwable$iv;
            } catch (Throwable throwable$iv) {
                this_$iv.inlineThread = null;
                throw throwable$iv;
            }
        }
    }

    public final void subscribeTo(Promise<?> promise, TypeDescriptor type, boolean buffered) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.buffered = buffered;
        AsyncContext this_$iv = this.context;
        try {
            this_$iv.inlineThread = Thread.currentThread();
            promise.subscribe$react_release(this);
            Unit unit = Unit.INSTANCE;
            this_$iv.inlineThread = null;
            this_$iv.drainInlineSettle();
        } catch (Throwable throwable$iv) {
            try {
                this_$iv.inlineSettle = null;
                throw throwable$iv;
            } catch (Throwable throwable$iv2) {
                this_$iv.inlineThread = null;
                throw throwable$iv2;
            }
        }
    }

    public final void resolve(Object value, TypeDescriptor type, boolean buffered) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!SETTLED.compareAndSet(this, 0, 1)) {
            return;
        }
        this.value = value;
        this.type = type;
        this.buffered = buffered;
        this.context.postSettle$react_release(this);
    }

    public final void resolveFollowed$react_release(Object value) {
        if (!SETTLED.compareAndSet(this, 0, 1)) {
            return;
        }
        this.value = value;
        this.context.postSettle$react_release(this);
    }

    public final void reject(Throwable throwable) {
        String code;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!SETTLED.compareAndSet(this, 0, 1)) {
            return;
        }
        if (throwable instanceof CancellationException) {
            code = CANCELLED_CODE;
        } else {
            code = ThrowableHelper.INSTANCE.codeOf(throwable);
        }
        this.value = new String[]{code, ThrowableHelper.INSTANCE.messageOf(throwable), ExceptionsKt.stackTraceToString(throwable)};
        this.rejected = true;
        this.context.postSettle$react_release(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object outcome = this.value;
        this.value = null;
        if (this.rejected) {
            Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            String[] description = (String[]) outcome;
            this.context.rejectOnJSThread$react_release(this.id, description[0], description[1], description[2]);
        } else {
            AsyncContext asyncContext = this.context;
            long j = this.id;
            TypeDescriptor typeDescriptor = this.type;
            if (typeDescriptor == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            asyncContext.resolveOnJSThread$react_release(j, outcome, typeDescriptor, this.buffered);
        }
    }

    /* JADX INFO: compiled from: PromiseHandle.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/github/expo/modules/v2/async/PromiseHandle$Companion;", "", "<init>", "()V", "CANCELLED_CODE", "", "SETTLED", "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "Lio/github/expo/modules/v2/async/PromiseHandle;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        AtomicIntegerFieldUpdater<PromiseHandle> atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(PromiseHandle.class, "_settled");
        Intrinsics.checkNotNullExpressionValue(atomicIntegerFieldUpdaterNewUpdater, "newUpdater(...)");
        SETTLED = atomicIntegerFieldUpdaterNewUpdater;
    }
}
