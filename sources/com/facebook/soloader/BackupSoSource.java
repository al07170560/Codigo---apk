package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class BackupSoSource extends UnpackingSoSource implements RecoverableSoSource {
    private static final byte APK_SO_SOURCE_SIGNATURE_VERSION = 3;
    private static final byte LIBS_DIR_DOESNT_EXIST = 1;
    private static final byte LIBS_DIR_SNAPSHOT = 2;
    private static final String TAG = "BackupSoSource";
    private static final String ZIP_SEARCH_PATTERN = "^lib/([^/]+)/([^/]+\\.so)$";
    protected boolean mInitialized;
    private final ArrayList<ExtractFromZipSoSource> mZipSources;

    public BackupSoSource(Context context, String name, boolean resolveDependencies) {
        super(context, name, resolveDependencies);
        this.mZipSources = new ArrayList<>();
        this.mInitialized = false;
        this.mZipSources.add(new ExtractFromZipSoSource(context, name, new File(context.getApplicationInfo().sourceDir), ZIP_SEARCH_PATTERN));
        addBackupsFromSplitApks(context, name);
    }

    public BackupSoSource(Context context, String name) {
        this(context, name, true);
    }

    private void addBackupsFromSplitApks(Context context, String name) {
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String splitApkDir : context.getApplicationInfo().splitSourceDirs) {
                ExtractFromZipSoSource splitApkSource = new ExtractFromZipSoSource(context, name, new File(splitApkDir), ZIP_SEARCH_PATTERN);
                if (splitApkSource.hasZippedLibs()) {
                    LogUtil.w(TAG, "adding backup source from split: " + splitApkSource.toString());
                    this.mZipSources.add(splitApkSource);
                }
            }
        } catch (IOException ioException) {
            LogUtil.w(TAG, "failed to read split apks", ioException);
        }
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    public String getName() {
        return TAG;
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    protected UnpackingSoSource.Unpacker makeUnpacker() throws IOException {
        return new ApkUnpacker();
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    public int loadLibrary(String soName, int loadFlags, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (!this.mInitialized) {
            return 0;
        }
        return super.loadLibrary(soName, loadFlags, threadPolicy);
    }

    @Override // com.facebook.soloader.UnpackingSoSource, com.facebook.soloader.SoSource
    public void prepare(int flags) throws IOException {
        if ((flags & 8) != 0) {
            return;
        }
        super.prepare(flags);
        this.mInitialized = true;
    }

    public boolean peekAndPrepareSoSource(String soName, int prepareFlags) throws IOException {
        boolean found = false;
        UnpackingSoSource.Unpacker u = makeUnpacker();
        try {
            UnpackingSoSource.Dso[] dsos = u.getDsos();
            for (UnpackingSoSource.Dso dso : dsos) {
                if (dso.name.equals(soName)) {
                    LogUtil.e(SoLoader.TAG, "Found " + soName + " in " + getName());
                    found = true;
                    break;
                }
            }
            if (u != null) {
                u.close();
            }
            if (!found) {
                return false;
            }
            LogUtil.e(SoLoader.TAG, "Preparing " + getName());
            prepare(prepareFlags);
            return true;
        } catch (Throwable th) {
            if (u != null) {
                try {
                    u.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    public UnpackingSoSource.Dso[] getDsosBaseApk() throws IOException {
        UnpackingSoSource.Unpacker u = this.mZipSources.get(0).makeUnpacker();
        try {
            UnpackingSoSource.Dso[] dsos = u.getDsos();
            if (u != null) {
                u.close();
            }
            return dsos;
        } catch (Throwable th) {
            if (u != null) {
                try {
                    u.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    protected class ApkUnpacker extends UnpackingSoSource.Unpacker {
        protected ApkUnpacker() {
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        public UnpackingSoSource.Dso[] getDsos() throws IOException {
            ArrayList<UnpackingSoSource.Dso> dsos = new ArrayList<>();
            for (ExtractFromZipSoSource zipSource : BackupSoSource.this.mZipSources) {
                UnpackingSoSource.Unpacker u = zipSource.makeUnpacker();
                try {
                    dsos.addAll(Arrays.asList(u.getDsos()));
                    if (u != null) {
                        u.close();
                    }
                } catch (Throwable th) {
                    if (u != null) {
                        try {
                            u.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            return (UnpackingSoSource.Dso[]) dsos.toArray(new UnpackingSoSource.Dso[dsos.size()]);
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        public void unpack(File soDirectory) throws IOException {
            for (ExtractFromZipSoSource zipSource : BackupSoSource.this.mZipSources) {
                ExtractFromZipSoSource.ZipUnpacker u = (ExtractFromZipSoSource.ZipUnpacker) zipSource.makeUnpacker();
                try {
                    u.unpack(soDirectory);
                    if (u != null) {
                        u.close();
                    }
                } catch (Throwable th) {
                    if (u != null) {
                        try {
                            u.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    protected byte[] getDepsBlock() throws IOException {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeByte(APK_SO_SOURCE_SIGNATURE_VERSION);
            parcel.writeInt(SysUtil.getAppVersionCode(this.mContext));
            parcel.writeInt(this.mZipSources.size());
            for (ExtractFromZipSoSource zipSource : this.mZipSources) {
                parcel.writeByteArray(zipSource.getDepsBlock());
            }
            String sourceDir = this.mContext.getApplicationInfo().sourceDir;
            if (sourceDir == null) {
                parcel.writeByte(LIBS_DIR_DOESNT_EXIST);
                return parcel.marshall();
            }
            File canonicalFile = new File(sourceDir).getCanonicalFile();
            if (!canonicalFile.exists()) {
                parcel.writeByte(LIBS_DIR_DOESNT_EXIST);
                return parcel.marshall();
            }
            parcel.writeByte(LIBS_DIR_SNAPSHOT);
            parcel.writeString(canonicalFile.getPath());
            parcel.writeLong(canonicalFile.lastModified());
            return parcel.marshall();
        } finally {
            parcel.recycle();
        }
    }

    @Override // com.facebook.soloader.RecoverableSoSource
    public SoSource recover(Context context) {
        BackupSoSource recovered = new BackupSoSource(context, this.soDirectory.getName());
        try {
            recovered.prepare(0);
            return recovered;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    public String toString() {
        String path;
        try {
            path = String.valueOf(this.soDirectory.getCanonicalPath());
        } catch (IOException e) {
            path = this.soDirectory.getName();
        }
        return getName() + "[root = " + path + " flags = " + this.flags + " apks = " + this.mZipSources.toString() + "]";
    }
}
