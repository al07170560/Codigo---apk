package com.facebook.soloader;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class SoLoaderULErrorFactory {
    public static SoLoaderULError create(String soName, UnsatisfiedLinkError e) {
        SoLoaderULError err;
        if (e.getMessage() != null && e.getMessage().contains("ELF")) {
            LogUtil.d(SoLoader.TAG, "Corrupted lib file detected");
            err = new SoLoaderCorruptedLibFileError(soName, e.toString());
        } else if (corruptedLibName(soName)) {
            LogUtil.d(SoLoader.TAG, "Corrupted lib name detected");
            err = new SoLoaderCorruptedLibNameError(soName, "corrupted lib name: " + e.toString());
        } else {
            err = new SoLoaderULError(soName, e.toString());
        }
        err.initCause(e);
        return err;
    }

    private static boolean corruptedLibName(String soName) {
        Pattern pattern = Pattern.compile("\\P{ASCII}+");
        Matcher matcher = pattern.matcher(soName);
        if (matcher.find()) {
            String libName = matcher.group();
            LogUtil.w(SoLoader.TAG, "Library name is corrupted, contains non-ASCII characters " + libName);
            return true;
        }
        return false;
    }
}
