package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.annotation.Nullable;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes.dex */
public abstract class UnpackingSoSource extends DirectorySoSource implements AsyncInitSoSource {
    protected static final String DEPS_FILE_NAME = "dso_deps";
    protected static final String LOCK_FILE_NAME = "dso_lock";
    private static final byte STATE_CLEAN = 1;
    private static final byte STATE_DIRTY = 0;
    protected static final String STATE_FILE_NAME = "dso_state";
    private static final String TAG = "fb-UnpackingSoSource";

    @Nullable
    private String[] mAbis;
    protected final Context mContext;

    protected abstract Unpacker makeUnpacker() throws IOException;

    protected UnpackingSoSource(Context context, String str, boolean z) {
        super(getSoStorePath(context, str), z ? 1 : 0);
        this.mContext = context;
    }

    protected UnpackingSoSource(Context context, String name) {
        this(context, name, true);
    }

    protected UnpackingSoSource(Context context, File file, boolean z) {
        super(file, z ? 1 : 0);
        this.mContext = context;
    }

    protected UnpackingSoSource(Context context, File storePath) {
        this(context, storePath, true);
    }

    public static File getSoStorePath(Context context, String name) {
        return new File(context.getApplicationInfo().dataDir + "/" + name);
    }

    @Override // com.facebook.soloader.SoSource
    public String[] getSoSourceAbis() {
        if (this.mAbis == null) {
            return super.getSoSourceAbis();
        }
        return this.mAbis;
    }

    public Dso[] getDsosBaseApk() throws IOException {
        Unpacker unpacker = makeUnpacker();
        try {
            Dso[] dsos = unpacker.getDsos();
            if (unpacker != null) {
                unpacker.close();
            }
            return dsos;
        } catch (Throwable th) {
            if (unpacker != null) {
                try {
                    unpacker.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void setSoSourceAbis(String[] abis) {
        this.mAbis = abis;
    }

    public static class Dso {
        public final String hash;
        public final String name;

        public Dso(String name, String hash) {
            this.name = name;
            this.hash = hash;
        }
    }

    protected static final class InputDso implements Closeable {
        private final InputStream content;
        private final Dso dso;

        public InputDso(Dso dso, InputStream content) {
            this.dso = dso;
            this.content = content;
        }

        public Dso getDso() {
            return this.dso;
        }

        public int available() throws IOException {
            return this.content.available();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.content.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeState(File stateFileName, byte state, boolean runFsync) throws IOException {
        try {
            RandomAccessFile stateFile = new RandomAccessFile(stateFileName, "rw");
            try {
                stateFile.seek(0L);
                stateFile.write(state);
                stateFile.setLength(stateFile.getFilePointer());
                if (runFsync) {
                    stateFile.getFD().sync();
                }
                stateFile.close();
            } catch (Throwable th) {
                try {
                    stateFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SyncFailedException e) {
            LogUtil.w(TAG, "state file sync failed", e);
        }
    }

    private void deleteSoFiles() throws IOException {
        FilenameFilter soFilter = new FilenameFilter() { // from class: com.facebook.soloader.UnpackingSoSource.1
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String name) {
                return (name.equals(UnpackingSoSource.STATE_FILE_NAME) || name.equals(UnpackingSoSource.LOCK_FILE_NAME) || name.equals(UnpackingSoSource.DEPS_FILE_NAME)) ? false : true;
            }
        };
        File[] existingFiles = this.soDirectory.listFiles(soFilter);
        if (existingFiles == null) {
            throw new IOException("unable to list directory " + this.soDirectory);
        }
        for (File fileNameToDelete : existingFiles) {
            LogUtil.v(TAG, "Deleting " + fileNameToDelete);
            SysUtil.dumbDelete(fileNameToDelete);
        }
    }

    protected static abstract class Unpacker implements Closeable {
        public abstract Dso[] getDsos() throws IOException;

        public abstract void unpack(File file) throws IOException;

        protected Unpacker() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public void extractDso(InputDso iDso, byte[] ioBuffer, File soDirectory) throws IOException {
            LogUtil.i(UnpackingSoSource.TAG, "extracting DSO " + iDso.getDso().name);
            File dsoFileName = new File(soDirectory, iDso.getDso().name);
            try {
                try {
                    RandomAccessFile dsoFile = new RandomAccessFile(dsoFileName, "rw");
                    try {
                        try {
                            int sizeHint = iDso.available();
                            if (sizeHint > 1) {
                                SysUtil.fallocateIfSupported(dsoFile.getFD(), sizeHint);
                            }
                            try {
                                SysUtil.copyBytes(dsoFile, iDso.content, Integer.MAX_VALUE, ioBuffer);
                                dsoFile.setLength(dsoFile.getFilePointer());
                                if (!dsoFileName.setExecutable(true, false)) {
                                    throw new IOException("cannot make file executable: " + dsoFileName);
                                }
                                dsoFile.close();
                                if (!dsoFileName.exists() || dsoFileName.setWritable(false)) {
                                    return;
                                }
                                LogUtil.e(SoLoader.TAG, "Error removing " + dsoFileName + " write permission from directory " + soDirectory + " (writable: " + soDirectory.canWrite() + ")");
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    dsoFile.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (IOException e) {
                        e = e;
                        LogUtil.e(UnpackingSoSource.TAG, "error extracting dso  " + dsoFileName + " due to: " + e);
                        SysUtil.dumbDelete(dsoFileName);
                        throw e;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th5) {
                    e = th5;
                    if (dsoFileName.exists()) {
                        LogUtil.e(SoLoader.TAG, "Error removing " + dsoFileName + " write permission from directory " + soDirectory + " (writable: " + soDirectory.canWrite() + ")");
                    }
                    throw e;
                }
            } catch (Throwable th6) {
                e = th6;
                if (dsoFileName.exists() && !dsoFileName.setWritable(false)) {
                    LogUtil.e(SoLoader.TAG, "Error removing " + dsoFileName + " write permission from directory " + soDirectory + " (writable: " + soDirectory.canWrite() + ")");
                }
                throw e;
            }
        }
    }

    protected MessageDigest getHashingAlgorithm() throws NoSuchAlgorithmException {
        return MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
    }

    protected String computeFileHash(File file) {
        try {
            MessageDigest md = getHashingAlgorithm();
            try {
                FileInputStream fis = new FileInputStream(file);
                try {
                    DigestInputStream dis = new DigestInputStream(fis, md);
                    try {
                        byte[] buffer = new byte[8192];
                        while (dis.read(buffer) != -1) {
                        }
                        byte[] hashBytes = md.digest();
                        StringBuilder sb = new StringBuilder(hashBytes.length * 2);
                        for (byte b : hashBytes) {
                            sb.append(String.format("%02x", Byte.valueOf(b)));
                        }
                        String string = sb.toString();
                        dis.close();
                        fis.close();
                        return string;
                    } catch (Throwable th) {
                        try {
                            dis.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        fis.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException e) {
                LogUtil.w(TAG, "Failed to calculate hash for " + file.getName(), e);
                return "-1";
            }
        } catch (NoSuchAlgorithmException e2) {
            LogUtil.w(TAG, "Failed to calculate hash for " + file.getName(), e2);
            return "-1";
        }
    }

    private boolean libraryIsCorrupted(Dso dso, File dsoFile) {
        if (!dsoFile.exists()) {
            return true;
        }
        String expectedHash = dso.hash;
        String actualHash = computeFileHash(dsoFile);
        return !expectedHash.equals(actualHash);
    }

    protected boolean depsChanged(byte[] existingDeps, byte[] deps) {
        return !Arrays.equals(existingDeps, deps);
    }

    protected boolean depsChanged(byte[] deps) {
        File depsFileName = new File(this.soDirectory, DEPS_FILE_NAME);
        try {
            RandomAccessFile depsFile = new RandomAccessFile(depsFileName, "rw");
            try {
                if (depsFile.length() == 0) {
                    depsFile.close();
                    return true;
                }
                byte[] existingDeps = new byte[(int) depsFile.length()];
                if (depsFile.read(existingDeps) != existingDeps.length) {
                    LogUtil.v(TAG, "short read of so store deps file: marking unclean");
                    depsFile.close();
                    return true;
                }
                boolean zDepsChanged = depsChanged(existingDeps, deps);
                depsFile.close();
                return zDepsChanged;
            } catch (Throwable th) {
                try {
                    depsFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException ioe) {
            LogUtil.w(TAG, "failed to compare whether deps changed", ioe);
            return true;
        }
    }

    private static boolean forceRefresh(int flags) {
        return (flags & 2) != 0;
    }

    private static boolean rewriteStateAsync(int flags) {
        return (flags & 1) != 0;
    }

    private boolean refreshLocked(final FileLocker lock, int flags) throws IOException {
        final File stateFileName = new File(this.soDirectory, STATE_FILE_NAME);
        byte[] recomputedDeps = getDepsBlock();
        byte state = 0;
        boolean forceUnpacking = forceRefresh(flags);
        if (!forceUnpacking && !depsChanged(recomputedDeps)) {
            RandomAccessFile stateFile = new RandomAccessFile(stateFileName, "rw");
            try {
                if (stateFile.length() == 1) {
                    try {
                        byte onDiskState = stateFile.readByte();
                        if (onDiskState == 1) {
                            LogUtil.v(TAG, "dso store " + this.soDirectory + " regeneration not needed: state file clean");
                            state = onDiskState;
                        }
                    } catch (IOException ex) {
                        LogUtil.v(TAG, "dso store " + this.soDirectory + " regeneration interrupted: " + ex.getMessage());
                    }
                }
                stateFile.close();
            } catch (Throwable th) {
                try {
                    stateFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (state == 1) {
            return false;
        }
        final boolean runFsync = (flags & 4) == 0;
        LogUtil.v(TAG, "so store dirty: regenerating");
        writeState(stateFileName, (byte) 0, runFsync);
        deleteSoFiles();
        Unpacker u = makeUnpacker();
        try {
            u.unpack(this.soDirectory);
            if (u != null) {
                u.close();
            }
            File depsFileName = new File(this.soDirectory, DEPS_FILE_NAME);
            RandomAccessFile depsFile = new RandomAccessFile(depsFileName, "rw");
            try {
                depsFile.write(recomputedDeps);
                depsFile.setLength(depsFile.getFilePointer());
                depsFile.close();
                Runnable syncer = new Runnable() { // from class: com.facebook.soloader.UnpackingSoSource.2
                    @Override // java.lang.Runnable
                    public void run() {
                        LogUtil.v(UnpackingSoSource.TAG, "starting syncer worker");
                        try {
                            try {
                                if (runFsync) {
                                    SysUtil.fsyncAll(UnpackingSoSource.this.soDirectory);
                                }
                                UnpackingSoSource.writeState(stateFileName, UnpackingSoSource.STATE_CLEAN, runFsync);
                            } finally {
                                LogUtil.v(UnpackingSoSource.TAG, "releasing dso store lock for " + UnpackingSoSource.this.soDirectory + " (from syncer thread)");
                                lock.close();
                            }
                        } catch (IOException ex2) {
                            throw new RuntimeException(ex2);
                        }
                    }
                };
                if (rewriteStateAsync(flags)) {
                    new Thread(syncer, "SoSync:" + this.soDirectory.getName()).start();
                } else {
                    syncer.run();
                }
                return true;
            } catch (Throwable th3) {
                try {
                    depsFile.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (u != null) {
                try {
                    u.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }

    @Override // com.facebook.soloader.AsyncInitSoSource
    public void waitUntilInitCompleted() {
        File lockFileName = new File(this.soDirectory, LOCK_FILE_NAME);
        try {
            FileLocker lock = SysUtil.getOrCreateLockOnDir(this.soDirectory, lockFileName);
            if (lock != null) {
                lock.close();
            }
        } catch (Exception e) {
            LogUtil.e(TAG, "Encountered exception during wait for unpacking trying to acquire file lock for " + getClass().getName() + " (" + this.soDirectory + "): ", e);
        }
    }

    protected byte[] getDepsBlock() throws IOException {
        Parcel parcel = Parcel.obtain();
        Unpacker u = makeUnpacker();
        try {
            Dso[] dsos = u.getDsos();
            parcel.writeInt(dsos.length);
            for (Dso dso : dsos) {
                parcel.writeString(dso.name);
                parcel.writeString(dso.hash);
            }
            if (u != null) {
                u.close();
            }
            byte[] depsBlock = parcel.marshall();
            parcel.recycle();
            return depsBlock;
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

    @Override // com.facebook.soloader.SoSource
    public void prepare(int flags) throws IOException {
        SysUtil.mkdirOrThrow(this.soDirectory);
        if (!this.soDirectory.canWrite() && !this.soDirectory.setWritable(true)) {
            throw new IOException("error adding " + this.soDirectory.getCanonicalPath() + " write permission");
        }
        FileLocker lock = null;
        try {
            try {
                File lockFileName = new File(this.soDirectory, LOCK_FILE_NAME);
                FileLocker lock2 = SysUtil.getOrCreateLockOnDir(this.soDirectory, lockFileName);
                LogUtil.v(TAG, "locked dso store " + this.soDirectory);
                if (!this.soDirectory.canWrite() && !this.soDirectory.setWritable(true)) {
                    throw new IOException("error adding " + this.soDirectory.getCanonicalPath() + " write permission");
                }
                if (refreshLocked(lock2, flags)) {
                    lock2 = null;
                } else {
                    LogUtil.i(TAG, "dso store is up-to-date: " + this.soDirectory);
                }
                if (lock2 == null) {
                    LogUtil.v(TAG, "not releasing dso store lock for " + this.soDirectory + " (syncer thread started)");
                } else {
                    LogUtil.v(TAG, "releasing dso store lock for " + this.soDirectory);
                    lock2.close();
                }
                if (this.soDirectory.canWrite() && !this.soDirectory.setWritable(false)) {
                    throw new IOException("error removing " + this.soDirectory.getCanonicalPath() + " write permission");
                }
            } catch (Throwable th) {
                if (0 == 0) {
                    LogUtil.v(TAG, "not releasing dso store lock for " + this.soDirectory + " (syncer thread started)");
                } else {
                    LogUtil.v(TAG, "releasing dso store lock for " + this.soDirectory);
                    lock.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (this.soDirectory.canWrite() && !this.soDirectory.setWritable(false)) {
                throw new IOException("error removing " + this.soDirectory.getCanonicalPath() + " write permission");
            }
            throw th2;
        }
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    @Nullable
    public String getLibraryPath(String soName) throws IOException {
        File soFile = getSoFileByName(soName);
        if (soFile == null) {
            return null;
        }
        return soFile.getCanonicalPath();
    }
}
