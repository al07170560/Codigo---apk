package com.facebook.react.modules.network;

import com.facebook.common.logging.FLog;
import com.facebook.common.util.UriUtil;
import com.facebook.react.common.ReactConstants;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressiveStringDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/modules/network/ProgressiveStringDecoder;", "", "charset", "Ljava/nio/charset/Charset;", "<init>", "(Ljava/nio/charset/Charset;)V", "decoder", "Ljava/nio/charset/CharsetDecoder;", "remainder", "", "decodeNext", "", UriUtil.DATA_SCHEME, "initialLength", "", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProgressiveStringDecoder {
    private static final String EMPTY_STRING = "";
    private final CharsetDecoder decoder;
    private byte[] remainder;

    public ProgressiveStringDecoder(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
        this.decoder = charsetDecoderNewDecoder;
    }

    public final String decodeNext(byte[] data, int initialLength) throws CharacterCodingException {
        byte[] $this$decodeNext_u24lambda_u241;
        Intrinsics.checkNotNullParameter(data, "data");
        int length = initialLength;
        byte[] bArr = data;
        byte[] r = this.remainder;
        if (r != null) {
            bArr = new byte[r.length + length];
            System.arraycopy(r, 0, bArr, 0, r.length);
            System.arraycopy(data, 0, bArr, r.length, length);
            length += r.length;
        }
        ByteBuffer decodeBuffer = ByteBuffer.wrap(bArr, 0, length);
        CharBuffer result = null;
        boolean decoded = false;
        int remainderLength = 0;
        while (!decoded && remainderLength < 4) {
            try {
                result = this.decoder.decode(decodeBuffer);
                decoded = true;
            } catch (CharacterCodingException e) {
                remainderLength++;
                decodeBuffer = ByteBuffer.wrap(bArr, 0, length - remainderLength);
            }
        }
        boolean hasRemainder = decoded && remainderLength > 0;
        if (hasRemainder) {
            $this$decodeNext_u24lambda_u241 = new byte[remainderLength];
            System.arraycopy(bArr, length - remainderLength, $this$decodeNext_u24lambda_u241, 0, remainderLength);
        } else {
            $this$decodeNext_u24lambda_u241 = null;
        }
        this.remainder = $this$decodeNext_u24lambda_u241;
        if (!decoded) {
            FLog.w(ReactConstants.TAG, "failed to decode string from byte array");
            return "";
        }
        if (result == null) {
            return "";
        }
        CharBuffer it = result;
        char[] cArrArray = it.array();
        Intrinsics.checkNotNullExpressionValue(cArrArray, "array(...)");
        return new String(cArrArray, 0, it.length());
    }
}
