package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ExtractFromZipSoSource extends UnpackingSoSource {
    private static final String TAG = "soloader.ExtractFromZipSoSource";
    protected final File mZipFileName;
    protected final String mZipSearchPattern;

    public ExtractFromZipSoSource(Context context, String name, File zipFileName, String zipSearchPattern) {
        super(context, name);
        this.mZipFileName = zipFileName;
        this.mZipSearchPattern = zipSearchPattern;
    }

    public ExtractFromZipSoSource(Context context, File storePath, File zipFileName, String zipSearchPattern) {
        super(context, storePath);
        this.mZipFileName = zipFileName;
        this.mZipSearchPattern = zipSearchPattern;
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    public String getName() {
        return "ExtractFromZipSoSource";
    }

    public boolean hasZippedLibs() throws IOException {
        ZipUnpacker u = new ZipUnpacker(this);
        try {
            boolean z = u.computeDsosFromZip().length != 0;
            u.close();
            return z;
        } catch (Throwable th) {
            try {
                u.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    protected UnpackingSoSource.Unpacker makeUnpacker() throws IOException {
        return new ZipUnpacker(this);
    }

    protected class ZipUnpacker extends UnpackingSoSource.Unpacker {

        @Nullable
        protected ZipDso[] mDsos;
        private final UnpackingSoSource mSoSource;
        private final ZipFile mZipFile;

        ZipUnpacker(UnpackingSoSource soSource) throws IOException {
            this.mZipFile = new ZipFile(ExtractFromZipSoSource.this.mZipFileName);
            this.mSoSource = soSource;
        }

        ZipDso[] computeDsosFromZip() {
            LinkedHashSet<String> librariesAbiSet = new LinkedHashSet<>();
            HashMap<String, ZipDso> providedLibraries = new HashMap<>();
            Pattern zipSearchPattern = Pattern.compile(ExtractFromZipSoSource.this.mZipSearchPattern);
            String[] supportedAbis = SysUtil.getSupportedAbis();
            Enumeration<? extends ZipEntry> entries = this.mZipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                Matcher m = zipSearchPattern.matcher(entry.getName());
                if (m.matches()) {
                    int soNameIdx = m.groupCount();
                    String libraryAbi = m.group(soNameIdx - 1);
                    String soName = m.group(soNameIdx);
                    int abiScore = SysUtil.findAbiScore(supportedAbis, libraryAbi);
                    if (abiScore >= 0) {
                        librariesAbiSet.add(libraryAbi);
                        ZipDso so = providedLibraries.get(soName);
                        if (so == null || abiScore < so.abiScore) {
                            providedLibraries.put(soName, new ZipDso(soName, entry, abiScore));
                        }
                    }
                }
            }
            this.mSoSource.setSoSourceAbis((String[]) librariesAbiSet.toArray(new String[librariesAbiSet.size()]));
            ZipDso[] dsos = (ZipDso[]) providedLibraries.values().toArray(new ZipDso[providedLibraries.size()]);
            Arrays.sort(dsos);
            return dsos;
        }

        ZipDso[] getExtractableDsosFromZip() {
            if (this.mDsos != null) {
                return this.mDsos;
            }
            this.mDsos = computeDsosFromZip();
            return this.mDsos;
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.mZipFile.close();
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        public final UnpackingSoSource.Dso[] getDsos() throws IOException {
            return getExtractableDsosFromZip();
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        public void unpack(File soDirectory) throws IOException {
            ZipDso[] dsos = getExtractableDsosFromZip();
            byte[] ioBuffer = new byte[32768];
            for (ZipDso zipDso : dsos) {
                InputStream is = this.mZipFile.getInputStream(zipDso.backingEntry);
                try {
                    UnpackingSoSource.InputDso inputDso = new UnpackingSoSource.InputDso(zipDso, is);
                    is = null;
                    try {
                        extractDso(inputDso, ioBuffer, soDirectory);
                        inputDso.close();
                        if (0 != 0) {
                            is.close();
                        }
                    } catch (Throwable th) {
                        try {
                            inputDso.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (is != null) {
                        is.close();
                    }
                    throw th3;
                }
            }
        }
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    protected String computeFileHash(File file) {
        try {
            InputStream inputStream = new FileInputStream(file);
            try {
                Checksum checksum = new CRC32();
                byte[] buffer = new byte[1024];
                while (true) {
                    int length = inputStream.read(buffer);
                    if (length != -1) {
                        checksum.update(buffer, 0, length);
                    } else {
                        String strValueOf = String.valueOf(checksum.getValue());
                        inputStream.close();
                        return strValueOf;
                    }
                    LogUtil.w(TAG, "Failed to compute file hash ", e);
                    return "";
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            LogUtil.w(TAG, "Failed to compute file hash ", e);
            return "";
        }
    }

    protected static final class ZipDso extends UnpackingSoSource.Dso implements Comparable<ZipDso> {
        final int abiScore;
        final ZipEntry backingEntry;

        ZipDso(String name, ZipEntry backingEntry, int abiScore) {
            super(name, String.valueOf(backingEntry.getCrc()));
            this.backingEntry = backingEntry;
            this.abiScore = abiScore;
        }

        @Override // java.lang.Comparable
        public int compareTo(ZipDso other) {
            return this.name.compareTo(other.name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            ZipDso that = (ZipDso) other;
            if (this.backingEntry.equals(that.backingEntry) && this.abiScore == that.abiScore) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int result = this.abiScore;
            return (result * 31) + this.backingEntry.hashCode();
        }
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    public String toString() {
        try {
            return this.mZipFileName.getCanonicalPath();
        } catch (IOException e) {
            return this.mZipFileName.getName();
        }
    }
}
