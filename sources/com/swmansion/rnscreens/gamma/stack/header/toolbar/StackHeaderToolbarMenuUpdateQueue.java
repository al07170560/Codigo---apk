package com.swmansion.rnscreens.gamma.stack.header.toolbar;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: StackHeaderToolbarMenuUpdateQueue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0002\b\u0012J\r\u0010\u0013\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuUpdateQueue;", "", "iconResolver", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuIconResolver;", "delegate", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuUpdateQueueDelegate;", "<init>", "(Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuIconResolver;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuUpdateQueueDelegate;)V", "pendingBatches", "Lkotlin/collections/ArrayDeque;", "", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementRawUpdate;", "isProcessing", "", "isTornDown", "enqueue", "", "batch", "enqueue$react_native_screens_debug", "tearDown", "tearDown$react_native_screens_debug", "processNext", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackHeaderToolbarMenuUpdateQueue {
    private final StackHeaderToolbarMenuUpdateQueueDelegate delegate;
    private final StackHeaderToolbarMenuIconResolver iconResolver;
    private boolean isProcessing;
    private boolean isTornDown;
    private final ArrayDeque<List<StackHeaderToolbarMenuElementRawUpdate>> pendingBatches;

    public StackHeaderToolbarMenuUpdateQueue(StackHeaderToolbarMenuIconResolver iconResolver, StackHeaderToolbarMenuUpdateQueueDelegate delegate) {
        Intrinsics.checkNotNullParameter(iconResolver, "iconResolver");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.iconResolver = iconResolver;
        this.delegate = delegate;
        this.pendingBatches = new ArrayDeque<>();
    }

    public final void enqueue$react_native_screens_debug(List<StackHeaderToolbarMenuElementRawUpdate> batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        if (batch.isEmpty()) {
            return;
        }
        this.pendingBatches.addLast(batch);
        if (!this.isProcessing) {
            processNext();
        }
    }

    public final void tearDown$react_native_screens_debug() {
        this.pendingBatches.clear();
        this.isTornDown = true;
        this.isProcessing = false;
    }

    private final void processNext() {
        StackHeaderToolbarMenuElementUpdate[] updates;
        Ref.IntRef outstanding;
        StackHeaderToolbarMenuUpdateQueue stackHeaderToolbarMenuUpdateQueue = this;
        while (true) {
            List<StackHeaderToolbarMenuElementRawUpdate> listFirstOrNull = stackHeaderToolbarMenuUpdateQueue.pendingBatches.firstOrNull();
            if (listFirstOrNull == null) {
                stackHeaderToolbarMenuUpdateQueue.isProcessing = false;
                return;
            }
            stackHeaderToolbarMenuUpdateQueue.isProcessing = true;
            StackHeaderToolbarMenuElementUpdate[] updates2 = new StackHeaderToolbarMenuElementUpdate[listFirstOrNull.size()];
            Ref.IntRef outstanding2 = new Ref.IntRef();
            outstanding2.element = listFirstOrNull.size();
            Ref.BooleanRef isProcessingBatch = new Ref.BooleanRef();
            isProcessingBatch.element = true;
            List<StackHeaderToolbarMenuElementRawUpdate> $this$forEachIndexed$iv = listFirstOrNull;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final StackHeaderToolbarMenuElementRawUpdate update = (StackHeaderToolbarMenuElementRawUpdate) item$iv;
                StackHeaderToolbarMenuItemIconSource iconSource = update.getIconSource();
                if (iconSource == null) {
                    updates = updates2;
                    outstanding = outstanding2;
                    processNext$onElementResolved(updates, stackHeaderToolbarMenuUpdateQueue, listFirstOrNull, outstanding, isProcessingBatch, index$iv, update.getOptions());
                } else {
                    final StackHeaderToolbarMenuElementUpdate[] updates3 = updates2;
                    final Ref.IntRef outstanding3 = outstanding2;
                    StackHeaderToolbarMenuIconResolver stackHeaderToolbarMenuIconResolver = stackHeaderToolbarMenuUpdateQueue.iconResolver;
                    final Ref.BooleanRef isProcessingBatch2 = isProcessingBatch;
                    final StackHeaderToolbarMenuUpdateQueue stackHeaderToolbarMenuUpdateQueue2 = stackHeaderToolbarMenuUpdateQueue;
                    final int index = index$iv;
                    final List<StackHeaderToolbarMenuElementRawUpdate> list = listFirstOrNull;
                    Function1<? super StackHeaderToolbarFieldUpdate<? extends Drawable>, Unit> function1 = new Function1() { // from class: com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuUpdateQueue$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return StackHeaderToolbarMenuUpdateQueue.processNext$lambda$3$lambda$2(index, update, updates3, stackHeaderToolbarMenuUpdateQueue2, list, outstanding3, isProcessingBatch2, (StackHeaderToolbarFieldUpdate) obj);
                        }
                    };
                    updates = updates3;
                    outstanding = outstanding3;
                    stackHeaderToolbarMenuUpdateQueue = stackHeaderToolbarMenuUpdateQueue2;
                    isProcessingBatch = isProcessingBatch2;
                    listFirstOrNull = list;
                    stackHeaderToolbarMenuIconResolver.resolve(iconSource, function1);
                }
                outstanding2 = outstanding;
                index$iv = index$iv2;
                updates2 = updates;
            }
            StackHeaderToolbarMenuElementUpdate[] updates4 = updates2;
            isProcessingBatch.element = false;
            if (outstanding2.element > 0) {
                return;
            } else {
                processNext$dispatchResolvedBatch(stackHeaderToolbarMenuUpdateQueue, updates4);
            }
        }
    }

    private static final void processNext$dispatchResolvedBatch(StackHeaderToolbarMenuUpdateQueue this$0, StackHeaderToolbarMenuElementUpdate[] updates) {
        this$0.pendingBatches.removeFirst();
        StackHeaderToolbarMenuUpdateQueueDelegate stackHeaderToolbarMenuUpdateQueueDelegate = this$0.delegate;
        Collection destination$iv$iv = new ArrayList(updates.length);
        for (StackHeaderToolbarMenuElementUpdate stackHeaderToolbarMenuElementUpdate : updates) {
            if (stackHeaderToolbarMenuElementUpdate == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            destination$iv$iv.add(stackHeaderToolbarMenuElementUpdate);
        }
        stackHeaderToolbarMenuUpdateQueueDelegate.onUpdatesResolved((List) destination$iv$iv);
    }

    private static final void processNext$onElementResolved(StackHeaderToolbarMenuElementUpdate[] updates, StackHeaderToolbarMenuUpdateQueue this$0, List<StackHeaderToolbarMenuElementRawUpdate> list, Ref.IntRef outstanding, Ref.BooleanRef isProcessingBatch, int index, StackHeaderToolbarMenuElementOptions options) {
        if (!(updates[index] == null)) {
            throw new IllegalStateException("[RNScreens] Unexpected duplicated element resolution.".toString());
        }
        if (this$0.isTornDown) {
            return;
        }
        updates[index] = new StackHeaderToolbarMenuElementUpdate(list.get(index).getId(), options);
        outstanding.element--;
        if (outstanding.element == 0 && !isProcessingBatch.element) {
            processNext$dispatchResolvedBatch(this$0, updates);
            this$0.processNext();
        }
    }

    static final Unit processNext$lambda$3$lambda$2(int $index, StackHeaderToolbarMenuElementRawUpdate $update, StackHeaderToolbarMenuElementUpdate[] $updates, StackHeaderToolbarMenuUpdateQueue this$0, List $batch, Ref.IntRef $outstanding, Ref.BooleanRef $isProcessingBatch, StackHeaderToolbarFieldUpdate icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        StackHeaderToolbarMenuElementOptions options = $update.getOptions();
        processNext$onElementResolved($updates, this$0, $batch, $outstanding, $isProcessingBatch, $index, options.copy((16255 & 1) != 0 ? options.title : null, (16255 & 2) != 0 ? options.titleCondensed : null, (16255 & 4) != 0 ? options.tooltipText : null, (16255 & 8) != 0 ? options.accessibilityLabel : null, (16255 & 16) != 0 ? options.hidden : null, (16255 & 32) != 0 ? options.disabled : null, (16255 & 64) != 0 ? options.showAsAction : null, (16255 & 128) != 0 ? options.icon : icon, (16255 & 256) != 0 ? options.iconTintColorNormal : null, (16255 & 512) != 0 ? options.iconTintColorPressed : null, (16255 & 1024) != 0 ? options.iconTintColorFocused : null, (16255 & 2048) != 0 ? options.iconTintColorDisabled : null, (16255 & 4096) != 0 ? options.checked : null, (16255 & 8192) != 0 ? options.menuTitle : null));
        return Unit.INSTANCE;
    }
}
