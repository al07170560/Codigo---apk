package expo.modules.kotlin.devtools;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: ExpoNetworkInspectOkHttpInterceptors.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000e"}, d2 = {"TAG", "", "delegate", "Lexpo/modules/kotlin/devtools/ExpoNetworkInspectOkHttpInterceptorsDelegate;", "getDelegate", "()Lexpo/modules/kotlin/devtools/ExpoNetworkInspectOkHttpInterceptorsDelegate;", "peekResponseBody", "Lokhttp3/ResponseBody;", "response", "Lokhttp3/Response;", "byteCount", "", "shouldParseBody", "", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ExpoNetworkInspectOkHttpInterceptorsKt {
    private static final String TAG = "ExpoNetworkInspector";
    private static final ExpoNetworkInspectOkHttpInterceptorsDelegate delegate = ExpoRequestCdpInterceptor.INSTANCE;

    public static final ExpoNetworkInspectOkHttpInterceptorsDelegate getDelegate() {
        return delegate;
    }

    public static /* synthetic */ ResponseBody peekResponseBody$default(Response response, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1048576;
        }
        return peekResponseBody(response, j);
    }

    public static final ResponseBody peekResponseBody(Response response, long byteCount) throws IOException {
        BufferedSource $this$peekResponseBody_u24lambda_u240;
        Intrinsics.checkNotNullParameter(response, "response");
        ResponseBody body = response.body();
        if (body == null) {
            return null;
        }
        BufferedSource peeked = body.getSource().peek();
        try {
            if (peeked.request(1 + byteCount)) {
                return null;
            }
        } catch (IOException e) {
        }
        String encoding = Response.header$default(response, "Content-Encoding", null, 2, null);
        if (StringsKt.equals(encoding, "gzip", true)) {
            $this$peekResponseBody_u24lambda_u240 = Okio.buffer(new GzipSource(peeked));
            $this$peekResponseBody_u24lambda_u240.request(byteCount);
        } else {
            $this$peekResponseBody_u24lambda_u240 = peeked;
        }
        Buffer buffer = new Buffer();
        buffer.write((Source) $this$peekResponseBody_u24lambda_u240, Math.min(byteCount, $this$peekResponseBody_u24lambda_u240.getBuffer().size()));
        return ResponseBody.INSTANCE.create(buffer, body.get$contentType(), buffer.size());
    }

    public static final boolean shouldParseBody(Response response) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(response, "response");
        Iterable skipContentTypes = CollectionsKt.listOf((Object[]) new String[]{"text/event-stream", "text/x-component", "audio", "video"});
        String contentType = Response.header$default(response, "Content-Type", null, 2, null);
        if (contentType == null) {
            contentType = "";
        }
        Iterable $this$any$iv = skipContentTypes;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (StringsKt.startsWith$default(contentType, it2, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        String strHeader = response.request().header("Accept");
        String requestAccept = strHeader != null ? strHeader : "";
        Iterable $this$any$iv2 = skipContentTypes;
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv2 = it3.next();
                String it4 = (String) element$iv2;
                if (StringsKt.startsWith$default(requestAccept, it4, false, 2, (Object) null)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return false;
        }
        String transferEncoding = Response.header$default(response, "Transfer-Encoding", null, 2, null);
        if (StringsKt.equals("chunked", transferEncoding, true)) {
            return false;
        }
        String strHeader$default = Response.header$default(response, "Content-Length", null, 2, null);
        long contentLength = strHeader$default != null ? Long.parseLong(strHeader$default) : -1L;
        return contentLength < 1 || contentLength <= 1048576;
    }
}
