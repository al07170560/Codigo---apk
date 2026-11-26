package com.swmansion.rnscreens.gamma.common.container;

import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerUtils.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¨\u0006\u000b"}, d2 = {"findParentContainerItem", "Lcom/swmansion/rnscreens/gamma/common/container/ContainerItem;", "searchStartPoint", "Landroid/view/ViewGroup;", "registerWithParentContainerItem", "container", "Lcom/swmansion/rnscreens/gamma/common/container/Container;", "unregisterFromParentContainerItem", "", "parentContainerItem", "childContainer", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ContainerUtilsKt {
    public static final ContainerItem findParentContainerItem(ViewGroup searchStartPoint) {
        Intrinsics.checkNotNullParameter(searchStartPoint, "searchStartPoint");
        for (ViewParent currView = searchStartPoint.getParent(); currView != null; currView = currView.getParent()) {
            if (currView instanceof ContainerItem) {
                return (ContainerItem) currView;
            }
        }
        return null;
    }

    public static final ContainerItem registerWithParentContainerItem(Container container, ViewGroup searchStartPoint) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(searchStartPoint, "searchStartPoint");
        ContainerItem it = findParentContainerItem(searchStartPoint);
        if (it == null) {
            return null;
        }
        it.registerNestedContainer(container);
        return it;
    }

    public static final void unregisterFromParentContainerItem(ContainerItem parentContainerItem, Container childContainer) {
        Intrinsics.checkNotNullParameter(childContainer, "childContainer");
        if (parentContainerItem != null) {
            parentContainerItem.unregisterNestedContainer(childContainer);
        }
    }
}
