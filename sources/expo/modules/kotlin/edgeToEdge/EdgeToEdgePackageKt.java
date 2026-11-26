package expo.modules.kotlin.edgeToEdge;

import android.app.Activity;
import android.util.Log;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: EdgeToEdgePackage.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"updateEdgeToEdgeFeatureFlag", "", "activity", "Landroid/app/Activity;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class EdgeToEdgePackageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateEdgeToEdgeFeatureFlag(Activity activity) {
        Object objM752constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Method method = Class.forName("com.facebook.react.views.view.WindowUtilKt").getDeclaredMethod("updateEdgeToEdgeFeatureFlag", Activity.class);
            method.setAccessible(true);
            objM752constructorimpl = Result.m752constructorimpl(method.invoke(null, activity));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m755exceptionOrNullimpl(objM752constructorimpl);
        if (it != null) {
            Log.e("EdgeToEdgePackage", "Failed to invoke 'updateEdgeToEdgeFeatureFlag' on com.facebook.react.views.view.WindowUtilKt", it);
        }
    }
}
