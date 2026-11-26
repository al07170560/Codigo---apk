package expo.modules.filesystem;

import androidx.core.app.NotificationCompat;
import com.facebook.react.modules.network.OkHttpClientProvider;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: FileSystemUploadTask.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006%"}, d2 = {"Lexpo/modules/filesystem/FileSystemUploadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "<init>", "()V", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "cancelled", "", "lastProgressTime", "", "progressThrottleInterval", "Lkotlin/time/Duration;", "J", ViewProps.START, "Lexpo/modules/filesystem/UploadTaskResult;", "url", "", "file", "Lexpo/modules/filesystem/FileSystemFile;", "options", "Lexpo/modules/filesystem/UploadTaskOptions;", "(Ljava/lang/String;Lexpo/modules/filesystem/FileSystemFile;Lexpo/modules/filesystem/UploadTaskOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildUploadRequest", "Lokhttp3/Request;", "executeUploadRequest", "request", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "sharedObjectDidRelease", "createBinaryBody", "Lokhttp3/RequestBody;", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "emitProgress", "bytesWritten", "totalBytes", "Companion", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemUploadTask extends SharedObject {
    private static final OkHttpClient client = OkHttpClientProvider.createClientBuilder().connectTimeout(60, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS).build();
    private Call call;
    private volatile boolean cancelled;
    private long lastProgressTime;
    private final long progressThrottleInterval;

    /* JADX INFO: compiled from: FileSystemUploadTask.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UploadType.values().length];
            try {
                iArr[UploadType.MULTIPART.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UploadType.BINARY_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FileSystemUploadTask() {
        super(null, 1, null);
        Duration.Companion companion = Duration.INSTANCE;
        this.progressThrottleInterval = DurationKt.toDuration(100, DurationUnit.MILLISECONDS);
    }

    public final Object start(String url, FileSystemFile file, UploadTaskOptions options, Continuation<? super UploadTaskResult> continuation) throws UnableToUploadException {
        file.validatePermission(FilePermissionService.Permission.READ);
        this.cancelled = false;
        Request request = buildUploadRequest(url, file, options);
        return executeUploadRequest(request, continuation);
    }

    private final Request buildUploadRequest(String url, FileSystemFile file, UploadTaskOptions options) throws UnableToUploadException {
        CountingRequestBody requestBody;
        UnifiedFileInterface unifiedFile = file.getFile();
        if (!unifiedFile.exists()) {
            throw new UnableToUploadException("File does not exist");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[options.getUploadType().ordinal()]) {
            case 1:
                requestBody = new CountingRequestBody(FileSystemUploadTaskKt.createMultipartRequestBody(unifiedFile, options), new Function2() { // from class: expo.modules.filesystem.FileSystemUploadTask$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FileSystemUploadTask.buildUploadRequest$lambda$0(this.f$0, ((Long) obj).longValue(), ((Long) obj2).longValue());
                    }
                });
                break;
            case 2:
                requestBody = createBinaryBody(unifiedFile);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Request.Builder requestBuilder = new Request.Builder().url(url);
        Map<String, String> headers = options.getHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                requestBuilder.addHeader(key, value);
            }
        }
        return requestBuilder.method(options.getHttpMethod(), requestBody).build();
    }

    static final Unit buildUploadRequest$lambda$0(FileSystemUploadTask this$0, long bytesWritten, long totalBytes) {
        this$0.emitProgress(bytesWritten, totalBytes);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeUploadRequest(Request request, Continuation<? super UploadTaskResult> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl continuation2 = cancellable$iv;
        final AtomicBoolean settled = new AtomicBoolean(false);
        this.call = client.newCall(request);
        Call call = this.call;
        if (call != null) {
            call.enqueue(new Callback() { // from class: expo.modules.filesystem.FileSystemUploadTask$executeUploadRequest$2$1
                @Override // okhttp3.Callback
                public void onFailure(Call call2, IOException e) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    boolean z = this.this$0.cancelled;
                    AtomicBoolean atomicBoolean = settled;
                    if (z) {
                        FileSystemUploadTask.executeUploadRequest$lambda$2$safeResumeWithException(atomicBoolean, continuation2, new UploadCancelledException());
                        return;
                    }
                    CancellableContinuation<UploadTaskResult> cancellableContinuation = continuation2;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Upload failed";
                    }
                    FileSystemUploadTask.executeUploadRequest$lambda$2$safeResumeWithException(atomicBoolean, cancellableContinuation, new UnableToUploadException(message));
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call2, Response response) {
                    String body;
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody == null || (body = responseBodyBody.string()) == null) {
                            body = "";
                        }
                        Map<String, List<String>> multimap = response.headers().toMultimap();
                        Map headers = new LinkedHashMap(MapsKt.mapCapacity(multimap.size()));
                        Iterable $this$associateByTo$iv$iv$iv = multimap.entrySet();
                        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                            Object key = it$iv$iv.getKey();
                            Map.Entry it = (Map.Entry) element$iv$iv$iv;
                            String str = (String) CollectionsKt.firstOrNull((List) it.getValue());
                            headers.put(key, str == null ? "" : str);
                        }
                        UploadTaskResult result = new UploadTaskResult();
                        result.setBody(body);
                        result.setStatus(response.code());
                        result.setHeaders(headers);
                        FileSystemUploadTask.executeUploadRequest$lambda$2$safeResume(settled, continuation2, result);
                    } catch (Exception e) {
                        AtomicBoolean atomicBoolean = settled;
                        CancellableContinuation<UploadTaskResult> cancellableContinuation = continuation2;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Failed to read response";
                        }
                        FileSystemUploadTask.executeUploadRequest$lambda$2$safeResumeWithException(atomicBoolean, cancellableContinuation, new UnableToUploadException(message));
                    }
                }
            });
        }
        continuation2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: expo.modules.filesystem.FileSystemUploadTask$executeUploadRequest$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                this.this$0.cancel();
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeUploadRequest$lambda$2$safeResume(AtomicBoolean settled, CancellableContinuation<? super UploadTaskResult> cancellableContinuation, UploadTaskResult value) {
        if (settled.compareAndSet(false, true)) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m752constructorimpl(value));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeUploadRequest$lambda$2$safeResumeWithException(AtomicBoolean settled, CancellableContinuation<? super UploadTaskResult> cancellableContinuation, Exception e) {
        if (settled.compareAndSet(false, true)) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m752constructorimpl(ResultKt.createFailure(e)));
        }
    }

    public final void cancel() {
        this.cancelled = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void sharedObjectDidRelease() {
        cancel();
    }

    private final RequestBody createBinaryBody(UnifiedFileInterface file) {
        RequestBody baseBody = FileSystemUploadTaskKt.asRequestBody(file, null);
        return new CountingRequestBody(baseBody, new Function2() { // from class: expo.modules.filesystem.FileSystemUploadTask$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FileSystemUploadTask.createBinaryBody$lambda$3(this.f$0, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        });
    }

    static final Unit createBinaryBody$lambda$3(FileSystemUploadTask this$0, long bytesWritten, long totalBytes) {
        this$0.emitProgress(bytesWritten, totalBytes);
        return Unit.INSTANCE;
    }

    private final void emitProgress(long bytesWritten, long totalBytes) {
        long currentTime = System.currentTimeMillis();
        boolean shouldEmit = currentTime - this.lastProgressTime >= Duration.m2128getInWholeMillisecondsimpl(this.progressThrottleInterval) || bytesWritten == totalBytes;
        if (shouldEmit) {
            this.lastProgressTime = currentTime;
            emit("progress", MapsKt.mapOf(TuplesKt.to("bytesSent", Long.valueOf(bytesWritten)), TuplesKt.to("totalBytes", Long.valueOf(totalBytes))));
        }
    }
}
