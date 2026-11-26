package io.github.expo.modules.v2.binary;

import io.github.expo.kolibri.binary.BinaryBuffer;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BinaryBufferExtension.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"newSharedView", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;", "limit", "", "(Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;I)Ljava/nio/ByteBuffer;", "rewind", "rewind-uOnPpUM", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BinaryBufferExtensionKt {
    public static /* synthetic */ ByteBuffer newSharedView$default(BinaryBuffer.Companion companion, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return newSharedView(companion, i);
    }

    public static final ByteBuffer newSharedView(BinaryBuffer.Companion $this$newSharedView, int limit) {
        Intrinsics.checkNotNullParameter($this$newSharedView, "<this>");
        ByteBuffer it = BinaryBuffer.m507duplicateViewBdoBPnE(BinaryBuffer.INSTANCE.m576sharedBdoBPnE());
        if (limit > 0) {
            BinaryBuffer.m570setLimitimpl(it, limit);
        }
        return it;
    }

    /* JADX INFO: renamed from: rewind-uOnPpUM, reason: not valid java name */
    public static final ByteBuffer m597rewinduOnPpUM(ByteBuffer rewind, int limit) {
        Intrinsics.checkNotNullParameter(rewind, "$this$rewind");
        BinaryBuffer.m571setPositionimpl(rewind, 0);
        if (limit > 0) {
            BinaryBuffer.m570setLimitimpl(rewind, limit);
        }
        return rewind;
    }

    /* JADX INFO: renamed from: rewind-uOnPpUM$default, reason: not valid java name */
    public static /* synthetic */ ByteBuffer m598rewinduOnPpUM$default(ByteBuffer byteBuffer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return m597rewinduOnPpUM(byteBuffer, i);
    }
}
