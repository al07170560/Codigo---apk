package expo.modules.kotlin.objects;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableNativeMap;
import expo.modules.kotlin.functions.AnyFunction;
import expo.modules.kotlin.jni.JavaScriptModuleObject_;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObjectDefinitionBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\b2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"Object", "Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "Lexpo/modules/kotlin/modules/ModuleDefinitionBuilder;", "block", "Lkotlin/Function1;", "Lexpo/modules/kotlin/objects/ObjectDefinitionBuilder;", "", "Lkotlin/ExtensionFunctionType;", "Lexpo/modules/kotlin/modules/Module;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ObjectDefinitionBuilderKt {
    public static final JavaScriptModuleObject_ Object(ModuleDefinitionBuilder $this$Object, Function1<? super ObjectDefinitionBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter($this$Object, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Module $this$Object$iv = $this$Object.getModule();
        Intrinsics.checkNotNull($this$Object$iv);
        ObjectDefinitionBuilder objectDefinitionBuilder = new ObjectDefinitionBuilder(null, 1, null);
        block.invoke(objectDefinitionBuilder);
        ObjectDefinitionData objectData$iv = objectDefinitionBuilder.buildObject();
        WritableNativeMap convertedConstants$iv = Arguments.makeNativeMap((Map<String, ? extends Object>) objectData$iv.getLegacyConstantsProvider().invoke());
        JSDecoratorsBridgingObject decorator$iv = new JSDecoratorsBridgingObject($this$Object$iv.getRuntime().getDeallocator());
        decorator$iv.registerConstants(convertedConstants$iv);
        Iterator $this$forEach$iv$iv = objectData$iv.getFunctions();
        while ($this$forEach$iv$iv.hasNext()) {
            Object element$iv$iv = $this$forEach$iv$iv.next();
            AnyFunction function$iv = (AnyFunction) element$iv$iv;
            function$iv.attachToJSObject($this$Object$iv.getAppContext(), decorator$iv, "[Anonymous Object]");
        }
        Iterator<Map.Entry<String, PropertyComponent>> it = objectData$iv.getProperties().entrySet().iterator();
        while (it.hasNext()) {
            PropertyComponent prop$iv = it.next().getValue();
            prop$iv.attachToJSObject($this$Object$iv.getAppContext(), decorator$iv);
        }
        Iterator<Map.Entry<String, ConstantComponent>> it2 = objectData$iv.getConstants().entrySet().iterator();
        while (it2.hasNext()) {
            ConstantComponent prop$iv2 = it2.next().getValue();
            prop$iv2.attachToJSObject(decorator$iv);
        }
        JavaScriptModuleObject_ $this$Object_u24lambda_u243$iv = new JavaScriptModuleObject_($this$Object$iv.getRuntime().getDeallocator(), "[Anonymous Object]");
        $this$Object_u24lambda_u243$iv.decorate(decorator$iv);
        return $this$Object_u24lambda_u243$iv;
    }

    public static final JavaScriptModuleObject_ Object(Module $this$Object, Function1<? super ObjectDefinitionBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter($this$Object, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ObjectDefinitionBuilder objectDefinitionBuilder = new ObjectDefinitionBuilder(null, 1, null);
        block.invoke(objectDefinitionBuilder);
        ObjectDefinitionData objectData = objectDefinitionBuilder.buildObject();
        WritableNativeMap convertedConstants = Arguments.makeNativeMap((Map<String, ? extends Object>) objectData.getLegacyConstantsProvider().invoke());
        JSDecoratorsBridgingObject decorator = new JSDecoratorsBridgingObject($this$Object.getRuntime().getDeallocator());
        decorator.registerConstants(convertedConstants);
        Iterator $this$forEach$iv = objectData.getFunctions();
        while ($this$forEach$iv.hasNext()) {
            Object element$iv = $this$forEach$iv.next();
            AnyFunction function = (AnyFunction) element$iv;
            function.attachToJSObject($this$Object.getAppContext(), decorator, "[Anonymous Object]");
        }
        Iterator<Map.Entry<String, PropertyComponent>> it = objectData.getProperties().entrySet().iterator();
        while (it.hasNext()) {
            PropertyComponent prop = it.next().getValue();
            prop.attachToJSObject($this$Object.getAppContext(), decorator);
        }
        Iterator<Map.Entry<String, ConstantComponent>> it2 = objectData.getConstants().entrySet().iterator();
        while (it2.hasNext()) {
            ConstantComponent prop2 = it2.next().getValue();
            prop2.attachToJSObject(decorator);
        }
        JavaScriptModuleObject_ $this$Object_u24lambda_u243 = new JavaScriptModuleObject_($this$Object.getRuntime().getDeallocator(), "[Anonymous Object]");
        $this$Object_u24lambda_u243.decorate(decorator);
        return $this$Object_u24lambda_u243;
    }
}
