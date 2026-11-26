package expo.modules.kotlin.jni;

import com.facebook.react.bridge.ReactApplicationContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* JADX INFO: compiled from: JSHeapAccessExecutor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0003\u0019\u001a\u001bB\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0017J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u001e\u0010\u0018\u001a\b\u0018\u00010\u000eR\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R^\u0010\f\u001aR\u0012\u0014\u0012\u0012 \u000f*\b\u0018\u00010\u000eR\u00020\u00000\u000eR\u00020\u0000\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00100\u0010 \u000f*(\u0012\u0014\u0012\u0012 \u000f*\b\u0018\u00010\u000eR\u00020\u00000\u000eR\u00020\u0000\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor;", "Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "syncTimeoutMillis", "", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;J)V", "accepting", "Ljava/util/concurrent/atomic/AtomicBoolean;", "admissionLock", "", "pending", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor$PendingTask;", "kotlin.jvm.PlatformType", "", "runOnQueue", "runnable", "Ljava/lang/Runnable;", "onCancellation", "runOnQueueSync", "", "invalidate", "enqueue", "PendingTask", "TaskState", "Companion", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MainJSHeapAccessExecutor implements JSHeapAccessExecutor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long DEFAULT_SYNC_TIMEOUT_MILLIS = 5000;
    private final AtomicBoolean accepting;
    private final Object admissionLock;
    private final ConcurrentHashMap.KeySetView<PendingTask, Boolean> pending;
    private final ReactApplicationContext reactContext;
    private final long syncTimeoutMillis;

    /* JADX INFO: compiled from: JSHeapAccessExecutor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor$TaskState;", "", "<init>", "(Ljava/lang/String;I)V", "QUEUED", DebugCoroutineInfoImplKt.RUNNING, "CANCELLED", "FINISHED", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum TaskState {
        QUEUED,
        RUNNING,
        CANCELLED,
        FINISHED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<TaskState> getEntries() {
            return $ENTRIES;
        }
    }

    public MainJSHeapAccessExecutor(ReactApplicationContext reactContext, long syncTimeoutMillis) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.syncTimeoutMillis = syncTimeoutMillis;
        this.accepting = new AtomicBoolean(true);
        this.admissionLock = new Object();
        this.pending = ConcurrentHashMap.newKeySet();
    }

    public /* synthetic */ MainJSHeapAccessExecutor(ReactApplicationContext reactApplicationContext, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i & 2) != 0 ? DEFAULT_SYNC_TIMEOUT_MILLIS : j);
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public boolean runOnQueue(Runnable runnable, Runnable onCancellation) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(onCancellation, "onCancellation");
        return enqueue(runnable, onCancellation) != null;
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public void runOnQueueSync(final Runnable runnable) throws Throwable {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.reactContext.isOnJSQueueThread()) {
            runnable.run();
            return;
        }
        final CountDownLatch completed = new CountDownLatch(1);
        final AtomicReference failure = new AtomicReference();
        PendingTask task = enqueue(new Runnable() { // from class: expo.modules.kotlin.jni.MainJSHeapAccessExecutor$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MainJSHeapAccessExecutor.runOnQueueSync$lambda$0(runnable, failure, completed);
            }
        }, new Runnable() { // from class: expo.modules.kotlin.jni.MainJSHeapAccessExecutor$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MainJSHeapAccessExecutor.runOnQueueSync$lambda$1(failure, completed);
            }
        });
        if (task == null) {
            throw new IllegalStateException("Cannot schedule synchronous JavaScript task.");
        }
        try {
            if (!completed.await(this.syncTimeoutMillis, TimeUnit.MILLISECONDS)) {
                if (task.cancel()) {
                    throw new IllegalStateException("Timed out waiting to run synchronous JavaScript task. The JS thread may be blocked or shutting down.");
                }
                completed.await();
            }
            Throwable it = (Throwable) failure.get();
            if (it != null) {
                throw it;
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw exception;
        }
    }

    static final void runOnQueueSync$lambda$0(Runnable $runnable, AtomicReference $failure, CountDownLatch $completed) {
        try {
            $runnable.run();
        } catch (Throwable throwable) {
            try {
                $failure.set(throwable);
            } finally {
                $completed.countDown();
            }
        }
    }

    static final void runOnQueueSync$lambda$1(AtomicReference $failure, CountDownLatch $completed) {
        MainJSHeapAccessExecutor$$ExternalSyntheticBackportWithForwarding0.m($failure, null, new IllegalStateException("JavaScript heap work was cancelled before it could run."));
        $completed.countDown();
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public void invalidate() throws Throwable {
        Iterable queuedTasks;
        synchronized (this.admissionLock) {
            this.accepting.set(false);
            ConcurrentHashMap.KeySetView<PendingTask, Boolean> pending = this.pending;
            Intrinsics.checkNotNullExpressionValue(pending, "pending");
            queuedTasks = CollectionsKt.toList(pending);
        }
        Throwable th = null;
        Iterable $this$forEach$iv = queuedTasks;
        for (Object element$iv : $this$forEach$iv) {
            PendingTask task = (PendingTask) element$iv;
            try {
                task.cancel();
            } catch (Throwable throwable) {
                if (th == null) {
                    th = throwable;
                }
            }
        }
        if (th != null) {
            Throwable it = th;
            throw it;
        }
    }

    private final PendingTask enqueue(Runnable runnable, Runnable onCancellation) {
        boolean accepted;
        PendingTask task = new PendingTask(this, runnable, onCancellation);
        synchronized (this.admissionLock) {
            if (!this.accepting.get()) {
                accepted = false;
            } else {
                this.pending.add(task);
                accepted = this.accepting.get();
            }
        }
        if (!accepted) {
            onCancellation.run();
            return null;
        }
        if (!this.accepting.get()) {
            task.cancel();
            return null;
        }
        if (!this.reactContext.runOnJSQueueThread(task)) {
            task.cancel();
            return null;
        }
        return task;
    }

    /* JADX INFO: compiled from: JSHeapAccessExecutor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor$PendingTask;", "Ljava/lang/Runnable;", "body", "onCancellation", "<init>", "(Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor;Ljava/lang/Runnable;Ljava/lang/Runnable;)V", "state", "Ljava/util/concurrent/atomic/AtomicReference;", "Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor$TaskState;", "kotlin.jvm.PlatformType", "run", "", "cancel", "", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class PendingTask implements Runnable {
        private final Runnable body;
        private final Runnable onCancellation;
        private final AtomicReference<TaskState> state;
        final /* synthetic */ MainJSHeapAccessExecutor this$0;

        public PendingTask(MainJSHeapAccessExecutor this$0, Runnable body, Runnable onCancellation) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(onCancellation, "onCancellation");
            this.this$0 = this$0;
            this.body = body;
            this.onCancellation = onCancellation;
            this.state = new AtomicReference<>(TaskState.QUEUED);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!MainJSHeapAccessExecutor$$ExternalSyntheticBackportWithForwarding0.m(this.state, TaskState.QUEUED, TaskState.RUNNING)) {
                return;
            }
            try {
                this.body.run();
            } finally {
                this.state.set(TaskState.FINISHED);
                this.this$0.pending.remove(this);
            }
        }

        public final boolean cancel() {
            if (MainJSHeapAccessExecutor$$ExternalSyntheticBackportWithForwarding0.m(this.state, TaskState.QUEUED, TaskState.CANCELLED)) {
                this.this$0.pending.remove(this);
                this.onCancellation.run();
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: JSHeapAccessExecutor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor$Companion;", "", "<init>", "()V", "DEFAULT_SYNC_TIMEOUT_MILLIS", "", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
