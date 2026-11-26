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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: PropertyComponentBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0006\b\u0001\u0010\f\u0018\u00012\u0014\b\u0004\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\f0\u000eH\u0086\bø\u0001\u0000JT\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0006\b\u0001\u0010\u0010\u0018\u000128\b\u0004\u0010\r\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0005\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u0011H\u0010¢\u0006\f\b\u0012\u0012\b\b\u0005\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0011H\u0086\bø\u0001\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"Lexpo/modules/kotlin/objects/PropertyComponentBuilderWithThis;", "ThisType", "Lexpo/modules/kotlin/objects/PropertyComponentBuilder;", "thisType", "Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "name", "", "<init>", "(Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;Ljava/lang/String;)V", "getThisType", "()Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "get", "R", "body", "Lkotlin/Function1;", "set", "T", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "self", "newValue", "", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PropertyComponentBuilderWithThis<ThisType> extends PropertyComponentBuilder {
    private final TypeDescriptor thisType;

    public final TypeDescriptor getThisType() {
        return this.thisType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyComponentBuilderWithThis(TypeDescriptor thisType, String name) {
        super(name);
        Intrinsics.checkNotNullParameter(thisType, "thisType");
        Intrinsics.checkNotNullParameter(name, "name");
        this.thisType = thisType;
    }

    public final /* synthetic */ <R> PropertyComponentBuilderWithThis<ThisType> get(Function1<? super ThisType, ? extends R> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        PropertyComponentBuilderWithThis<ThisType> propertyComponentBuilderWithThis = this;
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = null;
        AnyType[] anyTypeArr = {new AnyType(propertyComponentBuilderWithThis.getThisType(), null, 2, null)};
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("get", anyTypeArr, cachedType$iv$iv, new PropertyComponentBuilderWithThis$get$1$1(body));
        SyncFunctionComponent it = syncFunctionComponent;
        it.setOwnerType(propertyComponentBuilderWithThis.getThisType());
        it.setCanTakeOwner(true);
        propertyComponentBuilderWithThis.setGetter(syncFunctionComponent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T> PropertyComponentBuilderWithThis<ThisType> set(final Function2<? super ThisType, ? super T, Unit> body) {
        KType kType;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(body, "body");
        PropertyComponentBuilderWithThis<ThisType> propertyComponentBuilderWithThis = this;
        AnyType[] anyTypeArr = new AnyType[2];
        anyTypeArr[0] = new AnyType(propertyComponentBuilderWithThis.getThisType(), null, 2, null);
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
                Function0 kTypeProvider$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.PropertyComponentBuilderWithThis$set$$inlined$apply$lambda$1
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
        anyTypeArr[1] = cachedAnyType$iv;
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("set", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Unit>() { // from class: expo.modules.kotlin.objects.PropertyComponentBuilderWithThis$set$1$1
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function2<ThisType, T, Unit> function2 = body;
                Object obj = it[0];
                Object obj2 = it[1];
                Intrinsics.reifiedOperationMarker(1, "T");
                function2.invoke((ThisType) obj, (T) obj2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) {
                invoke2(objArr);
                return Unit.INSTANCE;
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        it.setOwnerType(propertyComponentBuilderWithThis.getThisType());
        it.setCanTakeOwner(true);
        propertyComponentBuilderWithThis.setSetter(syncFunctionComponent);
        return this;
    }
}
