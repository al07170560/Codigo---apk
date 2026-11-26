package expo.modules.filesystem.fsops;

import android.os.ParcelFileDescriptor;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import expo.modules.kotlin.exception.Exceptions;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: Utilities.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001aL\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t26\u0010\n\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\t0\u000bH\u0080\bø\u0001\u0000\u001a\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001aD\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0080@¢\u0006\u0002\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"copyFileViaStream", "", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "dest", "copyFileViaChannel", "", "copyChannelContents", "size", "", "transferTo", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", ViewProps.POSITION, "count", "copyFileWithChannelFallback", "copyDirectoryViaStream", "copyDirectoryParallel", "copyFile", "parallelism", "", "(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lkotlin/jvm/functions/Function2;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UtilitiesKt {
    public static final void copyFileViaStream(UnifiedFileInterface source, UnifiedFileInterface dest) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (!source.isFile()) {
            throw new IllegalArgumentException("Source must be a file".toString());
        }
        InputStream inputStream = source.inputStream();
        try {
            InputStream input = inputStream;
            OutputStream outputStreamOutputStream$default = UnifiedFileInterface.outputStream$default(dest, false, 1, null);
            try {
                OutputStream output = outputStreamOutputStream$default;
                ByteStreamsKt.copyTo(input, output, 65536);
                CloseableKt.closeFinally(outputStreamOutputStream$default, null);
                CloseableKt.closeFinally(inputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStreamOutputStream$default, th);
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

    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2 A[Catch: all -> 0x00e7, TryCatch #4 {all -> 0x00e7, blocks: (B:13:0x0034, B:52:0x00cb, B:56:0x00d8, B:55:0x00d2, B:51:0x00c1), top: B:80:0x0034, outer: #10 }] */
    public static final boolean copyFileViaChannel(UnifiedFileInterface source, UnifiedFileInterface dest) {
        boolean z;
        Object objM752constructorimpl;
        boolean z2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        ParcelFileDescriptor srcPfd = source.openFileDescriptor("r");
        if (srcPfd == null) {
            return false;
        }
        ParcelFileDescriptor parcelFileDescriptor = srcPfd;
        try {
            ParcelFileDescriptor src = parcelFileDescriptor;
            ParcelFileDescriptor dstPfd = dest.openFileDescriptor("w");
            if (dstPfd == null) {
                CloseableKt.closeFinally(parcelFileDescriptor, null);
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = dstPfd;
            try {
                ParcelFileDescriptor dst = parcelFileDescriptor2;
                try {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        FileChannel channel = new FileInputStream(src.getFileDescriptor()).getChannel();
                        try {
                            FileChannel inCh = channel;
                            z = false;
                            try {
                                FileChannel channel2 = new FileOutputStream(dst.getFileDescriptor()).getChannel();
                                try {
                                    FileChannel outCh = channel2;
                                    long size$iv = inCh.size();
                                    long position$iv = 0;
                                    while (true) {
                                        if (position$iv < size$iv) {
                                            long count = size$iv - position$iv;
                                            long position = position$iv;
                                            long transferred$iv = inCh.transferTo(position, count, outCh);
                                            if (transferred$iv <= 0) {
                                                z2 = false;
                                                break;
                                            }
                                            position$iv += transferred$iv;
                                        } else {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                    CloseableKt.closeFinally(channel2, null);
                                    CloseableKt.closeFinally(channel, null);
                                    objM752constructorimpl = Result.m752constructorimpl(Boolean.valueOf(z2));
                                    if (Result.m755exceptionOrNullimpl(objM752constructorimpl) == null) {
                                        objM752constructorimpl = Boolean.valueOf(z);
                                    }
                                    boolean zBooleanValue = ((Boolean) objM752constructorimpl).booleanValue();
                                    CloseableKt.closeFinally(parcelFileDescriptor2, null);
                                    CloseableKt.closeFinally(parcelFileDescriptor, null);
                                    return zBooleanValue;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(channel2, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                Throwable th4 = th;
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    CloseableKt.closeFinally(channel, th4);
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z = false;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        z = false;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th8) {
                    th = th8;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    if (Result.m755exceptionOrNullimpl(objM752constructorimpl) == null) {
                        objM752constructorimpl = Boolean.valueOf(z);
                    }
                    boolean zBooleanValue2 = ((Boolean) objM752constructorimpl).booleanValue();
                    CloseableKt.closeFinally(parcelFileDescriptor2, null);
                    CloseableKt.closeFinally(parcelFileDescriptor, null);
                    return zBooleanValue2;
                }
            } catch (Throwable th9) {
                try {
                    throw th9;
                } catch (Throwable th10) {
                    CloseableKt.closeFinally(parcelFileDescriptor2, th9);
                    throw th10;
                }
            }
        } catch (Throwable th11) {
            try {
                throw th11;
            } catch (Throwable th12) {
                CloseableKt.closeFinally(parcelFileDescriptor, th11);
                throw th12;
            }
        }
    }

    public static final boolean copyChannelContents(long size, Function2<? super Long, ? super Long, Long> transferTo) {
        Intrinsics.checkNotNullParameter(transferTo, "transferTo");
        long position = 0;
        while (position < size) {
            long transferred = transferTo.invoke(Long.valueOf(position), Long.valueOf(size - position)).longValue();
            if (transferred <= 0) {
                return false;
            }
            position += transferred;
        }
        return true;
    }

    public static final void copyFileWithChannelFallback(UnifiedFileInterface source, UnifiedFileInterface dest) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (!copyFileViaChannel(source, dest)) {
            copyFileViaStream(source, dest);
        }
    }

    public static final void copyDirectoryViaStream(UnifiedFileInterface source, UnifiedFileInterface dest) throws Exceptions.IllegalArgument, Exceptions.IllegalStateException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (!source.isDirectory()) {
            throw new IllegalArgumentException("Source must be directory".toString());
        }
        if (!dest.isDirectory()) {
            throw new IllegalArgumentException("Dest must be directory".toString());
        }
        Iterable $this$forEach$iv = source.listFilesAsUnified();
        for (Object element$iv : $this$forEach$iv) {
            UnifiedFileInterface child = (UnifiedFileInterface) element$iv;
            String childName = child.getFileName();
            if (childName == null) {
                throw new Exceptions.IllegalArgument("Child has no file name", null, 2, null);
            }
            if (child.isDirectory()) {
                UnifiedFileInterface childDest = dest.createDirectory(childName);
                if (childDest == null) {
                    throw new Exceptions.IllegalStateException("Failed to create directory: " + childName, null, 2, null);
                }
                copyDirectoryViaStream(child, childDest);
            } else {
                String type = child.getType();
                if (type == null) {
                    type = "*/*";
                }
                UnifiedFileInterface childDest2 = dest.createFile(type, childName);
                if (childDest2 == null) {
                    throw new Exceptions.IllegalStateException("Failed to create file: " + childName, null, 2, null);
                }
                copyFileWithChannelFallback(child, childDest2);
            }
        }
    }

    public static /* synthetic */ Object copyDirectoryParallel$default(UnifiedFileInterface unifiedFileInterface, UnifiedFileInterface unifiedFileInterface2, Function2 function2, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function2 = AnonymousClass2.INSTANCE;
        }
        if ((i2 & 8) != 0) {
            i = 4;
        }
        return copyDirectoryParallel(unifiedFileInterface, unifiedFileInterface2, function2, i, continuation);
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.fsops.UtilitiesKt$copyDirectoryParallel$2, reason: invalid class name */
    /* JADX INFO: compiled from: Utilities.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<UnifiedFileInterface, UnifiedFileInterface, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(2, UtilitiesKt.class, "copyFileWithChannelFallback", "copyFileWithChannelFallback(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;)V", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(UnifiedFileInterface unifiedFileInterface, UnifiedFileInterface unifiedFileInterface2) {
            invoke2(unifiedFileInterface, unifiedFileInterface2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(UnifiedFileInterface p0, UnifiedFileInterface p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            UtilitiesKt.copyFileWithChannelFallback(p0, p1);
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.fsops.UtilitiesKt$copyDirectoryParallel$3, reason: invalid class name */
    /* JADX INFO: compiled from: Utilities.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.filesystem.fsops.UtilitiesKt$copyDirectoryParallel$3", f = "Utilities.kt", i = {0, 0}, l = {181}, m = "invokeSuspend", n = {"$this$coroutineScope", "semaphore"}, s = {"L$0", "L$1"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<UnifiedFileInterface, UnifiedFileInterface, Unit> $copyFile;
        final /* synthetic */ UnifiedFileInterface $dest;
        final /* synthetic */ int $parallelism;
        final /* synthetic */ UnifiedFileInterface $source;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(UnifiedFileInterface unifiedFileInterface, UnifiedFileInterface unifiedFileInterface2, int i, Function2<? super UnifiedFileInterface, ? super UnifiedFileInterface, Unit> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$source = unifiedFileInterface;
            this.$dest = unifiedFileInterface2;
            this.$parallelism = i;
            this.$copyFile = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$source, this.$dest, this.$parallelism, this.$copyFile, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!this.$source.isDirectory()) {
                        throw new IllegalArgumentException("Source must be directory".toString());
                    }
                    if (!this.$dest.isDirectory()) {
                        throw new IllegalArgumentException("Dest must be directory".toString());
                    }
                    Semaphore semaphore = SemaphoreKt.Semaphore$default(this.$parallelism, 0, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(semaphore);
                    this.label = 1;
                    if (invokeSuspend$walk(semaphore, $this$coroutineScope, this.$copyFile, this.$source, this.$dest, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:17:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:19:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:21:0x00de  */
        /* JADX WARN: Code duplicated, block: B:23:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:25:0x0135 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x0136  */
        /* JADX WARN: Code duplicated, block: B:28:0x0154  */
        /* JADX WARN: Code duplicated, block: B:30:0x0177  */
        /* JADX WARN: Code duplicated, block: B:32:0x01af A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:37:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:43:0x01d4 A[Catch: all -> 0x0253, TRY_LEAVE, TryCatch #1 {all -> 0x0253, blocks: (B:35:0x01c0, B:41:0x01ce, B:43:0x01d4), top: B:71:0x01c0 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0234  */
        /* JADX WARN: Code duplicated, block: B:65:0x025a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0016  */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x01b0 -> B:34:0x01bd). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public static final java.lang.Object invokeSuspend$walk(kotlinx.coroutines.sync.Semaphore r23, kotlinx.coroutines.CoroutineScope r24, kotlin.jvm.functions.Function2<? super expo.modules.filesystem.unifiedfile.UnifiedFileInterface, ? super expo.modules.filesystem.unifiedfile.UnifiedFileInterface, kotlin.Unit> r25, expo.modules.filesystem.unifiedfile.UnifiedFileInterface r26, expo.modules.filesystem.unifiedfile.UnifiedFileInterface r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
            /*
                Method dump skipped, instruction units count: 640
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.fsops.UtilitiesKt.AnonymousClass3.invokeSuspend$walk(kotlinx.coroutines.sync.Semaphore, kotlinx.coroutines.CoroutineScope, kotlin.jvm.functions.Function2, expo.modules.filesystem.unifiedfile.UnifiedFileInterface, expo.modules.filesystem.unifiedfile.UnifiedFileInterface, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static final Object copyDirectoryParallel(UnifiedFileInterface source, UnifiedFileInterface dest, Function2<? super UnifiedFileInterface, ? super UnifiedFileInterface, Unit> function2, int parallelism, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass3(source, dest, parallelism, function2, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
