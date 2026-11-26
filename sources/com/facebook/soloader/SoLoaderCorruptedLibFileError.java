package com.facebook.soloader;

/* JADX INFO: loaded from: classes.dex */
public class SoLoaderCorruptedLibFileError extends SoLoaderULError {
    public SoLoaderCorruptedLibFileError(String soName) {
        super(soName);
    }

    public SoLoaderCorruptedLibFileError(String soName, String error) {
        super(soName, error);
    }
}
