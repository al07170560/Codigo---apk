package expo.modules.kotlin.sharedobjects;

import androidx.core.app.NotificationCompat;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.CoreLoggerKt;
import expo.modules.kotlin.UtilsKt;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import expo.modules.kotlin.runtime.Runtime;
import expo.modules.kotlin.types.JSTypeConverterProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedObject.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u0010\u001a\u00020\u0011H\u0003J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001J-\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010%J'\u0010&\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0010\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$H\u0002¢\u0006\u0002\u0010%J\u0010\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020!H\u0016J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020\u001fH\u0016J\b\u0010/\u001a\u00020\u001fH\u0017J\b\u00100\u001a\u00020\u0011H\u0016R\u001c\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010'\u001a\u00020(X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u00061"}, d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedObject;", "", "runtime", "Lexpo/modules/kotlin/runtime/Runtime;", "<init>", "(Lexpo/modules/kotlin/runtime/Runtime;)V", "appContext", "Lexpo/modules/kotlin/AppContext;", "(Lexpo/modules/kotlin/AppContext;)V", "sharedObjectId", "Lexpo/modules/kotlin/sharedobjects/SharedObjectId;", "getSharedObjectId-HSeVr_g$expo_modules_core_debug", "()I", "setSharedObjectId-kyJHjyY$expo_modules_core_debug", "(I)V", "I", "getSharedObjectId", "", "runtimeContextHolder", "Ljava/lang/ref/WeakReference;", "getRuntimeContextHolder", "()Ljava/lang/ref/WeakReference;", "setRuntimeContextHolder", "(Ljava/lang/ref/WeakReference;)V", "getRuntime", "()Lexpo/modules/kotlin/runtime/Runtime;", "getAppContext", "()Lexpo/modules/kotlin/AppContext;", "getJavaScriptObject", "Lexpo/modules/kotlin/jni/JavaScriptWeakObject;", "emit", "", NotificationCompat.CATEGORY_EVENT, "", "payload", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "emitInternal", "releasesAfterPendingViewUpdates", "", "getReleasesAfterPendingViewUpdates", "()Z", "onStartListeningToEvent", "eventName", "onStopListeningToEvent", "sharedObjectDidRelease", "deallocate", "getAdditionalMemoryPressure", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SharedObject {
    private final boolean releasesAfterPendingViewUpdates;
    private WeakReference<Runtime> runtimeContextHolder;
    private int sharedObjectId;

    public SharedObject() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SharedObject(Runtime runtime) {
        this.sharedObjectId = SharedObjectId.m467constructorimpl(0);
        this.runtimeContextHolder = UtilsKt.weak(runtime);
    }

    public /* synthetic */ SharedObject(Runtime runtime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : runtime);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedObject(AppContext appContext) {
        this(appContext.getRuntime());
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    /* JADX INFO: renamed from: getSharedObjectId-HSeVr_g$expo_modules_core_debug, reason: not valid java name */
    public final int m464getSharedObjectIdHSeVr_g$expo_modules_core_debug() {
        return this.sharedObjectId;
    }

    /* JADX INFO: renamed from: setSharedObjectId-kyJHjyY$expo_modules_core_debug, reason: not valid java name */
    public final void m465setSharedObjectIdkyJHjyY$expo_modules_core_debug(int i) {
        this.sharedObjectId = i;
    }

    private final int getSharedObjectId() {
        return this.sharedObjectId;
    }

    public final WeakReference<Runtime> getRuntimeContextHolder() {
        return this.runtimeContextHolder;
    }

    public final void setRuntimeContextHolder(WeakReference<Runtime> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.runtimeContextHolder = weakReference;
    }

    private final Runtime getRuntime() {
        return this.runtimeContextHolder.get();
    }

    public final AppContext getAppContext() {
        Runtime runtime = getRuntime();
        if (runtime != null) {
            return runtime.getAppContext();
        }
        return null;
    }

    private final JavaScriptWeakObject getJavaScriptObject() {
        int iM467constructorimpl = SharedObjectId.m467constructorimpl(this.sharedObjectId);
        Runtime runtime = getRuntime();
        if (runtime == null) {
            return null;
        }
        return SharedObjectId.m475toWeakJavaScriptObjectNullimpl(iM467constructorimpl, runtime);
    }

    public final void emit(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        emitInternal(event, new Object[0]);
    }

    public final void emit(String event, Object payload) {
        Intrinsics.checkNotNullParameter(event, "event");
        emitInternal(event, new Object[]{payload});
    }

    @Deprecated(message = "Multi-argument event emission is deprecated. Use `emit(event)` or `emit(event, payload)` and pass a single payload (typically a Map/Bundle) instead.", replaceWith = @ReplaceWith(expression = "emit(event, args)", imports = {}))
    public final void emit(String event, Object... args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        emitInternal(event, args);
    }

    private final void emitInternal(String event, Object[] payload) {
        Runtime runtime;
        JSIContext jniInterop;
        JavaScriptWeakObject jsObject = getJavaScriptObject();
        if (jsObject == null || (runtime = getRuntime()) == null || (jniInterop = runtime.getJsiContext()) == null) {
            return;
        }
        try {
            JNIUtils.Companion companion = JNIUtils.INSTANCE;
            Collection destination$iv$iv = new ArrayList(payload.length);
            for (Object item$iv$iv : payload) {
                destination$iv$iv.add(JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, item$iv$iv, null, true, 2, null));
            }
            Collection $this$toTypedArray$iv = (List) destination$iv$iv;
            companion.emitEvent(jsObject, jniInterop, event, $this$toTypedArray$iv.toArray(new Object[0]));
        } catch (Throwable e) {
            CoreLoggerKt.getLogger().error("Unable to send event '" + event + "' by shared object of type " + getClass().getSimpleName(), e);
        }
    }

    public boolean getReleasesAfterPendingViewUpdates() {
        return this.releasesAfterPendingViewUpdates;
    }

    public void onStartListeningToEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public void onStopListeningToEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public void sharedObjectDidRelease() {
        deallocate();
    }

    @Deprecated(message = "Use sharedObjectDidRelease() instead.", replaceWith = @ReplaceWith(expression = "sharedObjectDidRelease()", imports = {}))
    public void deallocate() {
    }

    public int getAdditionalMemoryPressure() {
        return 0;
    }
}
