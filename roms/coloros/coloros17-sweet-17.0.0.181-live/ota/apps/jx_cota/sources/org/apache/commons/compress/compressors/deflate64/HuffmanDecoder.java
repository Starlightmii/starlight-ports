package org.apache.commons.compress.compressors.deflate64;

import a0.c;
import com.heytap.mcssdk.constant.MessageConstant;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.a;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.utils.BitInputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.ExactMath;

/* JADX INFO: loaded from: classes.dex */
class HuffmanDecoder implements Closeable {
    private static final int[] FIXED_DISTANCE;
    private static final int[] FIXED_LITERALS;
    private boolean finalBlock;
    private final InputStream in;
    private final DecodingMemory memory;
    private BitInputStream reader;
    private DecoderState state;
    private static final short[] RUN_LENGTH_TABLE = {96, 128, 160, 192, 224, 256, 288, 320, 353, 417, 481, 545, 610, 738, 866, 994, 1123, 1379, 1635, 1891, 2148, 2660, 3172, 3684, 4197, 5221, 6245, 7269, 112};
    private static final int[] DISTANCE_TABLE = {16, 32, 48, 64, 81, 113, 146, 210, 275, 403, 532, 788, 1045, 1557, 2070, 3094, 4119, 6167, 8216, MessageConstant.CommandId.COMMAND_SEND_INSTANT_ACK, 16409, 24601, 32794, 49178, 65563, 98331, 131100, 196636, 262173, 393245, 524318, 786462};
    private static final int[] CODE_LENGTHS_ORDER = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    public static final class BinaryTreeNode {
        private final int bits;
        BinaryTreeNode leftNode;
        int literal;
        BinaryTreeNode rightNode;

        public void leaf(int i7) {
            this.literal = i7;
            this.leftNode = null;
            this.rightNode = null;
        }

        public BinaryTreeNode left() {
            if (this.leftNode == null && this.literal == -1) {
                this.leftNode = new BinaryTreeNode(this.bits + 1);
            }
            return this.leftNode;
        }

        public BinaryTreeNode right() {
            if (this.rightNode == null && this.literal == -1) {
                this.rightNode = new BinaryTreeNode(this.bits + 1);
            }
            return this.rightNode;
        }

        private BinaryTreeNode(int i7) {
            this.literal = -1;
            this.bits = i7;
        }
    }

    public static abstract class DecoderState {
        private DecoderState() {
        }

        public abstract int available();

        public abstract boolean hasData();

        public abstract int read(byte[] bArr, int i7, int i10);

        public abstract HuffmanState state();
    }

    public static final class DecodingMemory {
        private final int mask;
        private final byte[] memory;
        private int wHead;
        private boolean wrappedAround;

        private int incCounter(int i7) {
            int i10 = (i7 + 1) & this.mask;
            if (!this.wrappedAround && i10 < i7) {
                this.wrappedAround = true;
            }
            return i10;
        }

        public byte add(byte b10) {
            byte[] bArr = this.memory;
            int i7 = this.wHead;
            bArr[i7] = b10;
            this.wHead = incCounter(i7);
            return b10;
        }

        public void recordToBuffer(int i7, int i10, byte[] bArr) {
            if (i7 > this.memory.length) {
                throw new IllegalStateException(a.f(i7, "Illegal distance parameter: "));
            }
            int i11 = this.wHead;
            int iIncCounter = (i11 - i7) & this.mask;
            if (!this.wrappedAround && iIncCounter >= i11) {
                throw new IllegalStateException(a.f(i7, "Attempt to read beyond memory: dist="));
            }
            int i12 = 0;
            while (i12 < i10) {
                bArr[i12] = add(this.memory[iIncCounter]);
                i12++;
                iIncCounter = incCounter(iIncCounter);
            }
        }

        private DecodingMemory() {
            this(16);
        }

        private DecodingMemory(int i7) {
            byte[] bArr = new byte[1 << i7];
            this.memory = bArr;
            this.mask = bArr.length - 1;
        }

        public void add(byte[] bArr, int i7, int i10) {
            for (int i11 = i7; i11 < i7 + i10; i11++) {
                add(bArr[i11]);
            }
        }
    }

    public final class HuffmanCodes extends DecoderState {
        private final BinaryTreeNode distanceTree;
        private boolean endOfBlock;
        private final BinaryTreeNode lengthTree;
        private byte[] runBuffer;
        private int runBufferLength;
        private int runBufferPos;
        private final HuffmanState state;

        public HuffmanCodes(HuffmanState huffmanState, int[] iArr, int[] iArr2) {
            super();
            this.runBuffer = ByteUtils.EMPTY_BYTE_ARRAY;
            this.state = huffmanState;
            this.lengthTree = HuffmanDecoder.buildTree(iArr);
            this.distanceTree = HuffmanDecoder.buildTree(iArr2);
        }

        private int copyFromRunBuffer(byte[] bArr, int i7, int i10) {
            int i11 = this.runBufferLength - this.runBufferPos;
            if (i11 <= 0) {
                return 0;
            }
            int iMin = Math.min(i10, i11);
            System.arraycopy(this.runBuffer, this.runBufferPos, bArr, i7, iMin);
            this.runBufferPos += iMin;
            return iMin;
        }

        private int decodeNext(byte[] bArr, int i7, int i10) {
            if (this.endOfBlock) {
                return -1;
            }
            int iCopyFromRunBuffer = copyFromRunBuffer(bArr, i7, i10);
            while (iCopyFromRunBuffer < i10) {
                int iNextSymbol = HuffmanDecoder.nextSymbol(HuffmanDecoder.this.reader, this.lengthTree);
                if (iNextSymbol >= 256) {
                    if (iNextSymbol <= 256) {
                        this.endOfBlock = true;
                        break;
                    }
                    short s9 = HuffmanDecoder.RUN_LENGTH_TABLE[iNextSymbol - 257];
                    int iAdd = ExactMath.add(s9 >>> 5, HuffmanDecoder.this.readBits(s9 & 31));
                    int i11 = HuffmanDecoder.DISTANCE_TABLE[HuffmanDecoder.nextSymbol(HuffmanDecoder.this.reader, this.distanceTree)];
                    int iAdd2 = ExactMath.add(i11 >>> 4, HuffmanDecoder.this.readBits(i11 & 15));
                    if (this.runBuffer.length < iAdd) {
                        this.runBuffer = new byte[iAdd];
                    }
                    this.runBufferLength = iAdd;
                    this.runBufferPos = 0;
                    HuffmanDecoder.this.memory.recordToBuffer(iAdd2, iAdd, this.runBuffer);
                    iCopyFromRunBuffer += copyFromRunBuffer(bArr, i7 + iCopyFromRunBuffer, i10 - iCopyFromRunBuffer);
                } else {
                    bArr[iCopyFromRunBuffer + i7] = HuffmanDecoder.this.memory.add((byte) iNextSymbol);
                    iCopyFromRunBuffer++;
                }
            }
            return iCopyFromRunBuffer;
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public int available() {
            return this.runBufferLength - this.runBufferPos;
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public boolean hasData() {
            return !this.endOfBlock;
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public int read(byte[] bArr, int i7, int i10) {
            if (i10 == 0) {
                return 0;
            }
            return decodeNext(bArr, i7, i10);
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public HuffmanState state() {
            return this.endOfBlock ? HuffmanState.INITIAL : this.state;
        }
    }

    public static final class InitialState extends DecoderState {
        private InitialState() {
            super();
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public int available() {
            return 0;
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public boolean hasData() {
            return false;
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public int read(byte[] bArr, int i7, int i10) {
            if (i10 == 0) {
                return 0;
            }
            throw new IllegalStateException("Cannot read in this state");
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public HuffmanState state() {
            return HuffmanState.INITIAL;
        }
    }

    public final class UncompressedState extends DecoderState {
        private final long blockLength;
        private long read;

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public int available() {
            return (int) Math.min(this.blockLength - this.read, HuffmanDecoder.this.reader.bitsAvailable() / 8);
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public boolean hasData() {
            return this.read < this.blockLength;
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public int read(byte[] bArr, int i7, int i10) throws IOException {
            int i11;
            int i12 = 0;
            if (i10 == 0) {
                return 0;
            }
            int iMin = (int) Math.min(this.blockLength - this.read, i10);
            while (i12 < iMin) {
                if (HuffmanDecoder.this.reader.bitsCached() > 0) {
                    bArr[i7 + i12] = HuffmanDecoder.this.memory.add((byte) HuffmanDecoder.this.readBits(8));
                    i11 = 1;
                } else {
                    int i13 = i7 + i12;
                    i11 = HuffmanDecoder.this.in.read(bArr, i13, iMin - i12);
                    if (i11 == -1) {
                        throw new EOFException("Truncated Deflate64 Stream");
                    }
                    HuffmanDecoder.this.memory.add(bArr, i13, i11);
                }
                this.read += (long) i11;
                i12 += i11;
            }
            return iMin;
        }

        @Override // org.apache.commons.compress.compressors.deflate64.HuffmanDecoder.DecoderState
        public HuffmanState state() {
            return this.read < this.blockLength ? HuffmanState.STORED : HuffmanState.INITIAL;
        }

        private UncompressedState(long j) {
            super();
            this.blockLength = j;
        }
    }

    static {
        int[] iArr = new int[288];
        FIXED_LITERALS = iArr;
        Arrays.fill(iArr, 0, 144, 8);
        Arrays.fill(iArr, 144, CpioConstants.C_IRUSR, 9);
        Arrays.fill(iArr, CpioConstants.C_IRUSR, 280, 7);
        Arrays.fill(iArr, 280, 288, 8);
        int[] iArr2 = new int[32];
        FIXED_DISTANCE = iArr2;
        Arrays.fill(iArr2, 5);
    }

    public HuffmanDecoder(InputStream inputStream) {
        this.memory = new DecodingMemory();
        this.reader = new BitInputStream(inputStream, ByteOrder.LITTLE_ENDIAN);
        this.in = inputStream;
        this.state = new InitialState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BinaryTreeNode buildTree(int[] iArr) {
        int[] codes = getCodes(iArr);
        int i7 = 0;
        BinaryTreeNode binaryTreeNode = new BinaryTreeNode(i7);
        while (i7 < iArr.length) {
            int i10 = iArr[i7];
            if (i10 != 0) {
                int i11 = i10 - 1;
                int i12 = codes[i11];
                BinaryTreeNode binaryTreeNodeLeft = binaryTreeNode;
                for (int i13 = i11; i13 >= 0; i13--) {
                    binaryTreeNodeLeft = ((1 << i13) & i12) == 0 ? binaryTreeNodeLeft.left() : binaryTreeNodeLeft.right();
                    if (binaryTreeNodeLeft == null) {
                        throw new IllegalStateException("node doesn't exist in Huffman tree");
                    }
                }
                binaryTreeNodeLeft.leaf(i7);
                codes[i11] = codes[i11] + 1;
            }
            i7++;
        }
        return binaryTreeNode;
    }

    private static int[] getCodes(int[] iArr) {
        int[] iArr2 = new int[65];
        int iMax = 0;
        for (int i7 : iArr) {
            if (i7 < 0 || i7 > 64) {
                throw new IllegalArgumentException(c.l("Invalid code ", i7, " in literal table"));
            }
            iMax = Math.max(iMax, i7);
            iArr2[i7] = iArr2[i7] + 1;
        }
        int i10 = iMax + 1;
        int[] iArrCopyOf = Arrays.copyOf(iArr2, i10);
        int[] iArr3 = new int[i10];
        int i11 = 0;
        for (int i12 = 0; i12 <= iMax; i12++) {
            i11 = (i11 + iArrCopyOf[i12]) << 1;
            iArr3[i12] = i11;
        }
        return iArr3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int nextSymbol(BitInputStream bitInputStream, BinaryTreeNode binaryTreeNode) {
        while (binaryTreeNode != null && binaryTreeNode.literal == -1) {
            binaryTreeNode = readBits(bitInputStream, 1) == 0 ? binaryTreeNode.leftNode : binaryTreeNode.rightNode;
        }
        if (binaryTreeNode != null) {
            return binaryTreeNode.literal;
        }
        return -1;
    }

    private static void populateDynamicTables(BitInputStream bitInputStream, int[] iArr, int[] iArr2) throws IOException {
        long bits;
        int bits2 = (int) (readBits(bitInputStream, 4) + 4);
        int[] iArr3 = new int[19];
        for (int i7 = 0; i7 < bits2; i7++) {
            iArr3[CODE_LENGTHS_ORDER[i7]] = (int) readBits(bitInputStream, 3);
        }
        BinaryTreeNode binaryTreeNodeBuildTree = buildTree(iArr3);
        int length = iArr.length + iArr2.length;
        int[] iArr4 = new int[length];
        int i10 = -1;
        int i11 = 0;
        int bits3 = 0;
        while (i11 < length) {
            if (bits3 > 0) {
                iArr4[i11] = i10;
                bits3--;
                i11++;
            } else {
                int iNextSymbol = nextSymbol(bitInputStream, binaryTreeNodeBuildTree);
                if (iNextSymbol < 16) {
                    iArr4[i11] = iNextSymbol;
                    i11++;
                    i10 = iNextSymbol;
                } else {
                    long j = 3;
                    switch (iNextSymbol) {
                        case 16:
                            bits3 = (int) (readBits(bitInputStream, 2) + 3);
                            continue;
                        case 17:
                            bits = readBits(bitInputStream, 3);
                            break;
                        case 18:
                            bits = readBits(bitInputStream, 7);
                            j = 11;
                            break;
                        default:
                            continue;
                    }
                    bits3 = (int) (bits + j);
                    i10 = 0;
                }
            }
        }
        System.arraycopy(iArr4, 0, iArr, 0, iArr.length);
        System.arraycopy(iArr4, iArr.length, iArr2, 0, iArr2.length);
    }

    private static long readBits(BitInputStream bitInputStream, int i7) throws IOException {
        long bits = bitInputStream.readBits(i7);
        if (bits != -1) {
            return bits;
        }
        throw new EOFException("Truncated Deflate64 Stream");
    }

    private int[][] readDynamicTables() throws IOException {
        int[][] iArr = {new int[(int) (readBits(5) + 257)], new int[(int) (readBits(5) + 1)]};
        populateDynamicTables(this.reader, iArr[0], iArr[1]);
        return iArr;
    }

    private void switchToUncompressedState() {
        this.reader.alignWithByteBoundary();
        long bits = readBits(16);
        if ((WebSocketProtocol.PAYLOAD_SHORT_MAX & (bits ^ WebSocketProtocol.PAYLOAD_SHORT_MAX)) != readBits(16)) {
            throw new IllegalStateException("Illegal LEN / NLEN values");
        }
        this.state = new UncompressedState(bits);
    }

    public int available() {
        return this.state.available();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.state = new InitialState();
        this.reader = null;
    }

    public int decode(byte[] bArr) {
        return decode(bArr, 0, bArr.length);
    }

    public long getBytesRead() {
        return this.reader.getBytesRead();
    }

    public int decode(byte[] bArr, int i7, int i10) {
        while (true) {
            if (this.finalBlock && !this.state.hasData()) {
                return -1;
            }
            if (this.state.state() == HuffmanState.INITIAL) {
                this.finalBlock = readBits(1) == 1;
                int bits = (int) readBits(2);
                if (bits == 0) {
                    switchToUncompressedState();
                } else if (bits == 1) {
                    this.state = new HuffmanCodes(HuffmanState.FIXED_CODES, FIXED_LITERALS, FIXED_DISTANCE);
                } else {
                    if (bits != 2) {
                        throw new IllegalStateException(a.f(bits, "Unsupported compression: "));
                    }
                    int[][] dynamicTables = readDynamicTables();
                    this.state = new HuffmanCodes(HuffmanState.DYNAMIC_CODES, dynamicTables[0], dynamicTables[1]);
                }
            } else {
                int i11 = this.state.read(bArr, i7, i10);
                if (i11 != 0) {
                    return i11;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long readBits(int i7) {
        return readBits(this.reader, i7);
    }
}
