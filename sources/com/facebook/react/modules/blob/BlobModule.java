package com.facebook.react.modules.blob;

import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.common.util.UriUtil;
import com.facebook.fbjni.BuildConfig;
import com.facebook.fbreact.specs.NativeBlobModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.turbomodule.core.interfaces.BindingsInstallerHolder;
import com.facebook.react.turbomodule.core.interfaces.TurboModuleWithJSIBindings;
import com.facebook.soloader.SoLoader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.ByteString;

/* JADX INFO: compiled from: BlobModule.kt */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "BlobModule")
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0003\f\u0013\u0016\b\u0007\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\nJ\u0016\u0010\u001b\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\tJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\tH\u0007J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\tH\u0007J\u0010\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020$J\"\u0010\"\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&J\u0010\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020)J\u0010\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020$H\u0002J\u0012\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020$H\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010+\u001a\u00020$H\u0002J\u0010\u0010/\u001a\u00020\t2\u0006\u0010+\u001a\u00020$H\u0002J\b\u00104\u001a\u00020\u001dH\u0016J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020.H\u0016J\u0010\u00107\u001a\u00020\u001d2\u0006\u00106\u001a\u00020.H\u0016J\u0018\u00108\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\u0006\u00106\u001a\u00020.H\u0016J\u0018\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\tH\u0016J\u0010\u0010<\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\tH\u0016J\t\u0010=\u001a\u00020>H\u0097 R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0016\u00100\u001a\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u0006@"}, d2 = {"Lcom/facebook/react/modules/blob/BlobModule;", "Lcom/facebook/fbreact/specs/NativeBlobModuleSpec;", "Lcom/facebook/react/turbomodule/core/interfaces/TurboModuleWithJSIBindings;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "blobs", "Ljava/util/HashMap;", "", "", "webSocketContentHandler", "com/facebook/react/modules/blob/BlobModule$webSocketContentHandler$1", "Lcom/facebook/react/modules/blob/BlobModule$webSocketContentHandler$1;", "networkingUriHandler", "Lcom/facebook/react/modules/network/NetworkingModule$UriHandler;", "getNetworkingUriHandler$ReactAndroid", "()Lcom/facebook/react/modules/network/NetworkingModule$UriHandler;", "networkingRequestBodyHandler", "com/facebook/react/modules/blob/BlobModule$networkingRequestBodyHandler$1", "Lcom/facebook/react/modules/blob/BlobModule$networkingRequestBodyHandler$1;", "networkingResponseHandler", "com/facebook/react/modules/blob/BlobModule$networkingResponseHandler$1", "Lcom/facebook/react/modules/blob/BlobModule$networkingResponseHandler$1;", "getTypedExportedConstants", "", "", "store", UriUtil.DATA_SCHEME, "", "blobId", "getLengthOfBlob", "", "remove", "resolve", "uri", "Landroid/net/Uri;", TypedValues.Cycle.S_WAVE_OFFSET, "", "size", "blob", "Lcom/facebook/react/bridge/ReadableMap;", "getBytesFromUri", "contentUri", "getNameFromUri", "getLastModifiedFromUri", "", "getMimeTypeFromUri", "webSocketModule", "Lcom/facebook/react/modules/websocket/WebSocketModule;", "getWebSocketModule", "()Lcom/facebook/react/modules/websocket/WebSocketModule;", "addNetworkingHandler", "addWebSocketHandler", "idDouble", "removeWebSocketHandler", "sendOverSocket", "createFromParts", "parts", "Lcom/facebook/react/bridge/ReadableArray;", BuildConfig.BUILD_TYPE, "getBindingsInstaller", "Lcom/facebook/react/turbomodule/core/interfaces/BindingsInstallerHolder;", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlobModule extends NativeBlobModuleSpec implements TurboModuleWithJSIBindings {
    public static final String NAME = "BlobModule";
    private final HashMap<String, byte[]> blobs;
    private final BlobModule$networkingRequestBodyHandler$1 networkingRequestBodyHandler;
    private final BlobModule$networkingResponseHandler$1 networkingResponseHandler;
    private final NetworkingModule.UriHandler networkingUriHandler;
    private final BlobModule$webSocketContentHandler$1 webSocketContentHandler;

    @Override // com.facebook.react.turbomodule.core.interfaces.TurboModuleWithJSIBindings
    public native BindingsInstallerHolder getBindingsInstaller();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.facebook.react.modules.blob.BlobModule$webSocketContentHandler$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.facebook.react.modules.blob.BlobModule$networkingRequestBodyHandler$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.facebook.react.modules.blob.BlobModule$networkingResponseHandler$1] */
    public BlobModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.blobs = new HashMap<>();
        this.webSocketContentHandler = new WebSocketModule.ContentHandler() { // from class: com.facebook.react.modules.blob.BlobModule$webSocketContentHandler$1
            @Override // com.facebook.react.modules.websocket.WebSocketModule.ContentHandler
            public void onMessage(String text, WritableMap params) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(params, "params");
                params.putString(UriUtil.DATA_SCHEME, text);
            }

            @Override // com.facebook.react.modules.websocket.WebSocketModule.ContentHandler
            public void onMessage(ByteString byteString, WritableMap params) {
                Intrinsics.checkNotNullParameter(byteString, "byteString");
                Intrinsics.checkNotNullParameter(params, "params");
                byte[] data = byteString.toByteArray();
                BlobModule blobModule = this.this$0;
                WritableMap map$iv = Arguments.createMap();
                ReadableMapBuilder $this$onMessage_u24lambda_u240 = new ReadableMapBuilder(map$iv);
                $this$onMessage_u24lambda_u240.put("blobId", blobModule.store(data));
                $this$onMessage_u24lambda_u240.put(TypedValues.Cycle.S_WAVE_OFFSET, 0);
                $this$onMessage_u24lambda_u240.put("size", data.length);
                WritableMap blob = map$iv;
                params.putMap(UriUtil.DATA_SCHEME, blob);
                params.putString("type", "blob");
            }
        };
        this.networkingUriHandler = new NetworkingModule.UriHandler() { // from class: com.facebook.react.modules.blob.BlobModule$networkingUriHandler$1
            @Override // com.facebook.react.modules.network.NetworkingModule.UriHandler
            public boolean supports(Uri uri, String responseType) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                String scheme = uri.getScheme();
                boolean isRemote = Intrinsics.areEqual(scheme, UriUtil.HTTP_SCHEME) || Intrinsics.areEqual(scheme, UriUtil.HTTPS_SCHEME);
                return !isRemote && Intrinsics.areEqual(responseType, "blob");
            }

            @Override // com.facebook.react.modules.network.NetworkingModule.UriHandler
            public Pair<WritableMap, byte[]> fetch(Uri uri) throws IOException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                byte[] data = this.this$0.getBytesFromUri(uri);
                WritableMap blob = Arguments.createMap();
                blob.putString("blobId", this.this$0.store(data));
                blob.putInt(TypedValues.Cycle.S_WAVE_OFFSET, 0);
                blob.putInt("size", data.length);
                blob.putString("type", this.this$0.getMimeTypeFromUri(uri));
                blob.putString("name", this.this$0.getNameFromUri(uri));
                blob.putDouble("lastModified", this.this$0.getLastModifiedFromUri(uri));
                return TuplesKt.to(blob, data);
            }
        };
        this.networkingRequestBodyHandler = new NetworkingModule.RequestBodyHandler() { // from class: com.facebook.react.modules.blob.BlobModule$networkingRequestBodyHandler$1
            @Override // com.facebook.react.modules.network.NetworkingModule.RequestBodyHandler
            public boolean supports(ReadableMap map) {
                Intrinsics.checkNotNullParameter(map, "map");
                return map.hasKey("blob");
            }

            @Override // com.facebook.react.modules.network.NetworkingModule.RequestBodyHandler
            public RequestBody toRequestBody(ReadableMap map, String contentType) {
                Intrinsics.checkNotNullParameter(map, "map");
                String type = contentType;
                if (map.hasKey("type")) {
                    String string = map.getString("type");
                    if (!(string == null || string.length() == 0)) {
                        type = map.getString("type");
                    }
                }
                if (type == null) {
                    type = "application/octet-stream";
                }
                ReadableMap blob = map.getMap("blob");
                if (blob == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                byte[] bytes = this.this$0.resolve(blob.getString("blobId"), blob.getInt(TypedValues.Cycle.S_WAVE_OFFSET), blob.getInt("size"));
                if (bytes != null) {
                    return RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.m2421deprecated_parse(type), bytes, 0, 0, 12, (Object) null);
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
        };
        this.networkingResponseHandler = new NetworkingModule.ResponseHandler() { // from class: com.facebook.react.modules.blob.BlobModule$networkingResponseHandler$1
            @Override // com.facebook.react.modules.network.NetworkingModule.ResponseHandler
            public boolean supports(String responseType) {
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                return Intrinsics.areEqual(responseType, "blob");
            }

            @Override // com.facebook.react.modules.network.NetworkingModule.ResponseHandler
            public WritableMap toResponseData(byte[] data) {
                Intrinsics.checkNotNullParameter(data, "data");
                WritableMap blob = Arguments.createMap();
                blob.putString("blobId", this.this$0.store(data));
                blob.putInt(TypedValues.Cycle.S_WAVE_OFFSET, 0);
                blob.putInt("size", data.length);
                return blob;
            }
        };
    }

    /* JADX INFO: renamed from: getNetworkingUriHandler$ReactAndroid, reason: from getter */
    public final NetworkingModule.UriHandler getNetworkingUriHandler() {
        return this.networkingUriHandler;
    }

    @Override // com.facebook.fbreact.specs.NativeBlobModuleSpec
    public Map<String, Object> getTypedExportedConstants() {
        Resources resources = getReactApplicationContext().getResources();
        String packageName = getReactApplicationContext().getPackageName();
        int resourceId = resources.getIdentifier("blob_provider_authority", TypedValues.Custom.S_STRING, packageName);
        return resourceId == 0 ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("BLOB_URI_SCHEME", UriUtil.LOCAL_CONTENT_SCHEME), TuplesKt.to("BLOB_URI_HOST", resources.getString(resourceId)));
    }

    public final String store(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String blobId = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(blobId, "toString(...)");
        store(data, blobId);
        return blobId;
    }

    public final void store(byte[] data, String blobId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(blobId, "blobId");
        synchronized (this.blobs) {
            this.blobs.put(blobId, data);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final long getLengthOfBlob(String blobId) {
        long length;
        Intrinsics.checkNotNullParameter(blobId, "blobId");
        synchronized (this.blobs) {
            byte[] data = this.blobs.get(blobId);
            length = data != null ? data.length : 0L;
        }
        return length;
    }

    public final void remove(String blobId) {
        Intrinsics.checkNotNullParameter(blobId, "blobId");
        synchronized (this.blobs) {
            this.blobs.remove(blobId);
        }
    }

    public final byte[] resolve(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String blobId = uri.getLastPathSegment();
        int offset = 0;
        int size = -1;
        String offsetParam = uri.getQueryParameter(TypedValues.Cycle.S_WAVE_OFFSET);
        if (offsetParam != null) {
            offset = Integer.parseInt(offsetParam);
        }
        String sizeParam = uri.getQueryParameter("size");
        if (sizeParam != null) {
            size = Integer.parseInt(sizeParam);
        }
        return resolve(blobId, offset, size);
    }

    public final byte[] resolve(String blobId, int offset, int size) {
        synchronized (this.blobs) {
            byte[] data = this.blobs.get(blobId);
            if (data == null) {
                return null;
            }
            int newSize = size;
            if (newSize == -1) {
                newSize = data.length - offset;
            }
            if (offset <= 0 && newSize == data.length) {
                return data;
            }
            return Arrays.copyOfRange(data, offset, offset + newSize);
        }
    }

    public final byte[] resolve(ReadableMap blob) {
        Intrinsics.checkNotNullParameter(blob, "blob");
        return resolve(blob.getString("blobId"), blob.getInt(TypedValues.Cycle.S_WAVE_OFFSET), blob.getInt("size"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] getBytesFromUri(Uri contentUri) throws IOException {
        InputStream inputStream = getReactApplicationContext().getContentResolver().openInputStream(contentUri);
        if (inputStream == null) {
            throw new FileNotFoundException("File not found for " + contentUri);
        }
        try {
            byte[] buffer = new byte[Math.max(1024, inputStream.available())];
            Ref.IntRef len = new Ref.IntRef();
            byte[] prevBuffer = new byte[1024];
            int prevLen = 0;
            ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
            while (true) {
                int it = inputStream.read(buffer);
                len.element = it;
                if (it == -1) {
                    break;
                }
                byteBuffer.write(prevBuffer, 0, prevLen);
                byte[] temp = prevBuffer;
                prevBuffer = buffer;
                buffer = temp;
                prevLen = len.element;
            }
            if (byteBuffer.size() != 0 || prevBuffer.length != prevLen) {
                byteBuffer.write(prevBuffer, 0, prevLen);
                byte[] byteArray = byteBuffer.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                inputStream.close();
                return byteArray;
            }
            inputStream.close();
            return prevBuffer;
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getNameFromUri(Uri contentUri) {
        if (Intrinsics.areEqual(contentUri.getScheme(), "file")) {
            return contentUri.getLastPathSegment();
        }
        String[] projection = {"_display_name"};
        Cursor metaCursor = getReactApplicationContext().getContentResolver().query(contentUri, projection, null, null, null);
        if (metaCursor != null) {
            Cursor cursor = metaCursor;
            try {
                Cursor it = cursor;
                if (!it.moveToFirst()) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } else {
                    String string = it.getString(0);
                    CloseableKt.closeFinally(cursor, null);
                    return string;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        return contentUri.getLastPathSegment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double getLastModifiedFromUri(Uri contentUri) {
        if (Intrinsics.areEqual(contentUri.getScheme(), "file")) {
            return new File(contentUri.toString()).lastModified();
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMimeTypeFromUri(Uri contentUri) {
        String ext;
        String type = getReactApplicationContext().getContentResolver().getType(contentUri);
        if (type == null && (ext = MimeTypeMap.getFileExtensionFromUrl(contentUri.getPath())) != null) {
            type = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
        }
        return type == null ? "" : type;
    }

    private final WebSocketModule getWebSocketModule() {
        return (WebSocketModule) getReactApplicationContext().getNativeModule(WebSocketModule.class);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobModuleSpec
    public void addNetworkingHandler() {
        NativeModule nativeModule = getReactApplicationContext().getNativeModule((Class<NativeModule>) NetworkingModule.class);
        if (nativeModule == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        NetworkingModule networkingModule = (NetworkingModule) nativeModule;
        networkingModule.addUriHandler$ReactAndroid(this.networkingUriHandler);
        networkingModule.addRequestBodyHandler$ReactAndroid(this.networkingRequestBodyHandler);
        networkingModule.addResponseHandler$ReactAndroid(this.networkingResponseHandler);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobModuleSpec
    public void addWebSocketHandler(double idDouble) {
        int id = (int) idDouble;
        WebSocketModule webSocketModule = getWebSocketModule();
        if (webSocketModule != null) {
            webSocketModule.setContentHandler(id, this.webSocketContentHandler);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobModuleSpec
    public void removeWebSocketHandler(double idDouble) {
        int id = (int) idDouble;
        WebSocketModule webSocketModule = getWebSocketModule();
        if (webSocketModule != null) {
            webSocketModule.setContentHandler(id, null);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobModuleSpec
    public void sendOverSocket(ReadableMap blob, double idDouble) {
        byte[] data;
        Intrinsics.checkNotNullParameter(blob, "blob");
        int id = (int) idDouble;
        WebSocketModule it = getWebSocketModule();
        if (it != null && (data = resolve(blob.getString("blobId"), blob.getInt(TypedValues.Cycle.S_WAVE_OFFSET), blob.getInt("size"))) != null) {
            ByteString.Companion companion = ByteString.INSTANCE;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(data);
            Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
            it.sendBinary(companion.m2487deprecated_of(byteBufferWrap), id);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobModuleSpec
    public void createFromParts(ReadableArray parts, String blobId) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(blobId, "blobId");
        int totalBlobSize = 0;
        ArrayList partList = new ArrayList(parts.size());
        int size = parts.size();
        for (int i = 0; i < size; i++) {
            ReadableMap part = parts.getMap(i);
            if (part == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            String type = part.getString("type");
            if (type == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            if (Intrinsics.areEqual(type, "blob")) {
                ReadableMap blob = part.getMap(UriUtil.DATA_SCHEME);
                if (blob == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                totalBlobSize += blob.getInt("size");
                byte[] bArrResolve = resolve(blob);
                if (bArrResolve == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                partList.add(i, bArrResolve);
            } else {
                if (!Intrinsics.areEqual(type, TypedValues.Custom.S_STRING)) {
                    throw new IllegalArgumentException("Invalid type for blob: " + part.getString("type"));
                }
                String data = part.getString(UriUtil.DATA_SCHEME);
                if (data == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = data.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                totalBlobSize += bytes.length;
                partList.add(i, bytes);
            }
        }
        ByteBuffer buffer = ByteBuffer.allocate(totalBlobSize);
        Iterator it = partList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            buffer.put((byte[]) next);
        }
        byte[] bArrArray = buffer.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        store(bArrArray, blobId);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobModuleSpec
    public void release(String blobId) {
        Intrinsics.checkNotNullParameter(blobId, "blobId");
        remove(blobId);
    }

    static {
        SoLoader.loadLibrary("reactnativeblob");
    }
}
