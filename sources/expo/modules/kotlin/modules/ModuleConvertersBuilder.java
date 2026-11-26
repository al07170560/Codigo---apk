package expo.modules.kotlin.modules;

import expo.modules.kotlin.exception.MissingTypeConverter;
import expo.modules.kotlin.types.NullableTypeConverter;
import expo.modules.kotlin.types.TypeConverter;
import expo.modules.kotlin.types.TypeConverterComponent;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor$params$1$1;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.TypeDescriptorOfKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ModuleConvertersBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0006\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u00012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000fH\u0086\bJ_\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0006\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u0001\"\n\b\u0001\u0010\u0010\u0018\u0001*\u00020\u00012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u0011H\u0010¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u0002H\r0\u0012H\u0086\bø\u0001\u0000J\u0006\u0010\u0016\u001a\u00020\u0017R.\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"Lexpo/modules/kotlin/modules/ModuleConvertersBuilder;", "", "<init>", "()V", "convertersComponent", "", "Lexpo/modules/kotlin/types/TypeConverterComponent;", "getConvertersComponent$annotations", "getConvertersComponent", "()Ljava/util/List;", "setConvertersComponent", "(Ljava/util/List;)V", "TypeConverter", "T", "classifier", "Lkotlin/reflect/KClass;", "P0", "body", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "p0", "buildTypeConverterProvider", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModuleConvertersBuilder {
    private List<TypeConverterComponent<?>> convertersComponent = new ArrayList();

    public static /* synthetic */ void getConvertersComponent$annotations() {
    }

    public final List<TypeConverterComponent<?>> getConvertersComponent() {
        return this.convertersComponent;
    }

    public final void setConvertersComponent(List<TypeConverterComponent<?>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.convertersComponent = list;
    }

    public static /* synthetic */ TypeConverterComponent TypeConverter$default(ModuleConvertersBuilder $this, KClass classifier, int i, Object obj) {
        Object objM752constructorimpl;
        if ((i & 1) != 0) {
            Intrinsics.reifiedOperationMarker(4, "T");
            classifier = Reflection.getOrCreateKotlinClass(Object.class);
        }
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv = ModuleConvertersBuilder$TypeConverter$$inlined$typeDescriptorOf$1.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv, kTypeProvider$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor$iv = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor$iv == null) {
            Intrinsics.reifiedOperationMarker(6, "T");
            typeDescriptor$iv = TypeDescriptorKt.toTypeDescriptor(null);
        }
        TypeConverterComponent<?> typeConverterComponent = new TypeConverterComponent<>(typeDescriptor$iv);
        $this.getConvertersComponent().add(typeConverterComponent);
        return typeConverterComponent;
    }

    public final /* synthetic */ <T> TypeConverterComponent<T> TypeConverter(KClass<T> classifier) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv = ModuleConvertersBuilder$TypeConverter$$inlined$typeDescriptorOf$1.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv, kTypeProvider$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor$iv = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor$iv == null) {
            Intrinsics.reifiedOperationMarker(6, "T");
            typeDescriptor$iv = TypeDescriptorKt.toTypeDescriptor(null);
        }
        TypeConverterComponent<T> typeConverterComponent = new TypeConverterComponent<>(typeDescriptor$iv);
        getConvertersComponent().add(typeConverterComponent);
        return typeConverterComponent;
    }

    public static /* synthetic */ TypeConverterComponent TypeConverter$default(ModuleConvertersBuilder $this, KClass classifier, Function1 body, int i, Object obj) {
        KClass classifier2;
        Object objM752constructorimpl;
        KType kType;
        Object objM752constructorimpl2;
        if ((i & 1) != 0) {
            Intrinsics.reifiedOperationMarker(4, "T");
            classifier2 = Reflection.getOrCreateKotlinClass(Object.class);
        } else {
            classifier2 = classifier;
        }
        Intrinsics.checkNotNullParameter(classifier2, "classifier");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv = ModuleConvertersBuilder$TypeConverter$$inlined$TypeConverter$1.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor$iv$iv == null) {
            Intrinsics.reifiedOperationMarker(6, "T");
            typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
        }
        TypeConverterComponent<?> typeConverterComponent = new TypeConverterComponent<>(typeDescriptor$iv$iv);
        $this.getConvertersComponent().add(typeConverterComponent);
        Map<TypeDescriptor, Function1<Object, ?>> converters = typeConverterComponent.getDesireTypeConverter().getValue().getConverters();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P0");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv = ModuleConvertersBuilder$TypeConverter$$inlined$apply$lambda$1.INSTANCE;
            kType = null;
            try {
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th3) {
            th = th3;
            kType = null;
        }
        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
            objM752constructorimpl2 = kType;
        }
        TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
        if (typeDescriptor$iv$iv$iv2 == null) {
            Intrinsics.reifiedOperationMarker(6, "P0");
            typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(kType);
        }
        Intrinsics.needClassReification();
        converters.put(typeDescriptor$iv$iv$iv2, new ModuleConvertersBuilder$TypeConverter$lambda$1$$inlined$from$2(body));
        return typeConverterComponent;
    }

    public final /* synthetic */ <T, P0> TypeConverterComponent<T> TypeConverter(KClass<T> classifier, Function1<? super P0, ? extends T> body) {
        Object objM752constructorimpl;
        KType kType;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv = ModuleConvertersBuilder$TypeConverter$$inlined$TypeConverter$1.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor$iv$iv == null) {
            Intrinsics.reifiedOperationMarker(6, "T");
            typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
        }
        TypeConverterComponent<T> typeConverterComponent = new TypeConverterComponent<>(typeDescriptor$iv$iv);
        getConvertersComponent().add(typeConverterComponent);
        Map<TypeDescriptor, Function1<Object, T>> converters = typeConverterComponent.getDesireTypeConverter().getValue().getConverters();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P0");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv = ModuleConvertersBuilder$TypeConverter$$inlined$apply$lambda$1.INSTANCE;
            kType = null;
            try {
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th3) {
            th = th3;
            kType = null;
        }
        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
            objM752constructorimpl2 = kType;
        }
        TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
        if (typeDescriptor$iv$iv$iv2 == null) {
            Intrinsics.reifiedOperationMarker(6, "P0");
            typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(kType);
        }
        Intrinsics.needClassReification();
        converters.put(typeDescriptor$iv$iv$iv2, new ModuleConvertersBuilder$TypeConverter$lambda$1$$inlined$from$2(body));
        return typeConverterComponent;
    }

    public final TypeConverterProvider buildTypeConverterProvider() {
        Iterable $this$mapNotNull$iv = this.convertersComponent;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            TypeConverterComponent it = (TypeConverterComponent) element$iv$iv$iv;
            Pair<TypeDescriptor, TypeConverter<?>> pairBuild = it.build();
            if (pairBuild != null) {
                destination$iv$iv.add(pairBuild);
            }
        }
        final List converters = (List) destination$iv$iv;
        return new TypeConverterProvider() { // from class: expo.modules.kotlin.modules.ModuleConvertersBuilder.buildTypeConverterProvider.1
            @Override // expo.modules.kotlin.types.TypeConverterProvider
            public TypeConverter<?> obtainTypeConverter(TypeDescriptor typeDescriptor) throws MissingTypeConverter {
                Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
                TypeConverter<?> typeConverterFindNonNullableTypeConverter = findNonNullableTypeConverter(typeDescriptor);
                if (typeConverterFindNonNullableTypeConverter == null) {
                    throw new MissingTypeConverter(typeDescriptor);
                }
                if (typeDescriptor.getTypeInfo().isNullable()) {
                    return new NullableTypeConverter(typeConverterFindNonNullableTypeConverter);
                }
                return typeConverterFindNonNullableTypeConverter;
            }

            /* JADX WARN: Code duplicated, block: B:50:0x015d A[LOOP:0: B:3:0x000b->B:50:0x015d, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:60:0x015a A[SYNTHETIC] */
            private final TypeConverter<?> findNonNullableTypeConverter(TypeDescriptor typeDescriptor) {
                Object obj;
                Iterator it2;
                Object obj2;
                boolean z;
                Iterable $this$mapIndexed$iv$iv;
                Iterable $this$mapIndexed$iv$iv2;
                Iterator it3 = converters.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it3.next();
                    TypeDescriptor converterType = (TypeDescriptor) ((Pair) next).component1();
                    if (Intrinsics.areEqual(converterType.getTypeInfo().getJClass(), typeDescriptor.getTypeInfo().getJClass())) {
                        RawTypeDescriptor typeInfo = converterType.getTypeInfo();
                        if (typeInfo instanceof RawTypeDescriptor.Simple) {
                            $this$mapIndexed$iv$iv = CollectionsKt.emptyList();
                        } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
                            Iterable $this$mapIndexed$iv$iv3 = ((RawTypeDescriptor.Parameterized) converterType.getTypeInfo()).getParams();
                            Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv3, 10));
                            int index$iv$iv$iv = 0;
                            for (Object item$iv$iv$iv : $this$mapIndexed$iv$iv3) {
                                int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                                if (index$iv$iv$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                                destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(converterType, index$iv$iv$iv)));
                                index$iv$iv$iv = index$iv$iv$iv2;
                            }
                            $this$mapIndexed$iv$iv = (List) destination$iv$iv$iv;
                        } else {
                            if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            $this$mapIndexed$iv$iv = CollectionsKt.emptyList();
                        }
                        int $i$f$getParams = 0;
                        RawTypeDescriptor typeInfo2 = typeDescriptor.getTypeInfo();
                        if (typeInfo2 instanceof RawTypeDescriptor.Simple) {
                            $this$mapIndexed$iv$iv2 = CollectionsKt.emptyList();
                            it2 = it3;
                            obj2 = next;
                        } else if (typeInfo2 instanceof RawTypeDescriptor.Parameterized) {
                            Iterable $this$mapIndexed$iv$iv4 = ((RawTypeDescriptor.Parameterized) typeDescriptor.getTypeInfo()).getParams();
                            Collection destination$iv$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv4, 10));
                            int index$iv$iv$iv3 = 0;
                            for (Object item$iv$iv$iv2 : $this$mapIndexed$iv$iv4) {
                                int index$iv$iv$iv4 = index$iv$iv$iv3 + 1;
                                if (index$iv$iv$iv3 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Iterator it4 = it3;
                                RawTypeDescriptor descriptor$iv2 = (RawTypeDescriptor) item$iv$iv$iv2;
                                destination$iv$iv$iv2.add(new TypeDescriptor(descriptor$iv2, new TypeDescriptor$params$1$1(typeDescriptor, index$iv$iv$iv3)));
                                index$iv$iv$iv3 = index$iv$iv$iv4;
                                it3 = it4;
                                next = next;
                                $i$f$getParams = $i$f$getParams;
                            }
                            it2 = it3;
                            obj2 = next;
                            $this$mapIndexed$iv$iv2 = (List) destination$iv$iv$iv2;
                        } else {
                            it2 = it3;
                            obj2 = next;
                            if (!Intrinsics.areEqual(typeInfo2, RawTypeDescriptor.Star.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            $this$mapIndexed$iv$iv2 = CollectionsKt.emptyList();
                        }
                        z = Intrinsics.areEqual($this$mapIndexed$iv$iv, $this$mapIndexed$iv$iv2);
                        if (z) {
                            obj = obj2;
                            break;
                        }
                        it3 = it2;
                    } else {
                        it2 = it3;
                        obj2 = next;
                    }
                    if (z) {
                        obj = obj2;
                        break;
                    }
                    it3 = it2;
                }
                Pair pair = (Pair) obj;
                if (pair != null) {
                    return (TypeConverter) pair.getSecond();
                }
                return null;
            }
        };
    }
}
