package com.facebook.react.devsupport;

import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.DeprecatedUpgrade;
import okio.Sink;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BundleDownloader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007J:\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002JB\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader;", "", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "downloadBundleFromURLCall", "Lokhttp3/Call;", "downloadBundleFromURL", "", "callback", "Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;", "outputFile", "Ljava/io/File;", "bundleURL", "", "bundleInfo", "Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "requestBuilder", "Lokhttp3/Request$Builder;", "processMultipartResponse", "url", "response", "Lokhttp3/Response;", "boundary", "processBundleResult", "statusCode", "", "headers", "Lokhttp3/Headers;", "body", "Lokio/BufferedSource;", "BundleInfo", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BundleDownloader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER = -2;
    private static final String TAG = "BundleDownloader";
    private final OkHttpClient client;
    private Call downloadBundleFromURLCall;

    public final void downloadBundleFromURL(DevBundleDownloadListener callback, File outputFile, String str, BundleInfo bundleInfo) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        downloadBundleFromURL$default(this, callback, outputFile, str, bundleInfo, null, 16, null);
    }

    public BundleDownloader(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    /* JADX INFO: compiled from: BundleDownloader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "", "<init>", "()V", "_url", "", "get_url$ReactAndroid", "()Ljava/lang/String;", "set_url$ReactAndroid", "(Ljava/lang/String;)V", "url", "getUrl", "value", "", "filesChangedCount", "getFilesChangedCount", "()I", "setFilesChangedCount$ReactAndroid", "(I)V", "toJSONString", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BundleInfo {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private String _url;
        private int filesChangedCount;

        /* JADX INFO: renamed from: get_url$ReactAndroid, reason: from getter */
        public final String get_url() {
            return this._url;
        }

        public final void set_url$ReactAndroid(String str) {
            this._url = str;
        }

        public final String getUrl() {
            String str = this._url;
            return str == null ? "unknown" : str;
        }

        public final int getFilesChangedCount() {
            return this.filesChangedCount;
        }

        public final void setFilesChangedCount$ReactAndroid(int i) {
            this.filesChangedCount = i;
        }

        public final String toJSONString() {
            try {
                JSONObject $this$toJSONString_u24lambda_u240 = new JSONObject();
                $this$toJSONString_u24lambda_u240.put("url", this._url);
                $this$toJSONString_u24lambda_u240.put("filesChangedCount", this.filesChangedCount);
                return $this$toJSONString_u24lambda_u240.toString();
            } catch (JSONException e) {
                FLog.e(BundleDownloader.TAG, "Can't serialize bundle info: ", e);
                return null;
            }
        }

        /* JADX INFO: compiled from: BundleDownloader.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo$Companion;", "", "<init>", "()V", "fromJSONString", "Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "jsonStr", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final BundleInfo fromJSONString(String jsonStr) {
                if (jsonStr == null) {
                    return null;
                }
                try {
                    JSONObject obj = new JSONObject(jsonStr);
                    BundleInfo $this$fromJSONString_u24lambda_u240 = new BundleInfo();
                    $this$fromJSONString_u24lambda_u240.set_url$ReactAndroid(obj.getString("url"));
                    $this$fromJSONString_u24lambda_u240.setFilesChangedCount$ReactAndroid(obj.getInt("filesChangedCount"));
                    return $this$fromJSONString_u24lambda_u240;
                } catch (JSONException e) {
                    FLog.e(BundleDownloader.TAG, "Invalid bundle info: ", e);
                    return null;
                }
            }
        }

        @JvmStatic
        public static final BundleInfo fromJSONString(String jsonStr) {
            return INSTANCE.fromJSONString(jsonStr);
        }
    }

    public static /* synthetic */ void downloadBundleFromURL$default(BundleDownloader bundleDownloader, DevBundleDownloadListener devBundleDownloadListener, File file, String str, BundleInfo bundleInfo, Request.Builder builder, int i, Object obj) {
        Request.Builder builder2;
        if ((i & 16) == 0) {
            builder2 = builder;
        } else {
            builder2 = new Request.Builder();
        }
        bundleDownloader.downloadBundleFromURL(devBundleDownloadListener, file, str, bundleInfo, builder2);
    }

    public final void downloadBundleFromURL(final DevBundleDownloadListener callback, final File outputFile, String bundleURL, final BundleInfo bundleInfo, Request.Builder requestBuilder) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        if (bundleURL == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Request request = requestBuilder.url(bundleURL).addHeader("Accept", "multipart/mixed").build();
        this.downloadBundleFromURLCall = this.client.newCall(request);
        Call call = this.downloadBundleFromURLCall;
        if (call == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        call.enqueue(new Callback() { // from class: com.facebook.react.devsupport.BundleDownloader.downloadBundleFromURL.1
            @Override // okhttp3.Callback
            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (BundleDownloader.this.downloadBundleFromURLCall != null) {
                    Call call3 = BundleDownloader.this.downloadBundleFromURLCall;
                    boolean z = false;
                    if (call3 != null && call3.getCanceled()) {
                        z = true;
                    }
                    if (!z) {
                        BundleDownloader.this.downloadBundleFromURLCall = null;
                        String url = call2.request().getUrl().getUrl();
                        callback.onFailure(DebugServerException.INSTANCE.makeGeneric(url, "Could not connect to development server.", "URL: " + url, e));
                        return;
                    }
                }
                BundleDownloader.this.downloadBundleFromURLCall = null;
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call2, Response response) throws IOException {
                ResponseBody responseBody;
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = response;
                BundleDownloader bundleDownloader = BundleDownloader.this;
                File file = outputFile;
                BundleInfo bundleInfo2 = bundleInfo;
                DevBundleDownloadListener devBundleDownloadListener = callback;
                try {
                    Response resp = response2;
                    if (bundleDownloader.downloadBundleFromURLCall != null) {
                        Call call3 = bundleDownloader.downloadBundleFromURLCall;
                        if (!(call3 != null && call3.getCanceled())) {
                            bundleDownloader.downloadBundleFromURLCall = null;
                            String url = resp.getRequest().getUrl().getUrl();
                            String strHeader$default = Response.header$default(resp, "content-type", null, 2, null);
                            if (strHeader$default == null) {
                                strHeader$default = "";
                            }
                            String contentType = strHeader$default;
                            Pattern regex = Pattern.compile("multipart/mixed;.*boundary=\"([^\"]+)\"");
                            Matcher match = regex.matcher(contentType);
                            if ((contentType.length() > 0) && match.find()) {
                                String boundary = (String) Assertions.assertNotNull(match.group(1));
                                Intrinsics.checkNotNull(boundary);
                                bundleDownloader.processMultipartResponse(url, resp, boundary, file, bundleInfo2, devBundleDownloadListener);
                            } else {
                                ResponseBody body = resp.getBody();
                                if (body != null) {
                                    ResponseBody responseBody2 = body;
                                    try {
                                        ResponseBody it = responseBody2;
                                        try {
                                            try {
                                                try {
                                                    responseBody = responseBody2;
                                                    try {
                                                        bundleDownloader.processBundleResult(url, resp.getCode(), resp.getHeaders(), it.getBodySource(), file, bundleInfo2, devBundleDownloadListener);
                                                        Unit unit = Unit.INSTANCE;
                                                        CloseableKt.closeFinally(responseBody, null);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        Throwable th2 = th;
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            CloseableKt.closeFinally(responseBody, th2);
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    responseBody = responseBody2;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                responseBody = responseBody2;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            responseBody = responseBody2;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        responseBody = responseBody2;
                                    }
                                } else {
                                    devBundleDownloadListener.onFailure(DebugServerException.INSTANCE.makeGeneric(url, "Development server response body was empty.", "URL: " + url, null));
                                }
                            }
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(response2, null);
                            return;
                        }
                    }
                    bundleDownloader.downloadBundleFromURLCall = null;
                    CloseableKt.closeFinally(response2, null);
                } catch (Throwable th8) {
                    try {
                        throw th8;
                    } catch (Throwable th9) {
                        CloseableKt.closeFinally(response2, th8);
                        throw th9;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processMultipartResponse(final String url, final Response response, String boundary, final File outputFile, final BundleInfo bundleInfo, final DevBundleDownloadListener callback) throws IOException {
        ResponseBody responseBody = response.getBody();
        if (responseBody == null) {
            callback.onFailure(new DebugServerException(StringsKt.trimIndent("\n                    Error while reading multipart response.\n\n                    Response body was empty: " + response.getCode() + "\n\n                    URL: " + url + "\n\n\n                    ")));
            return;
        }
        BufferedSource source = responseBody.getBodySource();
        MultipartStreamReader bodyReader = new MultipartStreamReader(source, boundary);
        boolean completed = bodyReader.readAllParts(new MultipartStreamReader.ChunkListener() { // from class: com.facebook.react.devsupport.BundleDownloader$processMultipartResponse$completed$1
            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkComplete(Map<String, String> headers, BufferedSource body, boolean isLastChunk) throws IOException {
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(body, "body");
                if (isLastChunk) {
                    String str = headers.get("X-Http-Status");
                    int status = (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? response.getCode() : intOrNull.intValue();
                    this.processBundleResult(url, status, Headers.INSTANCE.m2393deprecated_of(headers), body, outputFile, bundleInfo, callback);
                    return;
                }
                String contentType = headers.get("Content-Type");
                if (contentType == null || !BundleDownloader.INSTANCE.isJsonContentType(contentType)) {
                    return;
                }
                try {
                    JSONObject progress = new JSONObject(body.readUtf8());
                    String status2 = progress.has("status") ? progress.getString("status") : "Bundling";
                    Integer done = progress.has("done") ? Integer.valueOf(progress.getInt("done")) : null;
                    Integer total = progress.has("total") ? Integer.valueOf(progress.getInt("total")) : null;
                    Integer percent = progress.has("percent") ? Integer.valueOf(progress.getInt("percent")) : null;
                    callback.onProgress(status2, done, total, percent);
                } catch (JSONException e) {
                    FLog.e(ReactConstants.TAG, "Error parsing progress JSON.", e);
                }
            }

            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkProgress(Map<String, String> headers, long loaded, long total) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                String contentType = headers.get("Content-Type");
                if (contentType != null && BundleDownloader.INSTANCE.isJavaScriptContentType(contentType)) {
                    callback.onProgress("Downloading", Integer.valueOf((int) (loaded / 1024)), Integer.valueOf((int) (total / 1024)), null);
                }
            }
        });
        if (!completed) {
            callback.onFailure(new DebugServerException(StringsKt.trimIndent("\n                    Error while reading multipart response.\n\n                    Response code: " + response.getCode() + "\n\n                    URL: " + url + "\n\n\n                    ")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processBundleResult(String url, int statusCode, Headers headers, BufferedSource body, File outputFile, BundleInfo bundleInfo, DevBundleDownloadListener callback) throws IOException {
        if (statusCode != 200) {
            String bodyString = body.readUtf8();
            DebugServerException debugServerException = DebugServerException.INSTANCE.parse(url, bodyString);
            if (debugServerException != null) {
                callback.onFailure(debugServerException);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("The development server returned response error code: ").append(statusCode).append("\n\n").append("URL: ").append(url).append("\n\n").append("Body:\n").append(bodyString);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            callback.onFailure(new DebugServerException(string));
            return;
        }
        if (bundleInfo != null) {
            INSTANCE.populateBundleInfo(url, headers, bundleInfo);
        }
        File tmpFile = new File(outputFile.getPath() + ".tmp");
        if (INSTANCE.storePlainJSInFile(body, tmpFile) && !tmpFile.renameTo(outputFile)) {
            throw new IOException("Couldn't rename " + tmpFile + " to " + outputFile);
        }
        callback.onSuccess();
    }

    /* JADX INFO: compiled from: BundleDownloader.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader$Companion;", "", "<init>", "()V", "TAG", "", "FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER", "", "storePlainJSInFile", "", "body", "Lokio/BufferedSource;", "outputFile", "Ljava/io/File;", "populateBundleInfo", "", "url", "headers", "Lokhttp3/Headers;", "bundleInfo", "Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "isJsonContentType", "value", "isJavaScriptContentType", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean storePlainJSInFile(BufferedSource body, File outputFile) throws IOException {
            Sink sink = DeprecatedUpgrade.getOkio().sink(outputFile);
            try {
                Sink sink2 = sink;
                body.readAll(sink2);
                CloseableKt.closeFinally(sink, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(sink, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void populateBundleInfo(String url, Headers headers, BundleInfo bundleInfo) {
            bundleInfo.set_url$ReactAndroid(url);
            String filesChangedCountStr = headers.get("X-Metro-Files-Changed-Count");
            if (filesChangedCountStr != null) {
                try {
                    bundleInfo.setFilesChangedCount$ReactAndroid(Integer.parseInt(filesChangedCountStr));
                } catch (NumberFormatException e) {
                    bundleInfo.setFilesChangedCount$ReactAndroid(-2);
                    FLog.e(BundleDownloader.TAG, "Can't populate bundle info: ", e);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isJsonContentType(String value) {
            return StringsKt.startsWith$default(value, "application/json", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isJavaScriptContentType(String value) {
            return StringsKt.startsWith$default(value, "application/javascript", false, 2, (Object) null);
        }
    }
}
