package expo.modules.kotlin.defaultmodules;

import androidx.tracing.Trace;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.PromiseKt;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.ConstantComponentBuilder;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NativeModulesProxyModule.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lexpo/modules/kotlin/defaultmodules/NativeModulesProxyModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeModulesProxyModule extends Module {
    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() throws Throwable {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        NativeModulesProxyModule $this$ModuleDefinition$iv = this;
        int $i$f$ModuleDefinition = 0;
        String blockName$iv$iv = $this$ModuleDefinition$iv.getClass() + ".ModuleDefinition";
        String label$iv$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv$iv;
        Trace.beginSection(label$iv$iv$iv$iv);
        try {
            ModuleDefinitionBuilder $this$definition_u24lambda_u243 = new ModuleDefinitionBuilder($this$ModuleDefinition$iv);
            $this$definition_u24lambda_u243.Name(NativeModulesProxyModuleKt.NativeModulesProxyModuleName);
            Iterable $this$forEach$iv = NativeModulesProxyModuleKt.legacyConstantKeys;
            for (Object element$iv : $this$forEach$iv) {
                try {
                    final String key = (String) element$iv;
                    ModuleDefinitionBuilder this_$iv = $this$definition_u24lambda_u243;
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    Module $this$ModuleDefinition$iv2 = $this$ModuleDefinition$iv;
                    try {
                        ConstantComponentBuilder it$iv = new ConstantComponentBuilder(key);
                        int $i$f$ModuleDefinition2 = $i$f$ModuleDefinition;
                        try {
                            String blockName$iv$iv2 = blockName$iv$iv;
                            try {
                                it$iv.setGetter(new Function0<Object>() { // from class: expo.modules.kotlin.defaultmodules.NativeModulesProxyModule$definition$lambda$3$lambda$1$$inlined$Constant$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        NativeModulesProxy nativeModulesProxy;
                                        Map<String, Object> constants;
                                        WeakReference<NativeModulesProxy> legacyModulesProxyHolder$expo_modules_core_debug = this.this$0.getAppContext().getLegacyModulesProxyHolder$expo_modules_core_debug();
                                        if (legacyModulesProxyHolder$expo_modules_core_debug == null || (nativeModulesProxy = legacyModulesProxyHolder$expo_modules_core_debug.get()) == null || (constants = nativeModulesProxy.getConstants()) == null) {
                                            return null;
                                        }
                                        return constants.get(key);
                                    }
                                });
                                this_$iv.getConstants().put(key, it$iv);
                                $this$forEach$iv = $this$forEach$iv2;
                                $this$ModuleDefinition$iv = $this$ModuleDefinition$iv2;
                                $i$f$ModuleDefinition = $i$f$ModuleDefinition2;
                                blockName$iv$iv = blockName$iv$iv2;
                            } catch (Throwable th) {
                                th = th;
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            try {
                ModuleDefinitionBuilder this_$iv2 = $this$definition_u24lambda_u243;
                TypeConverterProvider converterProvider$iv$iv = this_$iv2.getConverters();
                AnyType[] anyTypeArr = new AnyType[3];
                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
                try {
                    Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                    AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
                    if (cachedAnyType$iv$iv$iv == null) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                            Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.NativeModulesProxyModule$definition$lambda$3$$inlined$AsyncFunctionWithPromise$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            };
                            try {
                                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                            } catch (Throwable th5) {
                                th = th5;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                            objM752constructorimpl3 = null;
                        }
                        TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl3;
                        if (typeDescriptor$iv$iv$iv == null) {
                            typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv$iv);
                    }
                    anyTypeArr[0] = cachedAnyType$iv$iv$iv;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                    try {
                        Pair key$iv$iv$iv$iv2 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                        AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
                        if (cachedAnyType$iv$iv$iv2 == null) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.NativeModulesProxyModule$definition$lambda$3$$inlined$AsyncFunctionWithPromise$2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final KType invoke() {
                                        return Reflection.typeOf(String.class);
                                    }
                                };
                                try {
                                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                                } catch (Throwable th7) {
                                    th = th7;
                                    Result.Companion companion4 = Result.INSTANCE;
                                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                                objM752constructorimpl2 = null;
                            }
                            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
                            if (typeDescriptor$iv$iv$iv2 == null) {
                                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                            }
                            cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv);
                        }
                        anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
                        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                        Pair key$iv$iv$iv$iv3 = new Pair(Reflection.getOrCreateKotlinClass(ReadableArray.class), false);
                        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
                        if (cachedAnyType$iv$iv$iv3 == null) {
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                try {
                                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableArray.class, false, null));
                                    Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.NativeModulesProxyModule$definition$lambda$3$$inlined$AsyncFunctionWithPromise$3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final KType invoke() {
                                            return Reflection.typeOf(ReadableArray.class);
                                        }
                                    };
                                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                                } catch (Throwable th9) {
                                    th = th9;
                                    Result.Companion companion6 = Result.INSTANCE;
                                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
                            if (typeDescriptor$iv$iv$iv3 == null) {
                                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ReadableArray.class));
                            }
                            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv$iv);
                        }
                        anyTypeArr[2] = cachedAnyType$iv$iv$iv3;
                        AsyncFunctionWithPromiseComponent it$iv2 = new AsyncFunctionWithPromiseComponent("callMethod", anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.defaultmodules.NativeModulesProxyModule$definition$lambda$3$$inlined$AsyncFunctionWithPromise$4
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Object[] objArr, Promise promise) throws UnexpectedException {
                                NativeModulesProxy legacyModulesProxyHolder;
                                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                Intrinsics.checkNotNullParameter(promise, "promise");
                                Object p0 = objArr[0];
                                Object p1 = objArr[1];
                                Object p2 = objArr[2];
                                ReadableArray arguments = (ReadableArray) p2;
                                String methodName = (String) p1;
                                String moduleName = (String) p0;
                                com.facebook.react.bridge.Promise bridgePromise = PromiseKt.toBridgePromise(promise);
                                WeakReference<NativeModulesProxy> legacyModulesProxyHolder$expo_modules_core_debug = this.this$0.getAppContext().getLegacyModulesProxyHolder$expo_modules_core_debug();
                                if (legacyModulesProxyHolder$expo_modules_core_debug == null || (legacyModulesProxyHolder = legacyModulesProxyHolder$expo_modules_core_debug.get()) == null) {
                                    throw new UnexpectedException("The legacy modules proxy holder has been lost");
                                }
                                legacyModulesProxyHolder.callMethod(moduleName, methodName, arguments, bridgePromise);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws UnexpectedException {
                                invoke2(objArr, promise);
                                return Unit.INSTANCE;
                            }
                        });
                        this_$iv2.getAsyncFunctions().put("callMethod", it$iv2);
                        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = it$iv2;
                        ModuleDefinitionData moduleDefinitionDataBuildModule = $this$definition_u24lambda_u243.buildModule();
                        Trace.endSection();
                        return moduleDefinitionDataBuildModule;
                    } catch (Throwable th11) {
                        th = th11;
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                }
            } catch (Throwable th13) {
                th = th13;
            }
        } catch (Throwable th14) {
            th = th14;
        }
    }
}
