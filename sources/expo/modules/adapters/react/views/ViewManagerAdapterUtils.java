package expo.modules.adapters.react.views;

import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: loaded from: classes3.dex */
public class ViewManagerAdapterUtils {
    public static String normalizeEventName(String eventName) {
        if (eventName.startsWith("on")) {
            return ViewProps.TOP + eventName.substring(2);
        }
        return eventName;
    }
}
