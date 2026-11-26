package expo.modules.kotlin.devtools;

import androidx.collection.ArrayMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: OkHttpExtensions.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\u001a\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086H¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"toSingleMap", "", "", "Lokhttp3/Headers;", "await", "Lokhttp3/Response;", "Lokhttp3/Request;", "okHttpClient", "Lokhttp3/OkHttpClient;", "(Lokhttp3/Request;Lokhttp3/OkHttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OkHttpExtensionsKt {
    public static final Map<String, String> toSingleMap(Headers $this$toSingleMap) {
        Intrinsics.checkNotNullParameter($this$toSingleMap, "<this>");
        ArrayMap result = new ArrayMap();
        for (String key : $this$toSingleMap.names()) {
            result.put(key, $this$toSingleMap.get(key));
        }
        return result;
    }

    public static final Object await(Request $this$await, OkHttpClient okHttpClient, Continuation<? super Response> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        CancellableContinuationImpl callback = cancellable$iv;
        OkHttpExtensionsKt$await$2$responseCallback$1 responseCallback = new OkHttpExtensionsKt$await$2$responseCallback$1(callback);
        okHttpClient.newCall($this$await).enqueue(responseCallback);
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private static final Object await$$forInline(Request $this$await, OkHttpClient okHttpClient, Continuation<? super Response> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        CancellableContinuationImpl callback = cancellable$iv;
        OkHttpExtensionsKt$await$2$responseCallback$1 responseCallback = new OkHttpExtensionsKt$await$2$responseCallback$1(callback);
        okHttpClient.newCall($this$await).enqueue(responseCallback);
        Unit unit = Unit.INSTANCE;
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
