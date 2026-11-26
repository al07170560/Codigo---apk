package expo.modules.kotlin.traits;

import android.graphics.Bitmap;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.UtilsKt;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.objects.ObjectDefinitionBuilder;
import expo.modules.kotlin.objects.ObjectDefinitionData;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.PTypeDescriptorRegistry;
import io.github.expo.pika.TypeDescriptorOfKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: SavableTrait.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class SavableTrait$Companion$create$1 implements Function1<AppContext, ObjectDefinitionData> {
    public static final SavableTrait$Companion$create$1 INSTANCE = new SavableTrait$Companion$create$1();

    @Override // kotlin.jvm.functions.Function1
    public final ObjectDefinitionData invoke(AppContext appContext) {
        Object objM752constructorimpl;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SavableTrait.Companion companion = SavableTrait.INSTANCE;
        final WeakReference appContextWeakRef$iv = UtilsKt.weak(appContext);
        ObjectDefinitionBuilder objectDefinitionBuilder = new ObjectDefinitionBuilder(null, 1, null);
        ObjectDefinitionBuilder $this$createImplementation_u24lambda_u241$iv = objectDefinitionBuilder;
        TypeConverterProvider converterProvider$iv$iv$iv = $this$createImplementation_u24lambda_u241$iv.getConverters();
        Intrinsics.reifiedOperationMarker(4, "T");
        AnyType[] desiredArgsTypes$iv$iv$iv = new AnyType[2];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "T");
        Pair key$iv$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv$iv == null) {
            try {
                Result.Companion companion2 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "T");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$create$1$invoke$$inlined$createImplementation$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "T");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "T");
                typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv$iv, converterProvider$iv$iv$iv);
        }
        desiredArgsTypes$iv$iv$iv[0] = cachedAnyType$iv$iv$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Pair key$iv$iv$iv$iv$iv2 = new Pair(Reflection.getOrCreateKotlinClass(SavableTrait.Companion.SavableBitmapOptions.class), false);
        AnyType cachedAnyType$iv$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv$iv2);
        if (cachedAnyType$iv$iv$iv$iv2 == null) {
            try {
                Result.Companion companion4 = Result.INSTANCE;
                try {
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(SavableTrait.Companion.SavableBitmapOptions.class, false, SavableTrait.Companion.SavableBitmapOptions.__Pika.__pika$IntrospectionData));
                    Function0 kTypeProvider$iv$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$create$1$invoke$$inlined$createImplementation$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(SavableTrait.Companion.SavableBitmapOptions.class);
                        }
                    };
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv$iv2));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion5 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv$iv$iv2 == null) {
                typeDescriptor$iv$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(SavableTrait.Companion.SavableBitmapOptions.class));
            }
            cachedAnyType$iv$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv$iv2, converterProvider$iv$iv$iv);
        }
        desiredArgsTypes$iv$iv$iv[1] = cachedAnyType$iv$iv$iv$iv2;
        Intrinsics.needClassReification();
        Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$create$1$invoke$$inlined$createImplementation$3
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Object[] objArr) throws IOException, Exceptions.AppContextLost {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Object p0 = objArr[0];
                Object p1 = objArr[1];
                AppContext context = (AppContext) appContextWeakRef$iv.get();
                if (context == null) {
                    throw new Exceptions.AppContextLost();
                }
                File outputFile = new File(context.getCacheDirectory(), UUID.randomUUID().toString());
                outputFile.createNewFile();
                SavableTrait.Companion.SavableBitmapOptions options = (SavableTrait.Companion.SavableBitmapOptions) p1;
                SharedRef input = (SharedRef) p0;
                input.getAppContext();
                ((Bitmap) input.getRef()).compress(Bitmap.CompressFormat.PNG, options.getCompression(), new FileOutputStream(outputFile));
                return Unit.INSTANCE;
            }
        };
        if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv$iv, function1);
        } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv$iv, function1);
        } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv$iv, function1);
        } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv$iv, function1) : new UntypedAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv$iv, function1);
        }
        AsyncFunctionComponent it$iv$iv = stringAsyncFunctionComponent;
        $this$createImplementation_u24lambda_u241$iv.getAsyncFunctions().put("saveAsync", it$iv$iv);
        return objectDefinitionBuilder.buildObject();
    }
}
