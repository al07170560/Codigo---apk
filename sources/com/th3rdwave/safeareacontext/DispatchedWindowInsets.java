package com.th3rdwave.safeareacontext;

import android.view.View;
import android.view.WindowInsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/th3rdwave/safeareacontext/DispatchedWindowInsets;", "", "<init>", "()V", "mInsets", "Landroid/view/WindowInsets;", "mRootInsets", "update", "", "view", "Landroid/view/View;", "insets", "get", "clear", "react-native-safe-area-context_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DispatchedWindowInsets {
    private WindowInsets mInsets;
    private WindowInsets mRootInsets;

    public final void update(View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mInsets = insets;
        this.mRootInsets = view.getRootWindowInsets();
    }

    public final WindowInsets get(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WindowInsets insets = this.mInsets;
        if (insets != null && Intrinsics.areEqual(view.getRootWindowInsets(), this.mRootInsets)) {
            return insets;
        }
        return null;
    }

    public final void clear() {
        this.mInsets = null;
        this.mRootInsets = null;
    }
}
