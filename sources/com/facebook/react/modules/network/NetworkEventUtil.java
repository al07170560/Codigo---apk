package com.facebook.react.modules.network;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.common.util.UriUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okio.Buffer;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: NetworkEventUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J*\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0007J<\u0010\u0017\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0007J*\u0010\u0019\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0007J4\u0010\u001a\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\tH\u0007J2\u0010\u001a\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J6\u0010\u001f\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J*\u0010#\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007JP\u0010$\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020\u00052\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010'\u001a\u00020\u0010H\u0007J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010&\u001a\u00020)H\u0007J\u0014\u0010*\u001a\u0004\u0018\u00010\t2\b\u0010+\u001a\u0004\u0018\u00010,H\u0007J\u0010\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020\t2\u0006\u0010.\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/facebook/react/modules/network/NetworkEventUtil;", "", "<init>", "()V", "MAX_BODY_PREVIEW_SIZE", "", "onCreateRequest", "", "devToolsRequestId", "", "requestUrl", "requestMethod", "requestHeaders", "", "requestBodyForDevTools", "encodedDataLength", "", "onDataSend", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "requestId", "progress", "total", "onIncrementalDataReceived", UriUtil.DATA_SCHEME, "onDataReceivedProgress", "onDataReceived", "responseType", "Lcom/facebook/react/bridge/WritableMap;", "rawData", "", "onRequestError", "error", "e", "", "onRequestSuccess", "onResponseReceived", "statusCode", "headers", "contentLength", "okHttpHeadersToMap", "Lokhttp3/Headers;", "getRequestBodyPreview", "requestBody", "Lokhttp3/RequestBody;", "previewMultipartWithBinaryParts", "body", "Lokhttp3/MultipartBody;", "binaryPartLabel", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkEventUtil {
    public static final NetworkEventUtil INSTANCE = new NetworkEventUtil();
    private static final int MAX_BODY_PREVIEW_SIZE = 524288;

    private NetworkEventUtil() {
    }

    @JvmStatic
    public static final void onCreateRequest(String devToolsRequestId, String requestUrl, String requestMethod, Map<String, String> requestHeaders, String requestBodyForDevTools, long encodedDataLength) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        InspectorNetworkReporter.reportRequestStart(devToolsRequestId, requestUrl, requestMethod, requestHeaders, requestBodyForDevTools == null ? "" : requestBodyForDevTools, encodedDataLength);
        InspectorNetworkReporter.reportConnectionTiming(devToolsRequestId, requestHeaders);
    }

    @JvmStatic
    public static final void onDataSend(ReactApplicationContext reactContext, int requestId, long progress, long total) {
        if (reactContext == null) {
            return;
        }
        WritableArray array$iv = Arguments.createArray();
        ReadableArrayBuilder $this$onDataSend_u24lambda_u240 = new ReadableArrayBuilder(array$iv);
        $this$onDataSend_u24lambda_u240.add(requestId);
        $this$onDataSend_u24lambda_u240.add((int) progress);
        $this$onDataSend_u24lambda_u240.add((int) total);
        Unit unit = Unit.INSTANCE;
        reactContext.emitDeviceEvent("didSendNetworkData", array$iv);
    }

    @JvmStatic
    public static final void onIncrementalDataReceived(ReactApplicationContext reactContext, int requestId, String devToolsRequestId, String data, long progress, long total) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        if (data != null) {
            InspectorNetworkReporter.reportDataReceived(devToolsRequestId, data);
            InspectorNetworkReporter.maybeStoreResponseBodyIncremental(devToolsRequestId, data);
        }
        if (reactContext == null) {
            return;
        }
        WritableArray array$iv = Arguments.createArray();
        ReadableArrayBuilder $this$onIncrementalDataReceived_u24lambda_u241 = new ReadableArrayBuilder(array$iv);
        $this$onIncrementalDataReceived_u24lambda_u241.add(requestId);
        $this$onIncrementalDataReceived_u24lambda_u241.add(data);
        $this$onIncrementalDataReceived_u24lambda_u241.add((int) progress);
        $this$onIncrementalDataReceived_u24lambda_u241.add((int) total);
        Unit unit = Unit.INSTANCE;
        reactContext.emitDeviceEvent("didReceiveNetworkIncrementalData", array$iv);
    }

    @JvmStatic
    public static final void onDataReceivedProgress(ReactApplicationContext reactContext, int requestId, long progress, long total) {
        if (reactContext == null) {
            return;
        }
        WritableArray array$iv = Arguments.createArray();
        ReadableArrayBuilder $this$onDataReceivedProgress_u24lambda_u242 = new ReadableArrayBuilder(array$iv);
        $this$onDataReceivedProgress_u24lambda_u242.add(requestId);
        $this$onDataReceivedProgress_u24lambda_u242.add((int) progress);
        $this$onDataReceivedProgress_u24lambda_u242.add((int) total);
        Unit unit = Unit.INSTANCE;
        reactContext.emitDeviceEvent("didReceiveNetworkDataProgress", array$iv);
    }

    @JvmStatic
    public static final void onDataReceived(ReactApplicationContext reactContext, int requestId, String devToolsRequestId, String data, String responseType) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        InspectorNetworkReporter.maybeStoreResponseBody(devToolsRequestId, data == null ? "" : data, Intrinsics.areEqual(responseType, "base64"));
        if (reactContext == null) {
            return;
        }
        WritableArray array$iv = Arguments.createArray();
        ReadableArrayBuilder $this$onDataReceived_u24lambda_u243 = new ReadableArrayBuilder(array$iv);
        $this$onDataReceived_u24lambda_u243.add(requestId);
        $this$onDataReceived_u24lambda_u243.add(data);
        Unit unit = Unit.INSTANCE;
        reactContext.emitDeviceEvent("didReceiveNetworkData", array$iv);
    }

    @JvmStatic
    public static final void onDataReceived(ReactApplicationContext reactContext, int requestId, String devToolsRequestId, WritableMap data, byte[] rawData) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        String strEncodeToString = Base64.encodeToString(rawData, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        InspectorNetworkReporter.maybeStoreResponseBody(devToolsRequestId, strEncodeToString, true);
        if (reactContext != null) {
            WritableArray $this$onDataReceived_u24lambda_u244 = Arguments.createArray();
            $this$onDataReceived_u24lambda_u244.pushInt(requestId);
            $this$onDataReceived_u24lambda_u244.pushMap(data);
            Unit unit = Unit.INSTANCE;
            reactContext.emitDeviceEvent("didReceiveNetworkData", $this$onDataReceived_u24lambda_u244);
        }
    }

    @JvmStatic
    public static final void onRequestError(ReactApplicationContext reactContext, int requestId, String devToolsRequestId, String error, Throwable e) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        InspectorNetworkReporter.reportRequestFailed(devToolsRequestId, false);
        if (reactContext == null) {
            return;
        }
        WritableArray array$iv = Arguments.createArray();
        ReadableArrayBuilder $this$onRequestError_u24lambda_u245 = new ReadableArrayBuilder(array$iv);
        $this$onRequestError_u24lambda_u245.add(requestId);
        $this$onRequestError_u24lambda_u245.add(error);
        if (Intrinsics.areEqual(e != null ? e.getClass() : null, SocketTimeoutException.class)) {
            $this$onRequestError_u24lambda_u245.add(true);
        }
        Unit unit = Unit.INSTANCE;
        reactContext.emitDeviceEvent("didCompleteNetworkResponse", array$iv);
    }

    @JvmStatic
    public static final void onRequestSuccess(ReactApplicationContext reactContext, int requestId, String devToolsRequestId, long encodedDataLength) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        InspectorNetworkReporter.reportResponseEnd(devToolsRequestId, encodedDataLength);
        if (reactContext == null) {
            return;
        }
        WritableArray array$iv = Arguments.createArray();
        ReadableArrayBuilder $this$onRequestSuccess_u24lambda_u246 = new ReadableArrayBuilder(array$iv);
        $this$onRequestSuccess_u24lambda_u246.add(requestId);
        $this$onRequestSuccess_u24lambda_u246.addNull();
        Unit unit = Unit.INSTANCE;
        reactContext.emitDeviceEvent("didCompleteNetworkResponse", array$iv);
    }

    @JvmStatic
    public static final void onResponseReceived(ReactApplicationContext reactContext, int requestId, String devToolsRequestId, String requestUrl, int statusCode, Map<String, String> headers, long contentLength) {
        Intrinsics.checkNotNullParameter(devToolsRequestId, "devToolsRequestId");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Bundle headersBundle = new Bundle();
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String headerName = entry.getKey();
            String headerValue = entry.getValue();
            headersBundle.putString(headerName, headerValue);
        }
        InspectorNetworkReporter.reportResponseStart(devToolsRequestId, requestUrl == null ? "" : requestUrl, statusCode, headers, contentLength);
        if (reactContext != null) {
            WritableArray $this$onResponseReceived_u24lambda_u247 = Arguments.createArray();
            $this$onResponseReceived_u24lambda_u247.pushInt(requestId);
            $this$onResponseReceived_u24lambda_u247.pushInt(statusCode);
            $this$onResponseReceived_u24lambda_u247.pushMap(Arguments.fromBundle(headersBundle));
            $this$onResponseReceived_u24lambda_u247.pushString(requestUrl);
            Unit unit = Unit.INSTANCE;
            reactContext.emitDeviceEvent("didReceiveNetworkResponse", $this$onResponseReceived_u24lambda_u247);
        }
    }

    @JvmStatic
    public static final Map<String, String> okHttpHeadersToMap(Headers headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Map responseHeaders = new LinkedHashMap();
        int iM2392deprecated_size = headers.m2392deprecated_size();
        for (int i = 0; i < iM2392deprecated_size; i++) {
            String headerName = headers.name(i);
            if (responseHeaders.containsKey(headerName)) {
                responseHeaders.put(headerName, responseHeaders.get(headerName) + ", " + headers.value(i));
            } else {
                responseHeaders.put(headerName, headers.value(i));
            }
        }
        return responseHeaders;
    }

    @JvmStatic
    public static final String getRequestBodyPreview(RequestBody requestBody) {
        RequestBody body;
        if (requestBody == null) {
            return null;
        }
        ProgressRequestBody progressRequestBody = requestBody instanceof ProgressRequestBody ? (ProgressRequestBody) requestBody : null;
        if (progressRequestBody == null || (body = progressRequestBody.getRequestBody()) == null) {
            body = requestBody;
        }
        if (body.isOneShot()) {
            return INSTANCE.binaryPartLabel(body);
        }
        if (body instanceof MultipartBody) {
            Iterable $this$any$iv = ((MultipartBody) body).m2423deprecated_parts();
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    MultipartBody.Part it = (MultipartBody.Part) element$iv;
                    if (it.getBody().isOneShot()) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return INSTANCE.previewMultipartWithBinaryParts((MultipartBody) body);
            }
        }
        try {
            Buffer buffer = new Buffer();
            body.writeTo(buffer);
            long size = buffer.getSize();
            return size <= 524288 ? buffer.readUtf8() : buffer.readUtf8(524288L) + "... (truncated, " + size + " bytes total)";
        } catch (IOException e) {
            return "[Preview unavailable]";
        }
    }

    private final String previewMultipartWithBinaryParts(MultipartBody body) {
        String boundary = body.m2422deprecated_boundary();
        StringBuilder out = new StringBuilder();
        for (MultipartBody.Part part : body.m2423deprecated_parts()) {
            out.append("--").append(boundary).append(IOUtils.LINE_SEPARATOR_WINDOWS);
            Headers headers = part.getHeaders();
            if (headers != null) {
                int iM2392deprecated_size = headers.m2392deprecated_size();
                for (int i = 0; i < iM2392deprecated_size; i++) {
                    out.append(headers.name(i)).append(": ").append(headers.value(i)).append(IOUtils.LINE_SEPARATOR_WINDOWS);
                }
            }
            RequestBody partBody = part.getBody();
            MediaType it = partBody.getContentType();
            if (it != null) {
                out.append("Content-Type: ").append(it).append(IOUtils.LINE_SEPARATOR_WINDOWS);
            }
            out.append(IOUtils.LINE_SEPARATOR_WINDOWS);
            if (partBody.isOneShot()) {
                out.append(binaryPartLabel(partBody));
            } else {
                try {
                    Buffer partBuffer = new Buffer();
                    partBody.writeTo(partBuffer);
                    out.append(partBuffer.readUtf8());
                } catch (IOException e) {
                    out.append("[Preview unavailable]");
                }
            }
            out.append(IOUtils.LINE_SEPARATOR_WINDOWS);
        }
        out.append("--").append(boundary).append("--\r\n");
        if (out.length() <= 524288) {
            String string = out.toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        return out.substring(0, 524288) + "... (truncated, " + out.length() + " bytes total)";
    }

    private final String binaryPartLabel(RequestBody body) {
        long length;
        try {
            length = body.contentLength();
        } catch (IOException e) {
            length = -1;
        }
        return length >= 0 ? "[Binary data, " + length + " bytes]" : "[Binary data]";
    }
}
