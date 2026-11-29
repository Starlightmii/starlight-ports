package org.apache.commons.compress.compressors.bzip2;

import a0.c;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.util.Arrays;
import okio.a;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.compressors.CompressorOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class BZip2CompressorOutputStream extends CompressorOutputStream implements BZip2Constants {
    private static final int GREATER_ICOST = 15;
    private static final int LESSER_ICOST = 0;
    public static final int MAX_BLOCKSIZE = 9;
    public static final int MIN_BLOCKSIZE = 1;
    private final int allowableBlockSize;
    private int blockCRC;
    private final int blockSize100k;
    private BlockSort blockSorter;
    private int bsBuff;
    private int bsLive;
    private volatile boolean closed;
    private int combinedCRC;
    private final CRC crc;
    private int currentChar;
    private Data data;
    private int last;
    private int nInUse;
    private int nMTF;
    private OutputStream out;
    private int runLength;

    public static final class Data {
        final byte[] block;
        final int[] fmap;
        final int[] heap;
        int origPtr;
        final int[] parent;
        final byte[] sendMTFValues2_pos;
        final int[][] sendMTFValues_code;
        final short[] sendMTFValues_cost;
        final int[] sendMTFValues_fave;
        final int[][] sendMTFValues_rfreq;
        final boolean[] sentMTFValues4_inUse16;
        final char[] sfmap;
        final int[] weight;
        final boolean[] inUse = new boolean[CpioConstants.C_IRUSR];
        final byte[] unseqToSeq = new byte[CpioConstants.C_IRUSR];
        final int[] mtfFreq = new int[BZip2Constants.MAX_ALPHA_SIZE];
        final byte[] selector = new byte[BZip2Constants.MAX_SELECTORS];
        final byte[] selectorMtf = new byte[BZip2Constants.MAX_SELECTORS];
        final byte[] generateMTFValues_yy = new byte[CpioConstants.C_IRUSR];
        final byte[][] sendMTFValues_len = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 6, BZip2Constants.MAX_ALPHA_SIZE);

        public Data(int i7) {
            int[] iArr = {6, BZip2Constants.MAX_ALPHA_SIZE};
            Class cls = Integer.TYPE;
            this.sendMTFValues_rfreq = (int[][]) Array.newInstance((Class<?>) cls, iArr);
            this.sendMTFValues_fave = new int[6];
            this.sendMTFValues_cost = new short[6];
            this.sendMTFValues_code = (int[][]) Array.newInstance((Class<?>) cls, 6, BZip2Constants.MAX_ALPHA_SIZE);
            this.sendMTFValues2_pos = new byte[6];
            this.sentMTFValues4_inUse16 = new boolean[16];
            this.heap = new int[260];
            this.weight = new int[516];
            this.parent = new int[516];
            int i10 = BZip2Constants.BASEBLOCKSIZE * i7;
            this.block = new byte[i10 + 21];
            this.fmap = new int[i10];
            this.sfmap = new char[i7 * 200000];
        }
    }

    public BZip2CompressorOutputStream(OutputStream outputStream) {
        this(outputStream, 9);
    }

    private void blockSort() {
        this.blockSorter.blockSort(this.data, this.last);
    }

    private void bsFinishedWithStream() throws IOException {
        while (this.bsLive > 0) {
            this.out.write(this.bsBuff >> 24);
            this.bsBuff <<= 8;
            this.bsLive -= 8;
        }
    }

    private void bsPutInt(int i7) throws IOException {
        bsW(8, (i7 >> 24) & 255);
        bsW(8, (i7 >> 16) & 255);
        bsW(8, (i7 >> 8) & 255);
        bsW(8, i7 & 255);
    }

    private void bsPutUByte(int i7) throws IOException {
        bsW(8, i7);
    }

    private void bsW(int i7, int i10) throws IOException {
        OutputStream outputStream = this.out;
        int i11 = this.bsLive;
        int i12 = this.bsBuff;
        while (i11 >= 8) {
            outputStream.write(i12 >> 24);
            i12 <<= 8;
            i11 -= 8;
        }
        this.bsBuff = (i10 << ((32 - i11) - i7)) | i12;
        this.bsLive = i11 + i7;
    }

    public static int chooseBlockSize(long j) {
        if (j > 0) {
            return (int) Math.min((j / 132000) + 1, 9L);
        }
        return 9;
    }

    private void endBlock() throws IOException {
        int value = this.crc.getValue();
        this.blockCRC = value;
        int i7 = this.combinedCRC;
        this.combinedCRC = value ^ ((i7 >>> 31) | (i7 << 1));
        if (this.last == -1) {
            return;
        }
        blockSort();
        bsPutUByte(49);
        bsPutUByte(65);
        bsPutUByte(89);
        bsPutUByte(38);
        bsPutUByte(83);
        bsPutUByte(89);
        bsPutInt(this.blockCRC);
        bsW(1, 0);
        moveToFrontCodeAndSend();
    }

    private void endCompression() throws IOException {
        bsPutUByte(23);
        bsPutUByte(114);
        bsPutUByte(69);
        bsPutUByte(56);
        bsPutUByte(80);
        bsPutUByte(144);
        bsPutInt(this.combinedCRC);
        bsFinishedWithStream();
    }

    private void generateMTFValues() {
        int i7 = this.last;
        Data data = this.data;
        boolean[] zArr = data.inUse;
        byte[] bArr = data.block;
        int[] iArr = data.fmap;
        char[] cArr = data.sfmap;
        int[] iArr2 = data.mtfFreq;
        byte[] bArr2 = data.unseqToSeq;
        byte[] bArr3 = data.generateMTFValues_yy;
        char c5 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            if (zArr[i11]) {
                bArr2[i11] = (byte) i10;
                i10++;
            }
        }
        this.nInUse = i10;
        int i12 = i10 + 1;
        Arrays.fill(iArr2, 0, i10 + 2, 0);
        while (true) {
            i10--;
            if (i10 < 0) {
                break;
            } else {
                bArr3[i10] = (byte) i10;
            }
        }
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 <= i7) {
            byte b10 = bArr2[bArr[iArr[i13]] & 255];
            char c10 = c5;
            byte b11 = bArr3[c5];
            int i16 = c10;
            while (b10 != b11) {
                i16++;
                byte b12 = bArr3[i16];
                bArr3[i16] = b11;
                b11 = b12;
            }
            bArr3[c10] = b11;
            if (i16 == 0) {
                i14++;
            } else {
                if (i14 > 0) {
                    int i17 = i14 - 1;
                    while (true) {
                        if ((i17 & 1) == 0) {
                            cArr[i15] = c10;
                            i15++;
                            iArr2[c10] = iArr2[c10] + 1;
                        } else {
                            cArr[i15] = 1;
                            i15++;
                            iArr2[1] = iArr2[1] + 1;
                        }
                        if (i17 < 2) {
                            break;
                        } else {
                            i17 = (i17 - 2) >> 1;
                        }
                    }
                    i14 = c10;
                }
                int i18 = i16 + 1;
                cArr[i15] = (char) i18;
                i15++;
                iArr2[i18] = iArr2[i18] + 1;
            }
            i13++;
            c5 = c10;
        }
        char c11 = c5;
        if (i14 > 0) {
            int i19 = i14 - 1;
            while (true) {
                if ((i19 & 1) == 0) {
                    cArr[i15] = c11;
                    i15++;
                    iArr2[c11] = iArr2[c11] + 1;
                } else {
                    cArr[i15] = 1;
                    i15++;
                    iArr2[1] = iArr2[1] + 1;
                }
                if (i19 < 2) {
                    break;
                } else {
                    i19 = (i19 - 2) >> 1;
                }
            }
        }
        cArr[i15] = (char) i12;
        iArr2[i12] = iArr2[i12] + 1;
        this.nMTF = i15 + 1;
    }

    private static void hbAssignCodes(int[] iArr, byte[] bArr, int i7, int i10, int i11) {
        int i12 = 0;
        while (i7 <= i10) {
            for (int i13 = 0; i13 < i11; i13++) {
                if ((bArr[i13] & 255) == i7) {
                    iArr[i13] = i12;
                    i12++;
                }
            }
            i12 <<= 1;
            i7++;
        }
    }

    private static void hbMakeCodeLengths(byte[] bArr, int[] iArr, Data data, int i7, int i10) {
        int i11;
        int i12;
        int[] iArr2 = data.heap;
        int[] iArr3 = data.weight;
        int[] iArr4 = data.parent;
        int i13 = i7;
        while (true) {
            int i14 = i13 - 1;
            i11 = 1;
            if (i14 < 0) {
                break;
            }
            int i15 = iArr[i14];
            if (i15 != 0) {
                i11 = i15;
            }
            iArr3[i13] = i11 << 8;
            i13 = i14;
        }
        int i16 = 1;
        while (i16 != 0) {
            iArr2[0] = 0;
            iArr3[0] = 0;
            iArr4[0] = -2;
            int i17 = 0;
            for (int i18 = i11; i18 <= i7; i18++) {
                iArr4[i18] = -1;
                i17++;
                iArr2[i17] = i18;
                int i19 = i17;
                while (true) {
                    int i20 = iArr3[i18];
                    int i21 = i19 >> 1;
                    int i22 = iArr2[i21];
                    if (i20 < iArr3[i22]) {
                        iArr2[i19] = i22;
                        i19 = i21;
                    }
                }
                iArr2[i19] = i18;
            }
            int i23 = i7;
            while (i17 > i11) {
                int i24 = iArr2[i11];
                int i25 = iArr2[i17];
                iArr2[i11] = i25;
                int i26 = i17 - 1;
                int i27 = i11;
                while (true) {
                    int i28 = i27 << 1;
                    if (i28 > i26) {
                        break;
                    }
                    if (i28 < i26) {
                        int i29 = i28 + 1;
                        if (iArr3[iArr2[i29]] < iArr3[iArr2[i28]]) {
                            i28 = i29;
                        }
                    }
                    int i30 = iArr3[i25];
                    int i31 = iArr2[i28];
                    if (i30 < iArr3[i31]) {
                        break;
                    }
                    iArr2[i27] = i31;
                    i27 = i28;
                }
                iArr2[i27] = i25;
                int i32 = iArr2[i11];
                int i33 = iArr2[i26];
                iArr2[i11] = i33;
                int i34 = i17 - 2;
                int i35 = i11;
                while (true) {
                    int i36 = i35 << 1;
                    if (i36 > i34) {
                        i12 = i11;
                        break;
                    }
                    if (i36 < i34) {
                        int i37 = i36 + 1;
                        i12 = i11;
                        if (iArr3[iArr2[i37]] < iArr3[iArr2[i36]]) {
                            i36 = i37;
                        }
                    } else {
                        i12 = i11;
                    }
                    int i38 = iArr3[i33];
                    int i39 = iArr2[i36];
                    if (i38 < iArr3[i39]) {
                        break;
                    }
                    iArr2[i35] = i39;
                    i11 = i12;
                    i35 = i36;
                }
                iArr2[i35] = i33;
                i23++;
                iArr4[i32] = i23;
                iArr4[i24] = i23;
                int i40 = iArr3[i24];
                int i41 = iArr3[i32];
                iArr3[i23] = (Math.max(i40 & 255, i41 & 255) + 1) | ((i40 & (-256)) + (i41 & (-256)));
                iArr4[i23] = -1;
                i17--;
                iArr2[i17] = i23;
                int i42 = iArr3[i23];
                int i43 = i17;
                while (true) {
                    int i44 = i43 >> 1;
                    int i45 = iArr2[i44];
                    if (i42 < iArr3[i45]) {
                        iArr2[i43] = i45;
                        i43 = i44;
                    }
                }
                iArr2[i43] = i23;
                i11 = i12;
            }
            int i46 = i11;
            i16 = 0;
            for (int i47 = i46; i47 <= i7; i47++) {
                int i48 = i47;
                int i49 = 0;
                while (true) {
                    i48 = iArr4[i48];
                    if (i48 < 0) {
                        break;
                    } else {
                        i49++;
                    }
                }
                bArr[i47 - 1] = (byte) i49;
                if (i49 > i10) {
                    i16 = i46;
                }
            }
            if (i16 != 0) {
                for (int i50 = i46; i50 < i7; i50++) {
                    iArr3[i50] = ((iArr3[i50] >> 9) + 1) << 8;
                }
            }
            i11 = i46;
        }
    }

    private void init() throws IOException {
        bsPutUByte(66);
        bsPutUByte(90);
        this.data = new Data(this.blockSize100k);
        this.blockSorter = new BlockSort(this.data);
        bsPutUByte(104);
        bsPutUByte(this.blockSize100k + 48);
        this.combinedCRC = 0;
        initBlock();
    }

    private void initBlock() {
        this.crc.reset();
        this.last = -1;
        boolean[] zArr = this.data.inUse;
        int i7 = CpioConstants.C_IRUSR;
        while (true) {
            i7--;
            if (i7 < 0) {
                return;
            } else {
                zArr[i7] = false;
            }
        }
    }

    private void moveToFrontCodeAndSend() throws IOException {
        bsW(24, this.data.origPtr);
        generateMTFValues();
        sendMTFValues();
    }

    private void sendMTFValues() throws IOException {
        byte[][] bArr = this.data.sendMTFValues_len;
        int i7 = 2;
        int i10 = this.nInUse + 2;
        int i11 = 6;
        while (true) {
            i11--;
            if (i11 < 0) {
                break;
            }
            byte[] bArr2 = bArr[i11];
            int i12 = i10;
            while (true) {
                i12--;
                if (i12 >= 0) {
                    bArr2[i12] = 15;
                }
            }
        }
        int i13 = this.nMTF;
        if (i13 >= 200) {
            if (i13 < 600) {
                i7 = 3;
            } else if (i13 < 1200) {
                i7 = 4;
            } else {
                i7 = i13 < 2400 ? 5 : 6;
            }
        }
        sendMTFValues0(i7, i10);
        int iSendMTFValues1 = sendMTFValues1(i7, i10);
        sendMTFValues2(i7, iSendMTFValues1);
        sendMTFValues3(i7, i10);
        sendMTFValues4();
        sendMTFValues5(i7, iSendMTFValues1);
        sendMTFValues6(i7, i10);
        sendMTFValues7();
    }

    private void sendMTFValues0(int i7, int i10) {
        Data data = this.data;
        byte[][] bArr = data.sendMTFValues_len;
        int[] iArr = data.mtfFreq;
        int i11 = this.nMTF;
        int i12 = 0;
        for (int i13 = i7; i13 > 0; i13--) {
            int i14 = i11 / i13;
            int i15 = i12 - 1;
            int i16 = i10 - 1;
            int i17 = 0;
            while (i17 < i14 && i15 < i16) {
                i15++;
                i17 += iArr[i15];
            }
            if (i15 > i12 && i13 != i7 && i13 != 1 && (1 & (i7 - i13)) != 0) {
                i17 -= iArr[i15];
                i15--;
            }
            byte[] bArr2 = bArr[i13 - 1];
            int i18 = i10;
            while (true) {
                i18--;
                if (i18 >= 0) {
                    if (i18 < i12 || i18 > i15) {
                        bArr2[i18] = 15;
                    } else {
                        bArr2[i18] = 0;
                    }
                }
            }
            i12 = i15 + 1;
            i11 -= i17;
        }
    }

    private int sendMTFValues1(int i7, int i10) {
        int[][] iArr;
        Data data = this.data;
        int[][] iArr2 = data.sendMTFValues_rfreq;
        int[] iArr3 = data.sendMTFValues_fave;
        short[] sArr = data.sendMTFValues_cost;
        char[] cArr = data.sfmap;
        byte[] bArr = data.selector;
        byte[][] bArr2 = data.sendMTFValues_len;
        byte[] bArr3 = bArr2[0];
        byte[] bArr4 = bArr2[1];
        byte[] bArr5 = bArr2[2];
        char c5 = 3;
        byte[] bArr6 = bArr2[3];
        int i11 = 4;
        byte[] bArr7 = bArr2[4];
        byte[] bArr8 = bArr2[5];
        int i12 = this.nMTF;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            int i15 = i7;
            while (true) {
                i15--;
                if (i15 < 0) {
                    break;
                }
                iArr3[i15] = 0;
                int[] iArr4 = iArr2[i15];
                int i16 = i10;
                while (true) {
                    i16--;
                    if (i16 >= 0) {
                        iArr4[i16] = 0;
                    }
                }
            }
            int i17 = i11;
            char c10 = c5;
            int i18 = 0;
            i14 = 0;
            while (i18 < this.nMTF) {
                byte[][] bArr9 = bArr2;
                int iMin = Math.min(i18 + 49, i12 - 1);
                if (i7 == 6) {
                    int i19 = i18;
                    short s9 = 0;
                    short s10 = 0;
                    short s11 = 0;
                    short s12 = 0;
                    short s13 = 0;
                    short s14 = 0;
                    while (i19 <= iMin) {
                        char c11 = cArr[i19];
                        s9 = (short) (s9 + bArr3[c11]);
                        s10 = (short) (s10 + bArr4[c11]);
                        s11 = (short) (s11 + bArr5[c11]);
                        s12 = (short) (s12 + bArr6[c11]);
                        s13 = (short) (s13 + bArr7[c11]);
                        i19++;
                        s14 = (short) (s14 + bArr8[c11]);
                        iArr2 = iArr2;
                    }
                    iArr = iArr2;
                    sArr[0] = s9;
                    sArr[1] = s10;
                    sArr[2] = s11;
                    sArr[c10] = s12;
                    sArr[i17] = s13;
                    sArr[5] = s14;
                } else {
                    iArr = iArr2;
                    int i20 = i7;
                    while (true) {
                        i20--;
                        if (i20 < 0) {
                            break;
                        }
                        sArr[i20] = 0;
                    }
                    int i21 = i18;
                    while (i21 <= iMin) {
                        char c12 = cArr[i21];
                        int i22 = i7;
                        while (true) {
                            i22--;
                            if (i22 >= 0) {
                                sArr[i22] = (short) (sArr[i22] + bArr9[i22][c12]);
                                i21 = i21;
                            }
                        }
                        i21++;
                    }
                }
                short s15 = 999999999;
                int i23 = i7;
                int[] iArr5 = iArr3;
                int i24 = -1;
                while (true) {
                    i23--;
                    if (i23 < 0) {
                        break;
                    }
                    short[] sArr2 = sArr;
                    short s16 = sArr2[i23];
                    if (s16 < s15) {
                        s15 = s16;
                        i24 = i23;
                    }
                    sArr = sArr2;
                }
                short[] sArr3 = sArr;
                iArr5[i24] = iArr5[i24] + 1;
                bArr[i14] = (byte) i24;
                i14++;
                int[] iArr6 = iArr[i24];
                while (i18 <= iMin) {
                    char c13 = cArr[i18];
                    iArr6[c13] = iArr6[c13] + 1;
                    i18++;
                }
                i18 = iMin + 1;
                bArr2 = bArr9;
                iArr3 = iArr5;
                sArr = sArr3;
                iArr2 = iArr;
            }
            byte[][] bArr10 = bArr2;
            int[][] iArr7 = iArr2;
            int[] iArr8 = iArr3;
            short[] sArr4 = sArr;
            for (int i25 = 0; i25 < i7; i25++) {
                hbMakeCodeLengths(bArr10[i25], iArr7[i25], this.data, i10, 20);
            }
            i13++;
            i11 = i17;
            c5 = c10;
            bArr2 = bArr10;
            iArr3 = iArr8;
            sArr = sArr4;
            iArr2 = iArr7;
        }
        return i14;
    }

    private void sendMTFValues2(int i7, int i10) {
        Data data = this.data;
        byte[] bArr = data.sendMTFValues2_pos;
        while (true) {
            i7--;
            if (i7 < 0) {
                break;
            } else {
                bArr[i7] = (byte) i7;
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            byte b10 = data.selector[i11];
            byte b11 = bArr[0];
            int i12 = 0;
            while (b10 != b11) {
                i12++;
                byte b12 = bArr[i12];
                bArr[i12] = b11;
                b11 = b12;
            }
            bArr[0] = b11;
            data.selectorMtf[i11] = (byte) i12;
        }
    }

    private void sendMTFValues3(int i7, int i10) {
        Data data = this.data;
        int[][] iArr = data.sendMTFValues_code;
        byte[][] bArr = data.sendMTFValues_len;
        for (int i11 = 0; i11 < i7; i11++) {
            byte[] bArr2 = bArr[i11];
            int i12 = 32;
            int i13 = i10;
            int i14 = 0;
            while (true) {
                i13--;
                if (i13 >= 0) {
                    int i15 = bArr2[i13] & 255;
                    if (i15 > i14) {
                        i14 = i15;
                    }
                    if (i15 < i12) {
                        i12 = i15;
                    }
                }
            }
            hbAssignCodes(iArr[i11], bArr[i11], i12, i14, i10);
        }
    }

    private void sendMTFValues4() throws IOException {
        Data data = this.data;
        boolean[] zArr = data.inUse;
        boolean[] zArr2 = data.sentMTFValues4_inUse16;
        int i7 = 16;
        while (true) {
            i7--;
            if (i7 < 0) {
                break;
            }
            zArr2[i7] = false;
            int i10 = i7 * 16;
            int i11 = 16;
            while (true) {
                i11--;
                if (i11 >= 0) {
                    if (zArr[i10 + i11]) {
                        zArr2[i7] = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        for (int i12 = 0; i12 < 16; i12++) {
            bsW(1, zArr2[i12] ? 1 : 0);
        }
        OutputStream outputStream = this.out;
        int i13 = this.bsLive;
        int i14 = this.bsBuff;
        for (int i15 = 0; i15 < 16; i15++) {
            if (zArr2[i15]) {
                int i16 = i15 * 16;
                for (int i17 = 0; i17 < 16; i17++) {
                    while (i13 >= 8) {
                        outputStream.write(i14 >> 24);
                        i14 <<= 8;
                        i13 -= 8;
                    }
                    if (zArr[i16 + i17]) {
                        i14 |= 1 << (31 - i13);
                    }
                    i13++;
                }
            }
        }
        this.bsBuff = i14;
        this.bsLive = i13;
    }

    private void sendMTFValues5(int i7, int i10) throws IOException {
        bsW(3, i7);
        bsW(15, i10);
        OutputStream outputStream = this.out;
        byte[] bArr = this.data.selectorMtf;
        int i11 = this.bsLive;
        int i12 = this.bsBuff;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = bArr[i13] & 255;
            for (int i15 = 0; i15 < i14; i15++) {
                while (i11 >= 8) {
                    outputStream.write(i12 >> 24);
                    i12 <<= 8;
                    i11 -= 8;
                }
                i12 |= 1 << (31 - i11);
                i11++;
            }
            while (i11 >= 8) {
                outputStream.write(i12 >> 24);
                i12 <<= 8;
                i11 -= 8;
            }
            i11++;
        }
        this.bsBuff = i12;
        this.bsLive = i11;
    }

    private void sendMTFValues6(int i7, int i10) throws IOException {
        byte[][] bArr = this.data.sendMTFValues_len;
        OutputStream outputStream = this.out;
        int i11 = this.bsLive;
        int i12 = this.bsBuff;
        for (int i13 = 0; i13 < i7; i13++) {
            byte[] bArr2 = bArr[i13];
            int i14 = bArr2[0] & 255;
            while (i11 >= 8) {
                outputStream.write(i12 >> 24);
                i12 <<= 8;
                i11 -= 8;
            }
            i12 |= i14 << (27 - i11);
            i11 += 5;
            for (int i15 = 0; i15 < i10; i15++) {
                int i16 = bArr2[i15] & 255;
                while (i14 < i16) {
                    while (i11 >= 8) {
                        outputStream.write(i12 >> 24);
                        i12 <<= 8;
                        i11 -= 8;
                    }
                    i12 |= 2 << (30 - i11);
                    i11 += 2;
                    i14++;
                }
                while (i14 > i16) {
                    while (i11 >= 8) {
                        outputStream.write(i12 >> 24);
                        i12 <<= 8;
                        i11 -= 8;
                    }
                    i12 |= 3 << (30 - i11);
                    i11 += 2;
                    i14--;
                }
                while (i11 >= 8) {
                    outputStream.write(i12 >> 24);
                    i12 <<= 8;
                    i11 -= 8;
                }
                i11++;
            }
        }
        this.bsBuff = i12;
        this.bsLive = i11;
    }

    private void sendMTFValues7() throws IOException {
        Data data = this.data;
        byte[][] bArr = data.sendMTFValues_len;
        int[][] iArr = data.sendMTFValues_code;
        OutputStream outputStream = this.out;
        byte[] bArr2 = data.selector;
        char[] cArr = data.sfmap;
        int i7 = this.nMTF;
        int i10 = this.bsLive;
        int i11 = this.bsBuff;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i7) {
            int iMin = Math.min(i12 + 49, i7 - 1);
            int i14 = bArr2[i13] & 255;
            int[] iArr2 = iArr[i14];
            byte[] bArr3 = bArr[i14];
            while (i12 <= iMin) {
                char c5 = cArr[i12];
                while (i10 >= 8) {
                    outputStream.write(i11 >> 24);
                    i11 <<= 8;
                    i10 -= 8;
                }
                int i15 = bArr3[c5] & 255;
                i11 |= iArr2[c5] << ((32 - i10) - i15);
                i10 += i15;
                i12++;
            }
            i12 = iMin + 1;
            i13++;
        }
        this.bsBuff = i11;
        this.bsLive = i10;
    }

    private void write0(int i7) throws IOException {
        int i10 = this.currentChar;
        if (i10 == -1) {
            this.currentChar = i7 & 255;
            this.runLength++;
            return;
        }
        int i11 = i7 & 255;
        if (i10 != i11) {
            writeRun();
            this.runLength = 1;
            this.currentChar = i11;
            return;
        }
        int i12 = this.runLength + 1;
        this.runLength = i12;
        if (i12 > 254) {
            writeRun();
            this.currentChar = -1;
            this.runLength = 0;
        }
    }

    private void writeRun() throws IOException {
        int i7 = this.last;
        if (i7 >= this.allowableBlockSize) {
            endBlock();
            initBlock();
            writeRun();
            return;
        }
        int i10 = this.currentChar;
        Data data = this.data;
        data.inUse[i10] = true;
        byte b10 = (byte) i10;
        int i11 = this.runLength;
        this.crc.update(i10, i11);
        if (i11 == 1) {
            data.block[i7 + 2] = b10;
            this.last = i7 + 1;
            return;
        }
        if (i11 == 2) {
            byte[] bArr = data.block;
            int i12 = i7 + 2;
            bArr[i12] = b10;
            bArr[i7 + 3] = b10;
            this.last = i12;
            return;
        }
        if (i11 == 3) {
            byte[] bArr2 = data.block;
            bArr2[i7 + 2] = b10;
            int i13 = i7 + 3;
            bArr2[i13] = b10;
            bArr2[i7 + 4] = b10;
            this.last = i13;
            return;
        }
        int i14 = i11 - 4;
        data.inUse[i14] = true;
        byte[] bArr3 = data.block;
        bArr3[i7 + 2] = b10;
        bArr3[i7 + 3] = b10;
        bArr3[i7 + 4] = b10;
        int i15 = i7 + 5;
        bArr3[i15] = b10;
        bArr3[i7 + 6] = (byte) i14;
        this.last = i15;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        OutputStream outputStream = this.out;
        try {
            finish();
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        try {
            if (this.runLength > 0) {
                writeRun();
            }
            this.currentChar = -1;
            endBlock();
            endCompression();
        } finally {
            this.out = null;
            this.blockSorter = null;
            this.data = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this.out;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    public final int getBlockSize() {
        return this.blockSize100k;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i7, int i10) throws IOException {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(c.l("offs(", i7, ") < 0."));
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(c.l("len(", i10, ") < 0."));
        }
        int i11 = i7 + i10;
        if (i11 > bArr.length) {
            throw new IndexOutOfBoundsException(a.l(c.r("offs(", i7, i10, ") + len(", ") > buf.length("), bArr.length, ")."));
        }
        if (this.closed) {
            throw new IOException("Stream closed");
        }
        while (i7 < i11) {
            write0(bArr[i7]);
            i7++;
        }
    }

    public BZip2CompressorOutputStream(OutputStream outputStream, int i7) throws IOException {
        this.crc = new CRC();
        this.currentChar = -1;
        if (i7 < 1) {
            throw new IllegalArgumentException(c.l("blockSize(", i7, ") < 1"));
        }
        if (i7 > 9) {
            throw new IllegalArgumentException(c.l("blockSize(", i7, ") > 9"));
        }
        this.blockSize100k = i7;
        this.out = outputStream;
        this.allowableBlockSize = (i7 * BZip2Constants.BASEBLOCKSIZE) - 20;
        init();
    }

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        if (!this.closed) {
            write0(i7);
            return;
        }
        throw new IOException("Closed");
    }
}
