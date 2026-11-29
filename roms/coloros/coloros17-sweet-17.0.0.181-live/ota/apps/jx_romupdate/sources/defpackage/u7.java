package defpackage;

import com.heytap.mcssdk.constant.MessageConstant;
import com.heytap.msp.push.mode.ErrorCode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.utils.BitInputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.ExactMath;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class u7 implements Closeable {
    private static final int[] FIXED_DISTANCE;
    private static final int[] FIXED_LITERALS;
    private boolean finalBlock;
    private final InputStream in;
    private final c memory;
    private BitInputStream reader;
    private b state;
    private static final short[] RUN_LENGTH_TABLE = {96, 128, 160, 192, 224, 256, 288, 320, 353, 417, 481, 545, 610, 738, 866, 994, 1123, 1379, 1635, 1891, 2148, 2660, 3172, 3684, 4197, 5221, 6245, 7269, 112};
    private static final int[] DISTANCE_TABLE = {16, 32, 48, 64, 81, 113, 146, 210, 275, 403, 532, 788, 1045, 1557, 2070, 3094, 4119, 6167, 8216, MessageConstant.CommandId.COMMAND_SEND_INSTANT_ACK, 16409, 24601, 32794, 49178, 65563, 98331, 131100, 196636, 262173, 393245, 524318, 786462};
    private static final int[] CODE_LENGTHS_ORDER = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class a {
        private final int bits;
        a leftNode;
        int literal;
        a rightNode;

        private a(int i) {
            this.literal = -1;
            this.bits = i;
        }

        public void leaf(int i) {
            this.literal = i;
            this.leftNode = null;
            this.rightNode = null;
        }

        public a left() {
            if (this.leftNode == null && this.literal == -1) {
                this.leftNode = new a(this.bits + 1);
            }
            return this.leftNode;
        }

        public a right() {
            if (this.rightNode == null && this.literal == -1) {
                this.rightNode = new a(this.bits + 1);
            }
            return this.rightNode;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static abstract class b {
        private b() {
        }

        public abstract int available();

        public abstract boolean hasData();

        public abstract int read(byte[] bArr, int i, int i2);

        public abstract v7 state();
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public final class d extends b {
        private final a distanceTree;
        private boolean endOfBlock;
        private final a lengthTree;
        private byte[] runBuffer;
        private int runBufferLength;
        private int runBufferPos;
        private final v7 state;

        public d(v7 v7Var, int[] iArr, int[] iArr2) {
            super();
            this.runBuffer = ByteUtils.EMPTY_BYTE_ARRAY;
            this.state = v7Var;
            this.lengthTree = u7.buildTree(iArr);
            this.distanceTree = u7.buildTree(iArr2);
        }

        private int copyFromRunBuffer(byte[] bArr, int i, int i2) {
            int i3 = this.runBufferLength - this.runBufferPos;
            if (i3 <= 0) {
                return 0;
            }
            int iMin = Math.min(i2, i3);
            System.arraycopy(this.runBuffer, this.runBufferPos, bArr, i, iMin);
            this.runBufferPos += iMin;
            return iMin;
        }

        private int decodeNext(byte[] bArr, int i, int i2) {
            if (this.endOfBlock) {
                return -1;
            }
            int iCopyFromRunBuffer = copyFromRunBuffer(bArr, i, i2);
            while (iCopyFromRunBuffer < i2) {
                int iNextSymbol = u7.nextSymbol(u7.this.reader, this.lengthTree);
                if (iNextSymbol >= 256) {
                    if (iNextSymbol <= 256) {
                        this.endOfBlock = true;
                        break;
                    }
                    short s = u7.RUN_LENGTH_TABLE[iNextSymbol - 257];
                    int iAdd = ExactMath.add(s >>> 5, u7.this.readBits(s & 31));
                    int i3 = u7.DISTANCE_TABLE[u7.nextSymbol(u7.this.reader, this.distanceTree)];
                    int iAdd2 = ExactMath.add(i3 >>> 4, u7.this.readBits(i3 & 15));
                    if (this.runBuffer.length < iAdd) {
                        this.runBuffer = new byte[iAdd];
                    }
                    this.runBufferLength = iAdd;
                    this.runBufferPos = 0;
                    u7.this.memory.recordToBuffer(iAdd2, iAdd, this.runBuffer);
                    iCopyFromRunBuffer += copyFromRunBuffer(bArr, i + iCopyFromRunBuffer, i2 - iCopyFromRunBuffer);
                } else {
                    bArr[iCopyFromRunBuffer + i] = u7.this.memory.add((byte) iNextSymbol);
                    iCopyFromRunBuffer++;
                }
            }
            return iCopyFromRunBuffer;
        }

        @Override // u7.b
        public int available() {
            return this.runBufferLength - this.runBufferPos;
        }

        @Override // u7.b
        public boolean hasData() {
            return !this.endOfBlock;
        }

        @Override // u7.b
        public int read(byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            return decodeNext(bArr, i, i2);
        }

        @Override // u7.b
        public v7 state() {
            return this.endOfBlock ? v7.INITIAL : this.state;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class e extends b {
        private e() {
            super();
        }

        @Override // u7.b
        public int available() {
            return 0;
        }

        @Override // u7.b
        public boolean hasData() {
            return false;
        }

        @Override // u7.b
        public int read(byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            k3.k("Cannot read in this state");
            return 0;
        }

        @Override // u7.b
        public v7 state() {
            return v7.INITIAL;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public final class f extends b {
        private final long blockLength;
        private long read;

        private f(long j) {
            super();
            this.blockLength = j;
        }

        @Override // u7.b
        public int available() {
            return (int) Math.min(this.blockLength - this.read, u7.this.reader.bitsAvailable() / 8);
        }

        @Override // u7.b
        public boolean hasData() {
            return this.read < this.blockLength;
        }

        @Override // u7.b
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            int i4 = 0;
            if (i2 == 0) {
                return 0;
            }
            int iMin = (int) Math.min(this.blockLength - this.read, i2);
            while (i4 < iMin) {
                int iBitsCached = u7.this.reader.bitsCached();
                u7 u7Var = u7.this;
                if (iBitsCached > 0) {
                    bArr[i + i4] = u7.this.memory.add((byte) u7Var.readBits(8));
                    i3 = 1;
                } else {
                    InputStream inputStream = u7Var.in;
                    int i5 = i + i4;
                    i3 = inputStream.read(bArr, i5, iMin - i4);
                    if (i3 == -1) {
                        throw new EOFException("Truncated Deflate64 Stream");
                    }
                    u7.this.memory.add(bArr, i5, i3);
                }
                this.read += (long) i3;
                i4 += i3;
            }
            return iMin;
        }

        @Override // u7.b
        public v7 state() {
            return this.read < this.blockLength ? v7.STORED : v7.INITIAL;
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

    public u7(InputStream inputStream) {
        this.memory = new c();
        this.reader = new BitInputStream(inputStream, ByteOrder.LITTLE_ENDIAN);
        this.in = inputStream;
        this.state = new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a buildTree(int[] iArr) {
        int[] codes = getCodes(iArr);
        int i = 0;
        a aVar = new a(i);
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 != 0) {
                int i3 = i2 - 1;
                int i4 = codes[i3];
                a aVarLeft = aVar;
                for (int i5 = i3; i5 >= 0; i5--) {
                    aVarLeft = ((1 << i5) & i4) == 0 ? aVarLeft.left() : aVarLeft.right();
                    if (aVarLeft == null) {
                        k3.k("node doesn't exist in Huffman tree");
                        return null;
                    }
                }
                aVarLeft.leaf(i);
                codes[i3] = codes[i3] + 1;
            }
            i++;
        }
        return aVar;
    }

    private static int[] getCodes(int[] iArr) {
        int[] iArr2 = new int[65];
        int iMax = 0;
        for (int i : iArr) {
            if (i < 0 || i > 64) {
                k3.w(a9.b("Invalid code ", i, " in literal table"));
                return null;
            }
            iMax = Math.max(iMax, i);
            iArr2[i] = iArr2[i] + 1;
        }
        int i2 = iMax + 1;
        int[] iArrCopyOf = Arrays.copyOf(iArr2, i2);
        int[] iArr3 = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 <= iMax; i4++) {
            i3 = (i3 + iArrCopyOf[i4]) << 1;
            iArr3[i4] = i3;
        }
        return iArr3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int nextSymbol(BitInputStream bitInputStream, a aVar) {
        while (aVar != null && aVar.literal == -1) {
            aVar = readBits(bitInputStream, 1) == 0 ? aVar.leftNode : aVar.rightNode;
        }
        if (aVar != null) {
            return aVar.literal;
        }
        return -1;
    }

    private static void populateDynamicTables(BitInputStream bitInputStream, int[] iArr, int[] iArr2) throws IOException {
        long bits;
        int bits2 = (int) (readBits(bitInputStream, 4) + 4);
        int[] iArr3 = new int[19];
        for (int i = 0; i < bits2; i++) {
            iArr3[CODE_LENGTHS_ORDER[i]] = (int) readBits(bitInputStream, 3);
        }
        a aVarBuildTree = buildTree(iArr3);
        int length = iArr.length + iArr2.length;
        int[] iArr4 = new int[length];
        int i2 = -1;
        int i3 = 0;
        int bits3 = 0;
        while (i3 < length) {
            if (bits3 > 0) {
                iArr4[i3] = i2;
                bits3--;
                i3++;
            } else {
                int iNextSymbol = nextSymbol(bitInputStream, aVarBuildTree);
                if (iNextSymbol < 16) {
                    iArr4[i3] = iNextSymbol;
                    i3++;
                    i2 = iNextSymbol;
                } else {
                    long j = 3;
                    switch (iNextSymbol) {
                        case 16:
                            bits3 = (int) (readBits(bitInputStream, 2) + 3);
                            continue;
                        case ErrorCode.MISSING_SIGNATURE /* 17 */:
                            bits = readBits(bitInputStream, 3);
                            break;
                        case ErrorCode.MISSING_TIMESTAMP /* 18 */:
                            bits = readBits(bitInputStream, 7);
                            j = 11;
                            break;
                        default:
                            continue;
                    }
                    bits3 = (int) (bits + j);
                    i2 = 0;
                }
            }
        }
        System.arraycopy(iArr4, 0, iArr, 0, iArr.length);
        System.arraycopy(iArr4, iArr.length, iArr2, 0, iArr2.length);
    }

    private static long readBits(BitInputStream bitInputStream, int i) throws IOException {
        long bits = bitInputStream.readBits(i);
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
        if ((65535 & (bits ^ 65535)) == readBits(16)) {
            this.state = new f(bits);
        } else {
            k3.k("Illegal LEN / NLEN values");
        }
    }

    public int available() {
        return this.state.available();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.state = new e();
        this.reader = null;
    }

    public int decode(byte[] bArr, int i, int i2) {
        while (true) {
            if (this.finalBlock && !this.state.hasData()) {
                return -1;
            }
            if (this.state.state() == v7.INITIAL) {
                this.finalBlock = readBits(1) == 1;
                int bits = (int) readBits(2);
                if (bits == 0) {
                    switchToUncompressedState();
                } else if (bits == 1) {
                    this.state = new d(v7.FIXED_CODES, FIXED_LITERALS, FIXED_DISTANCE);
                } else {
                    if (bits != 2) {
                        k3.k(a9.a(bits, "Unsupported compression: "));
                        return 0;
                    }
                    int[][] dynamicTables = readDynamicTables();
                    this.state = new d(v7.DYNAMIC_CODES, dynamicTables[0], dynamicTables[1]);
                }
            } else {
                int i3 = this.state.read(bArr, i, i2);
                if (i3 != 0) {
                    return i3;
                }
            }
        }
    }

    public long getBytesRead() {
        return this.reader.getBytesRead();
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class c {
        private final int mask;
        private final byte[] memory;
        private int wHead;
        private boolean wrappedAround;

        private c(int i) {
            byte[] bArr = new byte[1 << i];
            this.memory = bArr;
            this.mask = bArr.length - 1;
        }

        private int incCounter(int i) {
            int i2 = (i + 1) & this.mask;
            if (!this.wrappedAround && i2 < i) {
                this.wrappedAround = true;
            }
            return i2;
        }

        public void add(byte[] bArr, int i, int i2) {
            for (int i3 = i; i3 < i + i2; i3++) {
                add(bArr[i3]);
            }
        }

        public void recordToBuffer(int i, int i2, byte[] bArr) {
            if (i > this.memory.length) {
                k3.k(a9.a(i, "Illegal distance parameter: "));
                return;
            }
            int i3 = this.wHead;
            int iIncCounter = (i3 - i) & this.mask;
            if (!this.wrappedAround && iIncCounter >= i3) {
                k3.k(a9.a(i, "Attempt to read beyond memory: dist="));
                return;
            }
            int i4 = 0;
            while (i4 < i2) {
                bArr[i4] = add(this.memory[iIncCounter]);
                i4++;
                iIncCounter = incCounter(iIncCounter);
            }
        }

        public byte add(byte b) {
            byte[] bArr = this.memory;
            int i = this.wHead;
            bArr[i] = b;
            this.wHead = incCounter(i);
            return b;
        }

        private c() {
            this(16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long readBits(int i) {
        return readBits(this.reader, i);
    }

    public int decode(byte[] bArr) {
        return decode(bArr, 0, bArr.length);
    }
}
