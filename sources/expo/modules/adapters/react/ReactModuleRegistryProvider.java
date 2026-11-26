package expo.modules.adapters.react;

import android.content.Context;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import expo.modules.core.ModuleRegistry;
import expo.modules.core.ModuleRegistryProvider;
import expo.modules.core.interfaces.InternalModule;
import expo.modules.core.interfaces.Package;
import expo.modules.core.interfaces.SingletonModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ReactModuleRegistryProvider extends ModuleRegistryProvider {
    private Collection<ViewManager> mReactViewManagers;
    private Collection<SingletonModule> mSingletonModules;

    public ReactModuleRegistryProvider(List<Package> initialPackages) {
        this(initialPackages, null);
    }

    public ReactModuleRegistryProvider(List<Package> initialPackages, List<SingletonModule> singletonModules) {
        super(initialPackages);
        this.mSingletonModules = singletonModules;
    }

    @Override // expo.modules.core.ModuleRegistryProvider
    public ModuleRegistry get(Context context) {
        Collection<InternalModule> internalModules = new ArrayList<>();
        ReactPackagesProvider reactPackagesProvider = new ReactPackagesProvider();
        for (Package pkg : getPackages()) {
            internalModules.addAll(pkg.createInternalModules(context));
            if (pkg instanceof ReactPackage) {
                reactPackagesProvider.addPackage((ReactPackage) pkg);
            }
        }
        internalModules.add(reactPackagesProvider);
        return new ModuleRegistry(internalModules, getSingletonModules(context));
    }

    private Collection<SingletonModule> getSingletonModules(Context context) {
        if (this.mSingletonModules != null) {
            return this.mSingletonModules;
        }
        Collection<SingletonModule> singletonModules = new ArrayList<>();
        for (Package pkg : getPackages()) {
            singletonModules.addAll(pkg.createSingletonModules(context));
        }
        return singletonModules;
    }

    public Collection<ViewManager> getReactViewManagers(ReactApplicationContext context) {
        if (this.mReactViewManagers != null) {
            return this.mReactViewManagers;
        }
        this.mReactViewManagers = new HashSet();
        for (Package pkg : getPackages()) {
            if (pkg instanceof ReactPackage) {
                this.mReactViewManagers.addAll(((ReactPackage) pkg).createViewManagers(context));
            }
        }
        return this.mReactViewManagers;
    }
}
