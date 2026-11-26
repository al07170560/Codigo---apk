package com.facebook.soloader;

import android.content.Context;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class SoLoaderDSONotFoundError extends SoLoaderULError {
    public SoLoaderDSONotFoundError(String soName) {
        super(soName);
    }

    public SoLoaderDSONotFoundError(String soName, String error) {
        super(soName, error);
    }

    public static SoLoaderDSONotFoundError create(String soName, @Nullable Context ctx, SoSource[] soSources) {
        StringBuilder sb = new StringBuilder("couldn't find DSO to load: ").append(soName);
        sb.append("\n\texisting SO sources: ");
        for (int i = 0; i < soSources.length; i++) {
            sb.append("\n\t\tSoSource ").append(i).append(": ").append(soSources[i].toString());
        }
        if (ctx != null) {
            sb.append("\n\tNative lib dir: ").append(ctx.getApplicationInfo().nativeLibraryDir).append("\n");
        }
        return new SoLoaderDSONotFoundError(soName, sb.toString());
    }
}
