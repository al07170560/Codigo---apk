package expo.modules.kotlin.functions;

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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: FunctionBuilder.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u0011\u001a\u00020\u000b2\u0010\b\u0004\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0014J,\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0004\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0013H\u0086\bø\u0001\u0000JI\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032#\b\u0004\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u0002H\u00150\u0017H\u0086\bø\u0001\u0000Jf\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u0001\"\u0006\b\u0002\u0010\u001a\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u000328\b\u0004\u0010\u0012\u001a2\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u001a¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u0002H\u00150\u001bH\u0086\bø\u0001\u0000J\u0083\u0001\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u0001\"\u0006\b\u0002\u0010\u001a\u0018\u0001\"\u0006\b\u0003\u0010\u001d\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032M\b\u0004\u0010\u0012\u001aG\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u001a¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u0002H\u00150\u001eH\u0086\bø\u0001\u0000J \u0001\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u0001\"\u0006\b\u0002\u0010\u001a\u0018\u0001\"\u0006\b\u0003\u0010\u001d\u0018\u0001\"\u0006\b\u0004\u0010 \u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032b\b\u0004\u0010\u0012\u001a\\\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u001a¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u0011H ¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\"\u0012\u0004\u0012\u0002H\u00150!H\u0086\bø\u0001\u0000J½\u0001\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u0001\"\u0006\b\u0002\u0010\u001a\u0018\u0001\"\u0006\b\u0003\u0010\u001d\u0018\u0001\"\u0006\b\u0004\u0010 \u0018\u0001\"\u0006\b\u0005\u0010#\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032w\b\u0004\u0010\u0012\u001aq\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u001a¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u0011H ¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\"\u0012\u0013\u0012\u0011H#¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(%\u0012\u0004\u0012\u0002H\u00150$H\u0086\bø\u0001\u0000JÜ\u0001\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u0001\"\u0006\b\u0002\u0010\u001a\u0018\u0001\"\u0006\b\u0003\u0010\u001d\u0018\u0001\"\u0006\b\u0004\u0010 \u0018\u0001\"\u0006\b\u0005\u0010#\u0018\u0001\"\u0006\b\u0006\u0010&\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u008d\u0001\b\u0004\u0010\u0012\u001a\u0086\u0001\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u001a¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u0011H ¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\"\u0012\u0013\u0012\u0011H#¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(%\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H\u00150'H\u0086\bø\u0001\u0000Jù\u0001\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u0001\"\u0006\b\u0002\u0010\u001a\u0018\u0001\"\u0006\b\u0003\u0010\u001d\u0018\u0001\"\u0006\b\u0004\u0010 \u0018\u0001\"\u0006\b\u0005\u0010#\u0018\u0001\"\u0006\b\u0006\u0010&\u0018\u0001\"\u0006\b\u0007\u0010)\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032¢\u0001\b\u0004\u0010\u0012\u001a\u009b\u0001\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u001a¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u0011H ¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\"\u0012\u0013\u0012\u0011H#¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(%\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H)¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002H\u00150*H\u0086\bø\u0001\u0000J\u0096\u0002\u0010\u0011\u001a\u00020\u000b\"\u0006\b\u0000\u0010\u0015\u0018\u0001\"\u0006\b\u0001\u0010\u0016\u0018\u0001\"\u0006\b\u0002\u0010\u001a\u0018\u0001\"\u0006\b\u0003\u0010\u001d\u0018\u0001\"\u0006\b\u0004\u0010 \u0018\u0001\"\u0006\b\u0005\u0010#\u0018\u0001\"\u0006\b\u0006\u0010&\u0018\u0001\"\u0006\b\u0007\u0010)\u0018\u0001\"\u0006\b\b\u0010,\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032·\u0001\b\u0004\u0010\u0012\u001a°\u0001\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u001a¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u0011H ¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(\"\u0012\u0013\u0012\u0011H#¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(%\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H)¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(+\u0012\u0013\u0012\u0011H,¢\u0006\f\b\u0018\u0012\b\b\u0002\u0012\u0004\b\b(.\u0012\u0004\u0012\u0002H\u00150-H\u0086\bø\u0001\u0000J\r\u0010/\u001a\u00020\u000bH\u0000¢\u0006\u0002\b0R\u001c\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR&\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00061"}, d2 = {"Lexpo/modules/kotlin/functions/FunctionBuilder;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "functionComponent", "Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "getFunctionComponent$annotations", "getFunctionComponent", "()Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "setFunctionComponent", "(Lexpo/modules/kotlin/functions/SyncFunctionComponent;)V", "Body", "body", "Lkotlin/Function0;", "BodyWithoutArgs", "R", "P0", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "p0", "P1", "Lkotlin/Function2;", "p1", "P2", "Lkotlin/Function3;", "p2", "P3", "Lkotlin/Function4;", "p3", "P4", "Lkotlin/Function5;", "p4", "P5", "Lkotlin/Function6;", "p5", "P6", "Lkotlin/Function7;", "p6", "P7", "Lkotlin/Function8;", "p7", "build", "build$expo_modules_core_debug", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FunctionBuilder {
    private SyncFunctionComponent functionComponent;
    private final String name;

    public static /* synthetic */ void getFunctionComponent$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public FunctionBuilder(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public final String getName() {
        return this.name;
    }

    public final SyncFunctionComponent getFunctionComponent() {
        return this.functionComponent;
    }

    public final void setFunctionComponent(SyncFunctionComponent syncFunctionComponent) {
        this.functionComponent = syncFunctionComponent;
    }

    public final SyncFunctionComponent BodyWithoutArgs(final Function0<? extends Object> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
        AnyType[] anyTypeArr = new AnyType[0];
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(Object.class);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Object.class);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(Object.class, null);
            }
            ReturnType it$iv$iv = new ReturnType(directConverter);
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = it$iv$iv;
        }
        SyncFunctionComponent it = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return body.invoke();
            }
        });
        setFunctionComponent(it);
        return it;
    }

    public final /* synthetic */ <R> SyncFunctionComponent Body(String name, final Function0<? extends R> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return body.invoke();
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> SyncFunctionComponent Body(String name, final Function1<? super P0, ? extends R> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        AnyType[] anyTypeArr = new AnyType[1];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.5
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1> SyncFunctionComponent Body(String name, final Function2<? super P0, ? super P1, ? extends R> body) {
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        AnyType[] anyTypeArr = new AnyType[2];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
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
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, null);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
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
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.7
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> SyncFunctionComponent Body(String name, final Function3<? super P0, ? super P1, ? super P2, ? extends R> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        AnyType[] anyTypeArr = new AnyType[3];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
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
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, null);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th5) {
                    th = th5;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th6) {
                th = th6;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, null);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.9
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> SyncFunctionComponent Body(String name, final Function4<? super P0, ? super P1, ? super P2, ? super P3, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        AnyType[] anyTypeArr = new AnyType[4];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, null);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$9
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, null);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, null);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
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
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.11
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> SyncFunctionComponent Body(String name, final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        AnyType[] anyTypeArr = new AnyType[5];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$12
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, null);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$13
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, null);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, null);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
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
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, null);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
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
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.13
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0321  */
    /* JADX WARN: Code duplicated, block: B:109:0x0329  */
    /* JADX WARN: Code duplicated, block: B:114:0x0369  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:125:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:130:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:134:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:135:0x0405  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:31:0x0133  */
    /* JADX WARN: Code duplicated, block: B:47:0x0180  */
    /* JADX WARN: Code duplicated, block: B:51:0x0188  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x020f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0217  */
    /* JADX WARN: Code duplicated, block: B:77:0x0257  */
    /* JADX WARN: Code duplicated, block: B:89:0x029c  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e6  */
    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> SyncFunctionComponent Body(String name, final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        TypeDescriptor typeDescriptor$iv$iv$iv;
        AnyType cachedAnyType$iv$iv;
        AnyType cachedAnyType$iv$iv2;
        AnyType cachedAnyType$iv$iv3;
        AnyType cachedAnyType$iv$iv4;
        AnyType cachedAnyType$iv$iv5;
        ReturnTypeProvider $this$get$iv$iv;
        Class klass$iv$iv;
        ReturnType cachedType$iv$iv;
        JSTypeConverter<?> directConverter;
        boolean zThrowNonReifiedIsIntrospectableError;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        TypeDescriptor typeDescriptor$iv$iv$iv2;
        Object objM752constructorimpl3;
        TypeDescriptor typeDescriptor$iv$iv$iv3;
        Object objM752constructorimpl4;
        TypeDescriptor typeDescriptor$iv$iv$iv4;
        Object objM752constructorimpl5;
        TypeDescriptor typeDescriptor$iv$iv$iv5;
        Object objM752constructorimpl6;
        TypeDescriptor typeDescriptor$iv$iv$iv6;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        AnyType[] anyTypeArr = new AnyType[6];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv6 != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$16
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P0");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    if (Result.m758isFailureimpl(objM752constructorimpl)) {
                        objM752constructorimpl = null;
                    }
                    typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                    if (typeDescriptor$iv$iv$iv == null) {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
                    }
                    cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv, null);
                    anyTypeArr[0] = cachedAnyType$iv$iv6;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P1");
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P1");
                    Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
                    cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
                    if (cachedAnyType$iv$iv == null) {
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            try {
                                Intrinsics.reifiedOperationMarker(6, "P1");
                                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                                MagicApiIntrinsics.voidMagicApiCall(obj);
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                                Intrinsics.needClassReification();
                                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$17
                                    @Override // kotlin.jvm.functions.Function0
                                    public final KType invoke() {
                                        Intrinsics.reifiedOperationMarker(6, "P1");
                                        return null;
                                    }
                                };
                                try {
                                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                                } catch (Throwable th3) {
                                    th = th3;
                                    Result.Companion companion5 = Result.INSTANCE;
                                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                            objM752constructorimpl6 = null;
                        }
                        typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl6;
                        if (typeDescriptor$iv$iv$iv6 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv6, null);
                    }
                    anyTypeArr[1] = cachedAnyType$iv$iv;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P2");
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P2");
                    Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
                    cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
                    if (cachedAnyType$iv$iv2 == null) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$18
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P2");
                                    return null;
                                }
                            };
                            try {
                                objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                            } catch (Throwable th6) {
                                th = th6;
                                Result.Companion companion7 = Result.INSTANCE;
                                objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                            objM752constructorimpl5 = null;
                        }
                        typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
                        if (typeDescriptor$iv$iv$iv5 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv5, null);
                    }
                    anyTypeArr[2] = cachedAnyType$iv$iv2;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P3");
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P3");
                    Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
                    cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
                    if (cachedAnyType$iv$iv3 == null) {
                        try {
                            Result.Companion companion8 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P3");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$19
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P3");
                                    return null;
                                }
                            };
                            try {
                                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                            } catch (Throwable th8) {
                                th = th8;
                                Result.Companion companion9 = Result.INSTANCE;
                                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                            objM752constructorimpl4 = null;
                        }
                        typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
                        if (typeDescriptor$iv$iv$iv4 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P3");
                            typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv4, null);
                    }
                    anyTypeArr[3] = cachedAnyType$iv$iv3;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P4");
                    KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P4");
                    Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
                    cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
                    if (cachedAnyType$iv$iv4 == null) {
                        try {
                            Result.Companion companion10 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P4");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$20
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P4");
                                    return null;
                                }
                            };
                            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                        } catch (Throwable th10) {
                            Result.Companion companion11 = Result.INSTANCE;
                            objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th10));
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                            objM752constructorimpl3 = null;
                        }
                        typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
                        if (typeDescriptor$iv$iv$iv3 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P4");
                            typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv3, null);
                    }
                    anyTypeArr[4] = cachedAnyType$iv$iv4;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P5");
                    KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P5");
                    Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
                    cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
                    if (cachedAnyType$iv$iv5 == null) {
                        try {
                            Result.Companion companion12 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P5");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$21
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P5");
                                    return null;
                                }
                            };
                            objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
                        } catch (Throwable th11) {
                            Result.Companion companion13 = Result.INSTANCE;
                            objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th11));
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                            objM752constructorimpl2 = null;
                        }
                        typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
                        if (typeDescriptor$iv$iv$iv2 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P5");
                            typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv2, null);
                    }
                    anyTypeArr[5] = cachedAnyType$iv$iv5;
                    $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "R");
                    cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
                    if (cachedType$iv$iv == null) {
                        directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
                        if (directConverter == null) {
                            Intrinsics.reifiedOperationMarker(6, "R");
                            zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                            if (zThrowNonReifiedIsIntrospectableError) {
                                Intrinsics.reifiedOperationMarker(6, "R");
                                PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                                pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                            } else {
                                pIntrospectionData = null;
                            }
                            directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
                        }
                        ReturnType returnType = new ReturnType(directConverter);
                        ReturnType it$iv$iv = returnType;
                        Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
                        Intrinsics.reifiedOperationMarker(4, "R");
                        types.put(Object.class, it$iv$iv);
                        cachedType$iv$iv = returnType;
                    }
                    SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.15
                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
                        }
                    });
                    SyncFunctionComponent it = syncFunctionComponent;
                    setFunctionComponent(it);
                    return syncFunctionComponent;
                }
            } catch (Throwable th12) {
                th = th12;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv == null) {
            Result.Companion companion14 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P1");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$17
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    return null;
                }
            };
            objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv6, null);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv8);
        if (cachedAnyType$iv$iv2 == null) {
            Result.Companion companion15 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P2");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$18
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    return null;
                }
            };
            objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv8));
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv5, null);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv9 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv9 = new Pair(orCreateKotlinClass9, false);
        cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv9.getTypesMap().get(key$iv$iv$iv9);
        if (cachedAnyType$iv$iv3 == null) {
            Result.Companion companion16 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P3");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError9 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv9 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError9);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$19
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P3");
                    return null;
                }
            };
            objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv9, kTypeProvider$iv$iv$iv$iv9));
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv4, null);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv10 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv10 = new Pair(orCreateKotlinClass10, false);
        cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv10.getTypesMap().get(key$iv$iv$iv10);
        if (cachedAnyType$iv$iv4 == null) {
            Result.Companion companion17 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P4");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError10 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv10 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError10);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$20
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P4");
                    return null;
                }
            };
            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv10, kTypeProvider$iv$iv$iv$iv10));
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv3, null);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv11 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass11 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv11 = new Pair(orCreateKotlinClass11, false);
        cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv11.getTypesMap().get(key$iv$iv$iv11);
        if (cachedAnyType$iv$iv5 == null) {
            Result.Companion companion18 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P5");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError11 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv11 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError11);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$21
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P5");
                    return null;
                }
            };
            objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv11, kTypeProvider$iv$iv$iv$iv11));
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv2, null);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv5;
        $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError2 = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError2;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType2 = new ReturnType(directConverter);
            ReturnType it$iv$iv2 = returnType2;
            Map<Class<?>, ReturnType> types2 = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types2.put(Object.class, it$iv$iv2);
            cachedType$iv$iv = returnType2;
        }
        SyncFunctionComponent syncFunctionComponent2 = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.15
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
            }
        });
        SyncFunctionComponent it2 = syncFunctionComponent2;
        setFunctionComponent(it2);
        return syncFunctionComponent2;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> SyncFunctionComponent Body(String name, final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        AnyType[] anyTypeArr = new AnyType[7];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$23
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, null);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$24
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, null);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$25
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, null);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$26
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, null);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$27
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, null);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$28
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, null);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv7;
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
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.17
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> SyncFunctionComponent Body(String name, final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Object objM752constructorimpl8;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        Intrinsics.reifiedOperationMarker(4, "P7");
        AnyType[] anyTypeArr = new AnyType[8];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$29
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$30
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl8 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl8 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl8)) {
                objM752constructorimpl8 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl8;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, null);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$31
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, null);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$32
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, null);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$33
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, null);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$34
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, null);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$35
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, null);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv7;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P7");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P7");
        Pair key$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        AnyType cachedAnyType$iv$iv8 = $this$cachedAnyType$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv8);
        if (cachedAnyType$iv$iv8 == null) {
            try {
                Result.Companion companion15 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P7");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.FunctionBuilder$Body$$inlined$toArgsArray$default$36
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P7");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv8));
            } catch (Throwable th15) {
                Result.Companion companion16 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th15));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv8 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv8 == null) {
                Intrinsics.reifiedOperationMarker(6, "P7");
                typeDescriptor$iv$iv$iv8 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv8 = new AnyType(typeDescriptor$iv$iv$iv8, null);
        }
        anyTypeArr[7] = cachedAnyType$iv$iv8;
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
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.FunctionBuilder.Body.19
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6], (P7) objArr[7]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setFunctionComponent(it);
        return syncFunctionComponent;
    }

    public final SyncFunctionComponent build$expo_modules_core_debug() {
        SyncFunctionComponent syncFunctionComponent = this.functionComponent;
        if (syncFunctionComponent != null) {
            return syncFunctionComponent;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
