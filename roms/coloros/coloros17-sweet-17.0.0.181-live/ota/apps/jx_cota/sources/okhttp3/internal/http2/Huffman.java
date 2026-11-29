package okhttp3.internal.http2;

import java.util.Arrays;
import ka.i;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public final class Huffman {
    public static final Huffman INSTANCE = new Huffman();
    private static final int[] CODES = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
    private static final byte[] CODE_BIT_COUNTS = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, ConstantPoolEntry.CP_NameAndType, 13, 6, 8, ConstantPoolEntry.CP_InterfaceMethodref, 10, 10, 8, ConstantPoolEntry.CP_InterfaceMethodref, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, ConstantPoolEntry.CP_NameAndType, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, ConstantPoolEntry.CP_InterfaceMethodref, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
    private static final Node root = new Node();

    static {
        for (int i7 = 0; i7 < 256; i7++) {
            INSTANCE.addCode(i7, CODES[i7], CODE_BIT_COUNTS[i7]);
        }
    }

    private Huffman() {
    }

    private final void addCode(int i7, int i10, int i11) {
        Node node = new Node(i7, i11);
        Node node2 = root;
        while (i11 > 8) {
            i11 -= 8;
            int i12 = (i10 >>> i11) & 255;
            Node[] children = node2.getChildren();
            i.b(children);
            Node node3 = children[i12];
            if (node3 == null) {
                node3 = new Node();
                children[i12] = node3;
            }
            node2 = node3;
        }
        int i13 = 8 - i11;
        int i14 = (i10 << i13) & 255;
        Node[] children2 = node2.getChildren();
        i.b(children2);
        Arrays.fill(children2, i14, (1 << i13) + i14, node);
    }

    public final void decode(BufferedSource bufferedSource, long j, BufferedSink bufferedSink) {
        i.e(bufferedSource, "source");
        i.e(bufferedSink, "sink");
        Node node = root;
        int iAnd = 0;
        int terminalBitCount = 0;
        for (long j3 = 0; j3 < j; j3++) {
            iAnd = (iAnd << 8) | Util.and(bufferedSource.readByte(), 255);
            terminalBitCount += 8;
            while (terminalBitCount >= 8) {
                Node[] children = node.getChildren();
                i.b(children);
                node = children[(iAnd >>> (terminalBitCount - 8)) & 255];
                i.b(node);
                if (node.getChildren() == null) {
                    bufferedSink.writeByte(node.getSymbol());
                    terminalBitCount -= node.getTerminalBitCount();
                    node = root;
                } else {
                    terminalBitCount -= 8;
                }
            }
        }
        while (terminalBitCount > 0) {
            Node[] children2 = node.getChildren();
            i.b(children2);
            Node node2 = children2[(iAnd << (8 - terminalBitCount)) & 255];
            i.b(node2);
            if (node2.getChildren() != null || node2.getTerminalBitCount() > terminalBitCount) {
                return;
            }
            bufferedSink.writeByte(node2.getSymbol());
            terminalBitCount -= node2.getTerminalBitCount();
            node = root;
        }
    }

    public final void encode(ByteString byteString, BufferedSink bufferedSink) {
        i.e(byteString, "source");
        i.e(bufferedSink, "sink");
        int size = byteString.size();
        long j = 0;
        int i7 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            int iAnd = Util.and(byteString.getByte(i10), 255);
            int i11 = CODES[iAnd];
            byte b10 = CODE_BIT_COUNTS[iAnd];
            j = (j << b10) | ((long) i11);
            i7 += b10;
            while (i7 >= 8) {
                i7 -= 8;
                bufferedSink.writeByte((int) (j >> i7));
            }
        }
        if (i7 > 0) {
            bufferedSink.writeByte((int) ((j << (8 - i7)) | (255 >>> i7)));
        }
    }

    public final int encodedLength(ByteString byteString) {
        i.e(byteString, "bytes");
        int size = byteString.size();
        long j = 0;
        for (int i7 = 0; i7 < size; i7++) {
            j += (long) CODE_BIT_COUNTS[Util.and(byteString.getByte(i7), 255)];
        }
        return (int) ((j + ((long) 7)) >> 3);
    }

    public static final class Node {
        private final Node[] children;
        private final int symbol;
        private final int terminalBitCount;

        public Node() {
            this.children = new Node[CpioConstants.C_IRUSR];
            this.symbol = 0;
            this.terminalBitCount = 0;
        }

        public final Node[] getChildren() {
            return this.children;
        }

        public final int getSymbol() {
            return this.symbol;
        }

        public final int getTerminalBitCount() {
            return this.terminalBitCount;
        }

        public Node(int i7, int i10) {
            this.children = null;
            this.symbol = i7;
            int i11 = i10 & 7;
            this.terminalBitCount = i11 == 0 ? 8 : i11;
        }
    }
}
