package com.facebook.react.bridge;

import android.view.ViewGroup;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScrollEndedListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/facebook/react/bridge/ScrollEndedListener;", "", "onScrollEnded", "", "scrollView", "Landroid/view/ViewGroup;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ScrollEndedListener {
    void onScrollEnded(ViewGroup scrollView);
}
