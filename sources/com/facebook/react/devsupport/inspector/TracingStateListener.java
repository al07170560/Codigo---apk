package com.facebook.react.devsupport.inspector;

import kotlin.Metadata;

/* JADX INFO: compiled from: TracingStateListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bá\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/inspector/TracingStateListener;", "", "onStateChanged", "", "state", "Lcom/facebook/react/devsupport/inspector/TracingState;", "screenshotsEnabled", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TracingStateListener {
    void onStateChanged(TracingState state, boolean screenshotsEnabled);
}
