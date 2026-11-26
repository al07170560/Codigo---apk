package expo.modules.v2;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.core.logging.Logger;
import expo.modules.kotlin.CoreLoggerKt;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.modules.ModuleRegistry;
import io.github.expo.modules.v2.react.ExpoModulesV2React;
import io.github.expo.modules.v2.react.ReactRuntime;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpoModulesV2Host.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lexpo/modules/v2/ExpoModulesV2Host;", "", "<init>", "()V", "GENERATED_PROVIDER_CLASS", "", "runtime", "Lio/github/expo/modules/v2/react/ReactRuntime;", "install", "", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "uninstall", "autolinkedModules", "", "Lio/github/expo/modules/v2/Module;", "instantiate", "moduleClass", "Ljava/lang/Class;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpoModulesV2Host {
    private static final String GENERATED_PROVIDER_CLASS = "expo.modules.ExpoModulesV2ModuleList";
    public static final ExpoModulesV2Host INSTANCE = new ExpoModulesV2Host();
    private static ReactRuntime runtime;

    private ExpoModulesV2Host() {
    }

    public final void install(ReactApplicationContext reactContext) {
        Throwable e;
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        synchronized (this) {
            try {
                try {
                    if (runtime == null) {
                        try {
                            List<Module> listAutolinkedModules = INSTANCE.autolinkedModules();
                            if (listAutolinkedModules.isEmpty()) {
                                return;
                            }
                            try {
                                ExpoModulesV2React.INSTANCE.ensureLoaded();
                                try {
                                    ReactRuntime attached = ReactRuntime.Companion.attach$default(ReactRuntime.INSTANCE, reactContext, null, null, 6, null);
                                    try {
                                        List<Module> $this$forEach$iv = listAutolinkedModules;
                                        ModuleRegistry moduleRegistry = attached.getModuleRegistry();
                                        for (Object element$iv : $this$forEach$iv) {
                                            Module p0 = (Module) element$iv;
                                            moduleRegistry.register(p0);
                                        }
                                        runtime = attached;
                                        CoreLoggerKt.getLogger().info("✅ Expo Modules v2 installed " + listAutolinkedModules.size() + " module(s) on globalThis.expo.modules");
                                    } catch (Throwable e2) {
                                        attached.close();
                                        throw e2;
                                    }
                                } catch (Throwable e3) {
                                    e = e3;
                                    CoreLoggerKt.getLogger().error("❌ Cannot install Expo Modules v2: " + e, e);
                                }
                            } catch (Throwable th) {
                                e = th;
                            }
                            Unit unit = Unit.INSTANCE;
                            return;
                        } catch (Throwable e4) {
                            CoreLoggerKt.getLogger().error("❌ Cannot collect Expo Modules v2 modules: " + e4, e4);
                            return;
                        }
                    }
                    try {
                        Logger.warn$default(CoreLoggerKt.getLogger(), "⚠️ Expo Modules v2 was already installed", null, 2, null);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            throw th;
        }
    }

    public final void uninstall() {
        synchronized (this) {
            ReactRuntime reactRuntime = runtime;
            if (reactRuntime != null) {
                reactRuntime.close();
            }
            runtime = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final List<Module> autolinkedModules() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        try {
            Object objNewInstance = Class.forName(GENERATED_PROVIDER_CLASS).getConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type expo.modules.v2.ExpoModulesV2Provider");
            ExpoModulesV2Provider provider = (ExpoModulesV2Provider) objNewInstance;
            Iterable $this$map$iv = provider.getModules();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(instantiate((Class) item$iv$iv));
            }
            return (List) destination$iv$iv;
        } catch (ClassNotFoundException e) {
            return CollectionsKt.emptyList();
        }
    }

    private final Module instantiate(Class<? extends Module> moduleClass) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object element$iv;
        Object[] declaredFields = moduleClass.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        Object[] $this$firstOrNull$iv = declaredFields;
        int length = $this$firstOrNull$iv.length;
        int i = 0;
        while (true) {
            if (i < length) {
                element$iv = $this$firstOrNull$iv[i];
                Field it = (Field) element$iv;
                if (Intrinsics.areEqual(it.getName(), "INSTANCE") && Modifier.isStatic(it.getModifiers())) {
                    break;
                }
                i++;
            } else {
                element$iv = null;
                break;
            }
        }
        Field instanceField = (Field) element$iv;
        if (instanceField != null) {
            instanceField.setAccessible(true);
            Object obj = instanceField.get(null);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.github.expo.modules.v2.Module");
            return (Module) obj;
        }
        Constructor<? extends Module> declaredConstructor = moduleClass.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        Module moduleNewInstance = declaredConstructor.newInstance(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(moduleNewInstance, "newInstance(...)");
        return moduleNewInstance;
    }
}
