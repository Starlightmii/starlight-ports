package org.apache.commons.compress.compressors.bzip2;

import a0.c;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteOrder;
import java.util.Arrays;
import okio.a;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.BitInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.input.CloseShieldInputStream;

/* JADX INFO: loaded from: classes.dex */
public class BZip2CompressorInputStream extends CompressorInputStream implements BZip2Constants, InputStreamStatistics {
    private static final int EOF = 0;
    private static final int NO_RAND_PART_A_STATE = 5;
    private static final int NO_RAND_PART_B_STATE = 6;
    private static final int NO_RAND_PART_C_STATE = 7;
    private static final int RAND_PART_A_STATE = 2;
    private static final int RAND_PART_B_STATE = 3;
    private static final int RAND_PART_C_STATE = 4;
    private static final int START_BLOCK_STATE = 1;
    private BitInputStream bin;
    private boolean blockRandomised;
    private int blockSize100k;
    private int computedBlockCRC;
    private int computedCombinedCRC;
    private final CRC crc;
    private int currentState;
    private Data data;
    private final boolean decompressConcatenated;
    private int last;
    private int nInUse;
    private int origPtr;
    private int storedBlockCRC;
    private int storedCombinedCRC;
    private int su_ch2;
    private int su_chPrev;
    private int su_count;
    private int su_i2;
    private int su_j2;
    private int su_rNToGo;
    private int su_rTPos;
    private int su_tPos;
    private char su_z;

    public static final class Data {
        final int[][] base;
        final int[] cftab;
        final char[] getAndMoveToFrontDecode_yy;
        final int[][] limit;
        final byte[] ll8;
        final int[] minLens;
        final int[][] perm;
        final byte[] recvDecodingTables_pos;
        final char[][] temp_charArray2d;
        int[] tt;
        final boolean[] inUse = new boolean[CpioConstants.C_IRUSR];
        final byte[] seqToUnseq = new byte[CpioConstants.C_IRUSR];
        final byte[] selector = new byte[BZip2Constants.MAX_SELECTORS];
        final byte[] selectorMtf = new byte[BZip2Constants.MAX_SELECTORS];
        final int[] unzftab = new int[CpioConstants.C_IRUSR];

        public Data(int i7) {
            int[] iArr = {6, BZip2Constants.MAX_ALPHA_SIZE};
            Class cls = Integer.TYPE;
            this.limit = (int[][]) Array.newInstance((Class<?>) cls, iArr);
            this.base = (int[][]) Array.newInstance((Class<?>) cls, 6, BZip2Constants.MAX_ALPHA_SIZE);
            this.perm = (int[][]) Array.newInstance((Class<?>) cls, 6, BZip2Constants.MAX_ALPHA_SIZE);
            this.minLens = new int[6];
            this.cftab = new int[TarConstants.MAGIC_OFFSET];
            this.getAndMoveToFrontDecode_yy = new char[CpioConstants.C_IRUSR];
            this.temp_charArray2d = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, BZip2Constants.MAX_ALPHA_SIZE);
            this.recvDecodingTables_pos = new byte[6];
            this.ll8 = new byte[i7 * BZip2Constants.BASEBLOCKSIZE];
        }

        public int[] initTT(int i7) {
            int[] iArr = this.tt;
            if (iArr != null && iArr.length >= i7) {
                return iArr;
            }
            int[] iArr2 = new int[i7];
            this.tt = iArr2;
            return iArr2;
        }
    }

    public BZip2CompressorInputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    private static boolean bsGetBit(BitInputStream bitInputStream) {
        return bsR(bitInputStream, 1) != 0;
    }

    private static int bsGetInt(BitInputStream bitInputStream) {
        return bsR(bitInputStream, 32);
    }

    private static char bsGetUByte(BitInputStream bitInputStream) {
        return (char) bsR(bitInputStream, 8);
    }

    private static int bsR(BitInputStream bitInputStream, int i7) throws IOException {
        long bits = bitInputStream.readBits(i7);
        if (bits >= 0) {
            return (int) bits;
        }
        throw new IOException("Unexpected end of stream");
    }

    private static void checkBounds(int i7, int i10, String str) throws IOException {
        if (i7 < 0) {
            throw new IOException(c.o("Corrupted input, ", str, " value negative"));
        }
        if (i7 >= i10) {
            throw new IOException(c.o("Corrupted input, ", str, " value too big"));
        }
    }

    private boolean complete() throws IOException {
        int iBsGetInt = bsGetInt(this.bin);
        this.storedCombinedCRC = iBsGetInt;
        this.currentState = 0;
        this.data = null;
        if (iBsGetInt == this.computedCombinedCRC) {
            return (this.decompressConcatenated && init(false)) ? false : true;
        }
        throw new IOException("BZip2 CRC error");
    }

    private void createHuffmanDecodingTables(int i7, int i10) throws IOException {
        Data data = this.data;
        char[][] cArr = data.temp_charArray2d;
        int[] iArr = data.minLens;
        int[][] iArr2 = data.limit;
        int[][] iArr3 = data.base;
        int[][] iArr4 = data.perm;
        for (int i11 = 0; i11 < i10; i11++) {
            char[] cArr2 = cArr[i11];
            char c5 = 0;
            char c10 = ' ';
            int i12 = i7;
            while (true) {
                i12--;
                if (i12 >= 0) {
                    char c11 = cArr2[i12];
                    if (c11 > c5) {
                        c5 = c11;
                    }
                    if (c11 < c10) {
                        c10 = c11;
                    }
                }
            }
            hbCreateDecodeTables(iArr2[i11], iArr3[i11], iArr4[i11], cArr[i11], c10, c5, i7);
            iArr[i11] = c10;
        }
    }

    private void endBlock() throws IOException {
        int value = this.crc.getValue();
        this.computedBlockCRC = value;
        int i7 = this.storedBlockCRC;
        if (i7 == value) {
            int i10 = this.computedCombinedCRC;
            this.computedCombinedCRC = value ^ ((i10 >>> 31) | (i10 << 1));
        } else {
            int i11 = this.storedCombinedCRC;
            this.computedCombinedCRC = ((i11 >>> 31) | (i11 << 1)) ^ i7;
            throw new IOException("BZip2 CRC error");
        }
    }

    private void getAndMoveToFrontDecode() throws IOException {
        char[] cArr;
        int i7;
        BitInputStream bitInputStream = this.bin;
        this.origPtr = bsR(bitInputStream, 24);
        recvDecodingTables();
        Data data = this.data;
        byte[] bArr = data.ll8;
        int[] iArr = data.unzftab;
        byte[] bArr2 = data.selector;
        byte[] bArr3 = data.seqToUnseq;
        char[] cArr2 = data.getAndMoveToFrontDecode_yy;
        int[] iArr2 = data.minLens;
        int[][] iArr3 = data.limit;
        int[][] iArr4 = data.base;
        int[][] iArr5 = data.perm;
        int i10 = this.blockSize100k * BZip2Constants.BASEBLOCKSIZE;
        int i11 = CpioConstants.C_IRUSR;
        while (true) {
            i11--;
            if (i11 < 0) {
                break;
            }
            cArr2[i11] = (char) i11;
            iArr[i11] = 0;
        }
        int i12 = this.nInUse + 1;
        int andMoveToFrontDecode0 = getAndMoveToFrontDecode0();
        int i13 = 0;
        int i14 = bArr2[0] & 255;
        checkBounds(i14, 6, "zt");
        int[] iArr6 = iArr4[i14];
        int[] iArr7 = iArr3[i14];
        int[] iArr8 = iArr5[i14];
        int i15 = iArr2[i14];
        int i16 = andMoveToFrontDecode0;
        int i17 = 0;
        int i18 = 49;
        int i19 = -1;
        while (i16 != i12) {
            iArr = iArr;
            bArr2 = bArr2;
            String str = "groupNo";
            bArr3 = bArr3;
            iArr2 = iArr2;
            iArr3 = iArr3;
            iArr4 = iArr4;
            if (i16 == 0 || i16 == 1) {
                int i20 = i12;
                int i21 = 1;
                int i22 = -1;
                while (true) {
                    if (i16 != 0) {
                        cArr = cArr2;
                        if (i16 != 1) {
                            break;
                        } else {
                            i22 += i21 << 1;
                        }
                    } else {
                        i22 += i21;
                        cArr = cArr2;
                    }
                    if (i18 == 0) {
                        int i23 = i17 + 1;
                        checkBounds(i23, BZip2Constants.MAX_SELECTORS, str);
                        int i24 = bArr2[i23] & 255;
                        checkBounds(i24, 6, "zt");
                        iArr6 = iArr4[i24];
                        iArr7 = iArr3[i24];
                        iArr8 = iArr5[i24];
                        i15 = iArr2[i24];
                        i17 = i23;
                        i18 = 49;
                    } else {
                        i18--;
                    }
                    checkBounds(i15, BZip2Constants.MAX_ALPHA_SIZE, "zn");
                    int iBsR = bsR(bitInputStream, i15);
                    int i25 = i15;
                    while (iBsR > iArr7[i25]) {
                        int i26 = i25 + 1;
                        checkBounds(i26, BZip2Constants.MAX_ALPHA_SIZE, "zn");
                        iBsR = (iBsR << 1) | bsR(bitInputStream, 1);
                        i25 = i26;
                        str = str;
                    }
                    int i27 = iBsR - iArr6[i25];
                    checkBounds(i27, BZip2Constants.MAX_ALPHA_SIZE, "zvec");
                    i16 = iArr8[i27];
                    i21 <<= 1;
                    cArr2 = cArr;
                    str = str;
                }
                checkBounds(i22, this.data.ll8.length, "s");
                i13 = 0;
                char c5 = cArr[0];
                checkBounds(c5, CpioConstants.C_IRUSR, "yy");
                byte b10 = bArr3[c5];
                int i28 = b10 & 255;
                iArr[i28] = i22 + 1 + iArr[i28];
                int i29 = i19 + 1;
                int i30 = i29 + i22;
                checkBounds(i30, this.data.ll8.length, "lastShadow");
                Arrays.fill(bArr, i29, i30 + 1, b10);
                if (i30 >= i10) {
                    throw new IOException(a.i("Block overrun while expanding RLE in MTF, ", i30, i10, " exceeds "));
                }
                i19 = i30;
                i12 = i20;
                cArr2 = cArr;
            } else {
                i19++;
                if (i19 >= i10) {
                    throw new IOException(a.i("Block overrun in MTF, ", i19, i10, " exceeds "));
                }
                checkBounds(i16, TarConstants.MAGIC_OFFSET, "nextSym");
                int i31 = i16 - 1;
                char c10 = cArr2[i31];
                int i32 = i12;
                checkBounds(c10, CpioConstants.C_IRUSR, "yy");
                byte b11 = bArr3[c10];
                int i33 = b11 & 255;
                iArr[i33] = iArr[i33] + 1;
                bArr[i19] = b11;
                if (i16 <= 16) {
                    while (i31 > 0) {
                        int i34 = i31 - 1;
                        cArr2[i31] = cArr2[i34];
                        i31 = i34;
                    }
                    i7 = i13;
                } else {
                    i7 = i13;
                    System.arraycopy(cArr2, i7, cArr2, 1, i31);
                }
                cArr2[i7] = c10;
                if (i18 == 0) {
                    int i35 = i17 + 1;
                    checkBounds(i35, BZip2Constants.MAX_SELECTORS, "groupNo");
                    int i36 = bArr2[i35] & 255;
                    checkBounds(i36, 6, "zt");
                    int[] iArr9 = iArr4[i36];
                    int[] iArr10 = iArr3[i36];
                    int[] iArr11 = iArr5[i36];
                    i15 = iArr2[i36];
                    i17 = i35;
                    iArr6 = iArr9;
                    iArr7 = iArr10;
                    iArr8 = iArr11;
                    i18 = 49;
                } else {
                    i18--;
                }
                checkBounds(i15, BZip2Constants.MAX_ALPHA_SIZE, "zn");
                int iBsR2 = bsR(bitInputStream, i15);
                int i37 = i15;
                while (iBsR2 > iArr7[i37]) {
                    i37++;
                    checkBounds(i37, BZip2Constants.MAX_ALPHA_SIZE, "zn");
                    iBsR2 = (iBsR2 << 1) | bsR(bitInputStream, 1);
                }
                int i38 = iBsR2 - iArr6[i37];
                checkBounds(i38, BZip2Constants.MAX_ALPHA_SIZE, "zvec");
                i16 = iArr8[i38];
                i12 = i32;
                i13 = 0;
            }
        }
        this.last = i19;
    }

    private int getAndMoveToFrontDecode0() throws IOException {
        Data data = this.data;
        int i7 = data.selector[0] & 255;
        checkBounds(i7, 6, "zt");
        int[] iArr = data.limit[i7];
        int i10 = data.minLens[i7];
        checkBounds(i10, BZip2Constants.MAX_ALPHA_SIZE, "zn");
        int iBsR = bsR(this.bin, i10);
        while (iBsR > iArr[i10]) {
            i10++;
            checkBounds(i10, BZip2Constants.MAX_ALPHA_SIZE, "zn");
            iBsR = (iBsR << 1) | bsR(this.bin, 1);
        }
        int i11 = iBsR - data.base[i7][i10];
        checkBounds(i11, BZip2Constants.MAX_ALPHA_SIZE, "zvec");
        return data.perm[i7][i11];
    }

    private static void hbCreateDecodeTables(int[] iArr, int[] iArr2, int[] iArr3, char[] cArr, int i7, int i10, int i11) throws IOException {
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i7; i14 <= i10; i14++) {
            for (int i15 = 0; i15 < i11; i15++) {
                if (cArr[i15] == i14) {
                    iArr3[i13] = i15;
                    i13++;
                }
            }
        }
        int i16 = 23;
        while (true) {
            i16--;
            if (i16 <= 0) {
                break;
            }
            iArr2[i16] = 0;
            iArr[i16] = 0;
        }
        for (int i17 = 0; i17 < i11; i17++) {
            char c5 = cArr[i17];
            checkBounds(c5, BZip2Constants.MAX_ALPHA_SIZE, "length");
            int i18 = c5 + 1;
            iArr2[i18] = iArr2[i18] + 1;
        }
        int i19 = iArr2[0];
        for (int i20 = 1; i20 < 23; i20++) {
            i19 += iArr2[i20];
            iArr2[i20] = i19;
        }
        int i21 = iArr2[i7];
        int i22 = i7;
        while (i22 <= i10) {
            int i23 = i22 + 1;
            int i24 = iArr2[i23];
            int i25 = (i24 - i21) + i12;
            iArr[i22] = i25 - 1;
            i12 = i25 << 1;
            i22 = i23;
            i21 = i24;
        }
        for (int i26 = i7 + 1; i26 <= i10; i26++) {
            iArr2[i26] = ((iArr[i26 - 1] + 1) << 1) - iArr2[i26];
        }
    }

    private boolean init(boolean z10) throws IOException {
        BitInputStream bitInputStream = this.bin;
        if (bitInputStream == null) {
            throw new IOException("No InputStream");
        }
        if (!z10) {
            bitInputStream.clearBitCache();
        }
        int nextByte = readNextByte(this.bin);
        if (nextByte == -1 && !z10) {
            return false;
        }
        int nextByte2 = readNextByte(this.bin);
        int nextByte3 = readNextByte(this.bin);
        if (nextByte != 66 || nextByte2 != 90 || nextByte3 != 104) {
            throw new IOException(z10 ? "Stream is not in the BZip2 format" : "Garbage after a valid BZip2 stream");
        }
        int nextByte4 = readNextByte(this.bin);
        if (nextByte4 < 49 || nextByte4 > 57) {
            throw new IOException("BZip2 block size is invalid");
        }
        this.blockSize100k = nextByte4 - 48;
        this.computedCombinedCRC = 0;
        return true;
    }

    private void initBlock() throws IOException {
        BitInputStream bitInputStream = this.bin;
        do {
            char cBsGetUByte = bsGetUByte(bitInputStream);
            char cBsGetUByte2 = bsGetUByte(bitInputStream);
            char cBsGetUByte3 = bsGetUByte(bitInputStream);
            char cBsGetUByte4 = bsGetUByte(bitInputStream);
            char cBsGetUByte5 = bsGetUByte(bitInputStream);
            char cBsGetUByte6 = bsGetUByte(bitInputStream);
            if (cBsGetUByte != 23 || cBsGetUByte2 != 'r' || cBsGetUByte3 != 'E' || cBsGetUByte4 != '8' || cBsGetUByte5 != 'P' || cBsGetUByte6 != 144) {
                if (cBsGetUByte != '1' || cBsGetUByte2 != 'A' || cBsGetUByte3 != 'Y' || cBsGetUByte4 != '&' || cBsGetUByte5 != 'S' || cBsGetUByte6 != 'Y') {
                    this.currentState = 0;
                    throw new IOException("Bad block header");
                }
                this.storedBlockCRC = bsGetInt(bitInputStream);
                this.blockRandomised = bsR(bitInputStream, 1) == 1;
                if (this.data == null) {
                    this.data = new Data(this.blockSize100k);
                }
                getAndMoveToFrontDecode();
                this.crc.reset();
                this.currentState = 1;
                return;
            }
        } while (!complete());
    }

    private void makeMaps() {
        Data data = this.data;
        boolean[] zArr = data.inUse;
        byte[] bArr = data.seqToUnseq;
        int i7 = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (zArr[i10]) {
                bArr[i7] = (byte) i10;
                i7++;
            }
        }
        this.nInUse = i7;
    }

    public static boolean matches(byte[] bArr, int i7) {
        return i7 >= 3 && bArr[0] == 66 && bArr[1] == 90 && bArr[2] == 104;
    }

    private int read0() {
        switch (this.currentState) {
            case 0:
                return -1;
            case 1:
                return setupBlock();
            case 2:
                throw new IllegalStateException();
            case 3:
                return setupRandPartB();
            case 4:
                return setupRandPartC();
            case 5:
                throw new IllegalStateException();
            case 6:
                return setupNoRandPartB();
            case 7:
                return setupNoRandPartC();
            default:
                throw new IllegalStateException();
        }
    }

    private int readNextByte(BitInputStream bitInputStream) {
        return (int) bitInputStream.readBits(8);
    }

    private void recvDecodingTables() throws IOException {
        BitInputStream bitInputStream = this.bin;
        Data data = this.data;
        boolean[] zArr = data.inUse;
        byte[] bArr = data.recvDecodingTables_pos;
        byte[] bArr2 = data.selector;
        byte[] bArr3 = data.selectorMtf;
        int i7 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            if (bsGetBit(bitInputStream)) {
                i7 |= 1 << i10;
            }
        }
        Arrays.fill(zArr, false);
        for (int i11 = 0; i11 < 16; i11++) {
            if (((1 << i11) & i7) != 0) {
                int i12 = i11 << 4;
                for (int i13 = 0; i13 < 16; i13++) {
                    if (bsGetBit(bitInputStream)) {
                        zArr[i12 + i13] = true;
                    }
                }
            }
        }
        makeMaps();
        int i14 = this.nInUse + 2;
        int iBsR = bsR(bitInputStream, 3);
        int iBsR2 = bsR(bitInputStream, 15);
        if (iBsR2 < 0) {
            throw new IOException("Corrupted input, nSelectors value negative");
        }
        checkBounds(i14, 259, "alphaSize");
        checkBounds(iBsR, 7, "nGroups");
        for (int i15 = 0; i15 < iBsR2; i15++) {
            int i16 = 0;
            while (bsGetBit(bitInputStream)) {
                i16++;
            }
            if (i15 < 18002) {
                bArr3[i15] = (byte) i16;
            }
        }
        int iMin = Math.min(iBsR2, BZip2Constants.MAX_SELECTORS);
        int i17 = iBsR;
        while (true) {
            i17--;
            if (i17 < 0) {
                break;
            } else {
                bArr[i17] = (byte) i17;
            }
        }
        for (int i18 = 0; i18 < iMin; i18++) {
            int i19 = bArr3[i18] & 255;
            checkBounds(i19, 6, "selectorMtf");
            byte b10 = bArr[i19];
            while (i19 > 0) {
                bArr[i19] = bArr[i19 - 1];
                i19--;
            }
            bArr[0] = b10;
            bArr2[i18] = b10;
        }
        char[][] cArr = data.temp_charArray2d;
        for (int i20 = 0; i20 < iBsR; i20++) {
            int iBsR3 = bsR(bitInputStream, 5);
            char[] cArr2 = cArr[i20];
            for (int i21 = 0; i21 < i14; i21++) {
                while (bsGetBit(bitInputStream)) {
                    iBsR3 += bsGetBit(bitInputStream) ? -1 : 1;
                }
                cArr2[i21] = (char) iBsR3;
            }
        }
        createHuffmanDecodingTables(i14, iBsR);
    }

    private int setupBlock() throws IOException {
        Data data;
        if (this.currentState == 0 || (data = this.data) == null) {
            return -1;
        }
        int[] iArr = data.cftab;
        int i7 = this.last + 1;
        int[] iArrInitTT = data.initTT(i7);
        Data data2 = this.data;
        byte[] bArr = data2.ll8;
        iArr[0] = 0;
        System.arraycopy(data2.unzftab, 0, iArr, 1, CpioConstants.C_IRUSR);
        int i10 = iArr[0];
        for (int i11 = 1; i11 <= 256; i11++) {
            i10 += iArr[i11];
            iArr[i11] = i10;
        }
        int i12 = this.last;
        for (int i13 = 0; i13 <= i12; i13++) {
            int i14 = bArr[i13] & 255;
            int i15 = iArr[i14];
            iArr[i14] = i15 + 1;
            checkBounds(i15, i7, "tt index");
            iArrInitTT[i15] = i13;
        }
        int i16 = this.origPtr;
        if (i16 < 0 || i16 >= iArrInitTT.length) {
            throw new IOException("Stream corrupted");
        }
        this.su_tPos = iArrInitTT[i16];
        this.su_count = 0;
        this.su_i2 = 0;
        this.su_ch2 = CpioConstants.C_IRUSR;
        if (!this.blockRandomised) {
            return setupNoRandPartA();
        }
        this.su_rNToGo = 0;
        this.su_rTPos = 0;
        return setupRandPartA();
    }

    private int setupNoRandPartA() throws IOException {
        if (this.su_i2 > this.last) {
            this.currentState = 5;
            endBlock();
            initBlock();
            return setupBlock();
        }
        this.su_chPrev = this.su_ch2;
        Data data = this.data;
        byte[] bArr = data.ll8;
        int i7 = this.su_tPos;
        int i10 = bArr[i7] & 255;
        this.su_ch2 = i10;
        checkBounds(i7, data.tt.length, "su_tPos");
        this.su_tPos = this.data.tt[this.su_tPos];
        this.su_i2++;
        this.currentState = 6;
        this.crc.update(i10);
        return i10;
    }

    private int setupNoRandPartB() throws IOException {
        if (this.su_ch2 != this.su_chPrev) {
            this.su_count = 1;
            return setupNoRandPartA();
        }
        int i7 = this.su_count + 1;
        this.su_count = i7;
        if (i7 < 4) {
            return setupNoRandPartA();
        }
        checkBounds(this.su_tPos, this.data.ll8.length, "su_tPos");
        Data data = this.data;
        byte[] bArr = data.ll8;
        int i10 = this.su_tPos;
        this.su_z = (char) (bArr[i10] & 255);
        this.su_tPos = data.tt[i10];
        this.su_j2 = 0;
        return setupNoRandPartC();
    }

    private int setupNoRandPartC() {
        if (this.su_j2 >= this.su_z) {
            this.su_i2++;
            this.su_count = 0;
            return setupNoRandPartA();
        }
        int i7 = this.su_ch2;
        this.crc.update(i7);
        this.su_j2++;
        this.currentState = 7;
        return i7;
    }

    private int setupRandPartA() throws IOException {
        if (this.su_i2 > this.last) {
            endBlock();
            initBlock();
            return setupBlock();
        }
        this.su_chPrev = this.su_ch2;
        Data data = this.data;
        byte[] bArr = data.ll8;
        int i7 = this.su_tPos;
        int i10 = bArr[i7] & 255;
        checkBounds(i7, data.tt.length, "su_tPos");
        this.su_tPos = this.data.tt[this.su_tPos];
        int i11 = this.su_rNToGo;
        if (i11 == 0) {
            this.su_rNToGo = Rand.rNums(this.su_rTPos) - 1;
            int i12 = this.su_rTPos + 1;
            this.su_rTPos = i12;
            if (i12 == 512) {
                this.su_rTPos = 0;
            }
        } else {
            this.su_rNToGo = i11 - 1;
        }
        int i13 = i10 ^ (this.su_rNToGo == 1 ? 1 : 0);
        this.su_ch2 = i13;
        this.su_i2++;
        this.currentState = 3;
        this.crc.update(i13);
        return i13;
    }

    private int setupRandPartB() throws IOException {
        if (this.su_ch2 != this.su_chPrev) {
            this.currentState = 2;
            this.su_count = 1;
            return setupRandPartA();
        }
        int i7 = this.su_count + 1;
        this.su_count = i7;
        if (i7 < 4) {
            this.currentState = 2;
            return setupRandPartA();
        }
        Data data = this.data;
        byte[] bArr = data.ll8;
        int i10 = this.su_tPos;
        this.su_z = (char) (bArr[i10] & 255);
        checkBounds(i10, data.tt.length, "su_tPos");
        this.su_tPos = this.data.tt[this.su_tPos];
        int i11 = this.su_rNToGo;
        if (i11 == 0) {
            this.su_rNToGo = Rand.rNums(this.su_rTPos) - 1;
            int i12 = this.su_rTPos + 1;
            this.su_rTPos = i12;
            if (i12 == 512) {
                this.su_rTPos = 0;
            }
        } else {
            this.su_rNToGo = i11 - 1;
        }
        this.su_j2 = 0;
        this.currentState = 4;
        if (this.su_rNToGo == 1) {
            this.su_z = (char) (this.su_z ^ 1);
        }
        return setupRandPartC();
    }

    private int setupRandPartC() {
        if (this.su_j2 < this.su_z) {
            this.crc.update(this.su_ch2);
            this.su_j2++;
            return this.su_ch2;
        }
        this.currentState = 2;
        this.su_i2++;
        this.su_count = 0;
        return setupRandPartA();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        BitInputStream bitInputStream = this.bin;
        if (bitInputStream != null) {
            try {
                bitInputStream.close();
            } finally {
                this.data = null;
                this.bin = null;
            }
        }
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.bin.getBytesRead();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.bin == null) {
            throw new IOException("Stream closed");
        }
        int i7 = read0();
        count(i7 < 0 ? -1 : 1);
        return i7;
    }

    public BZip2CompressorInputStream(InputStream inputStream, boolean z10) throws IOException {
        this.crc = new CRC();
        this.currentState = 1;
        this.bin = new BitInputStream(inputStream == System.in ? CloseShieldInputStream.wrap(inputStream) : inputStream, ByteOrder.BIG_ENDIAN);
        this.decompressConcatenated = z10;
        init(true);
        initBlock();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(c.l("offs(", i7, ") < 0."));
        }
        if (i10 >= 0) {
            int i11 = i7 + i10;
            if (i11 <= bArr.length) {
                if (this.bin == null) {
                    throw new IOException("Stream closed");
                }
                if (i10 == 0) {
                    return 0;
                }
                int i12 = i7;
                while (i12 < i11) {
                    int i13 = read0();
                    if (i13 < 0) {
                        break;
                    }
                    bArr[i12] = (byte) i13;
                    count(1);
                    i12++;
                }
                if (i12 == i7) {
                    return -1;
                }
                return i12 - i7;
            }
            throw new IndexOutOfBoundsException(a.l(c.r("offs(", i7, i10, ") + len(", ") > dest.length("), bArr.length, ")."));
        }
        throw new IndexOutOfBoundsException(c.l("len(", i10, ") < 0."));
    }
}
