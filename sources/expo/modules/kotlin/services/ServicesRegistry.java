package expo.modules.kotlin.services;

import androidx.core.app.NotificationCompat;
import expo.modules.kotlin.AppContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServicesRegistry.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u000f\u001a\u00020\u00002\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\tJ\u001c\u0010\u000f\u001a\u00020\u00002\u0014\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t0\u0012J\u0015\u0010\u000f\u001a\u00020\u0000\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\nH\u0086\bJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\nJ\u001e\u0010\u000f\u001a\u00020\u00002\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\nJ\u001e\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t0\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0002J\u001c\u0010\u0014\u001a\u0004\u0018\u0001H\u0013\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\nH\u0086\b¢\u0006\u0002\u0010\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u0007\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\n0\b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lexpo/modules/kotlin/services/ServicesRegistry;", "", "appContextHolder", "Ljava/lang/ref/WeakReference;", "Lexpo/modules/kotlin/AppContext;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "registry", "", "Ljava/lang/Class;", "Lexpo/modules/kotlin/services/Service;", "getRegistry$annotations", "()V", "getRegistry", "()Ljava/util/Map;", "register", "serviceClass", "serviceClasses", "", "T", NotificationCompat.CATEGORY_SERVICE, "getServiceInterfaces", "()Lexpo/modules/kotlin/services/Service;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServicesRegistry {
    private final WeakReference<AppContext> appContextHolder;
    private final Map<Class<? extends Service>, Service> registry;

    public static /* synthetic */ void getRegistry$annotations() {
    }

    public ServicesRegistry(WeakReference<AppContext> appContextHolder) {
        Intrinsics.checkNotNullParameter(appContextHolder, "appContextHolder");
        this.appContextHolder = appContextHolder;
        this.registry = new LinkedHashMap();
    }

    public final Map<Class<? extends Service>, Service> getRegistry() {
        return this.registry;
    }

    public final ServicesRegistry register(Class<? extends Service> serviceClass) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        ServicesRegistry $this$register_u24lambda_u241 = this;
        AppContext appContext = $this$register_u24lambda_u241.appContextHolder.get();
        if (appContext == null) {
            throw new IllegalArgumentException("Cannot register a service to an invalid app context.".toString());
        }
        AppContext appContext2 = appContext;
        Service service = Service.INSTANCE.construct(serviceClass, appContext2);
        Iterator<Class<? extends Service>> it = $this$register_u24lambda_u241.getServiceInterfaces(service).iterator();
        while (it.hasNext()) {
            $this$register_u24lambda_u241.registry.put(it.next(), service);
        }
        return this;
    }

    public final ServicesRegistry register(List<? extends Class<? extends Service>> serviceClasses) {
        Intrinsics.checkNotNullParameter(serviceClasses, "serviceClasses");
        ServicesRegistry $this$register_u24lambda_u243 = this;
        List<? extends Class<? extends Service>> $this$forEach$iv = serviceClasses;
        for (Object element$iv : $this$forEach$iv) {
            $this$register_u24lambda_u243.register((Class<? extends Service>) element$iv);
        }
        return this;
    }

    public final /* synthetic */ <T extends Service> ServicesRegistry register() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return register(Service.class);
    }

    public final ServicesRegistry register(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        ServicesRegistry $this$register_u24lambda_u244 = this;
        Iterator<Class<? extends Service>> it = $this$register_u24lambda_u244.getServiceInterfaces(service).iterator();
        while (it.hasNext()) {
            $this$register_u24lambda_u244.registry.put(it.next(), service);
        }
        return this;
    }

    public final ServicesRegistry register(Class<? extends Service> serviceClass, Service service) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        Intrinsics.checkNotNullParameter(service, "service");
        ServicesRegistry $this$register_u24lambda_u245 = this;
        $this$register_u24lambda_u245.registry.put(serviceClass, service);
        return this;
    }

    private final List<Class<? extends Service>> getServiceInterfaces(Service service) {
        Class<?> cls = service.getClass();
        Object[] annotationsByType = cls.getAnnotationsByType(ServiceInterface.class);
        Intrinsics.checkNotNullExpressionValue(annotationsByType, "getAnnotationsByType(...)");
        Object[] $this$map$iv = annotationsByType;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        for (Object item$iv$iv : $this$map$iv) {
            ServiceInterface it = (ServiceInterface) item$iv$iv;
            destination$iv$iv.add(it.clazz());
        }
        List serviceInterfaces = (List) destination$iv$iv;
        if (serviceInterfaces.isEmpty()) {
            serviceInterfaces = null;
        }
        if (serviceInterfaces == null) {
            return CollectionsKt.listOf(cls);
        }
        return serviceInterfaces;
    }

    public final /* synthetic */ <T extends Service> T service() {
        Map<Class<? extends Service>, Service> registry = getRegistry();
        Intrinsics.reifiedOperationMarker(4, "T");
        Service service = registry.get(Service.class);
        Intrinsics.reifiedOperationMarker(2, "T");
        return (T) service;
    }
}
