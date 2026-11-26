package com.facebook.soloader;

/* JADX INFO: loaded from: classes.dex */
public class SoLoaderCorruptedLibNameError extends SoLoaderULError {
    public SoLoaderCorruptedLibNameError(String soName) {
        super(soName);
    }

    public SoLoaderCorruptedLibNameError(String soName, String error) {
        super(soName, error);
    }
}
