package com.heytap.mcssdk.a;

import a0.c;
import java.math.BigInteger;
import okio.Utf8;
import org.apache.commons.codec.binary.StringUtils;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f4957m = 6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f4958n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f4959o = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f4963s = 63;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final byte[] f4964t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f4965u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f4966v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f4967w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f4968x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f4969y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f4956a = {13, 10};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f4960p = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_MULTIVOLUME, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, TarConstants.LF_PAX_EXTENDED_HEADER_LC, 121, 122, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 43, 47};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte[] f4961q = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_MULTIVOLUME, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, TarConstants.LF_PAX_EXTENDED_HEADER_LC, 121, 122, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 45, 95};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f4962r = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ConstantPoolEntry.CP_InterfaceMethodref, ConstantPoolEntry.CP_NameAndType, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR};

    public a() {
        this(0);
    }

    public static byte[] c(byte[] bArr) {
        return a(bArr, false);
    }

    public static String d(byte[] bArr) {
        return StringUtils.newStringUtf8(a(bArr, false));
    }

    public static byte[] e(byte[] bArr) {
        return a(bArr, false, true);
    }

    public static String f(byte[] bArr) {
        return StringUtils.newStringUtf8(a(bArr, false, true));
    }

    public static byte[] g(byte[] bArr) {
        return a(bArr, true);
    }

    public static byte[] h(byte[] bArr) {
        return new a().decode(bArr);
    }

    public static BigInteger i(byte[] bArr) {
        return new BigInteger(1, h(bArr));
    }

    @Override // com.heytap.mcssdk.a.b
    public void a(byte[] bArr, int i7, int i10) {
        if (this.j) {
            return;
        }
        if (i10 >= 0) {
            int i11 = 0;
            while (i11 < i10) {
                a(this.f4968x);
                int i12 = (this.f4980l + 1) % 3;
                this.f4980l = i12;
                int i13 = i7 + 1;
                int i14 = bArr[i7];
                if (i14 < 0) {
                    i14 += CpioConstants.C_IRUSR;
                }
                int i15 = (this.f4969y << 8) + i14;
                this.f4969y = i15;
                if (i12 == 0) {
                    byte[] bArr2 = this.f4977h;
                    int i16 = this.f4978i;
                    int i17 = i16 + 1;
                    this.f4978i = i17;
                    byte[] bArr3 = this.f4964t;
                    bArr2[i16] = bArr3[(i15 >> 18) & 63];
                    int i18 = i16 + 2;
                    this.f4978i = i18;
                    bArr2[i17] = bArr3[(i15 >> 12) & 63];
                    int i19 = i16 + 3;
                    this.f4978i = i19;
                    bArr2[i18] = bArr3[(i15 >> 6) & 63];
                    int i20 = i16 + 4;
                    this.f4978i = i20;
                    bArr2[i19] = bArr3[i15 & 63];
                    int i21 = this.f4979k + 4;
                    this.f4979k = i21;
                    int i22 = this.f4976g;
                    if (i22 > 0 && i22 <= i21) {
                        byte[] bArr4 = this.f4966v;
                        System.arraycopy(bArr4, 0, bArr2, i20, bArr4.length);
                        this.f4978i += this.f4966v.length;
                        this.f4979k = 0;
                    }
                }
                i11++;
                i7 = i13;
            }
            return;
        }
        this.j = true;
        if (this.f4980l == 0 && this.f4976g == 0) {
            return;
        }
        a(this.f4968x);
        int i23 = this.f4978i;
        int i24 = this.f4980l;
        if (i24 == 1) {
            byte[] bArr5 = this.f4977h;
            int i25 = i23 + 1;
            this.f4978i = i25;
            byte[] bArr6 = this.f4964t;
            int i26 = this.f4969y;
            bArr5[i23] = bArr6[(i26 >> 2) & 63];
            int i27 = i23 + 2;
            this.f4978i = i27;
            bArr5[i25] = bArr6[(i26 << 4) & 63];
            if (bArr6 == f4960p) {
                int i28 = i23 + 3;
                this.f4978i = i28;
                bArr5[i27] = 61;
                this.f4978i = i23 + 4;
                bArr5[i28] = 61;
            }
        } else if (i24 == 2) {
            byte[] bArr7 = this.f4977h;
            int i29 = i23 + 1;
            this.f4978i = i29;
            byte[] bArr8 = this.f4964t;
            int i30 = this.f4969y;
            bArr7[i23] = bArr8[(i30 >> 10) & 63];
            int i31 = i23 + 2;
            this.f4978i = i31;
            bArr7[i29] = bArr8[(i30 >> 4) & 63];
            int i32 = i23 + 3;
            this.f4978i = i32;
            bArr7[i31] = bArr8[(i30 << 2) & 63];
            if (bArr8 == f4960p) {
                this.f4978i = i23 + 4;
                bArr7[i32] = 61;
            }
        }
        int i33 = this.f4979k;
        int i34 = this.f4978i;
        int i35 = (i34 - i23) + i33;
        this.f4979k = i35;
        if (this.f4976g <= 0 || i35 <= 0) {
            return;
        }
        byte[] bArr9 = this.f4966v;
        System.arraycopy(bArr9, 0, this.f4977h, i34, bArr9.length);
        this.f4978i += this.f4966v.length;
    }

    @Override // com.heytap.mcssdk.a.b
    public void b(byte[] bArr, int i7, int i10) {
        byte b10;
        if (this.j) {
            return;
        }
        if (i10 < 0) {
            this.j = true;
        }
        int i11 = 0;
        while (i11 < i10) {
            a(this.f4967w);
            int i12 = i7 + 1;
            byte b11 = bArr[i7];
            if (b11 == 61) {
                this.j = true;
                break;
            }
            if (b11 >= 0) {
                byte[] bArr2 = f4962r;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i13 = (this.f4980l + 1) % 4;
                    this.f4980l = i13;
                    int i14 = (this.f4969y << 6) + b10;
                    this.f4969y = i14;
                    if (i13 == 0) {
                        byte[] bArr3 = this.f4977h;
                        int i15 = this.f4978i;
                        int i16 = i15 + 1;
                        this.f4978i = i16;
                        bArr3[i15] = (byte) ((i14 >> 16) & 255);
                        int i17 = i15 + 2;
                        this.f4978i = i17;
                        bArr3[i16] = (byte) ((i14 >> 8) & 255);
                        this.f4978i = i15 + 3;
                        bArr3[i17] = (byte) (i14 & 255);
                    }
                }
            }
            i11++;
            i7 = i12;
        }
        if (!this.j || this.f4980l == 0) {
            return;
        }
        a(this.f4967w);
        int i18 = this.f4980l;
        if (i18 == 2) {
            int i19 = this.f4969y >> 4;
            this.f4969y = i19;
            byte[] bArr4 = this.f4977h;
            int i20 = this.f4978i;
            this.f4978i = i20 + 1;
            bArr4[i20] = (byte) (i19 & 255);
            return;
        }
        if (i18 != 3) {
            return;
        }
        int i21 = this.f4969y;
        int i22 = i21 >> 2;
        this.f4969y = i22;
        byte[] bArr5 = this.f4977h;
        int i23 = this.f4978i;
        int i24 = i23 + 1;
        this.f4978i = i24;
        bArr5[i23] = (byte) ((i21 >> 10) & 255);
        this.f4978i = i23 + 2;
        bArr5[i24] = (byte) (i22 & 255);
    }

    public a(int i7) {
        this(i7, f4956a);
    }

    public boolean a() {
        return this.f4964t == f4961q;
    }

    @Override // com.heytap.mcssdk.a.b
    public boolean b(byte b10) {
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = this.f4965u;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public a(int i7, byte[] bArr) {
        this(i7, bArr, false);
    }

    public static boolean a(byte b10) {
        if (b10 == 61) {
            return true;
        }
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = f4962r;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public static boolean b(byte[] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (!a(bArr[i7]) && !b.c(bArr[i7])) {
                return false;
            }
        }
        return true;
    }

    public a(int i7, byte[] bArr, boolean z10) {
        super(3, 4, i7, bArr == null ? 0 : bArr.length);
        this.f4965u = f4962r;
        if (bArr == null) {
            this.f4968x = 4;
            this.f4966v = null;
        } else {
            if (l(bArr)) {
                throw new IllegalArgumentException(c.o("lineSeparator must not contain base64 characters: [", StringUtils.newStringUtf8(bArr), "]"));
            }
            if (i7 > 0) {
                this.f4968x = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.f4966v = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.f4968x = 4;
                this.f4966v = null;
            }
        }
        this.f4967w = this.f4968x - 1;
        this.f4964t = z10 ? f4961q : f4960p;
    }

    public static boolean a(String str) {
        return b(StringUtils.getBytesUtf8(str));
    }

    public static byte[] b(String str) {
        return new a().c(str);
    }

    public static boolean a(byte[] bArr) {
        return b(bArr);
    }

    public static byte[] b(BigInteger bigInteger) {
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

    public static byte[] a(BigInteger bigInteger) {
        if (bigInteger != null) {
            return a(b(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    public static byte[] a(byte[] bArr, boolean z10) {
        return a(bArr, z10, false);
    }

    public static byte[] a(byte[] bArr, boolean z10, boolean z11) {
        return a(bArr, z10, z11, Integer.MAX_VALUE);
    }

    public static byte[] a(byte[] bArr, boolean z10, boolean z11, int i7) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = z10 ? new a(z11) : new a(0, f4956a, z11);
        long jM = aVar.m(bArr);
        if (jM <= i7) {
            return aVar.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + jM + ") than the specified maximum size of " + i7);
    }

    public a(boolean z10) {
        this(76, f4956a, z10);
    }
}
