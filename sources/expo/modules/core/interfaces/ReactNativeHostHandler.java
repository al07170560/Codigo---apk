package expo.modules.core.interfaces;

import android.content.Context;
import com.facebook.react.ReactHost;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.interfaces.DevSupportManager;

/* JADX INFO: loaded from: classes6.dex */
public interface ReactNativeHostHandler {
    default String getJSBundleFile(boolean useDeveloperSupport) {
        return null;
    }

    default String getBundleAssetName(boolean useDeveloperSupport) {
        return null;
    }

    default Boolean getUseDeveloperSupport() {
        return null;
    }

    default Object getDevSupportManagerFactory() {
        return null;
    }

    default JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        return null;
    }

    default void onWillCreateReactInstance(boolean useDeveloperSupport) {
    }

    default void onDidCreateReactHost(Context context, ReactHost reactNativeHost) {
    }

    default void onDidCreateDevSupportManager(DevSupportManager devSupportManager) {
    }

    default void onDidCreateReactInstance(boolean useDeveloperSupport, ReactContext reactContext) {
    }

    default void onReactInstanceException(boolean useDeveloperSupport, Exception exception) {
    }
}
