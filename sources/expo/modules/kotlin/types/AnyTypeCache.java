package expo.modules.kotlin.types;

import android.net.Uri;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.core.arguments.ReadableArguments;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.typedarray.BigInt64Array;
import expo.modules.kotlin.typedarray.BigUint64Array;
import expo.modules.kotlin.typedarray.Float32Array;
import expo.modules.kotlin.typedarray.Float64Array;
import expo.modules.kotlin.typedarray.Int16Array;
import expo.modules.kotlin.typedarray.Int32Array;
import expo.modules.kotlin.typedarray.Int8Array;
import expo.modules.kotlin.typedarray.TypedArray;
import expo.modules.kotlin.typedarray.Uint16Array;
import expo.modules.kotlin.typedarray.Uint32Array;
import expo.modules.kotlin.typedarray.Uint8Array;
import expo.modules.kotlin.typedarray.Uint8ClampedArray;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: AnyTypeCache.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R<\u0010\u0004\u001a\"\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\t0\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lexpo/modules/kotlin/types/AnyTypeCache;", "", "<init>", "()V", "typesMap", "", "Lkotlin/Pair;", "Lkotlin/reflect/KClass;", "", "Lexpo/modules/kotlin/types/AnyType;", "getTypesMap$annotations", "getTypesMap", "()Ljava/util/Map;", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnyTypeCache {
    public static final AnyTypeCache INSTANCE = new AnyTypeCache();
    private static final Map<Pair<KClass<? extends Object>, Boolean>, AnyType> typesMap;

    public static /* synthetic */ void getTypesMap$annotations() {
    }

    private AnyTypeCache() {
    }

    public final Map<Pair<KClass<? extends Object>, Boolean>, AnyType> getTypesMap() {
        return typesMap;
    }

    static {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Object objM752constructorimpl8;
        Object objM752constructorimpl9;
        boolean z;
        Object objM752constructorimpl10;
        Object objM752constructorimpl11;
        Object objM752constructorimpl12;
        Object objM752constructorimpl13;
        Object objM752constructorimpl14;
        Object objM752constructorimpl15;
        Object objM752constructorimpl16;
        Object objM752constructorimpl17;
        Object objM752constructorimpl18;
        Object objM752constructorimpl19;
        Object objM752constructorimpl20;
        Object objM752constructorimpl21;
        Object objM752constructorimpl22;
        Object objM752constructorimpl23;
        Object objM752constructorimpl24;
        Object objM752constructorimpl25;
        Object objM752constructorimpl26;
        Object objM752constructorimpl27;
        Object objM752constructorimpl28;
        Object objM752constructorimpl29;
        Object objM752constructorimpl30;
        Object objM752constructorimpl31;
        Object objM752constructorimpl32;
        Object objM752constructorimpl33;
        Object objM752constructorimpl34;
        Object objM752constructorimpl35;
        Object objM752constructorimpl36;
        Object objM752constructorimpl37;
        Object objM752constructorimpl38;
        Object objM752constructorimpl39;
        Object objM752constructorimpl40;
        Object objM752constructorimpl41;
        Object objM752constructorimpl42;
        Object objM752constructorimpl43;
        Object objM752constructorimpl44;
        Object objM752constructorimpl45;
        Object objM752constructorimpl46;
        Object objM752constructorimpl47;
        Object objM752constructorimpl48;
        Object objM752constructorimpl49;
        Object objM752constructorimpl50;
        Object objM752constructorimpl51;
        Object objM752constructorimpl52;
        Object objM752constructorimpl53;
        Object objM752constructorimpl54;
        Object objM752constructorimpl55;
        Object objM752constructorimpl56;
        Object objM752constructorimpl57;
        Object objM752constructorimpl58;
        Object objM752constructorimpl59;
        Object objM752constructorimpl60;
        Object objM752constructorimpl61;
        Object objM752constructorimpl62;
        Object objM752constructorimpl63;
        Object objM752constructorimpl64;
        Object objM752constructorimpl65;
        Object objM752constructorimpl66;
        Object objM752constructorimpl67;
        Object objM752constructorimpl68;
        Object objM752constructorimpl69;
        Object objM752constructorimpl70;
        Pair[] pairArr = new Pair[70];
        Pair pair = TuplesKt.to(Reflection.getOrCreateKotlinClass(Integer.TYPE), false);
        try {
            Result.Companion companion = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT);
            Function0 kTypeProvider$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$1
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Integer.TYPE);
                }
            };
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
            typeDescriptor$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Integer.TYPE));
        }
        pairArr[0] = TuplesKt.to(pair, new AnyType(typeDescriptor$iv, null, 2, null));
        Pair pair2 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Float.TYPE), false);
        try {
            Result.Companion companion3 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.FLOAT);
            Function0 kTypeProvider$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$2
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Float.TYPE);
                }
            };
            objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv2, kTypeProvider$iv$iv2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
            objM752constructorimpl2 = null;
        }
        TypeDescriptor typeDescriptor$iv2 = (TypeDescriptor) objM752constructorimpl2;
        if (typeDescriptor$iv2 == null) {
            typeDescriptor$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Float.TYPE));
        }
        pairArr[1] = TuplesKt.to(pair2, new AnyType(typeDescriptor$iv2, null, 2, null));
        Pair pair3 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Double.TYPE), false);
        try {
            Result.Companion companion5 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.DOUBLE);
            Function0 kTypeProvider$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$3
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Double.TYPE);
                }
            };
            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv3, kTypeProvider$iv$iv3));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl3)) {
            objM752constructorimpl3 = null;
        }
        TypeDescriptor typeDescriptor$iv3 = (TypeDescriptor) objM752constructorimpl3;
        if (typeDescriptor$iv3 == null) {
            typeDescriptor$iv3 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Double.TYPE));
        }
        pairArr[2] = TuplesKt.to(pair3, new AnyType(typeDescriptor$iv3, null, 2, null));
        Pair pair4 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Long.TYPE), false);
        try {
            Result.Companion companion7 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.LONG);
            Function0 kTypeProvider$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$4
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Long.TYPE);
                }
            };
            objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv4, kTypeProvider$iv$iv4));
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl4)) {
            objM752constructorimpl4 = null;
        }
        TypeDescriptor typeDescriptor$iv4 = (TypeDescriptor) objM752constructorimpl4;
        if (typeDescriptor$iv4 == null) {
            typeDescriptor$iv4 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Long.TYPE));
        }
        pairArr[3] = TuplesKt.to(pair4, new AnyType(typeDescriptor$iv4, null, 2, null));
        Pair pair5 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Boolean.TYPE), false);
        try {
            Result.Companion companion9 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.BOOLEAN);
            Function0 kTypeProvider$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$5
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Boolean.TYPE);
                }
            };
            objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv5, kTypeProvider$iv$iv5));
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.INSTANCE;
            objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th5));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl5)) {
            objM752constructorimpl5 = null;
        }
        TypeDescriptor typeDescriptor$iv5 = (TypeDescriptor) objM752constructorimpl5;
        if (typeDescriptor$iv5 == null) {
            typeDescriptor$iv5 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Boolean.TYPE));
        }
        pairArr[4] = TuplesKt.to(pair5, new AnyType(typeDescriptor$iv5, null, 2, null));
        Pair pair6 = TuplesKt.to(Reflection.getOrCreateKotlinClass(String.class), false);
        try {
            Result.Companion companion11 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
            Function0 kTypeProvider$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$6
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(String.class);
                }
            };
            objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv6, kTypeProvider$iv$iv6));
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.INSTANCE;
            objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl6)) {
            objM752constructorimpl6 = null;
        }
        TypeDescriptor typeDescriptor$iv6 = (TypeDescriptor) objM752constructorimpl6;
        if (typeDescriptor$iv6 == null) {
            typeDescriptor$iv6 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
        }
        pairArr[5] = TuplesKt.to(pair6, new AnyType(typeDescriptor$iv6, null, 2, null));
        Pair pair7 = TuplesKt.to(Reflection.getOrCreateKotlinClass(byte[].class), false);
        try {
            Result.Companion companion13 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(byte[].class, false, null));
            Function0 kTypeProvider$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$7
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(byte[].class);
                }
            };
            objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv7, kTypeProvider$iv$iv7));
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.INSTANCE;
            objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th7));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl7)) {
            objM752constructorimpl7 = null;
        }
        TypeDescriptor typeDescriptor$iv7 = (TypeDescriptor) objM752constructorimpl7;
        if (typeDescriptor$iv7 == null) {
            typeDescriptor$iv7 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(byte[].class));
        }
        pairArr[6] = TuplesKt.to(pair7, new AnyType(typeDescriptor$iv7, null, 2, null));
        Pair pair8 = TuplesKt.to(Reflection.getOrCreateKotlinClass(long[].class), false);
        try {
            Result.Companion companion15 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv8 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(long[].class, false, null));
            Function0 kTypeProvider$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$8
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(long[].class);
                }
            };
            objM752constructorimpl8 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv8, kTypeProvider$iv$iv8));
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.INSTANCE;
            objM752constructorimpl8 = Result.m752constructorimpl(ResultKt.createFailure(th8));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl8)) {
            objM752constructorimpl8 = null;
        }
        TypeDescriptor typeDescriptor$iv8 = (TypeDescriptor) objM752constructorimpl8;
        if (typeDescriptor$iv8 == null) {
            typeDescriptor$iv8 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(long[].class));
        }
        pairArr[7] = TuplesKt.to(pair8, new AnyType(typeDescriptor$iv8, null, 2, null));
        Pair pair9 = TuplesKt.to(Reflection.getOrCreateKotlinClass(int[].class), false);
        try {
            Result.Companion companion17 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv9 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(int[].class, false, null));
            Function0 kTypeProvider$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$9
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(int[].class);
                }
            };
            objM752constructorimpl9 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv9, kTypeProvider$iv$iv9));
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.INSTANCE;
            objM752constructorimpl9 = Result.m752constructorimpl(ResultKt.createFailure(th9));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl9)) {
            objM752constructorimpl9 = null;
        }
        TypeDescriptor typeDescriptor$iv9 = (TypeDescriptor) objM752constructorimpl9;
        if (typeDescriptor$iv9 == null) {
            typeDescriptor$iv9 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(int[].class));
        }
        pairArr[8] = TuplesKt.to(pair9, new AnyType(typeDescriptor$iv9, null, 2, null));
        Pair pair10 = TuplesKt.to(Reflection.getOrCreateKotlinClass(boolean[].class), false);
        try {
            Result.Companion companion19 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv10 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(boolean[].class, false, null));
            Function0 kTypeProvider$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$10
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(boolean[].class);
                }
            };
            z = true;
            try {
                objM752constructorimpl10 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv10, kTypeProvider$iv$iv10));
            } catch (Throwable th10) {
                th = th10;
                Result.Companion companion20 = Result.INSTANCE;
                objM752constructorimpl10 = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th11) {
            th = th11;
            z = true;
        }
        if (Result.m758isFailureimpl(objM752constructorimpl10)) {
            objM752constructorimpl10 = null;
        }
        TypeDescriptor typeDescriptor$iv10 = (TypeDescriptor) objM752constructorimpl10;
        if (typeDescriptor$iv10 == null) {
            typeDescriptor$iv10 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(boolean[].class));
        }
        pairArr[9] = TuplesKt.to(pair10, new AnyType(typeDescriptor$iv10, null, 2, null));
        Pair pair11 = TuplesKt.to(Reflection.getOrCreateKotlinClass(float[].class), false);
        try {
            Result.Companion companion21 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv11 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(float[].class, false, null));
            Function0 kTypeProvider$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$11
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(float[].class);
                }
            };
            objM752constructorimpl11 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv11, kTypeProvider$iv$iv11));
        } catch (Throwable th12) {
            Result.Companion companion22 = Result.INSTANCE;
            objM752constructorimpl11 = Result.m752constructorimpl(ResultKt.createFailure(th12));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl11)) {
            objM752constructorimpl11 = null;
        }
        TypeDescriptor typeDescriptor$iv11 = (TypeDescriptor) objM752constructorimpl11;
        if (typeDescriptor$iv11 == null) {
            typeDescriptor$iv11 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(float[].class));
        }
        pairArr[10] = TuplesKt.to(pair11, new AnyType(typeDescriptor$iv11, null, 2, null));
        Pair pair12 = TuplesKt.to(Reflection.getOrCreateKotlinClass(double[].class), false);
        try {
            Result.Companion companion23 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv12 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(double[].class, false, null));
            Function0 kTypeProvider$iv$iv12 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$12
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(double[].class);
                }
            };
            objM752constructorimpl12 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv12, kTypeProvider$iv$iv12));
        } catch (Throwable th13) {
            Result.Companion companion24 = Result.INSTANCE;
            objM752constructorimpl12 = Result.m752constructorimpl(ResultKt.createFailure(th13));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl12)) {
            objM752constructorimpl12 = null;
        }
        TypeDescriptor typeDescriptor$iv12 = (TypeDescriptor) objM752constructorimpl12;
        if (typeDescriptor$iv12 == null) {
            typeDescriptor$iv12 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(double[].class));
        }
        pairArr[11] = TuplesKt.to(pair12, new AnyType(typeDescriptor$iv12, null, 2, null));
        Pair pair13 = TuplesKt.to(Reflection.getOrCreateKotlinClass(JavaScriptValue.class), false);
        try {
            Result.Companion companion25 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv13 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(JavaScriptValue.class, false, null));
            Function0 kTypeProvider$iv$iv13 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$13
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(JavaScriptValue.class);
                }
            };
            objM752constructorimpl13 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv13, kTypeProvider$iv$iv13));
        } catch (Throwable th14) {
            Result.Companion companion26 = Result.INSTANCE;
            objM752constructorimpl13 = Result.m752constructorimpl(ResultKt.createFailure(th14));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl13)) {
            objM752constructorimpl13 = null;
        }
        TypeDescriptor typeDescriptor$iv13 = (TypeDescriptor) objM752constructorimpl13;
        if (typeDescriptor$iv13 == null) {
            typeDescriptor$iv13 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(JavaScriptValue.class));
        }
        pairArr[12] = TuplesKt.to(pair13, new AnyType(typeDescriptor$iv13, null, 2, null));
        Pair pair14 = TuplesKt.to(Reflection.getOrCreateKotlinClass(JavaScriptObject.class), false);
        try {
            Result.Companion companion27 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv14 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(JavaScriptObject.class, false, null));
            Function0 kTypeProvider$iv$iv14 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$14
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(JavaScriptObject.class);
                }
            };
            objM752constructorimpl14 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv14, kTypeProvider$iv$iv14));
        } catch (Throwable th15) {
            Result.Companion companion28 = Result.INSTANCE;
            objM752constructorimpl14 = Result.m752constructorimpl(ResultKt.createFailure(th15));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl14)) {
            objM752constructorimpl14 = null;
        }
        TypeDescriptor typeDescriptor$iv14 = (TypeDescriptor) objM752constructorimpl14;
        if (typeDescriptor$iv14 == null) {
            typeDescriptor$iv14 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(JavaScriptObject.class));
        }
        pairArr[13] = TuplesKt.to(pair14, new AnyType(typeDescriptor$iv14, null, 2, null));
        Pair pair15 = TuplesKt.to(Reflection.getOrCreateKotlinClass(TypedArray.class), false);
        try {
            Result.Companion companion29 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv15 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(TypedArray.class, false, null));
            Function0 kTypeProvider$iv$iv15 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$15
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(TypedArray.class);
                }
            };
            objM752constructorimpl15 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv15, kTypeProvider$iv$iv15));
        } catch (Throwable th16) {
            Result.Companion companion30 = Result.INSTANCE;
            objM752constructorimpl15 = Result.m752constructorimpl(ResultKt.createFailure(th16));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl15)) {
            objM752constructorimpl15 = null;
        }
        TypeDescriptor typeDescriptor$iv15 = (TypeDescriptor) objM752constructorimpl15;
        if (typeDescriptor$iv15 == null) {
            typeDescriptor$iv15 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(TypedArray.class));
        }
        pairArr[14] = TuplesKt.to(pair15, new AnyType(typeDescriptor$iv15, null, 2, null));
        Pair pair16 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Int8Array.class), false);
        try {
            Result.Companion companion31 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv16 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Int8Array.class, false, null));
            Function0 kTypeProvider$iv$iv16 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$16
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Int8Array.class);
                }
            };
            objM752constructorimpl16 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv16, kTypeProvider$iv$iv16));
        } catch (Throwable th17) {
            Result.Companion companion32 = Result.INSTANCE;
            objM752constructorimpl16 = Result.m752constructorimpl(ResultKt.createFailure(th17));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl16)) {
            objM752constructorimpl16 = null;
        }
        TypeDescriptor typeDescriptor$iv16 = (TypeDescriptor) objM752constructorimpl16;
        if (typeDescriptor$iv16 == null) {
            typeDescriptor$iv16 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Int8Array.class));
        }
        pairArr[15] = TuplesKt.to(pair16, new AnyType(typeDescriptor$iv16, null, 2, null));
        Pair pair17 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Int16Array.class), false);
        try {
            Result.Companion companion33 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv17 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Int16Array.class, false, null));
            Function0 kTypeProvider$iv$iv17 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$17
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Int16Array.class);
                }
            };
            objM752constructorimpl17 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv17, kTypeProvider$iv$iv17));
        } catch (Throwable th18) {
            Result.Companion companion34 = Result.INSTANCE;
            objM752constructorimpl17 = Result.m752constructorimpl(ResultKt.createFailure(th18));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl17)) {
            objM752constructorimpl17 = null;
        }
        TypeDescriptor typeDescriptor$iv17 = (TypeDescriptor) objM752constructorimpl17;
        if (typeDescriptor$iv17 == null) {
            typeDescriptor$iv17 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Int16Array.class));
        }
        pairArr[16] = TuplesKt.to(pair17, new AnyType(typeDescriptor$iv17, null, 2, null));
        Pair pair18 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Int32Array.class), false);
        try {
            Result.Companion companion35 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv18 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Int32Array.class, false, null));
            Function0 kTypeProvider$iv$iv18 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$18
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Int32Array.class);
                }
            };
            objM752constructorimpl18 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv18, kTypeProvider$iv$iv18));
        } catch (Throwable th19) {
            Result.Companion companion36 = Result.INSTANCE;
            objM752constructorimpl18 = Result.m752constructorimpl(ResultKt.createFailure(th19));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl18)) {
            objM752constructorimpl18 = null;
        }
        TypeDescriptor typeDescriptor$iv18 = (TypeDescriptor) objM752constructorimpl18;
        if (typeDescriptor$iv18 == null) {
            typeDescriptor$iv18 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Int32Array.class));
        }
        pairArr[17] = TuplesKt.to(pair18, new AnyType(typeDescriptor$iv18, null, 2, null));
        Pair pair19 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint8Array.class), false);
        try {
            Result.Companion companion37 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv19 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint8Array.class, false, null));
            Function0 kTypeProvider$iv$iv19 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$19
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Uint8Array.class);
                }
            };
            objM752constructorimpl19 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv19, kTypeProvider$iv$iv19));
        } catch (Throwable th20) {
            Result.Companion companion38 = Result.INSTANCE;
            objM752constructorimpl19 = Result.m752constructorimpl(ResultKt.createFailure(th20));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl19)) {
            objM752constructorimpl19 = null;
        }
        TypeDescriptor typeDescriptor$iv19 = (TypeDescriptor) objM752constructorimpl19;
        if (typeDescriptor$iv19 == null) {
            typeDescriptor$iv19 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uint8Array.class));
        }
        pairArr[18] = TuplesKt.to(pair19, new AnyType(typeDescriptor$iv19, null, 2, null));
        Pair pair20 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint8ClampedArray.class), false);
        try {
            Result.Companion companion39 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv20 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint8ClampedArray.class, false, null));
            Function0 kTypeProvider$iv$iv20 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$20
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Uint8ClampedArray.class);
                }
            };
            objM752constructorimpl20 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv20, kTypeProvider$iv$iv20));
        } catch (Throwable th21) {
            Result.Companion companion40 = Result.INSTANCE;
            objM752constructorimpl20 = Result.m752constructorimpl(ResultKt.createFailure(th21));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl20)) {
            objM752constructorimpl20 = null;
        }
        TypeDescriptor typeDescriptor$iv20 = (TypeDescriptor) objM752constructorimpl20;
        if (typeDescriptor$iv20 == null) {
            typeDescriptor$iv20 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uint8ClampedArray.class));
        }
        pairArr[19] = TuplesKt.to(pair20, new AnyType(typeDescriptor$iv20, null, 2, null));
        Pair pair21 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint16Array.class), false);
        try {
            Result.Companion companion41 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv21 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint16Array.class, false, null));
            Function0 kTypeProvider$iv$iv21 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$21
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Uint16Array.class);
                }
            };
            objM752constructorimpl21 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv21, kTypeProvider$iv$iv21));
        } catch (Throwable th22) {
            Result.Companion companion42 = Result.INSTANCE;
            objM752constructorimpl21 = Result.m752constructorimpl(ResultKt.createFailure(th22));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl21)) {
            objM752constructorimpl21 = null;
        }
        TypeDescriptor typeDescriptor$iv21 = (TypeDescriptor) objM752constructorimpl21;
        if (typeDescriptor$iv21 == null) {
            typeDescriptor$iv21 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uint16Array.class));
        }
        pairArr[20] = TuplesKt.to(pair21, new AnyType(typeDescriptor$iv21, null, 2, null));
        Pair pair22 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint32Array.class), false);
        try {
            Result.Companion companion43 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv22 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint32Array.class, false, null));
            Function0 kTypeProvider$iv$iv22 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$22
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Uint32Array.class);
                }
            };
            objM752constructorimpl22 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv22, kTypeProvider$iv$iv22));
        } catch (Throwable th23) {
            Result.Companion companion44 = Result.INSTANCE;
            objM752constructorimpl22 = Result.m752constructorimpl(ResultKt.createFailure(th23));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl22)) {
            objM752constructorimpl22 = null;
        }
        TypeDescriptor typeDescriptor$iv22 = (TypeDescriptor) objM752constructorimpl22;
        if (typeDescriptor$iv22 == null) {
            typeDescriptor$iv22 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uint32Array.class));
        }
        pairArr[21] = TuplesKt.to(pair22, new AnyType(typeDescriptor$iv22, null, 2, null));
        Pair pair23 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Float32Array.class), false);
        try {
            Result.Companion companion45 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv23 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Float32Array.class, false, null));
            Function0 kTypeProvider$iv$iv23 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$23
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Float32Array.class);
                }
            };
            objM752constructorimpl23 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv23, kTypeProvider$iv$iv23));
        } catch (Throwable th24) {
            Result.Companion companion46 = Result.INSTANCE;
            objM752constructorimpl23 = Result.m752constructorimpl(ResultKt.createFailure(th24));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl23)) {
            objM752constructorimpl23 = null;
        }
        TypeDescriptor typeDescriptor$iv23 = (TypeDescriptor) objM752constructorimpl23;
        if (typeDescriptor$iv23 == null) {
            typeDescriptor$iv23 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Float32Array.class));
        }
        pairArr[22] = TuplesKt.to(pair23, new AnyType(typeDescriptor$iv23, null, 2, null));
        Pair pair24 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Float64Array.class), false);
        try {
            Result.Companion companion47 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv24 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Float64Array.class, false, null));
            Function0 kTypeProvider$iv$iv24 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$24
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Float64Array.class);
                }
            };
            objM752constructorimpl24 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv24, kTypeProvider$iv$iv24));
        } catch (Throwable th25) {
            Result.Companion companion48 = Result.INSTANCE;
            objM752constructorimpl24 = Result.m752constructorimpl(ResultKt.createFailure(th25));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl24)) {
            objM752constructorimpl24 = null;
        }
        TypeDescriptor typeDescriptor$iv24 = (TypeDescriptor) objM752constructorimpl24;
        if (typeDescriptor$iv24 == null) {
            typeDescriptor$iv24 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Float64Array.class));
        }
        pairArr[23] = TuplesKt.to(pair24, new AnyType(typeDescriptor$iv24, null, 2, null));
        Pair pair25 = TuplesKt.to(Reflection.getOrCreateKotlinClass(BigInt64Array.class), false);
        try {
            Result.Companion companion49 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv25 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(BigInt64Array.class, false, null));
            Function0 kTypeProvider$iv$iv25 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$25
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(BigInt64Array.class);
                }
            };
            objM752constructorimpl25 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv25, kTypeProvider$iv$iv25));
        } catch (Throwable th26) {
            Result.Companion companion50 = Result.INSTANCE;
            objM752constructorimpl25 = Result.m752constructorimpl(ResultKt.createFailure(th26));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl25)) {
            objM752constructorimpl25 = null;
        }
        TypeDescriptor typeDescriptor$iv25 = (TypeDescriptor) objM752constructorimpl25;
        if (typeDescriptor$iv25 == null) {
            typeDescriptor$iv25 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(BigInt64Array.class));
        }
        pairArr[24] = TuplesKt.to(pair25, new AnyType(typeDescriptor$iv25, null, 2, null));
        Pair pair26 = TuplesKt.to(Reflection.getOrCreateKotlinClass(BigUint64Array.class), false);
        try {
            Result.Companion companion51 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv26 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(BigUint64Array.class, false, null));
            Function0 kTypeProvider$iv$iv26 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$26
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(BigUint64Array.class);
                }
            };
            objM752constructorimpl26 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv26, kTypeProvider$iv$iv26));
        } catch (Throwable th27) {
            Result.Companion companion52 = Result.INSTANCE;
            objM752constructorimpl26 = Result.m752constructorimpl(ResultKt.createFailure(th27));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl26)) {
            objM752constructorimpl26 = null;
        }
        TypeDescriptor typeDescriptor$iv26 = (TypeDescriptor) objM752constructorimpl26;
        if (typeDescriptor$iv26 == null) {
            typeDescriptor$iv26 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(BigUint64Array.class));
        }
        pairArr[25] = TuplesKt.to(pair26, new AnyType(typeDescriptor$iv26, null, 2, null));
        Pair pair27 = TuplesKt.to(Reflection.getOrCreateKotlinClass(ReadableArray.class), false);
        try {
            Result.Companion companion53 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv27 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableArray.class, false, null));
            Function0 kTypeProvider$iv$iv27 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$27
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(ReadableArray.class);
                }
            };
            objM752constructorimpl27 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv27, kTypeProvider$iv$iv27));
        } catch (Throwable th28) {
            Result.Companion companion54 = Result.INSTANCE;
            objM752constructorimpl27 = Result.m752constructorimpl(ResultKt.createFailure(th28));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl27)) {
            objM752constructorimpl27 = null;
        }
        TypeDescriptor typeDescriptor$iv27 = (TypeDescriptor) objM752constructorimpl27;
        if (typeDescriptor$iv27 == null) {
            typeDescriptor$iv27 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ReadableArray.class));
        }
        pairArr[26] = TuplesKt.to(pair27, new AnyType(typeDescriptor$iv27, null, 2, null));
        Pair pair28 = TuplesKt.to(Reflection.getOrCreateKotlinClass(ReadableMap.class), false);
        try {
            Result.Companion companion55 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv28 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableMap.class, false, null));
            Function0 kTypeProvider$iv$iv28 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$28
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(ReadableMap.class);
                }
            };
            objM752constructorimpl28 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv28, kTypeProvider$iv$iv28));
        } catch (Throwable th29) {
            Result.Companion companion56 = Result.INSTANCE;
            objM752constructorimpl28 = Result.m752constructorimpl(ResultKt.createFailure(th29));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl28)) {
            objM752constructorimpl28 = null;
        }
        TypeDescriptor typeDescriptor$iv28 = (TypeDescriptor) objM752constructorimpl28;
        if (typeDescriptor$iv28 == null) {
            typeDescriptor$iv28 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ReadableMap.class));
        }
        pairArr[27] = TuplesKt.to(pair28, new AnyType(typeDescriptor$iv28, null, 2, null));
        Pair pair29 = TuplesKt.to(Reflection.getOrCreateKotlinClass(URL.class), false);
        try {
            Result.Companion companion57 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv29 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URL.class, false, null));
            Function0 kTypeProvider$iv$iv29 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$29
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(URL.class);
                }
            };
            objM752constructorimpl29 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv29, kTypeProvider$iv$iv29));
        } catch (Throwable th30) {
            Result.Companion companion58 = Result.INSTANCE;
            objM752constructorimpl29 = Result.m752constructorimpl(ResultKt.createFailure(th30));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl29)) {
            objM752constructorimpl29 = null;
        }
        TypeDescriptor typeDescriptor$iv29 = (TypeDescriptor) objM752constructorimpl29;
        if (typeDescriptor$iv29 == null) {
            typeDescriptor$iv29 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(URL.class));
        }
        pairArr[28] = TuplesKt.to(pair29, new AnyType(typeDescriptor$iv29, null, 2, null));
        Pair pair30 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uri.class), false);
        try {
            Result.Companion companion59 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv30 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uri.class, false, null));
            Function0 kTypeProvider$iv$iv30 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$30
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Uri.class);
                }
            };
            objM752constructorimpl30 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv30, kTypeProvider$iv$iv30));
        } catch (Throwable th31) {
            Result.Companion companion60 = Result.INSTANCE;
            objM752constructorimpl30 = Result.m752constructorimpl(ResultKt.createFailure(th31));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl30)) {
            objM752constructorimpl30 = null;
        }
        TypeDescriptor typeDescriptor$iv30 = (TypeDescriptor) objM752constructorimpl30;
        if (typeDescriptor$iv30 == null) {
            typeDescriptor$iv30 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uri.class));
        }
        pairArr[29] = TuplesKt.to(pair30, new AnyType(typeDescriptor$iv30, null, 2, null));
        Pair pair31 = TuplesKt.to(Reflection.getOrCreateKotlinClass(URI.class), false);
        try {
            Result.Companion companion61 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv31 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URI.class, false, null));
            Function0 kTypeProvider$iv$iv31 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$31
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(URI.class);
                }
            };
            objM752constructorimpl31 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv31, kTypeProvider$iv$iv31));
        } catch (Throwable th32) {
            Result.Companion companion62 = Result.INSTANCE;
            objM752constructorimpl31 = Result.m752constructorimpl(ResultKt.createFailure(th32));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl31)) {
            objM752constructorimpl31 = null;
        }
        TypeDescriptor typeDescriptor$iv31 = (TypeDescriptor) objM752constructorimpl31;
        if (typeDescriptor$iv31 == null) {
            typeDescriptor$iv31 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(URI.class));
        }
        pairArr[30] = TuplesKt.to(pair31, new AnyType(typeDescriptor$iv31, null, 2, null));
        Pair pair32 = TuplesKt.to(Reflection.getOrCreateKotlinClass(File.class), false);
        try {
            Result.Companion companion63 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv32 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(File.class, false, null));
            Function0 kTypeProvider$iv$iv32 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$32
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(File.class);
                }
            };
            objM752constructorimpl32 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv32, kTypeProvider$iv$iv32));
        } catch (Throwable th33) {
            Result.Companion companion64 = Result.INSTANCE;
            objM752constructorimpl32 = Result.m752constructorimpl(ResultKt.createFailure(th33));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl32)) {
            objM752constructorimpl32 = null;
        }
        TypeDescriptor typeDescriptor$iv32 = (TypeDescriptor) objM752constructorimpl32;
        if (typeDescriptor$iv32 == null) {
            typeDescriptor$iv32 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(File.class));
        }
        pairArr[31] = TuplesKt.to(pair32, new AnyType(typeDescriptor$iv32, null, 2, null));
        Pair pair33 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Object.class), false);
        try {
            Result.Companion companion65 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv33 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Object.class, false, null));
            Function0 kTypeProvider$iv$iv33 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$33
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Object.class);
                }
            };
            objM752constructorimpl33 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv33, kTypeProvider$iv$iv33));
        } catch (Throwable th34) {
            Result.Companion companion66 = Result.INSTANCE;
            objM752constructorimpl33 = Result.m752constructorimpl(ResultKt.createFailure(th34));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl33)) {
            objM752constructorimpl33 = null;
        }
        TypeDescriptor typeDescriptor$iv33 = (TypeDescriptor) objM752constructorimpl33;
        if (typeDescriptor$iv33 == null) {
            typeDescriptor$iv33 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Object.class));
        }
        pairArr[32] = TuplesKt.to(pair33, new AnyType(typeDescriptor$iv33, null, 2, null));
        Pair pair34 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Unit.class), false);
        try {
            Result.Companion companion67 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv34 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Unit.class, false, null));
            Function0 kTypeProvider$iv$iv34 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$34
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(Unit.class);
                }
            };
            objM752constructorimpl34 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv34, kTypeProvider$iv$iv34));
        } catch (Throwable th35) {
            Result.Companion companion68 = Result.INSTANCE;
            objM752constructorimpl34 = Result.m752constructorimpl(ResultKt.createFailure(th35));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl34)) {
            objM752constructorimpl34 = null;
        }
        TypeDescriptor typeDescriptor$iv34 = (TypeDescriptor) objM752constructorimpl34;
        if (typeDescriptor$iv34 == null) {
            typeDescriptor$iv34 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Unit.class));
        }
        pairArr[33] = TuplesKt.to(pair34, new AnyType(typeDescriptor$iv34, null, 2, null));
        Pair pair35 = TuplesKt.to(Reflection.getOrCreateKotlinClass(ReadableArguments.class), false);
        try {
            Result.Companion companion69 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv35 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableArguments.class, false, null));
            Function0 kTypeProvider$iv$iv35 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$35
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(ReadableArguments.class);
                }
            };
            objM752constructorimpl35 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv35, kTypeProvider$iv$iv35));
        } catch (Throwable th36) {
            Result.Companion companion70 = Result.INSTANCE;
            objM752constructorimpl35 = Result.m752constructorimpl(ResultKt.createFailure(th36));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl35)) {
            objM752constructorimpl35 = null;
        }
        TypeDescriptor typeDescriptor$iv35 = (TypeDescriptor) objM752constructorimpl35;
        if (typeDescriptor$iv35 == null) {
            typeDescriptor$iv35 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ReadableArguments.class));
        }
        pairArr[34] = TuplesKt.to(pair35, new AnyType(typeDescriptor$iv35, null, 2, null));
        Pair pair36 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Integer.TYPE), Boolean.valueOf(z));
        try {
            Result.Companion companion71 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv36 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT_NULLABLE);
            Function0 kTypeProvider$iv$iv36 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$36
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Integer.class);
                }
            };
            objM752constructorimpl36 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv36, kTypeProvider$iv$iv36));
        } catch (Throwable th37) {
            Result.Companion companion72 = Result.INSTANCE;
            objM752constructorimpl36 = Result.m752constructorimpl(ResultKt.createFailure(th37));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl36)) {
            objM752constructorimpl36 = null;
        }
        TypeDescriptor typeDescriptor$iv36 = (TypeDescriptor) objM752constructorimpl36;
        if (typeDescriptor$iv36 == null) {
            typeDescriptor$iv36 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Integer.class));
        }
        pairArr[35] = TuplesKt.to(pair36, new AnyType(typeDescriptor$iv36, null, 2, null));
        Pair pair37 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Float.TYPE), Boolean.valueOf(z));
        try {
            Result.Companion companion73 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv37 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.FLOAT_NULLABLE);
            Function0 kTypeProvider$iv$iv37 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$37
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Float.class);
                }
            };
            objM752constructorimpl37 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv37, kTypeProvider$iv$iv37));
        } catch (Throwable th38) {
            Result.Companion companion74 = Result.INSTANCE;
            objM752constructorimpl37 = Result.m752constructorimpl(ResultKt.createFailure(th38));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl37)) {
            objM752constructorimpl37 = null;
        }
        TypeDescriptor typeDescriptor$iv37 = (TypeDescriptor) objM752constructorimpl37;
        if (typeDescriptor$iv37 == null) {
            typeDescriptor$iv37 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Float.class));
        }
        pairArr[36] = TuplesKt.to(pair37, new AnyType(typeDescriptor$iv37, null, 2, null));
        Pair pair38 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Double.TYPE), Boolean.valueOf(z));
        try {
            Result.Companion companion75 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv38 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.DOUBLE_NULLABLE);
            Function0 kTypeProvider$iv$iv38 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$38
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Double.class);
                }
            };
            objM752constructorimpl38 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv38, kTypeProvider$iv$iv38));
        } catch (Throwable th39) {
            Result.Companion companion76 = Result.INSTANCE;
            objM752constructorimpl38 = Result.m752constructorimpl(ResultKt.createFailure(th39));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl38)) {
            objM752constructorimpl38 = null;
        }
        TypeDescriptor typeDescriptor$iv38 = (TypeDescriptor) objM752constructorimpl38;
        if (typeDescriptor$iv38 == null) {
            typeDescriptor$iv38 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Double.class));
        }
        pairArr[37] = TuplesKt.to(pair38, new AnyType(typeDescriptor$iv38, null, 2, null));
        Pair pair39 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Long.TYPE), Boolean.valueOf(z));
        try {
            Result.Companion companion77 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv39 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.LONG_NULLABLE);
            Function0 kTypeProvider$iv$iv39 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$39
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Long.class);
                }
            };
            objM752constructorimpl39 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv39, kTypeProvider$iv$iv39));
        } catch (Throwable th40) {
            Result.Companion companion78 = Result.INSTANCE;
            objM752constructorimpl39 = Result.m752constructorimpl(ResultKt.createFailure(th40));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl39)) {
            objM752constructorimpl39 = null;
        }
        TypeDescriptor typeDescriptor$iv39 = (TypeDescriptor) objM752constructorimpl39;
        if (typeDescriptor$iv39 == null) {
            typeDescriptor$iv39 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Long.class));
        }
        pairArr[38] = TuplesKt.to(pair39, new AnyType(typeDescriptor$iv39, null, 2, null));
        Pair pair40 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Boolean.TYPE), Boolean.valueOf(z));
        try {
            Result.Companion companion79 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv40 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.BOOLEAN_NULLABLE);
            Function0 kTypeProvider$iv$iv40 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$40
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Boolean.class);
                }
            };
            objM752constructorimpl40 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv40, kTypeProvider$iv$iv40));
        } catch (Throwable th41) {
            Result.Companion companion80 = Result.INSTANCE;
            objM752constructorimpl40 = Result.m752constructorimpl(ResultKt.createFailure(th41));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl40)) {
            objM752constructorimpl40 = null;
        }
        TypeDescriptor typeDescriptor$iv40 = (TypeDescriptor) objM752constructorimpl40;
        if (typeDescriptor$iv40 == null) {
            typeDescriptor$iv40 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Boolean.class));
        }
        pairArr[39] = TuplesKt.to(pair40, new AnyType(typeDescriptor$iv40, null, 2, null));
        Pair pair41 = TuplesKt.to(Reflection.getOrCreateKotlinClass(String.class), Boolean.valueOf(z));
        try {
            Result.Companion companion81 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv41 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE);
            Function0 kTypeProvider$iv$iv41 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$41
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(String.class);
                }
            };
            objM752constructorimpl41 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv41, kTypeProvider$iv$iv41));
        } catch (Throwable th42) {
            Result.Companion companion82 = Result.INSTANCE;
            objM752constructorimpl41 = Result.m752constructorimpl(ResultKt.createFailure(th42));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl41)) {
            objM752constructorimpl41 = null;
        }
        TypeDescriptor typeDescriptor$iv41 = (TypeDescriptor) objM752constructorimpl41;
        if (typeDescriptor$iv41 == null) {
            typeDescriptor$iv41 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
        }
        pairArr[40] = TuplesKt.to(pair41, new AnyType(typeDescriptor$iv41, null, 2, null));
        Pair pair42 = TuplesKt.to(Reflection.getOrCreateKotlinClass(byte[].class), Boolean.valueOf(z));
        try {
            Result.Companion companion83 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv42 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(byte[].class, z, null));
            Function0 kTypeProvider$iv$iv42 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$42
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(byte[].class);
                }
            };
            objM752constructorimpl42 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv42, kTypeProvider$iv$iv42));
        } catch (Throwable th43) {
            Result.Companion companion84 = Result.INSTANCE;
            objM752constructorimpl42 = Result.m752constructorimpl(ResultKt.createFailure(th43));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl42)) {
            objM752constructorimpl42 = null;
        }
        TypeDescriptor typeDescriptor$iv42 = (TypeDescriptor) objM752constructorimpl42;
        if (typeDescriptor$iv42 == null) {
            typeDescriptor$iv42 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(byte[].class));
        }
        pairArr[41] = TuplesKt.to(pair42, new AnyType(typeDescriptor$iv42, null, 2, null));
        Pair pair43 = TuplesKt.to(Reflection.getOrCreateKotlinClass(long[].class), true);
        try {
            Result.Companion companion85 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv43 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(long[].class, true, null));
            Function0 kTypeProvider$iv$iv43 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$43
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(long[].class);
                }
            };
            objM752constructorimpl43 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv43, kTypeProvider$iv$iv43));
        } catch (Throwable th44) {
            Result.Companion companion86 = Result.INSTANCE;
            objM752constructorimpl43 = Result.m752constructorimpl(ResultKt.createFailure(th44));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl43)) {
            objM752constructorimpl43 = null;
        }
        TypeDescriptor typeDescriptor$iv43 = (TypeDescriptor) objM752constructorimpl43;
        if (typeDescriptor$iv43 == null) {
            typeDescriptor$iv43 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(long[].class));
        }
        pairArr[42] = TuplesKt.to(pair43, new AnyType(typeDescriptor$iv43, null, 2, null));
        Pair pair44 = TuplesKt.to(Reflection.getOrCreateKotlinClass(int[].class), true);
        try {
            Result.Companion companion87 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv44 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(int[].class, true, null));
            Function0 kTypeProvider$iv$iv44 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$44
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(int[].class);
                }
            };
            objM752constructorimpl44 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv44, kTypeProvider$iv$iv44));
        } catch (Throwable th45) {
            Result.Companion companion88 = Result.INSTANCE;
            objM752constructorimpl44 = Result.m752constructorimpl(ResultKt.createFailure(th45));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl44)) {
            objM752constructorimpl44 = null;
        }
        TypeDescriptor typeDescriptor$iv44 = (TypeDescriptor) objM752constructorimpl44;
        if (typeDescriptor$iv44 == null) {
            typeDescriptor$iv44 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(int[].class));
        }
        pairArr[43] = TuplesKt.to(pair44, new AnyType(typeDescriptor$iv44, null, 2, null));
        Pair pair45 = TuplesKt.to(Reflection.getOrCreateKotlinClass(boolean[].class), true);
        try {
            Result.Companion companion89 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv45 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(boolean[].class, true, null));
            Function0 kTypeProvider$iv$iv45 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$45
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(boolean[].class);
                }
            };
            objM752constructorimpl45 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv45, kTypeProvider$iv$iv45));
        } catch (Throwable th46) {
            Result.Companion companion90 = Result.INSTANCE;
            objM752constructorimpl45 = Result.m752constructorimpl(ResultKt.createFailure(th46));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl45)) {
            objM752constructorimpl45 = null;
        }
        TypeDescriptor typeDescriptor$iv45 = (TypeDescriptor) objM752constructorimpl45;
        if (typeDescriptor$iv45 == null) {
            typeDescriptor$iv45 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(boolean[].class));
        }
        pairArr[44] = TuplesKt.to(pair45, new AnyType(typeDescriptor$iv45, null, 2, null));
        Pair pair46 = TuplesKt.to(Reflection.getOrCreateKotlinClass(float[].class), true);
        try {
            Result.Companion companion91 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv46 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(float[].class, true, null));
            Function0 kTypeProvider$iv$iv46 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$46
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(float[].class);
                }
            };
            objM752constructorimpl46 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv46, kTypeProvider$iv$iv46));
        } catch (Throwable th47) {
            Result.Companion companion92 = Result.INSTANCE;
            objM752constructorimpl46 = Result.m752constructorimpl(ResultKt.createFailure(th47));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl46)) {
            objM752constructorimpl46 = null;
        }
        TypeDescriptor typeDescriptor$iv46 = (TypeDescriptor) objM752constructorimpl46;
        if (typeDescriptor$iv46 == null) {
            typeDescriptor$iv46 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(float[].class));
        }
        pairArr[45] = TuplesKt.to(pair46, new AnyType(typeDescriptor$iv46, null, 2, null));
        Pair pair47 = TuplesKt.to(Reflection.getOrCreateKotlinClass(double[].class), true);
        try {
            Result.Companion companion93 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv47 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(double[].class, true, null));
            Function0 kTypeProvider$iv$iv47 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$47
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(double[].class);
                }
            };
            objM752constructorimpl47 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv47, kTypeProvider$iv$iv47));
        } catch (Throwable th48) {
            Result.Companion companion94 = Result.INSTANCE;
            objM752constructorimpl47 = Result.m752constructorimpl(ResultKt.createFailure(th48));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl47)) {
            objM752constructorimpl47 = null;
        }
        TypeDescriptor typeDescriptor$iv47 = (TypeDescriptor) objM752constructorimpl47;
        if (typeDescriptor$iv47 == null) {
            typeDescriptor$iv47 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(double[].class));
        }
        pairArr[46] = TuplesKt.to(pair47, new AnyType(typeDescriptor$iv47, null, 2, null));
        Pair pair48 = TuplesKt.to(Reflection.getOrCreateKotlinClass(JavaScriptValue.class), true);
        try {
            Result.Companion companion95 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv48 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(JavaScriptValue.class, true, null));
            Function0 kTypeProvider$iv$iv48 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$48
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(JavaScriptValue.class);
                }
            };
            objM752constructorimpl48 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv48, kTypeProvider$iv$iv48));
        } catch (Throwable th49) {
            Result.Companion companion96 = Result.INSTANCE;
            objM752constructorimpl48 = Result.m752constructorimpl(ResultKt.createFailure(th49));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl48)) {
            objM752constructorimpl48 = null;
        }
        TypeDescriptor typeDescriptor$iv48 = (TypeDescriptor) objM752constructorimpl48;
        if (typeDescriptor$iv48 == null) {
            typeDescriptor$iv48 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(JavaScriptValue.class));
        }
        pairArr[47] = TuplesKt.to(pair48, new AnyType(typeDescriptor$iv48, null, 2, null));
        Pair pair49 = TuplesKt.to(Reflection.getOrCreateKotlinClass(JavaScriptObject.class), true);
        try {
            Result.Companion companion97 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv49 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(JavaScriptObject.class, true, null));
            Function0 kTypeProvider$iv$iv49 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$49
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(JavaScriptObject.class);
                }
            };
            objM752constructorimpl49 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv49, kTypeProvider$iv$iv49));
        } catch (Throwable th50) {
            Result.Companion companion98 = Result.INSTANCE;
            objM752constructorimpl49 = Result.m752constructorimpl(ResultKt.createFailure(th50));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl49)) {
            objM752constructorimpl49 = null;
        }
        TypeDescriptor typeDescriptor$iv49 = (TypeDescriptor) objM752constructorimpl49;
        if (typeDescriptor$iv49 == null) {
            typeDescriptor$iv49 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(JavaScriptObject.class));
        }
        pairArr[48] = TuplesKt.to(pair49, new AnyType(typeDescriptor$iv49, null, 2, null));
        Pair pair50 = TuplesKt.to(Reflection.getOrCreateKotlinClass(TypedArray.class), true);
        try {
            Result.Companion companion99 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv50 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(TypedArray.class, true, null));
            Function0 kTypeProvider$iv$iv50 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$50
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(TypedArray.class);
                }
            };
            objM752constructorimpl50 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv50, kTypeProvider$iv$iv50));
        } catch (Throwable th51) {
            Result.Companion companion100 = Result.INSTANCE;
            objM752constructorimpl50 = Result.m752constructorimpl(ResultKt.createFailure(th51));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl50)) {
            objM752constructorimpl50 = null;
        }
        TypeDescriptor typeDescriptor$iv50 = (TypeDescriptor) objM752constructorimpl50;
        if (typeDescriptor$iv50 == null) {
            typeDescriptor$iv50 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(TypedArray.class));
        }
        pairArr[49] = TuplesKt.to(pair50, new AnyType(typeDescriptor$iv50, null, 2, null));
        Pair pair51 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Int8Array.class), true);
        try {
            Result.Companion companion101 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv51 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Int8Array.class, true, null));
            Function0 kTypeProvider$iv$iv51 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$51
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Int8Array.class);
                }
            };
            objM752constructorimpl51 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv51, kTypeProvider$iv$iv51));
        } catch (Throwable th52) {
            Result.Companion companion102 = Result.INSTANCE;
            objM752constructorimpl51 = Result.m752constructorimpl(ResultKt.createFailure(th52));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl51)) {
            objM752constructorimpl51 = null;
        }
        TypeDescriptor typeDescriptor$iv51 = (TypeDescriptor) objM752constructorimpl51;
        if (typeDescriptor$iv51 == null) {
            typeDescriptor$iv51 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Int8Array.class));
        }
        pairArr[50] = TuplesKt.to(pair51, new AnyType(typeDescriptor$iv51, null, 2, null));
        Pair pair52 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Int16Array.class), true);
        try {
            Result.Companion companion103 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv52 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Int16Array.class, true, null));
            Function0 kTypeProvider$iv$iv52 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$52
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Int16Array.class);
                }
            };
            objM752constructorimpl52 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv52, kTypeProvider$iv$iv52));
        } catch (Throwable th53) {
            Result.Companion companion104 = Result.INSTANCE;
            objM752constructorimpl52 = Result.m752constructorimpl(ResultKt.createFailure(th53));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl52)) {
            objM752constructorimpl52 = null;
        }
        TypeDescriptor typeDescriptor$iv52 = (TypeDescriptor) objM752constructorimpl52;
        if (typeDescriptor$iv52 == null) {
            typeDescriptor$iv52 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Int16Array.class));
        }
        pairArr[51] = TuplesKt.to(pair52, new AnyType(typeDescriptor$iv52, null, 2, null));
        Pair pair53 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Int32Array.class), true);
        try {
            Result.Companion companion105 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv53 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Int32Array.class, true, null));
            Function0 kTypeProvider$iv$iv53 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$53
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Int32Array.class);
                }
            };
            objM752constructorimpl53 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv53, kTypeProvider$iv$iv53));
        } catch (Throwable th54) {
            Result.Companion companion106 = Result.INSTANCE;
            objM752constructorimpl53 = Result.m752constructorimpl(ResultKt.createFailure(th54));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl53)) {
            objM752constructorimpl53 = null;
        }
        TypeDescriptor typeDescriptor$iv53 = (TypeDescriptor) objM752constructorimpl53;
        if (typeDescriptor$iv53 == null) {
            typeDescriptor$iv53 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Int32Array.class));
        }
        pairArr[52] = TuplesKt.to(pair53, new AnyType(typeDescriptor$iv53, null, 2, null));
        Pair pair54 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint8Array.class), true);
        try {
            Result.Companion companion107 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv54 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint8Array.class, true, null));
            Function0 kTypeProvider$iv$iv54 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$54
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Uint8Array.class);
                }
            };
            objM752constructorimpl54 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv54, kTypeProvider$iv$iv54));
        } catch (Throwable th55) {
            Result.Companion companion108 = Result.INSTANCE;
            objM752constructorimpl54 = Result.m752constructorimpl(ResultKt.createFailure(th55));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl54)) {
            objM752constructorimpl54 = null;
        }
        TypeDescriptor typeDescriptor$iv54 = (TypeDescriptor) objM752constructorimpl54;
        if (typeDescriptor$iv54 == null) {
            typeDescriptor$iv54 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Uint8Array.class));
        }
        pairArr[53] = TuplesKt.to(pair54, new AnyType(typeDescriptor$iv54, null, 2, null));
        Pair pair55 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint8ClampedArray.class), true);
        try {
            Result.Companion companion109 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv55 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint8ClampedArray.class, true, null));
            Function0 kTypeProvider$iv$iv55 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$55
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Uint8ClampedArray.class);
                }
            };
            objM752constructorimpl55 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv55, kTypeProvider$iv$iv55));
        } catch (Throwable th56) {
            Result.Companion companion110 = Result.INSTANCE;
            objM752constructorimpl55 = Result.m752constructorimpl(ResultKt.createFailure(th56));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl55)) {
            objM752constructorimpl55 = null;
        }
        TypeDescriptor typeDescriptor$iv55 = (TypeDescriptor) objM752constructorimpl55;
        if (typeDescriptor$iv55 == null) {
            typeDescriptor$iv55 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Uint8ClampedArray.class));
        }
        pairArr[54] = TuplesKt.to(pair55, new AnyType(typeDescriptor$iv55, null, 2, null));
        Pair pair56 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint16Array.class), true);
        try {
            Result.Companion companion111 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv56 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint16Array.class, true, null));
            Function0 kTypeProvider$iv$iv56 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$56
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Uint16Array.class);
                }
            };
            objM752constructorimpl56 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv56, kTypeProvider$iv$iv56));
        } catch (Throwable th57) {
            Result.Companion companion112 = Result.INSTANCE;
            objM752constructorimpl56 = Result.m752constructorimpl(ResultKt.createFailure(th57));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl56)) {
            objM752constructorimpl56 = null;
        }
        TypeDescriptor typeDescriptor$iv56 = (TypeDescriptor) objM752constructorimpl56;
        if (typeDescriptor$iv56 == null) {
            typeDescriptor$iv56 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Uint16Array.class));
        }
        pairArr[55] = TuplesKt.to(pair56, new AnyType(typeDescriptor$iv56, null, 2, null));
        Pair pair57 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uint32Array.class), true);
        try {
            Result.Companion companion113 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv57 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uint32Array.class, true, null));
            Function0 kTypeProvider$iv$iv57 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$57
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Uint32Array.class);
                }
            };
            objM752constructorimpl57 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv57, kTypeProvider$iv$iv57));
        } catch (Throwable th58) {
            Result.Companion companion114 = Result.INSTANCE;
            objM752constructorimpl57 = Result.m752constructorimpl(ResultKt.createFailure(th58));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl57)) {
            objM752constructorimpl57 = null;
        }
        TypeDescriptor typeDescriptor$iv57 = (TypeDescriptor) objM752constructorimpl57;
        if (typeDescriptor$iv57 == null) {
            typeDescriptor$iv57 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Uint32Array.class));
        }
        pairArr[56] = TuplesKt.to(pair57, new AnyType(typeDescriptor$iv57, null, 2, null));
        Pair pair58 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Float32Array.class), true);
        try {
            Result.Companion companion115 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv58 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Float32Array.class, true, null));
            Function0 kTypeProvider$iv$iv58 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$58
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Float32Array.class);
                }
            };
            objM752constructorimpl58 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv58, kTypeProvider$iv$iv58));
        } catch (Throwable th59) {
            Result.Companion companion116 = Result.INSTANCE;
            objM752constructorimpl58 = Result.m752constructorimpl(ResultKt.createFailure(th59));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl58)) {
            objM752constructorimpl58 = null;
        }
        TypeDescriptor typeDescriptor$iv58 = (TypeDescriptor) objM752constructorimpl58;
        if (typeDescriptor$iv58 == null) {
            typeDescriptor$iv58 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Float32Array.class));
        }
        pairArr[57] = TuplesKt.to(pair58, new AnyType(typeDescriptor$iv58, null, 2, null));
        Pair pair59 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Float64Array.class), true);
        try {
            Result.Companion companion117 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv59 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Float64Array.class, true, null));
            Function0 kTypeProvider$iv$iv59 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$59
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Float64Array.class);
                }
            };
            objM752constructorimpl59 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv59, kTypeProvider$iv$iv59));
        } catch (Throwable th60) {
            Result.Companion companion118 = Result.INSTANCE;
            objM752constructorimpl59 = Result.m752constructorimpl(ResultKt.createFailure(th60));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl59)) {
            objM752constructorimpl59 = null;
        }
        TypeDescriptor typeDescriptor$iv59 = (TypeDescriptor) objM752constructorimpl59;
        if (typeDescriptor$iv59 == null) {
            typeDescriptor$iv59 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Float64Array.class));
        }
        pairArr[58] = TuplesKt.to(pair59, new AnyType(typeDescriptor$iv59, null, 2, null));
        Pair pair60 = TuplesKt.to(Reflection.getOrCreateKotlinClass(BigInt64Array.class), true);
        try {
            Result.Companion companion119 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv60 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(BigInt64Array.class, true, null));
            Function0 kTypeProvider$iv$iv60 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$60
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(BigInt64Array.class);
                }
            };
            objM752constructorimpl60 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv60, kTypeProvider$iv$iv60));
        } catch (Throwable th61) {
            Result.Companion companion120 = Result.INSTANCE;
            objM752constructorimpl60 = Result.m752constructorimpl(ResultKt.createFailure(th61));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl60)) {
            objM752constructorimpl60 = null;
        }
        TypeDescriptor typeDescriptor$iv60 = (TypeDescriptor) objM752constructorimpl60;
        if (typeDescriptor$iv60 == null) {
            typeDescriptor$iv60 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(BigInt64Array.class));
        }
        pairArr[59] = TuplesKt.to(pair60, new AnyType(typeDescriptor$iv60, null, 2, null));
        Pair pair61 = TuplesKt.to(Reflection.getOrCreateKotlinClass(BigUint64Array.class), true);
        try {
            Result.Companion companion121 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv61 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(BigUint64Array.class, true, null));
            Function0 kTypeProvider$iv$iv61 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$61
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(BigUint64Array.class);
                }
            };
            objM752constructorimpl61 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv61, kTypeProvider$iv$iv61));
        } catch (Throwable th62) {
            Result.Companion companion122 = Result.INSTANCE;
            objM752constructorimpl61 = Result.m752constructorimpl(ResultKt.createFailure(th62));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl61)) {
            objM752constructorimpl61 = null;
        }
        TypeDescriptor typeDescriptor$iv61 = (TypeDescriptor) objM752constructorimpl61;
        if (typeDescriptor$iv61 == null) {
            typeDescriptor$iv61 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(BigUint64Array.class));
        }
        pairArr[60] = TuplesKt.to(pair61, new AnyType(typeDescriptor$iv61, null, 2, null));
        Pair pair62 = TuplesKt.to(Reflection.getOrCreateKotlinClass(ReadableArray.class), true);
        try {
            Result.Companion companion123 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv62 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableArray.class, true, null));
            Function0 kTypeProvider$iv$iv62 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$62
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(ReadableArray.class);
                }
            };
            objM752constructorimpl62 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv62, kTypeProvider$iv$iv62));
        } catch (Throwable th63) {
            Result.Companion companion124 = Result.INSTANCE;
            objM752constructorimpl62 = Result.m752constructorimpl(ResultKt.createFailure(th63));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl62)) {
            objM752constructorimpl62 = null;
        }
        TypeDescriptor typeDescriptor$iv62 = (TypeDescriptor) objM752constructorimpl62;
        if (typeDescriptor$iv62 == null) {
            typeDescriptor$iv62 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ReadableArray.class));
        }
        pairArr[61] = TuplesKt.to(pair62, new AnyType(typeDescriptor$iv62, null, 2, null));
        Pair pair63 = TuplesKt.to(Reflection.getOrCreateKotlinClass(ReadableMap.class), true);
        try {
            Result.Companion companion125 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv63 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableMap.class, true, null));
            Function0 kTypeProvider$iv$iv63 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$63
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(ReadableMap.class);
                }
            };
            objM752constructorimpl63 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv63, kTypeProvider$iv$iv63));
        } catch (Throwable th64) {
            Result.Companion companion126 = Result.INSTANCE;
            objM752constructorimpl63 = Result.m752constructorimpl(ResultKt.createFailure(th64));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl63)) {
            objM752constructorimpl63 = null;
        }
        TypeDescriptor typeDescriptor$iv63 = (TypeDescriptor) objM752constructorimpl63;
        if (typeDescriptor$iv63 == null) {
            typeDescriptor$iv63 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ReadableMap.class));
        }
        pairArr[62] = TuplesKt.to(pair63, new AnyType(typeDescriptor$iv63, null, 2, null));
        Pair pair64 = TuplesKt.to(Reflection.getOrCreateKotlinClass(URL.class), true);
        try {
            Result.Companion companion127 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv64 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URL.class, true, null));
            Function0 kTypeProvider$iv$iv64 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$64
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(URL.class);
                }
            };
            objM752constructorimpl64 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv64, kTypeProvider$iv$iv64));
        } catch (Throwable th65) {
            Result.Companion companion128 = Result.INSTANCE;
            objM752constructorimpl64 = Result.m752constructorimpl(ResultKt.createFailure(th65));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl64)) {
            objM752constructorimpl64 = null;
        }
        TypeDescriptor typeDescriptor$iv64 = (TypeDescriptor) objM752constructorimpl64;
        if (typeDescriptor$iv64 == null) {
            typeDescriptor$iv64 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(URL.class));
        }
        pairArr[63] = TuplesKt.to(pair64, new AnyType(typeDescriptor$iv64, null, 2, null));
        Pair pair65 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Uri.class), true);
        try {
            Result.Companion companion129 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv65 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uri.class, true, null));
            Function0 kTypeProvider$iv$iv65 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$65
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Uri.class);
                }
            };
            objM752constructorimpl65 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv65, kTypeProvider$iv$iv65));
        } catch (Throwable th66) {
            Result.Companion companion130 = Result.INSTANCE;
            objM752constructorimpl65 = Result.m752constructorimpl(ResultKt.createFailure(th66));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl65)) {
            objM752constructorimpl65 = null;
        }
        TypeDescriptor typeDescriptor$iv65 = (TypeDescriptor) objM752constructorimpl65;
        if (typeDescriptor$iv65 == null) {
            typeDescriptor$iv65 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Uri.class));
        }
        pairArr[64] = TuplesKt.to(pair65, new AnyType(typeDescriptor$iv65, null, 2, null));
        Pair pair66 = TuplesKt.to(Reflection.getOrCreateKotlinClass(URI.class), true);
        try {
            Result.Companion companion131 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv66 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URI.class, true, null));
            Function0 kTypeProvider$iv$iv66 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$66
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(URI.class);
                }
            };
            objM752constructorimpl66 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv66, kTypeProvider$iv$iv66));
        } catch (Throwable th67) {
            Result.Companion companion132 = Result.INSTANCE;
            objM752constructorimpl66 = Result.m752constructorimpl(ResultKt.createFailure(th67));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl66)) {
            objM752constructorimpl66 = null;
        }
        TypeDescriptor typeDescriptor$iv66 = (TypeDescriptor) objM752constructorimpl66;
        if (typeDescriptor$iv66 == null) {
            typeDescriptor$iv66 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(URI.class));
        }
        pairArr[65] = TuplesKt.to(pair66, new AnyType(typeDescriptor$iv66, null, 2, null));
        Pair pair67 = TuplesKt.to(Reflection.getOrCreateKotlinClass(File.class), true);
        try {
            Result.Companion companion133 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv67 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(File.class, true, null));
            Function0 kTypeProvider$iv$iv67 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$67
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(File.class);
                }
            };
            objM752constructorimpl67 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv67, kTypeProvider$iv$iv67));
        } catch (Throwable th68) {
            Result.Companion companion134 = Result.INSTANCE;
            objM752constructorimpl67 = Result.m752constructorimpl(ResultKt.createFailure(th68));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl67)) {
            objM752constructorimpl67 = null;
        }
        TypeDescriptor typeDescriptor$iv67 = (TypeDescriptor) objM752constructorimpl67;
        if (typeDescriptor$iv67 == null) {
            typeDescriptor$iv67 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(File.class));
        }
        pairArr[66] = TuplesKt.to(pair67, new AnyType(typeDescriptor$iv67, null, 2, null));
        Pair pair68 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Object.class), true);
        try {
            Result.Companion companion135 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv68 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Object.class, true, null));
            Function0 kTypeProvider$iv$iv68 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$68
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Object.class);
                }
            };
            objM752constructorimpl68 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv68, kTypeProvider$iv$iv68));
        } catch (Throwable th69) {
            Result.Companion companion136 = Result.INSTANCE;
            objM752constructorimpl68 = Result.m752constructorimpl(ResultKt.createFailure(th69));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl68)) {
            objM752constructorimpl68 = null;
        }
        TypeDescriptor typeDescriptor$iv68 = (TypeDescriptor) objM752constructorimpl68;
        if (typeDescriptor$iv68 == null) {
            typeDescriptor$iv68 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Object.class));
        }
        pairArr[67] = TuplesKt.to(pair68, new AnyType(typeDescriptor$iv68, null, 2, null));
        Pair pair69 = TuplesKt.to(Reflection.getOrCreateKotlinClass(Unit.class), true);
        try {
            Result.Companion companion137 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv69 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Unit.class, true, null));
            Function0 kTypeProvider$iv$iv69 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$69
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(Unit.class);
                }
            };
            objM752constructorimpl69 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv69, kTypeProvider$iv$iv69));
        } catch (Throwable th70) {
            Result.Companion companion138 = Result.INSTANCE;
            objM752constructorimpl69 = Result.m752constructorimpl(ResultKt.createFailure(th70));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl69)) {
            objM752constructorimpl69 = null;
        }
        TypeDescriptor typeDescriptor$iv69 = (TypeDescriptor) objM752constructorimpl69;
        if (typeDescriptor$iv69 == null) {
            typeDescriptor$iv69 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Unit.class));
        }
        pairArr[68] = TuplesKt.to(pair69, new AnyType(typeDescriptor$iv69, null, 2, null));
        Pair pair70 = TuplesKt.to(Reflection.getOrCreateKotlinClass(ReadableArguments.class), true);
        try {
            Result.Companion companion139 = Result.INSTANCE;
            RawTypeDescriptor typeDescriptor$iv$iv70 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableArguments.class, true, null));
            Function0 kTypeProvider$iv$iv70 = new Function0<KType>() { // from class: expo.modules.kotlin.types.AnyTypeCache$special$$inlined$typeDescriptorOf$70
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.nullableTypeOf(ReadableArguments.class);
                }
            };
            objM752constructorimpl70 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv70, kTypeProvider$iv$iv70));
        } catch (Throwable th71) {
            Result.Companion companion140 = Result.INSTANCE;
            objM752constructorimpl70 = Result.m752constructorimpl(ResultKt.createFailure(th71));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl70)) {
            objM752constructorimpl70 = null;
        }
        TypeDescriptor typeDescriptor$iv70 = (TypeDescriptor) objM752constructorimpl70;
        if (typeDescriptor$iv70 == null) {
            typeDescriptor$iv70 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ReadableArguments.class));
        }
        pairArr[69] = TuplesKt.to(pair70, new AnyType(typeDescriptor$iv70, null, 2, null));
        typesMap = MapsKt.mapOf(pairArr);
    }
}
