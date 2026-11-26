package io.github.expo.modules.v2.async;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Promise.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002!\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004Bg\b\u0016\u0012\\\u0010\u0005\u001aX\u0012)\u0012'\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012#\u0012!\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\u000f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0003\u0010\u0010J\u0013\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\rJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u0017R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lio/github/expo/modules/v2/async/Promise;", "T", "", "<init>", "()V", "executor", "Lkotlin/Function2;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "resolve", "Lio/github/expo/modules/v2/async/Resolve;", "", "reject", "Lio/github/expo/modules/v2/async/Reject;", "(Lkotlin/jvm/functions/Function2;)V", "_state", "Lio/github/expo/modules/v2/async/Promise$State;", "Ljava/lang/Object;", "_subscribers", "Lio/github/expo/modules/v2/async/PromiseHandle;", "value", "(Ljava/lang/Object;)V", "throwable", "settle", "state", "settle-IIjgR3k", "subscribe", "handle", "subscribe$react_release", "notifySubscribers", "notifySubscribers-IIjgR3k", "State", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Promise<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicReferenceFieldUpdater<Promise<?>, Object> OUTCOME;
    private static final AtomicReferenceFieldUpdater<Promise<?>, PromiseHandle> SUBSCRIBERS;
    private volatile Object _state;
    private volatile PromiseHandle _subscribers;

    public Promise() {
        this._state = State.INSTANCE.m594getPendingO54qCNY();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Promise(Function2<? super Function1<? super T, Unit>, ? super Function1<? super Throwable, Unit>, Unit> executor) {
        this();
        Intrinsics.checkNotNullParameter(executor, "executor");
        try {
            executor.invoke(new Function1() { // from class: io.github.expo.modules.v2.async.Promise$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Promise._init_$lambda$0(this.f$0, obj);
                }
            }, new Function1() { // from class: io.github.expo.modules.v2.async.Promise$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Promise._init_$lambda$1(this.f$0, (Throwable) obj);
                }
            });
        } catch (Throwable throwable) {
            reject(throwable);
        }
    }

    static final Unit _init_$lambda$0(Promise this$0, Object value) {
        this$0.resolve(value);
        return Unit.INSTANCE;
    }

    static final Unit _init_$lambda$1(Promise this$0, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this$0.reject(throwable);
        return Unit.INSTANCE;
    }

    public final void resolve(T value) {
        m582settleIIjgR3k(State.INSTANCE.m596resolved3i3jzCg(value));
    }

    public final void reject(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        m582settleIIjgR3k(State.INSTANCE.m595rejected3i3jzCg(throwable));
    }

    /* JADX INFO: renamed from: settle-IIjgR3k, reason: not valid java name */
    private final void m582settleIIjgR3k(Object state) {
        if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(OUTCOME, this, State.INSTANCE.m594getPendingO54qCNY(), state)) {
            m581notifySubscribersIIjgR3k(state);
        }
    }

    public final void subscribe$react_release(PromiseHandle handle) {
        PromiseHandle head;
        Intrinsics.checkNotNullParameter(handle, "handle");
        Object outcome = this._state;
        if (State.m591isSettledimpl(outcome)) {
            State.m587deliverToimpl(outcome, handle);
            return;
        }
        do {
            head = this._subscribers;
            handle.nextSubscriber = head;
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(SUBSCRIBERS, this, head, handle));
        Object settled = this._state;
        if (State.m591isSettledimpl(settled)) {
            m581notifySubscribersIIjgR3k(settled);
        }
    }

    /* JADX INFO: renamed from: notifySubscribers-IIjgR3k, reason: not valid java name */
    private final void m581notifySubscribersIIjgR3k(Object state) {
        PromiseHandle subscriber = SUBSCRIBERS.getAndSet(this, null);
        while (subscriber != null) {
            PromiseHandle next = subscriber.nextSubscriber;
            State.m587deliverToimpl(state, subscriber);
            subscriber = next;
        }
    }

    /* JADX INFO: compiled from: Promise.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0083@\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0088\u0001\u0002¨\u0006 "}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State;", "", "raw", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "getRaw", "()Ljava/lang/Object;", "isSettled", "", "isSettled-impl", "(Ljava/lang/Object;)Z", "deliverTo", "", "handle", "Lio/github/expo/modules/v2/async/PromiseHandle;", "deliverTo-impl", "(Ljava/lang/Object;Lio/github/expo/modules/v2/async/PromiseHandle;)V", "equals", "other", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "Rejected", "PENDING", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JvmInline
    private static final class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Object Pending = m586constructorimpl(PENDING.INSTANCE);
        private final Object raw;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ State m585boximpl(Object obj) {
            return new State(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static Object m586constructorimpl(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m588equalsimpl(Object obj, Object obj2) {
            return (obj2 instanceof State) && Intrinsics.areEqual(obj, ((State) obj2).m593unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m589equalsimpl0(Object obj, Object obj2) {
            return Intrinsics.areEqual(obj, obj2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m590hashCodeimpl(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m592toStringimpl(Object obj) {
            return "State(raw=" + obj + ")";
        }

        public boolean equals(Object obj) {
            return m588equalsimpl(this.raw, obj);
        }

        public int hashCode() {
            return m590hashCodeimpl(this.raw);
        }

        public String toString() {
            return m592toStringimpl(this.raw);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Object m593unboximpl() {
            return this.raw;
        }

        private /* synthetic */ State(Object raw) {
            this.raw = raw;
        }

        public final Object getRaw() {
            return this.raw;
        }

        /* JADX INFO: renamed from: isSettled-impl, reason: not valid java name */
        public static final boolean m591isSettledimpl(Object arg0) {
            return arg0 != PENDING.INSTANCE;
        }

        /* JADX INFO: renamed from: deliverTo-impl, reason: not valid java name */
        public static final void m587deliverToimpl(Object arg0, PromiseHandle handle) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            if (!(arg0 instanceof Rejected)) {
                handle.resolveFollowed$react_release(arg0);
            } else {
                handle.reject(((Rejected) arg0).getThrowable());
            }
        }

        /* JADX INFO: compiled from: Promise.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State$Rejected;", "", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class Rejected {
            private final Throwable throwable;

            public Rejected(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.throwable = throwable;
            }

            public final Throwable getThrowable() {
                return this.throwable;
            }
        }

        /* JADX INFO: compiled from: Promise.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State$PENDING;", "", "<init>", "()V", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class PENDING {
            public static final PENDING INSTANCE = new PENDING();

            private PENDING() {
            }
        }

        /* JADX INFO: compiled from: Promise.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State$Companion;", "", "<init>", "()V", "Pending", "Lio/github/expo/modules/v2/async/Promise$State;", "getPending-O54qCNY", "()Ljava/lang/Object;", "Ljava/lang/Object;", "resolved", "value", "resolved-3i3jzCg", "(Ljava/lang/Object;)Ljava/lang/Object;", "rejected", "throwable", "", "rejected-3i3jzCg", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: renamed from: getPending-O54qCNY, reason: not valid java name */
            public final Object m594getPendingO54qCNY() {
                return State.Pending;
            }

            /* JADX INFO: renamed from: resolved-3i3jzCg, reason: not valid java name */
            public final Object m596resolved3i3jzCg(Object value) {
                return State.m586constructorimpl(value);
            }

            /* JADX INFO: renamed from: rejected-3i3jzCg, reason: not valid java name */
            public final Object m595rejected3i3jzCg(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return State.m586constructorimpl(new Rejected(throwable));
            }
        }
    }

    /* JADX INFO: compiled from: Promise.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u0006¢\u0006\u0002\u0010\bJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u000b\u001a\u00020\fJ#\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\bR \u0010\u0011\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$Companion;", "", "<init>", "()V", "resolve", "Lio/github/expo/modules/v2/async/Promise;", "T", "value", "(Ljava/lang/Object;)Lio/github/expo/modules/v2/async/Promise;", "", "reject", "throwable", "", "settled", "state", "Lio/github/expo/modules/v2/async/Promise$State;", "settled-IIjgR3k", "OUTCOME", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "SUBSCRIBERS", "Lio/github/expo/modules/v2/async/PromiseHandle;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> Promise<T> resolve(T value) {
            return m583settledIIjgR3k(State.INSTANCE.m596resolved3i3jzCg(value));
        }

        public final Promise<Unit> resolve() {
            return m583settledIIjgR3k(State.INSTANCE.m596resolved3i3jzCg(Unit.INSTANCE));
        }

        public final <T> Promise<T> reject(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return m583settledIIjgR3k(State.INSTANCE.m595rejected3i3jzCg(throwable));
        }

        /* JADX INFO: renamed from: settled-IIjgR3k, reason: not valid java name */
        private final <T> Promise<T> m583settledIIjgR3k(Object state) {
            Promise<T> promise = new Promise<>();
            ((Promise) promise)._state = state;
            return promise;
        }
    }

    static {
        AtomicReferenceFieldUpdater<Promise<?>, Object> atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(Promise.class, Object.class, "_state");
        Intrinsics.checkNotNullExpressionValue(atomicReferenceFieldUpdaterNewUpdater, "newUpdater(...)");
        OUTCOME = atomicReferenceFieldUpdaterNewUpdater;
        AtomicReferenceFieldUpdater<Promise<?>, PromiseHandle> atomicReferenceFieldUpdaterNewUpdater2 = AtomicReferenceFieldUpdater.newUpdater(Promise.class, PromiseHandle.class, "_subscribers");
        Intrinsics.checkNotNullExpressionValue(atomicReferenceFieldUpdaterNewUpdater2, "newUpdater(...)");
        SUBSCRIBERS = atomicReferenceFieldUpdaterNewUpdater2;
    }
}
