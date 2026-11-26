package com.facebook.react.modules.websocket;

import com.facebook.common.logging.FLog;
import com.facebook.common.util.UriUtil;
import com.facebook.fbreact.specs.NativeWebSocketModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.network.CustomClientBuilder;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import com.facebook.react.modules.network.NetworkEventUtil;
import com.facebook.react.modules.network.OkHttpClientProvider;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: WebSocketModule.kt */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "WebSocketModule")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 92\u00020\u0001:\u000289B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002J4\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\b2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00110\u0017H\u0082\bJ\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u000bJ,\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010\u001e2\u0006\u0010&\u001a\u00020'H\u0016J\"\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'H\u0016J\u0016\u0010-\u001a\u00020\u00112\u0006\u0010/\u001a\u0002002\u0006\u0010\u0015\u001a\u00020\bJ\u0010\u00101\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'H\u0016J\u001a\u00102\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u00103\u001a\u0004\u0018\u00010\u000f2\u0006\u00104\u001a\u00020\u000fH\u0002J\u0010\u00105\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000fH\u0016J\u0010\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020'H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/facebook/react/modules/websocket/WebSocketModule;", "Lcom/facebook/fbreact/specs/NativeWebSocketModuleSpec;", "context", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "webSocketConnections", "", "", "Lokhttp3/WebSocket;", "contentHandlers", "Lcom/facebook/react/modules/websocket/WebSocketModule$ContentHandler;", "cookieHandler", "Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "inspectorRequestIds", "", "invalidate", "", "isInspectorNetworkReportingEnabled", "", "reportToInspector", "id", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "requestId", "sendEvent", "eventName", "params", "Lcom/facebook/react/bridge/ReadableMap;", "setContentHandler", "contentHandler", "connect", "url", "protocols", "Lcom/facebook/react/bridge/ReadableArray;", "options", "socketID", "", "close", "code", "reason", "send", "message", "sendBinary", "base64String", "byteString", "Lokio/ByteString;", "ping", "notifyWebSocketFailed", "getCookie", "uri", "addListener", "removeListeners", "count", "ContentHandler", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebSocketModule extends NativeWebSocketModuleSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NAME = "WebSocketModule";
    private static CustomClientBuilder customClientBuilder;
    private final Map<Integer, ContentHandler> contentHandlers;
    private final ForwardingCookieHandler cookieHandler;
    private final Map<Integer, String> inspectorRequestIds;
    private final Map<Integer, WebSocket> webSocketConnections;

    /* JADX INFO: compiled from: WebSocketModule.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/websocket/WebSocketModule$ContentHandler;", "", "onMessage", "", "text", "", "params", "Lcom/facebook/react/bridge/WritableMap;", "byteString", "Lokio/ByteString;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ContentHandler {
        void onMessage(String text, WritableMap params);

        void onMessage(ByteString byteString, WritableMap params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketModule(ReactApplicationContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.webSocketConnections = new ConcurrentHashMap();
        this.contentHandlers = new ConcurrentHashMap();
        this.cookieHandler = new ForwardingCookieHandler();
        this.inspectorRequestIds = new ConcurrentHashMap();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        for (WebSocket socket : this.webSocketConnections.values()) {
            socket.close(1001, null);
        }
        this.webSocketConnections.clear();
        this.contentHandlers.clear();
        this.inspectorRequestIds.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInspectorNetworkReportingEnabled() {
        return ReactNativeFeatureFlags.fuseboxWebSocketEventsEnabled();
    }

    private final void reportToInspector(int id, Function1<? super String, Unit> block) {
        String str;
        if (!isInspectorNetworkReportingEnabled() || (str = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) == null) {
            return;
        }
        block.invoke(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(String eventName, ReadableMap params) {
        ReactApplicationContext reactAppContext = getReactApplicationContext();
        Intrinsics.checkNotNullExpressionValue(reactAppContext, "getReactApplicationContext(...)");
        if (reactAppContext.hasActiveReactInstance()) {
            reactAppContext.emitDeviceEvent(eventName, params);
        }
    }

    public final void setContentHandler(int id, ContentHandler contentHandler) {
        Map<Integer, ContentHandler> map = this.contentHandlers;
        if (contentHandler != null) {
            map.put(Integer.valueOf(id), contentHandler);
        } else {
            map.remove(Integer.valueOf(id));
        }
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void connect(String url, ReadableArray protocols, ReadableMap options, double socketID) {
        String str;
        int i;
        String devToolsRequestId;
        String requestId;
        OkHttpClient.Builder okHttpBuilder;
        String cookie;
        boolean hasOriginHeader;
        int i2;
        ReadableArray readableArray = protocols;
        Intrinsics.checkNotNullParameter(url, "url");
        final int id = (int) socketID;
        OkHttpClient.Builder okHttpBuilder2 = OkHttpClientProvider.getOkHttpClient().newBuilder().cookieJar(CookieJar.NO_COOKIES).connectTimeout(10L, TimeUnit.SECONDS).writeTimeout(10L, TimeUnit.SECONDS).readTimeout(0L, TimeUnit.MINUTES);
        INSTANCE.applyCustomBuilder(okHttpBuilder2);
        OkHttpClient client = okHttpBuilder2.build();
        Request.Builder builder = new Request.Builder().tag(Integer.valueOf(id)).url(url);
        String cookie2 = getCookie(url);
        if (cookie2 != null) {
            builder.addHeader("Cookie", cookie2);
        }
        boolean hasOriginHeader2 = false;
        if ((options != null && options.hasKey("headers")) && options.getType("headers") == ReadableType.Map) {
            ReadableMap headers = options.getMap("headers");
            if (headers == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            ReadableMapKeySetIterator iterator = headers.keySetIterator();
            while (iterator.hasNextKey()) {
                String key = iterator.nextKey();
                if (ReadableType.String == headers.getType(key)) {
                    if (StringsKt.equals(key, "origin", true)) {
                        hasOriginHeader2 = true;
                    }
                    String string = headers.getString(key);
                    if (string != null) {
                        builder.addHeader(key, string);
                    } else {
                        throw new IllegalStateException(("value for name " + key + " == null").toString());
                    }
                } else {
                    FLog.w(ReactConstants.TAG, "Ignoring: requested " + key + ", value not a string");
                }
            }
        }
        if (!hasOriginHeader2) {
            builder.addHeader("origin", INSTANCE.getDefaultOrigin(url));
        }
        if (readableArray == null || readableArray.size() <= 0) {
            str = null;
            i = 0;
        } else {
            StringBuilder protocolsValue = new StringBuilder("");
            int i3 = 0;
            int size = readableArray.size();
            while (i3 < size) {
                String string2 = readableArray.getString(i3);
                String v = string2 != null ? StringsKt.trim((CharSequence) string2).toString() : null;
                String str2 = v;
                if (str2 == null || str2.length() == 0) {
                    okHttpBuilder = okHttpBuilder2;
                    cookie = cookie2;
                    hasOriginHeader = hasOriginHeader2;
                    i2 = i3;
                } else {
                    okHttpBuilder = okHttpBuilder2;
                    cookie = cookie2;
                    hasOriginHeader = hasOriginHeader2;
                    i2 = i3;
                    if (!StringsKt.contains$default((CharSequence) v, (CharSequence) ",", false, 2, (Object) null)) {
                        protocolsValue.append(v);
                        protocolsValue.append(",");
                    }
                }
                i3 = i2 + 1;
                okHttpBuilder2 = okHttpBuilder;
                cookie2 = cookie;
                hasOriginHeader2 = hasOriginHeader;
                readableArray = protocols;
            }
            str = null;
            i = 0;
            if (protocolsValue.length() > 0) {
                protocolsValue.replace(protocolsValue.length() - 1, protocolsValue.length(), "");
                String string3 = protocolsValue.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                builder.addHeader("Sec-WebSocket-Protocol", string3);
            }
        }
        Request request = builder.build();
        if (isInspectorNetworkReportingEnabled()) {
            if (((options == null || !options.hasKey("unstable_devToolsRequestId")) ? i : 1) != 0 && options.getType("unstable_devToolsRequestId") == ReadableType.String) {
                devToolsRequestId = options.getString("unstable_devToolsRequestId");
            } else {
                devToolsRequestId = str;
            }
            if (devToolsRequestId == null) {
                requestId = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(requestId, "toString(...)");
            } else {
                requestId = devToolsRequestId;
            }
            this.inspectorRequestIds.put(Integer.valueOf(id), requestId);
            InspectorNetworkReporter.reportWebSocketCreated(requestId, url);
            InspectorNetworkReporter.reportWebSocketWillSendHandshakeRequest(requestId, NetworkEventUtil.okHttpHeadersToMap(request.getHeaders()));
        }
        client.newWebSocket(request, new WebSocketListener() { // from class: com.facebook.react.modules.websocket.WebSocketModule.connect.2
            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                String requestId2;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                WebSocketModule.this.webSocketConnections.put(Integer.valueOf(id), webSocket);
                WebSocketModule this_$iv = WebSocketModule.this;
                int id$iv = id;
                if (this_$iv.isInspectorNetworkReportingEnabled() && (requestId2 = (String) this_$iv.inspectorRequestIds.get(Integer.valueOf(id$iv))) != null) {
                    InspectorNetworkReporter.reportWebSocketHandshakeResponseReceived(requestId2, response.getCode(), NetworkEventUtil.okHttpHeadersToMap(response.getHeaders()));
                }
                int i4 = id;
                WritableMap map$iv = Arguments.createMap();
                ReadableMapBuilder $this$onOpen_u24lambda_u241 = new ReadableMapBuilder(map$iv);
                $this$onOpen_u24lambda_u241.put("id", i4);
                $this$onOpen_u24lambda_u241.put("protocol", response.header("Sec-WebSocket-Protocol", ""));
                WritableMap params = map$iv;
                WebSocketModule.this.sendEvent("websocketOpen", params);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                webSocket.close(code, reason);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int code, String reason) {
                String requestId2;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                WebSocketModule this_$iv = WebSocketModule.this;
                int id$iv = id;
                if (this_$iv.isInspectorNetworkReportingEnabled() && (requestId2 = (String) this_$iv.inspectorRequestIds.get(Integer.valueOf(id$iv))) != null) {
                    InspectorNetworkReporter.reportWebSocketClosed(requestId2);
                }
                WebSocketModule.this.inspectorRequestIds.remove(Integer.valueOf(id));
                int i4 = id;
                WritableMap map$iv = Arguments.createMap();
                ReadableMapBuilder $this$onClosed_u24lambda_u243 = new ReadableMapBuilder(map$iv);
                $this$onClosed_u24lambda_u243.put("id", i4);
                $this$onClosed_u24lambda_u243.put("code", code);
                $this$onClosed_u24lambda_u243.put("reason", reason);
                WritableMap params = map$iv;
                WebSocketModule.this.sendEvent("websocketClosed", params);
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                String requestId2;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                WebSocketModule this_$iv = WebSocketModule.this;
                int id$iv = id;
                if (this_$iv.isInspectorNetworkReportingEnabled() && (requestId2 = (String) this_$iv.inspectorRequestIds.get(Integer.valueOf(id$iv))) != null) {
                    InspectorNetworkReporter.reportWebSocketClosed(requestId2);
                }
                WebSocketModule.this.inspectorRequestIds.remove(Integer.valueOf(id));
                WebSocketModule.this.notifyWebSocketFailed(id, t.getMessage());
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                String requestId2;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                WebSocketModule this_$iv = WebSocketModule.this;
                int id$iv = id;
                if (this_$iv.isInspectorNetworkReportingEnabled() && (requestId2 = (String) this_$iv.inspectorRequestIds.get(Integer.valueOf(id$iv))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageReceived(requestId2, text);
                }
                WritableMap params = Arguments.createMap();
                params.putInt("id", id);
                params.putString("type", "text");
                ContentHandler contentHandler = (ContentHandler) WebSocketModule.this.contentHandlers.get(Integer.valueOf(id));
                if (contentHandler != null) {
                    contentHandler.onMessage(text, params);
                } else {
                    params.putString(UriUtil.DATA_SCHEME, text);
                }
                WebSocketModule.this.sendEvent("websocketMessage", params);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                String requestId2;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                WebSocketModule this_$iv = WebSocketModule.this;
                int id$iv = id;
                if (this_$iv.isInspectorNetworkReportingEnabled() && (requestId2 = (String) this_$iv.inspectorRequestIds.get(Integer.valueOf(id$iv))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageReceived(requestId2, bytes);
                }
                WritableMap params = Arguments.createMap();
                params.putInt("id", id);
                params.putString("type", "binary");
                ContentHandler contentHandler = (ContentHandler) WebSocketModule.this.contentHandlers.get(Integer.valueOf(id));
                if (contentHandler != null) {
                    contentHandler.onMessage(bytes, params);
                } else {
                    String text = bytes.base64();
                    params.putString(UriUtil.DATA_SCHEME, text);
                }
                WebSocketModule.this.sendEvent("websocketMessage", params);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void close(double code, String reason, double socketID) {
        int id = (int) socketID;
        WebSocket client = this.webSocketConnections.get(Integer.valueOf(id));
        if (client == null) {
            return;
        }
        try {
            client.close((int) code, reason);
            this.webSocketConnections.remove(Integer.valueOf(id));
            this.contentHandlers.remove(Integer.valueOf(id));
        } catch (Exception e) {
            FLog.e(ReactConstants.TAG, "Could not close WebSocket connection for id " + id, e);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void send(String message, double socketID) {
        String requestId;
        Intrinsics.checkNotNullParameter(message, "message");
        int id = (int) socketID;
        WebSocket client = this.webSocketConnections.get(Integer.valueOf(id));
        if (client != null) {
            try {
                if (isInspectorNetworkReportingEnabled() && (requestId = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(requestId, message);
                }
                client.send(message);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(id, e.getMessage());
                return;
            }
        }
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$send_u24lambda_u241 = new ReadableMapBuilder(map$iv);
        $this$send_u24lambda_u241.put("id", id);
        $this$send_u24lambda_u241.put("message", "client is null");
        WritableMap params = map$iv;
        sendEvent("websocketFailed", params);
        WritableMap map$iv2 = Arguments.createMap();
        ReadableMapBuilder $this$send_u24lambda_u242 = new ReadableMapBuilder(map$iv2);
        $this$send_u24lambda_u242.put("id", id);
        $this$send_u24lambda_u242.put("code", 0);
        $this$send_u24lambda_u242.put("reason", "client is null");
        WritableMap params2 = map$iv2;
        sendEvent("websocketClosed", params2);
        this.webSocketConnections.remove(Integer.valueOf(id));
        this.contentHandlers.remove(Integer.valueOf(id));
        this.inspectorRequestIds.remove(Integer.valueOf(id));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void sendBinary(String base64String, double socketID) {
        String requestId;
        Intrinsics.checkNotNullParameter(base64String, "base64String");
        int id = (int) socketID;
        WebSocket client = this.webSocketConnections.get(Integer.valueOf(id));
        if (client != null) {
            try {
                ByteString decodedString = ByteString.INSTANCE.m2483deprecated_decodeBase64(base64String);
                if (decodedString != null) {
                    if (isInspectorNetworkReportingEnabled() && (requestId = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) != null) {
                        InspectorNetworkReporter.reportWebSocketMessageSent(requestId, decodedString);
                    }
                    client.send(decodedString);
                    return;
                }
                throw new IllegalStateException("bytes == null".toString());
            } catch (Exception e) {
                notifyWebSocketFailed(id, e.getMessage());
                return;
            }
        }
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$sendBinary_u24lambda_u244 = new ReadableMapBuilder(map$iv);
        $this$sendBinary_u24lambda_u244.put("id", id);
        $this$sendBinary_u24lambda_u244.put("message", "client is null");
        WritableMap params = map$iv;
        sendEvent("websocketFailed", params);
        WritableMap map$iv2 = Arguments.createMap();
        ReadableMapBuilder $this$sendBinary_u24lambda_u245 = new ReadableMapBuilder(map$iv2);
        $this$sendBinary_u24lambda_u245.put("id", id);
        $this$sendBinary_u24lambda_u245.put("code", 0);
        $this$sendBinary_u24lambda_u245.put("reason", "client is null");
        WritableMap params2 = map$iv2;
        sendEvent("websocketClosed", params2);
        this.webSocketConnections.remove(Integer.valueOf(id));
        this.contentHandlers.remove(Integer.valueOf(id));
        this.inspectorRequestIds.remove(Integer.valueOf(id));
    }

    public final void sendBinary(ByteString byteString, int id) {
        String requestId;
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        WebSocket client = this.webSocketConnections.get(Integer.valueOf(id));
        if (client != null) {
            try {
                if (isInspectorNetworkReportingEnabled() && (requestId = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(requestId, byteString);
                }
                client.send(byteString);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(id, e.getMessage());
                return;
            }
        }
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$sendBinary_u24lambda_u248 = new ReadableMapBuilder(map$iv);
        $this$sendBinary_u24lambda_u248.put("id", id);
        $this$sendBinary_u24lambda_u248.put("message", "client is null");
        WritableMap params = map$iv;
        sendEvent("websocketFailed", params);
        WritableMap map$iv2 = Arguments.createMap();
        ReadableMapBuilder $this$sendBinary_u24lambda_u249 = new ReadableMapBuilder(map$iv2);
        $this$sendBinary_u24lambda_u249.put("id", id);
        $this$sendBinary_u24lambda_u249.put("code", 0);
        $this$sendBinary_u24lambda_u249.put("reason", "client is null");
        WritableMap params2 = map$iv2;
        sendEvent("websocketClosed", params2);
        this.webSocketConnections.remove(Integer.valueOf(id));
        this.contentHandlers.remove(Integer.valueOf(id));
        this.inspectorRequestIds.remove(Integer.valueOf(id));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void ping(double socketID) {
        int id = (int) socketID;
        WebSocket client = this.webSocketConnections.get(Integer.valueOf(id));
        if (client != null) {
            try {
                client.send(ByteString.EMPTY);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(id, e.getMessage());
                return;
            }
        }
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$ping_u24lambda_u2411 = new ReadableMapBuilder(map$iv);
        $this$ping_u24lambda_u2411.put("id", id);
        $this$ping_u24lambda_u2411.put("message", "client is null");
        WritableMap params = map$iv;
        sendEvent("websocketFailed", params);
        WritableMap map$iv2 = Arguments.createMap();
        ReadableMapBuilder $this$ping_u24lambda_u2412 = new ReadableMapBuilder(map$iv2);
        $this$ping_u24lambda_u2412.put("id", id);
        $this$ping_u24lambda_u2412.put("code", 0);
        $this$ping_u24lambda_u2412.put("reason", "client is null");
        WritableMap params2 = map$iv2;
        sendEvent("websocketClosed", params2);
        this.webSocketConnections.remove(Integer.valueOf(id));
        this.contentHandlers.remove(Integer.valueOf(id));
        this.inspectorRequestIds.remove(Integer.valueOf(id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyWebSocketFailed(int id, String message) {
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$notifyWebSocketFailed_u24lambda_u2413 = new ReadableMapBuilder(map$iv);
        $this$notifyWebSocketFailed_u24lambda_u2413.put("id", id);
        $this$notifyWebSocketFailed_u24lambda_u2413.put("message", message);
        WritableMap params = map$iv;
        sendEvent("websocketFailed", params);
    }

    private final String getCookie(String uri) {
        try {
            URI origin = new URI(INSTANCE.getDefaultOrigin(uri));
            List<String> list = this.cookieHandler.get(origin, new HashMap()).get("Cookie");
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return null;
            }
            return list.get(0);
        } catch (IOException e) {
            throw new IllegalArgumentException("Unable to get cookie from " + uri);
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException("Unable to get cookie from " + uri);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void addListener(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void removeListeners(double count) {
    }

    /* JADX INFO: compiled from: WebSocketModule.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/modules/websocket/WebSocketModule$Companion;", "", "<init>", "()V", "NAME", "", "customClientBuilder", "Lcom/facebook/react/modules/network/CustomClientBuilder;", "setCustomClientBuilder", "", "ccb", "applyCustomBuilder", "builder", "Lokhttp3/OkHttpClient$Builder;", "getDefaultOrigin", "uri", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void setCustomClientBuilder(CustomClientBuilder ccb) {
            WebSocketModule.customClientBuilder = ccb;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyCustomBuilder(OkHttpClient.Builder builder) {
            CustomClientBuilder customClientBuilder = WebSocketModule.customClientBuilder;
            if (customClientBuilder != null) {
                customClientBuilder.apply(builder);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:14:0x0026 A[Catch: URISyntaxException -> 0x0093, TryCatch #0 {URISyntaxException -> 0x0093, blocks: (B:2:0x0001, B:4:0x000c, B:8:0x0018, B:14:0x0026, B:24:0x0044, B:27:0x004f, B:28:0x0077, B:11:0x001f, B:15:0x002b, B:19:0x0036), top: B:34:0x0001 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0042  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final String getDefaultOrigin(String uri) {
            String scheme;
            try {
                URI requestURI = new URI(uri);
                String scheme2 = requestURI.getScheme();
                if (scheme2 != null) {
                    int iHashCode = scheme2.hashCode();
                    scheme = UriUtil.HTTPS_SCHEME;
                    switch (iHashCode) {
                        case 3804:
                            if (!scheme2.equals("ws")) {
                                scheme = "";
                            } else {
                                scheme = UriUtil.HTTP_SCHEME;
                            }
                            break;
                        case 118039:
                            if (!scheme2.equals("wss")) {
                                scheme = "";
                            }
                            break;
                        case 3213448:
                            if (!scheme2.equals(UriUtil.HTTP_SCHEME)) {
                                scheme = "";
                            } else {
                                scheme = requestURI.getScheme();
                            }
                            break;
                        case 99617003:
                            if (!scheme2.equals(UriUtil.HTTPS_SCHEME)) {
                                scheme = "";
                            } else {
                                scheme = requestURI.getScheme();
                            }
                            break;
                        default:
                            scheme = "";
                            break;
                    }
                } else {
                    scheme = "";
                }
                if (requestURI.getPort() == -1) {
                    String defaultOrigin = scheme + "://" + requestURI.getHost();
                    return defaultOrigin;
                }
                String defaultOrigin2 = scheme + "://" + requestURI.getHost() + ":" + requestURI.getPort();
                return defaultOrigin2;
            } catch (URISyntaxException e) {
                throw new IllegalArgumentException("Unable to set " + uri + " as default origin header");
            }
        }
    }

    @JvmStatic
    public static final void setCustomClientBuilder(CustomClientBuilder ccb) {
        INSTANCE.setCustomClientBuilder(ccb);
    }
}
