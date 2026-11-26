package org.brotli.dec;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes21.dex */
final class BitReader {
    private static final int BYTE_BUFFER_SIZE = 4160;
    private static final int BYTE_READ_SIZE = 4096;
    private static final int CAPACITY = 1024;
    private static final int INT_BUFFER_SIZE = 1040;
    private static final int SLACK = 16;
    long accumulator;
    int bitOffset;
    private boolean endOfStreamReached;
    private InputStream input;
    private int intOffset;
    private final byte[] byteBuffer = new byte[BYTE_BUFFER_SIZE];
    private final int[] intBuffer = new int[INT_BUFFER_SIZE];
    private final IntReader intReader = new IntReader();
    private int tailBytes = 0;

    BitReader() {
    }

    static void readMoreInput(BitReader br) {
        if (br.intOffset <= 1015) {
            return;
        }
        if (br.endOfStreamReached) {
            if (intAvailable(br) >= -2) {
                return;
            } else {
                throw new BrotliRuntimeException("No more input");
            }
        }
        int readOffset = br.intOffset << 2;
        int bytesRead = 4096 - readOffset;
        System.arraycopy(br.byteBuffer, readOffset, br.byteBuffer, 0, bytesRead);
        br.intOffset = 0;
        while (bytesRead < 4096) {
            try {
                int len = br.input.read(br.byteBuffer, bytesRead, 4096 - bytesRead);
                if (len <= 0) {
                    br.endOfStreamReached = true;
                    br.tailBytes = bytesRead;
                    bytesRead += 3;
                    break;
                }
                bytesRead += len;
            } catch (IOException e) {
                throw new BrotliRuntimeException("Failed to read input", e);
            }
        }
        IntReader.convert(br.intReader, bytesRead >> 2);
    }

    static void checkHealth(BitReader br, boolean endOfStream) {
        if (!br.endOfStreamReached) {
            return;
        }
        int byteOffset = ((br.intOffset << 2) + ((br.bitOffset + 7) >> 3)) - 8;
        if (byteOffset > br.tailBytes) {
            throw new BrotliRuntimeException("Read after end");
        }
        if (endOfStream && byteOffset != br.tailBytes) {
            throw new BrotliRuntimeException("Unused bytes after end");
        }
    }

    static void fillBitWindow(BitReader br) {
        if (br.bitOffset >= 32) {
            int[] iArr = br.intBuffer;
            int i = br.intOffset;
            br.intOffset = i + 1;
            br.accumulator = (((long) iArr[i]) << 32) | (br.accumulator >>> 32);
            br.bitOffset -= 32;
        }
    }

    static int readBits(BitReader br, int n) {
        fillBitWindow(br);
        int val = ((int) (br.accumulator >>> br.bitOffset)) & ((1 << n) - 1);
        br.bitOffset += n;
        return val;
    }

    static void init(BitReader br, InputStream input) {
        if (br.input != null) {
            throw new IllegalStateException("Bit reader already has associated input stream");
        }
        IntReader.init(br.intReader, br.byteBuffer, br.intBuffer);
        br.input = input;
        br.accumulator = 0L;
        br.bitOffset = 64;
        br.intOffset = 1024;
        br.endOfStreamReached = false;
        prepare(br);
    }

    private static void prepare(BitReader br) {
        readMoreInput(br);
        checkHealth(br, false);
        fillBitWindow(br);
        fillBitWindow(br);
    }

    static void reload(BitReader br) {
        if (br.bitOffset == 64) {
            prepare(br);
        }
    }

    static void close(BitReader br) throws IOException {
        InputStream is = br.input;
        br.input = null;
        if (is != null) {
            is.close();
        }
    }

    static void jumpToByteBoundary(BitReader br) {
        int padding = (64 - br.bitOffset) & 7;
        if (padding != 0) {
            int paddingBits = readBits(br, padding);
            if (paddingBits != 0) {
                throw new BrotliRuntimeException("Corrupted padding bits");
            }
        }
    }

    static int intAvailable(BitReader br) {
        int limit = 1024;
        if (br.endOfStreamReached) {
            limit = (br.tailBytes + 3) >> 2;
        }
        return limit - br.intOffset;
    }

    static void copyBytes(BitReader br, byte[] data, int offset, int length) {
        if ((br.bitOffset & 7) != 0) {
            throw new BrotliRuntimeException("Unaligned copyBytes");
        }
        while (br.bitOffset != 64 && length != 0) {
            data[offset] = (byte) (br.accumulator >>> br.bitOffset);
            br.bitOffset += 8;
            length--;
            offset++;
        }
        if (length == 0) {
            return;
        }
        int copyInts = Math.min(intAvailable(br), length >> 2);
        if (copyInts > 0) {
            int readOffset = br.intOffset << 2;
            System.arraycopy(br.byteBuffer, readOffset, data, offset, copyInts << 2);
            offset += copyInts << 2;
            length -= copyInts << 2;
            br.intOffset += copyInts;
        }
        if (length == 0) {
            return;
        }
        if (intAvailable(br) > 0) {
            fillBitWindow(br);
            while (length != 0) {
                data[offset] = (byte) (br.accumulator >>> br.bitOffset);
                br.bitOffset += 8;
                length--;
                offset++;
            }
            checkHealth(br, false);
            return;
        }
        while (length > 0) {
            try {
                int len = br.input.read(data, offset, length);
                if (len == -1) {
                    throw new BrotliRuntimeException("Unexpected end of input");
                }
                offset += len;
                length -= len;
            } catch (IOException e) {
                throw new BrotliRuntimeException("Failed to read input", e);
            }
        }
    }
}
