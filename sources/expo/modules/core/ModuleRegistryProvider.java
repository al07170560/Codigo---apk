package expo.modules.core;

import android.content.Context;
import expo.modules.core.interfaces.InternalModule;
import expo.modules.core.interfaces.Package;
import expo.modules.core.interfaces.SingletonModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ModuleRegistryProvider {
    private List<Package> mPackages;

    public ModuleRegistryProvider(List<Package> initialPackages) {
        this.mPackages = initialPackages;
    }

    protected List<Package> getPackages() {
        return this.mPackages;
    }

    public ModuleRegistry get(Context context) {
        return new ModuleRegistry(createInternalModules(context), createSingletonModules(context));
    }

    public Collection<InternalModule> createInternalModules(Context context) {
        Collection<InternalModule> internalModules = new ArrayList<>();
        for (Package pkg : getPackages()) {
            internalModules.addAll(pkg.createInternalModules(context));
        }
        return internalModules;
    }

    public Collection<SingletonModule> createSingletonModules(Context context) {
        Collection<SingletonModule> singletonModules = new ArrayList<>();
        for (Package pkg : getPackages()) {
            singletonModules.addAll(pkg.createSingletonModules(context));
        }
        return singletonModules;
    }
}
