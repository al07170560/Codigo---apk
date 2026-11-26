package expo.modules.core;

import expo.modules.core.interfaces.InternalModule;
import expo.modules.core.interfaces.RegistryLifecycleListener;
import expo.modules.core.interfaces.SingletonModule;
import expo.modules.kotlin.AppContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ModuleRegistry {
    private final Map<Class, InternalModule> mInternalModulesMap = new HashMap();
    private final Map<String, SingletonModule> mSingletonModulesMap = new HashMap();
    private final List<WeakReference<RegistryLifecycleListener>> mExtraRegistryLifecycleListeners = new ArrayList();
    private volatile boolean mIsInitialized = false;
    private WeakReference<AppContext> mAppContextHolder = new WeakReference<>(null);

    public void setAppContext(AppContext appContext) {
        this.mAppContextHolder = new WeakReference<>(appContext);
    }

    public AppContext getAppContext() {
        return this.mAppContextHolder.get();
    }

    public ModuleRegistry(Collection<InternalModule> internalModules, Collection<SingletonModule> singletonModules) {
        for (InternalModule internalModule : internalModules) {
            registerInternalModule(internalModule);
        }
        for (SingletonModule singleton : singletonModules) {
            registerSingletonModule(singleton);
        }
    }

    public <T> T getModule(Class<T> cls) {
        return (T) this.mInternalModulesMap.get(cls);
    }

    public <T> T getSingletonModule(String str, Class<T> cls) {
        return (T) this.mSingletonModulesMap.get(str);
    }

    public void registerInternalModule(InternalModule module) {
        for (Class exportedInterface : module.getExportedInterfaces()) {
            this.mInternalModulesMap.put(exportedInterface, module);
        }
    }

    public InternalModule unregisterInternalModule(Class exportedInterface) {
        return this.mInternalModulesMap.remove(exportedInterface);
    }

    public void registerSingletonModule(SingletonModule singleton) {
        String singletonName = singleton.getName();
        this.mSingletonModulesMap.put(singletonName, singleton);
    }

    public void registerExtraListener(RegistryLifecycleListener outerListener) {
        this.mExtraRegistryLifecycleListeners.add(new WeakReference<>(outerListener));
    }

    public synchronized void ensureIsInitialized() {
        if (!this.mIsInitialized) {
            initialize();
            this.mIsInitialized = true;
        }
    }

    public void initialize() {
        List<RegistryLifecycleListener> lifecycleListeners = new ArrayList<>(this.mInternalModulesMap.values());
        for (WeakReference<RegistryLifecycleListener> ref : this.mExtraRegistryLifecycleListeners) {
            RegistryLifecycleListener listener = ref.get();
            if (listener != null) {
                lifecycleListeners.add(listener);
            }
        }
        for (RegistryLifecycleListener lifecycleListener : lifecycleListeners) {
            lifecycleListener.onCreate(this);
        }
    }

    public void onDestroy() {
        List<RegistryLifecycleListener> lifecycleListeners = new ArrayList<>(this.mInternalModulesMap.values());
        for (WeakReference<RegistryLifecycleListener> ref : this.mExtraRegistryLifecycleListeners) {
            RegistryLifecycleListener listener = ref.get();
            if (listener != null) {
                lifecycleListeners.add(listener);
            }
        }
        for (RegistryLifecycleListener lifecycleListener : lifecycleListeners) {
            lifecycleListener.onDestroy();
        }
    }
}
