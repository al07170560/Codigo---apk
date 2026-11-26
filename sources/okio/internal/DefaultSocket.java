package okio.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Socket;
import okio.Source;

/* JADX INFO: compiled from: DefaultSocket.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lokio/internal/DefaultSocket;", "Lokio/Socket;", "socket", "Ljava/net/Socket;", "<init>", "(Ljava/net/Socket;)V", "getSocket", "()Ljava/net/Socket;", "closeBits", "Ljava/util/concurrent/atomic/AtomicInteger;", "source", "Lokio/Source;", "getSource", "()Lokio/Source;", "sink", "Lokio/Sink;", "getSink", "()Lokio/Sink;", "cancel", "", "toString", "", "SocketSink", "SocketSource", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultSocket implements Socket {
    private AtomicInteger closeBits;
    private final Sink sink;
    private final java.net.Socket socket;
    private final Source source;

    public DefaultSocket(java.net.Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.socket = socket;
        this.closeBits = new AtomicInteger();
        this.source = new source();
        this.sink = new sink();
    }

    public final java.net.Socket getSocket() {
        return this.socket;
    }

    @Override // okio.Socket
    public Source getSource() {
        return this.source;
    }

    @Override // okio.Socket
    public Sink getSink() {
        return this.sink;
    }

    @Override // okio.Socket
    public void cancel() throws IOException {
        this.socket.close();
    }

    public String toString() {
        String string = this.socket.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: okio.internal.DefaultSocket$SocketSink, reason: from toString */
    /* JADX INFO: compiled from: DefaultSocket.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lokio/internal/DefaultSocket$SocketSink;", "Lokio/Sink;", "<init>", "(Lokio/internal/DefaultSocket;)V", "outputStream", "Ljava/io/OutputStream;", "kotlin.jvm.PlatformType", "timeout", "Lokio/internal/SocketAsyncTimeout;", "write", "", "source", "Lokio/Buffer;", "byteCount", "", "flush", "close", "toString", "", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class sink implements Sink {
        private final OutputStream outputStream;
        private final SocketAsyncTimeout timeout;

        public sink() {
            this.outputStream = DefaultSocket.this.getSocket().getOutputStream();
            this.timeout = new SocketAsyncTimeout(DefaultSocket.this.getSocket());
        }

        @Override // okio.Sink
        public void write(Buffer source, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            SegmentedByteString.checkOffsetAndCount(source.size(), 0L, byteCount);
            while (byteCount > 0) {
                this.timeout.throwIfReached();
                Segment head = source.head;
                Intrinsics.checkNotNull(head);
                int b$iv = head.limit - head.pos;
                long a$iv = byteCount;
                int toCopy = (int) Math.min(a$iv, b$iv);
                AsyncTimeout this_$iv = this.timeout;
                this_$iv.enter();
                try {
                    try {
                        this.outputStream.write(head.data, head.pos, toCopy);
                        Unit unit = Unit.INSTANCE;
                        boolean timedOut$iv = this_$iv.exit();
                        if (!timedOut$iv) {
                            head.pos += toCopy;
                            byteCount -= (long) toCopy;
                            source.setSize$okio(source.size() - ((long) toCopy));
                            if (head.pos == head.limit) {
                                source.head = head.pop();
                                SegmentPool.recycle(head);
                            }
                        } else {
                            throw this_$iv.access$newTimeoutException(null);
                        }
                    } catch (IOException e$iv) {
                        if (!this_$iv.exit()) {
                            throw e$iv;
                        }
                        throw this_$iv.access$newTimeoutException(e$iv);
                    }
                } catch (Throwable th) {
                    boolean timedOut$iv2 = this_$iv.exit();
                    if (timedOut$iv2 && 0 != 0) {
                        throw this_$iv.access$newTimeoutException(null);
                    }
                    throw th;
                }
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            AsyncTimeout this_$iv = this.timeout;
            this_$iv.enter();
            try {
                try {
                    this.outputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    boolean timedOut$iv = this_$iv.exit();
                    if (!timedOut$iv) {
                    } else {
                        throw this_$iv.access$newTimeoutException(null);
                    }
                } catch (IOException e$iv) {
                    if (!this_$iv.exit()) {
                        throw e$iv;
                    }
                    throw this_$iv.access$newTimeoutException(e$iv);
                }
            } catch (Throwable th) {
                boolean timedOut$iv2 = this_$iv.exit();
                if (timedOut$iv2 && 0 != 0) {
                    throw this_$iv.access$newTimeoutException(null);
                }
                throw th;
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            AsyncTimeout this_$iv = this.timeout;
            DefaultSocket defaultSocket = DefaultSocket.this;
            this_$iv.enter();
            try {
                try {
                    switch (_AtomicKt.setBitsOrZero(defaultSocket.closeBits, 1)) {
                        case 0:
                            this_$iv.exit();
                            return;
                        case 3:
                            defaultSocket.getSocket().close();
                            break;
                        default:
                            if (!defaultSocket.getSocket().isClosed() && !defaultSocket.getSocket().isOutputShutdown()) {
                                this.outputStream.flush();
                                defaultSocket.getSocket().shutdownOutput();
                                break;
                            }
                            this_$iv.exit();
                            return;
                    }
                    Unit unit = Unit.INSTANCE;
                    boolean timedOut$iv = this_$iv.exit();
                    if (timedOut$iv) {
                        throw this_$iv.access$newTimeoutException(null);
                    }
                } catch (IOException e$iv) {
                    if (!this_$iv.exit()) {
                        throw e$iv;
                    }
                    throw this_$iv.access$newTimeoutException(e$iv);
                }
            } catch (Throwable th) {
                boolean timedOut$iv2 = this_$iv.exit();
                if (timedOut$iv2 && 0 != 0) {
                    throw this_$iv.access$newTimeoutException(null);
                }
                throw th;
            }
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: timeout, reason: from getter */
        public SocketAsyncTimeout getTimeout() {
            return this.timeout;
        }

        public String toString() {
            return "sink(" + DefaultSocket.this.getSocket() + ')';
        }
    }

    /* JADX INFO: renamed from: okio.internal.DefaultSocket$SocketSource, reason: from toString */
    /* JADX INFO: compiled from: DefaultSocket.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lokio/internal/DefaultSocket$SocketSource;", "Lokio/Source;", "<init>", "(Lokio/internal/DefaultSocket;)V", "inputStream", "Ljava/io/InputStream;", "kotlin.jvm.PlatformType", "timeout", "Lokio/internal/SocketAsyncTimeout;", "read", "", "sink", "Lokio/Buffer;", "byteCount", "close", "", "toString", "", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class source implements Source {
        private final InputStream inputStream;
        private final SocketAsyncTimeout timeout;

        public source() {
            this.inputStream = DefaultSocket.this.getSocket().getInputStream();
            this.timeout = new SocketAsyncTimeout(DefaultSocket.this.getSocket());
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount == 0) {
                return 0L;
            }
            if (!(byteCount >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            this.timeout.throwIfReached();
            Segment tail = sink.writableSegment$okio(1);
            int b$iv = 8192 - tail.limit;
            int b$iv2 = (int) Math.min(byteCount, b$iv);
            try {
                AsyncTimeout this_$iv = this.timeout;
                this_$iv.enter();
                try {
                    try {
                        int bytesRead = this.inputStream.read(tail.data, tail.limit, b$iv2);
                        boolean timedOut$iv = this_$iv.exit();
                        if (timedOut$iv) {
                            throw this_$iv.access$newTimeoutException(null);
                        }
                        if (bytesRead != -1) {
                            tail.limit += bytesRead;
                            sink.setSize$okio(sink.size() + ((long) bytesRead));
                            return bytesRead;
                        }
                        if (tail.pos != tail.limit) {
                            return -1L;
                        }
                        sink.head = tail.pop();
                        SegmentPool.recycle(tail);
                        return -1L;
                    } catch (IOException e$iv) {
                        if (this_$iv.exit()) {
                            throw this_$iv.access$newTimeoutException(e$iv);
                        }
                        throw e$iv;
                    }
                } catch (Throwable th) {
                    boolean timedOut$iv2 = this_$iv.exit();
                    if (!timedOut$iv2 || 0 == 0) {
                        throw th;
                    }
                    throw this_$iv.access$newTimeoutException(null);
                }
            } catch (AssertionError e) {
                if (_JavaIoKt.isAndroidGetsocknameError(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            AsyncTimeout this_$iv = this.timeout;
            DefaultSocket defaultSocket = DefaultSocket.this;
            this_$iv.enter();
            try {
                try {
                    switch (_AtomicKt.setBitsOrZero(defaultSocket.closeBits, 2)) {
                        case 0:
                            this_$iv.exit();
                            return;
                        case 3:
                            defaultSocket.getSocket().close();
                            break;
                        default:
                            if (!defaultSocket.getSocket().isClosed() && !defaultSocket.getSocket().isInputShutdown()) {
                                defaultSocket.getSocket().shutdownInput();
                                break;
                            }
                            this_$iv.exit();
                            return;
                    }
                    Unit unit = Unit.INSTANCE;
                    boolean timedOut$iv = this_$iv.exit();
                    if (timedOut$iv) {
                        throw this_$iv.access$newTimeoutException(null);
                    }
                } catch (IOException e$iv) {
                    if (!this_$iv.exit()) {
                        throw e$iv;
                    }
                    throw this_$iv.access$newTimeoutException(e$iv);
                }
            } catch (Throwable th) {
                boolean timedOut$iv2 = this_$iv.exit();
                if (timedOut$iv2 && 0 != 0) {
                    throw this_$iv.access$newTimeoutException(null);
                }
                throw th;
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: timeout, reason: from getter */
        public SocketAsyncTimeout getTimeout() {
            return this.timeout;
        }

        public String toString() {
            return "source(" + DefaultSocket.this.getSocket() + ')';
        }
    }
}
