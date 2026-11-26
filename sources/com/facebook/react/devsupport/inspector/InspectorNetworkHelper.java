package com.facebook.react.devsupport.inspector;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: InspectorNetworkHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/facebook/react/devsupport/inspector/InspectorNetworkHelper;", "", "<init>", "()V", "loadNetworkResource", "", "url", "", "listener", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InspectorNetworkHelper {
    public static final InspectorNetworkHelper INSTANCE = new InspectorNetworkHelper();

    private InspectorNetworkHelper() {
    }

    @JvmStatic
    public static final void loadNetworkResource(String url, final InspectorNetworkRequestListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            Request request = new Request.Builder().url(url).build();
            Call call = DevSupportHttpClient.INSTANCE.getHttpClient$ReactAndroid().newCall(request);
            call.enqueue(new Callback() { // from class: com.facebook.react.devsupport.inspector.InspectorNetworkHelper.loadNetworkResource.1
                @Override // okhttp3.Callback
                public void onFailure(Call call2, IOException e) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (call2.getCanceled()) {
                        return;
                    }
                    listener.onError(e.getMessage());
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call2, Response response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    Headers headers = response.getHeaders();
                    HashMap headersMap = new HashMap();
                    for (String name : headers.names()) {
                        headersMap.put(name, headers.get(name));
                    }
                    listener.onHeaders(response.getCode(), headersMap);
                    try {
                        ResponseBody body = response.getBody();
                        InspectorNetworkRequestListener inspectorNetworkRequestListener = listener;
                        try {
                            ResponseBody responseBody = body;
                            if (responseBody != null) {
                                InputStream inputStream = responseBody.byteStream();
                                byte[] buffer = new byte[8192];
                                InputStream inputStream2 = inputStream;
                                try {
                                    InputStream stream = inputStream2;
                                    while (true) {
                                        int it = stream.read(buffer);
                                        if (it == -1) {
                                            break;
                                        }
                                        String chunk = new String(buffer, 0, it, Charsets.UTF_8);
                                        inspectorNetworkRequestListener.onData(chunk);
                                        try {
                                            throw th;
                                        } catch (Throwable th) {
                                            CloseableKt.closeFinally(body, th);
                                            throw th;
                                        }
                                    }
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(inputStream2, null);
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(inputStream2, th2);
                                        throw th3;
                                    }
                                }
                            }
                            inspectorNetworkRequestListener.onCompletion();
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(body, null);
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (IOException e) {
                        listener.onError(e.getMessage());
                    }
                }
            });
        } catch (IllegalArgumentException e) {
            listener.onError("Not a valid URL: " + url);
        }
    }
}
