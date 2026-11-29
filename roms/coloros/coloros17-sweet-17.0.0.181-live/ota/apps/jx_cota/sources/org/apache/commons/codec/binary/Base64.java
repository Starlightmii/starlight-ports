package org.apache.commons.codec.binary;

import a0.c;
import java.math.BigInteger;
import okio.Utf8;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public class Base64 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 6;
    private static final int BYTES_PER_ENCODED_BLOCK = 4;
    private static final int BYTES_PER_UNENCODED_BLOCK = 3;
    private static final int MASK_6BITS = 63;
    private int bitWorkArea;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;
    static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] STANDARD_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_MULTIVOLUME, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, TarConstants.LF_PAX_EXTENDED_HEADER_LC, 121, 122, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 43, 47};
    private static final byte[] URL_SAFE_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_MULTIVOLUME, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, TarConstants.LF_PAX_EXTENDED_HEADER_LC, 121, 122, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 45, 95};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ConstantPoolEntry.CP_InterfaceMethodref, ConstantPoolEntry.CP_NameAndType, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR};

    public Base64() {
        this(0);
    }

    public static byte[] decodeBase64(String str) {
        return new Base64().decode(str);
    }

    public static BigInteger decodeInteger(byte[] bArr) {
        return new BigInteger(1, decodeBase64(bArr));
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public static byte[] encodeBase64Chunked(byte[] bArr) {
        return encodeBase64(bArr, true);
    }

    public static String encodeBase64String(byte[] bArr) {
        return StringUtils.newStringUtf8(encodeBase64(bArr, false));
    }

    public static byte[] encodeBase64URLSafe(byte[] bArr) {
        return encodeBase64(bArr, false, true);
    }

    public static String encodeBase64URLSafeString(byte[] bArr) {
        return StringUtils.newStringUtf8(encodeBase64(bArr, false, true));
    }

    public static byte[] encodeInteger(BigInteger bigInteger) {
        if (bigInteger != null) {
            return encodeBase64(toIntegerBytes(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    public static boolean isArrayByteBase64(byte[] bArr) {
        return isBase64(bArr);
    }

    public static boolean isBase64(byte b10) {
        if (b10 == 61) {
            return true;
        }
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = DECODE_TABLE;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public static byte[] toIntegerBytes(BigInteger bigInteger) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i7 = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == iBitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i7 = 0;
        }
        int i10 = iBitLength / 8;
        int i11 = i10 - length;
        byte[] bArr = new byte[i10];
        System.arraycopy(byteArray, i7, bArr, i11, length);
        return bArr;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i7, int i10) {
        byte b10;
        if (this.eof) {
            return;
        }
        if (i10 < 0) {
            this.eof = true;
        }
        int i11 = 0;
        while (i11 < i10) {
            ensureBufferSize(this.decodeSize);
            int i12 = i7 + 1;
            byte b11 = bArr[i7];
            if (b11 == 61) {
                this.eof = true;
                break;
            }
            if (b11 >= 0) {
                byte[] bArr2 = DECODE_TABLE;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i13 = (this.modulus + 1) % 4;
                    this.modulus = i13;
                    int i14 = (this.bitWorkArea << 6) + b10;
                    this.bitWorkArea = i14;
                    if (i13 == 0) {
                        byte[] bArr3 = this.buffer;
                        int i15 = this.pos;
                        int i16 = i15 + 1;
                        this.pos = i16;
                        bArr3[i15] = (byte) ((i14 >> 16) & 255);
                        int i17 = i15 + 2;
                        this.pos = i17;
                        bArr3[i16] = (byte) ((i14 >> 8) & 255);
                        this.pos = i15 + 3;
                        bArr3[i17] = (byte) (i14 & 255);
                    }
                }
            }
            i11++;
            i7 = i12;
        }
        if (!this.eof || this.modulus == 0) {
            return;
        }
        ensureBufferSize(this.decodeSize);
        int i18 = this.modulus;
        if (i18 == 2) {
            int i19 = this.bitWorkArea >> 4;
            this.bitWorkArea = i19;
            byte[] bArr4 = this.buffer;
            int i20 = this.pos;
            this.pos = i20 + 1;
            bArr4[i20] = (byte) (i19 & 255);
            return;
        }
        if (i18 != 3) {
            return;
        }
        int i21 = this.bitWorkArea;
        int i22 = i21 >> 2;
        this.bitWorkArea = i22;
        byte[] bArr5 = this.buffer;
        int i23 = this.pos;
        int i24 = i23 + 1;
        this.pos = i24;
        bArr5[i23] = (byte) ((i21 >> 10) & 255);
        this.pos = i23 + 2;
        bArr5[i24] = (byte) (i22 & 255);
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i7, int i10) {
        if (this.eof) {
            return;
        }
        if (i10 >= 0) {
            int i11 = 0;
            while (i11 < i10) {
                ensureBufferSize(this.encodeSize);
                int i12 = (this.modulus + 1) % 3;
                this.modulus = i12;
                int i13 = i7 + 1;
                int i14 = bArr[i7];
                if (i14 < 0) {
                    i14 += CpioConstants.C_IRUSR;
                }
                int i15 = (this.bitWorkArea << 8) + i14;
                this.bitWorkArea = i15;
                if (i12 == 0) {
                    byte[] bArr2 = this.buffer;
                    int i16 = this.pos;
                    int i17 = i16 + 1;
                    this.pos = i17;
                    byte[] bArr3 = this.encodeTable;
                    bArr2[i16] = bArr3[(i15 >> 18) & 63];
                    int i18 = i16 + 2;
                    this.pos = i18;
                    bArr2[i17] = bArr3[(i15 >> 12) & 63];
                    int i19 = i16 + 3;
                    this.pos = i19;
                    bArr2[i18] = bArr3[(i15 >> 6) & 63];
                    int i20 = i16 + 4;
                    this.pos = i20;
                    bArr2[i19] = bArr3[i15 & 63];
                    int i21 = this.currentLinePos + 4;
                    this.currentLinePos = i21;
                    int i22 = this.lineLength;
                    if (i22 > 0 && i22 <= i21) {
                        byte[] bArr4 = this.lineSeparator;
                        System.arraycopy(bArr4, 0, bArr2, i20, bArr4.length);
                        this.pos += this.lineSeparator.length;
                        this.currentLinePos = 0;
                    }
                }
                i11++;
                i7 = i13;
            }
            return;
        }
        this.eof = true;
        if (this.modulus == 0 && this.lineLength == 0) {
            return;
        }
        ensureBufferSize(this.encodeSize);
        int i23 = this.pos;
        int i24 = this.modulus;
        if (i24 == 1) {
            byte[] bArr5 = this.buffer;
            int i25 = i23 + 1;
            this.pos = i25;
            byte[] bArr6 = this.encodeTable;
            int i26 = this.bitWorkArea;
            bArr5[i23] = bArr6[(i26 >> 2) & 63];
            int i27 = i23 + 2;
            this.pos = i27;
            bArr5[i25] = bArr6[(i26 << 4) & 63];
            if (bArr6 == STANDARD_ENCODE_TABLE) {
                int i28 = i23 + 3;
                this.pos = i28;
                bArr5[i27] = 61;
                this.pos = i23 + 4;
                bArr5[i28] = 61;
            }
        } else if (i24 == 2) {
            byte[] bArr7 = this.buffer;
            int i29 = i23 + 1;
            this.pos = i29;
            byte[] bArr8 = this.encodeTable;
            int i30 = this.bitWorkArea;
            bArr7[i23] = bArr8[(i30 >> 10) & 63];
            int i31 = i23 + 2;
            this.pos = i31;
            bArr7[i29] = bArr8[(i30 >> 4) & 63];
            int i32 = i23 + 3;
            this.pos = i32;
            bArr7[i31] = bArr8[(i30 << 2) & 63];
            if (bArr8 == STANDARD_ENCODE_TABLE) {
                this.pos = i23 + 4;
                bArr7[i32] = 61;
            }
        }
        int i33 = this.currentLinePos;
        int i34 = this.pos;
        int i35 = (i34 - i23) + i33;
        this.currentLinePos = i35;
        if (this.lineLength <= 0 || i35 <= 0) {
            return;
        }
        byte[] bArr9 = this.lineSeparator;
        System.arraycopy(bArr9, 0, this.buffer, i34, bArr9.length);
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

    public boolean isUrlSafe() {
        return this.encodeTable == URL_SAFE_ENCODE_TABLE;
    }

    public Base64(boolean z10) {
        this(76, CHUNK_SEPARATOR, z10);
    }

    public static byte[] decodeBase64(byte[] bArr) {
        return new Base64().decode(bArr);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10) {
        return encodeBase64(bArr, z10, false);
    }

    public static boolean isBase64(String str) {
        return isBase64(StringUtils.getBytesUtf8(str));
    }

    public Base64(int i7) {
        this(i7, CHUNK_SEPARATOR);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11) {
        return encodeBase64(bArr, z10, z11, Integer.MAX_VALUE);
    }

    public static boolean isBase64(byte[] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (!isBase64(bArr[i7]) && !BaseNCodec.isWhiteSpace(bArr[i7])) {
                return false;
            }
        }
        return true;
    }

    public Base64(int i7, byte[] bArr) {
        this(i7, bArr, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11, int i7) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Base64 base64 = z10 ? new Base64(z11) : new Base64(0, CHUNK_SEPARATOR, z11);
        long encodedLength = base64.getEncodedLength(bArr);
        if (encodedLength <= i7) {
            return base64.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + encodedLength + ") than the specified maximum size of " + i7);
    }

    public Base64(int i7, byte[] bArr, boolean z10) {
        super(3, 4, i7, bArr == null ? 0 : bArr.length);
        this.decodeTable = DECODE_TABLE;
        if (bArr != null) {
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException(c.o("lineSeparator must not contain base64 characters: [", StringUtils.newStringUtf8(bArr), "]"));
            }
            if (i7 > 0) {
                this.encodeSize = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.encodeSize = 4;
                this.lineSeparator = null;
            }
        } else {
            this.encodeSize = 4;
            this.lineSeparator = null;
        }
        this.decodeSize = this.encodeSize - 1;
        this.encodeTable = z10 ? URL_SAFE_ENCODE_TABLE : STANDARD_ENCODE_TABLE;
    }
}
