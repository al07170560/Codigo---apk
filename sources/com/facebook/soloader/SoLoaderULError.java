package com.facebook.soloader;

/* JADX INFO: loaded from: classes.dex */
public class SoLoaderULError extends UnsatisfiedLinkError {
    private String mSoName;

    public SoLoaderULError(String soName, String error) {
        super(error);
        this.mSoName = soName;
    }

    public SoLoaderULError(String soName) {
        this.mSoName = soName;
    }

    public String getSoName() {
        return this.mSoName;
    }
}
