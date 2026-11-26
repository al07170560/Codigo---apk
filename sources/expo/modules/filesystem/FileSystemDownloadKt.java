package expo.modules.filesystem;

import android.webkit.URLUtil;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: FileSystemDownload.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0087\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2K\u0010\r\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000eH\u0086@¢\u0006\u0002\u0010\u0016\u001a(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u001b\u001a\u008b\u0001\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\n2K\u0010\r\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000e2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120$H\u0080@¢\u0006\u0002\u0010%\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"sharedHttpClient", "Lokhttp3/OkHttpClient;", "downloadFileWithStore", "Ljava/net/URI;", "url", "to", "Lexpo/modules/filesystem/FileSystemPath;", "options", "Lexpo/modules/filesystem/DownloadOptions;", "downloadUUID", "", "downloadStore", "Lexpo/modules/filesystem/DownloadTaskStore;", "emitProgress", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "uuid", "", "bytesWritten", "totalBytes", "", "(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Lexpo/modules/filesystem/DownloadOptions;Ljava/lang/String;Lexpo/modules/filesystem/DownloadTaskStore;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRequest", "Lokhttp3/Response;", "request", "Lokhttp3/Request;", "(Lokhttp3/Request;Ljava/lang/String;Lexpo/modules/filesystem/DownloadTaskStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PROGRESS_THROTTLE_MS", "streamWithProgress", "input", "Ljava/io/InputStream;", "output", "Ljava/io/FileOutputStream;", "contentLength", "currentTimeProvider", "Lkotlin/Function0;", "(Ljava/io/InputStream;Ljava/io/FileOutputStream;JLjava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FileSystemDownloadKt {
    private static final long PROGRESS_THROTTLE_MS = 100;
    private static final OkHttpClient sharedHttpClient = new OkHttpClient();

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemDownloadKt$downloadFileWithStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileSystemDownload.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.filesystem.FileSystemDownloadKt", f = "FileSystemDownload.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {73, 99}, m = "downloadFileWithStore", n = {"url", "to", "options", "downloadUUID", "downloadStore", "emitProgress", "requestBuilder", "request", "url", "to", "options", "downloadUUID", "downloadStore", "emitProgress", "requestBuilder", "request", "response", "activeResponse", "contentDisposition", "contentType", "fileName", "destination", "body", "input", "output", "$i$a$-use-FileSystemDownloadKt$downloadFileWithStore$3", "$i$a$-use-FileSystemDownloadKt$downloadFileWithStore$3$1", "$i$a$-use-FileSystemDownloadKt$downloadFileWithStore$3$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "L$12", "L$13", "L$14", "L$16", "L$17", "L$19", "I$0", "I$1", "I$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileSystemDownloadKt.downloadFileWithStore(null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0437  */
    /* JADX WARN: Code duplicated, block: B:126:0x0452 A[Catch: all -> 0x0475, TryCatch #16 {all -> 0x0475, blocks: (B:122:0x0443, B:123:0x044a, B:126:0x0452, B:127:0x0474), top: B:175:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0493  */
    /* JADX WARN: Code duplicated, block: B:156:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x01a4 A[Catch: all -> 0x047c, TRY_LEAVE, TryCatch #20 {all -> 0x047c, blocks: (B:33:0x0198, B:35:0x01a4, B:41:0x01d7), top: B:182:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x01d7 A[Catch: all -> 0x047c, TRY_ENTER, TRY_LEAVE, TryCatch #20 {all -> 0x047c, blocks: (B:33:0x0198, B:35:0x01a4, B:41:0x01d7), top: B:182:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f9 A[Catch: all -> 0x01ff, TryCatch #23 {all -> 0x01ff, blocks: (B:53:0x01f2, B:56:0x01f9, B:57:0x01fe), top: B:188:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x020b A[Catch: all -> 0x044b, TRY_LEAVE, TryCatch #9 {all -> 0x044b, blocks: (B:60:0x0205, B:62:0x020b), top: B:162:0x0205 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x02cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0328  */
    /* JADX WARN: Code duplicated, block: B:91:0x0378  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0397: MOVE (r9 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY] A[D('destination' java.io.File)]), block:B:100:0x0393 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x039d: MOVE (r15 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:100:0x0393 */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x039f: MOVE (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$a$-use-FileSystemDownloadKt$downloadFileWithStore$3$1' int)])
, block:B:100:0x0393 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x03a5: MOVE (r10 I:??[OBJECT, ARRAY] A[D('downloadUUID' java.lang.String)]) = (r29 I:??[OBJECT, ARRAY]), block:B:100:0x0393 */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v13 */
    public static final Object downloadFileWithStore(URI uri, FileSystemPath fileSystemPath, DownloadOptions downloadOptions, String str, DownloadTaskStore downloadTaskStore, Function3<? super String, ? super Long, ? super Long, Unit> function3, Continuation<? super URI> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        FileSystemPath fileSystemPath2;
        Object obj;
        Function3<? super String, ? super Long, ? super Long, Unit> function4;
        String str2;
        Request.Builder builder;
        Request request;
        DownloadTaskStore downloadTaskStore2;
        DownloadOptions downloadOptions2;
        URI uri2;
        Map<String, String> headers;
        Response response;
        Response response2;
        Object obj2;
        Throwable th;
        Response response3;
        ?? r7;
        String str3;
        String str4;
        String strGuessFileName;
        File file;
        File file2;
        URI uri3;
        boolean z;
        ResponseBody responseBodyBody;
        InputStream inputStreamByteStream;
        Throwable th2;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        String str5;
        String str6;
        Throwable th3;
        File file3;
        ?? r8;
        ResponseBody responseBody;
        Closeable closeable;
        Object obj3;
        FileSystemPath fileSystemPath3;
        String str7;
        Closeable closeable2;
        FileOutputStream fileOutputStream2;
        File file4;
        Closeable closeable3;
        Closeable closeable4;
        long contentLength;
        Closeable closeable5;
        Throwable th4;
        InputStream inputStream2;
        int i;
        Closeable closeable6;
        int i2;
        File file5;
        String str8;
        Closeable closeable7;
        Closeable closeable8;
        Object obj4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj5 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure(obj5);
                fileSystemPath.validatePermission(FilePermissionService.Permission.WRITE);
                Request.Builder builder2 = new Request.Builder();
                URL url = uri.toURL();
                Intrinsics.checkNotNullExpressionValue(url, "toURL(...)");
                Request.Builder builderUrl = builder2.url(url);
                if (downloadOptions != null && (headers = downloadOptions.getHeaders()) != null) {
                    for (Map.Entry<String, String> entry : headers.entrySet()) {
                        builderUrl.addHeader(entry.getKey(), entry.getValue());
                    }
                }
                Request requestBuild = builderUrl.build();
                anonymousClass2.L$0 = uri;
                anonymousClass2.L$1 = fileSystemPath;
                anonymousClass2.L$2 = downloadOptions;
                anonymousClass2.L$3 = str;
                anonymousClass2.L$4 = downloadTaskStore;
                anonymousClass2.L$5 = function3;
                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builderUrl);
                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(requestBuild);
                anonymousClass2.label = 1;
                Object objExecuteRequest = executeRequest(requestBuild, str, downloadTaskStore, anonymousClass2);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fileSystemPath2 = fileSystemPath;
                obj = objExecuteRequest;
                function4 = function3;
                str2 = str;
                builder = builderUrl;
                request = requestBuild;
                downloadTaskStore2 = downloadTaskStore;
                downloadOptions2 = downloadOptions;
                uri2 = uri;
                response = (Response) obj;
                try {
                    response2 = response;
                    try {
                        response3 = response2;
                        try {
                            if (response3.isSuccessful()) {
                                throw new UnableToDownloadException("response has status: " + response3.code());
                            }
                            str3 = response3.headers().get("content-disposition");
                            str4 = response3.headers().get("content-type");
                            strGuessFileName = URLUtil.guessFileName(uri2.toString(), str3, str4);
                            if (!(fileSystemPath2 instanceof FileSystemDirectory)) {
                                try {
                                    file = new File(fileSystemPath2.getJavaFile(), strGuessFileName);
                                } catch (Throwable th5) {
                                    obj2 = uri2;
                                    th = th5;
                                    r7 = response2;
                                }
                                break;
                            } else {
                                file = fileSystemPath2.getJavaFile();
                                break;
                            }
                            file2 = file;
                            if (downloadOptions2 != null) {
                                try {
                                    uri3 = uri2;
                                    z = true;
                                    if (!downloadOptions2.getIdempotent()) {
                                    }
                                    if (!z) {
                                        responseBodyBody = response3.body();
                                        if (responseBodyBody != null) {
                                            throw new UnableToDownloadException("response body is null");
                                        }
                                        inputStreamByteStream = responseBodyBody.byteStream();
                                        inputStream = inputStreamByteStream;
                                        fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream2 = fileOutputStream;
                                        if (str2 != null) {
                                            contentLength = responseBodyBody.getContentLength();
                                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                                            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                                            anonymousClass2.L$3 = str2;
                                            anonymousClass2.L$4 = downloadTaskStore2;
                                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                                            anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                                            anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                                            anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                                            anonymousClass2.L$9 = response2;
                                            anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                                            anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                                            anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                                            anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                                            anonymousClass2.L$14 = file2;
                                            anonymousClass2.L$15 = inputStreamByteStream;
                                            anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                                            anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                                            anonymousClass2.L$18 = fileOutputStream;
                                            anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                                            anonymousClass2.I$0 = 0;
                                            anonymousClass2.I$1 = 0;
                                            anonymousClass2.I$2 = 0;
                                            anonymousClass2.label = 2;
                                            str6 = strGuessFileName;
                                            closeable5 = fileOutputStream;
                                            str5 = str4;
                                            th4 = null;
                                            if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            obj2 = uri3;
                                            inputStream2 = inputStream;
                                            file3 = file2;
                                            i = 0;
                                            responseBody = responseBodyBody;
                                            closeable = inputStreamByteStream;
                                            closeable6 = response2;
                                            fileSystemPath3 = fileSystemPath2;
                                            str7 = str2;
                                            i2 = 0;
                                            Unit unit = Unit.INSTANCE;
                                            str8 = str7;
                                            file5 = file3;
                                            closeable7 = closeable6;
                                            inputStreamByteStream = closeable;
                                            closeable8 = closeable5;
                                        } else {
                                            str5 = str4;
                                            str6 = strGuessFileName;
                                            th4 = null;
                                            Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                                            obj2 = uri3;
                                            file5 = file2;
                                            responseBody = responseBodyBody;
                                            inputStreamByteStream = inputStreamByteStream;
                                            str8 = str2;
                                            closeable7 = response2;
                                            closeable8 = fileOutputStream;
                                        }
                                        CloseableKt.closeFinally(closeable8, th4);
                                        CloseableKt.closeFinally(inputStreamByteStream, th4);
                                        URI uri4 = file5.toURI();
                                        CloseableKt.closeFinally(closeable7, th4);
                                        Intrinsics.checkNotNullExpressionValue(uri4, "use(...)");
                                        if (str8 != null) {
                                            downloadTaskStore2.remove(str8);
                                        }
                                        return uri4;
                                    }
                                    try {
                                        if (!file2.exists()) {
                                            throw new DestinationAlreadyExistsException();
                                        }
                                        try {
                                            responseBodyBody = response3.body();
                                            if (responseBodyBody != null) {
                                                throw new UnableToDownloadException("response body is null");
                                            }
                                            inputStreamByteStream = responseBodyBody.byteStream();
                                            try {
                                                inputStream = inputStreamByteStream;
                                                try {
                                                    try {
                                                        fileOutputStream = new FileOutputStream(file2);
                                                        try {
                                                            fileOutputStream2 = fileOutputStream;
                                                            try {
                                                                if (str2 != null) {
                                                                    try {
                                                                        contentLength = responseBodyBody.getContentLength();
                                                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                                                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                                                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                                                                        anonymousClass2.L$3 = str2;
                                                                        anonymousClass2.L$4 = downloadTaskStore2;
                                                                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                                                                        anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                                                                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                                                                        anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                                                                        anonymousClass2.L$9 = response2;
                                                                        anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                                                                        anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                                                                        anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                                                                        anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                                                                        anonymousClass2.L$14 = file2;
                                                                        anonymousClass2.L$15 = inputStreamByteStream;
                                                                        anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                                                                        anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                                                                        anonymousClass2.L$18 = fileOutputStream;
                                                                        anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                                                                        anonymousClass2.I$0 = 0;
                                                                        anonymousClass2.I$1 = 0;
                                                                        anonymousClass2.I$2 = 0;
                                                                        anonymousClass2.label = 2;
                                                                        str6 = strGuessFileName;
                                                                        closeable5 = fileOutputStream;
                                                                        str5 = str4;
                                                                        th4 = null;
                                                                        if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                                                                            return coroutine_suspended;
                                                                        }
                                                                        obj2 = uri3;
                                                                        inputStream2 = inputStream;
                                                                        file3 = file2;
                                                                        i = 0;
                                                                        responseBody = responseBodyBody;
                                                                        closeable = inputStreamByteStream;
                                                                        closeable6 = response2;
                                                                        fileSystemPath3 = fileSystemPath2;
                                                                        str7 = str2;
                                                                        i2 = 0;
                                                                        try {
                                                                            Unit unit2 = Unit.INSTANCE;
                                                                            str8 = str7;
                                                                            file5 = file3;
                                                                            closeable7 = closeable6;
                                                                            inputStreamByteStream = closeable;
                                                                            closeable8 = closeable5;
                                                                        } catch (Throwable th6) {
                                                                            th3 = th6;
                                                                            closeable2 = closeable5;
                                                                            r8 = i;
                                                                            obj3 = closeable6;
                                                                            try {
                                                                                throw th3;
                                                                            } catch (Throwable th7) {
                                                                                try {
                                                                                    CloseableKt.closeFinally(closeable2, th3);
                                                                                    throw th7;
                                                                                } catch (Throwable th8) {
                                                                                    th2 = th8;
                                                                                    str2 = str7;
                                                                                    inputStreamByteStream = closeable;
                                                                                    obj4 = obj3;
                                                                                    try {
                                                                                        throw th2;
                                                                                    } catch (Throwable th9) {
                                                                                        try {
                                                                                            CloseableKt.closeFinally(inputStreamByteStream, th2);
                                                                                            throw th9;
                                                                                        } catch (Throwable th10) {
                                                                                            th = th10;
                                                                                            r7 = obj4;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        str5 = str4;
                                                                        str6 = strGuessFileName;
                                                                        obj2 = uri3;
                                                                        th3 = th11;
                                                                        file3 = file2;
                                                                        r8 = 0;
                                                                        responseBody = responseBodyBody;
                                                                        closeable = inputStreamByteStream;
                                                                        obj3 = response2;
                                                                        fileSystemPath3 = fileSystemPath2;
                                                                        str7 = str2;
                                                                        closeable2 = fileOutputStream;
                                                                        throw th3;
                                                                    }
                                                                } else {
                                                                    str5 = str4;
                                                                    str6 = strGuessFileName;
                                                                    th4 = null;
                                                                    Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                                                                    obj2 = uri3;
                                                                    file5 = file2;
                                                                    responseBody = responseBodyBody;
                                                                    inputStreamByteStream = inputStreamByteStream;
                                                                    str8 = str2;
                                                                    closeable7 = response2;
                                                                    closeable8 = fileOutputStream;
                                                                }
                                                                try {
                                                                    CloseableKt.closeFinally(closeable8, th4);
                                                                    try {
                                                                        CloseableKt.closeFinally(inputStreamByteStream, th4);
                                                                        URI uri5 = file5.toURI();
                                                                        try {
                                                                            CloseableKt.closeFinally(closeable7, th4);
                                                                            Intrinsics.checkNotNullExpressionValue(uri5, "use(...)");
                                                                            if (str8 != null) {
                                                                                downloadTaskStore2.remove(str8);
                                                                            }
                                                                            return uri5;
                                                                        } catch (Throwable th12) {
                                                                            th = th12;
                                                                            str2 = str8;
                                                                        }
                                                                    } catch (Throwable th13) {
                                                                        th = th13;
                                                                        str2 = str8;
                                                                        r7 = closeable7;
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th14) {
                                                                    th2 = th14;
                                                                    str2 = str8;
                                                                    obj4 = closeable7;
                                                                    throw th2;
                                                                }
                                                            } catch (Throwable th15) {
                                                                obj2 = uri3;
                                                                th3 = th15;
                                                                file3 = file4;
                                                                r8 = inputStream;
                                                                responseBody = responseBodyBody;
                                                                closeable = closeable3;
                                                                obj3 = str4;
                                                                fileSystemPath3 = fileSystemPath2;
                                                                str7 = str2;
                                                                closeable2 = closeable4;
                                                            }
                                                        } catch (Throwable th16) {
                                                            str5 = str4;
                                                            str6 = strGuessFileName;
                                                            obj2 = uri3;
                                                            th3 = th16;
                                                            file3 = file2;
                                                            r8 = 0;
                                                            responseBody = responseBodyBody;
                                                            closeable = inputStreamByteStream;
                                                            obj3 = response2;
                                                            fileSystemPath3 = fileSystemPath2;
                                                            str7 = str2;
                                                            closeable2 = fileOutputStream;
                                                        }
                                                    } catch (Throwable th17) {
                                                        obj2 = uri3;
                                                        th2 = th17;
                                                        obj4 = response2;
                                                        throw th2;
                                                    }
                                                } catch (Throwable th18) {
                                                    obj2 = uri3;
                                                    th2 = th18;
                                                    obj4 = response2;
                                                }
                                            } catch (Throwable th19) {
                                                obj2 = uri3;
                                                th2 = th19;
                                                obj4 = response2;
                                            }
                                        } catch (Throwable th20) {
                                            obj2 = uri3;
                                            th = th20;
                                            r7 = response2;
                                        }
                                    } catch (Throwable th21) {
                                        obj2 = uri3;
                                        th = th21;
                                        r7 = response2;
                                    }
                                } catch (Throwable th22) {
                                    th = th22;
                                    obj2 = uri2;
                                    th = th;
                                    r7 = response2;
                                }
                                if (str2 != null) {
                                    downloadTaskStore2.remove(str2);
                                }
                                throw th;
                            }
                            uri3 = uri2;
                            z = false;
                            if (!z) {
                                responseBodyBody = response3.body();
                                if (responseBodyBody != null) {
                                    throw new UnableToDownloadException("response body is null");
                                }
                                inputStreamByteStream = responseBodyBody.byteStream();
                                inputStream = inputStreamByteStream;
                                fileOutputStream = new FileOutputStream(file2);
                                fileOutputStream2 = fileOutputStream;
                                if (str2 != null) {
                                    contentLength = responseBodyBody.getContentLength();
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                                    anonymousClass2.L$3 = str2;
                                    anonymousClass2.L$4 = downloadTaskStore2;
                                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                                    anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                                    anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                                    anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                                    anonymousClass2.L$9 = response2;
                                    anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                                    anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                                    anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                                    anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                                    anonymousClass2.L$14 = file2;
                                    anonymousClass2.L$15 = inputStreamByteStream;
                                    anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                                    anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                                    anonymousClass2.L$18 = fileOutputStream;
                                    anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                                    anonymousClass2.I$0 = 0;
                                    anonymousClass2.I$1 = 0;
                                    anonymousClass2.I$2 = 0;
                                    anonymousClass2.label = 2;
                                    str6 = strGuessFileName;
                                    closeable5 = fileOutputStream;
                                    str5 = str4;
                                    th4 = null;
                                    if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    obj2 = uri3;
                                    inputStream2 = inputStream;
                                    file3 = file2;
                                    i = 0;
                                    responseBody = responseBodyBody;
                                    closeable = inputStreamByteStream;
                                    closeable6 = response2;
                                    fileSystemPath3 = fileSystemPath2;
                                    str7 = str2;
                                    i2 = 0;
                                    Unit unit3 = Unit.INSTANCE;
                                    str8 = str7;
                                    file5 = file3;
                                    closeable7 = closeable6;
                                    inputStreamByteStream = closeable;
                                    closeable8 = closeable5;
                                } else {
                                    str5 = str4;
                                    str6 = strGuessFileName;
                                    th4 = null;
                                    Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                                    obj2 = uri3;
                                    file5 = file2;
                                    responseBody = responseBodyBody;
                                    inputStreamByteStream = inputStreamByteStream;
                                    str8 = str2;
                                    closeable7 = response2;
                                    closeable8 = fileOutputStream;
                                }
                                CloseableKt.closeFinally(closeable8, th4);
                                CloseableKt.closeFinally(inputStreamByteStream, th4);
                                URI uri6 = file5.toURI();
                                CloseableKt.closeFinally(closeable7, th4);
                                Intrinsics.checkNotNullExpressionValue(uri6, "use(...)");
                                if (str8 != null) {
                                    downloadTaskStore2.remove(str8);
                                }
                                return uri6;
                            }
                            if (!file2.exists()) {
                                throw new DestinationAlreadyExistsException();
                            }
                            responseBodyBody = response3.body();
                            if (responseBodyBody != null) {
                                throw new UnableToDownloadException("response body is null");
                            }
                            inputStreamByteStream = responseBodyBody.byteStream();
                            inputStream = inputStreamByteStream;
                            fileOutputStream = new FileOutputStream(file2);
                            fileOutputStream2 = fileOutputStream;
                            if (str2 != null) {
                                contentLength = responseBodyBody.getContentLength();
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                                anonymousClass2.L$3 = str2;
                                anonymousClass2.L$4 = downloadTaskStore2;
                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                                anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                                anonymousClass2.L$9 = response2;
                                anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                                anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                                anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                                anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                                anonymousClass2.L$14 = file2;
                                anonymousClass2.L$15 = inputStreamByteStream;
                                anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                                anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                                anonymousClass2.L$18 = fileOutputStream;
                                anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                                anonymousClass2.I$0 = 0;
                                anonymousClass2.I$1 = 0;
                                anonymousClass2.I$2 = 0;
                                anonymousClass2.label = 2;
                                str6 = strGuessFileName;
                                closeable5 = fileOutputStream;
                                str5 = str4;
                                th4 = null;
                                if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj2 = uri3;
                                inputStream2 = inputStream;
                                file3 = file2;
                                i = 0;
                                responseBody = responseBodyBody;
                                closeable = inputStreamByteStream;
                                closeable6 = response2;
                                fileSystemPath3 = fileSystemPath2;
                                str7 = str2;
                                i2 = 0;
                                Unit unit4 = Unit.INSTANCE;
                                str8 = str7;
                                file5 = file3;
                                closeable7 = closeable6;
                                inputStreamByteStream = closeable;
                                closeable8 = closeable5;
                            } else {
                                str5 = str4;
                                str6 = strGuessFileName;
                                th4 = null;
                                Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                                obj2 = uri3;
                                file5 = file2;
                                responseBody = responseBodyBody;
                                inputStreamByteStream = inputStreamByteStream;
                                str8 = str2;
                                closeable7 = response2;
                                closeable8 = fileOutputStream;
                            }
                            CloseableKt.closeFinally(closeable8, th4);
                            CloseableKt.closeFinally(inputStreamByteStream, th4);
                            URI uri7 = file5.toURI();
                            CloseableKt.closeFinally(closeable7, th4);
                            Intrinsics.checkNotNullExpressionValue(uri7, "use(...)");
                            if (str8 != null) {
                                downloadTaskStore2.remove(str8);
                            }
                            return uri7;
                            if (str2 != null) {
                                downloadTaskStore2.remove(str2);
                            }
                            throw th;
                        } catch (Throwable th23) {
                            obj2 = fileSystemPath;
                            r7 = str;
                            th = th23;
                        }
                    } catch (Throwable th24) {
                        th = th24;
                    }
                    obj2 = uri2;
                    th = th;
                    r7 = response2;
                } catch (Throwable th25) {
                    th = th25;
                }
                try {
                    throw th;
                } catch (Throwable th26) {
                    try {
                        CloseableKt.closeFinally(r7, th);
                        throw th26;
                    } catch (Throwable th27) {
                        th = th27;
                    }
                }
                break;
            case 1:
                Request request2 = (Request) anonymousClass2.L$7;
                Request.Builder builder3 = (Request.Builder) anonymousClass2.L$6;
                Function3<? super String, ? super Long, ? super Long, Unit> function5 = (Function3) anonymousClass2.L$5;
                DownloadTaskStore downloadTaskStore3 = (DownloadTaskStore) anonymousClass2.L$4;
                String str9 = (String) anonymousClass2.L$3;
                DownloadOptions downloadOptions3 = (DownloadOptions) anonymousClass2.L$2;
                FileSystemPath fileSystemPath4 = (FileSystemPath) anonymousClass2.L$1;
                URI uri8 = (URI) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj5);
                request = request2;
                builder = builder3;
                function4 = function5;
                downloadTaskStore2 = downloadTaskStore3;
                downloadOptions2 = downloadOptions3;
                uri2 = uri8;
                str2 = str9;
                fileSystemPath2 = fileSystemPath4;
                obj = obj5;
                response = (Response) obj;
                response2 = response;
                response3 = response2;
                if (response3.isSuccessful()) {
                    throw new UnableToDownloadException("response has status: " + response3.code());
                }
                str3 = response3.headers().get("content-disposition");
                str4 = response3.headers().get("content-type");
                strGuessFileName = URLUtil.guessFileName(uri2.toString(), str3, str4);
                if (!(fileSystemPath2 instanceof FileSystemDirectory)) {
                    file = fileSystemPath2.getJavaFile();
                    break;
                } else {
                    file = new File(fileSystemPath2.getJavaFile(), strGuessFileName);
                    break;
                }
                file2 = file;
                if (downloadOptions2 != null) {
                    uri3 = uri2;
                    z = true;
                    if (!downloadOptions2.getIdempotent()) {
                    }
                    if (!z) {
                        responseBodyBody = response3.body();
                        if (responseBodyBody != null) {
                            throw new UnableToDownloadException("response body is null");
                        }
                        inputStreamByteStream = responseBodyBody.byteStream();
                        inputStream = inputStreamByteStream;
                        fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream2 = fileOutputStream;
                        if (str2 != null) {
                            contentLength = responseBodyBody.getContentLength();
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                            anonymousClass2.L$3 = str2;
                            anonymousClass2.L$4 = downloadTaskStore2;
                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                            anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                            anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                            anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                            anonymousClass2.L$9 = response2;
                            anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                            anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                            anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                            anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                            anonymousClass2.L$14 = file2;
                            anonymousClass2.L$15 = inputStreamByteStream;
                            anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                            anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                            anonymousClass2.L$18 = fileOutputStream;
                            anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                            anonymousClass2.I$0 = 0;
                            anonymousClass2.I$1 = 0;
                            anonymousClass2.I$2 = 0;
                            anonymousClass2.label = 2;
                            str6 = strGuessFileName;
                            closeable5 = fileOutputStream;
                            str5 = str4;
                            th4 = null;
                            if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = uri3;
                            inputStream2 = inputStream;
                            file3 = file2;
                            i = 0;
                            responseBody = responseBodyBody;
                            closeable = inputStreamByteStream;
                            closeable6 = response2;
                            fileSystemPath3 = fileSystemPath2;
                            str7 = str2;
                            i2 = 0;
                            Unit unit5 = Unit.INSTANCE;
                            str8 = str7;
                            file5 = file3;
                            closeable7 = closeable6;
                            inputStreamByteStream = closeable;
                            closeable8 = closeable5;
                        } else {
                            str5 = str4;
                            str6 = strGuessFileName;
                            th4 = null;
                            Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                            obj2 = uri3;
                            file5 = file2;
                            responseBody = responseBodyBody;
                            inputStreamByteStream = inputStreamByteStream;
                            str8 = str2;
                            closeable7 = response2;
                            closeable8 = fileOutputStream;
                        }
                        CloseableKt.closeFinally(closeable8, th4);
                        CloseableKt.closeFinally(inputStreamByteStream, th4);
                        URI uri9 = file5.toURI();
                        CloseableKt.closeFinally(closeable7, th4);
                        Intrinsics.checkNotNullExpressionValue(uri9, "use(...)");
                        if (str8 != null) {
                            downloadTaskStore2.remove(str8);
                        }
                        return uri9;
                    }
                    if (!file2.exists()) {
                        throw new DestinationAlreadyExistsException();
                    }
                    responseBodyBody = response3.body();
                    if (responseBodyBody != null) {
                        throw new UnableToDownloadException("response body is null");
                    }
                    inputStreamByteStream = responseBodyBody.byteStream();
                    inputStream = inputStreamByteStream;
                    fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream2 = fileOutputStream;
                    if (str2 != null) {
                        contentLength = responseBodyBody.getContentLength();
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                        anonymousClass2.L$3 = str2;
                        anonymousClass2.L$4 = downloadTaskStore2;
                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                        anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                        anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                        anonymousClass2.L$9 = response2;
                        anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                        anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                        anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                        anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                        anonymousClass2.L$14 = file2;
                        anonymousClass2.L$15 = inputStreamByteStream;
                        anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                        anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                        anonymousClass2.L$18 = fileOutputStream;
                        anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                        anonymousClass2.I$0 = 0;
                        anonymousClass2.I$1 = 0;
                        anonymousClass2.I$2 = 0;
                        anonymousClass2.label = 2;
                        str6 = strGuessFileName;
                        closeable5 = fileOutputStream;
                        str5 = str4;
                        th4 = null;
                        if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = uri3;
                        inputStream2 = inputStream;
                        file3 = file2;
                        i = 0;
                        responseBody = responseBodyBody;
                        closeable = inputStreamByteStream;
                        closeable6 = response2;
                        fileSystemPath3 = fileSystemPath2;
                        str7 = str2;
                        i2 = 0;
                        Unit unit6 = Unit.INSTANCE;
                        str8 = str7;
                        file5 = file3;
                        closeable7 = closeable6;
                        inputStreamByteStream = closeable;
                        closeable8 = closeable5;
                    } else {
                        str5 = str4;
                        str6 = strGuessFileName;
                        th4 = null;
                        Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                        obj2 = uri3;
                        file5 = file2;
                        responseBody = responseBodyBody;
                        inputStreamByteStream = inputStreamByteStream;
                        str8 = str2;
                        closeable7 = response2;
                        closeable8 = fileOutputStream;
                    }
                    CloseableKt.closeFinally(closeable8, th4);
                    CloseableKt.closeFinally(inputStreamByteStream, th4);
                    URI uri10 = file5.toURI();
                    CloseableKt.closeFinally(closeable7, th4);
                    Intrinsics.checkNotNullExpressionValue(uri10, "use(...)");
                    if (str8 != null) {
                        downloadTaskStore2.remove(str8);
                    }
                    return uri10;
                    if (str2 != null) {
                        downloadTaskStore2.remove(str2);
                    }
                    throw th;
                }
                uri3 = uri2;
                z = false;
                if (!z) {
                    responseBodyBody = response3.body();
                    if (responseBodyBody != null) {
                        throw new UnableToDownloadException("response body is null");
                    }
                    inputStreamByteStream = responseBodyBody.byteStream();
                    inputStream = inputStreamByteStream;
                    fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream2 = fileOutputStream;
                    if (str2 != null) {
                        contentLength = responseBodyBody.getContentLength();
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                        anonymousClass2.L$3 = str2;
                        anonymousClass2.L$4 = downloadTaskStore2;
                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                        anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                        anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                        anonymousClass2.L$9 = response2;
                        anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                        anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                        anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                        anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                        anonymousClass2.L$14 = file2;
                        anonymousClass2.L$15 = inputStreamByteStream;
                        anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                        anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                        anonymousClass2.L$18 = fileOutputStream;
                        anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                        anonymousClass2.I$0 = 0;
                        anonymousClass2.I$1 = 0;
                        anonymousClass2.I$2 = 0;
                        anonymousClass2.label = 2;
                        str6 = strGuessFileName;
                        closeable5 = fileOutputStream;
                        str5 = str4;
                        th4 = null;
                        if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = uri3;
                        inputStream2 = inputStream;
                        file3 = file2;
                        i = 0;
                        responseBody = responseBodyBody;
                        closeable = inputStreamByteStream;
                        closeable6 = response2;
                        fileSystemPath3 = fileSystemPath2;
                        str7 = str2;
                        i2 = 0;
                        Unit unit7 = Unit.INSTANCE;
                        str8 = str7;
                        file5 = file3;
                        closeable7 = closeable6;
                        inputStreamByteStream = closeable;
                        closeable8 = closeable5;
                    } else {
                        str5 = str4;
                        str6 = strGuessFileName;
                        th4 = null;
                        Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                        obj2 = uri3;
                        file5 = file2;
                        responseBody = responseBodyBody;
                        inputStreamByteStream = inputStreamByteStream;
                        str8 = str2;
                        closeable7 = response2;
                        closeable8 = fileOutputStream;
                    }
                    CloseableKt.closeFinally(closeable8, th4);
                    CloseableKt.closeFinally(inputStreamByteStream, th4);
                    URI uri11 = file5.toURI();
                    CloseableKt.closeFinally(closeable7, th4);
                    Intrinsics.checkNotNullExpressionValue(uri11, "use(...)");
                    if (str8 != null) {
                        downloadTaskStore2.remove(str8);
                    }
                    return uri11;
                }
                if (!file2.exists()) {
                    throw new DestinationAlreadyExistsException();
                }
                responseBodyBody = response3.body();
                if (responseBodyBody != null) {
                    throw new UnableToDownloadException("response body is null");
                }
                inputStreamByteStream = responseBodyBody.byteStream();
                inputStream = inputStreamByteStream;
                fileOutputStream = new FileOutputStream(file2);
                fileOutputStream2 = fileOutputStream;
                if (str2 != null) {
                    contentLength = responseBodyBody.getContentLength();
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(fileSystemPath2);
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(downloadOptions2);
                    anonymousClass2.L$3 = str2;
                    anonymousClass2.L$4 = downloadTaskStore2;
                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(function4);
                    anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(builder);
                    anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(request);
                    anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(response);
                    anonymousClass2.L$9 = response2;
                    anonymousClass2.L$10 = SpillingKt.nullOutSpilledVariable(response3);
                    anonymousClass2.L$11 = SpillingKt.nullOutSpilledVariable(str3);
                    anonymousClass2.L$12 = SpillingKt.nullOutSpilledVariable(str4);
                    anonymousClass2.L$13 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                    anonymousClass2.L$14 = file2;
                    anonymousClass2.L$15 = inputStreamByteStream;
                    anonymousClass2.L$16 = SpillingKt.nullOutSpilledVariable(responseBodyBody);
                    anonymousClass2.L$17 = SpillingKt.nullOutSpilledVariable(inputStream);
                    anonymousClass2.L$18 = fileOutputStream;
                    anonymousClass2.L$19 = SpillingKt.nullOutSpilledVariable(fileOutputStream2);
                    anonymousClass2.I$0 = 0;
                    anonymousClass2.I$1 = 0;
                    anonymousClass2.I$2 = 0;
                    anonymousClass2.label = 2;
                    str6 = strGuessFileName;
                    closeable5 = fileOutputStream;
                    str5 = str4;
                    th4 = null;
                    if (streamWithProgress$default(inputStream, fileOutputStream2, contentLength, str2, function4, null, anonymousClass2, 32, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = uri3;
                    inputStream2 = inputStream;
                    file3 = file2;
                    i = 0;
                    responseBody = responseBodyBody;
                    closeable = inputStreamByteStream;
                    closeable6 = response2;
                    fileSystemPath3 = fileSystemPath2;
                    str7 = str2;
                    i2 = 0;
                    Unit unit8 = Unit.INSTANCE;
                    str8 = str7;
                    file5 = file3;
                    closeable7 = closeable6;
                    inputStreamByteStream = closeable;
                    closeable8 = closeable5;
                } else {
                    str5 = str4;
                    str6 = strGuessFileName;
                    th4 = null;
                    Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream2, 0, 2, null));
                    obj2 = uri3;
                    file5 = file2;
                    responseBody = responseBodyBody;
                    inputStreamByteStream = inputStreamByteStream;
                    str8 = str2;
                    closeable7 = response2;
                    closeable8 = fileOutputStream;
                }
                CloseableKt.closeFinally(closeable8, th4);
                CloseableKt.closeFinally(inputStreamByteStream, th4);
                URI uri12 = file5.toURI();
                CloseableKt.closeFinally(closeable7, th4);
                Intrinsics.checkNotNullExpressionValue(uri12, "use(...)");
                if (str8 != null) {
                    downloadTaskStore2.remove(str8);
                }
                return uri12;
                if (str2 != null) {
                    downloadTaskStore2.remove(str2);
                }
                throw th;
                obj2 = uri2;
                th = th;
                r7 = response2;
                throw th;
            case 2:
                int i3 = anonymousClass2.I$2;
                i2 = anonymousClass2.I$1;
                int i4 = anonymousClass2.I$0;
                Closeable closeable9 = (Closeable) anonymousClass2.L$18;
                inputStream2 = (InputStream) anonymousClass2.L$17;
                responseBody = (ResponseBody) anonymousClass2.L$16;
                closeable = (Closeable) anonymousClass2.L$15;
                file3 = (File) anonymousClass2.L$14;
                String str10 = (String) anonymousClass2.L$13;
                String str11 = (String) anonymousClass2.L$12;
                Closeable closeable10 = (Closeable) anonymousClass2.L$9;
                DownloadTaskStore downloadTaskStore4 = (DownloadTaskStore) anonymousClass2.L$4;
                str7 = (String) anonymousClass2.L$3;
                FileSystemPath fileSystemPath5 = (FileSystemPath) anonymousClass2.L$1;
                obj2 = (URI) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj5);
                    closeable5 = closeable9;
                    str6 = str10;
                    str5 = str11;
                    fileSystemPath3 = fileSystemPath5;
                    downloadTaskStore2 = downloadTaskStore4;
                    th4 = null;
                    i = i4;
                    closeable6 = closeable10;
                    Unit unit9 = Unit.INSTANCE;
                    str8 = str7;
                    file5 = file3;
                    closeable7 = closeable6;
                    inputStreamByteStream = closeable;
                    closeable8 = closeable5;
                    CloseableKt.closeFinally(closeable8, th4);
                    CloseableKt.closeFinally(inputStreamByteStream, th4);
                    URI uri13 = file5.toURI();
                    CloseableKt.closeFinally(closeable7, th4);
                    Intrinsics.checkNotNullExpressionValue(uri13, "use(...)");
                    if (str8 != null) {
                        downloadTaskStore2.remove(str8);
                    }
                    return uri13;
                } catch (Throwable th28) {
                    fileSystemPath3 = fileSystemPath5;
                    closeable2 = closeable9;
                    str6 = str10;
                    str5 = str11;
                    downloadTaskStore2 = downloadTaskStore4;
                    th3 = th28;
                    r8 = i4;
                    obj3 = closeable10;
                    throw th3;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object executeRequest(Request request, final String downloadUUID, final DownloadTaskStore downloadStore, Continuation<? super Response> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl continuation2 = cancellable$iv;
        final Call call = sharedHttpClient.newCall(request);
        if (downloadUUID != null) {
            downloadStore.store(call, downloadUUID);
        }
        continuation2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: expo.modules.filesystem.FileSystemDownloadKt$executeRequest$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                call.cancel();
                if (downloadUUID != null) {
                    downloadStore.remove(downloadUUID);
                }
            }
        });
        call.enqueue(new Callback() { // from class: expo.modules.filesystem.FileSystemDownloadKt$executeRequest$2$2
            @Override // okhttp3.Callback
            public void onResponse(Call call2, Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                CancellableContinuation<Response> cancellableContinuation = continuation2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m752constructorimpl(response));
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (!continuation2.isCancelled()) {
                    CancellableContinuation<Response> cancellableContinuation = continuation2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m752constructorimpl(ResultKt.createFailure(e)));
                }
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static /* synthetic */ Object streamWithProgress$default(InputStream inputStream, FileOutputStream fileOutputStream, long j, String str, Function3 function3, Function0 function0, Continuation continuation, int i, Object obj) {
        Function0 function1;
        if ((i & 32) == 0) {
            function1 = function0;
        } else {
            function1 = AnonymousClass2.INSTANCE;
        }
        return streamWithProgress(inputStream, fileOutputStream, j, str, function3, function1, continuation);
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemDownloadKt$streamWithProgress$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileSystemDownload.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemDownloadKt$streamWithProgress$3, reason: invalid class name */
    /* JADX INFO: compiled from: FileSystemDownload.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.filesystem.FileSystemDownloadKt$streamWithProgress$3", f = "FileSystemDownload.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $contentLength;
        final /* synthetic */ Function0<Long> $currentTimeProvider;
        final /* synthetic */ Function3<String, Long, Long, Unit> $emitProgress;
        final /* synthetic */ InputStream $input;
        final /* synthetic */ FileOutputStream $output;
        final /* synthetic */ String $uuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(InputStream inputStream, FileOutputStream fileOutputStream, Function0<Long> function0, Function3<? super String, ? super Long, ? super Long, Unit> function3, String str, long j, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$input = inputStream;
            this.$output = fileOutputStream;
            this.$currentTimeProvider = function0;
            this.$emitProgress = function3;
            this.$uuid = str;
            this.$contentLength = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$input, this.$output, this.$currentTimeProvider, this.$emitProgress, this.$uuid, this.$contentLength, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    byte[] buffer = new byte[8192];
                    long totalRead = 0;
                    long lastUpdateTime = 0;
                    while (true) {
                        int it = this.$input.read(buffer);
                        if (it != -1) {
                            JobKt.ensureActive(get$context());
                            this.$output.write(buffer, 0, it);
                            totalRead += (long) it;
                            long now = this.$currentTimeProvider.invoke().longValue();
                            long timeSinceLastUpdate = now - lastUpdateTime;
                            boolean shouldThrottle = timeSinceLastUpdate < 100;
                            if (!shouldThrottle) {
                                lastUpdateTime = now;
                                this.$emitProgress.invoke(this.$uuid, Boxing.boxLong(totalRead), Boxing.boxLong(this.$contentLength));
                                buffer = buffer;
                            }
                        } else {
                            this.$emitProgress.invoke(this.$uuid, Boxing.boxLong(totalRead), Boxing.boxLong(this.$contentLength));
                            return Unit.INSTANCE;
                        }
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static final Object streamWithProgress(InputStream input, FileOutputStream output, long contentLength, String uuid, Function3<? super String, ? super Long, ? super Long, Unit> function3, Function0<Long> function0, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(input, output, function0, function3, uuid, contentLength, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
