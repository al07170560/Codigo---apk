package expo.modules.kotlin.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodedException.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0086\b\u001a\u0015\u0010\u0003\u001a\u00020\u0004\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0001H\u0086\b¨\u0006\u0006"}, d2 = {"toCodedException", "Lexpo/modules/kotlin/exception/CodedException;", "", "errorCodeOf", "", "T", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CodedExceptionKt {
    public static final CodedException toCodedException(Throwable $this$toCodedException) {
        if ($this$toCodedException == null) {
            return new UnexpectedException("Unknown error");
        }
        if ($this$toCodedException instanceof CodedException) {
            return (CodedException) $this$toCodedException;
        }
        return $this$toCodedException instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) $this$toCodedException).getCode(), ((expo.modules.core.errors.CodedException) $this$toCodedException).getMessage(), ((expo.modules.core.errors.CodedException) $this$toCodedException).getCause()) : new UnexpectedException($this$toCodedException);
    }

    public static final /* synthetic */ <T extends CodedException> String errorCodeOf() {
        CodedException.Companion companion = CodedException.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "T");
        return companion.inferCode(CodedException.class);
    }
}
