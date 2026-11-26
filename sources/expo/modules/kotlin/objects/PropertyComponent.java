package expo.modules.kotlin.objects;

import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.types.JSTypeConverterProvider;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PropertyComponent.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0014"}, d2 = {"Lexpo/modules/kotlin/objects/PropertyComponent;", "", "name", "", "getter", "Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "setter", "<init>", "(Ljava/lang/String;Lexpo/modules/kotlin/functions/SyncFunctionComponent;Lexpo/modules/kotlin/functions/SyncFunctionComponent;)V", "getName", "()Ljava/lang/String;", "getGetter", "()Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "getSetter", "attachToJSObject", "", "appContext", "Lexpo/modules/kotlin/AppContext;", "jsObject", "Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PropertyComponent {
    private final SyncFunctionComponent getter;
    private final String name;
    private final SyncFunctionComponent setter;

    public PropertyComponent(String name, SyncFunctionComponent getter, SyncFunctionComponent setter) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.getter = getter;
        this.setter = setter;
    }

    public /* synthetic */ PropertyComponent(String str, SyncFunctionComponent syncFunctionComponent, SyncFunctionComponent syncFunctionComponent2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : syncFunctionComponent, (i & 4) != 0 ? null : syncFunctionComponent2);
    }

    public final String getName() {
        return this.name;
    }

    public final SyncFunctionComponent getGetter() {
        return this.getter;
    }

    public final SyncFunctionComponent getSetter() {
        return this.setter;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    public final void attachToJSObject(final AppContext appContext, JSDecoratorsBridgingObject jsObject) {
        JNIFunctionBody jNIFunctionBody;
        JNIFunctionBody jniSetter;
        ExpectedType[] expectedTypeArr;
        ExpectedType[] expectedTypeArr2;
        Collection cppRequiredTypes$expo_modules_core_debug;
        Collection cppRequiredTypes$expo_modules_core_debug2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsObject, "jsObject");
        if (this.getter != null) {
            jNIFunctionBody = new JNIFunctionBody() { // from class: expo.modules.kotlin.objects.PropertyComponent$$ExternalSyntheticLambda0
                @Override // expo.modules.kotlin.jni.JNIFunctionBody
                public final Object invoke(Object[] objArr) {
                    return PropertyComponent.attachToJSObject$lambda$0(this.f$0, appContext, objArr);
                }
            };
        } else {
            jNIFunctionBody = null;
        }
        JNIFunctionBody jniGetter = jNIFunctionBody;
        if (this.setter != null) {
            jniSetter = new JNIFunctionBody() { // from class: expo.modules.kotlin.objects.PropertyComponent$$ExternalSyntheticLambda1
                @Override // expo.modules.kotlin.jni.JNIFunctionBody
                public final Object invoke(Object[] objArr) {
                    return PropertyComponent.attachToJSObject$lambda$1(this.f$0, appContext, objArr);
                }
            };
        } else {
            jniSetter = null;
        }
        String str = this.name;
        SyncFunctionComponent syncFunctionComponent = this.getter;
        boolean z = syncFunctionComponent != null && syncFunctionComponent.getTakesOwner$expo_modules_core_debug();
        SyncFunctionComponent syncFunctionComponent2 = this.getter;
        if (syncFunctionComponent2 == null || (cppRequiredTypes$expo_modules_core_debug2 = syncFunctionComponent2.getCppRequiredTypes$expo_modules_core_debug()) == null) {
            expectedTypeArr = new ExpectedType[0];
        } else {
            Collection $this$toTypedArray$iv = cppRequiredTypes$expo_modules_core_debug2;
            expectedTypeArr = (ExpectedType[]) $this$toTypedArray$iv.toArray(new ExpectedType[0]);
            if (expectedTypeArr == null) {
                expectedTypeArr = new ExpectedType[0];
            }
        }
        ExpectedType[] expectedTypeArr3 = expectedTypeArr;
        SyncFunctionComponent syncFunctionComponent3 = this.setter;
        boolean z2 = syncFunctionComponent3 != null && syncFunctionComponent3.getTakesOwner$expo_modules_core_debug();
        SyncFunctionComponent syncFunctionComponent4 = this.setter;
        if (syncFunctionComponent4 == null || (cppRequiredTypes$expo_modules_core_debug = syncFunctionComponent4.getCppRequiredTypes$expo_modules_core_debug()) == null) {
            expectedTypeArr2 = new ExpectedType[0];
        } else {
            Collection $this$toTypedArray$iv2 = cppRequiredTypes$expo_modules_core_debug;
            expectedTypeArr2 = (ExpectedType[]) $this$toTypedArray$iv2.toArray(new ExpectedType[0]);
            if (expectedTypeArr2 == null) {
                expectedTypeArr2 = new ExpectedType[0];
            }
        }
        jsObject.registerProperty(str, z, expectedTypeArr3, jniGetter, z2, expectedTypeArr2, jniSetter);
    }

    static final Object attachToJSObject$lambda$0(PropertyComponent this$0, AppContext $appContext, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Object result = this$0.getter.callUserImplementation(args, $appContext);
        return JSTypeConverterProvider.convertToJSValue$default(JSTypeConverterProvider.INSTANCE, result, null, true, 2, null);
    }

    static final Object attachToJSObject$lambda$1(PropertyComponent this$0, AppContext $appContext, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this$0.setter.callUserImplementation(args, $appContext);
        return null;
    }
}
