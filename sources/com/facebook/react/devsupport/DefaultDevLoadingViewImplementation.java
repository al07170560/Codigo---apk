package com.facebook.react.devsupport;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.common.logging.FLog;
import com.facebook.react.R;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.devsupport.interfaces.DevLoadingViewManager;
import com.facebook.react.uimanager.ViewProps;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DefaultDevLoadingViewImplementation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J3\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0013J5\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u000bH\u0016J1\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/facebook/react/devsupport/DefaultDevLoadingViewImplementation;", "Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;", "reactInstanceDevHelper", "Lcom/facebook/react/devsupport/ReactInstanceDevHelper;", "<init>", "(Lcom/facebook/react/devsupport/ReactInstanceDevHelper;)V", "devLoadingView", "Landroid/widget/TextView;", "devLoadingPopup", "Landroid/widget/PopupWindow;", "showMessage", "", "message", "", "color", "", ViewProps.BACKGROUND_COLOR, "dismissButton", "", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;)V", "updateProgress", "status", "done", "", "total", "percent", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "hide", "showInternal", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Z)V", "hideInternal", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultDevLoadingViewImplementation implements DevLoadingViewManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isEnabled = true;
    private PopupWindow devLoadingPopup;
    private TextView devLoadingView;
    private final ReactInstanceDevHelper reactInstanceDevHelper;

    public DefaultDevLoadingViewImplementation(ReactInstanceDevHelper reactInstanceDevHelper) {
        Intrinsics.checkNotNullParameter(reactInstanceDevHelper, "reactInstanceDevHelper");
        this.reactInstanceDevHelper = reactInstanceDevHelper;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevLoadingViewManager
    public void showMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        showMessage(message, null, null, false);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevLoadingViewManager
    public void showMessage(final String message, final Double color, final Double backgroundColor, final Boolean dismissButton) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!isEnabled) {
            return;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DefaultDevLoadingViewImplementation$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                DefaultDevLoadingViewImplementation defaultDevLoadingViewImplementation = this.f$0;
                String str = message;
                Double d = color;
                Double d2 = backgroundColor;
                Boolean bool = dismissButton;
                defaultDevLoadingViewImplementation.showInternal(str, d, d2, bool != null ? bool.booleanValue() : false);
            }
        });
    }

    @Override // com.facebook.react.devsupport.interfaces.DevLoadingViewManager
    public void updateProgress(final String status, final Integer done, final Integer total, final Integer percent) {
        if (!isEnabled) {
            return;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DefaultDevLoadingViewImplementation$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DefaultDevLoadingViewImplementation.updateProgress$lambda$1(percent, done, total, this, status);
            }
        });
    }

    static final void updateProgress$lambda$1(Integer $percent, Integer $done, Integer $total, DefaultDevLoadingViewImplementation this$0, String $status) {
        String percentage;
        if ($percent != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            percentage = String.format(Locale.getDefault(), " %d%%", Arrays.copyOf(new Object[]{$percent}, 1));
            Intrinsics.checkNotNullExpressionValue(percentage, "format(...)");
        } else if ($done != null && $total != null && $total.intValue() > 0) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            percentage = String.format(Locale.getDefault(), " %.1f%%", Arrays.copyOf(new Object[]{Float.valueOf(($done.intValue() / $total.intValue()) * 100.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(percentage, "format(...)");
        } else {
            percentage = "";
        }
        TextView textView = this$0.devLoadingView;
        if (textView != null) {
            textView.setText(($status == null ? "Loading" : $status) + percentage + "…");
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevLoadingViewManager
    public void hide() {
        if (isEnabled) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DefaultDevLoadingViewImplementation$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.hideInternal();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    public final void showInternal(String message, Double color, Double backgroundColor, boolean dismissButton) {
        boolean z;
        PopupWindow popupWindow = this.devLoadingPopup;
        if (popupWindow != null) {
            z = popupWindow.isShowing();
        }
        if (z) {
            return;
        }
        Activity currentActivity = this.reactInstanceDevHelper.getCurrentActivity();
        if (currentActivity == null) {
            FLog.e(ReactConstants.TAG, "Unable to display loading message because react activity isn't available");
            return;
        }
        try {
            Rect rectangle = new Rect();
            currentActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rectangle);
            int topOffset = rectangle.top;
            Object systemService = currentActivity.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            LayoutInflater inflater = (LayoutInflater) systemService;
            View viewInflate = inflater.inflate(R.layout.dev_loading_view, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup rootView = (ViewGroup) viewInflate;
            TextView textView = (TextView) rootView.findViewById(R.id.loading_text);
            textView.setText(message);
            Button dismissButtonView = (Button) rootView.findViewById(R.id.dismiss_button);
            if (dismissButton) {
                try {
                    dismissButtonView.setVisibility(0);
                } catch (WindowManager.BadTokenException e) {
                    FLog.e(ReactConstants.TAG, "Unable to display loading message because react activity isn't active, message: " + message);
                    return;
                }
            } else {
                dismissButtonView.setVisibility(8);
            }
            int textColor = color != null ? (int) color.doubleValue() : -1;
            int bgColor = backgroundColor != null ? (int) backgroundColor.doubleValue() : Color.rgb(64, 64, 64);
            textView.setTextColor(textColor);
            rootView.setBackgroundColor(bgColor);
            if (dismissButton) {
                dismissButtonView.setTextColor(textColor);
                int red = (int) (((double) Color.red(bgColor)) * 0.7d);
                int green = (int) (((double) Color.green(bgColor)) * 0.7d);
                try {
                    int blue = (int) (((double) Color.blue(bgColor)) * 0.7d);
                    int darkerColor = Color.rgb(red, green, blue);
                    GradientDrawable drawable = new GradientDrawable();
                    drawable.setColor(darkerColor);
                    drawable.setCornerRadius(rootView.getResources().getDisplayMetrics().density * 15.0f);
                    dismissButtonView.setBackground(drawable);
                    dismissButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.DefaultDevLoadingViewImplementation$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.hideInternal();
                        }
                    });
                } catch (WindowManager.BadTokenException e2) {
                    FLog.e(ReactConstants.TAG, "Unable to display loading message because react activity isn't active, message: " + message);
                    return;
                }
            }
            rootView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.DefaultDevLoadingViewImplementation$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.hideInternal();
                }
            });
            PopupWindow popup = new PopupWindow(rootView, -1, -2);
            popup.showAtLocation(currentActivity.getWindow().getDecorView(), 0, 0, topOffset);
            this.devLoadingView = textView;
            this.devLoadingPopup = popup;
        } catch (WindowManager.BadTokenException e3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideInternal() {
        PopupWindow popup = this.devLoadingPopup;
        if (popup != null && popup.isShowing()) {
            popup.dismiss();
            this.devLoadingPopup = null;
            this.devLoadingView = null;
        }
    }

    /* JADX INFO: compiled from: DefaultDevLoadingViewImplementation.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/facebook/react/devsupport/DefaultDevLoadingViewImplementation$Companion;", "", "<init>", "()V", "isEnabled", "", "setDevLoadingEnabled", "", ViewProps.ENABLED, "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setDevLoadingEnabled(boolean enabled) {
            DefaultDevLoadingViewImplementation.isEnabled = enabled;
        }
    }
}
