package expo.modules.apploader;

import android.content.Context;
import expo.modules.core.interfaces.Consumer;

/* JADX INFO: loaded from: classes14.dex */
public interface HeadlessAppLoader {
    boolean invalidateApp(String str);

    boolean isRunning(String str);

    void loadApp(Context context, Params params, Runnable runnable, Consumer<Boolean> consumer);

    public static final class Params {
        private final String appScopeKey;
        private final String appUrl;

        public Params(String appScopeKey, String appUrl) {
            this.appScopeKey = appScopeKey;
            this.appUrl = appUrl;
        }

        public String getAppScopeKey() {
            return this.appScopeKey;
        }

        public String getAppUrl() {
            return this.appUrl;
        }
    }
}
