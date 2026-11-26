package expo.modules.kotlin.jni.decorators;

import androidx.tracing.Trace;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.WritableNativeMap;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.classcomponent.ClassDefinitionData;
import expo.modules.kotlin.functions.AnyFunction;
import expo.modules.kotlin.functions.BaseAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.jni.Destructible;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import expo.modules.kotlin.modules.ModuleDefinitionBuilderKt;
import expo.modules.kotlin.objects.ConstantComponent;
import expo.modules.kotlin.objects.ObjectDefinitionData;
import expo.modules.kotlin.objects.PropertyComponent;
import expo.modules.kotlin.runtime.Runtime;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.views.ViewManagerDefinition;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSDecoratorsBridgingObject.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0007H\u0082 J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086 JD\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086 ¢\u0006\u0002\u0010\u001aJ<\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u001cH\u0086 ¢\u0006\u0002\u0010\u001dJV\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020\u00112\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010$\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0002\u0010%J\u001b\u0010&\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010'H\u0086 J\u0019\u0010(\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0000H\u0086 JZ\u0010*\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010.2\u0006\u0010/\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0086 ¢\u0006\u0002\u00100J\u000e\u00101\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u00102\u001a\u00020\nH\u0004J\b\u00103\u001a\u00020\u0007H\u0016J\n\u00104\u001a\u00020\n*\u000205J\u001a\u00106\u001a\u00020\n*\u0002052\u0006\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u000209J\u0012\u0010:\u001a\u00020\n*\u0002052\u0006\u00108\u001a\u000209J \u0010;\u001a\u00020\n*\b\u0012\u0004\u0012\u00020=0<2\u0006\u00108\u001a\u0002092\u0006\u0010>\u001a\u00020?J\u001a\u0010@\u001a\u00020\n*\u00020=2\u0006\u00108\u001a\u0002092\u0006\u0010>\u001a\u00020?J\u001a\u0010A\u001a\u00020\n*\u00020=2\u0006\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u000209J.\u0010B\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u000f2\u0006\u00108\u001a\u0002092\u0006\u0010>\u001a\u00020?J*\u0010F\u001a\u00020\n*\u00020D2\u0006\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020\u000f2\u0006\u00108\u001a\u0002092\u0006\u0010>\u001a\u00020?R\u0010\u0010\u0006\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "Lexpo/modules/kotlin/jni/Destructible;", "jniDeallocator", "Lexpo/modules/kotlin/jni/JNIDeallocator;", "<init>", "(Lexpo/modules/kotlin/jni/JNIDeallocator;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "initHybrid", "registerConstants", "", "constants", "Lcom/facebook/react/bridge/NativeMap;", "registerSyncFunction", "name", "", "takesOwner", "", "enumerable", "desiredTypes", "", "Lexpo/modules/kotlin/jni/ExpectedType;", "cppReturnType", "", "body", "Lexpo/modules/kotlin/jni/JNIFunctionBody;", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;ILexpo/modules/kotlin/jni/JNIFunctionBody;)V", "registerAsyncFunction", "Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;)V", "registerProperty", "getterTakesOwner", "getterExpectedType", "getter", "setterTakesOwner", "setterExpectedType", "setter", "(Ljava/lang/String;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "registerConstant", "Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;", "registerObject", "jsDecoratorsBridgingObject", "registerClass", "prototypeDecorator", "constructorDecorator", "ownerClass", "Ljava/lang/Class;", "isSharedRef", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;ZLjava/lang/Class;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "registerModuleName", "finalize", "getHybridDataForJNIDeallocator", "exportConstants", "Lexpo/modules/kotlin/objects/ObjectDefinitionData;", "exportFunctions", "objectName", "appContext", "Lexpo/modules/kotlin/AppContext;", "exportProperties", "exportClasses", "", "Lexpo/modules/kotlin/classcomponent/ClassDefinitionData;", "runtime", "Lexpo/modules/kotlin/runtime/Runtime;", "exportClass", "exportStaticFunctions", "exportViewPrototypes", "", "Lexpo/modules/kotlin/views/ViewManagerDefinition;", "modulesName", "exportViewPrototype", "moduleName", "viewKey", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JSDecoratorsBridgingObject implements Destructible {
    private final HybridData mHybridData;

    private final native HybridData initHybrid();

    public final native void registerAsyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, JNIAsyncFunctionBody body);

    public final native void registerClass(String name, JSDecoratorsBridgingObject prototypeDecorator, JSDecoratorsBridgingObject constructorDecorator, boolean takesOwner, Class<?> ownerClass, boolean isSharedRef, ExpectedType[] desiredTypes, JNIFunctionBody body);

    public final native void registerConstant(String name, JNINoArgsFunctionBody getter);

    public final native void registerConstants(NativeMap constants);

    public final native void registerObject(String name, JSDecoratorsBridgingObject jsDecoratorsBridgingObject);

    public final native void registerProperty(String name, boolean getterTakesOwner, ExpectedType[] getterExpectedType, JNIFunctionBody getter, boolean setterTakesOwner, ExpectedType[] setterExpectedType, JNIFunctionBody setter);

    public final native void registerSyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, int cppReturnType, JNIFunctionBody body);

    public JSDecoratorsBridgingObject(JNIDeallocator jniDeallocator) {
        Intrinsics.checkNotNullParameter(jniDeallocator, "jniDeallocator");
        this.mHybridData = initHybrid();
        jniDeallocator.addReference(this);
    }

    public final void registerModuleName(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        registerProperty("__expo_module_name__", false, new ExpectedType[0], new JNIFunctionBody() { // from class: expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject$$ExternalSyntheticLambda0
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return JSDecoratorsBridgingObject.registerModuleName$lambda$0(name, objArr);
            }
        }, false, new ExpectedType[0], null);
    }

    static final Object registerModuleName$lambda$0(String $name, Object[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $name;
    }

    protected final void finalize() throws Throwable {
        this.mHybridData.resetNative();
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* JADX INFO: renamed from: getHybridDataForJNIDeallocator, reason: from getter */
    public HybridData getMHybridData() {
        return this.mHybridData;
    }

    public final void exportConstants(ObjectDefinitionData $this$exportConstants) {
        Intrinsics.checkNotNullParameter($this$exportConstants, "<this>");
        Map<String, Object> mapInvoke = $this$exportConstants.getLegacyConstantsProvider().invoke();
        if ($this$exportConstants.getConstants().isEmpty() && mapInvoke.isEmpty()) {
            return;
        }
        String label$iv$iv$iv = "[ExpoModulesCore] Exporting constants";
        Trace.beginSection(label$iv$iv$iv);
        int i = 0;
        try {
            if (!mapInvoke.isEmpty()) {
                WritableNativeMap convertedConstants = Arguments.makeNativeMap((Map<String, ? extends Object>) mapInvoke);
                registerConstants(convertedConstants);
            }
            Iterator<Map.Entry<String, ConstantComponent>> it = $this$exportConstants.getConstants().entrySet().iterator();
            while (it.hasNext()) {
                ConstantComponent constant = it.next().getValue();
                constant.attachToJSObject(this);
                i = i;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public final void exportFunctions(ObjectDefinitionData $this$exportFunctions, String objectName, AppContext appContext) throws Throwable {
        Intrinsics.checkNotNullParameter($this$exportFunctions, "<this>");
        Intrinsics.checkNotNullParameter(objectName, "objectName");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Iterator functions = $this$exportFunctions.getFunctions();
        if (!functions.hasNext()) {
            return;
        }
        String label$iv$iv$iv = "[ExpoModulesCore] Attaching functions";
        Trace.beginSection(label$iv$iv$iv);
        try {
            Iterator $this$forEach$iv = functions;
            while ($this$forEach$iv.hasNext()) {
                Object element$iv = $this$forEach$iv.next();
                AnyFunction function = (AnyFunction) element$iv;
                try {
                    function.attachToJSObject(appContext, this, objectName);
                } catch (Throwable th) {
                    th = th;
                    Trace.endSection();
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void exportProperties(ObjectDefinitionData $this$exportProperties, AppContext appContext) throws Throwable {
        Intrinsics.checkNotNullParameter($this$exportProperties, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if ($this$exportProperties.getProperties().isEmpty()) {
            return;
        }
        String label$iv$iv$iv = "[ExpoModulesCore] Attaching properties";
        Trace.beginSection(label$iv$iv$iv);
        try {
            Iterator<Map.Entry<String, PropertyComponent>> it = $this$exportProperties.getProperties().entrySet().iterator();
            while (it.hasNext()) {
                PropertyComponent prop = it.next().getValue();
                try {
                    prop.attachToJSObject(appContext, this);
                } catch (Throwable th) {
                    th = th;
                    Trace.endSection();
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void exportClasses(List<ClassDefinitionData> list, AppContext appContext, Runtime runtime) throws Throwable {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        if (list.isEmpty()) {
            return;
        }
        String label$iv$iv$iv = "[ExpoModulesCore] Attaching classes";
        Trace.beginSection(label$iv$iv$iv);
        try {
            List<ClassDefinitionData> $this$forEach$iv = list;
            for (Object element$iv : $this$forEach$iv) {
                ClassDefinitionData classDefinition = (ClassDefinitionData) element$iv;
                try {
                    exportClass(classDefinition, appContext, runtime);
                } catch (Throwable th) {
                    th = th;
                    Trace.endSection();
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void exportClass(ClassDefinitionData $this$exportClass, AppContext appContext, Runtime runtime) {
        Class<?> jClass;
        Intrinsics.checkNotNullParameter($this$exportClass, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        String blockName$iv = "Attaching class " + $this$exportClass.getName();
        String label$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv;
        Trace.beginSection(label$iv$iv$iv);
        try {
            JSDecoratorsBridgingObject prototypeDecorator = new JSDecoratorsBridgingObject(runtime.getDeallocator());
            JSDecoratorsBridgingObject constructorDecorator = new JSDecoratorsBridgingObject(runtime.getDeallocator());
            prototypeDecorator.exportConstants($this$exportClass.getObjectDefinition());
            prototypeDecorator.exportFunctions($this$exportClass.getObjectDefinition(), $this$exportClass.getName(), appContext);
            prototypeDecorator.exportProperties($this$exportClass.getObjectDefinition(), appContext);
            constructorDecorator.exportStaticFunctions($this$exportClass, $this$exportClass.getName(), appContext);
            SyncFunctionComponent constructor = $this$exportClass.getConstructor();
            TypeDescriptor this_$iv = constructor.getOwnerType();
            if (this_$iv == null) {
                jClass = null;
            } else {
                jClass = this_$iv.getTypeInfo().getJClass();
            }
            String name = $this$exportClass.getName();
            boolean takesOwner$expo_modules_core_debug = constructor.getTakesOwner$expo_modules_core_debug();
            boolean zIsSharedRef = $this$exportClass.getIsSharedRef();
            Collection $this$toTypedArray$iv = constructor.getCppRequiredTypes$expo_modules_core_debug();
            registerClass(name, prototypeDecorator, constructorDecorator, takesOwner$expo_modules_core_debug, jClass, zIsSharedRef, (ExpectedType[]) $this$toTypedArray$iv.toArray(new ExpectedType[0]), constructor.getJNIFunctionBody$expo_modules_core_debug($this$exportClass.getName(), appContext));
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public final void exportStaticFunctions(ClassDefinitionData $this$exportStaticFunctions, String objectName, AppContext appContext) throws Throwable {
        Intrinsics.checkNotNullParameter($this$exportStaticFunctions, "<this>");
        Intrinsics.checkNotNullParameter(objectName, "objectName");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Iterator staticFunctions = $this$exportStaticFunctions.getStaticFunctions();
        if (!staticFunctions.hasNext()) {
            return;
        }
        String label$iv$iv$iv = "[ExpoModulesCore] Attaching static functions";
        Trace.beginSection(label$iv$iv$iv);
        try {
            Iterator $this$forEach$iv = staticFunctions;
            while ($this$forEach$iv.hasNext()) {
                Object element$iv = $this$forEach$iv.next();
                AnyFunction staticFunction = (AnyFunction) element$iv;
                try {
                    staticFunction.attachToJSObject(appContext, this, objectName);
                } catch (Throwable th) {
                    th = th;
                    Trace.endSection();
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void exportViewPrototypes(Map<String, ViewManagerDefinition> map, String modulesName, AppContext appContext, Runtime runtime) throws Throwable {
        Intrinsics.checkNotNullParameter(map, "<this>");
        String modulesName2 = modulesName;
        Intrinsics.checkNotNullParameter(modulesName2, "modulesName");
        AppContext appContext2 = appContext;
        Intrinsics.checkNotNullParameter(appContext2, "appContext");
        Runtime runtime2 = runtime;
        Intrinsics.checkNotNullParameter(runtime2, "runtime");
        if (map.isEmpty()) {
            return;
        }
        String label$iv$iv$iv = "[ExpoModulesCore] Attaching view prototypes";
        Trace.beginSection(label$iv$iv$iv);
        try {
            JSDecoratorsBridgingObject viewPrototypesDecorator = new JSDecoratorsBridgingObject(runtime2.getDeallocator());
            for (Map.Entry<String, ViewManagerDefinition> entry : map.entrySet()) {
                String key = entry.getKey();
                ViewManagerDefinition definition = entry.getValue();
                viewPrototypesDecorator.exportViewPrototype(definition, modulesName2, key, appContext2, runtime2);
                modulesName2 = modulesName;
                appContext2 = appContext;
                runtime2 = runtime;
            }
            try {
                registerObject("ViewPrototypes", viewPrototypesDecorator);
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th) {
                th = th;
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void exportViewPrototype(ViewManagerDefinition $this$exportViewPrototype, String moduleName, String viewKey, AppContext appContext, Runtime runtime) throws Throwable {
        ViewManagerDefinition viewManagerDefinition = $this$exportViewPrototype;
        Intrinsics.checkNotNullParameter(viewManagerDefinition, "<this>");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(viewKey, "viewKey");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        List<BaseAsyncFunctionComponent> asyncFunctions = viewManagerDefinition.getAsyncFunctions();
        if (asyncFunctions.isEmpty()) {
            return;
        }
        String blockName$iv = "Attaching view prototype for " + viewManagerDefinition.getName();
        String label$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv;
        Trace.beginSection(label$iv$iv$iv);
        int i = 0;
        try {
            JSDecoratorsBridgingObject prototype = new JSDecoratorsBridgingObject(runtime.getDeallocator());
            List<BaseAsyncFunctionComponent> $this$forEach$iv = asyncFunctions;
            for (Object element$iv : $this$forEach$iv) {
                BaseAsyncFunctionComponent function = (BaseAsyncFunctionComponent) element$iv;
                function.attachToJSObject(appContext, prototype, viewManagerDefinition.getName());
                viewManagerDefinition = $this$exportViewPrototype;
                i = i;
            }
            try {
                registerObject(Intrinsics.areEqual(viewKey, ModuleDefinitionBuilderKt.DEFAULT_MODULE_VIEW) ? moduleName : moduleName + "_" + $this$exportViewPrototype.getName(), prototype);
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th) {
                th = th;
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
