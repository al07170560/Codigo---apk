package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import com.squareup.zstd.ZstdCompressor;
import java.io.Closeable;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: compiled from: ZstdCompressSink.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/squareup/zstd/okio/ZstdCompressSink;", "Lokio/Sink;", "sink", "Lokio/BufferedSink;", "compressor", "Lcom/squareup/zstd/ZstdCompressor;", "<init>", "(Lokio/BufferedSink;Lcom/squareup/zstd/ZstdCompressor;)V", "inputBuffer", "Lokio/Buffer;", "inputCursor", "Lokio/Buffer$UnsafeCursor;", "outputCursor", "closed", "", "write", "", "source", "byteCount", "", "flush", "close", "compress", "mode", "", "timeout", "Lokio/Timeout;", "zstd-kmp-okio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZstdCompressSink implements Sink {
    public boolean closed;
    private final ZstdCompressor compressor;
    private final Buffer inputBuffer;
    private final Buffer.UnsafeCursor inputCursor;
    private final Buffer.UnsafeCursor outputCursor;
    public final BufferedSink sink;

    public ZstdCompressSink(BufferedSink sink, ZstdCompressor compressor) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(compressor, "compressor");
        this.sink = sink;
        this.compressor = compressor;
        this.inputBuffer = new Buffer();
        this.inputCursor = new Buffer.UnsafeCursor();
        this.outputCursor = new Buffer.UnsafeCursor();
    }

    @Override // okio.Sink
    public void write(Buffer source, long byteCount) throws Throwable {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.closed) {
            throw new IllegalStateException("closed".toString());
        }
        this.inputBuffer.write(source, byteCount);
        compress(0);
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws Throwable {
        if (this.closed) {
            throw new IllegalStateException("closed".toString());
        }
        compress(1);
        this.sink.flush();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        this.closed = true;
        Closeable $this$use$iv = this.sink;
        Throwable thrown$iv = null;
        try {
            ZstdCompressor zstdCompressor = this.compressor;
            try {
                compress(2);
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(zstdCompressor, null);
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
                    AutoCloseableKt.closeFinally(zstdCompressor, th);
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

    /* JADX WARN: Code duplicated, block: B:109:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final void compress(int mode) throws Throwable {
        long it;
        long j;
        boolean finished;
        Buffer buffer = this.inputBuffer;
        long j2 = 0;
        if (mode == 0) {
            it = buffer.completeSegmentByteCount();
            if (it == 0) {
                return;
            }
        } else {
            it = buffer.size();
        }
        while (true) {
            long result = 0;
            Closeable $this$use$iv = this.sink.getBuffer().readAndWriteUnsafe(this.outputCursor);
            Throwable thrown$iv = null;
            try {
                Buffer.UnsafeCursor outputCursor = (Buffer.UnsafeCursor) $this$use$iv;
                long outputSizeBefore = this.sink.getBuffer().size();
                outputCursor.expandBuffer(1);
                if (it > j2) {
                    j = j2;
                    try {
                        Closeable $this$use$iv2 = this.inputBuffer.readUnsafe(this.inputCursor);
                        Throwable thrown$iv2 = null;
                        try {
                            Buffer.UnsafeCursor inputCursor = (Buffer.UnsafeCursor) $this$use$iv2;
                            inputCursor.next();
                            ZstdCompressor zstdCompressor = this.compressor;
                            byte[] bArr = outputCursor.data;
                            Intrinsics.checkNotNull(bArr);
                            try {
                                int i = outputCursor.end;
                                int i2 = outputCursor.start;
                                byte[] bArr2 = inputCursor.data;
                                Intrinsics.checkNotNull(bArr2);
                                result = zstdCompressor.compressStream2(bArr, i, i2, bArr2, inputCursor.end, inputCursor.start, mode);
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
                                    Throwable thrown$iv3 = t$iv;
                                    if ($this$use$iv2 != null) {
                                        try {
                                            $this$use$iv2.close();
                                        } catch (Throwable t$iv2) {
                                            ExceptionsKt.addSuppressed(thrown$iv3, t$iv2);
                                        }
                                    }
                                    thrown$iv2 = thrown$iv3;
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
                                it -= (long) this.compressor.inputBytesProcessed;
                                this.inputBuffer.skip(this.compressor.inputBytesProcessed);
                                Long.valueOf(outputCursor.resizeBuffer(((long) this.compressor.outputBytesProcessed) + outputSizeBefore));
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
                } else {
                    j = j2;
                    try {
                        ZstdCompressor zstdCompressor2 = this.compressor;
                        byte[] bArr3 = outputCursor.data;
                        Intrinsics.checkNotNull(bArr3);
                        result = zstdCompressor2.compressStream2(bArr3, outputCursor.end, outputCursor.start, OkioZstd.getEmptyByteArray(), 0, 0, mode);
                        Long.valueOf(outputCursor.resizeBuffer(((long) this.compressor.outputBytesProcessed) + outputSizeBefore));
                        if ($this$use$iv != null) {
                            $this$use$iv.close();
                        }
                    } catch (Throwable th6) {
                        t$iv = th6;
                        result = 0;
                        thrown$iv = t$iv;
                        if ($this$use$iv != null) {
                            $this$use$iv.close();
                        }
                    }
                }
            } catch (Throwable th7) {
                t$iv = th7;
                j = j2;
            }
            if (thrown$iv == null) {
                this.sink.emitCompleteSegments();
                String errorName = Zstd.getErrorName(result);
                if (errorName != null) {
                    throw new IOException("zstd compress failed: " + errorName);
                }
                if (mode == 0) {
                    finished = it == j;
                } else {
                    finished = it == j && result == j;
                }
                if (!finished) {
                    j2 = j;
                } else {
                    return;
                }
            } else {
                throw thrown$iv;
            }
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public Timeout getTimeout() {
        return this.sink.getTimeout();
    }
}
