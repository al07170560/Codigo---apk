package org.brotli.dec;

import kotlin.UByte;

/* JADX INFO: loaded from: classes21.dex */
final class Decode {
    private static final int CODE_LENGTH_CODES = 18;
    private static final int CODE_LENGTH_REPEAT_CODE = 16;
    private static final int DEFAULT_CODE_LENGTH = 8;
    private static final int DISTANCE_CONTEXT_BITS = 2;
    private static final int HUFFMAN_TABLE_BITS = 8;
    private static final int HUFFMAN_TABLE_MASK = 255;
    private static final int LITERAL_CONTEXT_BITS = 6;
    private static final int NUM_BLOCK_LENGTH_CODES = 26;
    private static final int NUM_DISTANCE_SHORT_CODES = 16;
    private static final int NUM_INSERT_AND_COPY_CODES = 704;
    private static final int NUM_LITERAL_CODES = 256;
    private static final int[] CODE_LENGTH_CODE_ORDER = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    private static final int[] DISTANCE_SHORT_CODE_INDEX_OFFSET = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    private static final int[] DISTANCE_SHORT_CODE_VALUE_OFFSET = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    private static final int[] FIXED_TABLE = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    Decode() {
    }

    private static int decodeVarLenUnsignedByte(BitReader br) {
        if (BitReader.readBits(br, 1) != 0) {
            int n = BitReader.readBits(br, 3);
            if (n == 0) {
                return 1;
            }
            return BitReader.readBits(br, n) + (1 << n);
        }
        return 0;
    }

    private static void decodeMetaBlockLength(BitReader br, State state) {
        state.inputEnd = BitReader.readBits(br, 1) == 1;
        state.metaBlockLength = 0;
        state.isUncompressed = false;
        state.isMetadata = false;
        if (state.inputEnd && BitReader.readBits(br, 1) != 0) {
            return;
        }
        int sizeNibbles = BitReader.readBits(br, 2) + 4;
        if (sizeNibbles == 7) {
            state.isMetadata = true;
            if (BitReader.readBits(br, 1) != 0) {
                throw new BrotliRuntimeException("Corrupted reserved bit");
            }
            int sizeBytes = BitReader.readBits(br, 2);
            if (sizeBytes == 0) {
                return;
            }
            for (int i = 0; i < sizeBytes; i++) {
                int bits = BitReader.readBits(br, 8);
                if (bits == 0 && i + 1 == sizeBytes && sizeBytes > 1) {
                    throw new BrotliRuntimeException("Exuberant nibble");
                }
                state.metaBlockLength |= bits << (i * 8);
            }
        } else {
            for (int i2 = 0; i2 < sizeNibbles; i2++) {
                int bits2 = BitReader.readBits(br, 4);
                if (bits2 == 0 && i2 + 1 == sizeNibbles && sizeNibbles > 4) {
                    throw new BrotliRuntimeException("Exuberant nibble");
                }
                state.metaBlockLength |= bits2 << (i2 * 4);
            }
        }
        int i3 = state.metaBlockLength;
        state.metaBlockLength = i3 + 1;
        if (!state.inputEnd) {
            state.isUncompressed = BitReader.readBits(br, 1) == 1;
        }
    }

    private static int readSymbol(int[] table, int offset, BitReader br) {
        int val = (int) (br.accumulator >>> br.bitOffset);
        int offset2 = offset + (val & 255);
        int bits = table[offset2] >> 16;
        int sym = table[offset2] & 65535;
        if (bits <= 8) {
            br.bitOffset += bits;
            return sym;
        }
        int mask = (1 << bits) - 1;
        int offset3 = offset2 + sym + ((val & mask) >>> 8);
        br.bitOffset += (table[offset3] >> 16) + 8;
        return 65535 & table[offset3];
    }

    private static int readBlockLength(int[] table, int offset, BitReader br) {
        BitReader.fillBitWindow(br);
        int code = readSymbol(table, offset, br);
        int n = Prefix.BLOCK_LENGTH_N_BITS[code];
        return Prefix.BLOCK_LENGTH_OFFSET[code] + BitReader.readBits(br, n);
    }

    private static int translateShortCodes(int code, int[] ringBuffer, int index) {
        if (code < 16) {
            return ringBuffer[(index + DISTANCE_SHORT_CODE_INDEX_OFFSET[code]) & 3] + DISTANCE_SHORT_CODE_VALUE_OFFSET[code];
        }
        return (code - 16) + 1;
    }

    private static void moveToFront(int[] v, int index) {
        int value = v[index];
        while (index > 0) {
            v[index] = v[index - 1];
            index--;
        }
        v[0] = value;
    }

    private static void inverseMoveToFrontTransform(byte[] v, int vLen) {
        int[] mtf = new int[256];
        for (int i = 0; i < 256; i++) {
            mtf[i] = i;
        }
        for (int i2 = 0; i2 < vLen; i2++) {
            int index = v[i2] & UByte.MAX_VALUE;
            v[i2] = (byte) mtf[index];
            if (index != 0) {
                moveToFront(mtf, index);
            }
        }
    }

    private static void readHuffmanCodeLengths(int[] codeLengthCodeLengths, int numSymbols, int[] codeLengths, BitReader br) {
        int prevCodeLen = 0;
        int prevCodeLen2 = 8;
        int repeat = 0;
        int repeatCodeLen = 0;
        int space = 32768;
        int[] table = new int[32];
        Huffman.buildHuffmanTable(table, 0, 5, codeLengthCodeLengths, 18);
        while (prevCodeLen < numSymbols && space > 0) {
            BitReader.readMoreInput(br);
            BitReader.fillBitWindow(br);
            int p = ((int) (br.accumulator >>> br.bitOffset)) & 31;
            br.bitOffset += table[p] >> 16;
            int codeLen = table[p] & 65535;
            if (codeLen < 16) {
                repeat = 0;
                int symbol = prevCodeLen + 1;
                codeLengths[prevCodeLen] = codeLen;
                if (codeLen == 0) {
                    prevCodeLen = symbol;
                } else {
                    space -= 32768 >> codeLen;
                    prevCodeLen2 = codeLen;
                    prevCodeLen = symbol;
                }
            } else {
                int symbol2 = codeLen - 14;
                int newLen = 0;
                if (codeLen == 16) {
                    newLen = prevCodeLen2;
                }
                if (repeatCodeLen != newLen) {
                    repeat = 0;
                    repeatCodeLen = newLen;
                }
                int oldRepeat = repeat;
                if (repeat > 0) {
                    repeat = (repeat - 2) << symbol2;
                }
                repeat += BitReader.readBits(br, symbol2) + 3;
                int repeatDelta = repeat - oldRepeat;
                if (prevCodeLen + repeatDelta > numSymbols) {
                    throw new BrotliRuntimeException("symbol + repeatDelta > numSymbols");
                }
                int i = 0;
                while (i < repeatDelta) {
                    codeLengths[prevCodeLen] = repeatCodeLen;
                    i++;
                    prevCodeLen++;
                }
                if (repeatCodeLen != 0) {
                    space -= repeatDelta << (15 - repeatCodeLen);
                }
            }
        }
        if (space != 0) {
            throw new BrotliRuntimeException("Unused space");
        }
        Utils.fillWithZeroes(codeLengths, prevCodeLen, numSymbols - prevCodeLen);
    }

    static void readHuffmanCode(int alphabetSize, int[] table, int offset, BitReader br) {
        boolean ok = true;
        BitReader.readMoreInput(br);
        int[] codeLengths = new int[alphabetSize];
        int simpleCodeOrSkip = BitReader.readBits(br, 2);
        boolean z = false;
        if (simpleCodeOrSkip == 1) {
            int maxBitsCounter = alphabetSize - 1;
            int maxBits = 0;
            int[] symbols = new int[4];
            int numSymbols = BitReader.readBits(br, 2) + 1;
            while (maxBitsCounter != 0) {
                maxBitsCounter >>= 1;
                maxBits++;
            }
            for (int i = 0; i < numSymbols; i++) {
                symbols[i] = BitReader.readBits(br, maxBits) % alphabetSize;
                codeLengths[symbols[i]] = 2;
            }
            int i2 = symbols[0];
            codeLengths[i2] = 1;
            switch (numSymbols) {
                case 1:
                    break;
                case 2:
                    ok = symbols[0] != symbols[1];
                    codeLengths[symbols[1]] = 1;
                    break;
                case 3:
                    if (symbols[0] != symbols[1] && symbols[0] != symbols[2] && symbols[1] != symbols[2]) {
                        z = true;
                    }
                    ok = z;
                    break;
                default:
                    ok = (symbols[0] == symbols[1] || symbols[0] == symbols[2] || symbols[0] == symbols[3] || symbols[1] == symbols[2] || symbols[1] == symbols[3] || symbols[2] == symbols[3]) ? false : true;
                    if (BitReader.readBits(br, 1) != 1) {
                        codeLengths[symbols[0]] = 2;
                    } else {
                        codeLengths[symbols[2]] = 3;
                        codeLengths[symbols[3]] = 3;
                    }
                    break;
            }
        } else {
            int[] codeLengthCodeLengths = new int[18];
            int space = 32;
            int numCodes = 0;
            for (int i3 = simpleCodeOrSkip; i3 < 18 && space > 0; i3++) {
                int codeLenIdx = CODE_LENGTH_CODE_ORDER[i3];
                BitReader.fillBitWindow(br);
                int p = ((int) (br.accumulator >>> br.bitOffset)) & 15;
                br.bitOffset += FIXED_TABLE[p] >> 16;
                int v = FIXED_TABLE[p] & 65535;
                codeLengthCodeLengths[codeLenIdx] = v;
                if (v != 0) {
                    space -= 32 >> v;
                    numCodes++;
                }
            }
            ok = numCodes == 1 || space == 0;
            readHuffmanCodeLengths(codeLengthCodeLengths, alphabetSize, codeLengths, br);
        }
        if (!ok) {
            throw new BrotliRuntimeException("Can't readHuffmanCode");
        }
        Huffman.buildHuffmanTable(table, offset, 8, codeLengths, alphabetSize);
    }

    private static int decodeContextMap(int contextMapSize, byte[] contextMap, BitReader br) {
        BitReader.readMoreInput(br);
        int numTrees = decodeVarLenUnsignedByte(br) + 1;
        if (numTrees == 1) {
            Utils.fillWithZeroes(contextMap, 0, contextMapSize);
            return numTrees;
        }
        boolean useRleForZeros = BitReader.readBits(br, 1) == 1;
        int maxRunLengthPrefix = 0;
        if (useRleForZeros) {
            maxRunLengthPrefix = BitReader.readBits(br, 4) + 1;
        }
        int[] table = new int[1080];
        readHuffmanCode(numTrees + maxRunLengthPrefix, table, 0, br);
        int i = 0;
        while (i < contextMapSize) {
            BitReader.readMoreInput(br);
            BitReader.fillBitWindow(br);
            int code = readSymbol(table, 0, br);
            if (code == 0) {
                contextMap[i] = 0;
                i++;
            } else if (code <= maxRunLengthPrefix) {
                for (int reps = (1 << code) + BitReader.readBits(br, code); reps != 0; reps--) {
                    if (i >= contextMapSize) {
                        throw new BrotliRuntimeException("Corrupted context map");
                    }
                    contextMap[i] = 0;
                    i++;
                }
            } else {
                contextMap[i] = (byte) (code - maxRunLengthPrefix);
                i++;
            }
        }
        if (BitReader.readBits(br, 1) == 1) {
            inverseMoveToFrontTransform(contextMap, contextMapSize);
        }
        return numTrees;
    }

    private static void decodeBlockTypeAndLength(State state, int treeType) {
        int blockType;
        BitReader br = state.br;
        int[] ringBuffers = state.blockTypeRb;
        int offset = treeType * 2;
        BitReader.fillBitWindow(br);
        int blockType2 = readSymbol(state.blockTypeTrees, treeType * 1080, br);
        state.blockLength[treeType] = readBlockLength(state.blockLenTrees, treeType * 1080, br);
        if (blockType2 == 1) {
            blockType = ringBuffers[offset + 1] + 1;
        } else if (blockType2 == 0) {
            blockType = ringBuffers[offset];
        } else {
            blockType = blockType2 - 2;
        }
        if (blockType >= state.numBlockTypes[treeType]) {
            blockType -= state.numBlockTypes[treeType];
        }
        ringBuffers[offset] = ringBuffers[offset + 1];
        ringBuffers[offset + 1] = blockType;
    }

    private static void decodeLiteralBlockSwitch(State state) {
        decodeBlockTypeAndLength(state, 0);
        int literalBlockType = state.blockTypeRb[1];
        state.contextMapSlice = literalBlockType << 6;
        state.literalTreeIndex = state.contextMap[state.contextMapSlice] & UByte.MAX_VALUE;
        state.literalTree = state.hGroup0.trees[state.literalTreeIndex];
        int contextMode = state.contextModes[literalBlockType];
        state.contextLookupOffset1 = Context.LOOKUP_OFFSETS[contextMode];
        state.contextLookupOffset2 = Context.LOOKUP_OFFSETS[contextMode + 1];
    }

    private static void decodeCommandBlockSwitch(State state) {
        decodeBlockTypeAndLength(state, 1);
        state.treeCommandOffset = state.hGroup1.trees[state.blockTypeRb[3]];
    }

    private static void decodeDistanceBlockSwitch(State state) {
        decodeBlockTypeAndLength(state, 2);
        state.distContextMapSlice = state.blockTypeRb[5] << 2;
    }

    private static void maybeReallocateRingBuffer(State state) {
        int newSize = state.maxRingBufferSize;
        if (newSize > state.expectedTotalSize) {
            int minimalNewSize = ((int) state.expectedTotalSize) + state.customDictionary.length;
            while ((newSize >> 1) > minimalNewSize) {
                newSize >>= 1;
            }
            if (!state.inputEnd && newSize < 16384 && state.maxRingBufferSize >= 16384) {
                newSize = 16384;
            }
        }
        int minimalNewSize2 = state.ringBufferSize;
        if (newSize <= minimalNewSize2) {
            return;
        }
        int ringBufferSizeWithSlack = newSize + 37;
        byte[] newBuffer = new byte[ringBufferSizeWithSlack];
        if (state.ringBuffer != null) {
            System.arraycopy(state.ringBuffer, 0, newBuffer, 0, state.ringBufferSize);
        } else if (state.customDictionary.length != 0) {
            int length = state.customDictionary.length;
            int offset = 0;
            if (length > state.maxBackwardDistance) {
                offset = length - state.maxBackwardDistance;
                length = state.maxBackwardDistance;
            }
            System.arraycopy(state.customDictionary, offset, newBuffer, 0, length);
            state.pos = length;
            state.bytesToIgnore = length;
        }
        state.ringBuffer = newBuffer;
        state.ringBufferSize = newSize;
    }

    private static void readMetablockInfo(State state) {
        BitReader br = state.br;
        if (state.inputEnd) {
            state.nextRunningState = 10;
            state.bytesToWrite = state.pos;
            state.bytesWritten = 0;
            state.runningState = 12;
            return;
        }
        state.hGroup0.codes = null;
        state.hGroup0.trees = null;
        state.hGroup1.codes = null;
        state.hGroup1.trees = null;
        state.hGroup2.codes = null;
        state.hGroup2.trees = null;
        BitReader.readMoreInput(br);
        decodeMetaBlockLength(br, state);
        if (state.metaBlockLength == 0 && !state.isMetadata) {
            return;
        }
        if (state.isUncompressed || state.isMetadata) {
            BitReader.jumpToByteBoundary(br);
            state.runningState = state.isMetadata ? 4 : 5;
        } else {
            state.runningState = 2;
        }
        if (state.isMetadata) {
            return;
        }
        state.expectedTotalSize += (long) state.metaBlockLength;
        if (state.ringBufferSize < state.maxRingBufferSize) {
            maybeReallocateRingBuffer(state);
        }
    }

    private static void readMetablockHuffmanCodesAndContextMaps(State state) {
        BitReader br = state.br;
        for (int i = 0; i < 3; i++) {
            state.numBlockTypes[i] = decodeVarLenUnsignedByte(br) + 1;
            state.blockLength[i] = 268435456;
            if (state.numBlockTypes[i] > 1) {
                readHuffmanCode(state.numBlockTypes[i] + 2, state.blockTypeTrees, i * 1080, br);
                readHuffmanCode(26, state.blockLenTrees, i * 1080, br);
                state.blockLength[i] = readBlockLength(state.blockLenTrees, i * 1080, br);
            }
        }
        BitReader.readMoreInput(br);
        state.distancePostfixBits = BitReader.readBits(br, 2);
        state.numDirectDistanceCodes = (BitReader.readBits(br, 4) << state.distancePostfixBits) + 16;
        state.distancePostfixMask = (1 << state.distancePostfixBits) - 1;
        int numDistanceCodes = state.numDirectDistanceCodes + (48 << state.distancePostfixBits);
        state.contextModes = new byte[state.numBlockTypes[0]];
        int i2 = 0;
        while (i2 < state.numBlockTypes[0]) {
            int limit = Math.min(i2 + 96, state.numBlockTypes[0]);
            while (i2 < limit) {
                state.contextModes[i2] = (byte) (BitReader.readBits(br, 2) << 1);
                i2++;
            }
            BitReader.readMoreInput(br);
        }
        state.contextMap = new byte[state.numBlockTypes[0] << 6];
        int numLiteralTrees = decodeContextMap(state.numBlockTypes[0] << 6, state.contextMap, br);
        state.trivialLiteralContext = true;
        for (int j = 0; j < (state.numBlockTypes[0] << 6); j++) {
            if (state.contextMap[j] != (j >> 6)) {
                state.trivialLiteralContext = false;
                break;
            }
        }
        state.distContextMap = new byte[state.numBlockTypes[2] << 2];
        int numDistTrees = decodeContextMap(state.numBlockTypes[2] << 2, state.distContextMap, br);
        HuffmanTreeGroup.init(state.hGroup0, 256, numLiteralTrees);
        HuffmanTreeGroup.init(state.hGroup1, NUM_INSERT_AND_COPY_CODES, state.numBlockTypes[1]);
        HuffmanTreeGroup.init(state.hGroup2, numDistanceCodes, numDistTrees);
        HuffmanTreeGroup.decode(state.hGroup0, br);
        HuffmanTreeGroup.decode(state.hGroup1, br);
        HuffmanTreeGroup.decode(state.hGroup2, br);
        state.contextMapSlice = 0;
        state.distContextMapSlice = 0;
        state.contextLookupOffset1 = Context.LOOKUP_OFFSETS[state.contextModes[0]];
        state.contextLookupOffset2 = Context.LOOKUP_OFFSETS[state.contextModes[0] + 1];
        state.literalTreeIndex = 0;
        state.literalTree = state.hGroup0.trees[0];
        state.treeCommandOffset = state.hGroup1.trees[0];
        int[] iArr = state.blockTypeRb;
        int[] iArr2 = state.blockTypeRb;
        state.blockTypeRb[4] = 1;
        iArr2[2] = 1;
        iArr[0] = 1;
        int[] iArr3 = state.blockTypeRb;
        int[] iArr4 = state.blockTypeRb;
        state.blockTypeRb[5] = 0;
        iArr4[3] = 0;
        iArr3[1] = 0;
    }

    private static void copyUncompressedData(State state) {
        BitReader br = state.br;
        byte[] ringBuffer = state.ringBuffer;
        if (state.metaBlockLength <= 0) {
            BitReader.reload(br);
            state.runningState = 1;
            return;
        }
        int chunkLength = Math.min(state.ringBufferSize - state.pos, state.metaBlockLength);
        BitReader.copyBytes(br, ringBuffer, state.pos, chunkLength);
        state.metaBlockLength -= chunkLength;
        state.pos += chunkLength;
        if (state.pos == state.ringBufferSize) {
            state.nextRunningState = 5;
            state.bytesToWrite = state.ringBufferSize;
            state.bytesWritten = 0;
            state.runningState = 12;
            return;
        }
        BitReader.reload(br);
        state.runningState = 1;
    }

    private static boolean writeRingBuffer(State state) {
        if (state.bytesToIgnore != 0) {
            state.bytesWritten += state.bytesToIgnore;
            state.bytesToIgnore = 0;
        }
        int toWrite = Math.min(state.outputLength - state.outputUsed, state.bytesToWrite - state.bytesWritten);
        if (toWrite != 0) {
            System.arraycopy(state.ringBuffer, state.bytesWritten, state.output, state.outputOffset + state.outputUsed, toWrite);
            state.outputUsed += toWrite;
            state.bytesWritten += toWrite;
        }
        return state.outputUsed < state.outputLength;
    }

    static void setCustomDictionary(State state, byte[] data) {
        state.customDictionary = data == null ? new byte[0] : data;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x030c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0312  */
    /* JADX WARN: Code duplicated, block: B:104:0x0316  */
    /* JADX WARN: Code duplicated, block: B:107:0x032b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0341  */
    /* JADX WARN: Code duplicated, block: B:118:0x036b  */
    /* JADX WARN: Code duplicated, block: B:123:0x039c  */
    /* JADX WARN: Code duplicated, block: B:153:0x03a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[LOOP:2: B:116:0x0365->B:172:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:? A[LOOP:3: B:55:0x0194->B:175:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0126  */
    /* JADX WARN: Code duplicated, block: B:46:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:55:0x0194 A[LOOP:3: B:55:0x0194->B:175:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:57:0x019a  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01da  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:72:0x024e A[LOOP:4: B:64:0x01ec->B:72:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0257  */
    /* JADX WARN: Code duplicated, block: B:78:0x0262  */
    /* JADX WARN: Code duplicated, block: B:79:0x0266  */
    /* JADX WARN: Code duplicated, block: B:81:0x026a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0273  */
    /* JADX WARN: Code duplicated, block: B:86:0x0292  */
    /* JADX WARN: Code duplicated, block: B:87:0x0294  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02fe  */
    /* JADX WARN: Multi-variable type inference failed */
    static void decompress(State state) {
        int rangeIdx;
        int prevByte1;
        int prevByte2;
        int i;
        int prevByte3;
        int i2;
        int i3;
        int src;
        int copyLength;
        int i4;
        if (state.runningState == 0) {
            throw new IllegalStateException("Can't decompress until initialized");
        }
        if (state.runningState == 11) {
            throw new IllegalStateException("Can't decompress after close");
        }
        BitReader br = state.br;
        int src2 = 1;
        int ringBufferMask = state.ringBufferSize - 1;
        byte[] ringBuffer = state.ringBuffer;
        while (state.runningState != 10) {
            switch (state.runningState) {
                case 1:
                    int i5 = src2;
                    if (state.metaBlockLength < 0) {
                        throw new BrotliRuntimeException("Invalid metablock length");
                    }
                    readMetablockInfo(state);
                    ringBufferMask = state.ringBufferSize - 1;
                    ringBuffer = state.ringBuffer;
                    src2 = i5;
                    break;
                    break;
                case 2:
                    readMetablockHuffmanCodesAndContextMaps(state);
                    state.runningState = 3;
                    if (state.metaBlockLength <= 0) {
                        state.runningState = src2;
                        src2 = src2;
                    } else {
                        BitReader.readMoreInput(br);
                        if (state.blockLength[src2] == 0) {
                            decodeCommandBlockSwitch(state);
                        }
                        int[] iArr = state.blockLength;
                        iArr[src2] = iArr[src2] - src2;
                        BitReader.fillBitWindow(br);
                        int cmdCode = readSymbol(state.hGroup1.codes, state.treeCommandOffset, br);
                        rangeIdx = cmdCode >>> 6;
                        state.distanceCode = 0;
                        if (rangeIdx >= 2) {
                            rangeIdx -= 2;
                            state.distanceCode = -1;
                        }
                        int insertCode = Prefix.INSERT_RANGE_LUT[rangeIdx] + ((cmdCode >>> 3) & 7);
                        int copyCode = Prefix.COPY_RANGE_LUT[rangeIdx] + (cmdCode & 7);
                        state.insertLength = Prefix.INSERT_LENGTH_OFFSET[insertCode] + BitReader.readBits(br, Prefix.INSERT_LENGTH_N_BITS[insertCode]);
                        state.copyLength = Prefix.COPY_LENGTH_OFFSET[copyCode] + BitReader.readBits(br, Prefix.COPY_LENGTH_N_BITS[copyCode]);
                        state.j = 0;
                        state.runningState = 6;
                        if (state.trivialLiteralContext) {
                            while (state.j < state.insertLength) {
                                BitReader.readMoreInput(br);
                                if (state.blockLength[0] == 0) {
                                    decodeLiteralBlockSwitch(state);
                                }
                                int[] iArr2 = state.blockLength;
                                iArr2[0] = iArr2[0] - 1;
                                BitReader.fillBitWindow(br);
                                ringBuffer[state.pos] = (byte) readSymbol(state.hGroup0.codes, state.literalTree, br);
                                state.j++;
                                i3 = state.pos;
                                state.pos = i3 + 1;
                                if (i3 == ringBufferMask) {
                                    state.nextRunningState = 6;
                                    state.bytesToWrite = state.ringBufferSize;
                                    state.bytesWritten = 0;
                                    state.runningState = 12;
                                }
                            }
                        } else {
                            prevByte1 = ringBuffer[(state.pos - 1) & ringBufferMask] & UByte.MAX_VALUE;
                            prevByte2 = ringBuffer[(state.pos - 2) & ringBufferMask] & UByte.MAX_VALUE;
                            while (state.j < state.insertLength) {
                                BitReader.readMoreInput(br);
                                if (state.blockLength[0] == 0) {
                                    decodeLiteralBlockSwitch(state);
                                }
                                int literalTreeIndex = state.contextMap[state.contextMapSlice + (Context.LOOKUP[state.contextLookupOffset2 + prevByte2] | Context.LOOKUP[state.contextLookupOffset1 + prevByte1])] & 255;
                                int[] iArr3 = state.blockLength;
                                iArr3[0] = iArr3[0] - 1;
                                prevByte2 = prevByte1;
                                BitReader.fillBitWindow(br);
                                prevByte1 = readSymbol(state.hGroup0.codes, state.hGroup0.trees[literalTreeIndex], br);
                                ringBuffer[state.pos] = (byte) prevByte1;
                                state.j++;
                                i = state.pos;
                                state.pos = i + 1;
                                if (i == ringBufferMask) {
                                    state.nextRunningState = 6;
                                    state.bytesToWrite = state.ringBufferSize;
                                    state.bytesWritten = 0;
                                    state.runningState = 12;
                                }
                            }
                        }
                        prevByte3 = state.runningState;
                        if (prevByte3 == 6) {
                            state.metaBlockLength -= state.insertLength;
                            if (state.metaBlockLength <= 0) {
                                state.runningState = 3;
                            } else {
                                if (state.distanceCode < 0) {
                                    BitReader.readMoreInput(br);
                                    if (state.blockLength[r13] == 0) {
                                        decodeDistanceBlockSwitch(state);
                                    }
                                    int[] iArr4 = state.blockLength;
                                    iArr4[2] = iArr4[r13] - 1;
                                    BitReader.fillBitWindow(br);
                                    int[] iArr5 = state.hGroup2.codes;
                                    int[] iArr6 = state.hGroup2.trees;
                                    byte[] bArr = state.distContextMap;
                                    int i6 = state.distContextMapSlice;
                                    if (state.copyLength > 4) {
                                        i2 = 3;
                                    } else {
                                        i2 = state.copyLength - 2;
                                    }
                                    state.distanceCode = readSymbol(iArr5, iArr6[bArr[i6 + i2] & UByte.MAX_VALUE], br);
                                    if (state.distanceCode >= state.numDirectDistanceCodes) {
                                        state.distanceCode -= state.numDirectDistanceCodes;
                                        int postfix = state.distanceCode & state.distancePostfixMask;
                                        state.distanceCode >>>= state.distancePostfixBits;
                                        int n = (state.distanceCode >>> 1) + 1;
                                        int offset = (((state.distanceCode & 1) + 2) << n) - 4;
                                        state.distanceCode = state.numDirectDistanceCodes + postfix + ((BitReader.readBits(br, n) + offset) << state.distancePostfixBits);
                                    }
                                }
                                int postfix2 = state.distanceCode;
                                state.distance = translateShortCodes(postfix2, state.distRb, state.distRbIdx);
                                if (state.distance >= 0) {
                                    if (state.maxDistance != state.maxBackwardDistance || state.pos >= state.maxBackwardDistance) {
                                        state.maxDistance = state.maxBackwardDistance;
                                    } else {
                                        state.maxDistance = state.pos;
                                    }
                                    state.copyDst = state.pos;
                                    if (state.distance > state.maxDistance) {
                                        state.runningState = 9;
                                    } else {
                                        if (state.distanceCode > 0) {
                                            state.distRb[state.distRbIdx & 3] = state.distance;
                                            state.distRbIdx++;
                                        }
                                        if (state.copyLength > state.metaBlockLength) {
                                            throw new BrotliRuntimeException("Invalid backward reference");
                                        }
                                        state.j = 0;
                                        state.runningState = 7;
                                        src = (state.pos - state.distance) & ringBufferMask;
                                        int dst = state.pos;
                                        copyLength = state.copyLength - state.j;
                                        if (src + copyLength < ringBufferMask || dst + copyLength >= ringBufferMask) {
                                            while (state.j < state.copyLength) {
                                                ringBuffer[state.pos] = ringBuffer[(state.pos - state.distance) & ringBufferMask];
                                                state.metaBlockLength--;
                                                state.j++;
                                                i4 = state.pos;
                                                state.pos = i4 + 1;
                                                if (i4 == ringBufferMask) {
                                                    state.nextRunningState = 7;
                                                    state.bytesToWrite = state.ringBufferSize;
                                                    state.bytesWritten = 0;
                                                    state.runningState = 12;
                                                }
                                            }
                                        } else {
                                            int k = 0;
                                            while (k < copyLength) {
                                                ringBuffer[dst] = ringBuffer[src];
                                                k++;
                                                dst++;
                                                src++;
                                            }
                                            int k2 = state.j;
                                            state.j = k2 + copyLength;
                                            state.metaBlockLength -= copyLength;
                                            state.pos += copyLength;
                                        }
                                        if (state.runningState == 7) {
                                            state.runningState = 3;
                                        }
                                    }
                                } else {
                                    throw new BrotliRuntimeException("Negative distance");
                                }
                            }
                        }
                    }
                    src2 = src2;
                    break;
                case 3:
                    if (state.metaBlockLength <= 0) {
                        state.runningState = src2;
                        src2 = src2;
                    } else {
                        BitReader.readMoreInput(br);
                        if (state.blockLength[src2] == 0) {
                            decodeCommandBlockSwitch(state);
                        }
                        int[] iArr7 = state.blockLength;
                        iArr7[src2] = iArr7[src2] - src2;
                        BitReader.fillBitWindow(br);
                        int cmdCode2 = readSymbol(state.hGroup1.codes, state.treeCommandOffset, br);
                        rangeIdx = cmdCode2 >>> 6;
                        state.distanceCode = 0;
                        if (rangeIdx >= 2) {
                            rangeIdx -= 2;
                            state.distanceCode = -1;
                        }
                        int insertCode2 = Prefix.INSERT_RANGE_LUT[rangeIdx] + ((cmdCode2 >>> 3) & 7);
                        int copyCode2 = Prefix.COPY_RANGE_LUT[rangeIdx] + (cmdCode2 & 7);
                        state.insertLength = Prefix.INSERT_LENGTH_OFFSET[insertCode2] + BitReader.readBits(br, Prefix.INSERT_LENGTH_N_BITS[insertCode2]);
                        state.copyLength = Prefix.COPY_LENGTH_OFFSET[copyCode2] + BitReader.readBits(br, Prefix.COPY_LENGTH_N_BITS[copyCode2]);
                        state.j = 0;
                        state.runningState = 6;
                        if (state.trivialLiteralContext) {
                            while (state.j < state.insertLength) {
                                BitReader.readMoreInput(br);
                                if (state.blockLength[0] == 0) {
                                    decodeLiteralBlockSwitch(state);
                                }
                                int[] iArr8 = state.blockLength;
                                iArr8[0] = iArr8[0] - 1;
                                BitReader.fillBitWindow(br);
                                ringBuffer[state.pos] = (byte) readSymbol(state.hGroup0.codes, state.literalTree, br);
                                state.j++;
                                i3 = state.pos;
                                state.pos = i3 + 1;
                                if (i3 == ringBufferMask) {
                                    state.nextRunningState = 6;
                                    state.bytesToWrite = state.ringBufferSize;
                                    state.bytesWritten = 0;
                                    state.runningState = 12;
                                }
                            }
                        } else {
                            prevByte1 = ringBuffer[(state.pos - 1) & ringBufferMask] & UByte.MAX_VALUE;
                            prevByte2 = ringBuffer[(state.pos - 2) & ringBufferMask] & UByte.MAX_VALUE;
                            while (state.j < state.insertLength) {
                                BitReader.readMoreInput(br);
                                if (state.blockLength[0] == 0) {
                                    decodeLiteralBlockSwitch(state);
                                }
                                int literalTreeIndex2 = state.contextMap[state.contextMapSlice + (Context.LOOKUP[state.contextLookupOffset2 + prevByte2] | Context.LOOKUP[state.contextLookupOffset1 + prevByte1])] & 255;
                                int[] iArr9 = state.blockLength;
                                iArr9[0] = iArr9[0] - 1;
                                prevByte2 = prevByte1;
                                BitReader.fillBitWindow(br);
                                prevByte1 = readSymbol(state.hGroup0.codes, state.hGroup0.trees[literalTreeIndex2], br);
                                ringBuffer[state.pos] = (byte) prevByte1;
                                state.j++;
                                i = state.pos;
                                state.pos = i + 1;
                                if (i == ringBufferMask) {
                                    state.nextRunningState = 6;
                                    state.bytesToWrite = state.ringBufferSize;
                                    state.bytesWritten = 0;
                                    state.runningState = 12;
                                }
                            }
                        }
                        prevByte3 = state.runningState;
                        if (prevByte3 == 6) {
                            state.metaBlockLength -= state.insertLength;
                            if (state.metaBlockLength <= 0) {
                                state.runningState = 3;
                            } else {
                                if (state.distanceCode < 0) {
                                    BitReader.readMoreInput(br);
                                    if (state.blockLength[r13] == 0) {
                                        decodeDistanceBlockSwitch(state);
                                    }
                                    int[] iArr10 = state.blockLength;
                                    iArr10[2] = iArr10[r13] - 1;
                                    BitReader.fillBitWindow(br);
                                    int[] iArr11 = state.hGroup2.codes;
                                    int[] iArr12 = state.hGroup2.trees;
                                    byte[] bArr2 = state.distContextMap;
                                    int i7 = state.distContextMapSlice;
                                    if (state.copyLength > 4) {
                                        i2 = 3;
                                    } else {
                                        i2 = state.copyLength - 2;
                                    }
                                    state.distanceCode = readSymbol(iArr11, iArr12[bArr2[i7 + i2] & UByte.MAX_VALUE], br);
                                    if (state.distanceCode >= state.numDirectDistanceCodes) {
                                        state.distanceCode -= state.numDirectDistanceCodes;
                                        int postfix3 = state.distanceCode & state.distancePostfixMask;
                                        state.distanceCode >>>= state.distancePostfixBits;
                                        int n2 = (state.distanceCode >>> 1) + 1;
                                        int offset2 = (((state.distanceCode & 1) + 2) << n2) - 4;
                                        state.distanceCode = state.numDirectDistanceCodes + postfix3 + ((BitReader.readBits(br, n2) + offset2) << state.distancePostfixBits);
                                    }
                                }
                                int postfix4 = state.distanceCode;
                                state.distance = translateShortCodes(postfix4, state.distRb, state.distRbIdx);
                                if (state.distance >= 0) {
                                    if (state.maxDistance != state.maxBackwardDistance) {
                                        state.maxDistance = state.maxBackwardDistance;
                                    } else {
                                        state.maxDistance = state.maxBackwardDistance;
                                    }
                                    state.copyDst = state.pos;
                                    if (state.distance > state.maxDistance) {
                                        state.runningState = 9;
                                    } else {
                                        if (state.distanceCode > 0) {
                                            state.distRb[state.distRbIdx & 3] = state.distance;
                                            state.distRbIdx++;
                                        }
                                        if (state.copyLength > state.metaBlockLength) {
                                            throw new BrotliRuntimeException("Invalid backward reference");
                                        }
                                        state.j = 0;
                                        state.runningState = 7;
                                        src = (state.pos - state.distance) & ringBufferMask;
                                        int dst2 = state.pos;
                                        copyLength = state.copyLength - state.j;
                                        if (src + copyLength < ringBufferMask) {
                                            while (state.j < state.copyLength) {
                                                ringBuffer[state.pos] = ringBuffer[(state.pos - state.distance) & ringBufferMask];
                                                state.metaBlockLength--;
                                                state.j++;
                                                i4 = state.pos;
                                                state.pos = i4 + 1;
                                                if (i4 == ringBufferMask) {
                                                    state.nextRunningState = 7;
                                                    state.bytesToWrite = state.ringBufferSize;
                                                    state.bytesWritten = 0;
                                                    state.runningState = 12;
                                                }
                                            }
                                        } else {
                                            while (state.j < state.copyLength) {
                                                ringBuffer[state.pos] = ringBuffer[(state.pos - state.distance) & ringBufferMask];
                                                state.metaBlockLength--;
                                                state.j++;
                                                i4 = state.pos;
                                                state.pos = i4 + 1;
                                                if (i4 == ringBufferMask) {
                                                    state.nextRunningState = 7;
                                                    state.bytesToWrite = state.ringBufferSize;
                                                    state.bytesWritten = 0;
                                                    state.runningState = 12;
                                                }
                                            }
                                        }
                                        if (state.runningState == 7) {
                                            state.runningState = 3;
                                        }
                                    }
                                } else {
                                    throw new BrotliRuntimeException("Negative distance");
                                }
                            }
                        }
                    }
                    src2 = src2;
                    break;
                case 4:
                    while (state.metaBlockLength > 0) {
                        BitReader.readMoreInput(br);
                        BitReader.readBits(br, 8);
                        state.metaBlockLength -= src2;
                    }
                    state.runningState = src2;
                    src2 = src2;
                    src2 = src2;
                    break;
                case 5:
                    copyUncompressedData(state);
                    src2 = src2;
                    src2 = src2;
                    break;
                case 6:
                    if (state.trivialLiteralContext) {
                        while (state.j < state.insertLength) {
                            BitReader.readMoreInput(br);
                            if (state.blockLength[0] == 0) {
                                decodeLiteralBlockSwitch(state);
                            }
                            int[] iArr13 = state.blockLength;
                            iArr13[0] = iArr13[0] - 1;
                            BitReader.fillBitWindow(br);
                            ringBuffer[state.pos] = (byte) readSymbol(state.hGroup0.codes, state.literalTree, br);
                            state.j++;
                            i3 = state.pos;
                            state.pos = i3 + 1;
                            if (i3 == ringBufferMask) {
                                state.nextRunningState = 6;
                                state.bytesToWrite = state.ringBufferSize;
                                state.bytesWritten = 0;
                                state.runningState = 12;
                            }
                        }
                    } else {
                        prevByte1 = ringBuffer[(state.pos - 1) & ringBufferMask] & UByte.MAX_VALUE;
                        prevByte2 = ringBuffer[(state.pos - 2) & ringBufferMask] & UByte.MAX_VALUE;
                        while (state.j < state.insertLength) {
                            BitReader.readMoreInput(br);
                            if (state.blockLength[0] == 0) {
                                decodeLiteralBlockSwitch(state);
                            }
                            int literalTreeIndex3 = state.contextMap[state.contextMapSlice + (Context.LOOKUP[state.contextLookupOffset2 + prevByte2] | Context.LOOKUP[state.contextLookupOffset1 + prevByte1])] & 255;
                            int[] iArr14 = state.blockLength;
                            iArr14[0] = iArr14[0] - 1;
                            prevByte2 = prevByte1;
                            BitReader.fillBitWindow(br);
                            prevByte1 = readSymbol(state.hGroup0.codes, state.hGroup0.trees[literalTreeIndex3], br);
                            ringBuffer[state.pos] = (byte) prevByte1;
                            state.j++;
                            i = state.pos;
                            state.pos = i + 1;
                            if (i == ringBufferMask) {
                                state.nextRunningState = 6;
                                state.bytesToWrite = state.ringBufferSize;
                                state.bytesWritten = 0;
                                state.runningState = 12;
                            }
                        }
                    }
                    prevByte3 = state.runningState;
                    if (prevByte3 == 6) {
                        state.metaBlockLength -= state.insertLength;
                        if (state.metaBlockLength <= 0) {
                            state.runningState = 3;
                        } else {
                            if (state.distanceCode < 0) {
                                BitReader.readMoreInput(br);
                                if (state.blockLength[r13] == 0) {
                                    decodeDistanceBlockSwitch(state);
                                }
                                int[] iArr15 = state.blockLength;
                                iArr15[2] = iArr15[r13] - 1;
                                BitReader.fillBitWindow(br);
                                int[] iArr16 = state.hGroup2.codes;
                                int[] iArr17 = state.hGroup2.trees;
                                byte[] bArr3 = state.distContextMap;
                                int i8 = state.distContextMapSlice;
                                if (state.copyLength > 4) {
                                    i2 = 3;
                                } else {
                                    i2 = state.copyLength - 2;
                                }
                                state.distanceCode = readSymbol(iArr16, iArr17[bArr3[i8 + i2] & UByte.MAX_VALUE], br);
                                if (state.distanceCode >= state.numDirectDistanceCodes) {
                                    state.distanceCode -= state.numDirectDistanceCodes;
                                    int postfix5 = state.distanceCode & state.distancePostfixMask;
                                    state.distanceCode >>>= state.distancePostfixBits;
                                    int n3 = (state.distanceCode >>> 1) + 1;
                                    int offset3 = (((state.distanceCode & 1) + 2) << n3) - 4;
                                    state.distanceCode = state.numDirectDistanceCodes + postfix5 + ((BitReader.readBits(br, n3) + offset3) << state.distancePostfixBits);
                                }
                            }
                            int postfix6 = state.distanceCode;
                            state.distance = translateShortCodes(postfix6, state.distRb, state.distRbIdx);
                            if (state.distance >= 0) {
                                if (state.maxDistance != state.maxBackwardDistance) {
                                    state.maxDistance = state.maxBackwardDistance;
                                } else {
                                    state.maxDistance = state.maxBackwardDistance;
                                }
                                state.copyDst = state.pos;
                                if (state.distance > state.maxDistance) {
                                    state.runningState = 9;
                                } else {
                                    if (state.distanceCode > 0) {
                                        state.distRb[state.distRbIdx & 3] = state.distance;
                                        state.distRbIdx++;
                                    }
                                    if (state.copyLength > state.metaBlockLength) {
                                        throw new BrotliRuntimeException("Invalid backward reference");
                                    }
                                    state.j = 0;
                                    state.runningState = 7;
                                    src = (state.pos - state.distance) & ringBufferMask;
                                    int dst3 = state.pos;
                                    copyLength = state.copyLength - state.j;
                                    if (src + copyLength < ringBufferMask) {
                                        while (state.j < state.copyLength) {
                                            ringBuffer[state.pos] = ringBuffer[(state.pos - state.distance) & ringBufferMask];
                                            state.metaBlockLength--;
                                            state.j++;
                                            i4 = state.pos;
                                            state.pos = i4 + 1;
                                            if (i4 == ringBufferMask) {
                                                state.nextRunningState = 7;
                                                state.bytesToWrite = state.ringBufferSize;
                                                state.bytesWritten = 0;
                                                state.runningState = 12;
                                            }
                                        }
                                    } else {
                                        while (state.j < state.copyLength) {
                                            ringBuffer[state.pos] = ringBuffer[(state.pos - state.distance) & ringBufferMask];
                                            state.metaBlockLength--;
                                            state.j++;
                                            i4 = state.pos;
                                            state.pos = i4 + 1;
                                            if (i4 == ringBufferMask) {
                                                state.nextRunningState = 7;
                                                state.bytesToWrite = state.ringBufferSize;
                                                state.bytesWritten = 0;
                                                state.runningState = 12;
                                            }
                                        }
                                    }
                                    if (state.runningState == 7) {
                                        state.runningState = 3;
                                    }
                                }
                            } else {
                                throw new BrotliRuntimeException("Negative distance");
                            }
                        }
                    }
                    src2 = src2;
                    break;
                case 7:
                    src2 = src2;
                    src = (state.pos - state.distance) & ringBufferMask;
                    int dst4 = state.pos;
                    copyLength = state.copyLength - state.j;
                    if (src + copyLength < ringBufferMask) {
                        while (state.j < state.copyLength) {
                            ringBuffer[state.pos] = ringBuffer[(state.pos - state.distance) & ringBufferMask];
                            state.metaBlockLength--;
                            state.j++;
                            i4 = state.pos;
                            state.pos = i4 + 1;
                            if (i4 == ringBufferMask) {
                                state.nextRunningState = 7;
                                state.bytesToWrite = state.ringBufferSize;
                                state.bytesWritten = 0;
                                state.runningState = 12;
                            }
                        }
                    } else {
                        while (state.j < state.copyLength) {
                            ringBuffer[state.pos] = ringBuffer[(state.pos - state.distance) & ringBufferMask];
                            state.metaBlockLength--;
                            state.j++;
                            i4 = state.pos;
                            state.pos = i4 + 1;
                            if (i4 == ringBufferMask) {
                                state.nextRunningState = 7;
                                state.bytesToWrite = state.ringBufferSize;
                                state.bytesWritten = 0;
                                state.runningState = 12;
                            }
                        }
                    }
                    if (state.runningState == 7) {
                        state.runningState = 3;
                    }
                    src2 = src2;
                    break;
                case 8:
                    System.arraycopy(ringBuffer, state.ringBufferSize, ringBuffer, 0, state.copyDst - state.ringBufferSize);
                    state.runningState = 3;
                    src2 = src2;
                    src2 = src2;
                    break;
                case 9:
                    if (state.copyLength >= 4 && state.copyLength <= 24) {
                        int offset4 = Dictionary.OFFSETS_BY_LENGTH[state.copyLength];
                        int wordId = (state.distance - state.maxDistance) - 1;
                        int shift = Dictionary.SIZE_BITS_BY_LENGTH[state.copyLength];
                        int mask = (src2 << shift) - 1;
                        int wordIdx = wordId & mask;
                        int transformIdx = wordId >>> shift;
                        int offset5 = offset4 + (state.copyLength * wordIdx);
                        if (transformIdx < Transform.TRANSFORMS.length) {
                            int offset6 = state.copyDst;
                            int len = Transform.transformDictionaryWord(ringBuffer, offset6, Dictionary.getData(), offset5, state.copyLength, Transform.TRANSFORMS[transformIdx]);
                            int offset7 = state.copyDst;
                            state.copyDst = offset7 + len;
                            state.pos += len;
                            state.metaBlockLength -= len;
                            if (state.copyDst >= state.ringBufferSize) {
                                state.nextRunningState = 8;
                                state.bytesToWrite = state.ringBufferSize;
                                state.bytesWritten = 0;
                                state.runningState = 12;
                                src2 = src2;
                            } else {
                                state.runningState = 3;
                                src2 = src2;
                            }
                            src2 = src2;
                        } else {
                            throw new BrotliRuntimeException("Invalid backward reference");
                        }
                    } else {
                        throw new BrotliRuntimeException("Invalid backward reference");
                    }
                    break;
                case 10:
                case 11:
                default:
                    throw new BrotliRuntimeException("Unexpected state " + state.runningState);
                case 12:
                    if (writeRingBuffer(state)) {
                        if (state.pos >= state.maxBackwardDistance) {
                            state.maxDistance = state.maxBackwardDistance;
                        }
                        state.pos &= ringBufferMask;
                        state.runningState = state.nextRunningState;
                        src2 = src2;
                        src2 = src2;
                    } else {
                        return;
                    }
                    break;
            }
        }
        boolean z = src2;
        if (state.runningState == 10) {
            if (state.metaBlockLength < 0) {
                throw new BrotliRuntimeException("Invalid metablock length");
            }
            BitReader.jumpToByteBoundary(br);
            BitReader.checkHealth(state.br, z);
        }
    }
}
