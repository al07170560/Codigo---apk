package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypeCapabilities.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class TypeCapabilitiesKt {
    public static final boolean isCustomTypeParameter(KotlinType $this$isCustomTypeParameter) {
        Intrinsics.checkNotNullParameter($this$isCustomTypeParameter, "<this>");
        Object objUnwrap = $this$isCustomTypeParameter.unwrap();
        CustomTypeParameter customTypeParameter = objUnwrap instanceof CustomTypeParameter ? (CustomTypeParameter) objUnwrap : null;
        if (customTypeParameter != null) {
            return customTypeParameter.isTypeParameter();
        }
        return false;
    }

    public static final CustomTypeParameter getCustomTypeParameter(KotlinType $this$getCustomTypeParameter) {
        Intrinsics.checkNotNullParameter($this$getCustomTypeParameter, "<this>");
        Object objUnwrap = $this$getCustomTypeParameter.unwrap();
        CustomTypeParameter it = objUnwrap instanceof CustomTypeParameter ? (CustomTypeParameter) objUnwrap : null;
        if (it == null || !it.isTypeParameter()) {
            return null;
        }
        return it;
    }
}
