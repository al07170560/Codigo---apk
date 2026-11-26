package expo.modules.kotlin;

import com.facebook.react.bridge.WritableMap;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Promise.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"unknownCode", "", "toBridgePromise", "Lcom/facebook/react/bridge/Promise;", "Lexpo/modules/kotlin/Promise;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PromiseKt {
    private static final String unknownCode = "UnknownCode";

    public static final com.facebook.react.bridge.Promise toBridgePromise(final Promise $this$toBridgePromise) {
        final PromiseKt$toBridgePromise$resolveMethod$2 resolveMethod;
        Intrinsics.checkNotNullParameter($this$toBridgePromise, "<this>");
        if (!($this$toBridgePromise instanceof PromiseImpl)) {
            resolveMethod = new PromiseKt$toBridgePromise$resolveMethod$2($this$toBridgePromise);
        } else {
            resolveMethod = new PromiseKt$toBridgePromise$resolveMethod$1(((PromiseImpl) $this$toBridgePromise).getCallback());
        }
        return new com.facebook.react.bridge.Promise() { // from class: expo.modules.kotlin.PromiseKt.toBridgePromise.1
            @Override // com.facebook.react.bridge.Promise
            public void resolve(Object value) {
                resolveMethod.invoke(value);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(String code, String message) {
                $this$toBridgePromise.reject(code, message, null);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(String code, Throwable throwable) {
                $this$toBridgePromise.reject(code, null, throwable);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(String code, String message, Throwable throwable) {
                $this$toBridgePromise.reject(code, message, throwable);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                $this$toBridgePromise.reject(PromiseKt.unknownCode, null, throwable);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(Throwable throwable, WritableMap userInfo) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                $this$toBridgePromise.reject(PromiseKt.unknownCode, null, throwable);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(String code, WritableMap userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                $this$toBridgePromise.reject(code, null, null);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(String code, Throwable throwable, WritableMap userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                $this$toBridgePromise.reject(code, null, throwable);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(String code, String message, WritableMap userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                $this$toBridgePromise.reject(code, message, null);
            }

            @Override // com.facebook.react.bridge.Promise
            public void reject(String code, String message, Throwable throwable, WritableMap userInfo) {
                $this$toBridgePromise.reject(code == null ? PromiseKt.unknownCode : code, message, throwable);
            }

            @Override // com.facebook.react.bridge.Promise
            @Deprecated(message = "Use reject(code, message, throwable) instead")
            public void reject(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                $this$toBridgePromise.reject(PromiseKt.unknownCode, message, null);
            }
        };
    }
}
