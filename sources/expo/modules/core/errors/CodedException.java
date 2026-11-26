package expo.modules.core.errors;

import expo.modules.core.interfaces.CodedThrowable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedException extends Exception implements CodedThrowable {
    public CodedException(String message) {
        super(message);
    }

    public CodedException(Throwable cause) {
        super(cause);
    }

    public CodedException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override // expo.modules.core.interfaces.CodedThrowable
    public String getCode() {
        return "ERR_UNSPECIFIED_ANDROID_EXCEPTION";
    }
}
