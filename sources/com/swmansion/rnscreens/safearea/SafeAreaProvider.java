package com.swmansion.rnscreens.safearea;

import kotlin.Metadata;

/* JADX INFO: compiled from: SafeAreaProvider.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/swmansion/rnscreens/safearea/SafeAreaProvider;", "", "setOnInterfaceInsetsChangeListener", "", "listener", "Lcom/swmansion/rnscreens/safearea/SafeAreaView;", "removeOnInterfaceInsetsChangeListener", "getInterfaceInsets", "Lcom/swmansion/rnscreens/safearea/EdgeInsets;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SafeAreaProvider {
    EdgeInsets getInterfaceInsets();

    void removeOnInterfaceInsetsChangeListener(SafeAreaView listener);

    void setOnInterfaceInsetsChangeListener(SafeAreaView listener);
}
