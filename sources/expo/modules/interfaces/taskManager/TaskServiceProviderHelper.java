package expo.modules.interfaces.taskManager;

import android.content.Context;
import expo.modules.core.ModulePriorities;
import expo.modules.core.interfaces.Package;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskServiceProviderHelper.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/interfaces/taskManager/TaskServiceProviderHelper;", "", "<init>", "()V", "getTaskServiceImpl", "Lexpo/modules/interfaces/taskManager/TaskServiceInterface;", "context", "Landroid/content/Context;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TaskServiceProviderHelper {
    public static final TaskServiceProviderHelper INSTANCE = new TaskServiceProviderHelper();

    private TaskServiceProviderHelper() {
    }

    public final TaskServiceInterface getTaskServiceImpl(Context context) throws IllegalAccessException, InvocationTargetException {
        Method getPackageList;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Class<?> cls = Class.forName("expo.modules.ExpoModulesPackageList");
            if (cls == null || (getPackageList = cls.getMethod("getPackageList", new Class[0])) == null) {
                return null;
            }
            Object objInvoke = getPackageList.invoke(null, new Object[0]);
            Iterable result = objInvoke instanceof List ? (List) objInvoke : null;
            if (result == null) {
                return null;
            }
            Iterable $this$filterIsInstance$iv = result;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof Package) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
            Iterable packages = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: expo.modules.interfaces.taskManager.TaskServiceProviderHelper$getTaskServiceImpl$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Package it = (Package) t2;
                    Package it2 = (Package) t;
                    return ComparisonsKt.compareValues(Integer.valueOf(ModulePriorities.INSTANCE.get(it.getClass().getCanonicalName())), Integer.valueOf(ModulePriorities.INSTANCE.get(it2.getClass().getCanonicalName())));
                }
            });
            Iterable $this$filterIsInstance$iv2 = packages;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
                if (element$iv$iv2 instanceof TaskServiceProviderInterface) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            TaskServiceProviderInterface taskServiceProviderInterface = (TaskServiceProviderInterface) CollectionsKt.firstOrNull((List) destination$iv$iv2);
            if (taskServiceProviderInterface == null) {
                return null;
            }
            return taskServiceProviderInterface.getTaskServiceImpl(context);
        } catch (ClassNotFoundException e) {
            return null;
        }
    }
}
