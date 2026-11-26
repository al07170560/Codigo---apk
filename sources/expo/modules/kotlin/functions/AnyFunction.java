package expo.modules.kotlin.functions;

import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.exception.ArgumentCastException;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.InvalidArgsNumberException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.ConverterContext;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnyFunction.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ9\u0010$\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00052\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u000fH\u0004¢\u0006\u0002\u0010)J \u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0003H&J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020302H\u0000¢\u0006\u0002\b4J\u0010\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0084\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R&\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0013R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lexpo/modules/kotlin/functions/AnyFunction;", "", "name", "", "desiredArgsTypes", "", "Lexpo/modules/kotlin/types/AnyType;", "<init>", "(Ljava/lang/String;[Lexpo/modules/kotlin/types/AnyType;)V", "getName", "()Ljava/lang/String;", "getDesiredArgsTypes", "()[Lexpo/modules/kotlin/types/AnyType;", "[Lexpo/modules/kotlin/types/AnyType;", "canTakeOwner", "", "getCanTakeOwner$annotations", "()V", "getCanTakeOwner", "()Z", "setCanTakeOwner", "(Z)V", "ownerType", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "getOwnerType$annotations", "getOwnerType", "()Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "setOwnerType", "(Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;)V", "isEnumerable", "isEnumerable$expo_modules_core_debug", "setEnumerable$expo_modules_core_debug", "takesOwner", "getTakesOwner$expo_modules_core_debug", "requiredArgumentsCount", "", "convertArgs", "args", "converterContext", "Lexpo/modules/kotlin/types/ConverterContext;", "forceConversion", "([Ljava/lang/Object;Lexpo/modules/kotlin/types/ConverterContext;Z)[Ljava/lang/Object;", "attachToJSObject", "", "appContext", "Lexpo/modules/kotlin/AppContext;", "jsObject", "Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "moduleName", "getCppRequiredTypes", "", "Lexpo/modules/kotlin/jni/ExpectedType;", "getCppRequiredTypes$expo_modules_core_debug", "enumerable", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AnyFunction {
    private boolean canTakeOwner;
    private final AnyType[] desiredArgsTypes;
    private boolean isEnumerable;
    private final String name;
    private TypeDescriptor ownerType;
    private final int requiredArgumentsCount;

    public static /* synthetic */ void getCanTakeOwner$annotations() {
    }

    public static /* synthetic */ void getOwnerType$annotations() {
    }

    public abstract void attachToJSObject(AppContext appContext, JSDecoratorsBridgingObject jsObject, String moduleName);

    public AnyFunction(String name, AnyType[] desiredArgsTypes) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desiredArgsTypes, "desiredArgsTypes");
        this.name = name;
        this.desiredArgsTypes = desiredArgsTypes;
        this.isEnumerable = true;
        AnyFunction $this$requiredArgumentsCount_u24lambda_u241 = this;
        List $this$indexOfFirst$iv = ArraysKt.reversed($this$requiredArgumentsCount_u24lambda_u241.desiredArgsTypes);
        int index$iv = 0;
        Iterator it = $this$indexOfFirst$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it.next();
            AnyType it2 = (AnyType) item$iv;
            TypeDescriptor this_$iv = it2.getTypeDescriptor();
            if (!this_$iv.getTypeInfo().isNullable()) {
                break;
            } else {
                index$iv++;
            }
        }
        this.requiredArgumentsCount = index$iv < 0 ? 0 : $this$requiredArgumentsCount_u24lambda_u241.desiredArgsTypes.length - index$iv;
    }

    protected final String getName() {
        return this.name;
    }

    protected final AnyType[] getDesiredArgsTypes() {
        return this.desiredArgsTypes;
    }

    public final boolean getCanTakeOwner() {
        return this.canTakeOwner;
    }

    public final void setCanTakeOwner(boolean z) {
        this.canTakeOwner = z;
    }

    public final TypeDescriptor getOwnerType() {
        return this.ownerType;
    }

    public final void setOwnerType(TypeDescriptor typeDescriptor) {
        this.ownerType = typeDescriptor;
    }

    /* JADX INFO: renamed from: isEnumerable$expo_modules_core_debug, reason: from getter */
    public final boolean getIsEnumerable() {
        return this.isEnumerable;
    }

    public final void setEnumerable$expo_modules_core_debug(boolean z) {
        this.isEnumerable = z;
    }

    public final boolean getTakesOwner$expo_modules_core_debug() {
        AnyType anyType;
        TypeDescriptor this_$iv;
        Class<?> jClass;
        RawTypeDescriptor typeInfo;
        Class<?> jClass2;
        if (!this.canTakeOwner || (anyType = (AnyType) ArraysKt.firstOrNull(this.desiredArgsTypes)) == null || (this_$iv = anyType.getTypeDescriptor()) == null || (jClass = this_$iv.getTypeInfo().getJClass()) == null) {
            return false;
        }
        if (Intrinsics.areEqual(jClass, JavaScriptObject.class)) {
            return true;
        }
        TypeDescriptor typeDescriptor = this.ownerType;
        if (typeDescriptor == null || (typeInfo = typeDescriptor.getTypeInfo()) == null || (jClass2 = typeInfo.getJClass()) == null) {
            return false;
        }
        return Intrinsics.areEqual(jClass, jClass2);
    }

    public static /* synthetic */ Object[] convertArgs$default(AnyFunction anyFunction, Object[] objArr, ConverterContext converterContext, boolean z, int i, Object obj) throws CodedException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertArgs");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return anyFunction.convertArgs(objArr, converterContext, z);
    }

    protected final Object[] convertArgs(Object[] args, ConverterContext converterContext, boolean forceConversion) throws CodedException {
        Object[] finalArgs;
        UnexpectedException cause;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(converterContext, "converterContext");
        if (this.requiredArgumentsCount > args.length || args.length > this.desiredArgsTypes.length) {
            throw new InvalidArgsNumberException(args.length, this.desiredArgsTypes.length, this.requiredArgumentsCount);
        }
        if (this.desiredArgsTypes.length == args.length) {
            finalArgs = args;
        } else {
            finalArgs = new Object[this.desiredArgsTypes.length];
        }
        int length = args.length;
        for (int index = 0; index < length; index++) {
            Object element = args[index];
            AnyType desiredType = this.desiredArgsTypes[index];
            try {
                finalArgs[index] = desiredType.convert(element, converterContext, forceConversion);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable e$iv) {
                if (e$iv instanceof CodedException) {
                    cause = (CodedException) e$iv;
                } else {
                    cause = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
                }
                throw new ArgumentCastException(desiredType.getTypeDescriptor(), index, String.valueOf(element != null ? element.getClass() : null), cause);
            }
        }
        return finalArgs;
    }

    public final List<ExpectedType> getCppRequiredTypes$expo_modules_core_debug() {
        AnyType[] anyTypeArr = this.desiredArgsTypes;
        Collection destination$iv$iv = new ArrayList(anyTypeArr.length);
        for (AnyType anyType : anyTypeArr) {
            destination$iv$iv.add(anyType.getCppRequiredTypes());
        }
        return (List) destination$iv$iv;
    }

    public static /* synthetic */ AnyFunction enumerable$default(AnyFunction anyFunction, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enumerable");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        return anyFunction.enumerable(z);
    }

    public final AnyFunction enumerable(boolean isEnumerable) {
        AnyFunction $this$enumerable_u24lambda_u245 = this;
        $this$enumerable_u24lambda_u245.isEnumerable = isEnumerable;
        return this;
    }
}
