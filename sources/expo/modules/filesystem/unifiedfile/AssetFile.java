package expo.modules.filesystem.unifiedfile;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import expo.modules.filesystem.fsops.CopyMoveStrategy;
import expo.modules.filesystem.fsops.DestinationSpec;
import expo.modules.kotlin.AppContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AssetFile.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001f\u001a\u00020\u000fH\u0016J\b\u0010 \u001a\u00020\u000fH\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\"H\u0016J\u000f\u0010%\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0002\u0010'J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000fH\u0016J\b\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020&H\u0016J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u000003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010#\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\rR\u0016\u0010(\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\rR\u0016\u0010*\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0014\u00104\u001a\u000205X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lexpo/modules/filesystem/unifiedfile/AssetFile;", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/content/Context;Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "path", "", "getPath", "()Ljava/lang/String;", "exists", "", "isDirectory", "isFile", "contentUri", "getContentUri", "setContentUri", "(Landroid/net/Uri;)V", "appContext", "Lexpo/modules/kotlin/AppContext;", "parentFile", "getParentFile", "()Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "createFile", "mimeType", "displayName", "createDirectory", "delete", "deleteRecursively", "listFilesAsUnified", "", "type", "getType", "lastModified", "", "()Ljava/lang/Long;", "fileName", "getFileName", "creationTime", "getCreationTime", "outputStream", "Ljava/io/OutputStream;", "append", "inputStream", "Ljava/io/InputStream;", "length", "walkTopDown", "Lkotlin/sequences/Sequence;", "copyMoveStrategy", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "getCopyMoveStrategy", "()Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AssetFile implements UnifiedFileInterface {
    private Uri contentUri;
    private final Context context;
    private final CopyMoveStrategy copyMoveStrategy;
    private final String path;
    private final Uri uri;

    public AssetFile(Context context, Uri uri) {
        String strTrimStart;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.context = context;
        this.uri = uri;
        String path = getUri().getPath();
        if (path == null || (strTrimStart = StringsKt.trimStart(path, IOUtils.DIR_SEPARATOR_UNIX)) == null) {
            throw new IllegalArgumentException("Invalid asset URI: " + getUri());
        }
        this.path = strTrimStart;
        this.copyMoveStrategy = new CopyMoveStrategy.Asset(this);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Object copyTo(DestinationSpec dest, Continuation<? super Unit> continuation) {
        return super.copyTo(dest, continuation);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Uri getUri() {
        return this.uri;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Object moveTo(DestinationSpec dest, Continuation<? super Uri> continuation) {
        return super.moveTo(dest, continuation);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public ParcelFileDescriptor openFileDescriptor(String mode) {
        return super.openFileDescriptor(mode);
    }

    public final String getPath() {
        return this.path;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public boolean exists() {
        return isDirectory() || isFile();
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public boolean isDirectory() throws IOException {
        String[] list = this.context.getAssets().list(this.path);
        if (list != null) {
            return (list.length == 0) ^ true;
        }
        return false;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public boolean isFile() {
        Object objM752constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AssetFile $this$isFile_u24lambda_u241 = this;
            InputStream inputStreamOpen = $this$isFile_u24lambda_u241.context.getAssets().open($this$isFile_u24lambda_u241.path);
            try {
                InputStream inputStream = inputStreamOpen;
                CloseableKt.closeFinally(inputStreamOpen, null);
                objM752constructorimpl = Result.m752constructorimpl(true);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m755exceptionOrNullimpl(objM752constructorimpl) != null) {
            objM752constructorimpl = false;
        }
        return ((Boolean) objM752constructorimpl).booleanValue();
    }

    public final Uri getContentUri() {
        return this.contentUri;
    }

    public final void setContentUri(Uri uri) {
        this.contentUri = uri;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Uri getContentUri(AppContext appContext) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        InputStream inputStream = inputStream();
        try {
            InputStream inputStream2 = inputStream;
            File outputFile = new File(this.context.getCacheDir(), "expo_shared_assets/" + getFileName());
            File parentFile = outputFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
            try {
                FileOutputStream outputStream = fileOutputStream;
                ByteStreamsKt.copyTo$default(inputStream2, outputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                Uri newContentUri = new JavaFile(Uri.fromFile(outputFile)).getContentUri(appContext);
                this.contentUri = newContentUri;
                CloseableKt.closeFinally(inputStream, null);
                return newContentUri;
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
                CloseableKt.closeFinally(inputStream, th3);
                throw th4;
            }
        }
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public UnifiedFileInterface getParentFile() {
        String currentPath = getUri().getPath();
        if (currentPath == null) {
            currentPath = "";
        }
        if (currentPath.length() == 0) {
            return null;
        }
        String parentPath = StringsKt.substringBeforeLast$default(currentPath, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        String $this$toUri$iv = "asset:///" + parentPath;
        Uri parentUri = Uri.parse($this$toUri$iv);
        return new AssetFile(this.context, parentUri);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public UnifiedFileInterface createFile(String mimeType, String displayName) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        throw new UnsupportedOperationException("Asset files are not writable and cannot be created");
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public UnifiedFileInterface createDirectory(String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        throw new UnsupportedOperationException("Asset directories are not writable and cannot be created");
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public boolean delete() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public boolean deleteRecursively() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public List<UnifiedFileInterface> listFilesAsUnified() throws IOException {
        String childPath;
        AssetFile assetFile = this;
        String[] list = assetFile.context.getAssets().list(assetFile.path);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        Collection destination$iv$iv = new ArrayList(list.length);
        int length = list.length;
        int i = 0;
        while (i < length) {
            String str = list[i];
            if (assetFile.path.length() == 0) {
                childPath = str;
            } else {
                childPath = assetFile.path + "/" + str;
            }
            Context context = assetFile.context;
            String $this$toUri$iv = "asset:///" + childPath;
            destination$iv$iv.add(new AssetFile(context, Uri.parse($this$toUri$iv)));
            i++;
            assetFile = this;
        }
        return (List) destination$iv$iv;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public String getType() {
        String extension = MimeTypeMap.getFileExtensionFromUrl(getUri().toString());
        Intrinsics.checkNotNull(extension);
        if (extension.length() > 0) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String lowerCase = extension.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return singleton.getMimeTypeFromExtension(lowerCase);
        }
        return null;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Long lastModified() {
        return null;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public String getFileName() {
        return getUri().getLastPathSegment();
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Long getCreationTime() {
        return null;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public OutputStream outputStream(boolean append) {
        throw new UnsupportedOperationException("Asset files are not writable");
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public InputStream inputStream() throws IOException {
        InputStream inputStreamOpen = this.context.getAssets().open(this.path);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return inputStreamOpen;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f A[Catch: all -> 0x0079, LOOP:0: B:22:0x0065->B:24:0x006f, LOOP_END, TryCatch #3 {all -> 0x0079, blocks: (B:21:0x005c, B:22:0x0065, B:24:0x006f, B:25:0x0072), top: B:41:0x005c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0072 A[SYNTHETIC] */
    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public long length() {
        long size;
        InputStream inputStreamOpen;
        InputStream inputStream;
        byte[] buffer;
        int it;
        try {
            Result.Companion companion = Result.INSTANCE;
            AssetFile $this$length_u24lambda_u247 = this;
            AssetFileDescriptor assetFileDescriptorOpenFd = $this$length_u24lambda_u247.context.getAssets().openFd($this$length_u24lambda_u247.path);
            try {
                AssetFileDescriptor assetFileDescriptor = assetFileDescriptorOpenFd;
                long length = assetFileDescriptor.getLength();
                try {
                    try {
                        if (length > 0) {
                            CloseableKt.closeFinally(assetFileDescriptorOpenFd, null);
                            return length;
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(assetFileDescriptorOpenFd, null);
                        Result.m752constructorimpl(Unit.INSTANCE);
                        Result.Companion companion2 = Result.INSTANCE;
                        AssetFile $this$length_u24lambda_u2410 = this;
                        size = 0;
                        inputStreamOpen = $this$length_u24lambda_u2410.context.getAssets().open($this$length_u24lambda_u2410.path);
                        inputStream = inputStreamOpen;
                        buffer = new byte[8192];
                        while (true) {
                            it = inputStream.read(buffer);
                            if (it != -1) {
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStreamOpen, null);
                                return size;
                            }
                            size += (long) it;
                        }
                        inputStream = inputStreamOpen;
                        buffer = new byte[8192];
                        while (true) {
                            it = inputStream.read(buffer);
                            if (it != -1) {
                                Unit unit3 = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStreamOpen, null);
                                return size;
                            }
                            size += (long) it;
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m752constructorimpl(ResultKt.createFailure(th));
                            return 0L;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                    Result.Companion companion4 = Result.INSTANCE;
                    AssetFile $this$length_u24lambda_u2411 = this;
                    size = 0;
                    inputStreamOpen = $this$length_u24lambda_u2411.context.getAssets().open($this$length_u24lambda_u2411.path);
                } catch (Throwable th3) {
                    Result.Companion companion5 = Result.INSTANCE;
                    Result.m752constructorimpl(ResultKt.createFailure(th3));
                    return 0L;
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(assetFileDescriptorOpenFd, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m752constructorimpl(ResultKt.createFailure(th6));
        }
        Result.Companion companion7 = Result.INSTANCE;
        Result.m752constructorimpl(ResultKt.createFailure(th6));
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.unifiedfile.AssetFile$walkTopDown$1, reason: invalid class name */
    /* JADX INFO: compiled from: AssetFile.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lexpo/modules/filesystem/unifiedfile/AssetFile;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.filesystem.unifiedfile.AssetFile$walkTopDown$1", f = "AssetFile.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {138, 148}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "assets", "$this$forEach$iv", "element$iv", "assetName", "childPath", "childFile", "$i$f$forEach", "$i$a$-forEach-AssetFile$walkTopDown$1$1"}, s = {"L$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "I$0", "I$3"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super AssetFile>, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AssetFile.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super AssetFile> sequenceScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x008e  */
        /* JADX WARN: Code duplicated, block: B:19:0x009e  */
        /* JADX WARN: Code duplicated, block: B:20:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:26:0x0125 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0126  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0126 -> B:28:0x012f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 338
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.unifiedfile.AssetFile.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Sequence<AssetFile> walkTopDown() {
        return SequencesKt.sequence(new AnonymousClass1(null));
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public CopyMoveStrategy getCopyMoveStrategy() {
        return this.copyMoveStrategy;
    }
}
