package x1;

import java.io.Writer;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends Writer {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ThreadLocal f10313p = new ThreadLocal();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f10314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f10315r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f10316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10318c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10323i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10324k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public char f10325l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10326m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10327n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f10328o;

    static {
        int i7;
        new ThreadLocal();
        ":true".toCharArray();
        ":false".toCharArray();
        f10314q = 131072;
        try {
            String strE = b2.g.e("fastjson.serializer_buffer_threshold");
            if (strE != null && strE.length() > 0 && (i7 = Integer.parseInt(strE)) >= 64 && i7 <= 65536) {
                f10314q = i7 * 1024;
            }
        } catch (Throwable unused) {
        }
        f10315r = o0.UseSingleQuotes.f10352a | o0.BrowserCompatible.f10352a | o0.PrettyFormat.f10352a | o0.WriteEnumUsingToString.f10352a | o0.WriteNonStringValueAsString.f10352a | o0.WriteSlashAsSpecial.f10352a | o0.IgnoreErrorGetter.f10352a | o0.WriteClassName.f10352a | o0.NotWriteDefaultValue.f10352a;
    }

    public n0() {
        this(s1.a.f8773g, o0.D);
    }

    public final void D(byte[] bArr) {
        if (n(o0.WriteClassName.f10352a)) {
            K(bArr);
            return;
        }
        int length = bArr.length;
        boolean z10 = this.d;
        char c5 = z10 ? '\'' : '\"';
        if (length == 0) {
            write(z10 ? "''" : "\"\"");
            return;
        }
        char[] cArr = b2.g.f2471o;
        int i7 = (length / 3) * 3;
        int i10 = length - 1;
        int i11 = this.f10317b;
        int i12 = (((i10 / 3) + 1) << 2) + i11;
        int i13 = i12 + 2;
        if (i13 > this.f10316a.length) {
            j(i13);
        }
        this.f10317b = i13;
        int i14 = i11 + 1;
        this.f10316a[i11] = c5;
        int i15 = 0;
        while (i15 < i7) {
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) << 8) | ((bArr[i15] & 255) << 16);
            i15 += 3;
            int i18 = i17 | (bArr[i16] & 255);
            char[] cArr2 = this.f10316a;
            cArr2[i14] = cArr[(i18 >>> 18) & 63];
            cArr2[i14 + 1] = cArr[(i18 >>> 12) & 63];
            int i19 = i14 + 3;
            cArr2[i14 + 2] = cArr[(i18 >>> 6) & 63];
            i14 += 4;
            cArr2[i19] = cArr[i18 & 63];
        }
        int i20 = length - i7;
        if (i20 > 0) {
            int i21 = ((bArr[i7] & 255) << 10) | (i20 == 2 ? (bArr[i10] & 255) << 2 : 0);
            char[] cArr3 = this.f10316a;
            cArr3[i12 - 3] = cArr[i21 >> 12];
            cArr3[i12 - 2] = cArr[(i21 >>> 6) & 63];
            cArr3[i12 - 1] = i20 == 2 ? cArr[i21 & 63] : '=';
            cArr3[i12] = '=';
        }
        this.f10316a[i12 + 1] = c5;
    }

    public final void E(double d, boolean z10) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            N();
            return;
        }
        int i7 = this.f10317b + 24;
        if (i7 > this.f10316a.length) {
            j(i7);
        }
        this.f10317b += b2.l.a(d, this.f10316a, this.f10317b);
        if (z10 && o(o0.WriteClassName)) {
            write(68);
        }
    }

    public final void F(String str) {
        boolean z10;
        int i7;
        if (str == null) {
            write("null:");
            return;
        }
        int i10 = 1;
        int i11 = 0;
        if (!this.d) {
            if (this.f10319e) {
                R(str, ':');
                return;
            }
            boolean z11 = str.length() == 0;
            while (true) {
                if (i11 >= str.length()) {
                    z10 = z11;
                    break;
                }
                char cCharAt = str.charAt(i11);
                if ((cCharAt < '@' && (this.f10328o & (1 << cCharAt)) != 0) || cCharAt == '\\') {
                    z10 = true;
                    break;
                }
                i11++;
            }
            if (z10) {
                R(str, ':');
                return;
            } else {
                write(str);
                write(58);
                return;
            }
        }
        if (this.f10319e) {
            S(str);
            write(58);
            return;
        }
        byte[] bArr = b2.g.f2463f;
        int length = str.length();
        int i12 = this.f10317b + length + 1;
        if (i12 > this.f10316a.length) {
            j(i12);
        }
        if (length == 0) {
            int i13 = this.f10317b + 3;
            if (i13 > this.f10316a.length) {
                j(i13);
            }
            char[] cArr = this.f10316a;
            int i14 = this.f10317b;
            int i15 = i14 + 1;
            this.f10317b = i15;
            cArr[i14] = '\'';
            int i16 = i14 + 2;
            this.f10317b = i16;
            cArr[i15] = '\'';
            this.f10317b = i14 + 3;
            cArr[i16] = ':';
            return;
        }
        int i17 = this.f10317b;
        int i18 = i17 + length;
        str.getChars(0, length, this.f10316a, i17);
        this.f10317b = i12;
        int i19 = 0;
        int i20 = i17;
        while (i20 < i18) {
            char[] cArr2 = this.f10316a;
            char c5 = cArr2[i20];
            if (c5 >= bArr.length || bArr[c5] == 0) {
                i7 = i10;
            } else if (i19 == 0) {
                i12 += 3;
                if (i12 > cArr2.length) {
                    j(i12);
                }
                this.f10317b = i12;
                char[] cArr3 = this.f10316a;
                int i21 = i20 + 1;
                System.arraycopy(cArr3, i21, cArr3, i20 + 3, (i18 - i20) - i10);
                char[] cArr4 = this.f10316a;
                System.arraycopy(cArr4, 0, cArr4, i10, i20);
                char[] cArr5 = this.f10316a;
                cArr5[i17] = '\'';
                cArr5[i21] = IOUtils.DIR_SEPARATOR_WINDOWS;
                i20 += 2;
                cArr5[i20] = b2.g.f2466i[c5];
                i18 += 2;
                cArr5[this.f10317b - 2] = '\'';
                i19 = i10;
                i7 = i19;
            } else {
                i12++;
                if (i12 > cArr2.length) {
                    j(i12);
                }
                this.f10317b = i12;
                char[] cArr6 = this.f10316a;
                int i22 = i20 + 1;
                i7 = i10;
                System.arraycopy(cArr6, i22, cArr6, i20 + 2, i18 - i20);
                char[] cArr7 = this.f10316a;
                cArr7[i20] = IOUtils.DIR_SEPARATOR_WINDOWS;
                cArr7[i22] = b2.g.f2466i[c5];
                i18++;
                i20 = i22;
            }
            i20++;
            i10 = i7;
        }
        this.f10316a[i12 - 1] = ':';
    }

    public final void G(char c5, String str, long j) {
        if (j == Long.MIN_VALUE || !this.f10319e || n(o0.BrowserCompatible.f10352a)) {
            write(c5);
            F(str);
            M(j);
            return;
        }
        int iG = j < 0 ? b2.g.g(-j) + 1 : b2.g.g(j);
        int length = str.length();
        int i7 = this.f10317b + length + 4 + iG;
        if (i7 > this.f10316a.length) {
            j(i7);
        }
        int i10 = this.f10317b;
        this.f10317b = i7;
        char[] cArr = this.f10316a;
        cArr[i10] = c5;
        int i11 = i10 + length;
        cArr[i10 + 1] = this.f10325l;
        str.getChars(0, length, cArr, i10 + 2);
        char[] cArr2 = this.f10316a;
        cArr2[i11 + 2] = this.f10325l;
        cArr2[i11 + 3] = ':';
        b2.g.c(j, this.f10317b, cArr2);
    }

    public final void H(char c5, String str, String str2) {
        if (!this.f10319e) {
            write(c5);
            F(str);
            if (str2 == null) {
                N();
                return;
            } else {
                Q(str2);
                return;
            }
        }
        if (this.d) {
            write(c5);
            F(str);
            if (str2 == null) {
                N();
                return;
            } else {
                Q(str2);
                return;
            }
        }
        if (!o(o0.BrowserCompatible)) {
            J(c5, str, str2);
            return;
        }
        write(c5);
        R(str, ':');
        R(str2, (char) 0);
    }

    public final void I(String str, int i7, char c5) {
        if (i7 == Integer.MIN_VALUE || !this.f10319e) {
            write(c5);
            F(str);
            L(i7);
            return;
        }
        int iF = i7 < 0 ? b2.g.f(-i7) + 1 : b2.g.f(i7);
        int length = str.length();
        int i10 = this.f10317b + length + 4 + iF;
        if (i10 > this.f10316a.length) {
            j(i10);
        }
        int i11 = this.f10317b;
        this.f10317b = i10;
        char[] cArr = this.f10316a;
        cArr[i11] = c5;
        int i12 = i11 + length;
        cArr[i11 + 1] = this.f10325l;
        str.getChars(0, length, cArr, i11 + 2);
        char[] cArr2 = this.f10316a;
        cArr2[i12 + 2] = this.f10325l;
        cArr2[i12 + 3] = ':';
        b2.g.d(cArr2, i7, this.f10317b);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    public final void J(char c5, String str, String str2) {
        int i7;
        int i10;
        char c10;
        char c11;
        int i11;
        int length = str.length();
        int i12 = this.f10317b;
        if (str2 == null) {
            i7 = length + 8 + i12;
            i10 = 4;
        } else {
            int length2 = str2.length();
            i7 = i12 + length + length2 + 6;
            i10 = length2;
        }
        if (i7 > this.f10316a.length) {
            j(i7);
        }
        char[] cArr = this.f10316a;
        int i13 = this.f10317b;
        cArr[i13] = c5;
        int i14 = i13 + 2;
        int i15 = i14 + length;
        char c12 = '\"';
        cArr[i13 + 1] = '\"';
        int i16 = 0;
        str.getChars(0, length, cArr, i14);
        this.f10317b = i7;
        char[] cArr2 = this.f10316a;
        cArr2[i15] = '\"';
        int i17 = i15 + 2;
        cArr2[i15 + 1] = ':';
        char c13 = 'u';
        if (str2 == null) {
            cArr2[i17] = 'n';
            cArr2[i15 + 3] = 'u';
            cArr2[i15 + 4] = 'l';
            cArr2[i15 + 5] = 'l';
            return;
        }
        int i18 = i15 + 3;
        cArr2[i17] = '\"';
        int i19 = i18 + i10;
        str2.getChars(0, i10, cArr2, i18);
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        char c14 = 0;
        int i23 = i18;
        while (true) {
            c10 = c13;
            c11 = c12;
            if (i23 >= i19) {
                break;
            }
            char c15 = this.f10316a[i23];
            if (c15 >= ']') {
                if (c15 < 127 || !(c15 == 8232 || c15 == 8233 || c15 < 160)) {
                    i11 = i20;
                    c14 = c14;
                } else {
                    if (i21 == i20) {
                        i21 = i23;
                    }
                    i16++;
                    i7 += 4;
                    i11 = i20;
                    c14 = c15;
                    i22 = i23;
                }
            } else if ((c15 >= '@' || (this.f10328o & (1 << c15)) == 0) && c15 != '\\') {
                i11 = -1;
                c14 = c14;
            } else {
                i16++;
                if (c15 == '(' || c15 == ')' || c15 == '<' || c15 == '>') {
                    i7 += 4;
                } else {
                    byte[] bArr = b2.g.f2462e;
                    if (c15 < bArr.length && bArr[c15] == 4) {
                        i7 += 4;
                    }
                }
                i11 = -1;
                c14 = c15;
                if (i21 == -1) {
                    i21 = i23;
                    i22 = i21;
                } else {
                    i22 = i23;
                }
            }
            i23++;
            c13 = c10;
            i20 = i11;
            c12 = c11;
        }
        char c16 = c14;
        if (i16 > 0) {
            int i24 = i7 + i16;
            if (i24 > this.f10316a.length) {
                j(i24);
            }
            this.f10317b = i24;
            if (i16 == 1) {
                if (c16 == 8232) {
                    int i25 = i22 + 1;
                    char[] cArr3 = this.f10316a;
                    System.arraycopy(cArr3, i25, cArr3, i22 + 6, (i19 - i22) - 1);
                    char[] cArr4 = this.f10316a;
                    cArr4[i22] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr4[i25] = c10;
                    cArr4[i22 + 2] = '2';
                    cArr4[i22 + 3] = '0';
                    cArr4[i22 + 4] = '2';
                    cArr4[i22 + 5] = '8';
                } else if (c16 == 8233) {
                    int i26 = i22 + 1;
                    char[] cArr5 = this.f10316a;
                    System.arraycopy(cArr5, i26, cArr5, i22 + 6, (i19 - i22) - 1);
                    char[] cArr6 = this.f10316a;
                    cArr6[i22] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr6[i26] = c10;
                    cArr6[i22 + 2] = '2';
                    cArr6[i22 + 3] = '0';
                    cArr6[i22 + 4] = '2';
                    cArr6[i22 + 5] = '9';
                } else if (c16 == '(' || c16 == ')' || c16 == '<' || c16 == '>') {
                    int i27 = i22 + 1;
                    char[] cArr7 = this.f10316a;
                    System.arraycopy(cArr7, i27, cArr7, i22 + 6, (i19 - i22) - 1);
                    char[] cArr8 = this.f10316a;
                    cArr8[i22] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr8[i27] = c10;
                    char[] cArr9 = b2.g.f2460b;
                    cArr8[i22 + 2] = cArr9[(c16 >>> '\f') & 15];
                    cArr8[i22 + 3] = cArr9[(c16 >>> '\b') & 15];
                    cArr8[i22 + 4] = cArr9[(c16 >>> 4) & 15];
                    cArr8[i22 + 5] = cArr9[c16 & 15];
                } else {
                    byte[] bArr2 = b2.g.f2462e;
                    if (c16 >= bArr2.length || bArr2[c16] != 4) {
                        int i28 = i22 + 1;
                        char[] cArr10 = this.f10316a;
                        System.arraycopy(cArr10, i28, cArr10, i22 + 2, (i19 - i22) - 1);
                        char[] cArr11 = this.f10316a;
                        cArr11[i22] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr11[i28] = b2.g.f2466i[c16];
                    } else {
                        int i29 = i22 + 1;
                        char[] cArr12 = this.f10316a;
                        System.arraycopy(cArr12, i29, cArr12, i22 + 6, (i19 - i22) - 1);
                        char[] cArr13 = this.f10316a;
                        cArr13[i22] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr13[i29] = c10;
                        char[] cArr14 = b2.g.f2460b;
                        cArr13[i22 + 2] = cArr14[(c16 >>> '\f') & 15];
                        cArr13[i22 + 3] = cArr14[(c16 >>> '\b') & 15];
                        cArr13[i22 + 4] = cArr14[(c16 >>> 4) & 15];
                        cArr13[i22 + 5] = cArr14[c16 & 15];
                    }
                }
            } else if (i16 > 1) {
                for (int i30 = i21 - i18; i30 < str2.length(); i30++) {
                    char cCharAt = str2.charAt(i30);
                    if (this.f10327n) {
                        if (cCharAt != '(' && cCharAt != ')') {
                            if (cCharAt == '<' || cCharAt == '>') {
                            }
                        }
                        char[] cArr15 = this.f10316a;
                        cArr15[i21] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr15[i21 + 1] = c10;
                        char[] cArr16 = b2.g.f2460b;
                        cArr15[i21 + 2] = cArr16[(cCharAt >>> '\f') & 15];
                        cArr15[i21 + 3] = cArr16[(cCharAt >>> '\b') & 15];
                        int i31 = i21 + 5;
                        cArr15[i21 + 4] = cArr16[(cCharAt >>> 4) & 15];
                        i21 += 6;
                        cArr15[i31] = cArr16[cCharAt & 15];
                    }
                    byte[] bArr3 = b2.g.f2462e;
                    if ((cCharAt < bArr3.length && bArr3[cCharAt] != 0) || (cCharAt == '/' && o(o0.WriteSlashAsSpecial))) {
                        char[] cArr17 = this.f10316a;
                        int i32 = i21 + 1;
                        cArr17[i21] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        if (bArr3[cCharAt] == 4) {
                            cArr17[i32] = c10;
                            char[] cArr18 = b2.g.f2460b;
                            cArr17[i21 + 2] = cArr18[(cCharAt >>> '\f') & 15];
                            cArr17[i21 + 3] = cArr18[(cCharAt >>> '\b') & 15];
                            int i33 = i21 + 5;
                            cArr17[i21 + 4] = cArr18[(cCharAt >>> 4) & 15];
                            i21 += 6;
                            cArr17[i33] = cArr18[cCharAt & 15];
                        } else {
                            i21 += 2;
                            cArr17[i32] = b2.g.f2466i[cCharAt];
                        }
                    } else if (cCharAt == 8232 || cCharAt == 8233) {
                        char[] cArr19 = this.f10316a;
                        cArr19[i21] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr19[i21 + 1] = c10;
                        char[] cArr20 = b2.g.f2460b;
                        cArr19[i21 + 2] = cArr20[(cCharAt >>> '\f') & 15];
                        cArr19[i21 + 3] = cArr20[(cCharAt >>> '\b') & 15];
                        int i34 = i21 + 5;
                        cArr19[i21 + 4] = cArr20[(cCharAt >>> 4) & 15];
                        i21 += 6;
                        cArr19[i34] = cArr20[cCharAt & 15];
                    } else {
                        this.f10316a[i21] = cCharAt;
                        i21++;
                    }
                }
            }
        }
        this.f10316a[this.f10317b - 1] = c11;
    }

    public final void K(byte[] bArr) {
        int length = (bArr.length * 2) + this.f10317b + 3;
        if (length > this.f10316a.length) {
            j(length);
        }
        char[] cArr = this.f10316a;
        int i7 = this.f10317b;
        int i10 = i7 + 1;
        this.f10317b = i10;
        cArr[i7] = 'x';
        this.f10317b = i7 + 2;
        cArr[i10] = '\'';
        for (byte b10 : bArr) {
            int i11 = (b10 & 255) >> 4;
            int i12 = b10 & 15;
            char[] cArr2 = this.f10316a;
            int i13 = this.f10317b;
            int i14 = i13 + 1;
            this.f10317b = i14;
            int i15 = 55;
            cArr2[i13] = (char) (i11 + (i11 < 10 ? 48 : 55));
            this.f10317b = i13 + 2;
            if (i12 < 10) {
                i15 = 48;
            }
            cArr2[i14] = (char) (i12 + i15);
        }
        char[] cArr3 = this.f10316a;
        int i16 = this.f10317b;
        this.f10317b = i16 + 1;
        cArr3[i16] = '\'';
    }

    public final void L(int i7) {
        if (i7 == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int iF = this.f10317b + (i7 < 0 ? b2.g.f(-i7) + 1 : b2.g.f(i7));
        if (iF > this.f10316a.length) {
            j(iF);
        }
        b2.g.d(this.f10316a, i7, iF);
        this.f10317b = iF;
    }

    public final void M(long j) {
        boolean z10 = o(o0.BrowserCompatible) && !o(o0.WriteClassName) && (j > 9007199254740991L || j < -9007199254740991L);
        if (j == Long.MIN_VALUE) {
            if (z10) {
                write("\"-9223372036854775808\"");
                return;
            } else {
                write("-9223372036854775808");
                return;
            }
        }
        int iG = this.f10317b + (j < 0 ? b2.g.g(-j) + 1 : b2.g.g(j));
        if (z10) {
            iG += 2;
        }
        if (iG > this.f10316a.length) {
            j(iG);
        }
        if (z10) {
            char[] cArr = this.f10316a;
            cArr[this.f10317b] = '\"';
            int i7 = iG - 1;
            b2.g.c(j, i7, cArr);
            this.f10316a[i7] = '\"';
        } else {
            b2.g.c(j, iG, this.f10316a);
        }
        this.f10317b = iG;
    }

    public final void N() {
        write("null");
    }

    public final void O(int i7, int i10) {
        if ((i7 & i10) == 0 && (this.f10318c & i10) == 0) {
            N();
            return;
        }
        int i11 = o0.WriteMapNullValue.f10352a;
        if ((i7 & i11) != 0 && (i7 & (~i11) & o0.E) == 0) {
            N();
            return;
        }
        if (i10 == o0.WriteNullListAsEmpty.f10352a) {
            write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        if (i10 == o0.WriteNullStringAsEmpty.f10352a) {
            Q("");
            return;
        }
        if (i10 == o0.WriteNullBooleanAsFalse.f10352a) {
            write("false");
        } else if (i10 == o0.WriteNullNumberAsZero.f10352a) {
            write(48);
        } else {
            N();
        }
    }

    public final void P(o0 o0Var) {
        O(0, o0Var.f10352a);
    }

    public final void Q(String str) {
        if (this.d) {
            S(str);
        } else {
            R(str, (char) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01cc  */
    public final void R(String str, char c5) {
        char c10;
        if (str == null) {
            N();
            if (c5 != 0) {
                write(c5);
                return;
            }
            return;
        }
        int length = str.length();
        int i7 = this.f10317b + length;
        int i10 = i7 + 2;
        if (c5 != 0) {
            i10 = i7 + 3;
        }
        if (i10 > this.f10316a.length) {
            j(i10);
        }
        int i11 = this.f10317b;
        int i12 = i11 + 1;
        int i13 = i12 + length;
        char[] cArr = this.f10316a;
        char c11 = '\"';
        cArr[i11] = '\"';
        int i14 = 0;
        str.getChars(0, length, cArr, i12);
        this.f10317b = i10;
        int i15 = -1;
        if (o(o0.BrowserCompatible)) {
            int i16 = i12;
            while (true) {
                c10 = '\t';
                if (i16 >= i13) {
                    break;
                }
                char c12 = this.f10316a[i16];
                if (c12 == '\"' || c12 == '/' || c12 == '\\' || c12 == '\b' || c12 == '\f' || c12 == '\n' || c12 == '\r' || c12 == '\t') {
                    i10++;
                } else {
                    if (c12 < ' ' || c12 >= 127) {
                        i10 += 5;
                    }
                    i16++;
                }
                i15 = i16;
                i16++;
            }
            if (i10 > this.f10316a.length) {
                j(i10);
            }
            this.f10317b = i10;
            while (i15 >= i12) {
                char[] cArr2 = this.f10316a;
                char c13 = cArr2[i15];
                if (c13 == '\b' || c13 == '\f' || c13 == '\n' || c13 == '\r' || c13 == c10) {
                    int i17 = i15 + 1;
                    System.arraycopy(cArr2, i17, cArr2, i15 + 2, (i13 - i15) - 1);
                    char[] cArr3 = this.f10316a;
                    cArr3[i15] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr3[i17] = b2.g.f2466i[c13];
                } else {
                    if (c13 == c11 || c13 == '/' || c13 == '\\') {
                        int i18 = i15 + 1;
                        System.arraycopy(cArr2, i18, cArr2, i15 + 2, (i13 - i15) - 1);
                        char[] cArr4 = this.f10316a;
                        cArr4[i15] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr4[i18] = c13;
                    } else {
                        if (c13 < ' ') {
                            int i19 = i15 + 1;
                            c11 = c11;
                            System.arraycopy(cArr2, i19, cArr2, i15 + 6, (i13 - i15) - 1);
                            char[] cArr5 = this.f10316a;
                            cArr5[i15] = IOUtils.DIR_SEPARATOR_WINDOWS;
                            cArr5[i19] = 'u';
                            cArr5[i15 + 2] = '0';
                            cArr5[i15 + 3] = '0';
                            char[] cArr6 = b2.g.j;
                            int i20 = c13 * 2;
                            cArr5[i15 + 4] = cArr6[i20];
                            cArr5[i15 + 5] = cArr6[i20 + 1];
                        } else {
                            c11 = c11;
                            if (c13 >= 127) {
                                int i21 = i15 + 1;
                                System.arraycopy(cArr2, i21, cArr2, i15 + 6, (i13 - i15) - 1);
                                char[] cArr7 = this.f10316a;
                                cArr7[i15] = IOUtils.DIR_SEPARATOR_WINDOWS;
                                cArr7[i21] = 'u';
                                char[] cArr8 = b2.g.f2460b;
                                cArr7[i15 + 2] = cArr8[(c13 >>> '\f') & 15];
                                cArr7[i15 + 3] = cArr8[(c13 >>> '\b') & 15];
                                cArr7[i15 + 4] = cArr8[(c13 >>> 4) & 15];
                                cArr7[i15 + 5] = cArr8[c13 & 15];
                            }
                        }
                        i13 += 5;
                    }
                    i15--;
                    c11 = c11;
                    c10 = '\t';
                }
                i13++;
                i15--;
                c11 = c11;
                c10 = '\t';
            }
            char c14 = c11;
            if (c5 == 0) {
                this.f10316a[this.f10317b - 1] = c14;
                return;
            }
            char[] cArr9 = this.f10316a;
            int i22 = this.f10317b;
            cArr9[i22 - 2] = c14;
            cArr9[i22 - 1] = c5;
            return;
        }
        char c15 = 0;
        int i23 = -1;
        int i24 = -1;
        for (int i25 = i12; i25 < i13; i25++) {
            char c16 = this.f10316a[i25];
            if (c16 >= ']') {
                if (c16 >= 127 && (c16 == 8232 || c16 == 8233 || c16 < 160)) {
                    if (i23 == -1) {
                        i23 = i25;
                    }
                    i14++;
                    i10 += 4;
                    i24 = i25;
                    c15 = c16;
                }
            } else if ((c16 < '@' && (this.f10328o & (1 << c16)) != 0) || c16 == '\\') {
                i14++;
                if (c16 == '(' || c16 == ')' || c16 == '<' || c16 == '>') {
                    i10 += 4;
                } else {
                    byte[] bArr = b2.g.f2462e;
                    if (c16 < bArr.length && bArr[c16] == 4) {
                        i10 += 4;
                    }
                }
                if (i23 == -1) {
                    i23 = i25;
                    i24 = i23;
                } else {
                    i24 = i25;
                }
                c15 = c16;
            }
        }
        if (i14 > 0) {
            int i26 = i10 + i14;
            if (i26 > this.f10316a.length) {
                j(i26);
            }
            this.f10317b = i26;
            if (i14 == 1) {
                if (c15 == 8232) {
                    int i27 = i24 + 1;
                    char[] cArr10 = this.f10316a;
                    System.arraycopy(cArr10, i27, cArr10, i24 + 6, (i13 - i24) - 1);
                    char[] cArr11 = this.f10316a;
                    cArr11[i24] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr11[i27] = 'u';
                    cArr11[i24 + 2] = '2';
                    cArr11[i24 + 3] = '0';
                    cArr11[i24 + 4] = '2';
                    cArr11[i24 + 5] = '8';
                } else if (c15 == 8233) {
                    int i28 = i24 + 1;
                    char[] cArr12 = this.f10316a;
                    System.arraycopy(cArr12, i28, cArr12, i24 + 6, (i13 - i24) - 1);
                    char[] cArr13 = this.f10316a;
                    cArr13[i24] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr13[i28] = 'u';
                    cArr13[i24 + 2] = '2';
                    cArr13[i24 + 3] = '0';
                    cArr13[i24 + 4] = '2';
                    cArr13[i24 + 5] = '9';
                } else if (c15 == '(' || c15 == ')' || c15 == '<' || c15 == '>') {
                    int i29 = i24 + 1;
                    char[] cArr14 = this.f10316a;
                    System.arraycopy(cArr14, i29, cArr14, i24 + 6, (i13 - i24) - 1);
                    char[] cArr15 = this.f10316a;
                    cArr15[i24] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr15[i29] = 'u';
                    char[] cArr16 = b2.g.f2460b;
                    cArr15[i24 + 2] = cArr16[(c15 >>> '\f') & 15];
                    cArr15[i24 + 3] = cArr16[(c15 >>> '\b') & 15];
                    cArr15[i24 + 4] = cArr16[(c15 >>> 4) & 15];
                    cArr15[i24 + 5] = cArr16[c15 & 15];
                } else {
                    byte[] bArr2 = b2.g.f2462e;
                    if (c15 >= bArr2.length || bArr2[c15] != 4) {
                        int i30 = i24 + 1;
                        char[] cArr17 = this.f10316a;
                        System.arraycopy(cArr17, i30, cArr17, i24 + 2, (i13 - i24) - 1);
                        char[] cArr18 = this.f10316a;
                        cArr18[i24] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr18[i30] = b2.g.f2466i[c15];
                    } else {
                        int i31 = i24 + 1;
                        char[] cArr19 = this.f10316a;
                        System.arraycopy(cArr19, i31, cArr19, i24 + 6, (i13 - i24) - 1);
                        char[] cArr20 = this.f10316a;
                        cArr20[i24] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr20[i31] = 'u';
                        char[] cArr21 = b2.g.f2460b;
                        cArr20[i24 + 2] = cArr21[(c15 >>> '\f') & 15];
                        cArr20[i24 + 3] = cArr21[(c15 >>> '\b') & 15];
                        cArr20[i24 + 4] = cArr21[(c15 >>> 4) & 15];
                        cArr20[i24 + 5] = cArr21[c15 & 15];
                    }
                }
            } else if (i14 > 1) {
                for (int i32 = i23 - i12; i32 < str.length(); i32++) {
                    char cCharAt = str.charAt(i32);
                    if (this.f10327n) {
                        if (cCharAt != '(' && cCharAt != ')') {
                            if (cCharAt == '<' || cCharAt == '>') {
                            }
                        }
                        char[] cArr22 = this.f10316a;
                        cArr22[i23] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr22[i23 + 1] = 'u';
                        char[] cArr23 = b2.g.f2460b;
                        cArr22[i23 + 2] = cArr23[(cCharAt >>> '\f') & 15];
                        cArr22[i23 + 3] = cArr23[(cCharAt >>> '\b') & 15];
                        int i33 = i23 + 5;
                        cArr22[i23 + 4] = cArr23[(cCharAt >>> 4) & 15];
                        i23 += 6;
                        cArr22[i33] = cArr23[cCharAt & 15];
                    }
                    byte[] bArr3 = b2.g.f2462e;
                    if ((cCharAt >= bArr3.length || bArr3[cCharAt] == 0) && !(cCharAt == '/' && o(o0.WriteSlashAsSpecial))) {
                        if (cCharAt == 8232 || cCharAt == 8233) {
                            char[] cArr24 = this.f10316a;
                            cArr24[i23] = IOUtils.DIR_SEPARATOR_WINDOWS;
                            cArr24[i23 + 1] = 'u';
                            char[] cArr25 = b2.g.f2460b;
                            cArr24[i23 + 2] = cArr25[(cCharAt >>> '\f') & 15];
                            cArr24[i23 + 3] = cArr25[(cCharAt >>> '\b') & 15];
                            int i34 = i23 + 5;
                            cArr24[i23 + 4] = cArr25[(cCharAt >>> 4) & 15];
                            i23 += 6;
                            cArr24[i34] = cArr25[cCharAt & 15];
                        } else {
                            this.f10316a[i23] = cCharAt;
                            i23++;
                        }
                    } else {
                        char[] cArr26 = this.f10316a;
                        int i35 = i23 + 1;
                        cArr26[i23] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        if (bArr3[cCharAt] == 4) {
                            cArr26[i35] = 'u';
                            char[] cArr27 = b2.g.f2460b;
                            cArr26[i23 + 2] = cArr27[(cCharAt >>> '\f') & 15];
                            cArr26[i23 + 3] = cArr27[(cCharAt >>> '\b') & 15];
                            int i36 = i23 + 5;
                            cArr26[i23 + 4] = cArr27[(cCharAt >>> 4) & 15];
                            i23 += 6;
                            cArr26[i36] = cArr27[cCharAt & 15];
                        } else {
                            i23 += 2;
                            cArr26[i35] = b2.g.f2466i[cCharAt];
                        }
                    }
                }
            }
        }
        if (c5 == 0) {
            this.f10316a[this.f10317b - 1] = '\"';
            return;
        }
        char[] cArr28 = this.f10316a;
        int i37 = this.f10317b;
        cArr28[i37 - 2] = '\"';
        cArr28[i37 - 1] = c5;
    }

    public final void S(String str) {
        int i7 = 0;
        if (str == null) {
            int i10 = this.f10317b + 4;
            if (i10 > this.f10316a.length) {
                j(i10);
            }
            "null".getChars(0, 4, this.f10316a, this.f10317b);
            this.f10317b = i10;
            return;
        }
        int length = str.length();
        int i11 = this.f10317b + length + 2;
        if (i11 > this.f10316a.length) {
            j(i11);
        }
        int i12 = this.f10317b;
        int i13 = i12 + 1;
        int i14 = i13 + length;
        char[] cArr = this.f10316a;
        cArr[i12] = '\'';
        str.getChars(0, length, cArr, i13);
        this.f10317b = i11;
        int i15 = -1;
        char c5 = 0;
        for (int i16 = i13; i16 < i14; i16++) {
            char c10 = this.f10316a[i16];
            if (c10 <= '\r' || c10 == '\\' || c10 == '\'' || (c10 == '/' && o(o0.WriteSlashAsSpecial))) {
                i7++;
                i15 = i16;
                c5 = c10;
            }
        }
        int i17 = i11 + i7;
        if (i17 > this.f10316a.length) {
            j(i17);
        }
        this.f10317b = i17;
        if (i7 == 1) {
            char[] cArr2 = this.f10316a;
            int i18 = i15 + 1;
            System.arraycopy(cArr2, i18, cArr2, i15 + 2, (i14 - i15) - 1);
            char[] cArr3 = this.f10316a;
            cArr3[i15] = IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr3[i18] = b2.g.f2466i[c5];
        } else if (i7 > 1) {
            char[] cArr4 = this.f10316a;
            int i19 = i15 + 1;
            System.arraycopy(cArr4, i19, cArr4, i15 + 2, (i14 - i15) - 1);
            char[] cArr5 = this.f10316a;
            cArr5[i15] = IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr5[i19] = b2.g.f2466i[c5];
            int i20 = i14 + 1;
            for (int i21 = i15 - 1; i21 >= i13; i21--) {
                char c11 = this.f10316a[i21];
                if (c11 <= '\r' || c11 == '\\' || c11 == '\'' || (c11 == '/' && o(o0.WriteSlashAsSpecial))) {
                    char[] cArr6 = this.f10316a;
                    int i22 = i21 + 1;
                    System.arraycopy(cArr6, i22, cArr6, i21 + 2, (i20 - i21) - 1);
                    char[] cArr7 = this.f10316a;
                    cArr7[i21] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr7[i22] = b2.g.f2466i[c11];
                    i20++;
                }
            }
        }
        this.f10316a[this.f10317b - 1] = '\'';
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Writer append(CharSequence charSequence) {
        b(charSequence);
        return this;
    }

    public final void b(CharSequence charSequence) {
        String string = charSequence == null ? "null" : charSequence.toString();
        write(string, 0, string.length());
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        char[] cArr = this.f10316a;
        if (cArr.length <= f10314q) {
            f10313p.set(cArr);
        }
        this.f10316a = null;
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    public final void j(int i7) {
        int i10 = this.f10326m;
        if (i10 != -1 && i7 >= i10) {
            throw new s1.d("serialize exceeded MAX_OUTPUT_LENGTH=" + i10 + ", minimumCapacity=" + i7);
        }
        char[] cArr = this.f10316a;
        int length = cArr.length + (cArr.length >> 1) + 1;
        if (length >= i7) {
            i7 = length;
        }
        char[] cArr2 = new char[i7];
        System.arraycopy(cArr, 0, cArr2, 0, this.f10317b);
        if (this.f10316a.length < f10314q) {
            ThreadLocal threadLocal = f10313p;
            char[] cArr3 = (char[]) threadLocal.get();
            if (cArr3 == null || cArr3.length < this.f10316a.length) {
                threadLocal.set(this.f10316a);
            }
        }
        this.f10316a = cArr2;
    }

    public final boolean n(int i7) {
        return (this.f10318c & i7) != 0;
    }

    public final boolean o(o0 o0Var) {
        return (this.f10318c & o0Var.f10352a) != 0;
    }

    public final String toString() {
        return new String(this.f10316a, 0, this.f10317b);
    }

    @Override // java.io.Writer
    public final void write(int i7) {
        int i10 = this.f10317b + 1;
        if (i10 > this.f10316a.length) {
            j(i10);
        }
        this.f10316a[this.f10317b] = (char) i7;
        this.f10317b = i10;
    }

    public n0(int i7, o0... o0VarArr) {
        this.f10326m = -1;
        ThreadLocal threadLocal = f10313p;
        char[] cArr = (char[]) threadLocal.get();
        this.f10316a = cArr;
        if (cArr != null) {
            threadLocal.set(null);
        } else {
            this.f10316a = new char[2048];
        }
        for (o0 o0Var : o0VarArr) {
            i7 |= o0Var.f10352a;
        }
        this.f10318c = i7;
        int i10 = this.f10318c;
        boolean z10 = (o0.QuoteFieldNames.f10352a & i10) != 0;
        this.f10319e = z10;
        boolean z11 = (o0.UseSingleQuotes.f10352a & i10) != 0;
        this.d = z11;
        this.f10320f = (o0.SortField.f10352a & i10) != 0;
        this.f10321g = (o0.DisableCircularReferenceDetect.f10352a & i10) != 0;
        this.f10322h = (o0.BeanToArray.f10352a & i10) != 0;
        int i11 = o0.WriteNonStringValueAsString.f10352a;
        this.f10323i = (o0.NotWriteDefaultValue.f10352a & i10) != 0;
        this.j = (o0.WriteEnumUsingName.f10352a & i10) != 0;
        this.f10324k = (o0.WriteEnumUsingToString.f10352a & i10) != 0;
        if (z10) {
            int i12 = f10315r & i10;
        }
        this.f10325l = z11 ? '\'' : '\"';
        boolean z12 = (o0.BrowserSecure.f10352a & i10) != 0;
        this.f10327n = z12;
        this.f10328o = z12 ? 5764610843043954687L : (i10 & o0.WriteSlashAsSpecial.f10352a) != 0 ? 140758963191807L : 21474836479L;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
        b(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i7, int i10) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i7, i10).toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i7, int i10) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i7, i10).toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i7, int i10) {
        int i11;
        if (i7 < 0 || i7 > cArr.length || i10 < 0 || (i11 = i7 + i10) > cArr.length || i11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == 0) {
            return;
        }
        int i12 = this.f10317b + i10;
        if (i12 > this.f10316a.length) {
            j(i12);
        }
        System.arraycopy(cArr, i7, this.f10316a, this.f10317b, i10);
        this.f10317b = i12;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(char c5) {
        write(c5);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(char c5) {
        write(c5);
        return this;
    }

    @Override // java.io.Writer
    public final void write(String str, int i7, int i10) {
        int i11 = this.f10317b + i10;
        if (i11 > this.f10316a.length) {
            j(i11);
        }
        str.getChars(i7, i10 + i7, this.f10316a, this.f10317b);
        this.f10317b = i11;
    }

    @Override // java.io.Writer
    public final void write(String str) {
        if (str == null) {
            N();
        } else {
            write(str, 0, str.length());
        }
    }
}
