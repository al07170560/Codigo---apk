package expo.modules.kotlin.defaultmodules;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.tracing.Trace;
import com.facebook.react.ReactActivity;
import com.facebook.react.ReactDelegate;
import expo.modules.BuildConfig;
import expo.modules.core.utilities.VRUtilities;
import expo.modules.kotlin.ModuleHolder;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.events.KModuleEventEmitterWrapperKt;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.WorkletRuntimeInstaller;
import expo.modules.kotlin.jni.WorkletsSoLoader;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionBuilderKt;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.PropertyComponentBuilder;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.JSTypeConverter;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeKt;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import expo.modules.kotlin.uuidv5.InvalidNamespaceException;
import expo.modules.kotlin.uuidv5.Uuidv5Kt;
import expo.modules.kotlin.views.CallbacksDefinition;
import expo.modules.kotlin.views.ViewManagerDefinition;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: compiled from: CoreModule.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lexpo/modules/kotlin/defaultmodules/CoreModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CoreModule extends Module {
    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.AppContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.AppContextLost();
    }

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() throws Throwable {
        ReturnType returnType;
        TypeConverterProvider converterProvider$iv$iv;
        Object objM752constructorimpl;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent it$iv;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        CoreModule $this$ModuleDefinition$iv = this;
        String blockName$iv$iv = $this$ModuleDefinition$iv.getClass() + ".ModuleDefinition";
        String label$iv$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv$iv;
        Trace.beginSection(label$iv$iv$iv$iv);
        try {
            ModuleDefinitionBuilder $this$definition_u24lambda_u2412 = new ModuleDefinitionBuilder($this$ModuleDefinition$iv);
            ModuleDefinitionBuilder this_$iv = $this$definition_u24lambda_u2412;
            try {
                try {
                    PropertyComponentBuilder it$iv2 = new PropertyComponentBuilder("expoModulesCoreVersion");
                    try {
                        try {
                            AnyType[] anyTypeArr = new AnyType[0];
                            ReturnTypeProvider $this$get$iv$iv$iv$iv = ReturnTypeProvider.INSTANCE;
                            try {
                                ReturnType cachedType$iv$iv$iv$iv = $this$get$iv$iv$iv$iv.getTypes().get(Map.class);
                                if (cachedType$iv$iv$iv$iv != null) {
                                    returnType = cachedType$iv$iv$iv$iv;
                                } else {
                                    JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Map.class);
                                    if (directConverter == null) {
                                        try {
                                            directConverter = ReturnTypeKt.getIndirectConverter(Map.class, null);
                                        } catch (Throwable th) {
                                            th = th;
                                            Trace.endSection();
                                            throw th;
                                        }
                                    }
                                    ReturnType it$iv$iv$iv$iv = new ReturnType(directConverter);
                                    try {
                                        $this$get$iv$iv$iv$iv.getTypes().put(Map.class, it$iv$iv$iv$iv);
                                        returnType = it$iv$iv$iv$iv;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Trace.endSection();
                                        throw th;
                                    }
                                }
                                it$iv2.setGetter(new SyncFunctionComponent("get", anyTypeArr, returnType, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Property$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        Iterable $this$map$iv = StringsKt.split$default((CharSequence) CollectionsKt.first(StringsKt.split$default((CharSequence) BuildConfig.EXPO_MODULES_CORE_VERSION, new String[]{"-"}, false, 0, 6, (Object) null)), new String[]{"."}, false, 0, 6, (Object) null);
                                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                        for (Object item$iv$iv : $this$map$iv) {
                                            String it2 = (String) item$iv$iv;
                                            destination$iv$iv.add(Integer.valueOf(Integer.parseInt(it2)));
                                        }
                                        ArrayList arrayList = (List) destination$iv$iv;
                                        int major = ((Number) arrayList.get(0)).intValue();
                                        int minor = ((Number) arrayList.get(1)).intValue();
                                        int patch = ((Number) arrayList.get(2)).intValue();
                                        return MapsKt.mapOf(TuplesKt.to("version", BuildConfig.EXPO_MODULES_CORE_VERSION), TuplesKt.to("major", Integer.valueOf(major)), TuplesKt.to("minor", Integer.valueOf(minor)), TuplesKt.to("patch", Integer.valueOf(patch)));
                                    }
                                }));
                                this_$iv.getProperties().put("expoModulesCoreVersion", it$iv2);
                                ModuleDefinitionBuilder this_$iv2 = $this$definition_u24lambda_u2412;
                                PropertyComponentBuilder it$iv3 = new PropertyComponentBuilder("cacheDir");
                                AnyType[] anyTypeArr2 = new AnyType[0];
                                ReturnTypeProvider $this$get$iv$iv$iv$iv2 = ReturnTypeProvider.INSTANCE;
                                ReturnType cachedType$iv$iv$iv$iv2 = $this$get$iv$iv$iv$iv2.getTypes().get(String.class);
                                if (cachedType$iv$iv$iv$iv2 == null) {
                                    JSTypeConverter<?> directConverter2 = ReturnTypeKt.getDirectConverter(String.class);
                                    if (directConverter2 == null) {
                                        directConverter2 = ReturnTypeKt.getIndirectConverter(String.class, null);
                                    }
                                    ReturnType it$iv$iv$iv$iv2 = new ReturnType(directConverter2);
                                    $this$get$iv$iv$iv$iv2.getTypes().put(String.class, it$iv$iv$iv$iv2);
                                    cachedType$iv$iv$iv$iv2 = it$iv$iv$iv$iv2;
                                }
                                it$iv3.setGetter(new SyncFunctionComponent("get", anyTypeArr2, cachedType$iv$iv$iv$iv2, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Property$2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        return Uri.fromFile(this.this$0.getContext().getCacheDir()) + "/";
                                    }
                                }));
                                this_$iv2.getProperties().put("cacheDir", it$iv3);
                                ModuleDefinitionBuilder this_$iv3 = $this$definition_u24lambda_u2412;
                                PropertyComponentBuilder it$iv4 = new PropertyComponentBuilder("documentsDir");
                                AnyType[] anyTypeArr3 = new AnyType[0];
                                ReturnTypeProvider $this$get$iv$iv$iv$iv3 = ReturnTypeProvider.INSTANCE;
                                ReturnType cachedType$iv$iv$iv$iv3 = $this$get$iv$iv$iv$iv3.getTypes().get(String.class);
                                if (cachedType$iv$iv$iv$iv3 == null) {
                                    JSTypeConverter<?> directConverter3 = ReturnTypeKt.getDirectConverter(String.class);
                                    if (directConverter3 == null) {
                                        directConverter3 = ReturnTypeKt.getIndirectConverter(String.class, null);
                                    }
                                    ReturnType it$iv$iv$iv$iv3 = new ReturnType(directConverter3);
                                    $this$get$iv$iv$iv$iv3.getTypes().put(String.class, it$iv$iv$iv$iv3);
                                    cachedType$iv$iv$iv$iv3 = it$iv$iv$iv$iv3;
                                }
                                it$iv4.setGetter(new SyncFunctionComponent("get", anyTypeArr3, cachedType$iv$iv$iv$iv3, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Property$3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        return Uri.fromFile(this.this$0.getContext().getFilesDir()) + "/";
                                    }
                                }));
                                this_$iv3.getProperties().put("documentsDir", it$iv4);
                                ModuleDefinitionBuilder this_$iv4 = $this$definition_u24lambda_u2412;
                                PropertyComponentBuilder it$iv5 = new PropertyComponentBuilder("isRunningOnQuest");
                                AnyType[] anyTypeArr4 = new AnyType[0];
                                ReturnTypeProvider $this$get$iv$iv$iv$iv4 = ReturnTypeProvider.INSTANCE;
                                ReturnType cachedType$iv$iv$iv$iv4 = $this$get$iv$iv$iv$iv4.getTypes().get(Boolean.class);
                                if (cachedType$iv$iv$iv$iv4 == null) {
                                    JSTypeConverter<?> directConverter4 = ReturnTypeKt.getDirectConverter(Boolean.class);
                                    if (directConverter4 == null) {
                                        directConverter4 = ReturnTypeKt.getIndirectConverter(Boolean.class, null);
                                    }
                                    ReturnType it$iv$iv$iv$iv4 = new ReturnType(directConverter4);
                                    $this$get$iv$iv$iv$iv4.getTypes().put(Boolean.class, it$iv$iv$iv$iv4);
                                    cachedType$iv$iv$iv$iv4 = it$iv$iv$iv$iv4;
                                }
                                it$iv5.setGetter(new SyncFunctionComponent("get", anyTypeArr4, cachedType$iv$iv$iv$iv4, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Property$4
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        return Boolean.valueOf(VRUtilities.INSTANCE.isQuest());
                                    }
                                }));
                                this_$iv4.getProperties().put("isRunningOnQuest", it$iv5);
                                ModuleDefinitionBuilder this_$iv5 = $this$definition_u24lambda_u2412;
                                AnyType[] anyTypeArr5 = new AnyType[0];
                                ReturnTypeProvider $this$get$iv$iv$iv = ReturnTypeProvider.INSTANCE;
                                ReturnType cachedType$iv$iv$iv = $this$get$iv$iv$iv.getTypes().get(Object.class);
                                if (cachedType$iv$iv$iv == null) {
                                    JSTypeConverter<?> directConverter5 = ReturnTypeKt.getDirectConverter(Object.class);
                                    if (directConverter5 == null) {
                                        directConverter5 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                                    }
                                    ReturnType it$iv$iv$iv = new ReturnType(directConverter5);
                                    $this$get$iv$iv$iv.getTypes().put(Object.class, it$iv$iv$iv);
                                    cachedType$iv$iv$iv = it$iv$iv$iv;
                                }
                                this_$iv5.getSyncFunctions().put("uuidv4", new SyncFunctionComponent("uuidv4", anyTypeArr5, cachedType$iv$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$FunctionWithoutArgs$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        return UUID.randomUUID().toString();
                                    }
                                }));
                                ModuleDefinitionBuilder this_$iv6 = $this$definition_u24lambda_u2412;
                                TypeConverterProvider converterProvider$iv$iv2 = this_$iv6.getConverters();
                                AnyType[] anyTypeArr6 = new AnyType[2];
                                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
                                Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                                AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
                                if (cachedAnyType$iv$iv$iv != null) {
                                    converterProvider$iv$iv = converterProvider$iv$iv2;
                                } else {
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                        Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final KType invoke() {
                                                return Reflection.typeOf(String.class);
                                            }
                                        };
                                        converterProvider$iv$iv = converterProvider$iv$iv2;
                                        try {
                                            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                                        } catch (Throwable th3) {
                                            th = th3;
                                            Result.Companion companion2 = Result.INSTANCE;
                                            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        converterProvider$iv$iv = converterProvider$iv$iv2;
                                    }
                                    if (Result.m758isFailureimpl(objM752constructorimpl)) {
                                        objM752constructorimpl = null;
                                    }
                                    TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                                    if (typeDescriptor$iv$iv$iv == null) {
                                        typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                    }
                                    cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv$iv2);
                                }
                                anyTypeArr6[0] = cachedAnyType$iv$iv$iv;
                                TypeConverterProvider converterProvider$iv$iv$iv = converterProvider$iv$iv;
                                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                                Pair key$iv$iv$iv$iv2 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                                AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
                                if (cachedAnyType$iv$iv$iv2 == null) {
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                        Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$2
                                            @Override // kotlin.jvm.functions.Function0
                                            public final KType invoke() {
                                                return Reflection.typeOf(String.class);
                                            }
                                        };
                                        try {
                                            objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                                        } catch (Throwable th5) {
                                            th = th5;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                    if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                                        objM752constructorimpl6 = null;
                                    }
                                    TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl6;
                                    if (typeDescriptor$iv$iv$iv2 == null) {
                                        typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                    }
                                    cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv$iv);
                                }
                                anyTypeArr6[1] = cachedAnyType$iv$iv$iv2;
                                ReturnTypeProvider $this$get$iv$iv$iv2 = ReturnTypeProvider.INSTANCE;
                                ReturnType cachedType$iv$iv$iv2 = $this$get$iv$iv$iv2.getTypes().get(String.class);
                                if (cachedType$iv$iv$iv2 == null) {
                                    JSTypeConverter<?> directConverter6 = ReturnTypeKt.getDirectConverter(String.class);
                                    if (directConverter6 == null) {
                                        directConverter6 = ReturnTypeKt.getIndirectConverter(String.class, null);
                                    }
                                    ReturnType it$iv$iv$iv2 = new ReturnType(directConverter6);
                                    $this$get$iv$iv$iv2.getTypes().put(String.class, it$iv$iv$iv2);
                                    cachedType$iv$iv$iv2 = it$iv$iv$iv2;
                                }
                                this_$iv6.getSyncFunctions().put("uuidv5", new SyncFunctionComponent("uuidv5", anyTypeArr6, cachedType$iv$iv$iv2, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] objArr) throws InvalidNamespaceException {
                                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                        Object p0 = objArr[0];
                                        Object p1 = objArr[1];
                                        String namespace = (String) p1;
                                        String name = (String) p0;
                                        try {
                                            UUID namespaceUUID = UUID.fromString(namespace);
                                            Intrinsics.checkNotNull(namespaceUUID);
                                            return Uuidv5Kt.uuidv5(namespaceUUID, name).toString();
                                        } catch (IllegalArgumentException e) {
                                            throw new InvalidNamespaceException(namespace);
                                        }
                                    }
                                }));
                                ModuleDefinitionBuilder this_$iv7 = $this$definition_u24lambda_u2412;
                                TypeConverterProvider converterProvider$iv$iv3 = this_$iv7.getConverters();
                                AnyType[] anyTypeArr7 = new AnyType[2];
                                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                                Pair key$iv$iv$iv$iv3 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                                AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
                                if (cachedAnyType$iv$iv$iv3 == null) {
                                    try {
                                        Result.Companion companion5 = Result.INSTANCE;
                                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                        Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$4
                                            @Override // kotlin.jvm.functions.Function0
                                            public final KType invoke() {
                                                return Reflection.typeOf(String.class);
                                            }
                                        };
                                        try {
                                            objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                                        } catch (Throwable th7) {
                                            th = th7;
                                            Result.Companion companion6 = Result.INSTANCE;
                                            objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                    if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                                        objM752constructorimpl5 = null;
                                    }
                                    TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl5;
                                    if (typeDescriptor$iv$iv$iv3 == null) {
                                        typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                    }
                                    cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv$iv3);
                                }
                                anyTypeArr7[0] = cachedAnyType$iv$iv$iv3;
                                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv4 = AnyTypeCache.INSTANCE;
                                Pair key$iv$iv$iv$iv4 = new Pair(Reflection.getOrCreateKotlinClass(String.class), Boolean.valueOf((boolean) r4));
                                AnyType cachedAnyType$iv$iv$iv4 = $this$cachedAnyType$iv$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv$iv4);
                                if (cachedAnyType$iv$iv$iv4 == null) {
                                    try {
                                        Result.Companion companion7 = Result.INSTANCE;
                                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE);
                                        Function0 kTypeProvider$iv$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$5
                                            @Override // kotlin.jvm.functions.Function0
                                            public final KType invoke() {
                                                return Reflection.nullableTypeOf(String.class);
                                            }
                                        };
                                        try {
                                            objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv$iv4));
                                        } catch (Throwable th9) {
                                            th = th9;
                                            Result.Companion companion8 = Result.INSTANCE;
                                            objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                    }
                                    if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                                        objM752constructorimpl4 = null;
                                    }
                                    TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
                                    if (typeDescriptor$iv$iv$iv4 == null) {
                                        typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
                                    }
                                    cachedAnyType$iv$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv$iv3);
                                }
                                anyTypeArr7[r4] = cachedAnyType$iv$iv$iv4;
                                ReturnTypeProvider $this$get$iv$iv$iv3 = ReturnTypeProvider.INSTANCE;
                                ReturnType cachedType$iv$iv$iv3 = $this$get$iv$iv$iv3.getTypes().get(Map.class);
                                if (cachedType$iv$iv$iv3 == null) {
                                    JSTypeConverter<?> directConverter7 = ReturnTypeKt.getDirectConverter(Map.class);
                                    if (directConverter7 == null) {
                                        directConverter7 = ReturnTypeKt.getIndirectConverter(Map.class, null);
                                    }
                                    ReturnType it$iv$iv$iv3 = new ReturnType(directConverter7);
                                    $this$get$iv$iv$iv3.getTypes().put(Map.class, it$iv$iv$iv3);
                                    cachedType$iv$iv$iv3 = it$iv$iv$iv3;
                                }
                                this_$iv7.getSyncFunctions().put("getViewConfig", new SyncFunctionComponent("getViewConfig", anyTypeArr7, cachedType$iv$iv$iv3, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] objArr) {
                                        Map map;
                                        String[] names;
                                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                        int i = 0;
                                        Object obj = objArr[0];
                                        boolean z = true;
                                        String str = (String) objArr[1];
                                        ModuleHolder<?> moduleHolder = this.this$0.getAppContext().getRegistry().getModuleHolder((String) obj);
                                        if (moduleHolder == null) {
                                            return null;
                                        }
                                        ViewManagerDefinition viewManagerDefinition = moduleHolder.getDefinition().getViewManagerDefinitions().get(str == null ? ModuleDefinitionBuilderKt.DEFAULT_MODULE_VIEW : str);
                                        if (viewManagerDefinition == null) {
                                            return null;
                                        }
                                        Set<String> setKeySet = viewManagerDefinition.getProps$expo_modules_core_debug().keySet();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setKeySet, 10)), 16));
                                        for (Object obj2 : setKeySet) {
                                            int i2 = i;
                                            boolean z2 = z;
                                            linkedHashMap.put(obj2, Boolean.valueOf(z2));
                                            i = i2;
                                            z = z2;
                                        }
                                        int i3 = i;
                                        boolean z3 = z;
                                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                                        CallbacksDefinition callbacksDefinition = viewManagerDefinition.getCallbacksDefinition();
                                        if (callbacksDefinition == null || (names = callbacksDefinition.getNames()) == null) {
                                            map = null;
                                        } else {
                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(names.length), 16));
                                            int length = names.length;
                                            int i4 = i3;
                                            while (i4 < length) {
                                                String str2 = names[i4];
                                                Object obj3 = obj;
                                                Pair pair = TuplesKt.to(KModuleEventEmitterWrapperKt.normalizeEventName(str2), MapsKt.mapOf(TuplesKt.to("registrationName", str2)));
                                                linkedHashMap3.put(pair.getFirst(), pair.getSecond());
                                                i4++;
                                                obj = obj3;
                                                names = names;
                                            }
                                            map = linkedHashMap3;
                                        }
                                        Pair[] pairArr = new Pair[2];
                                        pairArr[i3] = TuplesKt.to("validAttributes", linkedHashMap2);
                                        pairArr[z3 ? 1 : 0] = TuplesKt.to("directEventTypes", map);
                                        return MapsKt.mapOf(pairArr);
                                    }
                                }));
                                ModuleDefinitionBuilder this_$iv8 = $this$definition_u24lambda_u2412;
                                if (Intrinsics.areEqual(String.class, Promise.class)) {
                                    it$iv = new AsyncFunctionWithPromiseComponent("reloadAppAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$AsyncFunction$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(Object[] objArr, Promise promise) throws Exceptions.MissingActivity {
                                            ReactDelegate reactDelegate;
                                            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                                            Intrinsics.checkNotNullParameter(promise, "promise");
                                            Activity throwingActivity = this.this$0.getAppContext().getThrowingActivity();
                                            ReactActivity reactActivity = throwingActivity instanceof ReactActivity ? (ReactActivity) throwingActivity : null;
                                            if (reactActivity == null || (reactDelegate = reactActivity.getReactDelegate()) == null) {
                                                return;
                                            }
                                            reactDelegate.reload();
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws Exceptions.MissingActivity {
                                            invoke2(objArr, promise);
                                            return Unit.INSTANCE;
                                        }
                                    });
                                } else {
                                    TypeConverterProvider converterProvider$iv$iv4 = this_$iv8.getConverters();
                                    AnyType[] desiredArgsTypes$iv$iv = new AnyType[1];
                                    AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv5 = AnyTypeCache.INSTANCE;
                                    Pair key$iv$iv$iv$iv5 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                                    AnyType cachedAnyType$iv$iv$iv5 = $this$cachedAnyType$iv$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv$iv5);
                                    if (cachedAnyType$iv$iv$iv5 == null) {
                                        try {
                                            Result.Companion companion9 = Result.INSTANCE;
                                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                            Function0 kTypeProvider$iv$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$AsyncFunction$2
                                                @Override // kotlin.jvm.functions.Function0
                                                public final KType invoke() {
                                                    return Reflection.typeOf(String.class);
                                                }
                                            };
                                            try {
                                                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv$iv5));
                                            } catch (Throwable th11) {
                                                th = th11;
                                                Result.Companion companion10 = Result.INSTANCE;
                                                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                        }
                                        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                                            objM752constructorimpl2 = null;
                                        }
                                        TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl2;
                                        if (typeDescriptor$iv$iv$iv5 == null) {
                                            typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                        }
                                        cachedAnyType$iv$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv$iv4);
                                    }
                                    desiredArgsTypes$iv$iv[0] = cachedAnyType$iv$iv$iv5;
                                    Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$AsyncFunction$3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Unit invoke(Object[] objArr) throws Exceptions.MissingActivity {
                                            ReactDelegate reactDelegate;
                                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                            Object p0 = objArr[0];
                                            Activity throwingActivity = this.this$0.getAppContext().getThrowingActivity();
                                            ReactActivity reactActivity = throwingActivity instanceof ReactActivity ? (ReactActivity) throwingActivity : null;
                                            if (reactActivity != null && (reactDelegate = reactActivity.getReactDelegate()) != null) {
                                                reactDelegate.reload();
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                                        stringAsyncFunctionComponent = new IntAsyncFunctionComponent("reloadAppAsync", desiredArgsTypes$iv$iv, function1);
                                    } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                                        stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("reloadAppAsync", desiredArgsTypes$iv$iv, function1);
                                    } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                                        stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("reloadAppAsync", desiredArgsTypes$iv$iv, function1);
                                    } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                        stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("reloadAppAsync", desiredArgsTypes$iv$iv, function1);
                                    } else {
                                        stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("reloadAppAsync", desiredArgsTypes$iv$iv, function1) : new UntypedAsyncFunctionComponent("reloadAppAsync", desiredArgsTypes$iv$iv, function1);
                                    }
                                    it$iv = stringAsyncFunctionComponent;
                                }
                                this_$iv8.getAsyncFunctions().put("reloadAppAsync", it$iv);
                                ModuleDefinitionBuilder this_$iv9 = $this$definition_u24lambda_u2412;
                                TypeConverterProvider converterProvider$iv$iv5 = this_$iv9.getConverters();
                                AnyType[] anyTypeArr8 = new AnyType[1];
                                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv6 = AnyTypeCache.INSTANCE;
                                Pair key$iv$iv$iv$iv6 = new Pair(Reflection.getOrCreateKotlinClass(JavaScriptObject.class), false);
                                AnyType cachedAnyType$iv$iv$iv6 = $this$cachedAnyType$iv$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv$iv6);
                                if (cachedAnyType$iv$iv$iv6 == null) {
                                    try {
                                        Result.Companion companion11 = Result.INSTANCE;
                                        try {
                                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(JavaScriptObject.class, false, null));
                                            Function0 kTypeProvider$iv$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$7
                                                @Override // kotlin.jvm.functions.Function0
                                                public final KType invoke() {
                                                    return Reflection.typeOf(JavaScriptObject.class);
                                                }
                                            };
                                            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv$iv6));
                                        } catch (Throwable th13) {
                                            th = th13;
                                            Result.Companion companion12 = Result.INSTANCE;
                                            objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                    }
                                    Object obj = objM752constructorimpl3;
                                    if (Result.m758isFailureimpl(obj)) {
                                        obj = null;
                                    }
                                    TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) obj;
                                    if (typeDescriptor$iv$iv$iv6 == null) {
                                        typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(JavaScriptObject.class));
                                    }
                                    cachedAnyType$iv$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv$iv5);
                                }
                                anyTypeArr8[0] = cachedAnyType$iv$iv$iv6;
                                ReturnTypeProvider $this$get$iv$iv$iv4 = ReturnTypeProvider.INSTANCE;
                                ReturnType cachedType$iv$iv$iv4 = $this$get$iv$iv$iv4.getTypes().get(Unit.class);
                                if (cachedType$iv$iv$iv4 == null) {
                                    JSTypeConverter<?> directConverter8 = ReturnTypeKt.getDirectConverter(Unit.class);
                                    if (directConverter8 == null) {
                                        directConverter8 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                                    }
                                    ReturnType it$iv$iv$iv4 = new ReturnType(directConverter8);
                                    $this$get$iv$iv$iv4.getTypes().put(Unit.class, it$iv$iv$iv4);
                                    cachedType$iv$iv$iv4 = it$iv$iv$iv4;
                                }
                                this_$iv9.getSyncFunctions().put("installOnUIRuntime", new SyncFunctionComponent("installOnUIRuntime", anyTypeArr8, cachedType$iv$iv$iv4, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.defaultmodules.CoreModule$definition$lambda$12$$inlined$Function$8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object[] objArr) throws InterruptedException {
                                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                        Object p0 = objArr[0];
                                        JavaScriptObject uiRuntimeHolder = (JavaScriptObject) p0;
                                        if (!WorkletsSoLoader.INSTANCE.isAvailable()) {
                                            throw new IllegalStateException("Couldn't install Expo Modules on the worklets UI runtime because the worklets integration isn't available. Make sure `react-native-worklets` is installed and rebuild the app.");
                                        }
                                        long runtimePointer = WorkletRuntimeInstaller.INSTANCE.resolveUIRuntimePointer(uiRuntimeHolder);
                                        if (runtimePointer != 0) {
                                            BuildersKt__BuildersKt.runBlocking$default(null, new CoreModule$definition$1$9$1(this.this$0, runtimePointer, null), 1, null);
                                            return Unit.INSTANCE;
                                        }
                                        throw new IllegalStateException("Couldn't resolve the worklets UI runtime from the provided holder. Make sure `react-native-worklets` is installed and rebuild the app.");
                                    }
                                }));
                                ModuleDefinitionData moduleDefinitionDataBuildModule = $this$definition_u24lambda_u2412.buildModule();
                                Trace.endSection();
                                return moduleDefinitionDataBuildModule;
                            } catch (Throwable th15) {
                                th = th15;
                            }
                        } catch (Throwable th16) {
                            th = th16;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                    }
                } catch (Throwable th18) {
                    th = th18;
                }
            } catch (Throwable th19) {
                th = th19;
            }
        } catch (Throwable th20) {
            th = th20;
        }
    }
}
