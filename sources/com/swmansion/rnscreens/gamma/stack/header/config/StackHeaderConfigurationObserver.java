package com.swmansion.rnscreens.gamma.stack.header.config;

import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuElementUpdate;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: StackHeaderConfigurationObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfigurationObserver;", "", "onConfigChanged", "", "config", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfigurationProviding;", "onMenuElementsUpdated", "updates", "", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementUpdate;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface StackHeaderConfigurationObserver {
    void onConfigChanged(StackHeaderConfigurationProviding config);

    void onMenuElementsUpdated(List<StackHeaderToolbarMenuElementUpdate> updates);
}
