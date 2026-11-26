package expo.modules.adapters.react;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.core.ModuleRegistry;
import expo.modules.kotlin.CoreLoggerKt;
import expo.modules.kotlin.ExpoModulesHelper;
import expo.modules.kotlin.KPromiseWrapper;
import expo.modules.kotlin.KotlinInteropModuleRegistry;
import expo.modules.kotlin.ModulesProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class NativeModulesProxy extends ReactContextBaseJavaModule {
    private static final String EXPORTED_METHODS_KEY = "exportedMethods";
    private static final String MODULES_CONSTANTS_KEY = "modulesConstants";
    private static final String NAME = "NativeUnimoduleProxy";
    private static final String UNDEFINED_METHOD_ERROR = "E_UNDEFINED_METHOD";
    private static final String VIEW_MANAGERS_METADATA_KEY = "viewManagersMetadata";
    private Map<String, Object> cachedConstants;
    private KotlinInteropModuleRegistry mKotlinInteropModuleRegistry;
    private ModuleRegistry mModuleRegistry;

    public NativeModulesProxy(ReactApplicationContext context, ModuleRegistry moduleRegistry) {
        super(context);
        this.mModuleRegistry = moduleRegistry;
        this.mKotlinInteropModuleRegistry = new KotlinInteropModuleRegistry((ModulesProvider) Objects.requireNonNull(ExpoModulesHelper.INSTANCE.getModulesProvider()), moduleRegistry, new WeakReference(context));
    }

    public NativeModulesProxy(ReactApplicationContext context, ModuleRegistry moduleRegistry, ModulesProvider modulesProvider) {
        super(context);
        this.mModuleRegistry = moduleRegistry;
        this.mKotlinInteropModuleRegistry = new KotlinInteropModuleRegistry((ModulesProvider) Objects.requireNonNull(modulesProvider), moduleRegistry, new WeakReference(context));
    }

    public KotlinInteropModuleRegistry getKotlinInteropModuleRegistry() {
        return this.mKotlinInteropModuleRegistry;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        if (this.cachedConstants != null) {
            return this.cachedConstants;
        }
        this.mModuleRegistry.ensureIsInitialized();
        KotlinInteropModuleRegistry kotlinModuleRegistry = getKotlinInteropModuleRegistry();
        kotlinModuleRegistry.installJSIInterop();
        kotlinModuleRegistry.emitOnCreate();
        Map<String, Object> constants = new HashMap<>(3);
        constants.put(MODULES_CONSTANTS_KEY, new HashMap());
        constants.put(EXPORTED_METHODS_KEY, new HashMap());
        constants.put(VIEW_MANAGERS_METADATA_KEY, this.mKotlinInteropModuleRegistry.viewManagersMetadata());
        CoreLoggerKt.getLogger().info("✅ Constants were exported");
        this.cachedConstants = constants;
        return constants;
    }

    @ReactMethod
    public void callMethod(String moduleName, String methodName, ReadableArray arguments, Promise promise) {
        if (this.mKotlinInteropModuleRegistry.hasModule(moduleName)) {
            this.mKotlinInteropModuleRegistry.callMethod(moduleName, methodName, arguments, new KPromiseWrapper(promise));
        } else {
            promise.reject(UNDEFINED_METHOD_ERROR, "Method " + methodName + " of Java module " + moduleName + " is undefined.");
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        this.mModuleRegistry.onDestroy();
        this.mKotlinInteropModuleRegistry.onDestroy();
    }

    ModuleRegistry getModuleRegistry() {
        return this.mModuleRegistry;
    }

    ReactApplicationContext getReactContext() {
        return getReactApplicationContext();
    }
}
