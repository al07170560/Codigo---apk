package expo.modules.filesystem;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.facebook.react.modules.network.OkHttpClientProvider;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.filesystem.unifiedfile.JavaFile;
import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: FileSystemDownloadTask.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001bJ2\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020 H\u0016J0\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010(J?\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\f2\u0014\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020 0-H\u0082\bJ \u0010.\u001a\u00020 2\u0006\u0010%\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\fH\u0002J\u0018\u00100\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00101\u001a\u00020\fH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u00063"}, d2 = {"Lexpo/modules/filesystem/FileSystemDownloadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "<init>", "()V", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "isPausing", "", "isCancelling", "destinationFile", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "bytesWritten", "", "lastProgressTime", "progressThrottleInterval", "Lkotlin/time/Duration;", "J", ViewProps.START, "", "url", "Ljava/net/URI;", "to", "Lexpo/modules/filesystem/FileSystemPath;", "options", "Lexpo/modules/filesystem/DownloadTaskOptions;", "(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Lexpo/modules/filesystem/DownloadTaskOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "", "resume", "resumeData", "(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Ljava/lang/String;Lexpo/modules/filesystem/DownloadTaskOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "sharedObjectDidRelease", "downloadToFile", "request", "Lokhttp3/Request;", "destination", "isResume", TypedValues.Cycle.S_WAVE_OFFSET, "(Lokhttp3/Request;Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDownloadResponse", "resp", "Lokhttp3/Response;", "onComplete", "Lkotlin/Function1;", "prepareDestinationForWrite", "append", "emitProgress", "totalBytes", "Companion", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemDownloadTask extends SharedObject {
    private static final OkHttpClient client = OkHttpClientProvider.createClientBuilder().connectTimeout(60, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS).build();
    private volatile long bytesWritten;
    private Call call;
    private UnifiedFileInterface destinationFile;
    private volatile boolean isCancelling;
    private volatile boolean isPausing;
    private long lastProgressTime;
    private final long progressThrottleInterval;

    public FileSystemDownloadTask() {
        super(null, 1, null);
        Duration.Companion companion = Duration.INSTANCE;
        this.progressThrottleInterval = DurationKt.toDuration(100, DurationUnit.MILLISECONDS);
    }

    public final Object start(URI url, FileSystemPath to, DownloadTaskOptions options, Continuation<? super String> continuation) throws UnableToDownloadException, InvalidPermissionException, Exceptions.ReactContextLost {
        Map<String, String> headers;
        this.isPausing = false;
        this.isCancelling = false;
        this.bytesWritten = 0L;
        UnifiedFileInterface destination = FileSystemDownloadTaskKt.resolveDownloadDestination(to, url);
        this.destinationFile = destination;
        Request.Builder builder = new Request.Builder();
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder requestBuilder = builder.url(string);
        if (options != null && (headers = options.getHeaders()) != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                requestBuilder.addHeader(key, value);
            }
        }
        Request request = requestBuilder.build();
        return downloadToFile(request, destination, false, 0L, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public final Map<String, String> pause() {
        long resumeData;
        this.isPausing = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
        UnifiedFileInterface unifiedFileInterface = this.destinationFile;
        if (unifiedFileInterface != null) {
            Long lValueOf = Long.valueOf(unifiedFileInterface.length());
            long it = lValueOf.longValue();
            if (!(it > 0)) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                resumeData = lValueOf.longValue();
            } else {
                resumeData = this.bytesWritten;
            }
        } else {
            resumeData = this.bytesWritten;
        }
        return MapsKt.mapOf(TuplesKt.to("resumeData", String.valueOf(resumeData)));
    }

    public final Object resume(URI url, FileSystemPath to, String resumeData, DownloadTaskOptions options, Continuation<? super String> continuation) throws InvalidResumeDataException, UnableToDownloadException, InvalidPermissionException, Exceptions.ReactContextLost {
        Map<String, String> headers;
        this.isPausing = false;
        this.isCancelling = false;
        try {
            long offset = Long.parseLong(resumeData);
            this.bytesWritten = offset;
            UnifiedFileInterface destination = FileSystemDownloadTaskKt.resolveDownloadDestination(to, url);
            this.destinationFile = destination;
            Request.Builder builder = new Request.Builder();
            String string = url.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request.Builder requestBuilder = builder.url(string);
            requestBuilder.addHeader("Range", "bytes=" + offset + "-");
            if (options != null && (headers = options.getHeaders()) != null) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    requestBuilder.addHeader(key, value);
                }
            }
            Request request = requestBuilder.build();
            return downloadToFile(request, destination, true, offset, continuation);
        } catch (NumberFormatException e) {
            throw new InvalidResumeDataException();
        }
    }

    public final void cancel() {
        this.isPausing = false;
        this.isCancelling = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void sharedObjectDidRelease() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemDownloadTask$downloadToFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileSystemDownloadTask.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.filesystem.FileSystemDownloadTask$downloadToFile$2", f = "FileSystemDownloadTask.kt", i = {0}, l = {350}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ UnifiedFileInterface $destination;
        final /* synthetic */ boolean $isResume;
        final /* synthetic */ long $offset;
        final /* synthetic */ Request $request;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, UnifiedFileInterface unifiedFileInterface, boolean z, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = request;
            this.$destination = unifiedFileInterface;
            this.$isResume = z;
            this.$offset = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileSystemDownloadTask.this.new AnonymousClass2(this.$request, this.$destination, this.$isResume, this.$offset, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final FileSystemDownloadTask fileSystemDownloadTask = FileSystemDownloadTask.this;
                    Request request = this.$request;
                    final UnifiedFileInterface unifiedFileInterface = this.$destination;
                    final boolean z = this.$isResume;
                    final long j = this.$offset;
                    this.L$0 = fileSystemDownloadTask;
                    this.L$1 = request;
                    this.L$2 = unifiedFileInterface;
                    this.Z$0 = z;
                    this.J$0 = j;
                    this.I$0 = 0;
                    this.label = 1;
                    AnonymousClass2 uCont$iv = this;
                    CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                    cancellable$iv.initCancellability();
                    final CancellableContinuationImpl continuation = cancellable$iv;
                    final AtomicBoolean settled = new AtomicBoolean(false);
                    fileSystemDownloadTask.call = FileSystemDownloadTask.client.newCall(request);
                    Call call = fileSystemDownloadTask.call;
                    if (call != null) {
                        call.enqueue(new Callback() { // from class: expo.modules.filesystem.FileSystemDownloadTask$downloadToFile$2$1$1
                            @Override // okhttp3.Callback
                            public void onFailure(Call call2, IOException e) {
                                Intrinsics.checkNotNullParameter(call2, "call");
                                Intrinsics.checkNotNullParameter(e, "e");
                                if (!fileSystemDownloadTask.isPausing) {
                                    boolean z2 = fileSystemDownloadTask.isCancelling;
                                    AtomicBoolean atomicBoolean = settled;
                                    if (z2) {
                                        FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, continuation, new DownloadCancelledException());
                                        return;
                                    }
                                    CancellableContinuation<String> cancellableContinuation = continuation;
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "Download failed";
                                    }
                                    FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new UnableToDownloadException(message));
                                    return;
                                }
                                FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResume(settled, continuation, null);
                            }

                            /* JADX WARN: Code duplicated, block: B:117:0x0200 A[Catch: all -> 0x0232, TryCatch #8 {all -> 0x0232, blocks: (B:3:0x0021, B:5:0x002d, B:7:0x0033, B:9:0x0039, B:20:0x0057, B:22:0x0069, B:27:0x0077, B:47:0x00d9, B:126:0x022a, B:93:0x019a, B:94:0x019d, B:57:0x00f7, B:71:0x0136, B:115:0x01fa, B:117:0x0200, B:118:0x0205, B:120:0x020b, B:121:0x0216, B:125:0x0222, B:107:0x01e0, B:111:0x01ec, B:97:0x01a0, B:98:0x01b1, B:99:0x01b2, B:100:0x01d8), top: B:147:0x0021 }] */
                            /* JADX WARN: Code duplicated, block: B:118:0x0205 A[Catch: all -> 0x0232, TryCatch #8 {all -> 0x0232, blocks: (B:3:0x0021, B:5:0x002d, B:7:0x0033, B:9:0x0039, B:20:0x0057, B:22:0x0069, B:27:0x0077, B:47:0x00d9, B:126:0x022a, B:93:0x019a, B:94:0x019d, B:57:0x00f7, B:71:0x0136, B:115:0x01fa, B:117:0x0200, B:118:0x0205, B:120:0x020b, B:121:0x0216, B:125:0x0222, B:107:0x01e0, B:111:0x01ec, B:97:0x01a0, B:98:0x01b1, B:99:0x01b2, B:100:0x01d8), top: B:147:0x0021 }] */
                            /* JADX WARN: Code duplicated, block: B:120:0x020b A[Catch: all -> 0x0232, TryCatch #8 {all -> 0x0232, blocks: (B:3:0x0021, B:5:0x002d, B:7:0x0033, B:9:0x0039, B:20:0x0057, B:22:0x0069, B:27:0x0077, B:47:0x00d9, B:126:0x022a, B:93:0x019a, B:94:0x019d, B:57:0x00f7, B:71:0x0136, B:115:0x01fa, B:117:0x0200, B:118:0x0205, B:120:0x020b, B:121:0x0216, B:125:0x0222, B:107:0x01e0, B:111:0x01ec, B:97:0x01a0, B:98:0x01b1, B:99:0x01b2, B:100:0x01d8), top: B:147:0x0021 }] */
                            /* JADX WARN: Code duplicated, block: B:121:0x0216 A[Catch: all -> 0x0232, TryCatch #8 {all -> 0x0232, blocks: (B:3:0x0021, B:5:0x002d, B:7:0x0033, B:9:0x0039, B:20:0x0057, B:22:0x0069, B:27:0x0077, B:47:0x00d9, B:126:0x022a, B:93:0x019a, B:94:0x019d, B:57:0x00f7, B:71:0x0136, B:115:0x01fa, B:117:0x0200, B:118:0x0205, B:120:0x020b, B:121:0x0216, B:125:0x0222, B:107:0x01e0, B:111:0x01ec, B:97:0x01a0, B:98:0x01b1, B:99:0x01b2, B:100:0x01d8), top: B:147:0x0021 }] */
                            /* JADX WARN: Code duplicated, block: B:123:0x021e  */
                            /* JADX WARN: Code duplicated, block: B:124:0x0221  */
                            @Override // okhttp3.Callback
                            public void onResponse(Call call2, Response response) {
                                String message;
                                String str;
                                Throwable th;
                                Throwable th2;
                                Intrinsics.checkNotNullParameter(call2, "call");
                                Intrinsics.checkNotNullParameter(response, "response");
                                Response response2 = response;
                                FileSystemDownloadTask this_$iv = fileSystemDownloadTask;
                                UnifiedFileInterface destination$iv = unifiedFileInterface;
                                boolean isResume$iv = z;
                                long totalBytes$iv = j;
                                AtomicBoolean atomicBoolean = settled;
                                CancellableContinuation<String> cancellableContinuation = continuation;
                                try {
                                    Response resp = response2;
                                    try {
                                        try {
                                            try {
                                                if (!resp.isSuccessful()) {
                                                    throw new UnableToDownloadException("HTTP " + resp.code());
                                                }
                                                ResponseBody responseBody$iv = resp.body();
                                                if (responseBody$iv == null) {
                                                    throw new UnableToDownloadException("Empty response body");
                                                }
                                                boolean isPartial$iv = resp.code() == 206;
                                                long effectiveOffset$iv = (isResume$iv && isPartial$iv) ? totalBytes$iv : 0L;
                                                try {
                                                    long contentLength$iv = responseBody$iv.getContentLength();
                                                    long totalBytes$iv2 = FileSystemDownloadTaskKt.calculateDownloadTotalBytes(resp.code(), contentLength$iv, effectiveOffset$iv);
                                                    this_$iv.prepareDestinationForWrite(destination$iv, isResume$iv && isPartial$iv, effectiveOffset$iv);
                                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(responseBody$iv.byteStream());
                                                    try {
                                                        BufferedInputStream input$iv = bufferedInputStream;
                                                        try {
                                                            try {
                                                                OutputStream outputStream = destination$iv.outputStream(isResume$iv && isPartial$iv);
                                                                try {
                                                                    OutputStream output$iv = outputStream;
                                                                    byte[] buffer$iv = new byte[8192];
                                                                    Ref.IntRef bytesRead$iv = new Ref.IntRef();
                                                                    try {
                                                                        this_$iv.bytesWritten = effectiveOffset$iv;
                                                                        long totalBytesWritten$iv = effectiveOffset$iv;
                                                                        while (true) {
                                                                            int it$iv = input$iv.read(buffer$iv);
                                                                            BufferedInputStream input$iv2 = input$iv;
                                                                            Ref.IntRef bytesRead$iv2 = bytesRead$iv;
                                                                            try {
                                                                                bytesRead$iv2.element = it$iv;
                                                                                if (it$iv == -1) {
                                                                                    Unit unit = Unit.INSTANCE;
                                                                                    CloseableKt.closeFinally(outputStream, null);
                                                                                    Unit unit2 = Unit.INSTANCE;
                                                                                    CloseableKt.closeFinally(bufferedInputStream, null);
                                                                                    this_$iv.lastProgressTime = 0L;
                                                                                    this_$iv.bytesWritten = destination$iv.length();
                                                                                    this_$iv.emitProgress(this_$iv.bytesWritten, this_$iv.bytesWritten);
                                                                                    String p0 = destination$iv.getUri().toString();
                                                                                    FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResume(atomicBoolean, cancellableContinuation, p0);
                                                                                    break;
                                                                                }
                                                                                try {
                                                                                    if (!this_$iv.isCancelling) {
                                                                                        if (this_$iv.isPausing) {
                                                                                            try {
                                                                                                FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResume(atomicBoolean, cancellableContinuation, null);
                                                                                                CloseableKt.closeFinally(outputStream, null);
                                                                                                CloseableKt.closeFinally(bufferedInputStream, null);
                                                                                            } catch (Throwable th3) {
                                                                                                th2 = th3;
                                                                                            }
                                                                                        } else {
                                                                                            output$iv.write(buffer$iv, 0, bytesRead$iv2.element);
                                                                                            long offset$iv = totalBytes$iv;
                                                                                            long totalBytesWritten$iv2 = totalBytesWritten$iv + ((long) bytesRead$iv2.element);
                                                                                            try {
                                                                                                this_$iv.bytesWritten = totalBytesWritten$iv2;
                                                                                                long totalBytes$iv3 = totalBytes$iv2;
                                                                                                try {
                                                                                                    this_$iv.emitProgress(totalBytesWritten$iv2, totalBytes$iv3);
                                                                                                    totalBytes$iv2 = totalBytes$iv3;
                                                                                                    totalBytes$iv = offset$iv;
                                                                                                    bytesRead$iv = bytesRead$iv2;
                                                                                                    input$iv = input$iv2;
                                                                                                    totalBytesWritten$iv = totalBytesWritten$iv2;
                                                                                                } catch (Throwable th4) {
                                                                                                    th2 = th4;
                                                                                                }
                                                                                            } catch (Throwable th5) {
                                                                                                th2 = th5;
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            throw th2;
                                                                                        } catch (Throwable th6) {
                                                                                            CloseableKt.closeFinally(outputStream, th2);
                                                                                            throw th6;
                                                                                        }
                                                                                    }
                                                                                    CloseableKt.closeFinally(outputStream, null);
                                                                                    CloseableKt.closeFinally(bufferedInputStream, null);
                                                                                    break;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    try {
                                                                                        throw th;
                                                                                    } catch (Throwable th8) {
                                                                                        CloseableKt.closeFinally(bufferedInputStream, th);
                                                                                        throw th8;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th9) {
                                                                                th2 = th9;
                                                                            }
                                                                        }
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        CloseableKt.closeFinally(response2, null);
                                                                    } catch (Throwable th10) {
                                                                        th2 = th10;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th2 = th11;
                                                                }
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                            }
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                    }
                                                } catch (IOException e) {
                                                    e = e;
                                                    if (this_$iv.isPausing) {
                                                        FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResume(atomicBoolean, cancellableContinuation, null);
                                                    } else if (this_$iv.isCancelling) {
                                                        FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new DownloadCancelledException());
                                                    } else {
                                                        message = e.getMessage();
                                                        if (message == null) {
                                                            str = r3;
                                                        } else {
                                                            str = message;
                                                        }
                                                        FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new UnableToDownloadException(str));
                                                    }
                                                }
                                            } catch (IOException e2) {
                                                e = e2;
                                                if (this_$iv.isPausing) {
                                                    FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResume(atomicBoolean, cancellableContinuation, null);
                                                } else if (this_$iv.isCancelling) {
                                                    FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new DownloadCancelledException());
                                                } else {
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                        str = r3;
                                                    } else {
                                                        str = message;
                                                    }
                                                    FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new UnableToDownloadException(str));
                                                }
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            String message2 = e.getMessage();
                                            FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new UnableToDownloadException(message2 == null ? "Download failed" : message2));
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                    } catch (Exception e5) {
                                        e = e5;
                                    }
                                    if (this_$iv.isPausing) {
                                        FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResume(atomicBoolean, cancellableContinuation, null);
                                    } else if (this_$iv.isCancelling) {
                                        FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new DownloadCancelledException());
                                    } else {
                                        message = e.getMessage();
                                        if (message == null) {
                                            str = r3;
                                        } else {
                                            str = message;
                                        }
                                        FileSystemDownloadTask.AnonymousClass2.invokeSuspend$lambda$0$safeResumeWithException(atomicBoolean, cancellableContinuation, new UnableToDownloadException(str));
                                    }
                                    Unit unit4 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(response2, null);
                                } catch (Throwable th15) {
                                    try {
                                        throw th15;
                                    } catch (Throwable th16) {
                                        CloseableKt.closeFinally(response2, th15);
                                        throw th16;
                                    }
                                }
                            }
                        });
                    }
                    continuation.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: expo.modules.filesystem.FileSystemDownloadTask$downloadToFile$2$1$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable it) {
                            if (!fileSystemDownloadTask.isPausing) {
                                fileSystemDownloadTask.cancel();
                            }
                        }
                    });
                    Object result = cancellable$iv.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return result;
                case 1:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$safeResume(AtomicBoolean settled, CancellableContinuation<? super String> cancellableContinuation, String value) {
            if (settled.compareAndSet(false, true)) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m752constructorimpl(value));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$safeResumeWithException(AtomicBoolean settled, CancellableContinuation<? super String> cancellableContinuation, Exception e) {
            if (settled.compareAndSet(false, true)) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m752constructorimpl(ResultKt.createFailure(e)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadToFile(Request request, UnifiedFileInterface destination, boolean isResume, long offset, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(request, destination, isResume, offset, null), continuation);
    }

    private final void processDownloadResponse(Response resp, UnifiedFileInterface destination, boolean isResume, long offset, Function1<? super String, Unit> onComplete) throws UnableToDownloadException {
        long effectiveOffset;
        Throwable th;
        Throwable th2;
        if (!resp.isSuccessful()) {
            throw new UnableToDownloadException("HTTP " + resp.code());
        }
        ResponseBody responseBody = resp.body();
        if (responseBody == null) {
            throw new UnableToDownloadException("Empty response body");
        }
        boolean isPartial = resp.code() == 206;
        if (isResume && isPartial) {
            effectiveOffset = offset;
        } else {
            effectiveOffset = 0;
        }
        long contentLength = responseBody.getContentLength();
        long totalBytes = FileSystemDownloadTaskKt.calculateDownloadTotalBytes(resp.code(), contentLength, effectiveOffset);
        prepareDestinationForWrite(destination, isResume && isPartial, effectiveOffset);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(responseBody.byteStream());
        try {
            BufferedInputStream input = bufferedInputStream;
            try {
                OutputStream outputStream = destination.outputStream(isResume && isPartial);
                try {
                    OutputStream output = outputStream;
                    byte[] buffer = new byte[8192];
                    Ref.IntRef bytesRead = new Ref.IntRef();
                    long totalBytesWritten = effectiveOffset;
                    try {
                        this.bytesWritten = totalBytesWritten;
                        long totalBytesWritten2 = totalBytesWritten;
                        while (true) {
                            BufferedInputStream input2 = input;
                            try {
                                int it = input2.read(buffer);
                                input = input2;
                                Ref.IntRef bytesRead2 = bytesRead;
                                bytesRead2.element = it;
                                boolean isPartial2 = isPartial;
                                if (it != -1) {
                                    try {
                                        if (this.isCancelling) {
                                            CloseableKt.closeFinally(outputStream, null);
                                            CloseableKt.closeFinally(bufferedInputStream, null);
                                            return;
                                        }
                                        if (this.isPausing) {
                                            onComplete.invoke(null);
                                            CloseableKt.closeFinally(outputStream, null);
                                            CloseableKt.closeFinally(bufferedInputStream, null);
                                            return;
                                        } else {
                                            output.write(buffer, 0, bytesRead2.element);
                                            long totalBytesWritten3 = totalBytesWritten2 + ((long) bytesRead2.element);
                                            this.bytesWritten = totalBytesWritten3;
                                            emitProgress(totalBytesWritten3, totalBytes);
                                            isPartial = isPartial2;
                                            bytesRead = bytesRead2;
                                            totalBytesWritten2 = totalBytesWritten3;
                                        }
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        try {
                                            throw th2;
                                        } catch (Throwable th4) {
                                            CloseableKt.closeFinally(outputStream, th2);
                                            throw th4;
                                        }
                                    }
                                } else {
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(outputStream, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(bufferedInputStream, null);
                                    this.lastProgressTime = 0L;
                                    this.bytesWritten = destination.length();
                                    emitProgress(this.bytesWritten, this.bytesWritten);
                                    onComplete.invoke(destination.getUri().toString());
                                    return;
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                }
            } catch (Throwable th8) {
                th = th8;
                try {
                    throw th;
                } catch (Throwable th9) {
                    CloseableKt.closeFinally(bufferedInputStream, th);
                    throw th9;
                }
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void prepareDestinationForWrite(UnifiedFileInterface destination, boolean append, long offset) throws UnableToDownloadException {
        if (destination instanceof JavaFile) {
            UnifiedFileInterface parent = ((JavaFile) destination).getParentFile();
            if (parent != null && (parent instanceof JavaFile)) {
                ((JavaFile) parent).mkdirs();
            }
            if (append) {
                RandomAccessFile randomAccessFile = new RandomAccessFile((File) destination, "rw");
                try {
                    RandomAccessFile raf = randomAccessFile;
                    raf.setLength(offset);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(randomAccessFile, null);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(randomAccessFile, th);
                        throw th2;
                    }
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream((File) destination, false);
            try {
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                return;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(fileOutputStream, th3);
                    throw th4;
                }
            }
        }
        if (append && destination.length() != offset) {
            throw new UnableToDownloadException("Cannot resume download: destination length does not match resume data");
        }
        if (!append) {
            OutputStream outputStream = destination.outputStream(false);
            try {
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(outputStream, th5);
                    throw th6;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitProgress(long bytesWritten, long totalBytes) {
        long currentTime = System.currentTimeMillis();
        boolean shouldEmit = currentTime - this.lastProgressTime >= Duration.m2128getInWholeMillisecondsimpl(this.progressThrottleInterval) || bytesWritten == totalBytes;
        if (shouldEmit) {
            this.lastProgressTime = currentTime;
            emit("progress", MapsKt.mapOf(TuplesKt.to("bytesWritten", Long.valueOf(bytesWritten)), TuplesKt.to("totalBytes", Long.valueOf(totalBytes))));
        }
    }
}
