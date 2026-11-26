package com.swmansion.rnscreens.gamma.stack.host;

import com.swmansion.rnscreens.gamma.stack.screen.StackScreen;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackContainerUpdateCoordinator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0013J#\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0000¢\u0006\u0002\b\u0019R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/host/StackContainerUpdateCoordinator;", "", "<init>", "()V", "pendingPushOperations", "", "Lcom/swmansion/rnscreens/gamma/stack/host/PushOperation;", "pendingPopOperations", "Lcom/swmansion/rnscreens/gamma/stack/host/PopOperation;", "hasPendingOperations", "", "getHasPendingOperations", "()Z", "addPushOperation", "", "stackScreen", "Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen;", "addPushOperation$react_native_screens_debug", "addPopOperation", "addPopOperation$react_native_screens_debug", "executePendingOperationsIfNeeded", "container", "Lcom/swmansion/rnscreens/gamma/stack/host/StackContainer;", "renderedScreens", "", "executePendingOperationsIfNeeded$react_native_screens_debug", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackContainerUpdateCoordinator {
    private final List<PushOperation> pendingPushOperations = new ArrayList();
    private final List<PopOperation> pendingPopOperations = new ArrayList();

    private final boolean getHasPendingOperations() {
        return (this.pendingPushOperations.isEmpty() && this.pendingPopOperations.isEmpty()) ? false : true;
    }

    public final void addPushOperation$react_native_screens_debug(StackScreen stackScreen) {
        Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
        this.pendingPushOperations.add(new PushOperation(stackScreen));
    }

    public final void addPopOperation$react_native_screens_debug(StackScreen stackScreen) {
        Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
        this.pendingPopOperations.add(new PopOperation(stackScreen));
    }

    public final void executePendingOperationsIfNeeded$react_native_screens_debug(StackContainer container, List<StackScreen> renderedScreens) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(renderedScreens, "renderedScreens");
        if (!getHasPendingOperations()) {
            return;
        }
        Iterable $this$map$iv = this.pendingPopOperations;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            PopOperation it = (PopOperation) item$iv$iv;
            destination$iv$iv.add(new Pair(Integer.valueOf(renderedScreens.indexOf(it.getScreen())), it));
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        Iterable $this$forEach$iv = CollectionsKt.asReversed(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.swmansion.rnscreens.gamma.stack.host.StackContainerUpdateCoordinator$executePendingOperationsIfNeeded$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t;
                Integer num = (Integer) it2.getFirst();
                Pair it3 = (Pair) t2;
                return ComparisonsKt.compareValues(num, (Integer) it3.getFirst());
            }
        }));
        for (Object element$iv : $this$forEach$iv) {
            PopOperation operation = (PopOperation) ((Pair) element$iv).component2();
            container.enqueuePopOperation$react_native_screens_debug(operation.getScreen());
        }
        Iterable $this$forEach$iv2 = this.pendingPushOperations;
        Iterable $this$map$iv2 = $this$forEach$iv2;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            PushOperation it2 = (PushOperation) item$iv$iv2;
            destination$iv$iv2.add(new Pair(Integer.valueOf(renderedScreens.indexOf(it2.getScreen())), it2));
        }
        Iterable $this$sortedBy$iv2 = (List) destination$iv$iv2;
        Iterable $this$forEach$iv3 = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.swmansion.rnscreens.gamma.stack.host.StackContainerUpdateCoordinator$executePendingOperationsIfNeeded$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it3 = (Pair) t;
                Integer num = (Integer) it3.getFirst();
                Pair it4 = (Pair) t2;
                return ComparisonsKt.compareValues(num, (Integer) it4.getFirst());
            }
        });
        for (Object element$iv2 : $this$forEach$iv3) {
            PushOperation operation2 = (PushOperation) ((Pair) element$iv2).component2();
            container.enqueuePushOperation$react_native_screens_debug(operation2.getScreen());
        }
        container.performContainerUpdateIfNeeded$react_native_screens_debug();
        this.pendingPopOperations.clear();
        this.pendingPushOperations.clear();
    }
}
