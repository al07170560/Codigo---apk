package com.facebook.react.modules.core;

import android.net.Uri;
import com.facebook.common.util.UriUtil;
import com.facebook.fbreact.specs.NativeDeviceEventManagerSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceEventManagerModule.kt */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "DeviceEventManager")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/modules/core/DeviceEventManagerModule;", "Lcom/facebook/fbreact/specs/NativeDeviceEventManagerSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "backBtnHandler", "Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;)V", "invokeDefaultBackPressRunnable", "Ljava/lang/Runnable;", "emitHardwareBackPressed", "", "emitNewIntentReceived", "uri", "Landroid/net/Uri;", "invokeDefaultBackPressHandler", "RCTDeviceEventEmitter", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DeviceEventManagerModule extends NativeDeviceEventManagerSpec {
    public static final String NAME = "DeviceEventManager";
    private final Runnable invokeDefaultBackPressRunnable;

    /* JADX INFO: compiled from: DeviceEventManagerModule.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "Lcom/facebook/react/bridge/JavaScriptModule;", "emit", "", "eventName", "", UriUtil.DATA_SCHEME, "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RCTDeviceEventEmitter extends JavaScriptModule {
        void emit(String eventName, Object data);
    }

    public DeviceEventManagerModule(ReactApplicationContext reactContext, final DefaultHardwareBackBtnHandler backBtnHandler) {
        super(reactContext);
        this.invokeDefaultBackPressRunnable = new Runnable() { // from class: com.facebook.react.modules.core.DeviceEventManagerModule$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DeviceEventManagerModule.invokeDefaultBackPressRunnable$lambda$0(backBtnHandler);
            }
        };
    }

    static final void invokeDefaultBackPressRunnable$lambda$0(DefaultHardwareBackBtnHandler $backBtnHandler) {
        UiThreadUtil.assertOnUiThread();
        if ($backBtnHandler != null) {
            $backBtnHandler.invokeDefaultOnBackPressed();
        }
    }

    public void emitHardwareBackPressed() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContextIfActiveOrWarn();
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$emitHardwareBackPressed_u24lambda_u241 = new ReadableMapBuilder(map$iv);
        $this$emitHardwareBackPressed_u24lambda_u241.put("timeStamp", System.nanoTime() / 1000000.0d);
        WritableMap map = map$iv;
        if (reactApplicationContext != null) {
            reactApplicationContext.emitDeviceEvent("hardwareBackPress", map);
        }
    }

    public void emitNewIntentReceived(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ReactApplicationContext reactApplicationContext = getReactApplicationContextIfActiveOrWarn();
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$emitNewIntentReceived_u24lambda_u242 = new ReadableMapBuilder(map$iv);
        $this$emitNewIntentReceived_u24lambda_u242.put("url", uri.toString());
        WritableMap map = map$iv;
        if (reactApplicationContext != null) {
            reactApplicationContext.emitDeviceEvent("url", map);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeDeviceEventManagerSpec
    public void invokeDefaultBackPressHandler() {
        getReactApplicationContext().runOnUiQueueThread(this.invokeDefaultBackPressRunnable);
    }
}
