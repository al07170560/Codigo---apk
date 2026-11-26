package expo.modules.kotlin;

import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ThemedReactContext;
import expo.modules.adapters.react.NativeModulesProxy;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactExtensions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"getUnimoduleProxy", "Lexpo/modules/adapters/react/NativeModulesProxy;", "Lcom/facebook/react/bridge/ReactContext;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ReactExtensionsKt {
    public static final NativeModulesProxy getUnimoduleProxy(ReactContext $this$getUnimoduleProxy) {
        NativeModule nativeModule;
        Object next;
        NativeModule it;
        Intrinsics.checkNotNullParameter($this$getUnimoduleProxy, "<this>");
        if (!$this$getUnimoduleProxy.isBridgeless()) {
            CatalystInstance catalystInstance = $this$getUnimoduleProxy.getCatalystInstance();
            NativeModule nativeModule2 = catalystInstance != null ? catalystInstance.getNativeModule("NativeUnimoduleProxy") : null;
            if (nativeModule2 instanceof NativeModulesProxy) {
                return (NativeModulesProxy) nativeModule2;
            }
            return null;
        }
        Collection<NativeModule> nativeModules = ((ThemedReactContext) $this$getUnimoduleProxy).getReactApplicationContext().getNativeModules();
        if (nativeModules != null) {
            Iterator<T> it2 = nativeModules.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                it = (NativeModule) next;
            } while (!(it instanceof NativeModulesProxy));
            nativeModule = (NativeModule) next;
        } else {
            nativeModule = null;
        }
        if (nativeModule instanceof NativeModulesProxy) {
            return (NativeModulesProxy) nativeModule;
        }
        return null;
    }
}
