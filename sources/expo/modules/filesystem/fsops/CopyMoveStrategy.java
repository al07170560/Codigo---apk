package expo.modules.filesystem.fsops;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import androidx.documentfile.provider.DocumentFile;
import expo.modules.filesystem.CopyOrMoveDirectoryToFileException;
import expo.modules.filesystem.DestinationAlreadyExistsException;
import expo.modules.filesystem.DestinationDoesNotExistException;
import expo.modules.filesystem.UnableToMoveException;
import expo.modules.filesystem.unifiedfile.AssetFile;
import expo.modules.filesystem.unifiedfile.ContentProviderFile;
import expo.modules.filesystem.unifiedfile.JavaFile;
import expo.modules.filesystem.unifiedfile.SAFDocumentFile;
import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import expo.modules.kotlin.exception.Exceptions;
import java.io.File;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CopyMoveStrategy.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH ¢\u0006\u0002\b\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "", "file", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "<init>", "(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;)V", "getFile", "()Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "copyTo", "", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "(Lexpo/modules/filesystem/fsops/DestinationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveTo", "Landroid/net/Uri;", "tryNativeMove", "resolved", "Lexpo/modules/filesystem/fsops/DestinationSink;", "prepareAsDestination", "source", "prepareAsDestination$expo_file_system_release", "LocalFile", "SAF", "ContentProvider", "Asset", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy$Asset;", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy$ContentProvider;", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy$LocalFile;", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy$SAF;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CopyMoveStrategy {
    private final UnifiedFileInterface file;

    /* JADX INFO: renamed from: expo.modules.filesystem.fsops.CopyMoveStrategy$moveTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: CopyMoveStrategy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.filesystem.fsops.CopyMoveStrategy", f = "CopyMoveStrategy.kt", i = {0, 0, 0, 0, 0}, l = {40}, m = "moveTo$suspendImpl", n = {"$this", "spec", "resolved", "$this$moveTo_u24lambda_u241", "$i$a$-run-CopyMoveStrategy$moveTo$2"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CopyMoveStrategy.moveTo$suspendImpl(CopyMoveStrategy.this, null, this);
        }
    }

    public /* synthetic */ CopyMoveStrategy(UnifiedFileInterface unifiedFileInterface, DefaultConstructorMarker defaultConstructorMarker) {
        this(unifiedFileInterface);
    }

    public Object copyTo(DestinationSpec destinationSpec, Continuation<? super Unit> continuation) {
        return copyTo$suspendImpl(this, destinationSpec, continuation);
    }

    public Object moveTo(DestinationSpec destinationSpec, Continuation<? super Uri> continuation) {
        return moveTo$suspendImpl(this, destinationSpec, continuation);
    }

    public abstract DestinationSink prepareAsDestination$expo_file_system_release(UnifiedFileInterface source, DestinationSpec spec);

    private CopyMoveStrategy(UnifiedFileInterface file) {
        this.file = file;
    }

    protected UnifiedFileInterface getFile() {
        return this.file;
    }

    static /* synthetic */ Object copyTo$suspendImpl(CopyMoveStrategy $this, DestinationSpec spec, Continuation<? super Unit> continuation) {
        Object objReceiveFrom = spec.resolve$expo_file_system_release($this.getFile()).receiveFrom($this.getFile(), continuation);
        return objReceiveFrom == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objReceiveFrom : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    static /* synthetic */ Object moveTo$suspendImpl(CopyMoveStrategy $this, DestinationSpec spec, Continuation<? super Uri> continuation) throws UnableToMoveException {
        AnonymousClass1 anonymousClass1;
        CopyMoveStrategy $this$moveTo_u24lambda_u241;
        Object objReceiveFrom;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = $this.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = $this.new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DestinationSink resolved = spec.resolve$expo_file_system_release($this.getFile());
                Uri uriTryNativeMove = $this.tryNativeMove(resolved);
                if (uriTryNativeMove != null) {
                    return uriTryNativeMove;
                }
                $this$moveTo_u24lambda_u241 = $this;
                UnifiedFileInterface file = $this$moveTo_u24lambda_u241.getFile();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable($this);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(spec);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(resolved);
                anonymousClass1.L$3 = $this$moveTo_u24lambda_u241;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                objReceiveFrom = resolved.receiveFrom(file, anonymousClass1);
                if (objReceiveFrom == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
                break;
            case 1:
                int i = anonymousClass1.I$0;
                $this$moveTo_u24lambda_u241 = (CopyMoveStrategy) anonymousClass1.L$3;
                ResultKt.throwOnFailure($result);
                objReceiveFrom = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if ($this$moveTo_u24lambda_u241.getFile().deleteRecursively()) {
            return (Uri) objReceiveFrom;
        }
        throw new UnableToMoveException("Failed to delete source after move");
    }

    protected Uri tryNativeMove(DestinationSink resolved) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        return null;
    }

    /* JADX INFO: compiled from: CopyMoveStrategy.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0010¢\u0006\u0002\b\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lexpo/modules/filesystem/fsops/CopyMoveStrategy$LocalFile;", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "file", "Lexpo/modules/filesystem/unifiedfile/JavaFile;", "<init>", "(Lexpo/modules/filesystem/unifiedfile/JavaFile;)V", "getFile", "()Lexpo/modules/filesystem/unifiedfile/JavaFile;", "prepareAsDestination", "Lexpo/modules/filesystem/fsops/DestinationSink;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "prepareAsDestination$expo_file_system_release", "tryNativeMove", "Landroid/net/Uri;", "resolved", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LocalFile extends CopyMoveStrategy {
        private final JavaFile file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocalFile(JavaFile file) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public JavaFile getFile() {
            return this.file;
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public DestinationSink prepareAsDestination$expo_file_system_release(UnifiedFileInterface source, DestinationSpec spec) throws DestinationAlreadyExistsException, CopyOrMoveDirectoryToFileException, DestinationDoesNotExistException {
            JavaFile target;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            boolean sourceIsDir = source.isDirectory();
            String fileName = source.getFileName();
            if (fileName == null) {
                throw new IllegalArgumentException("Source has no file name");
            }
            if (sourceIsDir && !spec.isDirectory()) {
                throw new CopyOrMoveDirectoryToFileException();
            }
            if (sourceIsDir && spec.isDirectory()) {
                if (getFile().exists()) {
                    File $this$toUri$iv = new File(getFile(), fileName);
                    target = new JavaFile(Uri.fromFile($this$toUri$iv));
                } else {
                    UnifiedFileInterface parentFile = getFile().getParentFile();
                    if (!(parentFile != null && parentFile.exists())) {
                        throw new DestinationDoesNotExistException();
                    }
                    target = getFile();
                }
            } else if (!sourceIsDir && spec.isDirectory()) {
                if (!getFile().exists()) {
                    throw new DestinationDoesNotExistException();
                }
                File $this$toUri$iv2 = new File(getFile(), fileName);
                target = new JavaFile(Uri.fromFile($this$toUri$iv2));
            } else {
                UnifiedFileInterface parentFile2 = getFile().getParentFile();
                if (!(parentFile2 != null && parentFile2.exists())) {
                    throw new DestinationDoesNotExistException();
                }
                target = getFile();
            }
            JavaFile it = target.exists() ? target : null;
            if (it != null) {
                if (!spec.getOverwrite()) {
                    throw new DestinationAlreadyExistsException();
                }
                it.deleteRecursively();
            }
            return new DestinationSink.LocalFile(spec, target);
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        protected Uri tryNativeMove(DestinationSink resolved) {
            Object objM752constructorimpl;
            Intrinsics.checkNotNullParameter(resolved, "resolved");
            if (!(resolved instanceof DestinationSink.LocalFile)) {
                return null;
            }
            if (getFile().renameTo(((DestinationSink.LocalFile) resolved).getTarget())) {
                return ((DestinationSink.LocalFile) resolved).getTarget().getUri();
            }
            if (Build.VERSION.SDK_INT < 26) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                LocalFile $this$tryNativeMove_u24lambda_u242 = this;
                Path path = $this$tryNativeMove_u24lambda_u242.getFile().toPath();
                Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
                Path path2 = ((DestinationSink.LocalFile) resolved).getTarget().toPath();
                Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
                NioUtilitiesKt.moveFileNio(path, path2);
                objM752constructorimpl = Result.m752constructorimpl(((DestinationSink.LocalFile) resolved).getTarget().getUri());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            return (Uri) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
        }
    }

    /* JADX INFO: compiled from: CopyMoveStrategy.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0010¢\u0006\u0002\b\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lexpo/modules/filesystem/fsops/CopyMoveStrategy$SAF;", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "file", "Lexpo/modules/filesystem/unifiedfile/SAFDocumentFile;", "context", "Landroid/content/Context;", "<init>", "(Lexpo/modules/filesystem/unifiedfile/SAFDocumentFile;Landroid/content/Context;)V", "getFile", "()Lexpo/modules/filesystem/unifiedfile/SAFDocumentFile;", "prepareAsDestination", "Lexpo/modules/filesystem/fsops/DestinationSink;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "prepareAsDestination$expo_file_system_release", "tryNativeMove", "Landroid/net/Uri;", "resolved", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SAF extends CopyMoveStrategy {
        private final Context context;
        private final SAFDocumentFile file;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public SAFDocumentFile getFile() {
            return this.file;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SAF(SAFDocumentFile file, Context context) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(context, "context");
            this.file = file;
            this.context = context;
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public DestinationSink prepareAsDestination$expo_file_system_release(UnifiedFileInterface source, DestinationSpec spec) throws DestinationAlreadyExistsException, Exceptions.IllegalArgument, DestinationDoesNotExistException {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            String sourceFileName = source.getFileName();
            if (sourceFileName == null) {
                throw new Exceptions.IllegalArgument("Source " + source.getUri() + " has no file name", null, 2, null);
            }
            if (!spec.isDirectory()) {
                if (getFile().exists()) {
                    if (!spec.getOverwrite()) {
                        throw new DestinationAlreadyExistsException();
                    }
                    getFile().deleteRecursively();
                }
                return new DestinationSink.SAF(spec, getFile(), false);
            }
            if (!getFile().exists()) {
                if (source.isDirectory()) {
                    UnifiedFileInterface parentFile = getFile().getParentFile();
                    if (!(parentFile != null && parentFile.exists())) {
                        throw new DestinationDoesNotExistException();
                    }
                    return new DestinationSink.SAF(spec, getFile(), false);
                }
                throw new DestinationDoesNotExistException();
            }
            SAFDocumentFile existingChild = getFile().findFile(sourceFileName);
            if (existingChild != null) {
                if (!spec.getOverwrite()) {
                    throw new DestinationAlreadyExistsException();
                }
                existingChild.deleteRecursively();
            }
            return new DestinationSink.SAF(spec, getFile(), true);
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        protected Uri tryNativeMove(DestinationSink resolved) {
            DocumentFile parentFile;
            Uri sourceParent;
            DocumentFile documentFile;
            DocumentFile parentFile2;
            Uri destParent;
            Object objM752constructorimpl;
            Intrinsics.checkNotNullParameter(resolved, "resolved");
            if (!(resolved instanceof DestinationSink.SAF)) {
                return null;
            }
            SAFDocumentFile destination = ((DestinationSink.SAF) resolved).getTarget();
            DocumentFile documentFile2 = getFile().getDocumentFile();
            if (documentFile2 == null || (parentFile = documentFile2.getParentFile()) == null || (sourceParent = parentFile.getUri()) == null || (documentFile = destination.getDocumentFile()) == null || (parentFile2 = documentFile.getParentFile()) == null || (destParent = parentFile2.getUri()) == null) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                SAF $this$tryNativeMove_u24lambda_u241 = this;
                objM752constructorimpl = Result.m752constructorimpl(DocumentsContract.moveDocument($this$tryNativeMove_u24lambda_u241.context.getContentResolver(), $this$tryNativeMove_u24lambda_u241.getFile().getUri(), sourceParent, destParent));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            return (Uri) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
        }
    }

    /* JADX INFO: compiled from: CopyMoveStrategy.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0010¢\u0006\u0002\b\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lexpo/modules/filesystem/fsops/CopyMoveStrategy$ContentProvider;", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "file", "Lexpo/modules/filesystem/unifiedfile/ContentProviderFile;", "<init>", "(Lexpo/modules/filesystem/unifiedfile/ContentProviderFile;)V", "getFile", "()Lexpo/modules/filesystem/unifiedfile/ContentProviderFile;", "prepareAsDestination", "Lexpo/modules/filesystem/fsops/DestinationSink;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "prepareAsDestination$expo_file_system_release", "moveTo", "Landroid/net/Uri;", "(Lexpo/modules/filesystem/fsops/DestinationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ContentProvider extends CopyMoveStrategy {
        private final ContentProviderFile file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentProvider(ContentProviderFile file) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public ContentProviderFile getFile() {
            return this.file;
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public DestinationSink prepareAsDestination$expo_file_system_release(UnifiedFileInterface source, DestinationSpec spec) throws DestinationAlreadyExistsException {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            if (getFile().exists() && !spec.getOverwrite()) {
                throw new DestinationAlreadyExistsException();
            }
            return new DestinationSink.ContentResource(spec);
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public Object moveTo(DestinationSpec spec, Continuation<? super Uri> continuation) throws UnableToMoveException {
            throw new UnableToMoveException("Content provider file cannot be moved (provider-dependent)");
        }
    }

    /* JADX INFO: compiled from: CopyMoveStrategy.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0010¢\u0006\u0002\b\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lexpo/modules/filesystem/fsops/CopyMoveStrategy$Asset;", "Lexpo/modules/filesystem/fsops/CopyMoveStrategy;", "file", "Lexpo/modules/filesystem/unifiedfile/AssetFile;", "<init>", "(Lexpo/modules/filesystem/unifiedfile/AssetFile;)V", "getFile", "()Lexpo/modules/filesystem/unifiedfile/AssetFile;", "prepareAsDestination", "Lexpo/modules/filesystem/fsops/DestinationSink;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "prepareAsDestination$expo_file_system_release", "moveTo", "Landroid/net/Uri;", "(Lexpo/modules/filesystem/fsops/DestinationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Asset extends CopyMoveStrategy {
        private final AssetFile file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Asset(AssetFile file) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public AssetFile getFile() {
            return this.file;
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public DestinationSink prepareAsDestination$expo_file_system_release(UnifiedFileInterface source, DestinationSpec spec) throws DestinationAlreadyExistsException {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            if (getFile().exists() && !spec.getOverwrite()) {
                throw new DestinationAlreadyExistsException();
            }
            return new DestinationSink.Asset(spec);
        }

        @Override // expo.modules.filesystem.fsops.CopyMoveStrategy
        public Object moveTo(DestinationSpec spec, Continuation<? super Uri> continuation) throws UnableToMoveException {
            throw new UnableToMoveException("Assets cannot be moved (provider-dependent)");
        }
    }
}
