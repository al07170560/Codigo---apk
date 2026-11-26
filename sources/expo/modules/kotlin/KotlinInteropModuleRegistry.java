package expo.modules.kotlin;

import androidx.tracing.Trace;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.modules.ModuleDefinitionBuilderKt;
import expo.modules.kotlin.views.ViewManagerDefinition;
import expo.modules.kotlin.views.ViewManagerWrapperDelegate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KotlinInteropModuleRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 J\u001e\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010#0#J\u0014\u0010$\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020!0 J\u0006\u0010&\u001a\u00020\u0018J\u0006\u0010'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018J\u000e\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006,"}, d2 = {"Lexpo/modules/kotlin/KotlinInteropModuleRegistry;", "", "modulesProvider", "Lexpo/modules/kotlin/ModulesProvider;", "legacyModuleRegistry", "Lexpo/modules/core/ModuleRegistry;", "reactContext", "Ljava/lang/ref/WeakReference;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lexpo/modules/kotlin/ModulesProvider;Lexpo/modules/core/ModuleRegistry;Ljava/lang/ref/WeakReference;)V", "appContext", "Lexpo/modules/kotlin/AppContext;", "getAppContext", "()Lexpo/modules/kotlin/AppContext;", "registry", "Lexpo/modules/kotlin/ModuleRegistry;", "getRegistry", "()Lexpo/modules/kotlin/ModuleRegistry;", "hasModule", "", "name", "", "callMethod", "", "moduleName", "method", "arguments", "Lcom/facebook/react/bridge/ReadableArray;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lexpo/modules/kotlin/Promise;", "exportViewManagerDelegates", "", "Lexpo/modules/kotlin/views/ViewManagerWrapperDelegate;", "viewManagersMetadata", "", "updateModuleHoldersInViewDelegates", "viewDelegates", "onDestroy", "installJSIInterop", "emitOnCreate", "setLegacyModulesProxy", "proxyModule", "Lexpo/modules/adapters/react/NativeModulesProxy;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KotlinInteropModuleRegistry {
    private final AppContext appContext;

    public KotlinInteropModuleRegistry(ModulesProvider modulesProvider, expo.modules.core.ModuleRegistry legacyModuleRegistry, WeakReference<ReactApplicationContext> reactContext) {
        Intrinsics.checkNotNullParameter(modulesProvider, "modulesProvider");
        Intrinsics.checkNotNullParameter(legacyModuleRegistry, "legacyModuleRegistry");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.appContext = new AppContext(modulesProvider, legacyModuleRegistry, reactContext);
    }

    public final AppContext getAppContext() {
        return this.appContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModuleRegistry getRegistry() {
        return this.appContext.getRegistry();
    }

    public final boolean hasModule(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getRegistry().hasModule(name);
    }

    public final void callMethod(String moduleName, String method, ReadableArray arguments, Promise promise) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            ModuleHolder<?> moduleHolder = getRegistry().getModuleHolder(moduleName);
            if (moduleHolder == null) {
                throw new IllegalArgumentException(("Trying to call '" + method + "' on the non-existing module '" + moduleName + "'").toString());
            }
            Object[] array = arguments.toArrayList().toArray();
            Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
            moduleHolder.call(method, array, promise);
        } catch (CodedException e) {
            promise.reject(e);
        } catch (Throwable e2) {
            promise.reject(new UnexpectedException(e2));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final List<ViewManagerWrapperDelegate> exportViewManagerDelegates() {
        String blockName$iv = "KotlinInteropModuleRegistry.exportViewManagerDelegates";
        int $i$f$trace = 0;
        String tag$iv$iv = "ExpoModulesCore";
        String label$iv$iv$iv = "[ExpoModulesCore] KotlinInteropModuleRegistry.exportViewManagerDelegates";
        Trace.beginSection(label$iv$iv$iv);
        int i = 0;
        try {
            Iterable $this$flatMap$iv = getRegistry();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$flatMap$iv) {
                ModuleHolder<?> moduleHolder = (ModuleHolder) element$iv$iv;
                Map<String, ViewManagerDefinition> viewManagerDefinitions = moduleHolder.getDefinition().getViewManagerDefinitions();
                int i2 = i;
                String blockName$iv2 = blockName$iv;
                try {
                    Collection destination$iv$iv2 = new ArrayList(viewManagerDefinitions.size());
                    Map<String, ViewManagerDefinition> map = viewManagerDefinitions;
                    for (Map.Entry<String, ViewManagerDefinition> entry : map.entrySet()) {
                        String name = entry.getKey();
                        ViewManagerDefinition definition = entry.getValue();
                        Map<String, ViewManagerDefinition> map2 = map;
                        int $i$f$trace2 = $i$f$trace;
                        String tag$iv$iv2 = tag$iv$iv;
                        try {
                            destination$iv$iv2.add(new ViewManagerWrapperDelegate(moduleHolder, definition, Intrinsics.areEqual(name, ModuleDefinitionBuilderKt.DEFAULT_MODULE_VIEW) ? moduleHolder.getName() : null));
                            map = map2;
                            $i$f$trace = $i$f$trace2;
                            tag$iv$iv = tag$iv$iv2;
                        } catch (Throwable th) {
                            th = th;
                            Trace.endSection();
                            throw th;
                        }
                    }
                    Iterable list$iv$iv = (List) destination$iv$iv2;
                    CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                    i = i2;
                    blockName$iv = blockName$iv2;
                    $i$f$trace = $i$f$trace;
                    tag$iv$iv = tag$iv$iv;
                } catch (Throwable th2) {
                    th = th2;
                    Trace.endSection();
                    throw th;
                }
            }
            ArrayList arrayList = (List) destination$iv$iv;
            Trace.endSection();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Map<String, Map<String, Object>> viewManagersMetadata() throws Throwable {
        String viewName;
        String blockName$iv = "KotlinInteropModuleRegistry.viewManagersMetadata";
        int $i$f$trace = 0;
        String tag$iv$iv = "ExpoModulesCore";
        String label$iv$iv$iv = "[ExpoModulesCore] KotlinInteropModuleRegistry.viewManagersMetadata";
        Trace.beginSection(label$iv$iv$iv);
        int i = 0;
        try {
            Iterable $this$flatMap$iv = getRegistry();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$flatMap$iv) {
                ModuleHolder<?> moduleHolder = (ModuleHolder) element$iv$iv;
                Map<String, ViewManagerDefinition> viewManagerDefinitions = moduleHolder.getDefinition().getViewManagerDefinitions();
                int i2 = i;
                String blockName$iv2 = blockName$iv;
                try {
                    Collection destination$iv$iv2 = new ArrayList(viewManagerDefinitions.size());
                    Map<String, ViewManagerDefinition> map = viewManagerDefinitions;
                    for (Map.Entry<String, ViewManagerDefinition> entry : map.entrySet()) {
                        String name = entry.getKey();
                        ViewManagerDefinition definition = entry.getValue();
                        Map<String, ViewManagerDefinition> map2 = map;
                        int $i$f$trace2 = $i$f$trace;
                        try {
                            if (Intrinsics.areEqual(name, ModuleDefinitionBuilderKt.DEFAULT_MODULE_VIEW)) {
                                try {
                                    viewName = moduleHolder.getName();
                                } catch (Throwable th) {
                                    th = th;
                                    Trace.endSection();
                                    throw th;
                                }
                            } else {
                                viewName = moduleHolder.getName() + "_" + name;
                            }
                            try {
                                destination$iv$iv2.add(TuplesKt.to(viewName, MapsKt.mapOf(TuplesKt.to("propsNames", definition.getPropsNames()))));
                                tag$iv$iv = tag$iv$iv;
                                map = map2;
                                $i$f$trace = $i$f$trace2;
                            } catch (Throwable th2) {
                                th = th2;
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    Iterable list$iv$iv = (List) destination$iv$iv2;
                    CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                    i = i2;
                    blockName$iv = blockName$iv2;
                    tag$iv$iv = tag$iv$iv;
                    $i$f$trace = $i$f$trace;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            Map<String, Map<String, Object>> map3 = MapsKt.toMap((List) destination$iv$iv);
            Trace.endSection();
            return map3;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void updateModuleHoldersInViewDelegates(List<ViewManagerWrapperDelegate> viewDelegates) {
        Intrinsics.checkNotNullParameter(viewDelegates, "viewDelegates");
        String label$iv$iv$iv = "[ExpoModulesCore] KotlinInteropModuleRegistry.updateModuleHoldersInViewDelegates";
        Trace.beginSection(label$iv$iv$iv);
        int i = 0;
        try {
            List<ViewManagerWrapperDelegate> $this$forEach$iv = viewDelegates;
            for (Object element$iv : $this$forEach$iv) {
                ViewManagerWrapperDelegate delegate = (ViewManagerWrapperDelegate) element$iv;
                int i2 = i;
                ModuleHolder<?> moduleHolder = getRegistry().getModuleHolder(delegate.getModuleHolder$expo_modules_core_debug().getName());
                if (moduleHolder == null) {
                    throw new IllegalArgumentException(("Cannot update the module holder for " + delegate.getModuleHolder$expo_modules_core_debug().getName() + ".").toString());
                }
                delegate.setModuleHolder$expo_modules_core_debug(moduleHolder);
                i = i2;
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void onDestroy() {
        this.appContext.onDestroy$expo_modules_core_debug();
        CoreLoggerKt.getLogger().info("✅ KotlinInteropModuleRegistry was destroyed");
    }

    public final void installJSIInterop() {
        this.appContext.installJSIInterop();
    }

    public final void emitOnCreate() {
        this.appContext.onCreate();
    }

    public final void setLegacyModulesProxy(NativeModulesProxy proxyModule) {
        Intrinsics.checkNotNullParameter(proxyModule, "proxyModule");
        this.appContext.setLegacyModulesProxyHolder$expo_modules_core_debug(new WeakReference<>(proxyModule));
    }
}
