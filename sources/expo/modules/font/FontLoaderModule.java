package expo.modules.font;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import androidx.tracing.Trace;
import com.facebook.react.common.assets.ReactFontManager;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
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
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FontLoaderModule.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lexpo/modules/font/FontLoaderModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "familyTypeface", "Landroid/graphics/Typeface;", "fontFamilyName", "", "faces", "", "Lexpo/modules/font/FontFaceRecord;", "loadSingleFaceTypeface", "localUri", "buildMultiFaceTypeface", "queryCustomNativeFonts", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FontLoaderModule extends Module {
    private final Context getContext() throws Exceptions.ReactContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.ReactContextLost();
    }

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() throws Throwable {
        ReturnType returnType;
        UntypedAsyncFunctionComponent it$iv;
        Object obj;
        Object objM752constructorimpl;
        UntypedAsyncFunctionComponent it$iv2;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        FontLoaderModule $this$ModuleDefinition$iv = this;
        String blockName$iv$iv = $this$ModuleDefinition$iv.getClass() + ".ModuleDefinition";
        String label$iv$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv$iv;
        Trace.beginSection(label$iv$iv$iv$iv);
        try {
            ModuleDefinitionBuilder $this$definition_u24lambda_u245 = new ModuleDefinitionBuilder($this$ModuleDefinition$iv);
            final Ref.ObjectRef loadedFonts = new Ref.ObjectRef();
            $this$definition_u24lambda_u245.Name("ExpoFontLoader");
            ModuleDefinitionBuilder this_$iv = $this$definition_u24lambda_u245;
            try {
                AnyType[] anyTypeArr = new AnyType[0];
                ReturnTypeProvider $this$get$iv$iv$iv = ReturnTypeProvider.INSTANCE;
                try {
                    ReturnType cachedType$iv$iv$iv = $this$get$iv$iv$iv.getTypes().get(Object.class);
                    if (cachedType$iv$iv$iv != null) {
                        returnType = cachedType$iv$iv$iv;
                    } else {
                        JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Object.class);
                        if (directConverter == null) {
                            try {
                                directConverter = ReturnTypeKt.getIndirectConverter(Object.class, null);
                            } catch (Throwable th) {
                                th = th;
                                Trace.endSection();
                                throw th;
                            }
                        }
                        ReturnType it$iv$iv$iv = new ReturnType(directConverter);
                        try {
                            $this$get$iv$iv$iv.getTypes().put(Object.class, it$iv$iv$iv);
                            returnType = it$iv$iv$iv;
                        } catch (Throwable th2) {
                            th = th2;
                            Trace.endSection();
                            throw th;
                        }
                    }
                    SyncFunctionComponent it$iv3 = new SyncFunctionComponent("getLoadedFonts", anyTypeArr, returnType, new Function1<Object[], Object>() { // from class: expo.modules.font.FontLoaderModule$definition$lambda$5$$inlined$FunctionWithoutArgs$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return FontLoaderModule.definition$lambda$5$getLoadedFonts(loadedFonts, this);
                        }
                    });
                    this_$iv.getSyncFunctions().put("getLoadedFonts", it$iv3);
                    ModuleDefinitionBuilder this_$iv2 = $this$definition_u24lambda_u245;
                    TypeConverterProvider converterProvider$iv$iv = this_$iv2.getConverters();
                    AnyType[] desiredArgsTypes$iv$iv = new AnyType[2];
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
                    Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                    AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
                    if (cachedAnyType$iv$iv$iv == null) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                            Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.font.FontLoaderModule$definition$lambda$5$$inlined$AsyncFunction$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            };
                            try {
                                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                            } catch (Throwable th3) {
                                th = th3;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                            objM752constructorimpl4 = null;
                        }
                        TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl4;
                        if (typeDescriptor$iv$iv$iv == null) {
                            typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv$iv);
                    }
                    desiredArgsTypes$iv$iv[0] = cachedAnyType$iv$iv$iv;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                    Pair key$iv$iv$iv$iv2 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                    AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
                    if (cachedAnyType$iv$iv$iv2 == null) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                            Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.font.FontLoaderModule$definition$lambda$5$$inlined$AsyncFunction$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            };
                            try {
                                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                            } catch (Throwable th5) {
                                th = th5;
                                Result.Companion companion4 = Result.INSTANCE;
                                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                            objM752constructorimpl3 = null;
                        }
                        TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl3;
                        if (typeDescriptor$iv$iv$iv2 == null) {
                            typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv);
                    }
                    desiredArgsTypes$iv$iv[1] = cachedAnyType$iv$iv$iv2;
                    Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.font.FontLoaderModule$definition$lambda$5$$inlined$AsyncFunction$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Unit invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object p0 = objArr[0];
                            Object p1 = objArr[1];
                            String localUri = (String) p1;
                            String fontFamilyName = (String) p0;
                            FontLoaderModule.definition$lambda$5$registerTypeface(loadedFonts, this.this$0, fontFamilyName, this.this$0.loadSingleFaceTypeface(fontFamilyName, localUri));
                            return Unit.INSTANCE;
                        }
                    };
                    try {
                        if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                            it$iv = new IntAsyncFunctionComponent("loadAsync", desiredArgsTypes$iv$iv, function1);
                        } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                            it$iv = new BoolAsyncFunctionComponent("loadAsync", desiredArgsTypes$iv$iv, function1);
                        } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            it$iv = new DoubleAsyncFunctionComponent("loadAsync", desiredArgsTypes$iv$iv, function1);
                        } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            it$iv = new FloatAsyncFunctionComponent("loadAsync", desiredArgsTypes$iv$iv, function1);
                        } else {
                            it$iv = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("loadAsync", desiredArgsTypes$iv$iv, function1) : new UntypedAsyncFunctionComponent("loadAsync", desiredArgsTypes$iv$iv, function1);
                        }
                        this_$iv2.getAsyncFunctions().put("loadAsync", it$iv);
                        ModuleDefinitionBuilder this_$iv3 = $this$definition_u24lambda_u245;
                        TypeConverterProvider converterProvider$iv$iv2 = this_$iv3.getConverters();
                        AnyType[] desiredArgsTypes$iv$iv2 = new AnyType[2];
                        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                        Pair key$iv$iv$iv$iv3 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                        AnyType cachedAnyType$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
                        if (cachedAnyType$iv$iv$iv3 == null) {
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.font.FontLoaderModule$definition$lambda$5$$inlined$AsyncFunction$4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final KType invoke() {
                                        return Reflection.typeOf(String.class);
                                    }
                                };
                                try {
                                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                                } catch (Throwable th7) {
                                    th = th7;
                                    Result.Companion companion6 = Result.INSTANCE;
                                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                                objM752constructorimpl2 = null;
                            }
                            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl2;
                            if (typeDescriptor$iv$iv$iv3 == null) {
                                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                            }
                            cachedAnyType$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv$iv2);
                        }
                        desiredArgsTypes$iv$iv2[0] = cachedAnyType$iv$iv$iv3;
                        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv4 = AnyTypeCache.INSTANCE;
                        Pair key$iv$iv$iv$iv4 = new Pair(Reflection.getOrCreateKotlinClass(List.class), false);
                        AnyType cachedAnyType$iv$iv$iv4 = $this$cachedAnyType$iv$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv$iv4);
                        if (cachedAnyType$iv$iv$iv4 == null) {
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                try {
                                    PTypeDescriptor[] pTypeDescriptorArr = new PTypeDescriptor[1];
                                    try {
                                        pTypeDescriptorArr[0] = PTypeDescriptorRegistry.getOrCreateConcrete(FontFaceRecord.class, false, FontFaceRecord.__Pika.__pika$IntrospectionData);
                                        List listAsList = Arrays.asList(pTypeDescriptorArr);
                                        obj = null;
                                        try {
                                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(List.class, false, listAsList, null));
                                            Function0 kTypeProvider$iv$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.font.FontLoaderModule$definition$lambda$5$$inlined$AsyncFunction$5
                                                @Override // kotlin.jvm.functions.Function0
                                                public final KType invoke() {
                                                    return Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(FontFaceRecord.class)));
                                                }
                                            };
                                            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv$iv4));
                                        } catch (Throwable th9) {
                                            th = th9;
                                            Result.Companion companion8 = Result.INSTANCE;
                                            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        obj = null;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    obj = null;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                obj = null;
                            }
                            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                                objM752constructorimpl = obj;
                            }
                            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl;
                            if (typeDescriptor$iv$iv$iv4 == null) {
                                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(FontFaceRecord.class))));
                            }
                            cachedAnyType$iv$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv$iv2);
                        }
                        desiredArgsTypes$iv$iv2[1] = cachedAnyType$iv$iv$iv4;
                        Function1<Object[], Unit> function2 = new Function1<Object[], Unit>() { // from class: expo.modules.font.FontLoaderModule$definition$lambda$5$$inlined$AsyncFunction$6
                            @Override // kotlin.jvm.functions.Function1
                            public final Unit invoke(Object[] objArr) throws CodedException {
                                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                Object p0 = objArr[0];
                                Object p1 = objArr[1];
                                List<FontFaceRecord> list = (List) p1;
                                String fontFamilyName = (String) p0;
                                if (list.isEmpty()) {
                                    throw new CodedException("Could not load font family '" + fontFamilyName + "' because 'faces' is empty. Pass at least one face with a 'localUri' pointing to a font file.", null, 2, null);
                                }
                                FontFamilyFaces.INSTANCE.assertWeightsInRange(fontFamilyName, list);
                                FontLoaderModule.definition$lambda$5$registerTypeface(loadedFonts, this.this$0, fontFamilyName, this.this$0.familyTypeface(fontFamilyName, list));
                                return Unit.INSTANCE;
                            }
                        };
                        if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                            it$iv2 = new IntAsyncFunctionComponent("loadFontFamilyAsync", desiredArgsTypes$iv$iv2, function2);
                        } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                            it$iv2 = new BoolAsyncFunctionComponent("loadFontFamilyAsync", desiredArgsTypes$iv$iv2, function2);
                        } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            it$iv2 = new DoubleAsyncFunctionComponent("loadFontFamilyAsync", desiredArgsTypes$iv$iv2, function2);
                        } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            it$iv2 = new FloatAsyncFunctionComponent("loadFontFamilyAsync", desiredArgsTypes$iv$iv2, function2);
                        } else {
                            it$iv2 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("loadFontFamilyAsync", desiredArgsTypes$iv$iv2, function2) : new UntypedAsyncFunctionComponent("loadFontFamilyAsync", desiredArgsTypes$iv$iv2, function2);
                        }
                        this_$iv3.getAsyncFunctions().put("loadFontFamilyAsync", it$iv2);
                        ModuleDefinitionData moduleDefinitionDataBuildModule = $this$definition_u24lambda_u245.buildModule();
                        Trace.endSection();
                        return moduleDefinitionDataBuildModule;
                    } catch (Throwable th13) {
                        th = th13;
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th14) {
                    th = th14;
                }
            } catch (Throwable th15) {
                th = th15;
            }
        } catch (Throwable th16) {
            th = th16;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List, java.util.List<java.lang.String>] */
    public static final List<String> definition$lambda$5$getLoadedFonts(Ref.ObjectRef<List<String>> objectRef, FontLoaderModule this$0) throws IOException {
        List<String> list = objectRef.element;
        if (list != null) {
            return list;
        }
        ?? QueryCustomNativeFonts = this$0.queryCustomNativeFonts();
        objectRef.element = QueryCustomNativeFonts;
        return QueryCustomNativeFonts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.List] */
    public static final void definition$lambda$5$registerTypeface(Ref.ObjectRef<List<String>> objectRef, FontLoaderModule this$0, String fontFamilyName, Typeface typeface) {
        ReactFontManager.INSTANCE.getInstance().addCustomFont(fontFamilyName, typeface);
        Set $this$definition_u24lambda_u245_u24registerTypeface_u24lambda_u242 = CollectionsKt.toMutableSet(definition$lambda$5$getLoadedFonts(objectRef, this$0));
        $this$definition_u24lambda_u245_u24registerTypeface_u24lambda_u242.add(fontFamilyName);
        objectRef.element = CollectionsKt.toList($this$definition_u24lambda_u245_u24registerTypeface_u24lambda_u242);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Typeface familyTypeface(String fontFamilyName, List<FontFaceRecord> faces) {
        FontFaceRecord face = (FontFaceRecord) CollectionsKt.first((List) faces);
        if (faces.size() == 1 && face.getWeight() == null && face.getStyle() == null) {
            return loadSingleFaceTypeface(fontFamilyName, face.getLocalUri());
        }
        if (Build.VERSION.SDK_INT < 29) {
            FontFaceRecord defaultFace = faces.get(FontFamilyFaces.INSTANCE.defaultFaceIndex(faces));
            return loadSingleFaceTypeface(fontFamilyName, defaultFace.getLocalUri());
        }
        return buildMultiFaceTypeface(fontFamilyName, faces);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Typeface loadSingleFaceTypeface(String fontFamilyName, String localUri) throws CodedException {
        Typeface instanced;
        FontSource source = FontSource.INSTANCE.resolve(localUri, fontFamilyName, getContext());
        if (Build.VERSION.SDK_INT >= 29) {
            instanced = FontLoaderModuleKt.buildVariableWeightTypeface(fontFamilyName, source);
        } else {
            instanced = null;
        }
        return instanced == null ? source.load() : instanced;
    }

    private final Typeface buildMultiFaceTypeface(String fontFamilyName, List<FontFaceRecord> faces) {
        List<FontFaceRecord> $this$map$iv = faces;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            FontFaceRecord it = (FontFaceRecord) item$iv$iv;
            destination$iv$iv.add(FontSource.INSTANCE.resolve(it.getLocalUri(), fontFamilyName, getContext()));
        }
        List sources = (List) destination$iv$iv;
        return MultiFaceTypeface.INSTANCE.build(fontFamilyName, faces, sources);
    }

    private final List<String> queryCustomNativeFonts() throws IOException {
        Set<String> set;
        List<String> groupValues;
        AssetManager assetManager = getContext().getAssets();
        Regex fontFileRegex = new Regex("^(.+?)(_bold|_italic|_bold_italic)?\\.(ttf|otf)$");
        Set<String> customFontFamilies = ReactFontManager.INSTANCE.getInstance().getCustomFontFamilies();
        Object[] $this$mapNotNull$iv = assetManager.list("fonts/");
        List assetFonts = null;
        if ($this$mapNotNull$iv != null) {
            Collection destination$iv$iv = new ArrayList();
            int length = $this$mapNotNull$iv.length;
            int i = 0;
            while (i < length) {
                Object element$iv$iv$iv = $this$mapNotNull$iv[i];
                Intrinsics.checkNotNull(element$iv$iv$iv);
                AssetManager assetManager2 = assetManager;
                Set<String> set2 = customFontFamilies;
                MatchResult matchResultFind$default = Regex.find$default(fontFileRegex, (CharSequence) element$iv$iv$iv, 0, 2, null);
                String str = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : groupValues.get(1);
                if (str != null) {
                    destination$iv$iv.add(str);
                }
                i++;
                assetManager = assetManager2;
                customFontFamilies = set2;
            }
            set = customFontFamilies;
            assetFonts = (List) destination$iv$iv;
        } else {
            set = customFontFamilies;
        }
        if (assetFonts == null) {
            assetFonts = CollectionsKt.emptyList();
        }
        Iterable $this$filter$iv = CollectionsKt.union(set, assetFonts);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }
}
