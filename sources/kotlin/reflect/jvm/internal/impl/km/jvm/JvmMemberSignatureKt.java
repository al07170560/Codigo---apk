package kotlin.reflect.jvm.internal.impl.km.jvm;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class JvmMemberSignatureKt {
    public static final JvmMethodSignature wrapAsPublic(kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature.Method $this$wrapAsPublic) {
        Intrinsics.checkNotNullParameter($this$wrapAsPublic, "<this>");
        return new JvmMethodSignature($this$wrapAsPublic.getName(), $this$wrapAsPublic.getDesc());
    }

    public static final JvmFieldSignature wrapAsPublic(kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature.Field $this$wrapAsPublic) {
        Intrinsics.checkNotNullParameter($this$wrapAsPublic, "<this>");
        return new JvmFieldSignature($this$wrapAsPublic.getName(), $this$wrapAsPublic.getDesc());
    }
}
