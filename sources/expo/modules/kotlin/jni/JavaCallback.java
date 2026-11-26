package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import expo.modules.kotlin.CoreLoggerKt;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.types.JSTypeConverterHelperKt;
import expo.modules.kotlin.types.JSTypeConverterProvider;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JavaCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\u000e\n\u0002\u0010\u001e\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\u0002J\t\u0010\u0006\u001a\u00020\u0007H\u0086\u0002J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\fH\u0086\u0002J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH\u0086\u0002J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000eH\u0086\u0002J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000fH\u0086\u0002J\u0019\u0010\u0006\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0010H\u0086\u0002J\u001f\u0010\u0006\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0011H\u0086\u0002J\u001b\u0010\u0006\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0086\u0002J\t\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\fH\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000eH\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000fH\u0082 J\u0019\u0010\u0014\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0010H\u0082 J\u001f\u0010\u0014\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0011H\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0015H\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0016H\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0017H\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0018H\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0019H\u0082 J\u0011\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u001aH\u0082 J\u001b\u0010\u0014\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0082 J\u0011\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u001cH\u0082 J\u0011\u0010\u001d\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u001eH\u0082 J\u0011\u0010\u001f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020 H\u0082 J\u0011\u0010!\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\"H\u0082 J\u0017\u0010#\u001a\u00020\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070%H\u0082\bJ\b\u0010&\u001a\u00020\u0007H\u0004J\b\u0010'\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lexpo/modules/kotlin/jni/JavaCallback;", "Lexpo/modules/kotlin/jni/Destructible;", "mHybridData", "Lcom/facebook/jni/HybridData;", "<init>", "(Lcom/facebook/jni/HybridData;)V", "invoke", "", "value", "", "result", "", "", "", "", "", "", "", "code", "errorMessage", "invokeNative", "Lcom/facebook/react/bridge/WritableNativeArray;", "Lcom/facebook/react/bridge/WritableNativeMap;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Lexpo/modules/kotlin/jni/ArrayBuffer;", "Lexpo/modules/kotlin/jni/JavaScriptArrayBuffer;", "Lexpo/modules/kotlin/jni/NativeArrayBuffer;", "invokeIntArray", "", "invokeLongArray", "", "invokeFloatArray", "", "invokeDoubleArray", "", "checkIfValid", "body", "Lkotlin/Function0;", "finalize", "getHybridDataForJNIDeallocator", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JavaCallback implements Destructible {
    private final HybridData mHybridData;

    private final native void invokeDoubleArray(double[] result);

    private final native void invokeFloatArray(float[] result);

    private final native void invokeIntArray(int[] result);

    private final native void invokeLongArray(long[] result);

    private final native void invokeNative();

    private final native void invokeNative(double result);

    private final native void invokeNative(float result);

    private final native void invokeNative(int result);

    private final native void invokeNative(WritableNativeArray result);

    private final native void invokeNative(WritableNativeMap result);

    private final native void invokeNative(ArrayBuffer result);

    private final native void invokeNative(JavaScriptArrayBuffer result);

    private final native void invokeNative(NativeArrayBuffer result);

    private final native void invokeNative(SharedObject result);

    private final native void invokeNative(String result);

    private final native void invokeNative(String code, String errorMessage);

    private final native void invokeNative(Collection<? extends Object> result);

    private final native void invokeNative(Map<String, ? extends Object> result);

    private final native void invokeNative(boolean result);

    public JavaCallback(HybridData mHybridData) {
        Intrinsics.checkNotNullParameter(mHybridData, "mHybridData");
        this.mHybridData = mHybridData;
    }

    public final void invoke(Object value) throws Throwable {
        Throwable e$iv;
        try {
            try {
                Object result = JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, value, null, true, 2, null);
                if (result == null) {
                    invokeNative();
                    return;
                }
                if (result instanceof Integer) {
                    invokeNative(((Number) result).intValue());
                } else if (result instanceof Boolean) {
                    invokeNative(((Boolean) result).booleanValue());
                } else if (result instanceof Double) {
                    invokeNative(((Number) result).doubleValue());
                } else if (result instanceof Float) {
                    invokeNative(((Number) result).floatValue());
                } else if (result instanceof String) {
                    invokeNative((String) result);
                } else if (result instanceof Collection) {
                    invokeNative((Collection<? extends Object>) result);
                } else if (result instanceof Map) {
                    invokeNative((Map<String, ? extends Object>) result);
                } else if (result instanceof WritableNativeArray) {
                    invokeNative((WritableNativeArray) result);
                } else if (result instanceof WritableNativeMap) {
                    invokeNative((WritableNativeMap) result);
                } else if (result instanceof SharedObject) {
                    invokeNative((SharedObject) result);
                } else if (result instanceof ArrayBuffer) {
                    invokeNative((ArrayBuffer) result);
                } else if (result instanceof JavaScriptArrayBuffer) {
                    invokeNative((JavaScriptArrayBuffer) result);
                } else if (result instanceof NativeArrayBuffer) {
                    invokeNative((NativeArrayBuffer) result);
                } else if (result instanceof int[]) {
                    invokeIntArray((int[]) result);
                } else if (result instanceof long[]) {
                    invokeLongArray((long[]) result);
                } else if (result instanceof float[]) {
                    invokeFloatArray((float[]) result);
                } else {
                    if (!(result instanceof double[])) {
                        throw new UnexpectedException("Unknown type: " + result.getClass());
                    }
                    invokeDoubleArray((double[]) result);
                }
            } catch (Throwable th) {
                e$iv = th;
                if (!this.mHybridData.isValid()) {
                    CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                    return;
                }
                throw e$iv;
            }
        } catch (Throwable th2) {
            e$iv = th2;
        }
    }

    public final void invoke() {
        try {
            invokeNative();
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(int result) {
        try {
            invokeNative(result);
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(boolean result) {
        try {
            invokeNative(result);
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(double result) {
        try {
            invokeNative(result);
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(float result) {
        try {
            invokeNative(result);
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            invokeNative(result);
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(Collection<? extends Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            invokeNative(JSTypeConverterHelperKt.toJSValueExperimental(result));
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(Map<String, ? extends Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            invokeNative(JSTypeConverterHelperKt.toJSValueExperimental(result));
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    public final void invoke(String code, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        try {
            invokeNative(code, errorMessage);
        } catch (Throwable e$iv) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e$iv);
                return;
            }
            throw e$iv;
        }
    }

    private final void checkIfValid(Function0<Unit> body) {
        try {
            body.invoke();
        } catch (Throwable e) {
            if (!this.mHybridData.isValid()) {
                CoreLoggerKt.getLogger().error("Invalidated JavaCallback was invoked", e);
                return;
            }
            throw e;
        }
    }

    protected final void finalize() throws Throwable {
        this.mHybridData.resetNative();
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* JADX INFO: renamed from: getHybridDataForJNIDeallocator, reason: from getter */
    public HybridData getMHybridData() {
        return this.mHybridData;
    }
}
