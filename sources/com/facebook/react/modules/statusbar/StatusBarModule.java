package com.facebook.react.modules.statusbar;

import android.app.Activity;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.facebook.common.logging.FLog;
import com.facebook.fbreact.specs.NativeStatusBarManagerAndroidSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.interfaces.ExtraWindowEventListener;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatusBarModule.kt */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "StatusBarManager")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0014\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0014J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/react/modules/statusbar/StatusBarModule;", "Lcom/facebook/fbreact/specs/NativeStatusBarManagerAndroidSpec;", "Lcom/facebook/react/interfaces/ExtraWindowEventListener;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "invalidate", "", "onExtraWindowCreate", "window", "Landroid/view/Window;", "onExtraWindowDestroy", "getTypedExportedConstants", "", "", "", "setHidden", ViewProps.HIDDEN, "", "setStyle", "style", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StatusBarModule extends NativeStatusBarManagerAndroidSpec implements ExtraWindowEventListener {
    private static final String HEIGHT_KEY = "HEIGHT";
    public static final String NAME = "StatusBarManager";
    private static final Set<Window> extraWindows = Collections.newSetFromMap(new WeakHashMap());

    public StatusBarModule(ReactApplicationContext reactContext) {
        super(reactContext);
        getReactApplicationContext().addExtraWindowEventListener(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        getReactApplicationContext().removeExtraWindowEventListener(this);
    }

    @Override // com.facebook.react.interfaces.ExtraWindowEventListener
    public void onExtraWindowCreate(Window window) {
        Window activityWindow;
        Intrinsics.checkNotNullParameter(window, "window");
        extraWindows.add(window);
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null && (activityWindow = currentActivity.getWindow()) != null) {
            WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(activityWindow, activityWindow.getDecorView());
            Intrinsics.checkNotNullExpressionValue(controller, "getInsetsController(...)");
            WindowInsetsCompat insets = ViewCompat.getRootWindowInsets(activityWindow.getDecorView());
            String style = controller.isAppearanceLightStatusBars() ? "dark-content" : "light-content";
            boolean visible = insets != null ? insets.isVisible(WindowInsetsCompat.Type.statusBars()) : true;
            WindowUtilKt.setStatusBarStyle(window, style);
            WindowUtilKt.setStatusBarVisibility(window, visible ? false : true);
        }
    }

    @Override // com.facebook.react.interfaces.ExtraWindowEventListener
    public void onExtraWindowDestroy(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        extraWindows.remove(window);
    }

    @Override // com.facebook.fbreact.specs.NativeStatusBarManagerAndroidSpec
    protected Map<String, Object> getTypedExportedConstants() {
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        return MapsKt.mapOf(TuplesKt.to(HEIGHT_KEY, Float.valueOf(PixelUtil.toDIPFromPixel(DisplayMetricsHolder.INSTANCE.getStatusBarHeightPx$ReactAndroid(currentActivity)))));
    }

    @Override // com.facebook.fbreact.specs.NativeStatusBarManagerAndroidSpec
    public void setHidden(final boolean hidden) {
        final Activity activity = getReactApplicationContext().getCurrentActivity();
        if (activity == null) {
            FLog.w(ReactConstants.TAG, "StatusBarModule: Ignored status bar change, current activity is null.");
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.statusbar.StatusBarModule$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StatusBarModule.setHidden$lambda$2(activity, hidden);
                }
            });
        }
    }

    static final void setHidden$lambda$2(Activity $activity, boolean $hidden) {
        if ($activity.isFinishing() || $activity.isDestroyed()) {
            return;
        }
        Window window = $activity.getWindow();
        if (window != null) {
            WindowUtilKt.setStatusBarVisibility(window, $hidden);
        }
        Iterable extraWindows2 = extraWindows;
        Intrinsics.checkNotNullExpressionValue(extraWindows2, "extraWindows");
        Iterable $this$forEach$iv = extraWindows2;
        for (Object element$iv : $this$forEach$iv) {
            Window it = (Window) element$iv;
            Intrinsics.checkNotNull(it);
            WindowUtilKt.setStatusBarVisibility(it, $hidden);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeStatusBarManagerAndroidSpec
    public void setStyle(final String style) {
        final Activity activity = getReactApplicationContext().getCurrentActivity();
        if (activity == null) {
            FLog.w(ReactConstants.TAG, "StatusBarModule: Ignored status bar change, current activity is null.");
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.statusbar.StatusBarModule$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    StatusBarModule.setStyle$lambda$4(activity, style);
                }
            });
        }
    }

    static final void setStyle$lambda$4(Activity $activity, String $style) {
        if ($activity.isFinishing() || $activity.isDestroyed()) {
            return;
        }
        Window window = $activity.getWindow();
        if (window != null) {
            WindowUtilKt.setStatusBarStyle(window, $style);
        }
        Iterable extraWindows2 = extraWindows;
        Intrinsics.checkNotNullExpressionValue(extraWindows2, "extraWindows");
        Iterable $this$forEach$iv = extraWindows2;
        for (Object element$iv : $this$forEach$iv) {
            Window it = (Window) element$iv;
            Intrinsics.checkNotNull(it);
            WindowUtilKt.setStatusBarStyle(it, $style);
        }
    }
}
