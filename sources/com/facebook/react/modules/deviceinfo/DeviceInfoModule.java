package com.facebook.react.modules.deviceinfo;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.window.layout.WindowMetricsCalculator;
import com.facebook.fbreact.specs.NativeDeviceInfoSpec;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceInfoModule.kt */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "DeviceInfo")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\rJ\r\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\u0006\u0010\u001b\u001a\u00020\u0018J\b\u0010\u001c\u001a\u00020\u0018H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/facebook/react/modules/deviceinfo/DeviceInfoModule;", "Lcom/facebook/fbreact/specs/NativeDeviceInfoSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "fontScale", "", "previousDisplayMetrics", "Lcom/facebook/react/bridge/ReadableMap;", "getWindowDisplayMetrics", "Landroid/util/DisplayMetrics;", "getWindowDisplayMetrics$ReactAndroid", "getDisplayMetricsWritableMap", "Lcom/facebook/react/bridge/WritableMap;", "getDisplayMetricsWritableMap$ReactAndroid", "getPhysicalPixelsWritableMap", "displayMetrics", "getTypedExportedConstants", "", "", "", "onHostResume", "", "onHostPause", "onHostDestroy", "emitUpdateDimensionsEvent", "invalidate", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DeviceInfoModule extends NativeDeviceInfoSpec implements LifecycleEventListener {
    public static final String NAME = "DeviceInfo";
    private float fontScale;
    private ReadableMap previousDisplayMetrics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfoModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.fontScale = reactContext.getResources().getConfiguration().fontScale;
        DisplayMetricsHolder.initDisplayMetricsIfNotInitialized(reactContext);
        reactContext.addLifecycleEventListener(this);
    }

    public final DisplayMetrics getWindowDisplayMetrics$ReactAndroid() {
        DisplayMetrics windowDisplayMetrics = new DisplayMetrics();
        windowDisplayMetrics.setTo(getReactApplicationContext().getResources().getDisplayMetrics());
        Activity activity = getReactApplicationContext().getCurrentActivity();
        if (activity == null) {
            return windowDisplayMetrics;
        }
        try {
            Rect bounds = WindowMetricsCalculator.INSTANCE.getOrCreate().computeCurrentWindowMetrics(activity).getBounds();
            if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                windowDisplayMetrics.widthPixels = bounds.width();
                windowDisplayMetrics.heightPixels = bounds.height();
            } else {
                WindowInsetsCompat it = ViewCompat.getRootWindowInsets(activity.getWindow().getDecorView());
                if (it != null) {
                    Insets insets = it.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
                    Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
                    windowDisplayMetrics.widthPixels = bounds.width() - (insets.left + insets.right);
                    windowDisplayMetrics.heightPixels = bounds.height() - (insets.top + insets.bottom);
                }
            }
            return windowDisplayMetrics;
        } catch (NoSuchMethodError error) {
            ReactSoftExceptionLogger.logSoftException("DeviceInfo", new ReactNoCrashSoftException("WindowMetrics API is unavailable; falling back to resource display metrics.", error));
            return windowDisplayMetrics;
        }
    }

    public final WritableMap getDisplayMetricsWritableMap$ReactAndroid() {
        WritableNativeMap $this$getDisplayMetricsWritableMap_u24lambda_u241 = new WritableNativeMap();
        $this$getDisplayMetricsWritableMap_u24lambda_u241.putMap("windowPhysicalPixels", getPhysicalPixelsWritableMap(getWindowDisplayMetrics$ReactAndroid()));
        $this$getDisplayMetricsWritableMap_u24lambda_u241.putMap("screenPhysicalPixels", getPhysicalPixelsWritableMap(DisplayMetricsHolder.getScreenDisplayMetrics()));
        return $this$getDisplayMetricsWritableMap_u24lambda_u241;
    }

    private final WritableMap getPhysicalPixelsWritableMap(DisplayMetrics displayMetrics) {
        WritableNativeMap $this$getPhysicalPixelsWritableMap_u24lambda_u242 = new WritableNativeMap();
        $this$getPhysicalPixelsWritableMap_u24lambda_u242.putInt(ViewProps.WIDTH, displayMetrics.widthPixels);
        $this$getPhysicalPixelsWritableMap_u24lambda_u242.putInt(ViewProps.HEIGHT, displayMetrics.heightPixels);
        $this$getPhysicalPixelsWritableMap_u24lambda_u242.putDouble("scale", displayMetrics.density);
        $this$getPhysicalPixelsWritableMap_u24lambda_u242.putDouble("fontScale", this.fontScale);
        $this$getPhysicalPixelsWritableMap_u24lambda_u242.putDouble("densityDpi", displayMetrics.densityDpi);
        return $this$getPhysicalPixelsWritableMap_u24lambda_u242;
    }

    @Override // com.facebook.fbreact.specs.NativeDeviceInfoSpec
    public Map<String, Object> getTypedExportedConstants() {
        WritableMap displayMetrics = getDisplayMetricsWritableMap$ReactAndroid();
        this.previousDisplayMetrics = displayMetrics.copy();
        return MapsKt.mapOf(TuplesKt.to("Dimensions", displayMetrics.toHashMap()), TuplesKt.to("isEdgeToEdge", Boolean.valueOf(WindowUtilKt.isEdgeToEdgeFeatureFlagOn())));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        Configuration configuration;
        Resources resources = getReactApplicationContext().getResources();
        Float newFontScale = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : Float.valueOf(configuration.fontScale);
        if (newFontScale != null && !Intrinsics.areEqual(newFontScale, this.fontScale)) {
            this.fontScale = newFontScale.floatValue();
            emitUpdateDimensionsEvent();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    public final void emitUpdateDimensionsEvent() {
        ReactApplicationContext context = getReactApplicationContext();
        if (context.hasActiveReactInstance()) {
            WritableMap displayMetrics = getDisplayMetricsWritableMap$ReactAndroid();
            if (this.previousDisplayMetrics == null) {
                this.previousDisplayMetrics = displayMetrics.copy();
                return;
            } else {
                if (!Intrinsics.areEqual(displayMetrics, this.previousDisplayMetrics)) {
                    this.previousDisplayMetrics = displayMetrics.copy();
                    context.emitDeviceEvent("didUpdateDimensions", displayMetrics);
                    return;
                }
                return;
            }
        }
        ReactSoftExceptionLogger.logSoftException("DeviceInfo", new ReactNoCrashSoftException("No active CatalystInstance, cannot emitUpdateDimensionsEvent"));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        getReactApplicationContext().removeLifecycleEventListener(this);
    }
}
