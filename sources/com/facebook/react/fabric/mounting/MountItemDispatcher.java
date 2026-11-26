package com.facebook.react.fabric.mounting;

import android.os.SystemClock;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ReactIgnorableMountingException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.tracing.PerformanceTracer;
import com.facebook.systrace.Systrace;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MountItemDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\b\u0000\u0018\u0000 *2\u00020\u0001:\u0002)*B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\b\u0010\u001d\u001a\u00020\u0019H\u0007J\u0018\u0010\u001e\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\u0007J\b\u0010\u001e\u001a\u00020\u0019H\u0003J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0011H\u0007J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0011H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\fH\u0002J\u0010\u0010%\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010&H\u0003J\u0010\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010&H\u0003J\u0010\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010&H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountItemDispatcher;", "", "mountingManager", "Lcom/facebook/react/fabric/mounting/MountingManager;", "itemDispatchListener", "Lcom/facebook/react/fabric/mounting/MountItemDispatcher$ItemDispatchListener;", "<init>", "(Lcom/facebook/react/fabric/mounting/MountingManager;Lcom/facebook/react/fabric/mounting/MountItemDispatcher$ItemDispatchListener;)V", "viewCommandMountItems", "Ljava/util/Queue;", "Lcom/facebook/react/fabric/mounting/mountitems/DispatchCommandMountItem;", "mountItems", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "preMountItems", "inDispatch", "", "value", "", "batchedExecutionTime", "getBatchedExecutionTime", "()J", "runStartTime", "getRunStartTime", "lastFrameTimeNanos", "addViewCommandMountItem", "", "mountItem", "addMountItem", "addPreAllocateMountItem", "tryDispatchMountItems", "dispatchMountItems", "dispatchPreMountItems", "frameTimeNanos", "dispatchPreMountItemsImpl", "deadline", "executeOrEnqueue", "item", "getAndResetViewCommandMountItems", "", "getAndResetMountItems", "getAndResetPreMountItems", "ItemDispatchListener", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MountItemDispatcher {
    private static final Companion Companion = new Companion(null);
    private static final long FRAME_TIME_NS = 16666666;
    private static final String TAG = "MountItemDispatcher";
    private long batchedExecutionTime;
    private boolean inDispatch;
    private final ItemDispatchListener itemDispatchListener;
    private long lastFrameTimeNanos;
    private final Queue<MountItem> mountItems;
    private final MountingManager mountingManager;
    private final Queue<MountItem> preMountItems;
    private long runStartTime;
    private final Queue<DispatchCommandMountItem> viewCommandMountItems;

    /* JADX INFO: compiled from: MountItemDispatcher.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\b\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountItemDispatcher$ItemDispatchListener;", "", "willMountItems", "", "mountItems", "", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "didMountItems", "didDispatchMountItems", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ItemDispatchListener {
        void didDispatchMountItems();

        void didMountItems(List<? extends MountItem> mountItems);

        void willMountItems(List<? extends MountItem> mountItems);
    }

    public MountItemDispatcher(MountingManager mountingManager, ItemDispatchListener itemDispatchListener) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        Intrinsics.checkNotNullParameter(itemDispatchListener, "itemDispatchListener");
        this.mountingManager = mountingManager;
        this.itemDispatchListener = itemDispatchListener;
        this.viewCommandMountItems = new ConcurrentLinkedQueue();
        this.mountItems = new ConcurrentLinkedQueue();
        this.preMountItems = new ConcurrentLinkedQueue();
    }

    public final long getBatchedExecutionTime() {
        return this.batchedExecutionTime;
    }

    public final long getRunStartTime() {
        return this.runStartTime;
    }

    public final void addViewCommandMountItem(DispatchCommandMountItem mountItem) {
        Intrinsics.checkNotNullParameter(mountItem, "mountItem");
        if (!ReactNativeFeatureFlags.disableEarlyViewCommandExecution()) {
            this.viewCommandMountItems.add(mountItem);
        } else {
            this.mountItems.add(mountItem);
        }
    }

    public final void addMountItem(MountItem mountItem) {
        Intrinsics.checkNotNullParameter(mountItem, "mountItem");
        this.mountItems.add(mountItem);
    }

    public final void addPreAllocateMountItem(MountItem mountItem) {
        Intrinsics.checkNotNullParameter(mountItem, "mountItem");
        if (!this.mountingManager.surfaceIsStopped(mountItem.getSurfaceId())) {
            this.preMountItems.add(mountItem);
        } else if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
            FLog.e(TAG, "Not queueing PreAllocateMountItem: surfaceId stopped: [%d] - %s", Integer.valueOf(mountItem.getSurfaceId()), mountItem.toString());
        }
    }

    public final void tryDispatchMountItems() {
        if (this.inDispatch) {
            return;
        }
        this.inDispatch = true;
        try {
            dispatchMountItems();
            this.inDispatch = false;
            this.itemDispatchListener.didDispatchMountItems();
        } catch (Throwable th) {
            this.inDispatch = false;
            throw th;
        }
    }

    public final void dispatchMountItems(Queue<MountItem> mountItems) {
        Intrinsics.checkNotNullParameter(mountItems, "mountItems");
        while (!mountItems.isEmpty()) {
            MountItem mountItemPoll = mountItems.poll();
            if (mountItemPoll == null) {
                throw new IllegalArgumentException("MountItem should not be null".toString());
            }
            MountItem item = mountItemPoll;
            try {
                item.execute(this.mountingManager);
            } catch (RetryableMountingLayerException e) {
                if (item instanceof DispatchCommandMountItem) {
                    DispatchCommandMountItem mountItem = (DispatchCommandMountItem) item;
                    if (mountItem.getNumRetries() == 0) {
                        mountItem.incrementRetries();
                        addViewCommandMountItem(mountItem);
                    }
                } else if (ReactNativeFeatureFlags.enableFabricLogs()) {
                    Companion.printMountItem(item, "dispatchExternalMountItems: mounting failed with " + e.getMessage());
                }
            }
        }
    }

    private final void dispatchMountItems() {
        this.batchedExecutionTime = 0L;
        this.runStartTime = SystemClock.uptimeMillis();
        final List<DispatchCommandMountItem> andResetViewCommandMountItems = getAndResetViewCommandMountItems();
        final List<MountItem> andResetMountItems = getAndResetMountItems();
        if (andResetMountItems == null && andResetViewCommandMountItems == null) {
            return;
        }
        this.itemDispatchListener.willMountItems(andResetMountItems);
        final Function1 dispatchViewCommand = new Function1() { // from class: com.facebook.react.fabric.mounting.MountItemDispatcher$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MountItemDispatcher.dispatchMountItems$lambda$1(this.f$0, (DispatchCommandMountItem) obj);
            }
        };
        if (andResetViewCommandMountItems != null) {
            Systrace.beginSection(0L, "MountItemDispatcher::mountViews viewCommandMountItems");
            PerformanceTracer.INSTANCE.trace("view commands", "Renderer", "⚛ Native", new Function0() { // from class: com.facebook.react.fabric.mounting.MountItemDispatcher$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MountItemDispatcher.dispatchMountItems$lambda$3$lambda$2(andResetViewCommandMountItems, dispatchViewCommand);
                }
            });
            Systrace.endSection(0L);
        }
        final List<MountItem> andResetPreMountItems = getAndResetPreMountItems();
        if (andResetPreMountItems != null) {
            Systrace.beginSection(0L, "MountItemDispatcher::mountViews preMountItems");
            PerformanceTracer.INSTANCE.trace("premount", "Renderer", "⚛ Native", new Function0() { // from class: com.facebook.react.fabric.mounting.MountItemDispatcher$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MountItemDispatcher.dispatchMountItems$lambda$5$lambda$4(andResetPreMountItems, this);
                }
            });
            Systrace.endSection(0L);
        }
        if (andResetMountItems != null) {
            Systrace.beginSection(0L, "MountItemDispatcher::mountViews mountItems to execute");
            PerformanceTracer.INSTANCE.trace("mount", "Renderer", "⚛ Native", new Function0() { // from class: com.facebook.react.fabric.mounting.MountItemDispatcher$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MountItemDispatcher.dispatchMountItems$lambda$7$lambda$6(andResetMountItems, dispatchViewCommand, this);
                }
            });
            Systrace.endSection(0L);
        }
        this.itemDispatchListener.didMountItems(andResetMountItems);
    }

    static final Unit dispatchMountItems$lambda$1(MountItemDispatcher this$0, DispatchCommandMountItem command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            Companion.printMountItem(command, "dispatchMountItems: Executing viewCommandMountItem");
        }
        try {
            this$0.executeOrEnqueue(command);
        } catch (RetryableMountingLayerException e) {
            if (command.getNumRetries() == 0) {
                command.incrementRetries();
                this$0.addViewCommandMountItem(command);
            } else {
                ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("Caught exception executing ViewCommand: " + command, e));
            }
        } catch (Throwable e2) {
            ReactSoftExceptionLogger.logSoftException(TAG, new RuntimeException("Caught exception executing ViewCommand: " + command, e2));
        }
        return Unit.INSTANCE;
    }

    static final Unit dispatchMountItems$lambda$3$lambda$2(List $commands, Function1 $dispatchViewCommand) {
        Iterator it = $commands.iterator();
        while (it.hasNext()) {
            DispatchCommandMountItem command = (DispatchCommandMountItem) it.next();
            $dispatchViewCommand.invoke(command);
        }
        return Unit.INSTANCE;
    }

    static final Unit dispatchMountItems$lambda$5$lambda$4(List $preMountItems, MountItemDispatcher this$0) {
        Iterator it = $preMountItems.iterator();
        while (it.hasNext()) {
            MountItem preMountItem = (MountItem) it.next();
            if (ReactNativeFeatureFlags.enableFabricLogs()) {
                Companion.printMountItem(preMountItem, "dispatchMountItems: Executing preMountItem");
            }
            this$0.executeOrEnqueue(preMountItem);
        }
        return Unit.INSTANCE;
    }

    static final Unit dispatchMountItems$lambda$7$lambda$6(List $items, Function1 $dispatchViewCommand, MountItemDispatcher this$0) throws Throwable {
        SurfaceMountingManager surfaceManager;
        long batchedExecutionStartTime = SystemClock.uptimeMillis();
        Iterator it = $items.iterator();
        while (it.hasNext()) {
            MountItem mountItem = (MountItem) it.next();
            if (ReactNativeFeatureFlags.enableFabricLogs()) {
                Companion.printMountItem(mountItem, "dispatchMountItems: Executing mountItem");
            }
            DispatchCommandMountItem command = mountItem instanceof DispatchCommandMountItem ? (DispatchCommandMountItem) mountItem : null;
            if (command != null) {
                $dispatchViewCommand.invoke(command);
            } else {
                try {
                    this$0.executeOrEnqueue(mountItem);
                } catch (Throwable e) {
                    FLog.e(TAG, "dispatchMountItems: caught exception, displaying mount state", e);
                    if (ReactNativeFeatureFlags.enableFabricLogs()) {
                        Iterator it2 = $items.iterator();
                        while (it2.hasNext()) {
                            MountItem m = (MountItem) it2.next();
                            if (m == mountItem) {
                                FLog.e(TAG, "dispatchMountItems: mountItem: next mountItem triggered exception!");
                            }
                            Companion.printMountItem(m, "dispatchMountItems: mountItem");
                        }
                    }
                    if (mountItem.getSurfaceId() != -1 && (surfaceManager = this$0.mountingManager.getSurfaceManager(mountItem.getSurfaceId())) != null) {
                        surfaceManager.printSurfaceState();
                    }
                    if (ReactIgnorableMountingException.INSTANCE.isIgnorable(e)) {
                        ReactSoftExceptionLogger.logSoftException(TAG, e);
                    } else {
                        throw e;
                    }
                }
            }
        }
        this$0.batchedExecutionTime += SystemClock.uptimeMillis() - batchedExecutionStartTime;
        return Unit.INSTANCE;
    }

    public final void dispatchPreMountItems(long frameTimeNanos) {
        this.lastFrameTimeNanos = frameTimeNanos;
        if (this.preMountItems.isEmpty()) {
            return;
        }
        long deadline = this.lastFrameTimeNanos + 8333333;
        dispatchPreMountItemsImpl(deadline);
    }

    private final void dispatchPreMountItemsImpl(final long deadline) {
        Systrace.beginSection(0L, "MountItemDispatcher::premountViews");
        PerformanceTracer.INSTANCE.trace("premount", "Renderer", "⚛ Native", new Function0() { // from class: com.facebook.react.fabric.mounting.MountItemDispatcher$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MountItemDispatcher.dispatchPreMountItemsImpl$lambda$8(this.f$0, deadline);
            }
        });
        Systrace.endSection(0L);
    }

    static final Unit dispatchPreMountItemsImpl$lambda$8(MountItemDispatcher this$0, long $deadline) {
        MountItem preMountItemToDispatch;
        this$0.inDispatch = true;
        while (System.nanoTime() <= $deadline && (preMountItemToDispatch = this$0.preMountItems.poll()) != null) {
            try {
                if (ReactNativeFeatureFlags.enableFabricLogs()) {
                    Companion.printMountItem(preMountItemToDispatch, "dispatchPreMountItems");
                }
                this$0.executeOrEnqueue(preMountItemToDispatch);
            } catch (Throwable th) {
                this$0.inDispatch = false;
                throw th;
            }
        }
        this$0.inDispatch = false;
        return Unit.INSTANCE;
    }

    private final void executeOrEnqueue(MountItem item) {
        if (this.mountingManager.isWaitingForViewAttach(item.getSurfaceId())) {
            if (ReactNativeFeatureFlags.enableFabricLogs()) {
                FLog.e(TAG, "executeOrEnqueue: Item execution delayed, surface %s is not ready yet", Integer.valueOf(item.getSurfaceId()));
            }
            SurfaceMountingManager surfaceMountingManager = this.mountingManager.getSurfaceManagerEnforced(item.getSurfaceId(), "MountItemDispatcher::executeOrEnqueue");
            surfaceMountingManager.scheduleMountItemOnViewAttach$ReactAndroid(item);
            return;
        }
        item.execute(this.mountingManager);
    }

    private final List<DispatchCommandMountItem> getAndResetViewCommandMountItems() {
        return Companion.drainConcurrentItemQueue(this.viewCommandMountItems);
    }

    private final List<MountItem> getAndResetMountItems() {
        return Companion.drainConcurrentItemQueue(this.mountItems);
    }

    private final List<MountItem> getAndResetPreMountItems() {
        return Companion.drainConcurrentItemQueue(this.preMountItems);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MountItemDispatcher.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\n\u0012\u0004\u0012\u0002H\n\u0018\u00010\t\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/fabric/mounting/MountItemDispatcher$Companion;", "", "<init>", "()V", "TAG", "", "FRAME_TIME_NS", "", "drainConcurrentItemQueue", "", "E", "queue", "Ljava/util/Queue;", "printMountItem", "", "mountItem", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "prefix", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <E> List<E> drainConcurrentItemQueue(Queue<E> queue) {
            if (queue.isEmpty()) {
                return null;
            }
            List $this$drainConcurrentItemQueue_u24lambda_u241 = CollectionsKt.createListBuilder();
            do {
                E ePoll = queue.poll();
                if (ePoll != null) {
                    $this$drainConcurrentItemQueue_u24lambda_u241.add(ePoll);
                }
            } while (!queue.isEmpty());
            List<E> listBuild = CollectionsKt.build($this$drainConcurrentItemQueue_u24lambda_u241);
            if (listBuild.isEmpty()) {
                return null;
            }
            return listBuild;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void printMountItem(MountItem mountItem, String prefix) {
            List<String> mountItemLines;
            List $this$dropLastWhile$iv = StringsKt.split$default((CharSequence) mountItem.toString(), new String[]{"\n"}, false, 0, 6, (Object) null);
            if (!$this$dropLastWhile$iv.isEmpty()) {
                ListIterator iterator$iv = $this$dropLastWhile$iv.listIterator($this$dropLastWhile$iv.size());
                while (true) {
                    if (iterator$iv.hasPrevious()) {
                        String it = (String) iterator$iv.previous();
                        if (!(it.length() == 0)) {
                            mountItemLines = CollectionsKt.take($this$dropLastWhile$iv, iterator$iv.nextIndex() + 1);
                            break;
                        }
                    } else {
                        mountItemLines = CollectionsKt.emptyList();
                        break;
                    }
                }
            } else {
                mountItemLines = CollectionsKt.emptyList();
                break;
            }
            for (String line : mountItemLines) {
                FLog.e(MountItemDispatcher.TAG, prefix + ": " + line);
            }
        }
    }
}
