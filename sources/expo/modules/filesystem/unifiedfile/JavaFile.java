package expo.modules.filesystem.unifiedfile;

import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import expo.modules.filesystem.fsops.CopyMoveStrategy;
import expo.modules.filesystem.fsops.DestinationSpec;
import expo.modules.kotlin.AppContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FileWalkDirection;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: JavaFile.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u000eH\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00000*H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010+\u001a\u00020,X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lexpo/modules/filesystem/unifiedfile/JavaFile;", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "Ljava/io/File;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "parentFile", "getParentFile", "()Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "createFile", "mimeType", "", "displayName", "createDirectory", "deleteRecursively", "", "getContentUri", "appContext", "Lexpo/modules/kotlin/AppContext;", "listFilesAsUnified", "", "type", "getType", "()Ljava/lang/String;", "fileName", "getFileName", "creationTime", "", "getCreationTime", "()Ljava/lang/Long;", "outputStream", "Ljava/io/OutputStream;", "append", "inputStream", "Ljava/io/InputStream;", "openFileDescriptor", "Landroid/os/ParcelFileDescriptor;", "mode", "walkTopDown", "Lkotlin/sequences/Sequence;", "copyMoveStrategy", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "getCopyMoveStrategy", "()Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JavaFile extends File implements UnifiedFileInterface {
    private final CopyMoveStrategy copyMoveStrategy;
    private final Uri uri;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaFile(Uri uri) {
        super(URI.create(uri.toString()));
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.copyMoveStrategy = new CopyMoveStrategy.LocalFile(this);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Object copyTo(DestinationSpec dest, Continuation<? super Unit> continuation) {
        return super.copyTo(dest, continuation);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Uri getUri() {
        return this.uri;
    }

    @Override // java.io.File, expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public /* bridge */ /* synthetic */ Long lastModified() {
        return Long.valueOf(lastModified());
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Object moveTo(DestinationSpec dest, Continuation<? super Uri> continuation) {
        return super.moveTo(dest, continuation);
    }

    @Override // java.io.File, expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public UnifiedFileInterface getParentFile() {
        Uri it;
        File $this$toUri$iv = super.getParentFile();
        return ($this$toUri$iv == null || (it = Uri.fromFile($this$toUri$iv)) == null) ? null : new JavaFile(it);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public UnifiedFileInterface createFile(String mimeType, String displayName) throws IOException {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        File childFile = new File(this, displayName);
        childFile.createNewFile();
        return new JavaFile(Uri.fromFile(childFile));
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public UnifiedFileInterface createDirectory(String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        File childFile = new File(this, displayName);
        childFile.mkdir();
        return new JavaFile(Uri.fromFile(childFile));
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public boolean deleteRecursively() {
        File[] fileArrListFiles;
        if (isDirectory() && (fileArrListFiles = listFiles()) != null) {
            for (File file : fileArrListFiles) {
                Intrinsics.checkNotNull(file);
                FilesKt.deleteRecursively(file);
            }
        }
        return super.delete();
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Uri getContentUri(AppContext appContext) throws XmlPullParserException, IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Uri uriForFile = FileProvider.getUriForFile(appContext.getThrowingActivity().getApplication(), appContext.getThrowingActivity().getApplication().getPackageName() + ".FileSystemFileProvider", this);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public List<UnifiedFileInterface> listFilesAsUnified() {
        File[] fileArrListFiles = super.listFiles();
        if (fileArrListFiles == null) {
            return CollectionsKt.emptyList();
        }
        Collection destination$iv$iv = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNull(file);
            destination$iv$iv.add(new JavaFile(Uri.fromFile(file)));
        }
        return (List) destination$iv$iv;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public String getType() {
        String $this$_get_type__u24lambda_u243 = MimeTypeMap.getFileExtensionFromUrl(getPath());
        if ($this$_get_type__u24lambda_u243 == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = $this$_get_type__u24lambda_u243.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public String getFileName() {
        return super.getName();
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Long getCreationTime() throws IOException {
        if (Build.VERSION.SDK_INT >= 26) {
            String path = getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            Path path2 = Paths.get(path, new String[0]);
            Intrinsics.checkNotNullExpressionValue(path2, "get(...)");
            BasicFileAttributes attributes = Files.readAttributes(path2, (Class<BasicFileAttributes>) BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0));
            Intrinsics.checkNotNullExpressionValue(attributes, "readAttributes(...)");
            Duration.Companion companion = Duration.INSTANCE;
            return Long.valueOf(Duration.m2128getInWholeMillisecondsimpl(DurationKt.toDuration(attributes.creationTime().toMillis(), DurationUnit.MILLISECONDS)));
        }
        return null;
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public OutputStream outputStream(boolean append) {
        return new FileOutputStream(this, append);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public InputStream inputStream() {
        return new FileInputStream(this);
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public ParcelFileDescriptor openFileDescriptor(String mode) {
        Object objM752constructorimpl;
        int pfdMode;
        Intrinsics.checkNotNullParameter(mode, "mode");
        try {
            Result.Companion companion = Result.INSTANCE;
            JavaFile $this$openFileDescriptor_u24lambda_u244 = this;
            if (Intrinsics.areEqual(mode, "r")) {
                pfdMode = 268435456;
            } else {
                if (!Intrinsics.areEqual(mode, "w")) {
                    return null;
                }
                pfdMode = 738197504;
            }
            objM752constructorimpl = Result.m752constructorimpl(ParcelFileDescriptor.open($this$openFileDescriptor_u24lambda_u244, pfdMode));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        return (ParcelFileDescriptor) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
    }

    static final JavaFile walkTopDown$lambda$5(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new JavaFile(Uri.fromFile(it));
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public Sequence<JavaFile> walkTopDown() {
        return SequencesKt.map(FilesKt.walk(this, FileWalkDirection.TOP_DOWN), new Function1() { // from class: expo.modules.filesystem.unifiedfile.JavaFile$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JavaFile.walkTopDown$lambda$5((File) obj);
            }
        });
    }

    @Override // expo.modules.filesystem.unifiedfile.UnifiedFileInterface
    public CopyMoveStrategy getCopyMoveStrategy() {
        return this.copyMoveStrategy;
    }
}
