package org.apache.commons.codec.binary;

import a0.c;
import okio.Utf8;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ConstantPoolEntry.CP_InterfaceMethodref, ConstantPoolEntry.CP_NameAndType, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
    private static final byte[] ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_MULTIVOLUME, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, ConstantPoolEntry.CP_InterfaceMethodref, ConstantPoolEntry.CP_NameAndType, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32};
    private static final byte[] HEX_ENCODE_TABLE = {TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_MULTIVOLUME, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86};
    private static final int MASK_5BITS = 31;
    private long bitWorkArea;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i7, int i10) {
        byte b10;
        if (this.eof) {
            return;
        }
        ?? r5 = 1;
        if (i10 < 0) {
            this.eof = true;
        }
        int i11 = 0;
        int i12 = i7;
        while (i11 < i10) {
            int i13 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 == 61) {
                this.eof = r5;
                break;
            }
            ensureBufferSize(this.decodeSize);
            if (b11 >= 0) {
                byte[] bArr2 = this.decodeTable;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i14 = (this.modulus + r5) % 8;
                    this.modulus = i14;
                    long j = (this.bitWorkArea << 5) + ((long) b10);
                    this.bitWorkArea = j;
                    if (i14 == 0) {
                        byte[] bArr3 = this.buffer;
                        int i15 = this.pos;
                        int i16 = i15 + 1;
                        this.pos = i16;
                        bArr3[i15] = (byte) ((j >> 32) & 255);
                        int i17 = i15 + 2;
                        this.pos = i17;
                        bArr3[i16] = (byte) ((j >> 24) & 255);
                        int i18 = i15 + 3;
                        this.pos = i18;
                        bArr3[i17] = (byte) ((j >> 16) & 255);
                        int i19 = i15 + 4;
                        this.pos = i19;
                        bArr3[i18] = (byte) ((j >> 8) & 255);
                        this.pos = i15 + 5;
                        bArr3[i19] = (byte) (j & 255);
                    }
                }
            }
            i11++;
            i12 = i13;
            r5 = r5;
        }
        ?? r17 = r5;
        if (!this.eof || this.modulus < 2) {
            return;
        }
        ensureBufferSize(this.decodeSize);
        switch (this.modulus) {
            case 2:
                byte[] bArr4 = this.buffer;
                int i20 = this.pos;
                this.pos = i20 + 1;
                bArr4[i20] = (byte) ((this.bitWorkArea >> 2) & 255);
                break;
            case 3:
                byte[] bArr5 = this.buffer;
                int i21 = this.pos;
                this.pos = i21 + 1;
                bArr5[i21] = (byte) ((this.bitWorkArea >> 7) & 255);
                break;
            case 4:
                long j3 = this.bitWorkArea;
                long j4 = j3 >> 4;
                this.bitWorkArea = j4;
                byte[] bArr6 = this.buffer;
                int i22 = this.pos;
                int i23 = i22 + 1;
                this.pos = i23;
                bArr6[i22] = (byte) ((j3 >> 12) & 255);
                this.pos = i22 + 2;
                bArr6[i23] = (byte) (j4 & 255);
                break;
            case 5:
                long j6 = this.bitWorkArea;
                long j7 = j6 >> (r17 == true ? 1L : 0L);
                this.bitWorkArea = j7;
                byte[] bArr7 = this.buffer;
                int i24 = this.pos;
                int i25 = i24 + 1;
                this.pos = i25;
                bArr7[i24] = (byte) ((j6 >> 17) & 255);
                int i26 = i24 + 2;
                this.pos = i26;
                bArr7[i25] = (byte) ((j6 >> 9) & 255);
                this.pos = i24 + 3;
                bArr7[i26] = (byte) (j7 & 255);
                break;
            case 6:
                long j10 = this.bitWorkArea;
                long j11 = j10 >> 6;
                this.bitWorkArea = j11;
                byte[] bArr8 = this.buffer;
                int i27 = this.pos;
                int i28 = i27 + 1;
                this.pos = i28;
                bArr8[i27] = (byte) ((j10 >> 22) & 255);
                int i29 = i27 + 2;
                this.pos = i29;
                bArr8[i28] = (byte) ((j10 >> 14) & 255);
                this.pos = i27 + 3;
                bArr8[i29] = (byte) (j11 & 255);
                break;
            case 7:
                long j12 = this.bitWorkArea;
                long j13 = j12 >> 3;
                this.bitWorkArea = j13;
                byte[] bArr9 = this.buffer;
                int i30 = this.pos;
                int i31 = i30 + 1;
                this.pos = i31;
                bArr9[i30] = (byte) ((j12 >> 27) & 255);
                int i32 = i30 + 2;
                this.pos = i32;
                bArr9[i31] = (byte) ((j12 >> 19) & 255);
                int i33 = i30 + 3;
                this.pos = i33;
                bArr9[i32] = (byte) ((j12 >> 11) & 255);
                this.pos = i30 + 4;
                bArr9[i33] = (byte) (j13 & 255);
                break;
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i7, int i10) {
        int i11;
        if (this.eof) {
            return;
        }
        if (i10 >= 0) {
            int i12 = i7;
            int i13 = 0;
            while (i13 < i10) {
                ensureBufferSize(this.encodeSize);
                int i14 = (this.modulus + 1) % 5;
                this.modulus = i14;
                int i15 = i12 + 1;
                int i16 = bArr[i12];
                if (i16 < 0) {
                    i16 += CpioConstants.C_IRUSR;
                }
                long j = (this.bitWorkArea << 8) + ((long) i16);
                this.bitWorkArea = j;
                if (i14 == 0) {
                    byte[] bArr2 = this.buffer;
                    int i17 = this.pos;
                    int i18 = i17 + 1;
                    this.pos = i18;
                    byte[] bArr3 = this.encodeTable;
                    bArr2[i17] = bArr3[((int) (j >> 35)) & 31];
                    int i19 = i17 + 2;
                    this.pos = i19;
                    i11 = i15;
                    bArr2[i18] = bArr3[((int) (j >> 30)) & 31];
                    int i20 = i17 + 3;
                    this.pos = i20;
                    bArr2[i19] = bArr3[((int) (j >> 25)) & 31];
                    int i21 = i17 + 4;
                    this.pos = i21;
                    bArr2[i20] = bArr3[((int) (j >> 20)) & 31];
                    int i22 = i17 + 5;
                    this.pos = i22;
                    bArr2[i21] = bArr3[((int) (j >> 15)) & 31];
                    int i23 = i17 + 6;
                    this.pos = i23;
                    bArr2[i22] = bArr3[((int) (j >> 10)) & 31];
                    int i24 = i17 + 7;
                    this.pos = i24;
                    bArr2[i23] = bArr3[((int) (j >> 5)) & 31];
                    int i25 = i17 + 8;
                    this.pos = i25;
                    bArr2[i24] = bArr3[((int) j) & 31];
                    int i26 = this.currentLinePos + 8;
                    this.currentLinePos = i26;
                    int i27 = this.lineLength;
                    if (i27 > 0 && i27 <= i26) {
                        byte[] bArr4 = this.lineSeparator;
                        System.arraycopy(bArr4, 0, bArr2, i25, bArr4.length);
                        this.pos += this.lineSeparator.length;
                        this.currentLinePos = 0;
                    }
                } else {
                    i11 = i15;
                }
                i13++;
                i12 = i11;
            }
            return;
        }
        this.eof = true;
        if (this.modulus == 0 && this.lineLength == 0) {
            return;
        }
        ensureBufferSize(this.encodeSize);
        int i28 = this.pos;
        int i29 = this.modulus;
        if (i29 == 1) {
            byte[] bArr5 = this.buffer;
            int i30 = i28 + 1;
            this.pos = i30;
            byte[] bArr6 = this.encodeTable;
            long j3 = this.bitWorkArea;
            bArr5[i28] = bArr6[((int) (j3 >> 3)) & 31];
            int i31 = i28 + 2;
            this.pos = i31;
            bArr5[i30] = bArr6[((int) (j3 << 2)) & 31];
            int i32 = i28 + 3;
            this.pos = i32;
            bArr5[i31] = 61;
            int i33 = i28 + 4;
            this.pos = i33;
            bArr5[i32] = 61;
            int i34 = i28 + 5;
            this.pos = i34;
            bArr5[i33] = 61;
            int i35 = i28 + 6;
            this.pos = i35;
            bArr5[i34] = 61;
            int i36 = i28 + 7;
            this.pos = i36;
            bArr5[i35] = 61;
            this.pos = i28 + 8;
            bArr5[i36] = 61;
        } else if (i29 == 2) {
            byte[] bArr7 = this.buffer;
            int i37 = i28 + 1;
            this.pos = i37;
            byte[] bArr8 = this.encodeTable;
            long j4 = this.bitWorkArea;
            bArr7[i28] = bArr8[((int) (j4 >> 11)) & 31];
            int i38 = i28 + 2;
            this.pos = i38;
            bArr7[i37] = bArr8[((int) (j4 >> 6)) & 31];
            int i39 = i28 + 3;
            this.pos = i39;
            bArr7[i38] = bArr8[((int) (j4 >> 1)) & 31];
            int i40 = i28 + 4;
            this.pos = i40;
            bArr7[i39] = bArr8[((int) (j4 << 4)) & 31];
            int i41 = i28 + 5;
            this.pos = i41;
            bArr7[i40] = 61;
            int i42 = i28 + 6;
            this.pos = i42;
            bArr7[i41] = 61;
            int i43 = i28 + 7;
            this.pos = i43;
            bArr7[i42] = 61;
            this.pos = i28 + 8;
            bArr7[i43] = 61;
        } else if (i29 == 3) {
            byte[] bArr9 = this.buffer;
            int i44 = i28 + 1;
            this.pos = i44;
            byte[] bArr10 = this.encodeTable;
            long j6 = this.bitWorkArea;
            bArr9[i28] = bArr10[((int) (j6 >> 19)) & 31];
            int i45 = i28 + 2;
            this.pos = i45;
            bArr9[i44] = bArr10[((int) (j6 >> 14)) & 31];
            int i46 = i28 + 3;
            this.pos = i46;
            bArr9[i45] = bArr10[((int) (j6 >> 9)) & 31];
            int i47 = i28 + 4;
            this.pos = i47;
            bArr9[i46] = bArr10[((int) (j6 >> 4)) & 31];
            int i48 = i28 + 5;
            this.pos = i48;
            bArr9[i47] = bArr10[((int) (j6 << 1)) & 31];
            int i49 = i28 + 6;
            this.pos = i49;
            bArr9[i48] = 61;
            int i50 = i28 + 7;
            this.pos = i50;
            bArr9[i49] = 61;
            this.pos = i28 + 8;
            bArr9[i50] = 61;
        } else if (i29 == 4) {
            byte[] bArr11 = this.buffer;
            int i51 = i28 + 1;
            this.pos = i51;
            byte[] bArr12 = this.encodeTable;
            long j7 = this.bitWorkArea;
            bArr11[i28] = bArr12[((int) (j7 >> 27)) & 31];
            int i52 = i28 + 2;
            this.pos = i52;
            bArr11[i51] = bArr12[((int) (j7 >> 22)) & 31];
            int i53 = i28 + 3;
            this.pos = i53;
            bArr11[i52] = bArr12[((int) (j7 >> 17)) & 31];
            int i54 = i28 + 4;
            this.pos = i54;
            bArr11[i53] = bArr12[((int) (j7 >> 12)) & 31];
            int i55 = i28 + 5;
            this.pos = i55;
            bArr11[i54] = bArr12[((int) (j7 >> 7)) & 31];
            int i56 = i28 + 6;
            this.pos = i56;
            bArr11[i55] = bArr12[((int) (j7 >> 2)) & 31];
            int i57 = i28 + 7;
            this.pos = i57;
            bArr11[i56] = bArr12[((int) (j7 << 3)) & 31];
            this.pos = i28 + 8;
            bArr11[i57] = 61;
        }
        int i58 = this.currentLinePos;
        int i59 = this.pos;
        int i60 = (i59 - i28) + i58;
        this.currentLinePos = i60;
        if (this.lineLength <= 0 || i60 <= 0) {
            return;
        }
        byte[] bArr13 = this.lineSeparator;
        System.arraycopy(bArr13, 0, this.buffer, i59, bArr13.length);
        this.pos += this.lineSeparator.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b10) {
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = this.decodeTable;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public Base32(boolean z10) {
        this(0, null, z10);
    }

    public Base32(int i7) {
        this(i7, CHUNK_SEPARATOR);
    }

    public Base32(int i7, byte[] bArr) {
        this(i7, bArr, false);
    }

    public Base32(int i7, byte[] bArr, boolean z10) {
        super(5, 8, i7, bArr == null ? 0 : bArr.length);
        if (z10) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (i7 <= 0) {
            this.encodeSize = 8;
            this.lineSeparator = null;
        } else if (bArr != null) {
            if (!containsAlphabetOrPad(bArr)) {
                this.encodeSize = bArr.length + 8;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                throw new IllegalArgumentException(c.o("lineSeparator must not contain Base32 characters: [", StringUtils.newStringUtf8(bArr), "]"));
            }
        } else {
            throw new IllegalArgumentException(c.l("lineLength ", i7, " > 0, but lineSeparator is null"));
        }
        this.decodeSize = this.encodeSize - 1;
    }
}
