package expo.modules.fetch;

import com.squareup.zstd.okio.OkioZstd;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import org.brotli.dec.BrotliInputStream;

/* JADX INFO: compiled from: TransparentCompressionInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lexpo/modules/fetch/TransparentCompressionInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "uncompress", "response", "uncompress$expo_debug", "expo_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TransparentCompressionInterceptor implements Interceptor {
    public static final TransparentCompressionInterceptor INSTANCE = new TransparentCompressionInterceptor();

    private TransparentCompressionInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request requestBuild;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (request.header("Accept-Encoding") == null) {
            requestBuild = request.newBuilder().header("Accept-Encoding", "zstd, br, gzip").build();
        } else {
            requestBuild = request;
        }
        return uncompress$expo_debug(chain.proceed(requestBuild));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Response uncompress$expo_debug(Response response) {
        ResponseBody body;
        String encoding;
        BufferedSource decompressedSource;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!HttpHeaders.promisesBody(response) || (body = response.body()) == null || (encoding = Response.header$default(response, "Content-Encoding", null, 2, null)) == null) {
            return response;
        }
        String lowerCase = encoding.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "br":
                decompressedSource = Okio.buffer(Okio.source(new BrotliInputStream(body.getSource().inputStream())));
                return response.newBuilder().removeHeader("Content-Encoding").removeHeader("Content-Length").body(ResponseBody.INSTANCE.create(decompressedSource, body.get$contentType(), -1L)).build();
            case "gzip":
                decompressedSource = Okio.buffer(new GzipSource(body.getSource()));
                return response.newBuilder().removeHeader("Content-Encoding").removeHeader("Content-Length").body(ResponseBody.INSTANCE.create(decompressedSource, body.get$contentType(), -1L)).build();
            case "zstd":
                decompressedSource = Okio.buffer(OkioZstd.zstdDecompress(body.getSource()));
                return response.newBuilder().removeHeader("Content-Encoding").removeHeader("Content-Length").body(ResponseBody.INSTANCE.create(decompressedSource, body.get$contentType(), -1L)).build();
            default:
                if (lowerCase.equals("br")) {
                    decompressedSource = Okio.buffer(Okio.source(new BrotliInputStream(body.getSource().inputStream())));
                    return response.newBuilder().removeHeader("Content-Encoding").removeHeader("Content-Length").body(ResponseBody.INSTANCE.create(decompressedSource, body.get$contentType(), -1L)).build();
                }
                return response;
        }
    }
}
