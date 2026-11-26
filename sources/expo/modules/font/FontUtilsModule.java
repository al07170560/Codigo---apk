package expo.modules.font;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import androidx.tracing.Trace;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: FontUtilsModule.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lexpo/modules/font/FontUtilsModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FontUtilsModule extends Module {
    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.ReactContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.ReactContextLost();
    }

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() throws Throwable {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        FontUtilsModule $this$ModuleDefinition$iv = this;
        String blockName$iv$iv = $this$ModuleDefinition$iv.getClass() + ".ModuleDefinition";
        String label$iv$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv$iv;
        Trace.beginSection(label$iv$iv$iv$iv);
        try {
            ModuleDefinitionBuilder $this$definition_u24lambda_u245 = new ModuleDefinitionBuilder($this$ModuleDefinition$iv);
            $this$definition_u24lambda_u245.Name("ExpoFontUtils");
            ModuleDefinitionBuilder this_$iv = $this$definition_u24lambda_u245;
            TypeConverterProvider converterProvider$iv$iv = this_$iv.getConverters();
            try {
                AnyType[] anyTypeArr = new AnyType[2];
                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
                try {
                    try {
                        Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
                        if (cachedAnyType$iv$iv$iv == null) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.font.FontUtilsModule$definition$lambda$5$$inlined$AsyncFunctionWithPromise$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final KType invoke() {
                                        return Reflection.typeOf(String.class);
                                    }
                                };
                                try {
                                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                                objM752constructorimpl2 = null;
                            }
                            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl2;
                            if (typeDescriptor$iv$iv$iv == null) {
                                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                            }
                            cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv$iv);
                        }
                        anyTypeArr[0] = cachedAnyType$iv$iv$iv;
                        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                        try {
                            Pair key$iv$iv$iv$iv2 = new Pair(Reflection.getOrCreateKotlinClass(RenderToImageOptions.class), false);
                            AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
                            if (cachedAnyType$iv$iv$iv2 == null) {
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    try {
                                        try {
                                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RenderToImageOptions.class, false, RenderToImageOptions.__Pika.__pika$IntrospectionData));
                                            Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.font.FontUtilsModule$definition$lambda$5$$inlined$AsyncFunctionWithPromise$2
                                                @Override // kotlin.jvm.functions.Function0
                                                public final KType invoke() {
                                                    return Reflection.typeOf(RenderToImageOptions.class);
                                                }
                                            };
                                            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                                        } catch (Throwable th3) {
                                            th = th3;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                                TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
                                if (typeDescriptor$iv$iv$iv2 == null) {
                                    typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(RenderToImageOptions.class));
                                }
                                cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv);
                            }
                            anyTypeArr[1] = cachedAnyType$iv$iv$iv2;
                            AsyncFunctionWithPromiseComponent it$iv = new AsyncFunctionWithPromiseComponent("renderToImageAsync", anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.font.FontUtilsModule$definition$lambda$5$$inlined$AsyncFunctionWithPromise$3
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Object[] objArr, Promise promise) {
                                    Float fValueOf;
                                    float f;
                                    File output;
                                    Throwable th6;
                                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                    Intrinsics.checkNotNullParameter(promise, "promise");
                                    Object p0 = objArr[0];
                                    Object p1 = objArr[1];
                                    RenderToImageOptions options = (RenderToImageOptions) p1;
                                    String glyphs = (String) p0;
                                    Typeface typeface = ReactFontManager.INSTANCE.getInstance().getTypeface(options.getFontFamily(), 0, this.this$0.getContext().getAssets());
                                    float scalingFactor = this.this$0.getContext().getResources().getDisplayMetrics().density;
                                    float scaledSize = options.getSize() * scalingFactor;
                                    Float lineHeight = options.getLineHeight();
                                    if (lineHeight != null) {
                                        float it = lineHeight.floatValue();
                                        fValueOf = Float.valueOf(it * scalingFactor);
                                    } else {
                                        fValueOf = null;
                                    }
                                    Float lineHeight2 = fValueOf;
                                    Paint $this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241 = new Paint();
                                    $this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241.setTypeface(typeface);
                                    $this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241.setColor(options.getColor());
                                    $this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241.setTextSize(scaledSize);
                                    $this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241.setAntiAlias(true);
                                    Paint.FontMetrics fontMetrics = $this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241.getFontMetrics();
                                    int width = (int) Math.ceil($this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241.measureText(glyphs));
                                    int height = lineHeight2 != null ? (int) lineHeight2.floatValue() : (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
                                    Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                                    Canvas canvas = new Canvas(bitmap);
                                    if (lineHeight2 != null) {
                                        float it2 = lineHeight2.floatValue();
                                        float it3 = fontMetrics.descent;
                                        f = ((it2 - (it3 - fontMetrics.ascent)) / 2.0f) - fontMetrics.ascent;
                                    } else {
                                        f = -fontMetrics.ascent;
                                    }
                                    float yBaseline = f;
                                    canvas.drawText(glyphs, 0.0f, yBaseline, $this$definition_u24lambda_u245_u24lambda_u244_u24lambda_u241);
                                    File output2 = new File(this.this$0.getContext().getCacheDir(), UUID.randomUUID() + ".png");
                                    try {
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(output2);
                                            try {
                                                FileOutputStream out = fileOutputStream;
                                                output = output2;
                                                try {
                                                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
                                                    CloseableKt.closeFinally(fileOutputStream, null);
                                                    promise.resolve(MapsKt.mapOf(TuplesKt.to("uri", Uri.fromFile(output).toString()), TuplesKt.to(ViewProps.WIDTH, Float.valueOf(bitmap.getWidth() / scalingFactor)), TuplesKt.to(ViewProps.HEIGHT, Float.valueOf(bitmap.getHeight() / scalingFactor)), TuplesKt.to("scale", Float.valueOf(scalingFactor))));
                                                } catch (Throwable th7) {
                                                    th6 = th7;
                                                    try {
                                                        throw th6;
                                                    } catch (Throwable th8) {
                                                        CloseableKt.closeFinally(fileOutputStream, th6);
                                                        throw th8;
                                                    }
                                                }
                                            } catch (Throwable th9) {
                                                output = output2;
                                                th6 = th9;
                                            }
                                        } catch (IOException e) {
                                            e = e;
                                            String absolutePath = output.getAbsolutePath();
                                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                            promise.reject(new SaveImageException(absolutePath, e));
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        output = output2;
                                        String absolutePath2 = output.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                        promise.reject(new SaveImageException(absolutePath2, e));
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                                    invoke2(objArr, promise);
                                    return Unit.INSTANCE;
                                }
                            });
                            this_$iv.getAsyncFunctions().put("renderToImageAsync", it$iv);
                            AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = it$iv;
                            ModuleDefinitionData moduleDefinitionDataBuildModule = $this$definition_u24lambda_u245.buildModule();
                            Trace.endSection();
                            return moduleDefinitionDataBuildModule;
                        } catch (Throwable th6) {
                            th = th6;
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }
}
