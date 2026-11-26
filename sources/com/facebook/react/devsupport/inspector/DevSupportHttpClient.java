package com.facebook.react.devsupport.inspector;

import com.facebook.common.util.UriUtil;
import com.facebook.react.modules.network.OkHttpClientProvider;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: DevSupportHttpClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/devsupport/inspector/DevSupportHttpClient;", "", "<init>", "()V", "MAX_CONCURRENT_REQUESTS", "", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient$ReactAndroid", "()Lokhttp3/OkHttpClient;", "websocketClient", "getWebsocketClient$ReactAndroid", "httpScheme", "", "host", "httpScheme$ReactAndroid", "wsScheme", "wsScheme$ReactAndroid", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DevSupportHttpClient {
    public static final DevSupportHttpClient INSTANCE = new DevSupportHttpClient();
    private static final int MAX_CONCURRENT_REQUESTS = 32;
    private static final OkHttpClient httpClient;
    private static final OkHttpClient websocketClient;

    private DevSupportHttpClient() {
    }

    public final OkHttpClient getHttpClient$ReactAndroid() {
        return httpClient;
    }

    static {
        OkHttpClient.Builder builderNewBuilder = OkHttpClientProvider.getOkHttpClient().newBuilder();
        Dispatcher $this$httpClient_u24lambda_u240 = new Dispatcher();
        $this$httpClient_u24lambda_u240.setMaxRequests(32);
        $this$httpClient_u24lambda_u240.setMaxRequestsPerHost(32);
        httpClient = builderNewBuilder.dispatcher($this$httpClient_u24lambda_u240).connectionPool(new ConnectionPool()).connectTimeout(5L, TimeUnit.SECONDS).writeTimeout(0L, TimeUnit.MILLISECONDS).readTimeout(0L, TimeUnit.MINUTES).build();
        websocketClient = httpClient.newBuilder().connectTimeout(10L, TimeUnit.SECONDS).writeTimeout(10L, TimeUnit.SECONDS).build();
    }

    public final OkHttpClient getWebsocketClient$ReactAndroid() {
        return websocketClient;
    }

    public final String httpScheme$ReactAndroid(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return StringsKt.endsWith$default(host, ":443", false, 2, (Object) null) ? UriUtil.HTTPS_SCHEME : UriUtil.HTTP_SCHEME;
    }

    public final String wsScheme$ReactAndroid(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return StringsKt.endsWith$default(host, ":443", false, 2, (Object) null) ? "wss" : "ws";
    }
}
