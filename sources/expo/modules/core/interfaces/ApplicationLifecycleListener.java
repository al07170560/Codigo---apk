package expo.modules.core.interfaces;

import android.app.Application;
import android.content.res.Configuration;

/* JADX INFO: loaded from: classes6.dex */
public interface ApplicationLifecycleListener {
    default void onCreate(Application application) {
    }

    default void onConfigurationChanged(Configuration newConfig) {
    }
}
