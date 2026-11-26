package expo.modules.filesystem.legacy;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.documentfile.provider.DocumentFile;
import com.facebook.common.util.UriUtil;
import com.facebook.react.bridge.BaseJavaModule;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.IOUtils;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: FileSystemLegacyModule.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0005Z[\\]^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0019H\u0017J\f\u0010\u001a\u001a\u00020\u001b*\u00020\u001cH\u0002J\f\u0010\u001d\u001a\u00020\u001b*\u00020\u001cH\u0002J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\tH\u0002J\u001a\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\u0006\u0010%\u001a\u00020\u001cH\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010%\u001a\u00020\u001cH\u0002J \u0010'\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0014H\u0002J\u0018\u0010'\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\"H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010%\u001a\u00020\u001cH\u0002J\u0012\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u0014H\u0003J \u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\tH\u0002J(\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002J \u0010>\u001a\u00020?2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u00105\u001a\u00020\tH\u0002J\u0018\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020CH\u0082@¢\u0006\u0002\u0010DJ\u0010\u0010H\u001a\u00020\u00142\u0006\u00105\u001a\u00020\tH\u0002J\u0010\u0010I\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\tH\u0002J\u0010\u0010J\u001a\u00020K2\u0006\u00105\u001a\u00020\tH\u0002J\u001c\u0010L\u001a\u00020+2\u0006\u0010%\u001a\u00020\u001c2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0014H\u0002J\u001a\u0010N\u001a\u00020O2\u0006\u0010%\u001a\u00020\u001c2\b\b\u0002\u0010P\u001a\u000203H\u0002J\u0012\u0010Q\u001a\u0004\u0018\u0001002\u0006\u0010%\u001a\u00020\u001cH\u0002J\f\u0010R\u001a\u00020\t*\u00020\u001cH\u0002J\u0010\u0010U\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u0014H\u0002J\u0010\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010E\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0018\u0010S\u001a\u000203*\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006_"}, d2 = {"Lexpo/modules/filesystem/legacy/FileSystemLegacyModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "filesDirectory", "Ljava/io/File;", "getFilesDirectory", "()Ljava/io/File;", "cacheDirectory", "getCacheDirectory", "client", "Lokhttp3/OkHttpClient;", "dirPermissionsRequest", "Lexpo/modules/kotlin/Promise;", "taskHandlers", "", "", "Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$TaskHandler;", "moduleCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "checkIfFileExists", "", "Landroid/net/Uri;", "checkIfFileDirExists", "ensureDirExists", "dir", "permissionsForPath", "Ljava/util/EnumSet;", "Lexpo/modules/kotlin/services/FilePermissionService$Permission;", "path", "permissionsForUri", "uri", "permissionsForSAFUri", "ensurePermission", "permission", "errorMsg", "openAssetInputStream", "Ljava/io/InputStream;", "openResourceInputStream", "resourceName", "transformFilesFromSAF", "documentFile", "Landroidx/documentfile/provider/DocumentFile;", "outputDir", "copy", "", "contentUriFromFile", "file", "createUploadRequest", "Lokhttp3/Request;", "url", "fileUriString", "options", "Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;", "decorator", "Lexpo/modules/filesystem/legacy/RequestBodyDecorator;", "createRequestBody", "Lokhttp3/RequestBody;", "downloadResumableTask", "", "params", "Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$DownloadResumableTaskParams;", "(Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$DownloadResumableTaskParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "okHttpClient", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "md5", "forceDelete", "getFileSize", "", "getInputStream", "uriStr", "getOutputStream", "Ljava/io/OutputStream;", "append", "getNearestSAFFile", "toFile", "isSAFUri", "(Landroid/net/Uri;)Z", "parseFileUri", "translateHeaders", "Landroid/os/Bundle;", "headers", "Lokhttp3/Headers;", "DownloadResumableTaskParams", "TaskHandler", "DownloadTaskHandler", "ProgressResponseBody", "ProgressListener", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FileSystemLegacyModule extends Module {
    private OkHttpClient client;
    private Promise dirPermissionsRequest;
    private final Map<String, TaskHandler> taskHandlers = new HashMap();
    private final CoroutineScope moduleCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());

    /* JADX INFO: compiled from: FileSystemLegacyModule.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$ProgressListener;", "", "update", "", "bytesRead", "", "contentLength", "done", "", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ProgressListener {
        void update(long bytesRead, long contentLength, boolean done);
    }

    /* JADX INFO: compiled from: FileSystemLegacyModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FileSystemUploadType.values().length];
            try {
                iArr[FileSystemUploadType.BINARY_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FileSystemUploadType.MULTIPART.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.AppContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.AppContextLost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getFilesDirectory() {
        return getAppContext().getPersistentFilesDirectory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDirectory() {
        return getAppContext().getCacheDirectory();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:124:0x03d2
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // expo.modules.kotlin.modules.Module
    public expo.modules.kotlin.modules.ModuleDefinitionData definition() {
        /*
            Method dump skipped, instruction units count: 8881
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.legacy.FileSystemLegacyModule.definition():expo.modules.kotlin.modules.ModuleDefinitionData");
    }

    private final void checkIfFileExists(Uri $this$checkIfFileExists) throws IOException {
        File file = toFile($this$checkIfFileExists);
        if (!file.exists()) {
            throw new IOException("Directory for '" + file.getPath() + "' doesn't exist.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIfFileDirExists(Uri $this$checkIfFileDirExists) throws IOException {
        File file = toFile($this$checkIfFileDirExists);
        File dir = file.getParentFile();
        if (dir == null || !dir.exists()) {
            throw new IOException("Directory for '" + file.getPath() + "' doesn't exist. Please make sure directory '" + file.getParent() + "' exists before calling downloadAsync.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureDirExists(File dir) throws IOException {
        if (!dir.isDirectory() && !dir.mkdirs()) {
            throw new IOException("Couldn't create directory '" + dir + "'");
        }
    }

    private final EnumSet<FilePermissionService.Permission> permissionsForPath(String path) {
        if (path == null) {
            return null;
        }
        return getAppContext().getFilePermission().getPathPermissions(getContext(), path);
    }

    private final EnumSet<FilePermissionService.Permission> permissionsForUri(Uri uri) {
        if (isSAFUri(uri)) {
            return permissionsForSAFUri(uri);
        }
        if (!Intrinsics.areEqual(uri.getScheme(), UriUtil.LOCAL_CONTENT_SCHEME) && !Intrinsics.areEqual(uri.getScheme(), UriUtil.LOCAL_ASSET_SCHEME)) {
            if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                return permissionsForPath(uri.getPath());
            }
            return uri.getScheme() == null ? EnumSet.of(FilePermissionService.Permission.READ) : EnumSet.noneOf(FilePermissionService.Permission.class);
        }
        return EnumSet.of(FilePermissionService.Permission.READ);
    }

    private final EnumSet<FilePermissionService.Permission> permissionsForSAFUri(Uri uri) {
        DocumentFile documentFile = getNearestSAFFile(uri);
        EnumSet<FilePermissionService.Permission> enumSetNoneOf = EnumSet.noneOf(FilePermissionService.Permission.class);
        if (documentFile != null) {
            if (documentFile.canRead()) {
                enumSetNoneOf.add(FilePermissionService.Permission.READ);
            }
            if (documentFile.canWrite()) {
                enumSetNoneOf.add(FilePermissionService.Permission.WRITE);
            }
        }
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "apply(...)");
        return enumSetNoneOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensurePermission(Uri uri, FilePermissionService.Permission permission, String errorMsg) throws IOException {
        EnumSet<FilePermissionService.Permission> enumSetPermissionsForUri = permissionsForUri(uri);
        boolean z = false;
        if (enumSetPermissionsForUri != null && enumSetPermissionsForUri.contains(permission)) {
            z = true;
        }
        if (!z) {
            throw new IOException(errorMsg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensurePermission(Uri uri, FilePermissionService.Permission permission) throws IOException {
        if (permission == FilePermissionService.Permission.READ) {
            ensurePermission(uri, permission, "Location '" + uri + "' isn't readable.");
        }
        if (permission == FilePermissionService.Permission.WRITE) {
            ensurePermission(uri, permission, "Location '" + uri + "' isn't writable.");
        }
        ensurePermission(uri, permission, "Location '" + uri + "' doesn't have permission '" + permission.name() + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream openAssetInputStream(Uri uri) throws IOException {
        String path = uri.getPath();
        if (path == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        String asset = path.substring(1);
        Intrinsics.checkNotNullExpressionValue(asset, "substring(...)");
        InputStream inputStreamOpen = getContext().getAssets().open(asset);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return inputStreamOpen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream openResourceInputStream(String resourceName) throws IOException {
        int resourceId = getContext().getResources().getIdentifier(resourceName, "raw", getContext().getPackageName());
        if (resourceId == 0 && (resourceId = getContext().getResources().getIdentifier(resourceName, "drawable", getContext().getPackageName())) == 0) {
            throw new FileNotFoundException("No resource found with the name '" + resourceName + "'");
        }
        InputStream inputStreamOpenRawResource = getContext().getResources().openRawResource(resourceId);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void transformFilesFromSAF(DocumentFile documentFile, File outputDir, boolean copy) throws IOException {
        if (documentFile.exists()) {
            if (!outputDir.isDirectory()) {
                File it = outputDir.getParentFile();
                if (it != null && !it.exists() && !it.mkdirs()) {
                    throw new IOException("Couldn't create folder in output dir.");
                }
            } else if (!outputDir.exists() && !outputDir.mkdirs()) {
                throw new IOException("Couldn't create folder in output dir.");
            }
            if (documentFile.isDirectory()) {
                for (DocumentFile file : documentFile.listFiles()) {
                    Intrinsics.checkNotNull(file);
                    transformFilesFromSAF(file, outputDir, copy);
                }
                if (copy) {
                    return;
                }
                documentFile.delete();
                return;
            }
            String it2 = documentFile.getName();
            if (it2 != null) {
                File newFile = outputDir.isDirectory() ? new File(outputDir.getPath(), it2) : new File(outputDir.getPath());
                InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(documentFile.getUri());
                try {
                    InputStream in = inputStreamOpenInputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream(newFile);
                    try {
                        FileOutputStream out = fileOutputStream;
                        IOUtils.copy(in, out);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        if (copy) {
                            return;
                        }
                        documentFile.delete();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Uri contentUriFromFile(File file) throws XmlPullParserException, IOException {
        Uri uriForFile = FileProvider.getUriForFile(getAppContext().getThrowingActivity().getApplication(), getAppContext().getThrowingActivity().getApplication().getPackageName() + ".FileSystemFileProvider", file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request createUploadRequest(String url, String fileUriString, FileSystemUploadOptions options, RequestBodyDecorator decorator) throws IOException {
        Uri fileUri = Uri.parse(FileSystemLegacyModuleKt.slashifyFilePath(fileUriString));
        Intrinsics.checkNotNull(fileUri);
        ensurePermission(fileUri, FilePermissionService.Permission.READ);
        checkIfFileExists(fileUri);
        Request.Builder requestBuilder = new Request.Builder().url(url);
        Map<String, String> headers = options.getHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                requestBuilder.addHeader(key, value);
            }
        }
        RequestBody body = createRequestBody(options, decorator, toFile(fileUri));
        HttpMethod it = options.getHttpMethod();
        return requestBuilder.method(it.getValue(), body).build();
    }

    private final RequestBody createRequestBody(FileSystemUploadOptions options, RequestBodyDecorator decorator, File file) {
        switch (WhenMappings.$EnumSwitchMapping$0[options.getUploadType().ordinal()]) {
            case 1:
                return decorator.decorate(RequestBody.INSTANCE.create(file, (MediaType) null));
            case 2:
                MultipartBody.Builder bodyBuilder = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM);
                Map<String, String> parameters = options.getParameters();
                if (parameters != null) {
                    for (Map.Entry<String, String> entry : parameters.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        bodyBuilder.addFormDataPart(key, value.toString());
                    }
                }
                String mimeType = options.getMimeType();
                if (mimeType == null) {
                    mimeType = URLConnection.guessContentTypeFromName(file.getName());
                    Intrinsics.checkNotNullExpressionValue(mimeType, "guessContentTypeFromName(...)");
                }
                String fieldName = options.getFieldName();
                if (fieldName == null) {
                    fieldName = file.getName();
                }
                Intrinsics.checkNotNull(fieldName);
                bodyBuilder.addFormDataPart(fieldName, file.getName(), decorator.decorate(RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse(mimeType))));
                return bodyBuilder.build();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FileSystemLegacyModule.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$DownloadResumableTaskParams;", "", "options", "Lexpo/modules/filesystem/legacy/DownloadOptionsLegacy;", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "file", "Ljava/io/File;", "isResume", "", BaseJavaModule.METHOD_TYPE_PROMISE, "Lexpo/modules/kotlin/Promise;", "<init>", "(Lexpo/modules/filesystem/legacy/DownloadOptionsLegacy;Lokhttp3/Call;Ljava/io/File;ZLexpo/modules/kotlin/Promise;)V", "getOptions", "()Lexpo/modules/filesystem/legacy/DownloadOptionsLegacy;", "getCall", "()Lokhttp3/Call;", "getFile", "()Ljava/io/File;", "()Z", "getPromise", "()Lexpo/modules/kotlin/Promise;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class DownloadResumableTaskParams {
        private final Call call;
        private final File file;
        private final boolean isResume;
        private final DownloadOptionsLegacy options;
        private final Promise promise;

        public static /* synthetic */ DownloadResumableTaskParams copy$default(DownloadResumableTaskParams downloadResumableTaskParams, DownloadOptionsLegacy downloadOptionsLegacy, Call call, File file, boolean z, Promise promise, int i, Object obj) {
            if ((i & 1) != 0) {
                downloadOptionsLegacy = downloadResumableTaskParams.options;
            }
            if ((i & 2) != 0) {
                call = downloadResumableTaskParams.call;
            }
            if ((i & 4) != 0) {
                file = downloadResumableTaskParams.file;
            }
            if ((i & 8) != 0) {
                z = downloadResumableTaskParams.isResume;
            }
            if ((i & 16) != 0) {
                promise = downloadResumableTaskParams.promise;
            }
            Promise promise2 = promise;
            File file2 = file;
            return downloadResumableTaskParams.copy(downloadOptionsLegacy, call, file2, z, promise2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DownloadOptionsLegacy getOptions() {
            return this.options;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Call getCall() {
            return this.call;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsResume() {
            return this.isResume;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Promise getPromise() {
            return this.promise;
        }

        public final DownloadResumableTaskParams copy(DownloadOptionsLegacy options, Call call, File file, boolean isResume, Promise promise) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(promise, "promise");
            return new DownloadResumableTaskParams(options, call, file, isResume, promise);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadResumableTaskParams)) {
                return false;
            }
            DownloadResumableTaskParams downloadResumableTaskParams = (DownloadResumableTaskParams) other;
            return Intrinsics.areEqual(this.options, downloadResumableTaskParams.options) && Intrinsics.areEqual(this.call, downloadResumableTaskParams.call) && Intrinsics.areEqual(this.file, downloadResumableTaskParams.file) && this.isResume == downloadResumableTaskParams.isResume && Intrinsics.areEqual(this.promise, downloadResumableTaskParams.promise);
        }

        public int hashCode() {
            return (((((((this.options.hashCode() * 31) + this.call.hashCode()) * 31) + this.file.hashCode()) * 31) + Boolean.hashCode(this.isResume)) * 31) + this.promise.hashCode();
        }

        public String toString() {
            return "DownloadResumableTaskParams(options=" + this.options + ", call=" + this.call + ", file=" + this.file + ", isResume=" + this.isResume + ", promise=" + this.promise + ")";
        }

        public DownloadResumableTaskParams(DownloadOptionsLegacy options, Call call, File file, boolean isResume, Promise promise) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(promise, "promise");
            this.options = options;
            this.call = call;
            this.file = file;
            this.isResume = isResume;
            this.promise = promise;
        }

        public final DownloadOptionsLegacy getOptions() {
            return this.options;
        }

        public final Call getCall() {
            return this.call;
        }

        public final File getFile() {
            return this.file;
        }

        public final boolean isResume() {
            return this.isResume;
        }

        public final Promise getPromise() {
            return this.promise;
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.legacy.FileSystemLegacyModule$downloadResumableTask$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileSystemLegacyModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.filesystem.legacy.FileSystemLegacyModule$downloadResumableTask$2", f = "FileSystemLegacyModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation, Object> {
        final /* synthetic */ DownloadResumableTaskParams $params;
        int label;
        final /* synthetic */ FileSystemLegacyModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DownloadResumableTaskParams downloadResumableTaskParams, FileSystemLegacyModule fileSystemLegacyModule, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$params = downloadResumableTaskParams;
            this.this$0 = fileSystemLegacyModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    DownloadResumableTaskParams downloadResumableTaskParams = this.$params;
                    DownloadOptionsLegacy options = downloadResumableTaskParams.getOptions();
                    Call call = downloadResumableTaskParams.getCall();
                    File file = downloadResumableTaskParams.getFile();
                    boolean isResume = downloadResumableTaskParams.getIsResume();
                    Promise promise = downloadResumableTaskParams.getPromise();
                    try {
                        Response response = call.execute();
                        ResponseBody responseBody = response.body();
                        Intrinsics.checkNotNull(responseBody);
                        BufferedInputStream input = new BufferedInputStream(responseBody.byteStream());
                        FileOutputStream output = new FileOutputStream(file, isResume);
                        byte[] data = new byte[1024];
                        while (true) {
                            int it = input.read(data);
                            if (it == -1) {
                                Bundle result = new Bundle();
                                FileSystemLegacyModule fileSystemLegacyModule = this.this$0;
                                result.putString("uri", Uri.fromFile(file).toString());
                                result.putInt("status", response.code());
                                result.putBundle("headers", fileSystemLegacyModule.translateHeaders(response.headers()));
                                Boolean boolBoxBoolean = Boxing.boxBoolean(options.getMd5());
                                if (!(boolBoxBoolean.booleanValue())) {
                                    boolBoxBoolean = null;
                                }
                                if (boolBoxBoolean != null) {
                                    boolBoxBoolean.booleanValue();
                                    result.putString("md5", fileSystemLegacyModule.md5(file));
                                }
                                response.close();
                                promise.resolve(result);
                                return null;
                            }
                            output.write(data, 0, it);
                        }
                    } catch (Exception e) {
                        if (call.getCanceled()) {
                            promise.resolve((Object) null);
                            return null;
                        }
                        String it2 = e.getMessage();
                        if (it2 != null) {
                            Boxing.boxInt(Log.e(FileSystemLegacyModuleKt.TAG, it2));
                        }
                        promise.reject(FileSystemLegacyModuleKt.TAG, e.getMessage(), e);
                        return null;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadResumableTask(DownloadResumableTaskParams params, Continuation $completion) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(params, this, null), $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FileSystemLegacyModule.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$TaskHandler;", "", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "<init>", "(Lokhttp3/Call;)V", "getCall", "()Lokhttp3/Call;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static class TaskHandler {
        private final Call call;

        public TaskHandler(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
        }

        public final Call getCall() {
            return this.call;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FileSystemLegacyModule.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$DownloadTaskHandler;", "Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$TaskHandler;", "fileUri", "Landroid/net/Uri;", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "<init>", "(Landroid/net/Uri;Lokhttp3/Call;)V", "getFileUri", "()Landroid/net/Uri;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class DownloadTaskHandler extends TaskHandler {
        private final Uri fileUri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadTaskHandler(Uri fileUri, Call call) {
            super(call);
            Intrinsics.checkNotNullParameter(fileUri, "fileUri");
            Intrinsics.checkNotNullParameter(call, "call");
            this.fileUri = fileUri;
        }

        public final Uri getFileUri() {
            return this.fileUri;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FileSystemLegacyModule.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$ProgressResponseBody;", "Lokhttp3/ResponseBody;", "responseBody", "progressListener", "Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$ProgressListener;", "<init>", "(Lokhttp3/ResponseBody;Lexpo/modules/filesystem/legacy/FileSystemLegacyModule$ProgressListener;)V", "bufferedSource", "Lokio/BufferedSource;", "contentType", "Lokhttp3/MediaType;", "contentLength", "", "source", "Lokio/Source;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class ProgressResponseBody extends ResponseBody {
        private BufferedSource bufferedSource;
        private final ProgressListener progressListener;
        private final ResponseBody responseBody;

        public ProgressResponseBody(ResponseBody responseBody, ProgressListener progressListener) {
            Intrinsics.checkNotNullParameter(progressListener, "progressListener");
            this.responseBody = responseBody;
            this.progressListener = progressListener;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            ResponseBody responseBody = this.responseBody;
            if (responseBody != null) {
                return responseBody.get$contentType();
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            ResponseBody responseBody = this.responseBody;
            if (responseBody != null) {
                return responseBody.getContentLength();
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public BufferedSource getBodySource() {
            BufferedSource bufferedSource = this.bufferedSource;
            if (bufferedSource != null) {
                return bufferedSource;
            }
            ResponseBody responseBody = this.responseBody;
            Intrinsics.checkNotNull(responseBody);
            return Okio.buffer(source(responseBody.getBodySource()));
        }

        private final Source source(final Source source) {
            return new ForwardingSource(source) { // from class: expo.modules.filesystem.legacy.FileSystemLegacyModule$ProgressResponseBody$source$1
                private long totalBytesRead;

                public final long getTotalBytesRead() {
                    return this.totalBytesRead;
                }

                public final void setTotalBytesRead(long j) {
                    this.totalBytesRead = j;
                }

                @Override // okio.ForwardingSource, okio.Source
                public long read(Buffer sink, long byteCount) throws IOException {
                    long j;
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    long bytesRead = super.read(sink, byteCount);
                    long j2 = this.totalBytesRead;
                    if (bytesRead != -1) {
                        j = bytesRead;
                    } else {
                        j = 0;
                    }
                    this.totalBytesRead = j2 + j;
                    FileSystemLegacyModule.ProgressListener progressListener = this.progressListener;
                    long j3 = this.totalBytesRead;
                    ResponseBody responseBody = this.responseBody;
                    progressListener.update(j3, responseBody != null ? responseBody.getContentLength() : -1L, bytesRead == -1);
                    return bytesRead;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized OkHttpClient getOkHttpClient() {
        if (this.client == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder().connectTimeout(60L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS);
            this.client = builder.build();
        }
        return this.client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String md5(File file) throws IOException {
        InputStream inputStream = new FileInputStream(file);
        InputStream inputStream2 = inputStream;
        try {
            InputStream it = inputStream2;
            byte[] md5bytes = DigestUtils.md5(it);
            char[] cArrEncodeHex = Hex.encodeHex(md5bytes);
            Intrinsics.checkNotNullExpressionValue(cArrEncodeHex, "encodeHex(...)");
            String str = new String(cArrEncodeHex);
            CloseableKt.closeFinally(inputStream2, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream2, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void forceDelete(File file) throws IOException {
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files == null) {
                throw new IOException("Failed to list contents of " + file);
            }
            IOException exception = null;
            for (File f : files) {
                try {
                    Intrinsics.checkNotNull(f);
                    forceDelete(f);
                } catch (IOException ioe) {
                    exception = ioe;
                }
            }
            if (exception != null) {
                throw exception;
            }
            if (!file.delete()) {
                throw new IOException("Unable to delete directory " + file + ".");
            }
            return;
        }
        if (!file.delete()) {
            throw new IOException("Unable to delete file: " + file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getFileSize(File file) {
        Object accumulator$iv;
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] content = file.listFiles();
        if (content == null) {
            return 0L;
        }
        Collection destination$iv$iv = new ArrayList(content.length);
        for (File file2 : content) {
            Intrinsics.checkNotNull(file2);
            destination$iv$iv.add(Long.valueOf(getFileSize(file2)));
        }
        Iterable $this$reduceOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$reduceOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            accumulator$iv = iterator$iv.next();
            while (iterator$iv.hasNext()) {
                long itemSize = ((Number) iterator$iv.next()).longValue();
                long total = ((Number) accumulator$iv).longValue();
                accumulator$iv = Long.valueOf(total + itemSize);
            }
        } else {
            accumulator$iv = null;
        }
        Long l = (Long) accumulator$iv;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    static /* synthetic */ InputStream getInputStream$default(FileSystemLegacyModule fileSystemLegacyModule, Uri uri, String str, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInputStream");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return fileSystemLegacyModule.getInputStream(uri, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream getInputStream(Uri uri, String uriStr) throws IOException {
        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
            return new FileInputStream(toFile(uri));
        }
        if (Intrinsics.areEqual(uri.getScheme(), UriUtil.LOCAL_ASSET_SCHEME)) {
            return openAssetInputStream(uri);
        }
        if (uri.getScheme() == null) {
            String str = uriStr;
            if (!(str == null || str.length() == 0)) {
                return openResourceInputStream(uriStr);
            }
        }
        if (!isSAFUri(uri)) {
            throw new IOException("Unsupported scheme for location '" + uri + "'.");
        }
        InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
        Intrinsics.checkNotNull(inputStreamOpenInputStream);
        return inputStreamOpenInputStream;
    }

    static /* synthetic */ OutputStream getOutputStream$default(FileSystemLegacyModule fileSystemLegacyModule, Uri uri, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOutputStream");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystemLegacyModule.getOutputStream(uri, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OutputStream getOutputStream(Uri uri, boolean append) throws IOException {
        String str;
        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
            return new FileOutputStream(toFile(uri), append);
        }
        if (isSAFUri(uri)) {
            ContentResolver contentResolver = getContext().getContentResolver();
            if (append) {
                str = "wa";
            } else {
                str = "w";
            }
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, str);
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            return outputStreamOpenOutputStream;
        }
        throw new IOException("Unsupported scheme for location '" + uri + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DocumentFile getNearestSAFFile(Uri uri) {
        DocumentFile file = DocumentFile.fromSingleUri(getContext(), uri);
        if (file != null && file.isFile()) {
            return file;
        }
        return DocumentFile.fromTreeUri(getContext(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File toFile(Uri $this$toFile) throws IOException {
        if ($this$toFile.getPath() != null) {
            String path = $this$toFile.getPath();
            Intrinsics.checkNotNull(path);
            return new File(path);
        }
        throw new IOException("Invalid Uri: " + $this$toFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSAFUri(Uri $this$isSAFUri) {
        if (!Intrinsics.areEqual($this$isSAFUri.getScheme(), UriUtil.LOCAL_CONTENT_SCHEME)) {
            return false;
        }
        String host = $this$isSAFUri.getHost();
        return host != null ? StringsKt.startsWith$default(host, "com.android.externalstorage", false, 2, (Object) null) : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String parseFileUri(String uriStr) {
        String strSubstring = uriStr.substring(StringsKt.indexOf$default((CharSequence) uriStr, ':', 0, false, 6, (Object) null) + 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle translateHeaders(Headers headers) {
        Bundle responseHeaders = new Bundle();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String headerName = headers.name(i);
            if (responseHeaders.containsKey(headerName)) {
                responseHeaders.putString(headerName, responseHeaders.getString(headerName) + ", " + headers.value(i));
            } else {
                responseHeaders.putString(headerName, headers.value(i));
            }
        }
        return responseHeaders;
    }
}
