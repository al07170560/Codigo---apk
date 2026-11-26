package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import com.squareup.zstd.ZstdDecompressor;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: ZstdDecompressSource.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/squareup/zstd/okio/ZstdDecompressSource;", "Lokio/Source;", "source", "Lokio/BufferedSource;", "decompressor", "Lcom/squareup/zstd/ZstdDecompressor;", "<init>", "(Lokio/BufferedSource;Lcom/squareup/zstd/ZstdDecompressor;)V", "inputCursor", "Lokio/Buffer$UnsafeCursor;", "outputBuffer", "Lokio/Buffer;", "outputCursor", "lastDecompressResult", "", "closed", "", "read", "sink", "byteCount", "close", "", "refillIfNecessary", "timeout", "Lokio/Timeout;", "zstd-kmp-okio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZstdDecompressSource implements Source {
    public boolean closed;
    private final ZstdDecompressor decompressor;
    private final Buffer.UnsafeCursor inputCursor;
    private long lastDecompressResult;
    private final Buffer outputBuffer;
    private final Buffer.UnsafeCursor outputCursor;
    public final BufferedSource source;

    public ZstdDecompressSource(BufferedSource source, ZstdDecompressor decompressor) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(decompressor, "decompressor");
        this.source = source;
        this.decompressor = decompressor;
        this.inputCursor = new Buffer.UnsafeCursor();
        this.outputBuffer = new Buffer();
        this.outputCursor = new Buffer.UnsafeCursor();
    }

    @Override // okio.Source
    public long read(Buffer sink, long byteCount) throws Throwable {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!(byteCount >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed".toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        refillIfNecessary();
        return this.outputBuffer.read(sink, byteCount);
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.outputBuffer.clear();
        Closeable $this$use$iv = this.source;
        Throwable thrown$iv = null;
        try {
            ZstdDecompressor zstdDecompressor = this.decompressor;
            try {
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(zstdDecompressor, null);
                Unit unit2 = Unit.INSTANCE;
                if ($this$use$iv != null) {
                    try {
                        $this$use$iv.close();
                    } catch (Throwable t$iv) {
                        thrown$iv = t$iv;
                    }
                }
                if (thrown$iv == null) {
                } else {
                    throw thrown$iv;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(zstdDecompressor, th);
                    throw th2;
                }
            }
        } catch (Throwable t$iv2) {
            thrown$iv = t$iv2;
            if ($this$use$iv != null) {
                try {
                    $this$use$iv.close();
                } catch (Throwable t$iv3) {
                    ExceptionsKt.addSuppressed(thrown$iv, t$iv3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[LOOP:0: B:3:0x0002->B:91:?, LOOP_END, SYNTHETIC] */
    private final void refillIfNecessary() throws Throwable {
        String errorName;
        while (this.outputBuffer.exhausted()) {
            if (!this.source.request(1L)) {
                if (this.lastDecompressResult != 0) {
                    throw new EOFException("EOF before end of stream");
                }
                return;
            }
            long result = 0;
            Closeable $this$use$iv = this.outputBuffer.readAndWriteUnsafe(this.outputCursor);
            Throwable thrown$iv = null;
            try {
                Buffer.UnsafeCursor outputCursor = (Buffer.UnsafeCursor) $this$use$iv;
                long outputSizeBefore = this.outputBuffer.size();
                outputCursor.expandBuffer(1);
                Closeable $this$use$iv2 = this.source.getBuffer().readUnsafe(this.inputCursor);
                Throwable thrown$iv2 = null;
                try {
                    Buffer.UnsafeCursor inputCursor = (Buffer.UnsafeCursor) $this$use$iv2;
                    inputCursor.next();
                    ZstdDecompressor zstdDecompressor = this.decompressor;
                    try {
                        byte[] bArr = outputCursor.data;
                        Intrinsics.checkNotNull(bArr);
                        int i = outputCursor.end;
                        int i2 = outputCursor.start;
                        byte[] bArr2 = inputCursor.data;
                        Intrinsics.checkNotNull(bArr2);
                        result = zstdDecompressor.decompressStream(bArr, i, i2, bArr2, inputCursor.end, inputCursor.start);
                        try {
                            Unit unit = Unit.INSTANCE;
                            if ($this$use$iv2 != null) {
                                try {
                                    $this$use$iv2.close();
                                } catch (Throwable t$iv) {
                                    thrown$iv2 = t$iv;
                                }
                            }
                        } catch (Throwable th) {
                            t$iv = th;
                            thrown$iv2 = t$iv;
                            if ($this$use$iv2 != null) {
                                try {
                                    $this$use$iv2.close();
                                } catch (Throwable t$iv2) {
                                    ExceptionsKt.addSuppressed(thrown$iv2, t$iv2);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        t$iv = th2;
                        result = 0;
                    }
                } catch (Throwable th3) {
                    t$iv = th3;
                }
                if (thrown$iv2 == null) {
                    try {
                        this.source.skip(this.decompressor.inputBytesProcessed);
                        Long.valueOf(outputCursor.resizeBuffer(((long) this.decompressor.outputBytesProcessed) + outputSizeBefore));
                        if ($this$use$iv != null) {
                            try {
                                $this$use$iv.close();
                            } catch (Throwable t$iv3) {
                                thrown$iv = t$iv3;
                            }
                        }
                    } catch (Throwable th4) {
                        t$iv = th4;
                        thrown$iv = t$iv;
                        if ($this$use$iv != null) {
                            try {
                                $this$use$iv.close();
                            } catch (Throwable t$iv4) {
                                ExceptionsKt.addSuppressed(thrown$iv, t$iv4);
                            }
                        }
                    }
                    if (thrown$iv == null) {
                        this.lastDecompressResult = result;
                        errorName = Zstd.getErrorName(result);
                        if (errorName == null) {
                            throw new IOException("zstd decompress failed: " + errorName);
                        }
                    } else {
                        throw thrown$iv;
                    }
                } else {
                    throw thrown$iv2;
                }
                t$iv = th4;
            } catch (Throwable th5) {
                t$iv = th5;
            }
            thrown$iv = t$iv;
            if ($this$use$iv != null) {
                $this$use$iv.close();
            }
            if (thrown$iv == null) {
                this.lastDecompressResult = result;
                errorName = Zstd.getErrorName(result);
                if (errorName == null) {
                    throw new IOException("zstd decompress failed: " + errorName);
                }
            } else {
                throw thrown$iv;
            }
        }
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public Timeout getTimeout() {
        return this.source.getTimeout();
    }
}
