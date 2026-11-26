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
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.OptimizedRecord;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import io.github.expo.pika.PAnnotation;
import io.github.expo.pika.PEmptyArrays;
import io.github.expo.pika.PFunction;
import io.github.expo.pika.PIntrospectionData;
import io.github.expo.pika.PIntrospectionProvider;
import io.github.expo.pika.PProperty;
import io.github.expo.pika.PPropertyAccessor;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.PTypeDescriptorRegistry;
import io.github.expo.pika.PVisibility;
import io.github.expo.pika.TypeDescriptorOfKt;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: SavableTrait.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\rB\u001d\b\u0001\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0005H\u0016R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lexpo/modules/kotlin/traits/SavableTrait;", "InputType", "Lexpo/modules/kotlin/traits/Trait;", "exportImpl", "Lkotlin/Function1;", "Lexpo/modules/kotlin/AppContext;", "Lexpo/modules/kotlin/objects/ObjectDefinitionData;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getExportImpl", "()Lkotlin/jvm/functions/Function1;", "export", "appContext", "Companion", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SavableTrait<InputType> implements Trait<InputType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<AppContext, ObjectDefinitionData> exportImpl;

    /* JADX WARN: Multi-variable type inference failed */
    public SavableTrait(Function1<? super AppContext, ObjectDefinitionData> exportImpl) {
        Intrinsics.checkNotNullParameter(exportImpl, "exportImpl");
        this.exportImpl = exportImpl;
    }

    public final Function1<AppContext, ObjectDefinitionData> getExportImpl() {
        return this.exportImpl;
    }

    @Override // expo.modules.kotlin.traits.Trait
    public ObjectDefinitionData export(AppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return this.exportImpl.invoke(appContext);
    }

    /* JADX INFO: compiled from: SavableTrait.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0004\u001a\u00020\u0005\"\u0006\b\u0001\u0010\u0006\u0018\u0001\"\u0006\b\u0002\u0010\u0007\u0018\u00012\u0006\u0010\b\u001a\u00020\t2M\b\u0004\u0010\n\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u0011H\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bH\u0081\bø\u0001\u0000J1\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0010\b\u0001\u0010\u0015\u0018\u0001*\b\u0012\u0004\u0012\u00020\u00170\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0019H\u0086\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, d2 = {"Lexpo/modules/kotlin/traits/SavableTrait$Companion;", "", "<init>", "()V", "createImplementation", "Lexpo/modules/kotlin/objects/ObjectDefinitionData;", "InputType", "OptionType", "appContext", "Lexpo/modules/kotlin/AppContext;", "saveToFile", "Lkotlin/Function3;", "Ljava/io/File;", "Lkotlin/ParameterName;", "name", "file", "input", "options", "", "create", "Lexpo/modules/kotlin/traits/SavableTrait;", "T", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Landroid/graphics/Bitmap;", "klass", "Lkotlin/reflect/KClass;", "SavableBitmapOptions", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: compiled from: SavableTrait.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0014B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\f\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;", "Lexpo/modules/kotlin/records/Record;", "Lio/github/expo/pika/PIntrospectionProvider;", "compression", "", "<init>", "(I)V", "getCompression", "()I", "component1", "copy", "equals", "", "other", "", "getIntrospectionData", "Lio/github/expo/pika/PIntrospectionData;", "hashCode", "toString", "", "__Pika", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SavableBitmapOptions implements Record, PIntrospectionProvider {
            public int compression;

            /* JADX INFO: compiled from: SavableTrait.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions$__Pika;", "", "<init>", "()V", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class __Pika implements PPropertyAccessor {
                public static final __Pika INSTANCE = new __Pika();
                public static final PIntrospectionData<SavableBitmapOptions> __pika$IntrospectionData = new PIntrospectionData<>(SavableBitmapOptions.class, new PAnnotation[]{new PAnnotation(OptimizedRecord.class, MapsKt.emptyMap())}, new PProperty[]{new PProperty("compression", PVisibility.PUBLIC, PEmptyArrays.EMPTY_ANNOTATIONS, PTypeDescriptorRegistry.INT, 0, INSTANCE, false, true, false)}, new PFunction[]{new PFunction("component1", PVisibility.PUBLIC), new PFunction("copy", PVisibility.PUBLIC), new PFunction("toString", PVisibility.PUBLIC), new PFunction("hashCode", PVisibility.PUBLIC), new PFunction("equals", PVisibility.PUBLIC)}, null);

                private __Pika() {
                }

                @Override // io.github.expo.pika.PPropertyAccessor
                public Object __pika$PropertyGet(Object obj, int i) {
                    if (i != 0) {
                        throw new IndexOutOfBoundsException(String.valueOf(i));
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type expo.modules.kotlin.traits.SavableTrait.Companion.SavableBitmapOptions");
                    return Integer.valueOf(((SavableBitmapOptions) obj).getCompression());
                }

                @Override // io.github.expo.pika.PPropertyAccessor
                public void __pika$PropertySet(Object obj, int i, Object obj2) {
                    if (i != 0) {
                        throw new IndexOutOfBoundsException(String.valueOf(i));
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type expo.modules.kotlin.traits.SavableTrait.Companion.SavableBitmapOptions");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    ((SavableBitmapOptions) obj).compression = ((Integer) obj2).intValue();
                }
            }

            public SavableBitmapOptions() {
                this(0, 1, null);
            }

            public static /* synthetic */ SavableBitmapOptions copy$default(SavableBitmapOptions savableBitmapOptions, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = savableBitmapOptions.compression;
                }
                return savableBitmapOptions.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCompression() {
                return this.compression;
            }

            public final SavableBitmapOptions copy(int compression) {
                return new SavableBitmapOptions(compression);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SavableBitmapOptions) && this.compression == ((SavableBitmapOptions) other).compression;
            }

            @Override // io.github.expo.pika.PIntrospectionProvider
            public PIntrospectionData<?> getIntrospectionData() {
                return __Pika.__pika$IntrospectionData;
            }

            public int hashCode() {
                return Integer.hashCode(this.compression);
            }

            public String toString() {
                return "SavableBitmapOptions(compression=" + this.compression + ")";
            }

            public SavableBitmapOptions(int compression) {
                this.compression = compression;
            }

            public /* synthetic */ SavableBitmapOptions(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? 100 : i);
            }

            public final int getCompression() {
                return this.compression;
            }
        }

        public final /* synthetic */ <InputType, OptionType> ObjectDefinitionData createImplementation(AppContext appContext, final Function3<? super File, ? super InputType, ? super OptionType, Unit> saveToFile) {
            Object objM752constructorimpl;
            AnyType anyType;
            UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
            Object objM752constructorimpl2;
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(saveToFile, "saveToFile");
            final WeakReference appContextWeakRef = UtilsKt.weak(appContext);
            ObjectDefinitionBuilder objectDefinitionBuilder = new ObjectDefinitionBuilder(null, 1, null);
            ObjectDefinitionBuilder $this$createImplementation_u24lambda_u241 = objectDefinitionBuilder;
            TypeConverterProvider converterProvider$iv$iv = $this$createImplementation_u24lambda_u241.getConverters();
            Intrinsics.reifiedOperationMarker(4, "InputType");
            Intrinsics.reifiedOperationMarker(4, "OptionType");
            AnyType[] desiredArgsTypes$iv$iv = new AnyType[2];
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
            Intrinsics.reifiedOperationMarker(4, "InputType");
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(3, "InputType");
            Pair key$iv$iv$iv$iv = new Pair(orCreateKotlinClass, false);
            AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
            if (cachedAnyType$iv$iv$iv != null) {
                anyType = cachedAnyType$iv$iv$iv;
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.reifiedOperationMarker(6, "InputType");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$createImplementation$$inlined$apply$lambda$1
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "InputType");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                if (Result.m758isFailureimpl(objM752constructorimpl)) {
                    objM752constructorimpl = null;
                }
                TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv$iv == null) {
                    Intrinsics.reifiedOperationMarker(6, "InputType");
                    typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
                }
                anyType = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
            }
            desiredArgsTypes$iv$iv[0] = anyType;
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
            Intrinsics.reifiedOperationMarker(4, "OptionType");
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(3, "OptionType");
            Pair key$iv$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
            AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
            if (cachedAnyType$iv$iv$iv2 == null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    try {
                        Intrinsics.reifiedOperationMarker(6, "OptionType");
                        PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                        MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                        Intrinsics.needClassReification();
                        Intrinsics.needClassReification();
                        Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$createImplementation$$inlined$apply$lambda$2
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                Intrinsics.reifiedOperationMarker(6, "OptionType");
                                return null;
                            }
                        };
                        objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                    objM752constructorimpl2 = null;
                }
                TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
                if (typeDescriptor$iv$iv$iv$iv2 == null) {
                    Intrinsics.reifiedOperationMarker(6, "OptionType");
                    typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
                }
                cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv);
            }
            desiredArgsTypes$iv$iv[1] = cachedAnyType$iv$iv$iv2;
            Intrinsics.needClassReification();
            Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.kotlin.traits.SavableTrait$Companion$createImplementation$lambda$1$$inlined$AsyncFunction$3
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws IOException, Exceptions.AppContextLost {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object p0 = objArr[0];
                    Object p1 = objArr[1];
                    AppContext context = (AppContext) appContextWeakRef.get();
                    if (context == null) {
                        throw new Exceptions.AppContextLost();
                    }
                    File outputFile = new File(context.getCacheDirectory(), UUID.randomUUID().toString());
                    outputFile.createNewFile();
                    saveToFile.invoke(outputFile, p0, p1);
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                stringAsyncFunctionComponent = new IntAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv, function1);
            } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv, function1);
            } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv, function1);
            } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv, function1);
            } else {
                stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv, function1) : new UntypedAsyncFunctionComponent("saveAsync", desiredArgsTypes$iv$iv, function1);
            }
            AsyncFunctionComponent it$iv = stringAsyncFunctionComponent;
            $this$createImplementation_u24lambda_u241.getAsyncFunctions().put("saveAsync", it$iv);
            return objectDefinitionBuilder.buildObject();
        }

        public static /* synthetic */ SavableTrait create$default(Companion $this, KClass klass, int i, Object obj) {
            if ((i & 1) != 0) {
                Intrinsics.reifiedOperationMarker(4, "T");
                klass = Reflection.getOrCreateKotlinClass(SharedRef.class);
            }
            Intrinsics.checkNotNullParameter(klass, "klass");
            Intrinsics.needClassReification();
            return new SavableTrait(SavableTrait$Companion$create$1.INSTANCE);
        }

        public final /* synthetic */ <T extends SharedRef<Bitmap>> SavableTrait<T> create(KClass<T> klass) {
            Intrinsics.checkNotNullParameter(klass, "klass");
            Intrinsics.needClassReification();
            return new SavableTrait<>(SavableTrait$Companion$create$1.INSTANCE);
        }
    }
}
