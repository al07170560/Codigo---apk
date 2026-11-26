package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes.dex */
public class SoFileLoaderImpl implements SoFileLoader {
    private static final String TAG = "SoFileLoaderImpl";

    @Nullable
    private final Runtime mRuntime = null;

    @Nullable
    private final Method mNativeLoadRuntimeMethod = null;

    @Nullable
    private final String mLocalLdLibraryPath = null;

    @Nullable
    private final String mLocalLdLibraryPathNoZips = null;

    @Override // com.facebook.soloader.SoFileLoader
    public void loadBytes(String pathName, ElfByteChannel bytes, int loadFlags) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r4 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        com.facebook.soloader.LogUtil.e(com.facebook.soloader.SoFileLoaderImpl.TAG, "Error when loading library: " + r4 + ", library hash is " + getLibHash(r9) + ", LD_LIBRARY_PATH is " + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
    
        return;
     */
    @Override // com.facebook.soloader.SoFileLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void load(java.lang.String r9, int r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoFileLoaderImpl.load(java.lang.String, int):void");
    }

    private String getLibHash(String libPath) {
        try {
            File libFile = new File(libPath);
            MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            InputStream libInStream = new FileInputStream(libFile);
            try {
                byte[] buffer = new byte[4096];
                while (true) {
                    int bytesRead = libInStream.read(buffer);
                    if (bytesRead > 0) {
                        digest.update(buffer, 0, bytesRead);
                    } else {
                        String digestStr = String.format("%32x", new BigInteger(1, digest.digest()));
                        libInStream.close();
                        return digestStr;
                    }
                }
            } catch (Throwable th) {
                try {
                    libInStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | SecurityException | NoSuchAlgorithmException e) {
            String digestStr2 = e.toString();
            return digestStr2;
        }
    }
}
