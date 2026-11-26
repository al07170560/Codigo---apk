package expo.modules.filesystem;

import android.net.Uri;
import expo.modules.kotlin.activityresult.AppContextActivityResultLauncher;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", "", "expo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$3"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.FileSystemModule$definition$lambda$87$$inlined$Coroutine$9", f = "FileSystemModule.kt", i = {0, 0, 0, 0, 0}, l = {271}, m = "invokeSuspend", n = {"<destruct>", "p0", "$completion", "options", "$i$a$-Coroutine-FileSystemModule$definition$1$10"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
public final class FileSystemModule$definition$lambda$87$$inlined$Coroutine$9 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
    final /* synthetic */ Ref.ObjectRef $filePickerLauncher$inlined;
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemModule$definition$lambda$87$$inlined$Coroutine$9(Continuation continuation, Ref.ObjectRef objectRef) {
        super(3, continuation);
        this.$filePickerLauncher$inlined = objectRef;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
        FileSystemModule$definition$lambda$87$$inlined$Coroutine$9 fileSystemModule$definition$lambda$87$$inlined$Coroutine$9 = new FileSystemModule$definition$lambda$87$$inlined$Coroutine$9(continuation, this.$filePickerLauncher$inlined);
        fileSystemModule$definition$lambda$87$$inlined$Coroutine$9.L$0 = objArr;
        return fileSystemModule$definition$lambda$87$$inlined$Coroutine$9.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws PickerCancelledException {
        PickFileOptions options;
        AppContextActivityResultLauncher appContextActivityResultLauncher;
        List<String> listEmptyList;
        Object objLaunch;
        Boolean multipleFiles;
        Object[] objArr = (Object[]) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Object p0 = objArr[0];
                FileSystemModule$definition$lambda$87$$inlined$Coroutine$9 $completion = this;
                options = (PickFileOptions) p0;
                if (this.$filePickerLauncher$inlined.element == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("filePickerLauncher");
                    appContextActivityResultLauncher = null;
                } else {
                    appContextActivityResultLauncher = (AppContextActivityResultLauncher) this.$filePickerLauncher$inlined.element;
                }
                Uri initialUri = options != null ? options.getInitialUri() : null;
                if (options == null || (listEmptyList = options.getMimeTypes()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                FilePickerContractOptions filePickerContractOptions = new FilePickerContractOptions(initialUri, listEmptyList, (options == null || (multipleFiles = options.getMultipleFiles()) == null) ? false : multipleFiles.booleanValue(), PickerType.FILE);
                this.L$0 = SpillingKt.nullOutSpilledVariable(objArr);
                this.L$1 = SpillingKt.nullOutSpilledVariable(p0);
                this.L$2 = SpillingKt.nullOutSpilledVariable($completion);
                this.L$3 = options;
                this.I$0 = 0;
                this.label = 1;
                objLaunch = appContextActivityResultLauncher.launch(filePickerContractOptions, this);
                if (objLaunch == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = this.I$0;
                options = (PickFileOptions) this.L$3;
                Object obj = this.L$1;
                ResultKt.throwOnFailure($result);
                objLaunch = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        FilePickerContractResult result = (FilePickerContractResult) objLaunch;
        if (result instanceof FilePickerContractResult.Success) {
            if (options != null ? Intrinsics.areEqual(options.getMultipleFiles(), Boxing.boxBoolean(true)) : false) {
                return ((FilePickerContractResult.Success) result).getPaths();
            }
            return CollectionsKt.first((List) ((FilePickerContractResult.Success) result).getPaths());
        }
        if (result instanceof FilePickerContractResult.Cancelled) {
            throw new PickerCancelledException();
        }
        throw new NoWhenBranchMatchedException();
    }
}
