package expo.modules.kotlin.views;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorView.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isErrorView", "", "Landroid/view/View;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ErrorViewKt {
    public static final boolean isErrorView(View $this$isErrorView) {
        Intrinsics.checkNotNullParameter($this$isErrorView, "<this>");
        return ($this$isErrorView instanceof ErrorView) || ($this$isErrorView instanceof ErrorGroupView);
    }
}
