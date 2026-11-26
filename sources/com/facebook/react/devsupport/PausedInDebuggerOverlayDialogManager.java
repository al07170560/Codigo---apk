package com.facebook.react.devsupport;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.util.Supplier;
import com.facebook.react.R;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PausedInDebuggerOverlayDialogManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/devsupport/PausedInDebuggerOverlayDialogManager;", "Lcom/facebook/react/devsupport/interfaces/PausedInDebuggerOverlayManager;", "contextSupplier", "Landroidx/core/util/Supplier;", "Landroid/content/Context;", "<init>", "(Landroidx/core/util/Supplier;)V", "pausedInDebuggerDialog", "Landroid/app/Dialog;", "showPausedInDebuggerOverlay", "", "message", "", "listener", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PausedInDebuggerOverlayCommandListener;", "hidePausedInDebuggerOverlay", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PausedInDebuggerOverlayDialogManager implements PausedInDebuggerOverlayManager {
    private final Supplier<Context> contextSupplier;
    private Dialog pausedInDebuggerDialog;

    public PausedInDebuggerOverlayDialogManager(Supplier<Context> contextSupplier) {
        Intrinsics.checkNotNullParameter(contextSupplier, "contextSupplier");
        this.contextSupplier = contextSupplier;
    }

    @Override // com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager
    public void showPausedInDebuggerOverlay(final String message, final DevSupportManager.PausedInDebuggerOverlayCommandListener listener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(listener, "listener");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.PausedInDebuggerOverlayDialogManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PausedInDebuggerOverlayDialogManager.showPausedInDebuggerOverlay$lambda$3(this.f$0, message, listener);
            }
        });
    }

    static final void showPausedInDebuggerOverlay$lambda$3(PausedInDebuggerOverlayDialogManager this$0, String $message, final DevSupportManager.PausedInDebuggerOverlayCommandListener $listener) {
        Window dialogWindow;
        Dialog dialog = this$0.pausedInDebuggerDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        Context context = this$0.contextSupplier.get();
        if (context == null) {
            return;
        }
        View dialogView = LayoutInflater.from(context).inflate(R.layout.paused_in_debugger_view, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(dialogView, "inflate(...)");
        dialogView.findViewById(R.id.button).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.PausedInDebuggerOverlayDialogManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                $listener.onResume();
            }
        });
        ((TextView) dialogView.findViewById(R.id.button_text)).setText($message);
        Dialog $this$showPausedInDebuggerOverlay_u24lambda_u243_u24lambda_u241 = new Dialog(context, R.style.NoAnimationDialog);
        $this$showPausedInDebuggerOverlay_u24lambda_u243_u24lambda_u241.setContentView(dialogView);
        $this$showPausedInDebuggerOverlay_u24lambda_u243_u24lambda_u241.setCancelable(false);
        this$0.pausedInDebuggerDialog = $this$showPausedInDebuggerOverlay_u24lambda_u243_u24lambda_u241;
        Dialog dialog2 = this$0.pausedInDebuggerDialog;
        if (dialog2 != null && (dialogWindow = dialog2.getWindow()) != null) {
            WindowManager.LayoutParams layoutParams = dialogWindow.getAttributes();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getAttributes(...)");
            layoutParams.dimAmount = 0.2f;
            dialogWindow.setAttributes(layoutParams);
            dialogWindow.addFlags(2);
            dialogWindow.setGravity(48);
            dialogWindow.setElevation(0.0f);
            dialogWindow.setBackgroundDrawable(new ColorDrawable(0));
            dialogWindow.setBackgroundDrawableResource(R.drawable.paused_in_debugger_background);
        }
        Dialog dialog3 = this$0.pausedInDebuggerDialog;
        if (dialog3 != null) {
            dialog3.show();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager
    public void hidePausedInDebuggerOverlay() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.PausedInDebuggerOverlayDialogManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PausedInDebuggerOverlayDialogManager.hidePausedInDebuggerOverlay$lambda$4(this.f$0);
            }
        });
    }

    static final void hidePausedInDebuggerOverlay$lambda$4(PausedInDebuggerOverlayDialogManager this$0) {
        Dialog dialog = this$0.pausedInDebuggerDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this$0.pausedInDebuggerDialog = null;
    }
}
