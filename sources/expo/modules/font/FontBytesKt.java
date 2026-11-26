package expo.modules.font;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontBytes.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¨\u0006\b"}, d2 = {"readAtMost", "Ljava/nio/ByteBuffer;", "Ljava/io/InputStream;", "count", "", "readWholeFont", "prefix", "rest", "expo-font_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FontBytesKt {
    public static final ByteBuffer readAtMost(InputStream $this$readAtMost, int count) throws IOException {
        Intrinsics.checkNotNullParameter($this$readAtMost, "<this>");
        byte[] bytes = new byte[count];
        int total = 0;
        while (total < count) {
            int read = $this$readAtMost.read(bytes, total, count - total);
            if (read < 0) {
                break;
            }
            total += read;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes, 0, total);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        return byteBufferWrap;
    }

    public static final ByteBuffer readWholeFont(ByteBuffer prefix, InputStream rest) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(rest, "rest");
        ByteBuffer buffer = ByteBuffer.allocateDirect(prefix.remaining() + rest.available());
        buffer.put(prefix);
        ReadableByteChannel channel = Channels.newChannel(rest);
        while (buffer.hasRemaining() && channel.read(buffer) >= 0) {
        }
        byte[] leftover = ByteStreamsKt.readBytes(rest);
        if (!buffer.hasRemaining()) {
            if (leftover.length == 0) {
                buffer.rewind();
                Intrinsics.checkNotNullExpressionValue(buffer, "apply(...)");
                return buffer;
            }
        }
        buffer.flip();
        ByteBuffer exact = ByteBuffer.allocateDirect(buffer.remaining() + leftover.length);
        exact.put(buffer);
        exact.put(leftover);
        exact.rewind();
        Intrinsics.checkNotNullExpressionValue(exact, "apply(...)");
        return exact;
    }
}
