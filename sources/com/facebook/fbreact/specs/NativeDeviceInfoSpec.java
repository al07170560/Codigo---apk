package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class NativeDeviceInfoSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DeviceInfo";

    protected abstract Map<String, Object> getTypedExportedConstants();

    public NativeDeviceInfoSpec(ReactApplicationContext reactContext) {
        super(reactContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return "DeviceInfo";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public final Map<String, Object> getConstants() {
        Map<String, Object> constants = getTypedExportedConstants();
        if (ReactBuildConfig.DEBUG || ReactBuildConfig.IS_INTERNAL_BUILD) {
            Set<String> obligatoryFlowConstants = new HashSet<>(Arrays.asList("Dimensions"));
            Collection<?> optionalFlowConstants = new HashSet<>(Arrays.asList("isEdgeToEdge", "isIPhoneX_deprecated"));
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
}
