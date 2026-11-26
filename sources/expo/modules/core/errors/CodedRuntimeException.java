package expo.modules.core.errors;

import expo.modules.core.interfaces.CodedThrowable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedRuntimeException extends RuntimeException implements CodedThrowable {
    public CodedRuntimeException(String message) {
        super(message);
    }

    public CodedRuntimeException(Throwable cause) {
        super(cause);
    }

    public CodedRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override // expo.modules.core.interfaces.CodedThrowable
    public String getCode() {
        return "ERR_UNSPECIFIED_ANDROID_EXCEPTION";
    }
}
