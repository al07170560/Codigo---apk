package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: JNIDeallocator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u001eB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0007J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u001aJ\f\u0010\u001b\u001a\u00020\u0011*\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0018\u00010\u000fR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lexpo/modules/kotlin/jni/JNIDeallocator;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "shouldCreateDestructorThread", "", "<init>", "(Z)V", "referenceQueue", "Ljava/lang/ref/ReferenceQueue;", "Lexpo/modules/kotlin/jni/Destructible;", "destructorMap", "", "Ljava/lang/ref/PhantomReference;", "Lcom/facebook/jni/HybridData;", "destructorThread", "Lexpo/modules/kotlin/jni/JNIDeallocator$DeallocatorThread;", "addReference", "", "destructible", "deallocate", "deallocate$expo_modules_core_debug", "()Lkotlin/Unit;", "processPendingReferences", "", "processPendingReferences$expo_modules_core_debug", "inspectMemory", "", "deallocator", "Ljava/lang/Thread;", "close", "DeallocatorThread", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JNIDeallocator implements AutoCloseable {
    private final Map<PhantomReference<Destructible>, HybridData> destructorMap;
    private final DeallocatorThread destructorThread;
    private final ReferenceQueue<Destructible> referenceQueue;

    public JNIDeallocator() {
        this(false, 1, null);
    }

    /* JADX INFO: compiled from: JNIDeallocator.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lexpo/modules/kotlin/jni/JNIDeallocator$DeallocatorThread;", "Ljava/lang/Thread;", "<init>", "(Lexpo/modules/kotlin/jni/JNIDeallocator;)V", "run", "", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class DeallocatorThread extends Thread {
        public DeallocatorThread() {
            super("Expo JNI deallocator");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            JNIDeallocator.this.deallocator(this);
        }
    }

    public JNIDeallocator(boolean shouldCreateDestructorThread) {
        DeallocatorThread $this$destructorThread_u24lambda_u240;
        this.referenceQueue = new ReferenceQueue<>();
        this.destructorMap = new LinkedHashMap();
        if (shouldCreateDestructorThread) {
            $this$destructorThread_u24lambda_u240 = new DeallocatorThread();
            $this$destructorThread_u24lambda_u240.start();
        } else {
            $this$destructorThread_u24lambda_u240 = null;
        }
        this.destructorThread = $this$destructorThread_u24lambda_u240;
    }

    public /* synthetic */ JNIDeallocator(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public final void addReference(Destructible destructible) {
        Intrinsics.checkNotNullParameter(destructible, "destructible");
        synchronized (this) {
            this.destructorMap.put(new PhantomReference<>(destructible, this.referenceQueue), destructible.getMHybridData());
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Unit deallocate$expo_modules_core_debug() {
        Unit unit;
        synchronized (this) {
            Iterable $this$forEach$iv = this.destructorMap.values();
            for (Object element$iv : $this$forEach$iv) {
                HybridData it = (HybridData) element$iv;
                it.resetNative();
            }
            this.destructorMap.clear();
            DeallocatorThread deallocatorThread = this.destructorThread;
            if (deallocatorThread != null) {
                deallocatorThread.interrupt();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    public final int processPendingReferences$expo_modules_core_debug() {
        int processed;
        synchronized (this) {
            processed = 0;
            while (true) {
                Reference<? extends Destructible> referencePoll = this.referenceQueue.poll();
                if (referencePoll != null) {
                    HybridData hybridData = (HybridData) TypeIntrinsics.asMutableMap(this.destructorMap).remove(referencePoll);
                    if (hybridData != null) {
                        hybridData.resetNative();
                    }
                    processed++;
                }
            }
        }
        return processed;
    }

    public final List<HybridData> inspectMemory() {
        ArrayList arrayList;
        boolean zIsValid;
        synchronized (this) {
            Iterable $this$filter$iv = this.destructorMap.values();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                HybridData it = (HybridData) element$iv$iv;
                synchronized (it) {
                    zIsValid = it.isValid();
                }
                if (zIsValid) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add((HybridData) item$iv$iv);
            }
            arrayList = (List) destination$iv$iv2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deallocator(Thread $this$deallocator) {
        while (!$this$deallocator.isInterrupted()) {
            try {
                Reference<? extends Destructible> referenceRemove = this.referenceQueue.remove();
                HybridData hybridData = this.destructorMap.get(referenceRemove);
                if (hybridData != null) {
                    hybridData.resetNative();
                }
                synchronized (this) {
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        deallocate$expo_modules_core_debug();
    }
}
