package org.apache.commons.compress.compressors.bzip2;

import defpackage.a9;
import defpackage.k3;
import defpackage.p4;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.util.Arrays;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.compressors.CompressorOutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class BZip2CompressorOutputStream extends CompressorOutputStream {
    private static final int GREATER_ICOST = 15;
    private static final int LESSER_ICOST = 0;
    public static final int MAX_BLOCKSIZE = 9;
    public static final int MIN_BLOCKSIZE = 1;
    private final int allowableBlockSize;
    private int blockCRC;
    private final int blockSize100k;
    private org.apache.commons.compress.compressors.bzip2.a blockSorter;
    private int bsBuff;
    private int bsLive;
    private volatile boolean closed;
    private int combinedCRC;
    private final p4 crc;
    private int currentChar;
    private a data;
    private int last;
    private int nInUse;
    private int nMTF;
    private OutputStream out;
    private int runLength;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class a {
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
        final int[] mtfFreq = new int[258];
        final byte[] selector = new byte[18002];
        final byte[] selectorMtf = new byte[18002];
        final byte[] generateMTFValues_yy = new byte[CpioConstants.C_IRUSR];
        final byte[][] sendMTFValues_len = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 6, 258);

        public a(int i) {
            Class cls = Integer.TYPE;
            this.sendMTFValues_rfreq = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.sendMTFValues_fave = new int[6];
            this.sendMTFValues_cost = new short[6];
            this.sendMTFValues_code = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.sendMTFValues2_pos = new byte[6];
            this.sentMTFValues4_inUse16 = new boolean[16];
            this.heap = new int[260];
            this.weight = new int[516];
            this.parent = new int[516];
            int i2 = 100000 * i;
            this.block = new byte[i2 + 21];
            this.fmap = new int[i2];
            this.sfmap = new char[i * 200000];
        }
    }

    public BZip2CompressorOutputStream(OutputStream outputStream, int i) throws IOException {
        this.crc = new p4();
        this.currentChar = -1;
        if (i < 1) {
            k3.w(a9.b("blockSize(", i, ") < 1"));
            throw null;
        }
        if (i > 9) {
            k3.w(a9.b("blockSize(", i, ") > 9"));
            throw null;
        }
        this.blockSize100k = i;
        this.out = outputStream;
        this.allowableBlockSize = (i * 100000) - 20;
        init();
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

    private void bsPutInt(int i) throws IOException {
        bsW(8, (i >> 24) & 255);
        bsW(8, (i >> 16) & 255);
        bsW(8, (i >> 8) & 255);
        bsW(8, i & 255);
    }

    private void bsPutUByte(int i) throws IOException {
        bsW(8, i);
    }

    private void bsW(int i, int i2) throws IOException {
        OutputStream outputStream = this.out;
        int i3 = this.bsLive;
        int i4 = this.bsBuff;
        while (i3 >= 8) {
            outputStream.write(i4 >> 24);
            i4 <<= 8;
            i3 -= 8;
        }
        this.bsBuff = (i2 << ((32 - i3) - i)) | i4;
        this.bsLive = i3 + i;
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
        int i = this.combinedCRC;
        this.combinedCRC = value ^ ((i >>> 31) | (i << 1));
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
        int i = this.last;
        a aVar = this.data;
        boolean[] zArr = aVar.inUse;
        byte[] bArr = aVar.block;
        int[] iArr = aVar.fmap;
        char[] cArr = aVar.sfmap;
        int[] iArr2 = aVar.mtfFreq;
        byte[] bArr2 = aVar.unseqToSeq;
        byte[] bArr3 = aVar.generateMTFValues_yy;
        char c = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (zArr[i3]) {
                bArr2[i3] = (byte) i2;
                i2++;
            }
        }
        this.nInUse = i2;
        int i4 = i2 + 1;
        Arrays.fill(iArr2, 0, i2 + 2, 0);
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            } else {
                bArr3[i2] = (byte) i2;
            }
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 <= i) {
            byte b = bArr2[bArr[iArr[i5]] & 255];
            char c2 = c;
            byte b2 = bArr3[c];
            int i8 = c2;
            while (b != b2) {
                i8++;
                byte b3 = bArr3[i8];
                bArr3[i8] = b2;
                b2 = b3;
            }
            bArr3[c2] = b2;
            if (i8 == 0) {
                i6++;
            } else {
                if (i6 > 0) {
                    int i9 = i6 - 1;
                    while (true) {
                        if ((i9 & 1) == 0) {
                            cArr[i7] = c2;
                            i7++;
                            iArr2[c2] = iArr2[c2] + 1;
                        } else {
                            cArr[i7] = 1;
                            i7++;
                            iArr2[1] = iArr2[1] + 1;
                        }
                        if (i9 < 2) {
                            break;
                        } else {
                            i9 = (i9 - 2) >> 1;
                        }
                    }
                    i6 = c2;
                }
                int i10 = i8 + 1;
                cArr[i7] = (char) i10;
                i7++;
                iArr2[i10] = iArr2[i10] + 1;
            }
            i5++;
            c = c2;
        }
        char c3 = c;
        if (i6 > 0) {
            int i11 = i6 - 1;
            while (true) {
                if ((i11 & 1) == 0) {
                    cArr[i7] = c3;
                    i7++;
                    iArr2[c3] = iArr2[c3] + 1;
                } else {
                    cArr[i7] = 1;
                    i7++;
                    iArr2[1] = iArr2[1] + 1;
                }
                if (i11 < 2) {
                    break;
                } else {
                    i11 = (i11 - 2) >> 1;
                }
            }
        }
        cArr[i7] = (char) i4;
        iArr2[i4] = iArr2[i4] + 1;
        this.nMTF = i7 + 1;
    }

    private static void hbAssignCodes(int[] iArr, byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        while (i <= i2) {
            for (int i5 = 0; i5 < i3; i5++) {
                if ((bArr[i5] & 255) == i) {
                    iArr[i5] = i4;
                    i4++;
                }
            }
            i4 <<= 1;
            i++;
        }
    }

    private static void hbMakeCodeLengths(byte[] bArr, int[] iArr, a aVar, int i, int i2) {
        int i3;
        int i4;
        int[] iArr2 = aVar.heap;
        int[] iArr3 = aVar.weight;
        int[] iArr4 = aVar.parent;
        int i5 = i;
        while (true) {
            int i6 = i5 - 1;
            i3 = 1;
            if (i6 < 0) {
                break;
            }
            int i7 = iArr[i6];
            if (i7 != 0) {
                i3 = i7;
            }
            iArr3[i5] = i3 << 8;
            i5 = i6;
        }
        int i8 = 1;
        while (i8 != 0) {
            iArr2[0] = 0;
            iArr3[0] = 0;
            iArr4[0] = -2;
            int i9 = 0;
            for (int i10 = i3; i10 <= i; i10++) {
                iArr4[i10] = -1;
                i9++;
                iArr2[i9] = i10;
                int i11 = i9;
                while (true) {
                    int i12 = iArr3[i10];
                    int i13 = i11 >> 1;
                    int i14 = iArr2[i13];
                    if (i12 < iArr3[i14]) {
                        iArr2[i11] = i14;
                        i11 = i13;
                    }
                }
                iArr2[i11] = i10;
            }
            int i15 = i;
            while (i9 > i3) {
                int i16 = iArr2[i3];
                int i17 = iArr2[i9];
                iArr2[i3] = i17;
                int i18 = i9 - 1;
                int i19 = i3;
                while (true) {
                    int i20 = i19 << 1;
                    if (i20 > i18) {
                        break;
                    }
                    if (i20 < i18) {
                        int i21 = i20 + 1;
                        if (iArr3[iArr2[i21]] < iArr3[iArr2[i20]]) {
                            i20 = i21;
                        }
                    }
                    int i22 = iArr3[i17];
                    int i23 = iArr2[i20];
                    if (i22 < iArr3[i23]) {
                        break;
                    }
                    iArr2[i19] = i23;
                    i19 = i20;
                }
                iArr2[i19] = i17;
                int i24 = iArr2[i3];
                int i25 = iArr2[i18];
                iArr2[i3] = i25;
                int i26 = i9 - 2;
                int i27 = i3;
                while (true) {
                    int i28 = i27 << 1;
                    if (i28 > i26) {
                        i4 = i3;
                        break;
                    }
                    if (i28 < i26) {
                        int i29 = i28 + 1;
                        i4 = i3;
                        if (iArr3[iArr2[i29]] < iArr3[iArr2[i28]]) {
                            i28 = i29;
                        }
                    } else {
                        i4 = i3;
                    }
                    int i30 = iArr3[i25];
                    int i31 = iArr2[i28];
                    if (i30 < iArr3[i31]) {
                        break;
                    }
                    iArr2[i27] = i31;
                    i3 = i4;
                    i27 = i28;
                }
                iArr2[i27] = i25;
                i15++;
                iArr4[i24] = i15;
                iArr4[i16] = i15;
                int i32 = iArr3[i16];
                int i33 = iArr3[i24];
                iArr3[i15] = (Math.max(i32 & 255, i33 & 255) + 1) | ((i32 & (-256)) + (i33 & (-256)));
                iArr4[i15] = -1;
                i9--;
                iArr2[i9] = i15;
                int i34 = iArr3[i15];
                int i35 = i9;
                while (true) {
                    int i36 = i35 >> 1;
                    int i37 = iArr2[i36];
                    if (i34 < iArr3[i37]) {
                        iArr2[i35] = i37;
                        i35 = i36;
                    }
                }
                iArr2[i35] = i15;
                i3 = i4;
            }
            int i38 = i3;
            i8 = 0;
            for (int i39 = i38; i39 <= i; i39++) {
                int i40 = i39;
                int i41 = 0;
                while (true) {
                    i40 = iArr4[i40];
                    if (i40 < 0) {
                        break;
                    } else {
                        i41++;
                    }
                }
                bArr[i39 - 1] = (byte) i41;
                if (i41 > i2) {
                    i8 = i38;
                }
            }
            if (i8 != 0) {
                for (int i42 = i38; i42 < i; i42++) {
                    iArr3[i42] = ((iArr3[i42] >> 9) + 1) << 8;
                }
            }
            i3 = i38;
        }
    }

    private void init() throws IOException {
        bsPutUByte(66);
        bsPutUByte(90);
        this.data = new a(this.blockSize100k);
        this.blockSorter = new org.apache.commons.compress.compressors.bzip2.a(this.data);
        bsPutUByte(104);
        bsPutUByte(this.blockSize100k + 48);
        this.combinedCRC = 0;
        initBlock();
    }

    private void initBlock() {
        this.crc.reset();
        this.last = -1;
        boolean[] zArr = this.data.inUse;
        int i = CpioConstants.C_IRUSR;
        while (true) {
            i--;
            if (i < 0) {
                return;
            } else {
                zArr[i] = false;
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
        int i = 2;
        int i2 = this.nInUse + 2;
        int i3 = 6;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            byte[] bArr2 = bArr[i3];
            int i4 = i2;
            while (true) {
                i4--;
                if (i4 >= 0) {
                    bArr2[i4] = 15;
                }
            }
        }
        int i5 = this.nMTF;
        if (i5 >= 200) {
            if (i5 < 600) {
                i = 3;
            } else if (i5 < 1200) {
                i = 4;
            } else {
                i = i5 < 2400 ? 5 : 6;
            }
        }
        sendMTFValues0(i, i2);
        int iSendMTFValues1 = sendMTFValues1(i, i2);
        sendMTFValues2(i, iSendMTFValues1);
        sendMTFValues3(i, i2);
        sendMTFValues4();
        sendMTFValues5(i, iSendMTFValues1);
        sendMTFValues6(i, i2);
        sendMTFValues7();
    }

    private void sendMTFValues0(int i, int i2) {
        a aVar = this.data;
        byte[][] bArr = aVar.sendMTFValues_len;
        int[] iArr = aVar.mtfFreq;
        int i3 = this.nMTF;
        int i4 = 0;
        for (int i5 = i; i5 > 0; i5--) {
            int i6 = i3 / i5;
            int i7 = i4 - 1;
            int i8 = i2 - 1;
            int i9 = 0;
            while (i9 < i6 && i7 < i8) {
                i7++;
                i9 += iArr[i7];
            }
            if (i7 > i4 && i5 != i && i5 != 1 && (1 & (i - i5)) != 0) {
                i9 -= iArr[i7];
                i7--;
            }
            byte[] bArr2 = bArr[i5 - 1];
            int i10 = i2;
            while (true) {
                i10--;
                if (i10 >= 0) {
                    if (i10 < i4 || i10 > i7) {
                        bArr2[i10] = 15;
                    } else {
                        bArr2[i10] = 0;
                    }
                }
            }
            i4 = i7 + 1;
            i3 -= i9;
        }
    }

    private int sendMTFValues1(int i, int i2) {
        int[][] iArr;
        a aVar = this.data;
        int[][] iArr2 = aVar.sendMTFValues_rfreq;
        int[] iArr3 = aVar.sendMTFValues_fave;
        short[] sArr = aVar.sendMTFValues_cost;
        char[] cArr = aVar.sfmap;
        byte[] bArr = aVar.selector;
        byte[][] bArr2 = aVar.sendMTFValues_len;
        byte[] bArr3 = bArr2[0];
        byte[] bArr4 = bArr2[1];
        byte[] bArr5 = bArr2[2];
        char c = 3;
        byte[] bArr6 = bArr2[3];
        int i3 = 4;
        byte[] bArr7 = bArr2[4];
        byte[] bArr8 = bArr2[5];
        int i4 = this.nMTF;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            int i7 = i;
            while (true) {
                i7--;
                if (i7 < 0) {
                    break;
                }
                iArr3[i7] = 0;
                int[] iArr4 = iArr2[i7];
                int i8 = i2;
                while (true) {
                    i8--;
                    if (i8 >= 0) {
                        iArr4[i8] = 0;
                    }
                }
            }
            int i9 = i3;
            char c2 = c;
            int i10 = 0;
            i6 = 0;
            while (i10 < this.nMTF) {
                byte[][] bArr9 = bArr2;
                int iMin = Math.min(i10 + 49, i4 - 1);
                if (i == 6) {
                    int i11 = i10;
                    short s = 0;
                    short s2 = 0;
                    short s3 = 0;
                    short s4 = 0;
                    short s5 = 0;
                    short s6 = 0;
                    while (i11 <= iMin) {
                        char c3 = cArr[i11];
                        s = (short) (s + bArr3[c3]);
                        s2 = (short) (s2 + bArr4[c3]);
                        s3 = (short) (s3 + bArr5[c3]);
                        s4 = (short) (s4 + bArr6[c3]);
                        s5 = (short) (s5 + bArr7[c3]);
                        i11++;
                        s6 = (short) (s6 + bArr8[c3]);
                        iArr2 = iArr2;
                    }
                    iArr = iArr2;
                    sArr[0] = s;
                    sArr[1] = s2;
                    sArr[2] = s3;
                    sArr[c2] = s4;
                    sArr[i9] = s5;
                    sArr[5] = s6;
                } else {
                    iArr = iArr2;
                    int i12 = i;
                    while (true) {
                        i12--;
                        if (i12 < 0) {
                            break;
                        }
                        sArr[i12] = 0;
                    }
                    int i13 = i10;
                    while (i13 <= iMin) {
                        char c4 = cArr[i13];
                        int i14 = i;
                        while (true) {
                            i14--;
                            if (i14 >= 0) {
                                sArr[i14] = (short) (sArr[i14] + bArr9[i14][c4]);
                                i13 = i13;
                            }
                        }
                        i13++;
                    }
                }
                short s7 = 999999999;
                int i15 = i;
                int[] iArr5 = iArr3;
                int i16 = -1;
                while (true) {
                    i15--;
                    if (i15 < 0) {
                        break;
                    }
                    short[] sArr2 = sArr;
                    short s8 = sArr2[i15];
                    if (s8 < s7) {
                        s7 = s8;
                        i16 = i15;
                    }
                    sArr = sArr2;
                }
                short[] sArr3 = sArr;
                iArr5[i16] = iArr5[i16] + 1;
                bArr[i6] = (byte) i16;
                i6++;
                int[] iArr6 = iArr[i16];
                while (i10 <= iMin) {
                    char c5 = cArr[i10];
                    iArr6[c5] = iArr6[c5] + 1;
                    i10++;
                }
                i10 = iMin + 1;
                bArr2 = bArr9;
                iArr3 = iArr5;
                sArr = sArr3;
                iArr2 = iArr;
            }
            byte[][] bArr10 = bArr2;
            int[][] iArr7 = iArr2;
            int[] iArr8 = iArr3;
            short[] sArr4 = sArr;
            for (int i17 = 0; i17 < i; i17++) {
                hbMakeCodeLengths(bArr10[i17], iArr7[i17], this.data, i2, 20);
            }
            i5++;
            i3 = i9;
            c = c2;
            bArr2 = bArr10;
            iArr3 = iArr8;
            sArr = sArr4;
            iArr2 = iArr7;
        }
        return i6;
    }

    private void sendMTFValues2(int i, int i2) {
        a aVar = this.data;
        byte[] bArr = aVar.sendMTFValues2_pos;
        while (true) {
            i--;
            if (i < 0) {
                break;
            } else {
                bArr[i] = (byte) i;
            }
        }
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = aVar.selector[i3];
            byte b2 = bArr[0];
            int i4 = 0;
            while (b != b2) {
                i4++;
                byte b3 = bArr[i4];
                bArr[i4] = b2;
                b2 = b3;
            }
            bArr[0] = b2;
            aVar.selectorMtf[i3] = (byte) i4;
        }
    }

    private void sendMTFValues3(int i, int i2) {
        a aVar = this.data;
        int[][] iArr = aVar.sendMTFValues_code;
        byte[][] bArr = aVar.sendMTFValues_len;
        for (int i3 = 0; i3 < i; i3++) {
            byte[] bArr2 = bArr[i3];
            int i4 = 32;
            int i5 = i2;
            int i6 = 0;
            while (true) {
                i5--;
                if (i5 >= 0) {
                    int i7 = bArr2[i5] & 255;
                    if (i7 > i6) {
                        i6 = i7;
                    }
                    if (i7 < i4) {
                        i4 = i7;
                    }
                }
            }
            hbAssignCodes(iArr[i3], bArr[i3], i4, i6, i2);
        }
    }

    private void sendMTFValues4() throws IOException {
        a aVar = this.data;
        boolean[] zArr = aVar.inUse;
        boolean[] zArr2 = aVar.sentMTFValues4_inUse16;
        int i = 16;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            zArr2[i] = false;
            int i2 = i * 16;
            int i3 = 16;
            while (true) {
                i3--;
                if (i3 >= 0) {
                    if (zArr[i2 + i3]) {
                        zArr2[i] = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        for (int i4 = 0; i4 < 16; i4++) {
            bsW(1, zArr2[i4] ? 1 : 0);
        }
        OutputStream outputStream = this.out;
        int i5 = this.bsLive;
        int i6 = this.bsBuff;
        for (int i7 = 0; i7 < 16; i7++) {
            if (zArr2[i7]) {
                int i8 = i7 * 16;
                for (int i9 = 0; i9 < 16; i9++) {
                    while (i5 >= 8) {
                        outputStream.write(i6 >> 24);
                        i6 <<= 8;
                        i5 -= 8;
                    }
                    if (zArr[i8 + i9]) {
                        i6 |= 1 << (31 - i5);
                    }
                    i5++;
                }
            }
        }
        this.bsBuff = i6;
        this.bsLive = i5;
    }

    private void sendMTFValues5(int i, int i2) throws IOException {
        bsW(3, i);
        bsW(15, i2);
        OutputStream outputStream = this.out;
        byte[] bArr = this.data.selectorMtf;
        int i3 = this.bsLive;
        int i4 = this.bsBuff;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = bArr[i5] & 255;
            for (int i7 = 0; i7 < i6; i7++) {
                while (i3 >= 8) {
                    outputStream.write(i4 >> 24);
                    i4 <<= 8;
                    i3 -= 8;
                }
                i4 |= 1 << (31 - i3);
                i3++;
            }
            while (i3 >= 8) {
                outputStream.write(i4 >> 24);
                i4 <<= 8;
                i3 -= 8;
            }
            i3++;
        }
        this.bsBuff = i4;
        this.bsLive = i3;
    }

    private void sendMTFValues6(int i, int i2) throws IOException {
        byte[][] bArr = this.data.sendMTFValues_len;
        OutputStream outputStream = this.out;
        int i3 = this.bsLive;
        int i4 = this.bsBuff;
        for (int i5 = 0; i5 < i; i5++) {
            byte[] bArr2 = bArr[i5];
            int i6 = bArr2[0] & 255;
            while (i3 >= 8) {
                outputStream.write(i4 >> 24);
                i4 <<= 8;
                i3 -= 8;
            }
            i4 |= i6 << (27 - i3);
            i3 += 5;
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = bArr2[i7] & 255;
                while (i6 < i8) {
                    while (i3 >= 8) {
                        outputStream.write(i4 >> 24);
                        i4 <<= 8;
                        i3 -= 8;
                    }
                    i4 |= 2 << (30 - i3);
                    i3 += 2;
                    i6++;
                }
                while (i6 > i8) {
                    while (i3 >= 8) {
                        outputStream.write(i4 >> 24);
                        i4 <<= 8;
                        i3 -= 8;
                    }
                    i4 |= 3 << (30 - i3);
                    i3 += 2;
                    i6--;
                }
                while (i3 >= 8) {
                    outputStream.write(i4 >> 24);
                    i4 <<= 8;
                    i3 -= 8;
                }
                i3++;
            }
        }
        this.bsBuff = i4;
        this.bsLive = i3;
    }

    private void sendMTFValues7() throws IOException {
        a aVar = this.data;
        byte[][] bArr = aVar.sendMTFValues_len;
        int[][] iArr = aVar.sendMTFValues_code;
        OutputStream outputStream = this.out;
        byte[] bArr2 = aVar.selector;
        char[] cArr = aVar.sfmap;
        int i = this.nMTF;
        int i2 = this.bsLive;
        int i3 = this.bsBuff;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int iMin = Math.min(i4 + 49, i - 1);
            int i6 = bArr2[i5] & 255;
            int[] iArr2 = iArr[i6];
            byte[] bArr3 = bArr[i6];
            while (i4 <= iMin) {
                char c = cArr[i4];
                while (i2 >= 8) {
                    outputStream.write(i3 >> 24);
                    i3 <<= 8;
                    i2 -= 8;
                }
                int i7 = bArr3[c] & 255;
                i3 |= iArr2[c] << ((32 - i2) - i7);
                i2 += i7;
                i4++;
            }
            i4 = iMin + 1;
            i5++;
        }
        this.bsBuff = i3;
        this.bsLive = i2;
    }

    private void write0(int i) throws IOException {
        int i2 = this.currentChar;
        if (i2 == -1) {
            this.currentChar = i & 255;
            this.runLength++;
            return;
        }
        int i3 = i & 255;
        if (i2 != i3) {
            writeRun();
            this.runLength = 1;
            this.currentChar = i3;
            return;
        }
        int i4 = this.runLength + 1;
        this.runLength = i4;
        if (i4 > 254) {
            writeRun();
            this.currentChar = -1;
            this.runLength = 0;
        }
    }

    private void writeRun() throws IOException {
        int i = this.last;
        if (i >= this.allowableBlockSize) {
            endBlock();
            initBlock();
            writeRun();
            return;
        }
        int i2 = this.currentChar;
        a aVar = this.data;
        aVar.inUse[i2] = true;
        byte b = (byte) i2;
        int i3 = this.runLength;
        this.crc.update(i2, i3);
        if (i3 == 1) {
            aVar.block[i + 2] = b;
            this.last = i + 1;
            return;
        }
        if (i3 == 2) {
            byte[] bArr = aVar.block;
            int i4 = i + 2;
            bArr[i4] = b;
            bArr[i + 3] = b;
            this.last = i4;
            return;
        }
        if (i3 == 3) {
            byte[] bArr2 = aVar.block;
            bArr2[i + 2] = b;
            int i5 = i + 3;
            bArr2[i5] = b;
            bArr2[i + 4] = b;
            this.last = i5;
            return;
        }
        int i6 = i3 - 4;
        aVar.inUse[i6] = true;
        byte[] bArr3 = aVar.block;
        bArr3[i + 2] = b;
        bArr3[i + 3] = b;
        bArr3[i + 4] = b;
        int i7 = i + 5;
        bArr3[i7] = b;
        bArr3[i + 6] = (byte) i6;
        this.last = i7;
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
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IndexOutOfBoundsException(a9.b("offs(", i, ") < 0."));
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(a9.b("len(", i2, ") < 0."));
        }
        int i3 = i + i2;
        if (i3 <= bArr.length) {
            if (this.closed) {
                k3.y("Stream closed");
                return;
            }
            while (i < i3) {
                write0(bArr[i]);
                i++;
            }
            return;
        }
        throw new IndexOutOfBoundsException("offs(" + i + ") + len(" + i2 + ") > buf.length(" + bArr.length + ").");
    }

    public BZip2CompressorOutputStream(OutputStream outputStream) {
        this(outputStream, 9);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (!this.closed) {
            write0(i);
        } else {
            k3.y("Closed");
        }
    }
}
