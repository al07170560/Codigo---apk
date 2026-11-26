package expo.modules.kotlin.types;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.kotlin.typedarray.Uint8ClampedArray;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypedArrayTypeConverter.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lexpo/modules/kotlin/types/Uint8ClampedArrayTypeConverter;", "Lexpo/modules/kotlin/types/BaseTypeArrayConverter;", "Lexpo/modules/kotlin/typedarray/Uint8ClampedArray;", "<init>", "()V", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Uint8ClampedArrayTypeConverter extends BaseTypeArrayConverter<Uint8ClampedArray> {

    /* JADX INFO: renamed from: expo.modules.kotlin.types.Uint8ClampedArrayTypeConverter$1, reason: invalid class name */
    /* JADX INFO: compiled from: TypedArrayTypeConverter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<JavaScriptTypedArray, Uint8ClampedArray> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, Uint8ClampedArray.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Uint8ClampedArray invoke(JavaScriptTypedArray p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new Uint8ClampedArray(p0);
        }
    }

    public Uint8ClampedArrayTypeConverter() {
        super(AnonymousClass1.INSTANCE);
    }
}
