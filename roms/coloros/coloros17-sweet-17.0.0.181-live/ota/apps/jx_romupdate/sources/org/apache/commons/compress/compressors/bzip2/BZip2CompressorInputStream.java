package org.apache.commons.compress.compressors.bzip2;

import defpackage.a9;
import defpackage.b5;
import defpackage.ec;
import defpackage.k3;
import defpackage.p4;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.BitInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class BZip2CompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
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
    private final p4 crc;
    private int currentState;
    private a data;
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

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class a {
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
        final byte[] selector = new byte[18002];
        final byte[] selectorMtf = new byte[18002];
        final int[] unzftab = new int[CpioConstants.C_IRUSR];

        public a(int i) {
            Class cls = Integer.TYPE;
            this.limit = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.base = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.perm = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.minLens = new int[6];
            this.cftab = new int[TarConstants.MAGIC_OFFSET];
            this.getAndMoveToFrontDecode_yy = new char[CpioConstants.C_IRUSR];
            this.temp_charArray2d = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
            this.recvDecodingTables_pos = new byte[6];
            this.ll8 = new byte[i * 100000];
        }

        public int[] initTT(int i) {
            int[] iArr = this.tt;
            if (iArr != null && iArr.length >= i) {
                return iArr;
            }
            int[] iArr2 = new int[i];
            this.tt = iArr2;
            return iArr2;
        }
    }

    public BZip2CompressorInputStream(InputStream inputStream, boolean z) throws IOException {
        this.crc = new p4();
        this.currentState = 1;
        this.bin = new BitInputStream(inputStream == System.in ? b5.x(inputStream) : inputStream, ByteOrder.BIG_ENDIAN);
        this.decompressConcatenated = z;
        init(true);
        initBlock();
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

    private static int bsR(BitInputStream bitInputStream, int i) throws IOException {
        long bits = bitInputStream.readBits(i);
        if (bits >= 0) {
            return (int) bits;
        }
        k3.y("Unexpected end of stream");
        return 0;
    }

    private static void checkBounds(int i, int i2, String str) throws IOException {
        if (i < 0) {
            k3.y(a9.d("Corrupted input, ", str, " value negative"));
        } else {
            if (i < i2) {
                return;
            }
            k3.y(a9.d("Corrupted input, ", str, " value too big"));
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
        k3.y("BZip2 CRC error");
        return false;
    }

    private void createHuffmanDecodingTables(int i, int i2) throws IOException {
        a aVar = this.data;
        char[][] cArr = aVar.temp_charArray2d;
        int[] iArr = aVar.minLens;
        int[][] iArr2 = aVar.limit;
        int[][] iArr3 = aVar.base;
        int[][] iArr4 = aVar.perm;
        for (int i3 = 0; i3 < i2; i3++) {
            char[] cArr2 = cArr[i3];
            char c = 0;
            char c2 = ' ';
            int i4 = i;
            while (true) {
                i4--;
                if (i4 >= 0) {
                    char c3 = cArr2[i4];
                    if (c3 > c) {
                        c = c3;
                    }
                    if (c3 < c2) {
                        c2 = c3;
                    }
                }
            }
            hbCreateDecodeTables(iArr2[i3], iArr3[i3], iArr4[i3], cArr[i3], c2, c, i);
            iArr[i3] = c2;
        }
    }

    private void endBlock() throws IOException {
        int value = this.crc.getValue();
        this.computedBlockCRC = value;
        int i = this.storedBlockCRC;
        if (i == value) {
            int i2 = this.computedCombinedCRC;
            this.computedCombinedCRC = value ^ ((i2 >>> 31) | (i2 << 1));
        } else {
            int i3 = this.storedCombinedCRC;
            this.computedCombinedCRC = ((i3 >>> 31) | (i3 << 1)) ^ i;
            k3.y("BZip2 CRC error");
        }
    }

    private void getAndMoveToFrontDecode() throws IOException {
        char[] cArr;
        int i;
        BitInputStream bitInputStream = this.bin;
        this.origPtr = bsR(bitInputStream, 24);
        recvDecodingTables();
        a aVar = this.data;
        byte[] bArr = aVar.ll8;
        int[] iArr = aVar.unzftab;
        byte[] bArr2 = aVar.selector;
        byte[] bArr3 = aVar.seqToUnseq;
        char[] cArr2 = aVar.getAndMoveToFrontDecode_yy;
        int[] iArr2 = aVar.minLens;
        int[][] iArr3 = aVar.limit;
        int[][] iArr4 = aVar.base;
        int[][] iArr5 = aVar.perm;
        int i2 = this.blockSize100k * 100000;
        int i3 = CpioConstants.C_IRUSR;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            cArr2[i3] = (char) i3;
            iArr[i3] = 0;
        }
        int i4 = this.nInUse + 1;
        int andMoveToFrontDecode0 = getAndMoveToFrontDecode0();
        int i5 = 0;
        int i6 = bArr2[0] & 255;
        checkBounds(i6, 6, "zt");
        int[] iArr6 = iArr4[i6];
        int[] iArr7 = iArr3[i6];
        int[] iArr8 = iArr5[i6];
        int i7 = iArr2[i6];
        int i8 = andMoveToFrontDecode0;
        int i9 = 0;
        int i10 = 49;
        int i11 = -1;
        while (i8 != i4) {
            iArr = iArr;
            bArr2 = bArr2;
            String str = "groupNo";
            bArr3 = bArr3;
            iArr2 = iArr2;
            iArr3 = iArr3;
            iArr4 = iArr4;
            if (i8 == 0 || i8 == 1) {
                int i12 = i4;
                int i13 = 1;
                int i14 = -1;
                while (true) {
                    if (i8 != 0) {
                        cArr = cArr2;
                        if (i8 != 1) {
                            break;
                        } else {
                            i14 += i13 << 1;
                        }
                    } else {
                        i14 += i13;
                        cArr = cArr2;
                    }
                    if (i10 == 0) {
                        int i15 = i9 + 1;
                        checkBounds(i15, 18002, str);
                        int i16 = bArr2[i15] & 255;
                        checkBounds(i16, 6, "zt");
                        iArr6 = iArr4[i16];
                        iArr7 = iArr3[i16];
                        iArr8 = iArr5[i16];
                        i7 = iArr2[i16];
                        i9 = i15;
                        i10 = 49;
                    } else {
                        i10--;
                    }
                    checkBounds(i7, 258, "zn");
                    int iBsR = bsR(bitInputStream, i7);
                    int i17 = i7;
                    while (iBsR > iArr7[i17]) {
                        int i18 = i17 + 1;
                        checkBounds(i18, 258, "zn");
                        iBsR = (iBsR << 1) | bsR(bitInputStream, 1);
                        i17 = i18;
                        str = str;
                    }
                    int i19 = iBsR - iArr6[i17];
                    checkBounds(i19, 258, "zvec");
                    i8 = iArr8[i19];
                    i13 <<= 1;
                    cArr2 = cArr;
                    str = str;
                }
                checkBounds(i14, this.data.ll8.length, "s");
                i5 = 0;
                char c = cArr[0];
                checkBounds(c, CpioConstants.C_IRUSR, "yy");
                byte b = bArr3[c];
                int i20 = b & 255;
                iArr[i20] = i14 + 1 + iArr[i20];
                int i21 = i11 + 1;
                int i22 = i21 + i14;
                checkBounds(i22, this.data.ll8.length, "lastShadow");
                Arrays.fill(bArr, i21, i22 + 1, b);
                if (i22 >= i2) {
                    k3.l("Block overrun while expanding RLE in MTF, ", i22, " exceeds ", i2);
                    return;
                } else {
                    i11 = i22;
                    i4 = i12;
                    cArr2 = cArr;
                }
            } else {
                i11++;
                if (i11 >= i2) {
                    k3.l("Block overrun in MTF, ", i11, " exceeds ", i2);
                    return;
                }
                checkBounds(i8, TarConstants.MAGIC_OFFSET, "nextSym");
                int i23 = i8 - 1;
                char c2 = cArr2[i23];
                int i24 = i4;
                checkBounds(c2, CpioConstants.C_IRUSR, "yy");
                byte b2 = bArr3[c2];
                int i25 = b2 & 255;
                iArr[i25] = iArr[i25] + 1;
                bArr[i11] = b2;
                if (i8 <= 16) {
                    while (i23 > 0) {
                        int i26 = i23 - 1;
                        cArr2[i23] = cArr2[i26];
                        i23 = i26;
                    }
                    i = i5;
                } else {
                    i = i5;
                    System.arraycopy(cArr2, i, cArr2, 1, i23);
                }
                cArr2[i] = c2;
                if (i10 == 0) {
                    int i27 = i9 + 1;
                    checkBounds(i27, 18002, "groupNo");
                    int i28 = bArr2[i27] & 255;
                    checkBounds(i28, 6, "zt");
                    int[] iArr9 = iArr4[i28];
                    int[] iArr10 = iArr3[i28];
                    int[] iArr11 = iArr5[i28];
                    i7 = iArr2[i28];
                    i9 = i27;
                    iArr6 = iArr9;
                    iArr7 = iArr10;
                    iArr8 = iArr11;
                    i10 = 49;
                } else {
                    i10--;
                }
                checkBounds(i7, 258, "zn");
                int iBsR2 = bsR(bitInputStream, i7);
                int i29 = i7;
                while (iBsR2 > iArr7[i29]) {
                    i29++;
                    checkBounds(i29, 258, "zn");
                    iBsR2 = (iBsR2 << 1) | bsR(bitInputStream, 1);
                }
                int i30 = iBsR2 - iArr6[i29];
                checkBounds(i30, 258, "zvec");
                i8 = iArr8[i30];
                i4 = i24;
                i5 = 0;
            }
        }
        this.last = i11;
    }

    private int getAndMoveToFrontDecode0() throws IOException {
        a aVar = this.data;
        int i = aVar.selector[0] & 255;
        checkBounds(i, 6, "zt");
        int[] iArr = aVar.limit[i];
        int i2 = aVar.minLens[i];
        checkBounds(i2, 258, "zn");
        int iBsR = bsR(this.bin, i2);
        while (iBsR > iArr[i2]) {
            i2++;
            checkBounds(i2, 258, "zn");
            iBsR = (iBsR << 1) | bsR(this.bin, 1);
        }
        int i3 = iBsR - aVar.base[i][i2];
        checkBounds(i3, 258, "zvec");
        return aVar.perm[i][i3];
    }

    private static void hbCreateDecodeTables(int[] iArr, int[] iArr2, int[] iArr3, char[] cArr, int i, int i2, int i3) throws IOException {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = i; i6 <= i2; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                if (cArr[i7] == i6) {
                    iArr3[i5] = i7;
                    i5++;
                }
            }
        }
        int i8 = 23;
        while (true) {
            i8--;
            if (i8 <= 0) {
                break;
            }
            iArr2[i8] = 0;
            iArr[i8] = 0;
        }
        for (int i9 = 0; i9 < i3; i9++) {
            char c = cArr[i9];
            checkBounds(c, 258, "length");
            int i10 = c + 1;
            iArr2[i10] = iArr2[i10] + 1;
        }
        int i11 = iArr2[0];
        for (int i12 = 1; i12 < 23; i12++) {
            i11 += iArr2[i12];
            iArr2[i12] = i11;
        }
        int i13 = iArr2[i];
        int i14 = i;
        while (i14 <= i2) {
            int i15 = i14 + 1;
            int i16 = iArr2[i15];
            int i17 = (i16 - i13) + i4;
            iArr[i14] = i17 - 1;
            i4 = i17 << 1;
            i14 = i15;
            i13 = i16;
        }
        for (int i18 = i + 1; i18 <= i2; i18++) {
            iArr2[i18] = ((iArr[i18 - 1] + 1) << 1) - iArr2[i18];
        }
    }

    private boolean init(boolean z) throws IOException {
        BitInputStream bitInputStream = this.bin;
        if (bitInputStream == null) {
            k3.y("No InputStream");
            return false;
        }
        if (!z) {
            bitInputStream.clearBitCache();
        }
        int nextByte = readNextByte(this.bin);
        if (nextByte == -1 && !z) {
            return false;
        }
        int nextByte2 = readNextByte(this.bin);
        int nextByte3 = readNextByte(this.bin);
        if (nextByte != 66 || nextByte2 != 90 || nextByte3 != 104) {
            throw new IOException(z ? "Stream is not in the BZip2 format" : "Garbage after a valid BZip2 stream");
        }
        int nextByte4 = readNextByte(this.bin);
        if (nextByte4 < 49 || nextByte4 > 57) {
            k3.y("BZip2 block size is invalid");
            return false;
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
                    k3.y("Bad block header");
                    return;
                }
                this.storedBlockCRC = bsGetInt(bitInputStream);
                this.blockRandomised = bsR(bitInputStream, 1) == 1;
                if (this.data == null) {
                    this.data = new a(this.blockSize100k);
                }
                getAndMoveToFrontDecode();
                this.crc.reset();
                this.currentState = 1;
                return;
            }
        } while (!complete());
    }

    private void makeMaps() {
        a aVar = this.data;
        boolean[] zArr = aVar.inUse;
        byte[] bArr = aVar.seqToUnseq;
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (zArr[i2]) {
                bArr[i] = (byte) i2;
                i++;
            }
        }
        this.nInUse = i;
    }

    public static boolean matches(byte[] bArr, int i) {
        return i >= 3 && bArr[0] == 66 && bArr[1] == 90 && bArr[2] == 104;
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
        a aVar = this.data;
        boolean[] zArr = aVar.inUse;
        byte[] bArr = aVar.recvDecodingTables_pos;
        byte[] bArr2 = aVar.selector;
        byte[] bArr3 = aVar.selectorMtf;
        int i = 0;
        for (int i2 = 0; i2 < 16; i2++) {
            if (bsGetBit(bitInputStream)) {
                i |= 1 << i2;
            }
        }
        Arrays.fill(zArr, false);
        for (int i3 = 0; i3 < 16; i3++) {
            if (((1 << i3) & i) != 0) {
                int i4 = i3 << 4;
                for (int i5 = 0; i5 < 16; i5++) {
                    if (bsGetBit(bitInputStream)) {
                        zArr[i4 + i5] = true;
                    }
                }
            }
        }
        makeMaps();
        int i6 = this.nInUse + 2;
        int iBsR = bsR(bitInputStream, 3);
        int iBsR2 = bsR(bitInputStream, 15);
        if (iBsR2 < 0) {
            k3.y("Corrupted input, nSelectors value negative");
            return;
        }
        checkBounds(i6, 259, "alphaSize");
        checkBounds(iBsR, 7, "nGroups");
        for (int i7 = 0; i7 < iBsR2; i7++) {
            int i8 = 0;
            while (bsGetBit(bitInputStream)) {
                i8++;
            }
            if (i7 < 18002) {
                bArr3[i7] = (byte) i8;
            }
        }
        int iMin = Math.min(iBsR2, 18002);
        int i9 = iBsR;
        while (true) {
            i9--;
            if (i9 < 0) {
                break;
            } else {
                bArr[i9] = (byte) i9;
            }
        }
        for (int i10 = 0; i10 < iMin; i10++) {
            int i11 = bArr3[i10] & 255;
            checkBounds(i11, 6, "selectorMtf");
            byte b = bArr[i11];
            while (i11 > 0) {
                bArr[i11] = bArr[i11 - 1];
                i11--;
            }
            bArr[0] = b;
            bArr2[i10] = b;
        }
        char[][] cArr = aVar.temp_charArray2d;
        for (int i12 = 0; i12 < iBsR; i12++) {
            int iBsR3 = bsR(bitInputStream, 5);
            char[] cArr2 = cArr[i12];
            for (int i13 = 0; i13 < i6; i13++) {
                while (bsGetBit(bitInputStream)) {
                    iBsR3 += bsGetBit(bitInputStream) ? -1 : 1;
                }
                cArr2[i13] = (char) iBsR3;
            }
        }
        createHuffmanDecodingTables(i6, iBsR);
    }

    private int setupBlock() throws IOException {
        a aVar;
        if (this.currentState == 0 || (aVar = this.data) == null) {
            return -1;
        }
        int[] iArr = aVar.cftab;
        int i = this.last + 1;
        int[] iArrInitTT = aVar.initTT(i);
        a aVar2 = this.data;
        byte[] bArr = aVar2.ll8;
        iArr[0] = 0;
        System.arraycopy(aVar2.unzftab, 0, iArr, 1, CpioConstants.C_IRUSR);
        int i2 = iArr[0];
        for (int i3 = 1; i3 <= 256; i3++) {
            i2 += iArr[i3];
            iArr[i3] = i2;
        }
        int i4 = this.last;
        for (int i5 = 0; i5 <= i4; i5++) {
            int i6 = bArr[i5] & 255;
            int i7 = iArr[i6];
            iArr[i6] = i7 + 1;
            checkBounds(i7, i, "tt index");
            iArrInitTT[i7] = i5;
        }
        int i8 = this.origPtr;
        if (i8 < 0 || i8 >= iArrInitTT.length) {
            k3.y("Stream corrupted");
            return 0;
        }
        this.su_tPos = iArrInitTT[i8];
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
        a aVar = this.data;
        byte[] bArr = aVar.ll8;
        int i = this.su_tPos;
        int i2 = bArr[i] & 255;
        this.su_ch2 = i2;
        checkBounds(i, aVar.tt.length, "su_tPos");
        this.su_tPos = this.data.tt[this.su_tPos];
        this.su_i2++;
        this.currentState = 6;
        this.crc.update(i2);
        return i2;
    }

    private int setupNoRandPartB() throws IOException {
        if (this.su_ch2 != this.su_chPrev) {
            this.su_count = 1;
            return setupNoRandPartA();
        }
        int i = this.su_count + 1;
        this.su_count = i;
        if (i < 4) {
            return setupNoRandPartA();
        }
        checkBounds(this.su_tPos, this.data.ll8.length, "su_tPos");
        a aVar = this.data;
        byte[] bArr = aVar.ll8;
        int i2 = this.su_tPos;
        this.su_z = (char) (bArr[i2] & 255);
        this.su_tPos = aVar.tt[i2];
        this.su_j2 = 0;
        return setupNoRandPartC();
    }

    private int setupNoRandPartC() {
        if (this.su_j2 >= this.su_z) {
            this.su_i2++;
            this.su_count = 0;
            return setupNoRandPartA();
        }
        int i = this.su_ch2;
        this.crc.update(i);
        this.su_j2++;
        this.currentState = 7;
        return i;
    }

    private int setupRandPartA() throws IOException {
        if (this.su_i2 > this.last) {
            endBlock();
            initBlock();
            return setupBlock();
        }
        this.su_chPrev = this.su_ch2;
        a aVar = this.data;
        byte[] bArr = aVar.ll8;
        int i = this.su_tPos;
        int i2 = bArr[i] & 255;
        checkBounds(i, aVar.tt.length, "su_tPos");
        this.su_tPos = this.data.tt[this.su_tPos];
        int i3 = this.su_rNToGo;
        if (i3 == 0) {
            this.su_rNToGo = ec.rNums(this.su_rTPos) - 1;
            int i4 = this.su_rTPos + 1;
            this.su_rTPos = i4;
            if (i4 == 512) {
                this.su_rTPos = 0;
            }
        } else {
            this.su_rNToGo = i3 - 1;
        }
        int i5 = i2 ^ (this.su_rNToGo == 1 ? 1 : 0);
        this.su_ch2 = i5;
        this.su_i2++;
        this.currentState = 3;
        this.crc.update(i5);
        return i5;
    }

    private int setupRandPartB() throws IOException {
        if (this.su_ch2 != this.su_chPrev) {
            this.currentState = 2;
            this.su_count = 1;
            return setupRandPartA();
        }
        int i = this.su_count + 1;
        this.su_count = i;
        if (i < 4) {
            this.currentState = 2;
            return setupRandPartA();
        }
        a aVar = this.data;
        byte[] bArr = aVar.ll8;
        int i2 = this.su_tPos;
        this.su_z = (char) (bArr[i2] & 255);
        checkBounds(i2, aVar.tt.length, "su_tPos");
        this.su_tPos = this.data.tt[this.su_tPos];
        int i3 = this.su_rNToGo;
        if (i3 == 0) {
            this.su_rNToGo = ec.rNums(this.su_rTPos) - 1;
            int i4 = this.su_rTPos + 1;
            this.su_rTPos = i4;
            if (i4 == 512) {
                this.su_rTPos = 0;
            }
        } else {
            this.su_rNToGo = i3 - 1;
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
    public int read(byte[] bArr, int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException(a9.b("offs(", i, ") < 0."));
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(a9.b("len(", i2, ") < 0."));
        }
        int i3 = i + i2;
        if (i3 > bArr.length) {
            throw new IndexOutOfBoundsException("offs(" + i + ") + len(" + i2 + ") > dest.length(" + bArr.length + ").");
        }
        if (this.bin == null) {
            k3.y("Stream closed");
            return 0;
        }
        if (i2 == 0) {
            return 0;
        }
        int i4 = i;
        while (i4 < i3) {
            int i5 = read0();
            if (i5 < 0) {
                break;
            }
            bArr[i4] = (byte) i5;
            count(1);
            i4++;
        }
        if (i4 == i) {
            return -1;
        }
        return i4 - i;
    }

    public BZip2CompressorInputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.bin != null) {
            int i = read0();
            count(i < 0 ? -1 : 1);
            return i;
        }
        k3.y("Stream closed");
        return 0;
    }
}
