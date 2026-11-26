package com.facebook.react.modules.core;

import android.view.Choreographer;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.internal.ChoreographerProvider;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactChoreographer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fJ\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\fJ\b\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\b\bR\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/modules/core/ReactChoreographer;", "", "choreographerProvider", "Lcom/facebook/react/internal/ChoreographerProvider;", "<init>", "(Lcom/facebook/react/internal/ChoreographerProvider;)V", "choreographer", "Lcom/facebook/react/internal/ChoreographerProvider$Choreographer;", "choreographer$1", "callbackQueues", "", "Ljava/util/ArrayDeque;", "Landroid/view/Choreographer$FrameCallback;", "[Ljava/util/ArrayDeque;", "totalCallbacks", "", "hasPostedCallback", "", "frameCallback", "postFrameCallback", "", "type", "Lcom/facebook/react/modules/core/ReactChoreographer$CallbackType;", "callback", "removeFrameCallback", "postFrameCallbackOnChoreographer", "maybeRemoveFrameCallback", "CallbackType", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactChoreographer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static ReactChoreographer choreographer;
    private final ArrayDeque<Choreographer.FrameCallback>[] callbackQueues;

    /* JADX INFO: renamed from: choreographer$1, reason: from kotlin metadata */
    private ChoreographerProvider.Choreographer choreographer;
    private final Choreographer.FrameCallback frameCallback;
    private boolean hasPostedCallback;
    private int totalCallbacks;

    public /* synthetic */ ReactChoreographer(ChoreographerProvider choreographerProvider, DefaultConstructorMarker defaultConstructorMarker) {
        this(choreographerProvider);
    }

    /* JADX INFO: compiled from: ReactChoreographer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/facebook/react/modules/core/ReactChoreographer$CallbackType;", "", "order", "", "<init>", "(Ljava/lang/String;II)V", "getOrder$ReactAndroid", "()I", "PERF_MARKERS", "DISPATCH_UI", "NATIVE_ANIMATED_MODULE", "TIMERS_EVENTS", "IDLE_EVENT", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CallbackType {
        PERF_MARKERS(0),
        DISPATCH_UI(1),
        NATIVE_ANIMATED_MODULE(2),
        TIMERS_EVENTS(3),
        IDLE_EVENT(4);

        private final int order;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<CallbackType> getEntries() {
            return $ENTRIES;
        }

        CallbackType(int order) {
            this.order = order;
        }

        /* JADX INFO: renamed from: getOrder$ReactAndroid, reason: from getter */
        public final int getOrder() {
            return this.order;
        }
    }

    private ReactChoreographer(final ChoreographerProvider choreographerProvider) {
        int size = CallbackType.getEntries().size();
        ArrayDeque<Choreographer.FrameCallback>[] arrayDequeArr = new ArrayDeque[size];
        for (int i = 0; i < size; i++) {
            arrayDequeArr[i] = new ArrayDeque<>();
        }
        this.callbackQueues = arrayDequeArr;
        this.frameCallback = new Choreographer.FrameCallback() { // from class: com.facebook.react.modules.core.ReactChoreographer$$ExternalSyntheticLambda0
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                ReactChoreographer.frameCallback$lambda$1(this.f$0, j);
            }
        };
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.core.ReactChoreographer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.choreographer = choreographerProvider.getChoreographer();
            }
        });
    }

    static final void frameCallback$lambda$1(ReactChoreographer this$0, long frameTimeNanos) {
        synchronized (this$0.callbackQueues) {
            this$0.hasPostedCallback = false;
            int length = this$0.callbackQueues.length;
            for (int i = 0; i < length; i++) {
                ArrayDeque<Choreographer.FrameCallback> arrayDeque = this$0.callbackQueues[i];
                int initialLength = arrayDeque.size();
                for (int callback = 0; callback < initialLength; callback++) {
                    Choreographer.FrameCallback frameCallback = arrayDeque.pollFirst();
                    if (frameCallback != null) {
                        frameCallback.doFrame(frameTimeNanos);
                        this$0.totalCallbacks--;
                    } else {
                        FLog.e(ReactConstants.TAG, "Tried to execute non-existent frame callback");
                    }
                }
            }
            this$0.maybeRemoveFrameCallback();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void postFrameCallback(CallbackType type, Choreographer.FrameCallback callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.callbackQueues) {
            this.callbackQueues[type.getOrder()].addLast(callback);
            boolean z = true;
            this.totalCallbacks++;
            if (this.totalCallbacks <= 0) {
                z = false;
            }
            Assertions.assertCondition(z);
            postFrameCallbackOnChoreographer();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeFrameCallback(CallbackType type, Choreographer.FrameCallback frameCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        synchronized (this.callbackQueues) {
            if (this.callbackQueues[type.getOrder()].removeFirstOccurrence(frameCallback)) {
                this.totalCallbacks--;
                maybeRemoveFrameCallback();
            } else {
                FLog.e(ReactConstants.TAG, "Tried to remove non-existent frame callback");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void postFrameCallbackOnChoreographer() {
        if (!this.hasPostedCallback) {
            ChoreographerProvider.Choreographer choreographer2 = this.choreographer;
            if (choreographer2 == null) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.core.ReactChoreographer$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReactChoreographer.postFrameCallbackOnChoreographer$lambda$6(this.f$0);
                    }
                });
            } else {
                choreographer2.postFrameCallback(this.frameCallback);
                this.hasPostedCallback = true;
            }
        }
    }

    static final void postFrameCallbackOnChoreographer$lambda$6(ReactChoreographer this$0) {
        synchronized (this$0.callbackQueues) {
            this$0.postFrameCallbackOnChoreographer();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void maybeRemoveFrameCallback() {
        Assertions.assertCondition(this.totalCallbacks >= 0);
        if (this.totalCallbacks == 0 && this.hasPostedCallback) {
            ChoreographerProvider.Choreographer choreographer2 = this.choreographer;
            if (choreographer2 != null) {
                choreographer2.removeFrameCallback(this.frameCallback);
            }
            this.hasPostedCallback = false;
        }
    }

    /* JADX INFO: compiled from: ReactChoreographer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u0005H\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\b\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/modules/core/ReactChoreographer$Companion;", "", "<init>", "()V", "choreographer", "Lcom/facebook/react/modules/core/ReactChoreographer;", "initialize", "", "choreographerProvider", "Lcom/facebook/react/internal/ChoreographerProvider;", "getInstance", "overrideInstanceForTest", "instance", "overrideInstanceForTest$ReactAndroid", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void initialize(ChoreographerProvider choreographerProvider) {
            Intrinsics.checkNotNullParameter(choreographerProvider, "choreographerProvider");
            if (ReactChoreographer.choreographer == null) {
                ReactChoreographer.choreographer = new ReactChoreographer(choreographerProvider, null);
            }
        }

        @JvmStatic
        public final ReactChoreographer getInstance() {
            ReactChoreographer reactChoreographer = ReactChoreographer.choreographer;
            if (reactChoreographer != null) {
                return reactChoreographer;
            }
            throw new IllegalStateException("ReactChoreographer needs to be initialized.".toString());
        }

        @VisibleForTesting
        public final ReactChoreographer overrideInstanceForTest$ReactAndroid(ReactChoreographer instance) {
            ReactChoreographer reactChoreographer = ReactChoreographer.choreographer;
            Companion companion = ReactChoreographer.INSTANCE;
            ReactChoreographer.choreographer = instance;
            return reactChoreographer;
        }
    }

    @JvmStatic
    public static final void initialize(ChoreographerProvider choreographerProvider) {
        INSTANCE.initialize(choreographerProvider);
    }

    @JvmStatic
    public static final ReactChoreographer getInstance() {
        return INSTANCE.getInstance();
    }
}
