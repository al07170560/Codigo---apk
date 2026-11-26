package expo.modules.constants;

import androidx.tracing.Trace;
import expo.modules.interfaces.constants.ConstantsInterface;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.ConstantComponentBuilder;
import expo.modules.kotlin.services.Service;
import expo.modules.kotlin.services.ServicesRegistry;
import expo.modules.kotlin.types.AnyType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstantsModule.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lexpo/modules/constants/ConstantsModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-constants_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConstantsModule extends Module {
    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() throws Throwable {
        Map<String, Object> constants;
        ConstantsModule $this$ModuleDefinition$iv = this;
        int $i$f$ModuleDefinition = 0;
        String blockName$iv$iv = $this$ModuleDefinition$iv.getClass() + ".ModuleDefinition";
        String label$iv$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv$iv;
        Trace.beginSection(label$iv$iv$iv$iv);
        try {
            ModuleDefinitionBuilder $this$definition_u24lambda_u243 = new ModuleDefinitionBuilder($this$ModuleDefinition$iv);
            $this$definition_u24lambda_u243.Name("ExponentConstants");
            AppContext this_$iv = getAppContext();
            ServicesRegistry this_$iv$iv = this_$iv.getServices();
            try {
                Service service = this_$iv$iv.getRegistry().get(ConstantsInterface.class);
                if (!(service instanceof ConstantsInterface)) {
                    service = null;
                }
                ConstantsInterface constantsInterface = (ConstantsInterface) service;
                if (constantsInterface != null && (constants = constantsInterface.getConstants()) != null) {
                    int $i$f$forEach = 0;
                    for (final Map.Entry<String, Object> entry : constants.entrySet()) {
                        ModuleDefinitionBuilder this_$iv2 = $this$definition_u24lambda_u243;
                        String name$iv = entry.getKey();
                        Map<String, Object> map = constants;
                        int $i$f$forEach2 = $i$f$forEach;
                        ConstantComponentBuilder it$iv = new ConstantComponentBuilder(name$iv);
                        int $i$f$ModuleDefinition2 = $i$f$ModuleDefinition;
                        try {
                            String blockName$iv$iv2 = blockName$iv$iv;
                            try {
                                it$iv.setGetter(new Function0<Object>() { // from class: expo.modules.constants.ConstantsModule$definition$lambda$3$lambda$1$$inlined$Constant$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return entry.getValue();
                                    }
                                });
                                this_$iv2.getConstants().put(name$iv, it$iv);
                                constants = map;
                                $i$f$forEach = $i$f$forEach2;
                                $i$f$ModuleDefinition = $i$f$ModuleDefinition2;
                                blockName$iv$iv = blockName$iv$iv2;
                            } catch (Throwable th) {
                                th = th;
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
                ModuleDefinitionBuilder this_$iv3 = $this$definition_u24lambda_u243;
                AnyType[] desiredArgsTypes$iv$iv = new AnyType[0];
                this_$iv3.getAsyncFunctions().put("getWebViewUserAgentAsync", new UntypedAsyncFunctionComponent("getWebViewUserAgentAsync", desiredArgsTypes$iv$iv, new Function1<Object[], String>() { // from class: expo.modules.constants.ConstantsModule$definition$lambda$3$$inlined$AsyncFunction$1
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(Object[] it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return System.getProperty("http.agent");
                    }
                }));
                ModuleDefinitionData moduleDefinitionDataBuildModule = $this$definition_u24lambda_u243.buildModule();
                Trace.endSection();
                return moduleDefinitionDataBuildModule;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
