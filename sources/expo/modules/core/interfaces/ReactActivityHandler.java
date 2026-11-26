package expo.modules.core.interfaces;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.facebook.react.ReactActivity;
import com.facebook.react.ReactActivityDelegate;
import com.facebook.react.ReactHost;

/* JADX INFO: loaded from: classes6.dex */
public interface ReactActivityHandler {

    public interface DelayLoadAppHandler {
        void whenReady(Runnable runnable);
    }

    default ViewGroup createReactRootViewContainer(Activity activity) {
        return null;
    }

    default boolean onKeyUp(int keyCode, KeyEvent event) {
        return false;
    }

    default boolean onKeyDown(int keyCode, KeyEvent event) {
        return false;
    }

    default boolean onKeyLongPress(int keyCode, KeyEvent event) {
        return false;
    }

    default ReactActivityDelegate onDidCreateReactActivityDelegate(ReactActivity activity, ReactActivityDelegate delegate) {
        return null;
    }

    default void onDidCreateReactActivityDelegateNotification(ReactActivity activity, ReactActivityDelegate delegate) {
    }

    default DelayLoadAppHandler getDelayLoadAppHandler(ReactActivity activity, ReactHost reactHost) {
        return null;
    }
}
