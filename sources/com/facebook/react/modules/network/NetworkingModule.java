package com.facebook.react.modules.network;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Base64;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.facebook.common.logging.FLog;
import com.facebook.common.util.UriUtil;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.common.network.OkHttpCallUtil;
import com.facebook.react.module.annotations.ReactModule;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.JavaNetCookieJar;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.ByteString;
import okio.DeprecatedUpgrade;
import okio.GzipSource;

/* JADX INFO: compiled from: NetworkingModule.kt */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "Networking")
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0006\b\u0007\u0018\u0000 u2\u00020\u0001:\u0005qrstuB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\u0011J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\u0015\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001dH\u0000¢\u0006\u0002\b'J\u0015\u0010(\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001bH\u0000¢\u0006\u0002\b)J\u0015\u0010*\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001fH\u0000¢\u0006\u0002\b+J\u0015\u0010,\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001dH\u0000¢\u0006\u0002\b-J\u0015\u0010.\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001bH\u0000¢\u0006\u0002\b/J\u0015\u00100\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001fH\u0000¢\u0006\u0002\b1J\u0012\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u000104H\u0002JT\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u00103\u001a\u0004\u0018\u0001042\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020!2\u0006\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020!H\u0016JV\u0010@\u001a\u00020#2\u0006\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u0010A\u001a\u00020\u00182\b\u0010:\u001a\u0004\u0018\u00010;2\b\u00103\u001a\u0004\u0018\u0001042\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020!2\u0006\u0010B\u001a\u00020\u00182\u0006\u0010?\u001a\u00020!H\u0007J^\u0010C\u001a\u00020#2\u0006\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u0010A\u001a\u00020\u00182\b\u0010:\u001a\u0004\u0018\u00010;2\b\u00103\u001a\u0004\u0018\u0001042\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020!2\u0006\u0010B\u001a\u00020\u00182\u0006\u0010?\u001a\u00020!2\u0006\u0010D\u001a\u00020\u0005H\u0002J\u001c\u0010E\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010A\u001a\u00020\u0018H\u0002J \u0010H\u001a\u00020#2\u0006\u0010A\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00052\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u00020#2\u0006\u0010A\u001a\u00020\u0018H\u0002J\u0010\u0010L\u001a\u00020#2\u0006\u0010A\u001a\u00020\u0018H\u0002J\b\u0010M\u001a\u00020#H\u0002J\u0010\u0010N\u001a\u00020#2\u0006\u00108\u001a\u000209H\u0016J\u0010\u0010O\u001a\u00020#2\u0006\u0010A\u001a\u00020\u0018H\u0002J\u0010\u0010P\u001a\u00020#2\u0006\u0010Q\u001a\u00020RH\u0017J\u0012\u0010S\u001a\u00020#2\b\u0010T\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010U\u001a\u00020#2\u0006\u0010V\u001a\u000209H\u0016J*\u0010W\u001a\u0004\u0018\u00010X2\u0006\u0010Y\u001a\u00020;2\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u0005H\u0002J\u001e\u0010[\u001a\u0004\u0018\u00010\\2\b\u0010]\u001a\u0004\u0018\u00010;2\b\u0010^\u001a\u0004\u0018\u000104H\u0002J\u000f\u0010_\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\b`J\u0012\u0010a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020bH\u0002J7\u0010c\u001a\u0004\u0018\u00010\u00052\b\u0010d\u001a\u0004\u0018\u00010e2\b\u0010f\u001a\u0004\u0018\u00010\u00052\b\u0010g\u001a\u0004\u0018\u00010h2\b\u0010i\u001a\u0004\u0018\u00010jH\u0001¢\u0006\u0002\bkJ\u0012\u0010l\u001a\u00020\u00052\b\u0010m\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010n\u001a\u00020!2\u0006\u0010o\u001a\u00020pH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006v"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "defaultUserAgent", "", "client", "Lokhttp3/OkHttpClient;", "networkInterceptorCreators", "", "Lcom/facebook/react/modules/network/NetworkInterceptorCreator;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;)V", "context", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "cookieHandler", "Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "cookieJarContainer", "Lcom/facebook/react/modules/network/CookieJarContainer;", "requestIds", "", "", "requestBodyHandlers", "", "Lcom/facebook/react/modules/network/NetworkingModule$RequestBodyHandler;", "uriHandlers", "Lcom/facebook/react/modules/network/NetworkingModule$UriHandler;", "responseHandlers", "Lcom/facebook/react/modules/network/NetworkingModule$ResponseHandler;", "shuttingDown", "", "initialize", "", "invalidate", "addUriHandler", "handler", "addUriHandler$ReactAndroid", "addRequestBodyHandler", "addRequestBodyHandler$ReactAndroid", "addResponseHandler", "addResponseHandler$ReactAndroid", "removeUriHandler", "removeUriHandler$ReactAndroid", "removeRequestBodyHandler", "removeRequestBodyHandler$ReactAndroid", "removeResponseHandler", "removeResponseHandler$ReactAndroid", "extractOrGenerateDevToolsRequestId", UriUtil.DATA_SCHEME, "Lcom/facebook/react/bridge/ReadableMap;", "sendRequest", "method", "url", "requestIdAsDouble", "", "headers", "Lcom/facebook/react/bridge/ReadableArray;", "responseType", "useIncrementalUpdates", "timeoutAsDouble", "withCredentials", "sendRequestInternal", "requestId", "timeout", "sendRequestInternalReal", NetworkingModule.REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID, "wrapRequestBodyWithProgressEmitter", "Lokhttp3/RequestBody;", "requestBody", "readWithProgress", "responseBody", "Lokhttp3/ResponseBody;", "addRequest", "removeRequest", "cancelAllRequests", "abortRequest", "cancelRequest", "clearCookies", "callback", "Lcom/facebook/react/bridge/Callback;", "addListener", "eventName", "removeListeners", "count", "constructMultipartBody", "Lokhttp3/MultipartBody$Builder;", "body", "contentType", "extractHeaders", "Lokhttp3/Headers;", "headersArray", "requestData", "getDefaultUserAgentForTest", "getDefaultUserAgentForTest$ReactAndroid", "createDefaultUserAgent", "Landroid/content/Context;", "createDefaultUserAgentInternal", "pm", "Landroid/content/pm/PackageManager;", "packageName", "packageInfo", "Landroid/content/pm/PackageInfo;", "appInfo", "Landroid/content/pm/ApplicationInfo;", "createDefaultUserAgentInternal$ReactAndroid", "sanitizeToUserAgentToken", "value", "isUserAgentTokenChar", "c", "", "UriHandler", "RequestBodyHandler", "ResponseHandler", "CustomClientBuilder", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID = "devToolsRequestId";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static com.facebook.react.modules.network.CustomClientBuilder customClientBuilder;
    private final OkHttpClient client;
    private final ForwardingCookieHandler cookieHandler;
    private CookieJarContainer cookieJarContainer;
    private final String defaultUserAgent;
    private final List<RequestBodyHandler> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<ResponseHandler> responseHandlers;
    private boolean shuttingDown;
    private final List<UriHandler> uriHandlers;

    /* JADX INFO: compiled from: NetworkingModule.kt */
    @Deprecated(message = "To be removed in a future release. See\n        https://github.com/facebook/react-native/pull/37798#pullrequestreview-1518338914")
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$CustomClientBuilder;", "Lcom/facebook/react/modules/network/CustomClientBuilder;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CustomClientBuilder extends com.facebook.react.modules.network.CustomClientBuilder {
    }

    /* JADX INFO: compiled from: NetworkingModule.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$RequestBodyHandler;", "", "supports", "", "map", "Lcom/facebook/react/bridge/ReadableMap;", "toRequestBody", "Lokhttp3/RequestBody;", "contentType", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RequestBodyHandler {
        boolean supports(ReadableMap map);

        RequestBody toRequestBody(ReadableMap map, String contentType);
    }

    /* JADX INFO: compiled from: NetworkingModule.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$ResponseHandler;", "", "supports", "", "responseType", "", "toResponseData", "Lcom/facebook/react/bridge/WritableMap;", UriUtil.DATA_SCHEME, "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ResponseHandler {
        boolean supports(String responseType);

        WritableMap toResponseData(byte[] data) throws IOException;
    }

    /* JADX INFO: compiled from: NetworkingModule.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$UriHandler;", "", "supports", "", NetworkingModule.REQUEST_BODY_KEY_URI, "Landroid/net/Uri;", "responseType", "", "fetch", "Lkotlin/Pair;", "Lcom/facebook/react/bridge/WritableMap;", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UriHandler {
        Pair<WritableMap, byte[]> fetch(Uri uri) throws IOException;

        boolean supports(Uri uri, String responseType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactContext, String defaultUserAgent, OkHttpClient client, List<? extends NetworkInterceptorCreator> list) {
        CookieJarContainer cookieJarContainer;
        String resolvedUserAgent;
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(client, "client");
        this.cookieHandler = new ForwardingCookieHandler();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        OkHttpClient resolvedClient = client;
        if (list != null) {
            OkHttpClient.Builder clientBuilder = client.newBuilder();
            for (NetworkInterceptorCreator networkInterceptorCreator : list) {
                clientBuilder.addNetworkInterceptor(networkInterceptorCreator.create());
            }
            resolvedClient = clientBuilder.build();
        }
        this.client = resolvedClient;
        CookieJar cookieJar = resolvedClient.getCookieJar();
        if (cookieJar instanceof CookieJarContainer) {
            cookieJarContainer = (CookieJarContainer) cookieJar;
        } else {
            cookieJarContainer = null;
        }
        this.cookieJarContainer = cookieJarContainer;
        if (defaultUserAgent == null) {
            ReactApplicationContext applicationContext = reactContext.getApplicationContext();
            resolvedUserAgent = createDefaultUserAgent(applicationContext == null ? reactContext : applicationContext);
        } else {
            resolvedUserAgent = defaultUserAgent;
        }
        this.defaultUserAgent = resolvedUserAgent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext context, String defaultUserAgent, OkHttpClient client) {
        this(context, defaultUserAgent, client, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(client, "client");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(context, null, OkHttpClientProvider.createClient(applicationContext), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, List<? extends NetworkInterceptorCreator> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(context, null, OkHttpClientProvider.createClient(applicationContext), list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, String defaultUserAgent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(context, defaultUserAgent, OkHttpClientProvider.createClient(applicationContext), null);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        CookieJarContainer cookieJarContainer = this.cookieJarContainer;
        if (cookieJarContainer != null) {
            cookieJarContainer.setCookieJar(new JavaNetCookieJar(this.cookieHandler));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.destroy();
        CookieJarContainer cookieJarContainer = this.cookieJarContainer;
        if (cookieJarContainer != null) {
            cookieJarContainer.removeCookieJar();
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    public final void addUriHandler$ReactAndroid(UriHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.uriHandlers.add(handler);
    }

    public final void addRequestBodyHandler$ReactAndroid(RequestBodyHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid(ResponseHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.responseHandlers.add(handler);
    }

    public final void removeUriHandler$ReactAndroid(UriHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.uriHandlers.remove(handler);
    }

    public final void removeRequestBodyHandler$ReactAndroid(RequestBodyHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid(ResponseHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.responseHandlers.remove(handler);
    }

    private final String extractOrGenerateDevToolsRequestId(ReadableMap data) {
        String string;
        if (data != null && data.hasKey(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) && data.getType(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) == ReadableType.String) {
            string = data.getString(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID);
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String method, String url, double requestIdAsDouble, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        int requestId = (int) requestIdAsDouble;
        int timeout = (int) timeoutAsDouble;
        String devToolsRequestId = extractOrGenerateDevToolsRequestId(data);
        try {
            sendRequestInternalReal(method, url, requestId, headers, data, responseType, useIncrementalUpdates, timeout, withCredentials, devToolsRequestId);
        } catch (Throwable th) {
            FLog.e("Networking", "Failed to send url request: " + url, th);
            NetworkEventUtil.onRequestError(getReactApplicationContextIfActiveOrWarn(), requestId, devToolsRequestId, th.getMessage(), th);
        }
    }

    @Deprecated(message = "sendRequestInternal is internal and will be made private in a future release.")
    public final void sendRequestInternal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials) throws IOException {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        sendRequestInternalReal(method, url, requestId, headers, data, responseType, useIncrementalUpdates, timeout, withCredentials, extractOrGenerateDevToolsRequestId(data));
    }

    /* JADX WARN: Code duplicated, block: B:141:0x034d  */
    /* JADX WARN: Code duplicated, block: B:145:0x035d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0362  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final void sendRequestInternalReal(String method, String url, final int requestId, ReadableArray headers, ReadableMap data, final String responseType, final boolean useIncrementalUpdates, int timeout, boolean withCredentials, final String devToolsRequestId) throws IOException {
        int i;
        String str;
        ReactApplicationContext reactApplicationContext;
        RequestBodyHandler curHandler;
        String requestBodyPreview;
        RequestBody requestBody;
        Request request;
        RequestBody body;
        long jContentLength;
        Charset charset;
        String str2;
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(url);
            for (UriHandler handler : this.uriHandlers) {
                try {
                    Intrinsics.checkNotNull(uri);
                    if (handler.supports(uri, responseType)) {
                        Pair<WritableMap, byte[]> pairFetch = handler.fetch(uri);
                        WritableMap res = pairFetch.component1();
                        byte[] rawBody = pairFetch.component2();
                        byte[] bytes = res.toString().getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        int encodedDataLength = bytes.length;
                        try {
                            NetworkEventUtil.onResponseReceived(reactApplicationContext2, requestId, devToolsRequestId, url, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, MapsKt.emptyMap(), encodedDataLength);
                            ReactApplicationContext reactApplicationContext3 = reactApplicationContext2;
                            i = requestId;
                            try {
                                NetworkEventUtil.onDataReceived(reactApplicationContext3, i, devToolsRequestId, res, rawBody);
                                NetworkEventUtil.onRequestSuccess(reactApplicationContext3, i, devToolsRequestId, encodedDataLength);
                                return;
                            } catch (IOException e) {
                                e = e;
                                str = devToolsRequestId;
                                reactApplicationContext = reactApplicationContext3;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            str2 = devToolsRequestId;
                            i = requestId;
                            str = str2;
                            reactApplicationContext = reactApplicationContext2;
                        }
                    } else {
                        reactApplicationContext2 = reactApplicationContext2;
                    }
                } catch (IOException e3) {
                    e = e3;
                    i = requestId;
                    str2 = devToolsRequestId;
                }
                str = str2;
                reactApplicationContext = reactApplicationContext2;
                NetworkEventUtil.onRequestError(reactApplicationContext, i, str, e.getMessage(), e);
                return;
            }
            final ReactApplicationContext reactApplicationContext4 = reactApplicationContext2;
            try {
                Request.Builder requestBuilder = new Request.Builder().url(url == null ? "" : url);
                if (requestId != 0) {
                    requestBuilder.tag(Integer.valueOf(requestId));
                }
                OkHttpClient.Builder clientBuilder = this.client.newBuilder();
                INSTANCE.applyCustomBuilder(clientBuilder);
                if (!withCredentials) {
                    clientBuilder.cookieJar(CookieJar.NO_COOKIES);
                }
                if (useIncrementalUpdates) {
                    clientBuilder.addNetworkInterceptor(new Interceptor() { // from class: com.facebook.react.modules.network.NetworkingModule$sendRequestInternalReal$$inlined$-addNetworkInterceptor$1
                        @Override // okhttp3.Interceptor
                        public final Response intercept(Interceptor.Chain chain) throws IOException {
                            Intrinsics.checkNotNullParameter(chain, "chain");
                            Response originalResponse = chain.proceed(chain.request());
                            ResponseBody originalResponseBody = originalResponse.getBody();
                            if (originalResponseBody == null) {
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            final String str3 = responseType;
                            final ReactApplicationContext reactApplicationContext5 = reactApplicationContext4;
                            final int i2 = requestId;
                            ProgressResponseBody responseBody = new ProgressResponseBody(originalResponseBody, new ProgressListener() { // from class: com.facebook.react.modules.network.NetworkingModule$sendRequestInternalReal$1$responseBody$1
                                private long last = System.nanoTime();

                                public final long getLast() {
                                    return this.last;
                                }

                                public final void setLast(long j) {
                                    this.last = j;
                                }

                                @Override // com.facebook.react.modules.network.ProgressListener
                                public void onProgress(long bytesWritten, long contentLength, boolean done) {
                                    long now = System.nanoTime();
                                    if ((!done && !NetworkingModule.INSTANCE.shouldDispatch(now, this.last)) || Intrinsics.areEqual(str3, "text")) {
                                        return;
                                    }
                                    NetworkEventUtil.onDataReceivedProgress(reactApplicationContext5, i2, bytesWritten, contentLength);
                                    this.last = now;
                                }
                            });
                            return originalResponse.newBuilder().body(responseBody).build();
                        }
                    });
                }
                if (timeout != this.client.getCallTimeoutMillis()) {
                    clientBuilder.callTimeout(timeout, TimeUnit.MILLISECONDS);
                }
                OkHttpClient client = clientBuilder.build();
                Headers requestHeaders = extractHeaders(headers, data);
                if (requestHeaders == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Unrecognized headers format", null);
                    return;
                }
                String contentType = requestHeaders.get(CONTENT_TYPE_HEADER_NAME);
                String contentEncoding = requestHeaders.get(CONTENT_ENCODING_HEADER_NAME);
                requestBuilder.headers(requestHeaders);
                if (data != null) {
                    Iterator<RequestBodyHandler> it = this.requestBodyHandlers.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Iterator<RequestBodyHandler> it2 = it;
                            curHandler = it.next();
                            if (curHandler.supports(data)) {
                                break;
                            } else {
                                it = it2;
                            }
                        } else {
                            curHandler = null;
                            break;
                        }
                    }
                } else {
                    curHandler = null;
                    break;
                }
                if (data != null) {
                    String lowerCase = method.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (!Intrinsics.areEqual(lowerCase, "get")) {
                        String lowerCase2 = method.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase2, "head")) {
                            requestBodyPreview = null;
                        } else if (curHandler != null) {
                            requestBody = curHandler.toRequestBody(data, contentType);
                            requestBodyPreview = null;
                        } else if (data.hasKey("string")) {
                            if (contentType == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String body2 = data.getString("string");
                            MediaType contentMediaType = MediaType.INSTANCE.m2421deprecated_parse(contentType);
                            if (RequestBodyUtil.isGzipEncoding(contentEncoding)) {
                                RequestBody requestBody2 = null;
                                if (contentMediaType != null && body2 != null) {
                                    requestBody2 = RequestBodyUtil.createGzip(contentMediaType, body2);
                                }
                                if (requestBody2 == null) {
                                    NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Failed to gzip request body", null);
                                    return;
                                } else {
                                    requestBody = requestBody2;
                                    requestBodyPreview = null;
                                }
                            } else {
                                if (contentMediaType == null) {
                                    charset = StandardCharsets.UTF_8;
                                } else {
                                    charset = contentMediaType.charset(StandardCharsets.UTF_8);
                                    if (charset == null) {
                                        throw new IllegalStateException("Required value was null.".toString());
                                    }
                                }
                                if (body2 == null) {
                                    NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Received request but body was empty", null);
                                    return;
                                }
                                RequestBody.Companion companion = RequestBody.INSTANCE;
                                Intrinsics.checkNotNull(charset);
                                byte[] bytes2 = body2.getBytes(charset);
                                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                requestBody = RequestBody.Companion.create$default(companion, contentMediaType, bytes2, 0, 0, 12, (Object) null);
                                requestBodyPreview = null;
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_BASE64)) {
                            if (contentType == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String base64String = data.getString(REQUEST_BODY_KEY_BASE64);
                            if (base64String == null) {
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            MediaType contentMediaType2 = MediaType.INSTANCE.m2421deprecated_parse(contentType);
                            if (contentMediaType2 == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Invalid content type specified: " + contentType, null);
                                return;
                            }
                            ByteString base64DecodedString = ByteString.INSTANCE.m2483deprecated_decodeBase64(base64String);
                            if (base64DecodedString == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Request body base64 string was invalid", null);
                                return;
                            } else {
                                requestBody = RequestBody.INSTANCE.create(contentMediaType2, base64DecodedString);
                                requestBodyPreview = null;
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_URI)) {
                            if (contentType == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String uri2 = data.getString(REQUEST_BODY_KEY_URI);
                            if (uri2 == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Request body URI field was set but null", null);
                                return;
                            }
                            ReactApplicationContext reactApplicationContext5 = getReactApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(reactApplicationContext5, "getReactApplicationContext(...)");
                            InputStream fileInputStream = RequestBodyUtil.getFileInputStream(reactApplicationContext5, uri2);
                            if (fileInputStream == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Could not retrieve file for uri " + uri2, null);
                                return;
                            } else {
                                requestBody = RequestBodyUtil.create(MediaType.INSTANCE.m2421deprecated_parse(contentType), fileInputStream);
                                requestBodyPreview = null;
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                            if (contentType == null) {
                                contentType = "multipart/form-data";
                            }
                            ReadableArray parts = data.getArray(REQUEST_BODY_KEY_FORMDATA);
                            if (parts == null) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Received request but form data was empty", null);
                                return;
                            }
                            requestBodyPreview = null;
                            MultipartBody.Builder multipartBuilder = constructMultipartBody(parts, contentType, requestId, devToolsRequestId);
                            if (multipartBuilder == null) {
                                return;
                            } else {
                                requestBody = multipartBuilder.build();
                            }
                        } else {
                            requestBodyPreview = null;
                            requestBody = RequestBodyUtil.getEmptyBody(method);
                        }
                        requestBuilder.method(method, wrapRequestBodyWithProgressEmitter(requestBody, requestId));
                        addRequest(requestId);
                        request = requestBuilder.build();
                        String url2 = request.getUrl().getUrl();
                        String method2 = request.getMethod();
                        Map<String, String> mapOkHttpHeadersToMap = NetworkEventUtil.okHttpHeadersToMap(request.getHeaders());
                        if (ReactBuildConfig.DEBUG) {
                            requestBodyPreview = NetworkEventUtil.getRequestBodyPreview(request.getBody());
                        }
                        body = request.getBody();
                        if (body != null) {
                            jContentLength = body.contentLength();
                        } else {
                            jContentLength = 0;
                        }
                        NetworkEventUtil.onCreateRequest(devToolsRequestId, url2, method2, mapOkHttpHeadersToMap, requestBodyPreview, jContentLength);
                        client.newCall(request).enqueue(new Callback() { // from class: com.facebook.react.modules.network.NetworkingModule.sendRequestInternalReal.2
                            @Override // okhttp3.Callback
                            public void onFailure(Call call, IOException e4) {
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(e4, "e");
                                if (!NetworkingModule.this.shuttingDown) {
                                    NetworkingModule.this.removeRequest(requestId);
                                    String errorMessage = e4.getMessage();
                                    if (errorMessage == null) {
                                        errorMessage = "Error while executing request: " + e4.getClass().getSimpleName();
                                    }
                                    NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, errorMessage, e4);
                                }
                            }

                            @Override // okhttp3.Callback
                            public void onResponse(Call call, Response response) throws IOException {
                                ResponseBody responseBody;
                                MediaType parsedContentType;
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(response, "response");
                                if (!NetworkingModule.this.shuttingDown) {
                                    NetworkingModule.this.removeRequest(requestId);
                                    ReactApplicationContext reactApplicationContext6 = reactApplicationContext4;
                                    int i2 = requestId;
                                    String str3 = devToolsRequestId;
                                    String url3 = response.getRequest().getUrl().getUrl();
                                    int code = response.getCode();
                                    Map<String, String> mapOkHttpHeadersToMap2 = NetworkEventUtil.okHttpHeadersToMap(response.getHeaders());
                                    ResponseBody body3 = response.getBody();
                                    NetworkEventUtil.onResponseReceived(reactApplicationContext6, i2, str3, url3, code, mapOkHttpHeadersToMap2, body3 != null ? body3.getContentLength() : 0L);
                                    try {
                                        try {
                                            ResponseBody responseBody2 = response.getBody();
                                            if (responseBody2 == null) {
                                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Response body is null", null);
                                                return;
                                            }
                                            if (!StringsKt.equals("gzip", Response.header$default(response, "Content-Encoding", null, 2, null), true)) {
                                                responseBody = responseBody2;
                                            } else {
                                                GzipSource gzipSource = new GzipSource(responseBody2.getBodySource());
                                                String p0 = Response.header$default(response, "Content-Type", null, 2, null);
                                                if (p0 == null) {
                                                    parsedContentType = null;
                                                } else {
                                                    parsedContentType = MediaType.INSTANCE.m2421deprecated_parse(p0);
                                                }
                                                responseBody = ResponseBody.INSTANCE.create(parsedContentType, -1L, DeprecatedUpgrade.getOkio().buffer(gzipSource));
                                            }
                                            if (responseBody != null) {
                                                for (ResponseHandler responseHandler : NetworkingModule.this.responseHandlers) {
                                                    if (responseHandler.supports(responseType)) {
                                                        byte[] responseData = responseBody.bytes();
                                                        WritableMap res2 = responseHandler.toResponseData(responseData);
                                                        NetworkEventUtil.onDataReceived(reactApplicationContext4, requestId, devToolsRequestId, res2, responseData);
                                                        NetworkEventUtil.onRequestSuccess(reactApplicationContext4, requestId, devToolsRequestId, responseBody.getContentLength());
                                                        return;
                                                    }
                                                }
                                                if (useIncrementalUpdates && Intrinsics.areEqual(responseType, "text")) {
                                                    NetworkingModule.this.readWithProgress(requestId, devToolsRequestId, responseBody);
                                                    NetworkEventUtil.onRequestSuccess(reactApplicationContext4, requestId, devToolsRequestId, responseBody.getContentLength());
                                                    return;
                                                }
                                                String responseString = "";
                                                if (Intrinsics.areEqual(responseType, "text")) {
                                                    try {
                                                        responseString = responseBody.string();
                                                    } catch (IOException e4) {
                                                        if (!StringsKt.equals(response.getRequest().getMethod(), "HEAD", true)) {
                                                            NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, e4.getMessage(), e4);
                                                        }
                                                    }
                                                } else if (Intrinsics.areEqual(responseType, NetworkingModule.REQUEST_BODY_KEY_BASE64)) {
                                                    responseString = Base64.encodeToString(responseBody.bytes(), 2);
                                                }
                                                NetworkEventUtil.onDataReceived(reactApplicationContext4, requestId, devToolsRequestId, responseString, responseType);
                                                NetworkEventUtil.onRequestSuccess(reactApplicationContext4, requestId, devToolsRequestId, responseBody.getContentLength());
                                                return;
                                            }
                                            throw new IllegalStateException("Required value was null.".toString());
                                        } catch (OutOfMemoryError e5) {
                                            NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Out of memory while processing network response", null);
                                        }
                                    } catch (IOException e6) {
                                        NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, e6.getMessage(), e6);
                                    }
                                }
                            }
                        });
                    }
                    requestBodyPreview = null;
                } else {
                    requestBodyPreview = null;
                }
                requestBody = RequestBodyUtil.getEmptyBody(method);
                requestBuilder.method(method, wrapRequestBodyWithProgressEmitter(requestBody, requestId));
                addRequest(requestId);
                request = requestBuilder.build();
                String url3 = request.getUrl().getUrl();
                String method3 = request.getMethod();
                Map<String, String> mapOkHttpHeadersToMap2 = NetworkEventUtil.okHttpHeadersToMap(request.getHeaders());
                if (ReactBuildConfig.DEBUG) {
                    requestBodyPreview = NetworkEventUtil.getRequestBodyPreview(request.getBody());
                }
                body = request.getBody();
                if (body != null) {
                    jContentLength = body.contentLength();
                } else {
                    jContentLength = 0;
                }
                NetworkEventUtil.onCreateRequest(devToolsRequestId, url3, method3, mapOkHttpHeadersToMap2, requestBodyPreview, jContentLength);
                client.newCall(request).enqueue(new Callback() { // from class: com.facebook.react.modules.network.NetworkingModule.sendRequestInternalReal.2
                    @Override // okhttp3.Callback
                    public void onFailure(Call call, IOException e4) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(e4, "e");
                        if (!NetworkingModule.this.shuttingDown) {
                            NetworkingModule.this.removeRequest(requestId);
                            String errorMessage = e4.getMessage();
                            if (errorMessage == null) {
                                errorMessage = "Error while executing request: " + e4.getClass().getSimpleName();
                            }
                            NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, errorMessage, e4);
                        }
                    }

                    @Override // okhttp3.Callback
                    public void onResponse(Call call, Response response) throws IOException {
                        ResponseBody responseBody;
                        MediaType parsedContentType;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (!NetworkingModule.this.shuttingDown) {
                            NetworkingModule.this.removeRequest(requestId);
                            ReactApplicationContext reactApplicationContext6 = reactApplicationContext4;
                            int i2 = requestId;
                            String str3 = devToolsRequestId;
                            String url4 = response.getRequest().getUrl().getUrl();
                            int code = response.getCode();
                            Map<String, String> mapOkHttpHeadersToMap3 = NetworkEventUtil.okHttpHeadersToMap(response.getHeaders());
                            ResponseBody body3 = response.getBody();
                            NetworkEventUtil.onResponseReceived(reactApplicationContext6, i2, str3, url4, code, mapOkHttpHeadersToMap3, body3 != null ? body3.getContentLength() : 0L);
                            try {
                                try {
                                    ResponseBody responseBody2 = response.getBody();
                                    if (responseBody2 == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Response body is null", null);
                                        return;
                                    }
                                    if (!StringsKt.equals("gzip", Response.header$default(response, "Content-Encoding", null, 2, null), true)) {
                                        responseBody = responseBody2;
                                    } else {
                                        GzipSource gzipSource = new GzipSource(responseBody2.getBodySource());
                                        String p0 = Response.header$default(response, "Content-Type", null, 2, null);
                                        if (p0 == null) {
                                            parsedContentType = null;
                                        } else {
                                            parsedContentType = MediaType.INSTANCE.m2421deprecated_parse(p0);
                                        }
                                        responseBody = ResponseBody.INSTANCE.create(parsedContentType, -1L, DeprecatedUpgrade.getOkio().buffer(gzipSource));
                                    }
                                    if (responseBody != null) {
                                        for (ResponseHandler responseHandler : NetworkingModule.this.responseHandlers) {
                                            if (responseHandler.supports(responseType)) {
                                                byte[] responseData = responseBody.bytes();
                                                WritableMap res2 = responseHandler.toResponseData(responseData);
                                                NetworkEventUtil.onDataReceived(reactApplicationContext4, requestId, devToolsRequestId, res2, responseData);
                                                NetworkEventUtil.onRequestSuccess(reactApplicationContext4, requestId, devToolsRequestId, responseBody.getContentLength());
                                                return;
                                            }
                                        }
                                        if (useIncrementalUpdates && Intrinsics.areEqual(responseType, "text")) {
                                            NetworkingModule.this.readWithProgress(requestId, devToolsRequestId, responseBody);
                                            NetworkEventUtil.onRequestSuccess(reactApplicationContext4, requestId, devToolsRequestId, responseBody.getContentLength());
                                            return;
                                        }
                                        String responseString = "";
                                        if (Intrinsics.areEqual(responseType, "text")) {
                                            try {
                                                responseString = responseBody.string();
                                            } catch (IOException e4) {
                                                if (!StringsKt.equals(response.getRequest().getMethod(), "HEAD", true)) {
                                                    NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, e4.getMessage(), e4);
                                                }
                                            }
                                        } else if (Intrinsics.areEqual(responseType, NetworkingModule.REQUEST_BODY_KEY_BASE64)) {
                                            responseString = Base64.encodeToString(responseBody.bytes(), 2);
                                        }
                                        NetworkEventUtil.onDataReceived(reactApplicationContext4, requestId, devToolsRequestId, responseString, responseType);
                                        NetworkEventUtil.onRequestSuccess(reactApplicationContext4, requestId, devToolsRequestId, responseBody.getContentLength());
                                        return;
                                    }
                                    throw new IllegalStateException("Required value was null.".toString());
                                } catch (OutOfMemoryError e5) {
                                    NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, "Out of memory while processing network response", null);
                                }
                            } catch (IOException e6) {
                                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, e6.getMessage(), e6);
                            }
                        }
                    }
                });
            } catch (Exception e4) {
                NetworkEventUtil.onRequestError(reactApplicationContext4, requestId, devToolsRequestId, e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            e = e5;
            i = requestId;
            str = devToolsRequestId;
            reactApplicationContext = reactApplicationContext2;
        }
    }

    private final RequestBody wrapRequestBodyWithProgressEmitter(RequestBody requestBody, final int requestId) {
        if (requestBody == null) {
            return null;
        }
        final ReactApplicationContext reactApplicationContext = getReactApplicationContextIfActiveOrWarn();
        return RequestBodyUtil.createProgressRequest(requestBody, new ProgressListener() { // from class: com.facebook.react.modules.network.NetworkingModule.wrapRequestBodyWithProgressEmitter.1
            private long last = System.nanoTime();

            public final long getLast() {
                return this.last;
            }

            public final void setLast(long j) {
                this.last = j;
            }

            @Override // com.facebook.react.modules.network.ProgressListener
            public void onProgress(long bytesWritten, long contentLength, boolean done) {
                long now = System.nanoTime();
                if (done || NetworkingModule.INSTANCE.shouldDispatch(now, this.last)) {
                    NetworkEventUtil.onDataSend(reactApplicationContext, requestId, bytesWritten, contentLength);
                    this.last = now;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, String devToolsRequestId, ResponseBody responseBody) throws IOException {
        long totalBytesRead;
        long contentLength;
        Charset charset;
        long totalBytesRead2 = -1;
        try {
            Intrinsics.checkNotNull(responseBody, "null cannot be cast to non-null type com.facebook.react.modules.network.ProgressResponseBody");
            ProgressResponseBody progressResponseBody = (ProgressResponseBody) responseBody;
            totalBytesRead2 = progressResponseBody.getTotalBytesRead();
            long contentLength2 = progressResponseBody.getContentLength();
            totalBytesRead = totalBytesRead2;
            contentLength = contentLength2;
        } catch (ClassCastException e) {
            totalBytesRead = totalBytesRead2;
            contentLength = -1;
        }
        if (responseBody.get$contentType() == null) {
            charset = StandardCharsets.UTF_8;
        } else {
            MediaType mediaType = responseBody.get$contentType();
            charset = mediaType != null ? mediaType.charset(StandardCharsets.UTF_8) : null;
            if (charset == null) {
                throw new IllegalStateException(("Null character set for Content-Type: " + responseBody.get$contentType()).toString());
            }
        }
        Charset charset2 = charset;
        Intrinsics.checkNotNull(charset2);
        ProgressiveStringDecoder streamDecoder = new ProgressiveStringDecoder(charset2);
        InputStream inputStream = responseBody.byteStream();
        try {
            byte[] buffer = new byte[8192];
            ReactApplicationContext reactApplicationContext = getReactApplicationContextIfActiveOrWarn();
            while (true) {
                int it = inputStream.read(buffer);
                if (it != -1) {
                    NetworkEventUtil.onIncrementalDataReceived(reactApplicationContext, requestId, devToolsRequestId, streamDecoder.decodeNext(buffer, it), totalBytesRead, contentLength);
                } else {
                    inputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        Iterator<Integer> it = this.requestIds.iterator();
        while (it.hasNext()) {
            int requestId = it.next().intValue();
            cancelRequest(requestId);
        }
        this.requestIds.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double requestIdAsDouble) {
        int requestId = (int) requestIdAsDouble;
        cancelRequest(requestId);
        removeRequest(requestId);
    }

    private final void cancelRequest(int requestId) {
        OkHttpCallUtil.cancelTag(this.client, Integer.valueOf(requestId));
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(com.facebook.react.bridge.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.cookieHandler.clearCookies(callback);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String eventName) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double count) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.facebook.react.bridge.ReadableMap, java.lang.Throwable, okhttp3.MultipartBody$Builder] */
    /* JADX WARN: Type inference failed for: r5v8 */
    private final MultipartBody.Builder constructMultipartBody(ReadableArray body, String contentType, int requestId, String devToolsRequestId) {
        InputStream inputStream;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        ?? r5 = 0;
        MultipartBody.Builder builder = new MultipartBody.Builder(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        MediaType mediaTypeM2421deprecated_parse = MediaType.INSTANCE.m2421deprecated_parse(contentType);
        if (mediaTypeM2421deprecated_parse == null) {
            NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Invalid media type.", null);
            return null;
        }
        builder.setType(mediaTypeM2421deprecated_parse);
        int i = 0;
        int size = body.size();
        while (i < size) {
            ReadableMap map = body.getMap(i);
            if (map == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", r5);
                return r5;
            }
            Headers headersExtractHeaders = extractHeaders(map.getArray("headers"), r5);
            if (headersExtractHeaders == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Missing or invalid header format for FormData part.", r5);
                return r5;
            }
            MediaType mediaTypeM2421deprecated_parse2 = null;
            MediaType mediaType = mediaTypeM2421deprecated_parse;
            String str = headersExtractHeaders.get(CONTENT_TYPE_HEADER_NAME);
            if (str != null) {
                mediaTypeM2421deprecated_parse2 = MediaType.INSTANCE.m2421deprecated_parse(str);
                headersExtractHeaders = headersExtractHeaders.newBuilder().removeAll(CONTENT_TYPE_HEADER_NAME).build();
            }
            if (map.hasKey("string") && map.getString("string") != null) {
                String string = map.getString("string");
                if (string == null) {
                    string = "";
                }
                builder.addPart(headersExtractHeaders, RequestBody.INSTANCE.create(mediaTypeM2421deprecated_parse2, string));
                inputStream = null;
            } else if (map.hasKey(REQUEST_BODY_KEY_URI) && map.getString(REQUEST_BODY_KEY_URI) != null) {
                if (mediaTypeM2421deprecated_parse2 == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "getReactApplicationContext(...)");
                InputStream fileInputStream = RequestBodyUtil.getFileInputStream(reactApplicationContext, string2);
                if (fileInputStream == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Could not retrieve file for uri " + string2, null);
                    return null;
                }
                builder.addPart(headersExtractHeaders, RequestBodyUtil.create(mediaTypeM2421deprecated_parse2, fileInputStream));
                inputStream = null;
            } else {
                inputStream = null;
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
                Unit unit = Unit.INSTANCE;
            }
            i++;
            r5 = inputStream;
            mediaTypeM2421deprecated_parse = mediaType;
        }
        return builder;
    }

    private final Headers extractHeaders(ReadableArray headersArray, ReadableMap requestData) {
        if (headersArray == null) {
            return null;
        }
        Headers.Builder headersBuilder = new Headers.Builder();
        int headersIdx = 0;
        int size = headersArray.size();
        while (true) {
            boolean isGzipSupported = false;
            if (headersIdx < size) {
                ReadableArray header = headersArray.getArray(headersIdx);
                if (header == null || header.size() != 2) {
                    return null;
                }
                String headerName = header.getString(0);
                if (headerName != null) {
                    headerName = HeaderUtil.INSTANCE.stripHeaderName(headerName);
                }
                String headerValue = header.getString(1);
                if (headerName == null || headerValue == null) {
                    return null;
                }
                headersBuilder.addUnsafeNonAscii(headerName, headerValue);
                headersIdx++;
            } else {
                if (headersBuilder.get(USER_AGENT_HEADER_NAME) == null && this.defaultUserAgent != null) {
                    headersBuilder.add(USER_AGENT_HEADER_NAME, this.defaultUserAgent);
                }
                if (requestData != null && requestData.hasKey("string")) {
                    isGzipSupported = true;
                }
                if (!isGzipSupported) {
                    headersBuilder.removeAll(CONTENT_ENCODING_HEADER_NAME);
                }
                return headersBuilder.build();
            }
        }
    }

    /* JADX INFO: renamed from: getDefaultUserAgentForTest$ReactAndroid, reason: from getter */
    public final String getDefaultUserAgent() {
        return this.defaultUserAgent;
    }

    private final String createDefaultUserAgent(Context context) {
        String packageName;
        PackageInfo packageInfo;
        PackageManager pm = context.getPackageManager();
        ApplicationInfo appInfo = null;
        if (pm == null || (packageName = context.getPackageName()) == null) {
            return null;
        }
        try {
            packageInfo = pm.getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException e) {
            packageInfo = null;
        }
        try {
            appInfo = pm.getApplicationInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException e2) {
        }
        return createDefaultUserAgentInternal$ReactAndroid(pm, packageName, packageInfo, appInfo);
    }

    public final String createDefaultUserAgentInternal$ReactAndroid(PackageManager pm, String packageName, PackageInfo packageInfo, ApplicationInfo appInfo) {
        String it;
        String it2;
        CharSequence applicationLabel;
        String version = null;
        if (pm == null || packageName == null) {
            return null;
        }
        String label = (appInfo == null || (applicationLabel = pm.getApplicationLabel(appInfo)) == null) ? null : applicationLabel.toString();
        String strSanitizeToUserAgentToken = sanitizeToUserAgentToken(label);
        if (strSanitizeToUserAgentToken.length() == 0) {
            strSanitizeToUserAgentToken = sanitizeToUserAgentToken(packageName);
        }
        String appName = strSanitizeToUserAgentToken;
        if (appName.length() == 0) {
            return null;
        }
        if (packageInfo != null && (it = packageInfo.versionName) != null && (it2 = sanitizeToUserAgentToken(it)) != null) {
            if (it2.length() > 0) {
                version = it2;
            }
        }
        return version != null ? appName + "/" + version : appName;
    }

    private final String sanitizeToUserAgentToken(String value) {
        String str = value;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (isUserAgentTokenChar(c)) {
                sb.append(c);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final boolean isUserAgentTokenChar(char c) {
        if ('a' <= c && c < '{') {
            return true;
        }
        if ('A' <= c && c < '[') {
            return true;
        }
        return ('0' <= c && c < ':') || c == '!' || c == '#' || c == '$' || c == '%' || c == '&' || c == '\'' || c == '*' || c == '+' || c == '-' || c == '.' || c == '^' || c == '_' || c == '`' || c == '|' || c == '~';
    }

    /* JADX INFO: compiled from: NetworkingModule.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0007J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$Companion;", "", "<init>", "()V", "NAME", "", "TAG", "CONTENT_ENCODING_HEADER_NAME", "CONTENT_TYPE_HEADER_NAME", "REQUEST_BODY_KEY_STRING", "REQUEST_BODY_KEY_URI", "REQUEST_BODY_KEY_FORMDATA", "REQUEST_BODY_KEY_BASE64", "REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID", "USER_AGENT_HEADER_NAME", "CHUNK_TIMEOUT_NS", "", "MAX_CHUNK_SIZE_BETWEEN_FLUSHES", "customClientBuilder", "Lcom/facebook/react/modules/network/CustomClientBuilder;", "setCustomClientBuilder", "", "ccb", "applyCustomBuilder", "builder", "Lokhttp3/OkHttpClient$Builder;", "shouldDispatch", "", "now", "", "last", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void setCustomClientBuilder(com.facebook.react.modules.network.CustomClientBuilder ccb) {
            NetworkingModule.customClientBuilder = ccb;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyCustomBuilder(OkHttpClient.Builder builder) {
            com.facebook.react.modules.network.CustomClientBuilder customClientBuilder = NetworkingModule.customClientBuilder;
            if (customClientBuilder != null) {
                customClientBuilder.apply(builder);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean shouldDispatch(long now, long last) {
            return 100000000 + last < now;
        }
    }

    @JvmStatic
    public static final void setCustomClientBuilder(com.facebook.react.modules.network.CustomClientBuilder ccb) {
        INSTANCE.setCustomClientBuilder(ccb);
    }
}
