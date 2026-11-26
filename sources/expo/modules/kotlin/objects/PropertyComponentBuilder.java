package expo.modules.kotlin.objects;

import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.JSTypeConverter;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeKt;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import io.github.expo.pika.IntrospectionOfKt;
import io.github.expo.pika.IsIntrospectableKt;
import io.github.expo.pika.PIntrospectionData;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.TypeDescriptorOfKt;
import java.util.Map;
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

/* JADX INFO: compiled from: PropertyComponentBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0011\u001a\u00020\u0000\"\u0006\b\u0000\u0010\u0012\u0018\u00012\u000e\b\u0004\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014H\u0086\bø\u0001\u0000J9\u0010\u0015\u001a\u00020\u0000\"\u0006\b\u0000\u0010\u0016\u0018\u00012#\b\u0004\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0017H\u0086\bø\u0001\u0000J\u0006\u0010\u001b\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d"}, d2 = {"Lexpo/modules/kotlin/objects/PropertyComponentBuilder;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getter", "Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "getGetter", "()Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "setGetter", "(Lexpo/modules/kotlin/functions/SyncFunctionComponent;)V", "setter", "getSetter", "setSetter", "get", "R", "body", "Lkotlin/Function0;", "set", "T", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "newValue", "", "build", "Lexpo/modules/kotlin/objects/PropertyComponent;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PropertyComponentBuilder {
    private SyncFunctionComponent getter;
    private final String name;
    private SyncFunctionComponent setter;

    public PropertyComponentBuilder(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public final String getName() {
        return this.name;
    }

    public final SyncFunctionComponent getGetter() {
        return this.getter;
    }

    public final void setGetter(SyncFunctionComponent syncFunctionComponent) {
        this.getter = syncFunctionComponent;
    }

    public final SyncFunctionComponent getSetter() {
        return this.setter;
    }

    public final void setSetter(SyncFunctionComponent syncFunctionComponent) {
        this.setter = syncFunctionComponent;
    }

    public final /* synthetic */ <R> PropertyComponentBuilder get(Function0<? extends R> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Intrinsics.checkNotNullParameter(body, "body");
        PropertyComponentBuilder $this$get_u24lambda_u240 = this;
        AnyType[] anyTypeArr = new AnyType[0];
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                } else {
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionDataThrowNonReifiedIntrospectionOfError);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        $this$get_u24lambda_u240.setGetter(new SyncFunctionComponent("get", anyTypeArr, cachedType$iv$iv, new PropertyComponentBuilder$get$1$1(body)));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T> PropertyComponentBuilder set(final Function1<? super T, Unit> body) {
        KType kType;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(body, "body");
        PropertyComponentBuilder $this$set_u24lambda_u241 = this;
        AnyType[] anyTypeArr = new AnyType[1];
        AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "T");
        Pair key$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
        if (cachedAnyType$iv != null) {
            kType = null;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "T");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.PropertyComponentBuilder$set$$inlined$apply$lambda$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "T");
                        return null;
                    }
                };
                kType = null;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                kType = null;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = kType;
            }
            TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "T");
                typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(kType);
            }
            cachedAnyType$iv = new AnyType(typeDescriptor$iv$iv, null);
        }
        anyTypeArr[0] = cachedAnyType$iv;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, kType);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Unit.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        Intrinsics.needClassReification();
        $this$set_u24lambda_u241.setSetter(new SyncFunctionComponent("set", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Unit>() { // from class: expo.modules.kotlin.objects.PropertyComponentBuilder$set$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) {
                invoke2(objArr);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function1<T, Unit> function1 = body;
                Object obj = it[0];
                Intrinsics.reifiedOperationMarker(1, "T");
                function1.invoke((T) obj);
            }
        }));
        return this;
    }

    public final PropertyComponent build() {
        return new PropertyComponent(this.name, this.getter, this.setter);
    }
}
