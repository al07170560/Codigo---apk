package com.facebook.animated.giflite.decoder;

import androidx.core.view.InputDeviceCompat;
import com.facebook.common.internal.Preconditions;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import kotlin.UByte;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public class GifMetadataDecoder {
    private static final int CONTROL_INDEX_DELAY = 1;
    private static final int CONTROL_INDEX_DISPOSE = 0;
    private static final int DEFAULT_FRAME_DURATION_MS = 100;
    private static final int MAX_BLOCK_SIZE = 256;
    private static final char[] NETSCAPE = {'N', 'E', 'T', 'S', 'C', 'A', 'P', 'E', '2', FilenameUtils.EXTENSION_SEPARATOR, '0'};
    private final InputStream mInputStream;

    @Nullable
    private final OutputStream mOutputStream;
    private int screenHeight;
    private int screenWidth;
    private boolean shouldFixStream;
    private final byte[] block = new byte[256];
    private final List<int[]> mFrameControls = new ArrayList();
    private int mLoopCount = 1;
    private boolean mDecoded = false;
    private int mCurrentOffset = 0;

    public static GifMetadataDecoder create(InputStream is, @Nullable OutputStream os) throws IOException {
        GifMetadataDecoder decoder = new GifMetadataDecoder(is, os);
        decoder.decode();
        return decoder;
    }

    private GifMetadataDecoder(InputStream is, @Nullable OutputStream os) {
        this.mInputStream = is;
        this.mOutputStream = os;
    }

    public void decode() throws IOException {
        if (this.mDecoded) {
            throw new IllegalStateException("decode called multiple times");
        }
        this.mDecoded = true;
        readGifInfo();
    }

    public int getScreenWidth() {
        if (!this.mDecoded) {
            throw new IllegalStateException("getScreenWidth called before decode");
        }
        return this.screenWidth;
    }

    public int getScreenHeight() {
        if (!this.mDecoded) {
            throw new IllegalStateException("getScreenHeight called before decode");
        }
        return this.screenHeight;
    }

    public int getFrameCount() {
        if (!this.mDecoded) {
            throw new IllegalStateException("getFrameCount called before decode");
        }
        return this.mFrameControls.size();
    }

    public int getLoopCount() {
        if (!this.mDecoded) {
            throw new IllegalStateException("getLoopCount called before decode");
        }
        return this.mLoopCount;
    }

    public int getFrameDisposal(int frameNumber) {
        if (!this.mDecoded) {
            throw new IllegalStateException("getFrameDisposal called before decode");
        }
        return this.mFrameControls.get(frameNumber)[0];
    }

    public int getFrameDurationMs(int frameNumber) {
        if (!this.mDecoded) {
            throw new IllegalStateException("getFrameDurationMs called before decode");
        }
        if (frameNumber >= getFrameCount()) {
            return 1;
        }
        return this.mFrameControls.get(frameNumber)[1];
    }

    private void readGifInfo() throws IOException {
        validateAndIgnoreHeader();
        int[] control = {0, 0};
        boolean done = false;
        while (!done) {
            int code = readAndWriteNextByte();
            switch (code) {
                case 33:
                    int extCode = readAndWriteNextByte();
                    switch (extCode) {
                        case 1:
                            addFrame(control);
                            skipExtension();
                            break;
                        case 249:
                            readGraphicsControlExtension(control);
                            break;
                        case 255:
                            readBlock();
                            if (isNetscape()) {
                                readNetscapeExtension();
                            } else {
                                skipExtension();
                            }
                            break;
                        default:
                            skipExtension();
                            break;
                    }
                    break;
                case 44:
                    addFrame(control);
                    skipImage();
                    break;
                case 59:
                    done = true;
                    break;
                default:
                    throw new IOException("Unknown block header [" + Integer.toHexString(code) + "]");
            }
        }
    }

    private void addFrame(int[] control) {
        this.mFrameControls.add(Arrays.copyOf(control, control.length));
    }

    private void validateAndIgnoreHeader() throws IOException {
        readIntoBlock(0, 6);
        boolean valid = 'G' == ((char) this.block[0]) && 'I' == ((char) this.block[1]) && 'F' == ((char) this.block[2]) && '8' == ((char) this.block[3]) && ('7' == ((char) this.block[4]) || '9' == ((char) this.block[4])) && 'a' == ((char) this.block[5]);
        if (!valid) {
            throw new IOException("Illegal header for gif");
        }
        this.screenWidth = readAndWriteNextByte() | (readAndWriteNextByte() << 8);
        this.screenHeight = readAndWriteNextByte() | (readAndWriteNextByte() << 8);
        int fields = readAndWriteNextByte();
        boolean hasGlobalColorTable = (fields & 128) != 0;
        int globalColorTableSize = 2 << (fields & 7);
        skipAndWriteBytes(2);
        if (hasGlobalColorTable) {
            ignoreColorTable(globalColorTableSize);
        }
    }

    private void ignoreColorTable(int numColors) throws IOException {
        skipAndWriteBytes(numColors * 3);
    }

    private int readBlock() throws IOException {
        int blockSize = readAndWriteNextByte();
        int n = 0;
        if (blockSize > 0) {
            while (n < blockSize) {
                n += readIntoBlock(n, blockSize - n);
            }
        }
        return n;
    }

    private void skipExtension() throws IOException {
        int size;
        do {
            size = readBlock();
        } while (size > 0);
    }

    private void skipImage() throws IOException {
        skipAndWriteBytes(8);
        int flags = readAndWriteNextByte();
        boolean hasLct = (flags & 128) != 0;
        if (hasLct) {
            int lctSize = 2 << (flags & 7);
            ignoreColorTable(lctSize);
        }
        skipAndWriteBytes(1);
        skipExtension();
    }

    private boolean isNetscape() {
        if (this.block.length < NETSCAPE.length) {
            return false;
        }
        int N = NETSCAPE.length;
        for (int i = 0; i < N; i++) {
            if (NETSCAPE[i] != ((char) this.block[i])) {
                return false;
            }
        }
        return true;
    }

    private void readNetscapeExtension() throws IOException {
        int size;
        do {
            size = readBlock();
            if (this.block[0] == 1) {
                this.mLoopCount = ((this.block[2] & UByte.MAX_VALUE) << 8) | (this.block[1] & UByte.MAX_VALUE);
            }
        } while (size > 0);
    }

    private void readGraphicsControlExtension(int[] control) throws IOException {
        skipAndWriteBytes(1);
        int flags = readAndWriteNextByte();
        control[0] = (flags & 28) >> 2;
        control[1] = readTwoByteInt() * 10;
        if (control[1] == 0) {
            control[1] = 100;
            initFixedOutputStream();
        }
        writeTwoByteInt(control[1] / 10);
        skipAndWriteBytes(2);
    }

    private int readNextByte() throws IOException {
        int read = this.mInputStream.read();
        this.mCurrentOffset++;
        if (read == -1) {
            throw new EOFException("Unexpected end of gif file");
        }
        return read;
    }

    private int readTwoByteInt() throws IOException {
        return readNextByte() | (readNextByte() << 8);
    }

    private int readIntoBlock(int offset, int length) throws IOException {
        int count = this.mInputStream.read(this.block, offset, length);
        this.mCurrentOffset += length;
        if (this.shouldFixStream) {
            ((OutputStream) Preconditions.checkNotNull(this.mOutputStream)).write(this.block, offset, length);
        }
        if (count == -1) {
            throw new EOFException("Unexpected end of gif file");
        }
        return count;
    }

    private int readAndWriteNextByte() throws IOException {
        int read = readNextByte();
        writeNextByte(read);
        return read;
    }

    private void writeNextByte(int b) throws IOException {
        if (this.shouldFixStream) {
            ((OutputStream) Preconditions.checkNotNull(this.mOutputStream, "OutputStream cannot be null when fixing stream")).write(b);
        }
    }

    private void writeTwoByteInt(int content) throws IOException {
        writeNextByte(content);
        writeNextByte(content >> 8);
    }

    private void skipAndWriteBytes(int length) throws IOException {
        boolean z = this.shouldFixStream;
        InputStream inputStream = this.mInputStream;
        if (z) {
            copyFromIsToOs(inputStream, this.mOutputStream, length);
        } else {
            inputStream.skip(length);
        }
        this.mCurrentOffset += length;
    }

    private void initFixedOutputStream() throws IOException {
        if (this.shouldFixStream || this.mOutputStream == null) {
            return;
        }
        this.shouldFixStream = true;
        this.mInputStream.reset();
        copyFromIsToOs(this.mInputStream, this.mOutputStream, this.mCurrentOffset - 2);
        this.mInputStream.skip(2L);
    }

    private void copyFromIsToOs(InputStream in, OutputStream out, int length) throws IOException {
        while (length > 0) {
            int bytesRead = in.read(this.block, 0, Math.min(256, length));
            length += InputDeviceCompat.SOURCE_ANY;
            out.write(this.block, 0, bytesRead);
        }
    }
}
