package expo.modules.filesystem;

import com.facebook.common.util.UriUtil;
import expo.modules.kotlin.types.Either;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", "", "expo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$7"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.FileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4", f = "FileSystemModule.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {271}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2", "$completion", "options", UriUtil.LOCAL_CONTENT_SCHEME, "file", "$i$a$-Coroutine-FileSystemModule$definition$1$12$5"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
public final class FileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ FileSystemModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4(Continuation continuation, FileSystemModule fileSystemModule) {
        super(3, continuation);
        this.this$0 = fileSystemModule;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
        FileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4 fileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4 = new FileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4(continuation, this.this$0);
        fileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4.L$0 = objArr;
        return fileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object[] objArr = (Object[]) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Object p0 = objArr[0];
                Object p1 = objArr[1];
                Object p2 = objArr[2];
                FileSystemModule$definition$lambda$87$lambda$45$$inlined$Coroutine$4 $completion = this;
                WriteOptions options = (WriteOptions) p2;
                Either content = (Either) p1;
                FileSystemFile file = (FileSystemFile) p0;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                FileSystemModule$definition$1$12$5$1 fileSystemModule$definition$1$12$5$1 = new FileSystemModule$definition$1$12$5$1(this.this$0, file, content, options, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(objArr);
                this.L$1 = SpillingKt.nullOutSpilledVariable(p0);
                this.L$2 = SpillingKt.nullOutSpilledVariable(p1);
                this.L$3 = SpillingKt.nullOutSpilledVariable(p2);
                this.L$4 = SpillingKt.nullOutSpilledVariable($completion);
                this.L$5 = SpillingKt.nullOutSpilledVariable(options);
                this.L$6 = SpillingKt.nullOutSpilledVariable(content);
                this.L$7 = SpillingKt.nullOutSpilledVariable(file);
                this.I$0 = 0;
                this.label = 1;
                if (BuildersKt.withContext(io2, fileSystemModule$definition$1$12$5$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = this.I$0;
                Object obj = this.L$3;
                Object obj2 = this.L$2;
                Object obj3 = this.L$1;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
