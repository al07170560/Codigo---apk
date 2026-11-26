package com.swmansion.rnscreens.gamma.tabs.screen;

import com.swmansion.rnscreens.utils.RNSLog;
import kotlin.Metadata;

/* JADX INFO: compiled from: TabsScreenEventEmitter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"logEventDispatch", "", "viewTag", "", "eventName", "", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TabsScreenEventEmitterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void logEventDispatch(int viewTag, String eventName) {
        RNSLog.INSTANCE.d(TabsScreenEventEmitter.TAG, "TabsScreen [" + viewTag + "] emits event: " + eventName);
    }
}
