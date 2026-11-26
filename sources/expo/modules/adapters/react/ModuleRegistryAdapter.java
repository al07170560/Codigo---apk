package expo.modules.adapters.react;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import expo.modules.core.ModuleRegistry;
import expo.modules.core.interfaces.Consumer;
import expo.modules.core.interfaces.InternalModule;
import expo.modules.core.interfaces.Package;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.CoreLoggerKt;
import expo.modules.kotlin.ExpoBridgeModule;
import expo.modules.kotlin.KotlinInteropModuleRegistry;
import expo.modules.kotlin.ModulesProvider;
import expo.modules.kotlin.views.ViewManagerWrapperDelegate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes8.dex */
public class ModuleRegistryAdapter implements ReactPackage {
    protected ReactModuleRegistryProvider mModuleRegistryProvider;
    protected ModulesProvider mModulesProvider;
    private NativeModulesProxy mModulesProxy;
    protected ReactAdapterPackage mReactAdapterPackage = new ReactAdapterPackage();
    private List<ViewManagerWrapperDelegate> mWrapperDelegates = null;
    private FabricComponentsRegistry mFabricComponentsRegistry = null;

    private void setModulesProxy(NativeModulesProxy newProxy) {
        this.mModulesProxy = newProxy;
        if (this.mModulesProxy != null) {
            this.mModulesProxy.getKotlinInteropModuleRegistry().setLegacyModulesProxy(this.mModulesProxy);
        }
    }

    public ModuleRegistryAdapter(List<Package> packageList) {
        this.mModuleRegistryProvider = new ReactModuleRegistryProvider(packageList, null);
    }

    public ModuleRegistryAdapter(ReactModuleRegistryProvider moduleRegistryProvider) {
        this.mModuleRegistryProvider = moduleRegistryProvider;
    }

    public ModuleRegistryAdapter(ReactModuleRegistryProvider moduleRegistryProvider, ModulesProvider modulesProvider) {
        this.mModuleRegistryProvider = moduleRegistryProvider;
        this.mModulesProvider = modulesProvider;
    }

    @Override // com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        NativeModulesProxy proxy = getOrCreateNativeModulesProxy(reactContext, null);
        ModuleRegistry moduleRegistry = proxy.getModuleRegistry();
        for (InternalModule internalModule : this.mReactAdapterPackage.createInternalModules(reactContext)) {
            moduleRegistry.registerInternalModule(internalModule);
        }
        List<NativeModule> nativeModules = getNativeModulesFromModuleRegistry(reactContext, moduleRegistry, null);
        if (this.mWrapperDelegates != null) {
            KotlinInteropModuleRegistry kotlinInteropModuleRegistry = proxy.getKotlinInteropModuleRegistry();
            kotlinInteropModuleRegistry.updateModuleHoldersInViewDelegates(this.mWrapperDelegates);
        }
        return nativeModules;
    }

    protected List<NativeModule> getNativeModulesFromModuleRegistry(ReactApplicationContext reactContext, ModuleRegistry moduleRegistry, Consumer<AppContext> appContextConsumer) {
        List<NativeModule> nativeModulesList = new ArrayList<>(2);
        NativeModulesProxy nativeModulesProxy = getOrCreateNativeModulesProxy(reactContext, moduleRegistry);
        if (appContextConsumer != null) {
            appContextConsumer.apply(nativeModulesProxy.getKotlinInteropModuleRegistry().getAppContext());
        }
        nativeModulesList.add(nativeModulesProxy);
        nativeModulesList.add(new ModuleRegistryReadyNotifier(moduleRegistry));
        ReactPackagesProvider reactPackagesProvider = (ReactPackagesProvider) moduleRegistry.getModule(ReactPackagesProvider.class);
        for (ReactPackage reactPackage : reactPackagesProvider.getReactPackages()) {
            nativeModulesList.addAll(reactPackage.createNativeModules(reactContext));
        }
        nativeModulesList.add(new ExpoBridgeModule(reactContext, new WeakReference(nativeModulesProxy)));
        return nativeModulesList;
    }

    @Override // com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactContext) {
        List<ViewManager> viewManagerList = new ArrayList<>(this.mModuleRegistryProvider.getReactViewManagers(reactContext));
        NativeModulesProxy modulesProxy = (NativeModulesProxy) Objects.requireNonNull(getOrCreateNativeModulesProxy(reactContext, null));
        KotlinInteropModuleRegistry kotlinInteropModuleRegistry = modulesProxy.getKotlinInteropModuleRegistry();
        List<ViewManagerWrapperDelegate> kViewManagerDelegates = kotlinInteropModuleRegistry.exportViewManagerDelegates();
        this.mWrapperDelegates = kViewManagerDelegates;
        List<? extends ViewManager<?, ?>> viewManagers = (List) kViewManagerDelegates.stream().map(new Function() { // from class: expo.modules.adapters.react.ModuleRegistryAdapter$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ViewManagerWrapperDelegate) obj).toRNViewManager();
            }
        }).collect(Collectors.toList());
        viewManagerList.addAll(viewManagers);
        this.mFabricComponentsRegistry = new FabricComponentsRegistry(kViewManagerDelegates);
        return viewManagerList;
    }

    private synchronized NativeModulesProxy getOrCreateNativeModulesProxy(ReactApplicationContext reactContext, ModuleRegistry moduleRegistry) {
        if (this.mModulesProxy != null && this.mModulesProxy.getReactContext() != reactContext) {
            setModulesProxy(null);
        }
        if (this.mModulesProxy == null) {
            ModuleRegistry registry = moduleRegistry != null ? moduleRegistry : this.mModuleRegistryProvider.get(reactContext);
            if (this.mModulesProvider != null) {
                setModulesProxy(new NativeModulesProxy(reactContext, registry, this.mModulesProvider));
            } else {
                setModulesProxy(new NativeModulesProxy(reactContext, registry));
            }
        }
        if (moduleRegistry != null && moduleRegistry != this.mModulesProxy.getModuleRegistry()) {
            CoreLoggerKt.getLogger().error("❌ NativeModuleProxy was configured with a different instance of the modules registry.", null);
        }
        return this.mModulesProxy;
    }
}
