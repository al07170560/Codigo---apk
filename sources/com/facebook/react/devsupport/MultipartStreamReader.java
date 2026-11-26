package com.facebook.react.devsupport;

import com.facebook.common.util.UriUtil;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.DeprecatedUpgrade;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: MultipartStreamReader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J8\u0010\u0019\u001a\u00020\u00132\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/facebook/react/devsupport/MultipartStreamReader;", "", "source", "Lokio/BufferedSource;", "boundary", "", "<init>", "(Lokio/BufferedSource;Ljava/lang/String;)V", "lastProgressEvent", "", "readAllParts", "", "listener", "Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;", "parseHeaders", "", UriUtil.DATA_SCHEME, "Lokio/Buffer;", "emitChunk", "", UriUtil.LOCAL_CONTENT_SCHEME, "chunkLength", "done", "drainFully", "body", "emitProgress", "headers", "contentLength", "isFinal", "ChunkListener", "FixedLengthSource", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MultipartStreamReader {
    private static final String CRLF = "\r\n";
    private final String boundary;
    private long lastProgressEvent;
    private final BufferedSource source;

    /* JADX INFO: compiled from: MultipartStreamReader.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J,\u0010\u000b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;", "", "onChunkComplete", "", "headers", "", "", "body", "Lokio/BufferedSource;", "isLastChunk", "", "onChunkProgress", "loaded", "", "total", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ChunkListener {
        void onChunkComplete(Map<String, String> headers, BufferedSource body, boolean isLastChunk) throws IOException;

        void onChunkProgress(Map<String, String> headers, long loaded, long total) throws IOException;
    }

    public MultipartStreamReader(BufferedSource source, String boundary) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        this.source = source;
        this.boundary = boundary;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb A[SYNTHETIC] */
    public final boolean readAllParts(ChunkListener listener) throws IOException {
        long indexOfDelimiter;
        boolean isCloseDelimiter;
        long j;
        Map<String, String> map;
        long bytesRead;
        boolean isCloseDelimiter2;
        MultipartStreamReader multipartStreamReader = this;
        listener = listener;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ByteString delimiter = ByteString.INSTANCE.m2486deprecated_encodeUtf8("\r\n--" + multipartStreamReader.boundary + "\r\n");
        ByteString closeDelimiter = ByteString.INSTANCE.m2486deprecated_encodeUtf8("\r\n--" + multipartStreamReader.boundary + "--\r\n");
        ByteString headersDelimiter = ByteString.INSTANCE.m2486deprecated_encodeUtf8("\r\n\r\n");
        int bufferLen = 16384;
        long chunkStart = 0;
        Buffer content = new Buffer();
        Map<String, String> map2 = null;
        long currentBodyStartIndexInContent = -1;
        long bytesSeen = 0;
        while (true) {
            long searchStart = (long) Math.max(bytesSeen - ((long) closeDelimiter.m2482deprecated_size()), chunkStart);
            long indexOfDelimiter2 = content.indexOf(delimiter, searchStart);
            if (indexOfDelimiter2 != -1) {
                indexOfDelimiter = indexOfDelimiter2;
                isCloseDelimiter = false;
            } else {
                indexOfDelimiter = content.indexOf(closeDelimiter, searchStart);
                isCloseDelimiter = true;
            }
            delimiter = delimiter;
            closeDelimiter = closeDelimiter;
            if (indexOfDelimiter == -1) {
                long bytesSeen2 = content.getSize();
                if (map2 == null) {
                    long indexOfHeadersDelimiter = content.indexOf(headersDelimiter, searchStart);
                    if (indexOfHeadersDelimiter >= 0) {
                        Buffer headers = new Buffer();
                        content.copyTo(headers, searchStart, indexOfHeadersDelimiter - searchStart);
                        Map<String, String> headers2 = multipartStreamReader.parseHeaders(headers);
                        chunkStart = chunkStart;
                        map2 = headers2;
                        currentBodyStartIndexInContent = indexOfHeadersDelimiter + ((long) headersDelimiter.m2482deprecated_size());
                        j = 0;
                    } else {
                        map = map2;
                        j = 0;
                    }
                    bytesRead = multipartStreamReader.source.read(content, bufferLen);
                    if (bytesRead <= j) {
                        return false;
                    }
                    chunkStart = chunkStart;
                    bytesSeen = bytesSeen2;
                } else {
                    j = 0;
                    long loaded = Math.max(0L, content.getSize() - currentBodyStartIndexInContent);
                    map = map2;
                    multipartStreamReader.emitProgress(map, loaded, false, listener);
                }
                map2 = map;
                bytesRead = multipartStreamReader.source.read(content, bufferLen);
                if (bytesRead <= j) {
                    return false;
                }
                chunkStart = chunkStart;
                bytesSeen = bytesSeen2;
            } else {
                long chunkStart2 = chunkStart;
                Map<String, String> map3 = map2;
                long chunkEnd = indexOfDelimiter;
                long length = chunkEnd - chunkStart2;
                if (chunkStart2 > 0) {
                    if (map3 != null && currentBodyStartIndexInContent >= 0) {
                        long loadedFinal = Math.max(0L, chunkEnd - currentBodyStartIndexInContent);
                        emitProgress(map3, loadedFinal, true, listener);
                    }
                    content.skip(chunkStart2);
                    isCloseDelimiter2 = isCloseDelimiter;
                    emitChunk(content, length, isCloseDelimiter2, listener);
                    currentBodyStartIndexInContent = -1;
                    map2 = null;
                } else {
                    map2 = map3;
                    headersDelimiter = headersDelimiter;
                    bufferLen = bufferLen;
                    isCloseDelimiter2 = isCloseDelimiter;
                    content.skip(chunkEnd);
                }
                if (isCloseDelimiter2) {
                    return true;
                }
                long chunkStart3 = delimiter.m2482deprecated_size();
                bytesSeen = chunkStart3;
                chunkStart = chunkStart3;
                headersDelimiter = headersDelimiter;
                bufferLen = bufferLen;
                multipartStreamReader = this;
            }
        }
    }

    private final Map<String, String> parseHeaders(Buffer data) {
        Collection collectionEmptyList;
        Map headers = new TreeMap(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        String text = data.readUtf8();
        int i = 0;
        List<String> listSplit = new Regex("\r\n").split(text, 0);
        char c = 1;
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (!(listIterator.previous().length() == 0)) {
                    collectionEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
            break;
        }
        Collection $this$toTypedArray$iv = collectionEmptyList;
        String[] lines = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
        int length = lines.length;
        int i2 = 0;
        while (i2 < length) {
            String line = lines[i2];
            int indexOfSeparator = StringsKt.indexOf$default((CharSequence) line, ":", 0, false, 6, (Object) null);
            if (indexOfSeparator == -1) {
                text = text;
                lines = lines;
                c = c;
            } else {
                CharSequence $this$trim$iv = line.substring(i, indexOfSeparator);
                Intrinsics.checkNotNullExpressionValue($this$trim$iv, "substring(...)");
                CharSequence $this$trim$iv$iv = $this$trim$iv;
                int startIndex$iv$iv = 0;
                int endIndex$iv$iv = $this$trim$iv$iv.length() - c;
                boolean startFound$iv$iv = false;
                while (true) {
                    if (startIndex$iv$iv > endIndex$iv$iv) {
                        text = text;
                        c = c;
                        break;
                    }
                    int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : endIndex$iv$iv;
                    c = c;
                    text = text;
                    char c2 = Intrinsics.compare((int) $this$trim$iv$iv.charAt(index$iv$iv), 32) <= 0 ? c : (char) 0;
                    if (startFound$iv$iv) {
                        if (c2 == 0) {
                            break;
                        }
                        endIndex$iv$iv--;
                    } else if (c2 == 0) {
                        startFound$iv$iv = true;
                    } else {
                        startIndex$iv$iv++;
                    }
                }
                String key = $this$trim$iv$iv.subSequence(startIndex$iv$iv, endIndex$iv$iv + 1).toString();
                CharSequence $this$trim$iv2 = line.substring(indexOfSeparator + 1);
                Intrinsics.checkNotNullExpressionValue($this$trim$iv2, "substring(...)");
                CharSequence $this$trim$iv$iv2 = $this$trim$iv2;
                int startIndex$iv$iv2 = 0;
                int endIndex$iv$iv2 = $this$trim$iv$iv2.length() - 1;
                boolean startFound$iv$iv2 = false;
                while (true) {
                    if (startIndex$iv$iv2 > endIndex$iv$iv2) {
                        lines = lines;
                        break;
                    }
                    int index$iv$iv2 = !startFound$iv$iv2 ? startIndex$iv$iv2 : endIndex$iv$iv2;
                    lines = lines;
                    char it = Intrinsics.compare((int) $this$trim$iv$iv2.charAt(index$iv$iv2), 32) <= 0 ? c : (char) 0;
                    if (startFound$iv$iv2) {
                        if (it == 0) {
                            break;
                        }
                        endIndex$iv$iv2--;
                    } else if (it == 0) {
                        startFound$iv$iv2 = true;
                    } else {
                        startIndex$iv$iv2++;
                    }
                }
                String value = $this$trim$iv$iv2.subSequence(startIndex$iv$iv2, endIndex$iv$iv2 + 1).toString();
                headers.put(key, value);
            }
            i2++;
            c = c;
            lines = lines;
            text = text;
            i = 0;
        }
        return headers;
    }

    private final void emitChunk(Buffer content, long chunkLength, boolean done, ChunkListener listener) throws IOException {
        ByteString marker = ByteString.INSTANCE.m2486deprecated_encodeUtf8("\r\n\r\n");
        long indexOfMarker = content.indexOf(marker, 0L);
        if (indexOfMarker == -1 || indexOfMarker >= chunkLength) {
            BufferedSource body = DeprecatedUpgrade.getOkio().buffer(new FixedLengthSource(content, chunkLength));
            try {
                listener.onChunkComplete(MapsKt.emptyMap(), body, done);
                return;
            } finally {
                drainFully(body);
            }
        }
        Buffer headersBuf = new Buffer();
        content.read(headersBuf, indexOfMarker);
        content.skip(marker.m2482deprecated_size());
        Map<String, String> headers = parseHeaders(headersBuf);
        long maxBodyLength = (chunkLength - indexOfMarker) - ((long) marker.m2482deprecated_size());
        BufferedSource body2 = DeprecatedUpgrade.getOkio().buffer(new FixedLengthSource(content, maxBodyLength));
        try {
            listener.onChunkComplete(headers, body2, done);
        } finally {
            drainFully(body2);
        }
    }

    private final void drainFully(BufferedSource body) {
        Buffer tmp = new Buffer();
        while (true) {
            try {
                long r = body.read(tmp, 8192L);
                if (r != -1) {
                    tmp.clear();
                } else {
                    return;
                }
            } catch (IOException e) {
                return;
            }
        }
    }

    /* JADX INFO: compiled from: MultipartStreamReader.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/devsupport/MultipartStreamReader$FixedLengthSource;", "Lokio/Source;", "upstream", "Lokio/Buffer;", "remaining", "", "<init>", "(Lokio/Buffer;J)V", "read", "sink", "byteCount", "timeout", "Lokio/Timeout;", "close", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class FixedLengthSource implements Source {
        private long remaining;
        private final Buffer upstream;

        public FixedLengthSource(Buffer upstream, long remaining) {
            Intrinsics.checkNotNullParameter(upstream, "upstream");
            this.upstream = upstream;
            this.remaining = remaining;
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount == 0) {
                return 0L;
            }
            if (this.remaining == 0) {
                return -1L;
            }
            long toRead = Math.min(byteCount, this.remaining);
            long read = this.upstream.read(sink, toRead);
            if (read == -1) {
                return -1L;
            }
            this.remaining -= read;
            return read;
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: timeout */
        public Timeout getTimeout() {
            return Timeout.NONE;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    private final void emitProgress(Map<String, String> headers, long contentLength, boolean isFinal, ChunkListener listener) throws IOException {
        if (listener != null && headers != null) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - this.lastProgressEvent > 16 || isFinal) {
                this.lastProgressEvent = currentTime;
                long headersContentLength = Long.parseLong(headers.getOrDefault("Content-Length", "0"));
                listener.onChunkProgress(headers, contentLength, headersContentLength);
            }
        }
    }
}
