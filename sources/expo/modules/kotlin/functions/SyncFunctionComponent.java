package expo.modules.kotlin.functions;

import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.FunctionCallException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.ConverterContext;
import expo.modules.kotlin.types.ReturnType;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncFunctionComponent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BT\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012-\u0010\t\u001a)\u0012\u001d\u0012\u001b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\f\b\f\u0012\b\b\u0002\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00052\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0017J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0003H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010\t\u001a)\u0012\u001d\u0012\u001b\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\f\b\f\u0012\b\b\u0002\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "Lexpo/modules/kotlin/functions/AnyFunction;", "name", "", "argTypes", "", "Lexpo/modules/kotlin/types/AnyType;", "returnType", "Lexpo/modules/kotlin/types/ReturnType;", "body", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "args", "<init>", "(Ljava/lang/String;[Lexpo/modules/kotlin/types/AnyType;Lexpo/modules/kotlin/types/ReturnType;Lkotlin/jvm/functions/Function1;)V", "callUserImplementation", "converterContext", "Lexpo/modules/kotlin/types/ConverterContext;", "([Ljava/lang/Object;Lexpo/modules/kotlin/types/ConverterContext;)Ljava/lang/Object;", "getJNIFunctionBody", "Lexpo/modules/kotlin/jni/JNIFunctionBody;", "moduleName", "getJNIFunctionBody$expo_modules_core_debug", "attachToJSObject", "", "appContext", "Lexpo/modules/kotlin/AppContext;", "jsObject", "Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SyncFunctionComponent extends AnyFunction {
    private final Function1<Object[], Object> body;
    private final ReturnType returnType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SyncFunctionComponent(String name, AnyType[] argTypes, ReturnType returnType, Function1<? super Object[], ? extends Object> body) {
        super(name, argTypes);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(argTypes, "argTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(body, "body");
        this.returnType = returnType;
        this.body = body;
    }

    public final Object callUserImplementation(Object[] args, ConverterContext converterContext) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(converterContext, "converterContext");
        return this.body.invoke(AnyFunction.convertArgs$default(this, args, converterContext, false, 4, null));
    }

    public final JNIFunctionBody getJNIFunctionBody$expo_modules_core_debug(final String moduleName, final ConverterContext converterContext) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(converterContext, "converterContext");
        return new JNIFunctionBody() { // from class: expo.modules.kotlin.functions.SyncFunctionComponent$$ExternalSyntheticLambda0
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return SyncFunctionComponent.getJNIFunctionBody$lambda$2(this.f$0, moduleName, converterContext, objArr);
            }
        };
    }

    static final Object getJNIFunctionBody$lambda$2(SyncFunctionComponent this$0, String $moduleName, ConverterContext $converterContext, Object[] args) throws FunctionCallException {
        UnexpectedException it;
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            Object result = this$0.callUserImplementation(args, $converterContext);
            return this$0.returnType.convertToJS(result);
        } catch (Throwable e$iv) {
            if (e$iv instanceof CodedException) {
                it = (CodedException) e$iv;
            } else {
                it = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
            }
            throw new FunctionCallException(this$0.getName(), $moduleName, it);
        }
    }

    @Override // expo.modules.kotlin.functions.AnyFunction
    public void attachToJSObject(AppContext appContext, JSDecoratorsBridgingObject jsObject, String moduleName) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsObject, "jsObject");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        String name = getName();
        boolean takesOwner$expo_modules_core_debug = getTakesOwner$expo_modules_core_debug();
        boolean zIsEnumerable$expo_modules_core_debug = getIsEnumerable();
        Collection $this$toTypedArray$iv = getCppRequiredTypes$expo_modules_core_debug();
        jsObject.registerSyncFunction(name, takesOwner$expo_modules_core_debug, zIsEnumerable$expo_modules_core_debug, (ExpectedType[]) $this$toTypedArray$iv.toArray(new ExpectedType[0]), this.returnType.getCppType().getValue(), getJNIFunctionBody$expo_modules_core_debug(moduleName, appContext));
    }
}
