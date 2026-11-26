package com.facebook.react.views.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.facebook.react.util.AndroidVersion;
import com.facebook.react.views.common.UiModeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0006\u0010\n\u001a\u00020\f\u001a\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0014\u0010\u0010\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0007H\u0000\u001a\u0016\u0010\u0015\u001a\u00020\f*\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000\u001a\f\u0010\u0018\u001a\u00020\f*\u00020\u0011H\u0002\u001a\f\u0010\u0019\u001a\u00020\f*\u00020\u0011H\u0002\u001a\f\u0010\u001a\u001a\u00020\f*\u00020\u0011H\u0000\u001a\f\u0010\u001b\u001a\u00020\f*\u00020\u0011H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"LightNavigationBarColor", "", "getLightNavigationBarColor", "()I", "DarkNavigationBarColor", "getDarkNavigationBarColor", "value", "", "isEdgeToEdgeFeatureFlagOn", "()Z", "setEdgeToEdgeFeatureFlagOn", "(Z)V", "", "updateEdgeToEdgeFeatureFlag", "activity", "Landroid/app/Activity;", "setStatusBarTranslucency", "Landroid/view/Window;", "isTranslucent", "setStatusBarVisibility", "isHidden", "setStatusBarStyle", "style", "", "statusBarHide", "statusBarShow", "enableEdgeToEdge", "disableEdgeToEdge", "ReactAndroid"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class WindowUtilKt {
    private static boolean isEdgeToEdgeFeatureFlagOn;
    private static final int LightNavigationBarColor = Color.argb(230, 255, 255, 255);
    private static final int DarkNavigationBarColor = Color.argb(128, 27, 27, 27);

    public static final int getLightNavigationBarColor() {
        return LightNavigationBarColor;
    }

    public static final int getDarkNavigationBarColor() {
        return DarkNavigationBarColor;
    }

    public static final boolean isEdgeToEdgeFeatureFlagOn() {
        return isEdgeToEdgeFeatureFlagOn;
    }

    public static final void setEdgeToEdgeFeatureFlagOn(boolean z) {
        isEdgeToEdgeFeatureFlagOn = z;
    }

    public static final void setEdgeToEdgeFeatureFlagOn() {
        isEdgeToEdgeFeatureFlagOn = true;
    }

    public static final void updateEdgeToEdgeFeatureFlag(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (AndroidVersion.isAtLeastTargetSdk35$ReactAndroid(activity)) {
            if (Build.VERSION.SDK_INT >= 36) {
                isEdgeToEdgeFeatureFlagOn = true;
            } else {
                int[] attributes = {16844442};
                TypedArray typedArray = activity.getTheme().obtainStyledAttributes(attributes);
                Intrinsics.checkNotNullExpressionValue(typedArray, "obtainStyledAttributes(...)");
                try {
                    boolean z = true ^ typedArray.getBoolean(0, false);
                    typedArray.recycle();
                    isEdgeToEdgeFeatureFlagOn = z;
                } catch (Throwable th) {
                    typedArray.recycle();
                    throw th;
                }
            }
        }
        if (isEdgeToEdgeFeatureFlagOn) {
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            enableEdgeToEdge(window);
        }
    }

    public static final void setStatusBarTranslucency(Window $this$setStatusBarTranslucency, boolean isTranslucent) {
        Intrinsics.checkNotNullParameter($this$setStatusBarTranslucency, "<this>");
        if (isTranslucent) {
            $this$setStatusBarTranslucency.getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.facebook.react.views.view.WindowUtilKt$$ExternalSyntheticLambda0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return WindowUtilKt.setStatusBarTranslucency$lambda$0(view, windowInsets);
                }
            });
        } else {
            $this$setStatusBarTranslucency.getDecorView().setOnApplyWindowInsetsListener(null);
        }
        ViewCompat.requestApplyInsets($this$setStatusBarTranslucency.getDecorView());
    }

    static final WindowInsets setStatusBarTranslucency$lambda$0(View v, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        WindowInsets defaultInsets = v.onApplyWindowInsets(insets);
        return defaultInsets.replaceSystemWindowInsets(defaultInsets.getSystemWindowInsetLeft(), 0, defaultInsets.getSystemWindowInsetRight(), defaultInsets.getSystemWindowInsetBottom());
    }

    public static final void setStatusBarVisibility(Window $this$setStatusBarVisibility, boolean isHidden) {
        Intrinsics.checkNotNullParameter($this$setStatusBarVisibility, "<this>");
        if (isHidden) {
            statusBarHide($this$setStatusBarVisibility);
        } else {
            statusBarShow($this$setStatusBarVisibility);
        }
    }

    public static final void setStatusBarStyle(Window $this$setStatusBarStyle, String style) {
        int systemUiVisibilityFlags;
        Intrinsics.checkNotNullParameter($this$setStatusBarStyle, "<this>");
        if (Build.VERSION.SDK_INT > 30) {
            if (Intrinsics.areEqual("dark-content", style)) {
                WindowInsetsController insetsController = $this$setStatusBarStyle.getInsetsController();
                if (insetsController != null) {
                    insetsController.setSystemBarsAppearance(8, 8);
                    return;
                }
                return;
            }
            WindowInsetsController insetsController2 = $this$setStatusBarStyle.getInsetsController();
            if (insetsController2 != null) {
                insetsController2.setSystemBarsAppearance(0, 8);
                return;
            }
            return;
        }
        int systemUiVisibilityFlags2 = $this$setStatusBarStyle.getDecorView().getSystemUiVisibility();
        if (Intrinsics.areEqual("dark-content", style)) {
            systemUiVisibilityFlags = systemUiVisibilityFlags2 | 8192;
        } else {
            systemUiVisibilityFlags = systemUiVisibilityFlags2 & (-8193);
        }
        $this$setStatusBarStyle.getDecorView().setSystemUiVisibility(systemUiVisibilityFlags);
    }

    private static final void statusBarHide(Window $this$statusBarHide) {
        if ($this$statusBarHide.getDecorView().isAttachedToWindow()) {
            if (isEdgeToEdgeFeatureFlagOn) {
                WindowInsetsControllerCompat $this$statusBarHide_u24lambda_u241 = new WindowInsetsControllerCompat($this$statusBarHide, $this$statusBarHide.getDecorView());
                $this$statusBarHide_u24lambda_u241.setSystemBarsBehavior(2);
                $this$statusBarHide_u24lambda_u241.hide(WindowInsetsCompat.Type.statusBars());
            } else {
                if (Build.VERSION.SDK_INT >= 30) {
                    $this$statusBarHide.getAttributes().layoutInDisplayCutoutMode = 1;
                    $this$statusBarHide.setDecorFitsSystemWindows(false);
                }
                $this$statusBarHide.addFlags(1024);
                $this$statusBarHide.clearFlags(2048);
            }
        }
    }

    private static final void statusBarShow(Window $this$statusBarShow) {
        if ($this$statusBarShow.getDecorView().isAttachedToWindow()) {
            if (isEdgeToEdgeFeatureFlagOn) {
                WindowInsetsControllerCompat $this$statusBarShow_u24lambda_u242 = new WindowInsetsControllerCompat($this$statusBarShow, $this$statusBarShow.getDecorView());
                $this$statusBarShow_u24lambda_u242.setSystemBarsBehavior(2);
                $this$statusBarShow_u24lambda_u242.show(WindowInsetsCompat.Type.statusBars());
            } else {
                if (Build.VERSION.SDK_INT >= 30) {
                    $this$statusBarShow.getAttributes().layoutInDisplayCutoutMode = 0;
                    $this$statusBarShow.setDecorFitsSystemWindows(true);
                }
                $this$statusBarShow.addFlags(2048);
                $this$statusBarShow.clearFlags(1024);
            }
        }
    }

    public static final void enableEdgeToEdge(Window $this$enableEdgeToEdge) {
        Intrinsics.checkNotNullParameter($this$enableEdgeToEdge, "<this>");
        boolean isAppearanceLightNavigationBars = false;
        WindowCompat.setDecorFitsSystemWindows($this$enableEdgeToEdge, false);
        WindowInsetsControllerCompat insetsController = new WindowInsetsControllerCompat($this$enableEdgeToEdge, $this$enableEdgeToEdge.getDecorView());
        Context context = $this$enableEdgeToEdge.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean isDarkMode = UiModeUtils.isDarkMode(context);
        $this$enableEdgeToEdge.setStatusBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            $this$enableEdgeToEdge.setNavigationBarColor(0);
            int[] attributes = {R.attr.enforceNavigationBarContrast};
            TypedArray typedArray = $this$enableEdgeToEdge.getContext().getTheme().obtainStyledAttributes(attributes);
            Intrinsics.checkNotNullExpressionValue(typedArray, "obtainStyledAttributes(...)");
            try {
                boolean enforceNavigationBarContrast = typedArray.getBoolean(0, true);
                typedArray.recycle();
                $this$enableEdgeToEdge.setStatusBarContrastEnforced(false);
                $this$enableEdgeToEdge.setNavigationBarContrastEnforced(enforceNavigationBarContrast);
                if (enforceNavigationBarContrast) {
                    insetsController.setAppearanceLightNavigationBars(!isDarkMode);
                }
            } catch (Throwable th) {
                typedArray.recycle();
                throw th;
            }
        } else {
            if (Build.VERSION.SDK_INT >= 26 && !isDarkMode) {
                isAppearanceLightNavigationBars = true;
            }
            $this$enableEdgeToEdge.setNavigationBarColor(isAppearanceLightNavigationBars ? LightNavigationBarColor : DarkNavigationBarColor);
            insetsController.setAppearanceLightNavigationBars(isAppearanceLightNavigationBars);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            $this$enableEdgeToEdge.getAttributes().layoutInDisplayCutoutMode = Build.VERSION.SDK_INT >= 30 ? 3 : 1;
        }
    }

    public static final void disableEdgeToEdge(Window $this$disableEdgeToEdge) {
        Intrinsics.checkNotNullParameter($this$disableEdgeToEdge, "<this>");
        WindowCompat.setDecorFitsSystemWindows($this$disableEdgeToEdge, true);
    }
}
