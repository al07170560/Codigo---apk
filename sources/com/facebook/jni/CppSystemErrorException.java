package com.facebook.jni;

/* JADX INFO: loaded from: classes.dex */
public class CppSystemErrorException extends CppException {
    int errorCode;

    public CppSystemErrorException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
