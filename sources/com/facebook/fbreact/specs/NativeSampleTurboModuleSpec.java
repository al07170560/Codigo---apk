package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ArrayBuffer;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CxxCallbackImpl;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.ViewProps;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class NativeSampleTurboModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "SampleTurboModule";

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract ArrayBuffer createNativeBuffer(double d);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableArray getArray(ReadableArray readableArray);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract ArrayBuffer getArrayBuffer(ArrayBuffer arrayBuffer);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean getBool(boolean z);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getNumber(double d);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getObject(ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getRootTag(double d);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getString(String str);

    protected abstract Map<String, Object> getTypedExportedConstants();

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getUnsafeObject(ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getValue(double d, String str, ReadableMap readableMap);

    @ReactMethod
    public abstract void getValueWithCallback(Callback callback);

    @ReactMethod
    public abstract void getValueWithPromise(boolean z, Promise promise);

    @ReactMethod
    public abstract void processAsyncBuffer(ArrayBuffer arrayBuffer, Promise promise);

    @ReactMethod
    public abstract void voidFunc();

    public NativeSampleTurboModuleSpec(ReactApplicationContext reactContext) {
        super(reactContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return NAME;
    }

    protected final void emitOnPress() {
        CxxCallbackImpl eventEmitterCallback = this.mEventEmitterCallback;
        if (eventEmitterCallback != null) {
            eventEmitterCallback.invoke("onPress");
        }
    }

    protected final void emitOnClick(String value) {
        CxxCallbackImpl eventEmitterCallback = this.mEventEmitterCallback;
        if (eventEmitterCallback != null) {
            eventEmitterCallback.invoke(ViewProps.ON_CLICK, value);
        }
    }

    protected final void emitOnChange(ReadableMap value) {
        CxxCallbackImpl eventEmitterCallback = this.mEventEmitterCallback;
        if (eventEmitterCallback != null) {
            eventEmitterCallback.invoke("onChange", value);
        }
    }

    protected final void emitOnSubmit(ReadableArray value) {
        CxxCallbackImpl eventEmitterCallback = this.mEventEmitterCallback;
        if (eventEmitterCallback != null) {
            eventEmitterCallback.invoke("onSubmit", value);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public final Map<String, Object> getConstants() {
        Map<String, Object> constants = getTypedExportedConstants();
        if (ReactBuildConfig.DEBUG || ReactBuildConfig.IS_INTERNAL_BUILD) {
            Set<String> obligatoryFlowConstants = new HashSet<>(Arrays.asList("const1", "const2", "const3"));
            Collection<?> optionalFlowConstants = new HashSet<>();
            Set<String> undeclaredConstants = new HashSet<>(constants.keySet());
            undeclaredConstants.removeAll(obligatoryFlowConstants);
            undeclaredConstants.removeAll(optionalFlowConstants);
            if (!undeclaredConstants.isEmpty()) {
                throw new IllegalStateException(String.format("Native Module Flow doesn't declare constants: %s", undeclaredConstants));
            }
            obligatoryFlowConstants.removeAll(constants.keySet());
            if (!obligatoryFlowConstants.isEmpty()) {
                throw new IllegalStateException(String.format("Native Module doesn't fill in constants: %s", obligatoryFlowConstants));
            }
        }
        return constants;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public double getEnum(double arg) {
        return 0.0d;
    }

    @ReactMethod
    public void voidFuncThrows() {
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getObjectThrows(ReadableMap arg) {
        return null;
    }

    @ReactMethod
    public void promiseThrows(Promise promise) {
    }

    @ReactMethod
    public void voidFuncAssert() {
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getObjectAssert(ReadableMap arg) {
        return null;
    }

    @ReactMethod
    public void promiseAssert(Promise promise) {
    }

    @ReactMethod
    public void getImageUrl(Promise promise) {
    }
}
