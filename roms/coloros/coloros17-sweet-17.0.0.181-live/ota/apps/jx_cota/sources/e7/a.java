package e7;

import a0.c;
import okio.Utf8;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.StringUtils;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public final class a implements BinaryDecoder, BinaryEncoder {
    public static final byte[] j = {13, 10};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f5595k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_MULTIVOLUME, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, TarConstants.LF_PAX_EXTENDED_HEADER_LC, 121, 122, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 43, 47};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f5596l = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ConstantPoolEntry.CP_InterfaceMethodref, ConstantPoolEntry.CP_NameAndType, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f5598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5599c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5604i;

    public a() {
        byte[] bArr = j;
        this.f5597a = 0;
        for (int i7 = 0; i7 < 2; i7++) {
            byte b10 = bArr[i7];
            if (61 != b10) {
                if (b10 >= 0) {
                    byte[] bArr2 = f5596l;
                    if (b10 >= 123 || bArr2[b10] == -1) {
                    }
                }
            }
            throw new IllegalArgumentException(c.o("lineSeparator must not contain base64 characters: [", StringUtils.newStringUtf8(bArr), "]"));
        }
        this.f5603h = 3;
    }

    public final void a(int i7) {
        byte[] bArr = this.f5598b;
        if (bArr == null || bArr.length < this.f5599c + i7) {
            if (bArr == null) {
                this.f5598b = new byte[8192];
                this.f5599c = 0;
                this.d = 0;
            } else {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f5598b = bArr2;
            }
        }
    }

    public final void b(byte[] bArr, int i7, int i10) {
        if (this.f5600e) {
            return;
        }
        byte[] bArr2 = f5595k;
        int i11 = this.f5597a;
        if (i10 >= 0) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10) {
                a(4);
                int i14 = (this.f5602g + 1) % 3;
                this.f5602g = i14;
                int i15 = i13 + 1;
                int i16 = bArr[i13];
                if (i16 < 0) {
                    i16 += CpioConstants.C_IRUSR;
                }
                int i17 = (this.f5604i << 8) + i16;
                this.f5604i = i17;
                if (i14 == 0) {
                    byte[] bArr3 = this.f5598b;
                    int i18 = this.f5599c;
                    int i19 = i18 + 1;
                    this.f5599c = i19;
                    bArr3[i18] = bArr2[(i17 >> 18) & 63];
                    int i20 = i18 + 2;
                    this.f5599c = i20;
                    bArr3[i19] = bArr2[(i17 >> 12) & 63];
                    int i21 = i18 + 3;
                    this.f5599c = i21;
                    bArr3[i20] = bArr2[(i17 >> 6) & 63];
                    this.f5599c = i18 + 4;
                    bArr3[i21] = bArr2[i17 & 63];
                    int i22 = this.f5601f + 4;
                    this.f5601f = i22;
                    if (i11 > 0 && i11 <= i22) {
                        throw null;
                    }
                }
                i12++;
                i13 = i15;
            }
            return;
        }
        this.f5600e = true;
        if (this.f5602g == 0 && i11 == 0) {
            return;
        }
        a(4);
        int i23 = this.f5599c;
        int i24 = this.f5602g;
        if (i24 == 1) {
            byte[] bArr4 = this.f5598b;
            int i25 = i23 + 1;
            this.f5599c = i25;
            int i26 = this.f5604i;
            bArr4[i23] = bArr2[(i26 >> 2) & 63];
            int i27 = i23 + 2;
            this.f5599c = i27;
            bArr4[i25] = bArr2[(i26 << 4) & 63];
            int i28 = i23 + 3;
            this.f5599c = i28;
            bArr4[i27] = 61;
            this.f5599c = i23 + 4;
            bArr4[i28] = 61;
        } else if (i24 == 2) {
            byte[] bArr5 = this.f5598b;
            int i29 = i23 + 1;
            this.f5599c = i29;
            int i30 = this.f5604i;
            bArr5[i23] = bArr2[(i30 >> 10) & 63];
            int i31 = i23 + 2;
            this.f5599c = i31;
            bArr5[i29] = bArr2[(i30 >> 4) & 63];
            int i32 = i23 + 3;
            this.f5599c = i32;
            bArr5[i31] = bArr2[(i30 << 2) & 63];
            this.f5599c = i23 + 4;
            bArr5[i32] = 61;
        }
        int i33 = (this.f5599c - i23) + this.f5601f;
        this.f5601f = i33;
        if (i11 > 0 && i33 > 0) {
            throw null;
        }
    }

    public final void c(byte[] bArr, int i7, int i10) {
        int i11;
        byte b10;
        if (this.f5600e) {
            return;
        }
        if (i10 < 0) {
            this.f5600e = true;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i11 = this.f5603h;
            if (i12 >= i10) {
                break;
            }
            a(i11);
            int i14 = i13 + 1;
            byte b11 = bArr[i13];
            if (b11 == 61) {
                this.f5600e = true;
                break;
            }
            if (b11 >= 0 && b11 < 123 && (b10 = f5596l[b11]) >= 0) {
                int i15 = (this.f5602g + 1) % 4;
                this.f5602g = i15;
                int i16 = (this.f5604i << 6) + b10;
                this.f5604i = i16;
                if (i15 == 0) {
                    byte[] bArr2 = this.f5598b;
                    int i17 = this.f5599c;
                    int i18 = i17 + 1;
                    this.f5599c = i18;
                    bArr2[i17] = (byte) ((i16 >> 16) & 255);
                    int i19 = i17 + 2;
                    this.f5599c = i19;
                    bArr2[i18] = (byte) ((i16 >> 8) & 255);
                    this.f5599c = i17 + 3;
                    bArr2[i19] = (byte) (i16 & 255);
                }
            }
            i12++;
            i13 = i14;
        }
        if (!this.f5600e || this.f5602g == 0) {
            return;
        }
        a(i11);
        int i20 = this.f5602g;
        if (i20 == 2) {
            int i21 = this.f5604i >> 4;
            this.f5604i = i21;
            byte[] bArr3 = this.f5598b;
            int i22 = this.f5599c;
            this.f5599c = i22 + 1;
            bArr3[i22] = (byte) (i21 & 255);
            return;
        }
        if (i20 != 3) {
            return;
        }
        int i23 = this.f5604i;
        int i24 = i23 >> 2;
        this.f5604i = i24;
        byte[] bArr4 = this.f5598b;
        int i25 = this.f5599c;
        int i26 = i25 + 1;
        this.f5599c = i26;
        bArr4[i25] = (byte) ((i23 >> 10) & 255);
        this.f5599c = i25 + 2;
        bArr4[i26] = (byte) (i24 & 255);
    }

    public final int d(byte[] bArr, int i7, int i10) {
        if (this.f5598b == null) {
            return this.f5600e ? -1 : 0;
        }
        int iMin = Math.min(this.f5599c - this.d, i10);
        System.arraycopy(this.f5598b, this.d, bArr, 0, iMin);
        int i11 = this.d + iMin;
        this.d = i11;
        if (i11 >= this.f5599c) {
            this.f5598b = null;
        }
        return iMin;
    }

    @Override // org.apache.commons.codec.Decoder
    public final Object decode(Object obj) throws DecoderException {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof String) {
            return decode(StringUtils.getBytesUtf8((String) obj));
        }
        throw new DecoderException("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object encode(Object obj) throws EncoderException {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
    }

    @Override // org.apache.commons.codec.BinaryEncoder
    public final byte[] encode(byte[] bArr) {
        this.f5598b = null;
        this.f5599c = 0;
        this.d = 0;
        this.f5601f = 0;
        this.f5602g = 0;
        this.f5600e = false;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        b(bArr, 0, bArr.length);
        b(bArr, 0, -1);
        int i7 = this.f5599c - this.d;
        byte[] bArr2 = new byte[i7];
        d(bArr2, 0, i7);
        return bArr2;
    }

    @Override // org.apache.commons.codec.BinaryDecoder
    public final byte[] decode(byte[] bArr) {
        this.f5598b = null;
        this.f5599c = 0;
        this.d = 0;
        this.f5601f = 0;
        this.f5602g = 0;
        this.f5600e = false;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        c(bArr, 0, bArr.length);
        c(bArr, 0, -1);
        int i7 = this.f5599c;
        byte[] bArr2 = new byte[i7];
        d(bArr2, 0, i7);
        return bArr2;
    }
}
