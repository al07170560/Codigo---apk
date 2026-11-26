package com.swmansion.rnscreens.gamma.tabs.container;

import android.content.Context;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomBottomNavigationView.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/container/CustomBottomNavigationView;", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Lcom/facebook/react/uimanager/ReactPointerEventsView;", "context", "Landroid/content/Context;", "container", "Lcom/swmansion/rnscreens/gamma/tabs/container/TabsContainer;", "<init>", "(Landroid/content/Context;Lcom/swmansion/rnscreens/gamma/tabs/container/TabsContainer;)V", "getContainer", "()Lcom/swmansion/rnscreens/gamma/tabs/container/TabsContainer;", "actionOrigin", "Lcom/swmansion/rnscreens/gamma/tabs/container/TabsActionOrigin;", ViewProps.POINTER_EVENTS, "Lcom/facebook/react/uimanager/PointerEvents;", "getPointerEvents", "()Lcom/facebook/react/uimanager/PointerEvents;", "setSelectedItemIdWithActionOrigin", "", "itemId", "", "setSelectedItemIdWithActionOrigin$react_native_screens_debug", "setSelectedItemId", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomBottomNavigationView extends BottomNavigationView implements ReactPointerEventsView {
    private TabsActionOrigin actionOrigin;
    private final TabsContainer container;

    public final TabsContainer getContainer() {
        return this.container;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomBottomNavigationView(Context context, TabsContainer container) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        CustomBottomNavigationView $this$isVisible$iv = this;
        return $this$isVisible$iv.getVisibility() == 0 ? PointerEvents.AUTO : PointerEvents.NONE;
    }

    public final void setSelectedItemIdWithActionOrigin$react_native_screens_debug(int itemId, TabsActionOrigin actionOrigin) {
        Intrinsics.checkNotNullParameter(actionOrigin, "actionOrigin");
        if (!(actionOrigin != TabsActionOrigin.USER)) {
            throw new IllegalArgumentException("[RNScreens] User-triggered actions should be processed via regular setSelectedItemId callback".toString());
        }
        this.actionOrigin = actionOrigin;
        setSelectedItemId(itemId);
        this.actionOrigin = null;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setSelectedItemId(int itemId) {
        if (this.actionOrigin == null) {
            this.actionOrigin = TabsActionOrigin.USER;
        }
        TabsActionOrigin actionOrigin = this.actionOrigin;
        if (actionOrigin == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        super.setSelectedItemId(itemId);
        this.container.onAfterSetSelectedItemId$react_native_screens_debug(itemId, actionOrigin);
        this.actionOrigin = null;
    }
}
