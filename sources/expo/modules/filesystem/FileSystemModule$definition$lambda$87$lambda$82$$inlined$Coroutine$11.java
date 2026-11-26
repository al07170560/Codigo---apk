package expo.modules.filesystem;

import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.services.FilePermissionService;
import java.net.URI;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", "", "expo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$11"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.FileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11", f = "FileSystemModule.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {272}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2", "p3", "p4", "$completion", "options", "resumeData", "to", "url", "task", "$i$a$-Coroutine-FileSystemModule$definition$1$16$4"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0"})
public final class FileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    public FileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
        FileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11 fileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11 = new FileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11(continuation);
        fileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11.L$0 = objArr;
        return fileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws InvalidResumeDataException, UnableToDownloadException, InvalidPermissionException, Exceptions.ReactContextLost {
        Object[] objArr = (Object[]) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Object p0 = objArr[0];
                Object p1 = objArr[1];
                Object p2 = objArr[2];
                Object p3 = objArr[3];
                Object p4 = objArr[4];
                FileSystemModule$definition$lambda$87$lambda$82$$inlined$Coroutine$11 $completion = this;
                DownloadTaskOptions options = (DownloadTaskOptions) p4;
                String resumeData = (String) p3;
                FileSystemPath to = (FileSystemPath) p2;
                URI url = (URI) p1;
                FileSystemDownloadTask task = (FileSystemDownloadTask) p0;
                to.validatePermission(FilePermissionService.Permission.WRITE);
                this.L$0 = SpillingKt.nullOutSpilledVariable(objArr);
                this.L$1 = SpillingKt.nullOutSpilledVariable(p0);
                this.L$2 = SpillingKt.nullOutSpilledVariable(p1);
                this.L$3 = SpillingKt.nullOutSpilledVariable(p2);
                this.L$4 = SpillingKt.nullOutSpilledVariable(p3);
                this.L$5 = SpillingKt.nullOutSpilledVariable(p4);
                this.L$6 = SpillingKt.nullOutSpilledVariable($completion);
                this.L$7 = SpillingKt.nullOutSpilledVariable(options);
                this.L$8 = SpillingKt.nullOutSpilledVariable(resumeData);
                this.L$9 = SpillingKt.nullOutSpilledVariable(to);
                this.L$10 = SpillingKt.nullOutSpilledVariable(url);
                this.L$11 = SpillingKt.nullOutSpilledVariable(task);
                this.I$0 = 0;
                this.label = 1;
                Object objResume = task.resume(url, to, resumeData, options, this);
                if (objResume != coroutine_suspended) {
                    return objResume;
                }
                return coroutine_suspended;
            case 1:
                int i = this.I$0;
                Object obj = this.L$5;
                Object obj2 = this.L$4;
                Object obj3 = this.L$3;
                Object obj4 = this.L$2;
                Object obj5 = this.L$1;
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
