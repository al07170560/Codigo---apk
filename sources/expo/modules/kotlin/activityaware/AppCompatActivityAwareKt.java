package expo.modules.kotlin.activityaware;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: AppCompatActivityAware.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a.\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00010\u0004H\u0086H¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"withActivityAvailable", "R", "Lexpo/modules/kotlin/activityaware/AppCompatActivityAware;", "onActivityAvailable", "Lkotlin/Function1;", "Landroidx/appcompat/app/AppCompatActivity;", "(Lexpo/modules/kotlin/activityaware/AppCompatActivityAware;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AppCompatActivityAwareKt {
    public static final <R> Object withActivityAvailable(AppCompatActivityAware $this$withActivityAvailable, Function1<? super AppCompatActivity, ? extends R> function1, Continuation<? super R> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        CancellableContinuationImpl continuation2 = cancellable$iv;
        AppCompatActivityAwareKt$withActivityAvailable$2$listener$1 listener = new AppCompatActivityAwareKt$withActivityAvailable$2$listener$1(continuation2, $this$withActivityAvailable, function1);
        $this$withActivityAvailable.addOnActivityAvailableListener(listener);
        continuation2.invokeOnCancellation(new AppCompatActivityAwareKt$withActivityAvailable$2$1($this$withActivityAvailable, listener));
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private static final <R> Object withActivityAvailable$$forInline(AppCompatActivityAware $this$withActivityAvailable, Function1<? super AppCompatActivity, ? extends R> function1, Continuation<? super R> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        CancellableContinuationImpl continuation2 = cancellable$iv;
        AppCompatActivityAwareKt$withActivityAvailable$2$listener$1 listener = new AppCompatActivityAwareKt$withActivityAvailable$2$listener$1(continuation2, $this$withActivityAvailable, function1);
        $this$withActivityAvailable.addOnActivityAvailableListener(listener);
        continuation2.invokeOnCancellation(new AppCompatActivityAwareKt$withActivityAvailable$2$1($this$withActivityAvailable, listener));
        Unit unit = Unit.INSTANCE;
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
