package expo.modules.kotlin.activityaware;

import kotlin.Metadata;

/* JADX INFO: compiled from: AppCompatActivityAware.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lexpo/modules/kotlin/activityaware/AppCompatActivityAware;", "", "addOnActivityAvailableListener", "", "listener", "Lexpo/modules/kotlin/activityaware/OnActivityAvailableListener;", "removeOnActivityAvailableListener", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AppCompatActivityAware {
    void addOnActivityAvailableListener(OnActivityAvailableListener listener);

    void removeOnActivityAvailableListener(OnActivityAvailableListener listener);
}
