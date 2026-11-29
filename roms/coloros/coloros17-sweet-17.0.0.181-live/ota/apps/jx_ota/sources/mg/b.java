package mg;

import androidx.view.e;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends InputStream {
    public a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11647b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f11648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ng.a f11650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11653j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11654p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11655r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11656s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11657t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11658u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11659v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f11660w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f11661y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public char f11662z;

    public b(BufferedInputStream bufferedInputStream) throws IOException {
        c cVar = new c();
        cVar.f11664a = -1;
        this.f11648e = cVar;
        this.f11651h = 1;
        this.f11650g = new ng.a(bufferedInputStream == System.in ? new ug.c(bufferedInputStream) : bufferedInputStream, ByteOrder.BIG_ENDIAN);
        ng.a aVar = this.f11650g;
        if (aVar == null) {
            throw new IOException("No InputStream");
        }
        int iA = (int) aVar.a(8);
        int iA2 = (int) this.f11650g.a(8);
        int iA3 = (int) this.f11650g.a(8);
        if (iA != 66 || iA2 != 90 || iA3 != 104) {
            throw new IOException("Stream is not in the BZip2 format");
        }
        int iA4 = (int) this.f11650g.a(8);
        if (iA4 < 49 || iA4 > 57) {
            throw new IOException("BZip2 block size is invalid");
        }
        this.c = iA4 - 48;
        this.f11654p = 0;
        d();
    }

    public static int a(ng.a aVar, int i9) throws IOException {
        long jA = aVar.a(i9);
        if (jA >= 0) {
            return (int) jA;
        }
        throw new IOException("Unexpected end of stream");
    }

    public static void b(int i9, int i10, String str) throws IOException {
        if (i9 < 0) {
            throw new IOException(dc.a.u("Corrupted input, ", str, " value negative"));
        }
        if (i9 >= i10) {
            throw new IOException(dc.a.u("Corrupted input, ", str, " value too big"));
        }
    }

    public final void c() throws IOException {
        int i9 = ~this.f11648e.f11664a;
        int i10 = this.f11652i;
        if (i10 == i9) {
            int i11 = this.f11654p;
            this.f11654p = i9 ^ ((i11 >>> 31) | (i11 << 1));
        } else {
            int i12 = this.f11653j;
            this.f11654p = ((i12 >>> 31) | (i12 << 1)) ^ i10;
            throw new IOException("BZip2 CRC error");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ng.a aVar = this.f11650g;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.A = null;
                this.f11650g = null;
            }
        }
    }

    public final void d() throws IOException {
        byte[] bArr;
        byte[] bArr2;
        int[] iArr;
        char[] cArr;
        String str;
        int i9;
        int i10;
        int i11;
        char c;
        int i12;
        int i13;
        ng.a aVar = this.f11650g;
        char cA = (char) a(aVar, 8);
        char cA2 = (char) a(aVar, 8);
        char cA3 = (char) a(aVar, 8);
        char cA4 = (char) a(aVar, 8);
        char cA5 = (char) a(aVar, 8);
        char cA6 = (char) a(aVar, 8);
        char c4 = 0;
        if (cA == 23 && cA2 == 'r' && cA3 == 'E' && cA4 == '8' && cA5 == 'P' && cA6 == 144) {
            int iA = a(this.f11650g, 32);
            this.f11653j = iA;
            this.f11651h = 0;
            this.A = null;
            if (iA != this.f11654p) {
                throw new IOException("BZip2 CRC error");
            }
            return;
        }
        if (cA != '1' || cA2 != 'A' || cA3 != 'Y' || cA4 != '&' || cA5 != 'S' || cA6 != 'Y') {
            this.f11651h = 0;
            throw new IOException("Bad block header");
        }
        this.f11652i = a(aVar, 32);
        this.d = a(aVar, 1) == 1;
        if (this.A == null) {
            this.A = new a(this.c);
        }
        ng.a aVar2 = this.f11650g;
        this.f11647b = a(aVar2, 24);
        ng.a aVar3 = this.f11650g;
        a aVar4 = this.A;
        boolean[] zArr = aVar4.f11633a;
        int i14 = 0;
        for (int i15 = 0; i15 < 16; i15++) {
            if (a(aVar3, 1) != 0) {
                i14 |= 1 << i15;
            }
        }
        Arrays.fill(zArr, false);
        for (int i16 = 0; i16 < 16; i16++) {
            if (((1 << i16) & i14) != 0) {
                int i17 = i16 << 4;
                for (int i18 = 0; i18 < 16; i18++) {
                    if (a(aVar3, 1) != 0) {
                        zArr[i17 + i18] = true;
                    }
                }
            }
        }
        a aVar5 = this.A;
        boolean[] zArr2 = aVar5.f11633a;
        int i19 = 0;
        for (int i20 = 0; i20 < 256; i20++) {
            if (zArr2[i20]) {
                aVar5.f11634b[i19] = (byte) i20;
                i19++;
            }
        }
        this.f11649f = i19;
        int i21 = i19 + 2;
        int iA2 = a(aVar3, 3);
        int iA3 = a(aVar3, 15);
        if (iA3 < 0) {
            throw new IOException("Corrupted input, nSelectors value negative");
        }
        b(i21, 259, "alphaSize");
        b(iA2, 7, "nGroups");
        int i22 = 0;
        while (true) {
            bArr = aVar4.d;
            if (i22 >= iA3) {
                break;
            }
            int i23 = 0;
            while (a(aVar3, 1) != 0) {
                i23++;
            }
            if (i22 < 18002) {
                bArr[i22] = (byte) i23;
            }
            i22++;
        }
        int iMin = Math.min(iA3, 18002);
        int i24 = iA2;
        while (true) {
            i24--;
            bArr2 = aVar4.f11643m;
            if (i24 < 0) {
                break;
            } else {
                bArr2[i24] = (byte) i24;
            }
        }
        for (int i25 = 0; i25 < iMin; i25++) {
            int i26 = bArr[i25] & 255;
            b(i26, 6, "selectorMtf");
            byte b4 = bArr2[i26];
            while (i26 > 0) {
                bArr2[i26] = bArr2[i26 - 1];
                i26--;
            }
            bArr2[0] = b4;
            aVar4.c[i25] = b4;
        }
        for (int i27 = 0; i27 < iA2; i27++) {
            int iA4 = a(aVar3, 5);
            char[] cArr2 = aVar4.f11642l[i27];
            for (int i28 = 0; i28 < i21; i28++) {
                while (a(aVar3, 1) != 0) {
                    iA4 += a(aVar3, 1) != 0 ? -1 : 1;
                }
                cArr2[i28] = (char) iA4;
            }
        }
        a aVar6 = this.A;
        char[][] cArr3 = aVar6.f11642l;
        int i29 = 0;
        while (i29 < iA2) {
            char[] cArr4 = cArr3[i29];
            char c6 = c4;
            int i30 = i21;
            char c10 = ' ';
            while (true) {
                i30--;
                if (i30 < 0) {
                    break;
                }
                char c11 = cArr4[i30];
                if (c11 > c6) {
                    c6 = c11;
                }
                if (c11 < c10) {
                    c10 = c11;
                }
            }
            int[] iArr2 = aVar6.f11636f[i29];
            int[] iArr3 = aVar6.f11637g[i29];
            int[] iArr4 = aVar6.f11638h[i29];
            char[] cArr5 = cArr3[i29];
            int i31 = c4;
            int i32 = c10;
            while (i32 <= c6) {
                for (int i33 = c4; i33 < i21; i33++) {
                    if (cArr5[i33] == i32) {
                        iArr4[i31] = i33;
                        i31++;
                    }
                }
                i32++;
                c4 = 0;
            }
            int i34 = 23;
            while (true) {
                i34--;
                if (i34 <= 0) {
                    break;
                }
                iArr3[i34] = 0;
                iArr2[i34] = 0;
            }
            for (int i35 = 0; i35 < i21; i35++) {
                char c12 = cArr5[i35];
                b(c12, 258, "length");
                int i36 = c12 + 1;
                iArr3[i36] = iArr3[i36] + 1;
            }
            int i37 = iArr3[0];
            for (int i38 = 1; i38 < 23; i38++) {
                i37 += iArr3[i38];
                iArr3[i38] = i37;
            }
            int i39 = iArr3[c10];
            int i40 = c10;
            int i41 = 0;
            while (i40 <= c6) {
                int i42 = i40 + 1;
                int i43 = iArr3[i42];
                int i44 = (i43 - i39) + i41;
                iArr2[i40] = i44 - 1;
                i41 = i44 << 1;
                i40 = i42;
                i39 = i43;
            }
            int i45 = 1;
            int i46 = c10 + 1;
            while (i46 <= c6) {
                iArr3[i46] = ((iArr2[i46 - 1] + i45) << i45) - iArr3[i46];
                i46++;
                i45 = 1;
            }
            aVar6.f11639i[i29] = c10;
            i29++;
            c4 = 0;
        }
        a aVar7 = this.A;
        byte[] bArr3 = aVar7.f11645o;
        int i47 = this.c * 100000;
        int i48 = 256;
        while (true) {
            i48--;
            iArr = aVar7.f11635e;
            cArr = aVar7.f11641k;
            if (i48 < 0) {
                break;
            }
            cArr[i48] = (char) i48;
            iArr[i48] = 0;
        }
        int i49 = this.f11649f + 1;
        a aVar8 = this.A;
        int i50 = aVar8.c[0] & 255;
        b(i50, 6, "zt");
        int i51 = aVar8.f11639i[i50];
        String str2 = "zn";
        b(i51, 258, "zn");
        int iA5 = a(this.f11650g, i51);
        for (int[] iArr5 = aVar8.f11636f[i50]; iA5 > iArr5[i51]; iArr5 = iArr5) {
            i51++;
            b(i51, 258, "zn");
            iA5 = (iA5 << 1) | a(this.f11650g, 1);
        }
        int i52 = iA5 - aVar8.f11637g[i50][i51];
        b(i52, 258, "zvec");
        int i53 = aVar8.f11638h[i50][i52];
        byte[] bArr4 = aVar7.c;
        int i54 = bArr4[0] & 255;
        b(i54, 6, "zt");
        int[][] iArr6 = aVar7.f11637g;
        int[] iArr7 = iArr6[i54];
        int[][] iArr8 = aVar7.f11636f;
        int[] iArr9 = iArr8[i54];
        int[] iArr10 = iArr7;
        int[][] iArr11 = aVar7.f11638h;
        int[] iArr12 = iArr11[i54];
        int[] iArr13 = aVar7.f11639i;
        String str3 = "zvec";
        int[] iArr14 = iArr12;
        int i55 = -1;
        int i56 = 0;
        int i57 = 49;
        int i58 = iArr13[i54];
        int i59 = i53;
        while (i59 != i49) {
            i49 = i49;
            byte[] bArr5 = aVar7.f11634b;
            aVar7 = aVar7;
            String str4 = "groupNo";
            ng.a aVar9 = aVar2;
            String str5 = str2;
            if (i59 == 0) {
                str = " exceeds ";
            } else if (i59 == 1) {
                str = " exceeds ";
            } else {
                i55++;
                if (i55 >= i47) {
                    throw new IOException(e.g(i55, "Block overrun in MTF, ", i47, " exceeds "));
                }
                int i60 = i47;
                b(i59, 257, "nextSym");
                int i61 = i59 - 1;
                char c13 = cArr[i61];
                int[] iArr15 = iArr13;
                b(c13, 256, "yy");
                byte b6 = bArr5[c13];
                int i62 = b6 & 255;
                iArr[i62] = iArr[i62] + 1;
                bArr3[i55] = b6;
                if (i59 <= 16) {
                    while (i61 > 0) {
                        int i63 = i61 - 1;
                        cArr[i61] = cArr[i63];
                        i61 = i63;
                    }
                    c = 0;
                } else {
                    c = 0;
                    System.arraycopy(cArr, 0, cArr, 1, i61);
                }
                cArr[c] = c13;
                if (i57 == 0) {
                    int i64 = i56 + 1;
                    b(i64, 18002, "groupNo");
                    int i65 = bArr4[i64] & 255;
                    b(i65, 6, "zt");
                    int[] iArr16 = iArr6[i65];
                    int[] iArr17 = iArr8[i65];
                    int[] iArr18 = iArr11[i65];
                    i12 = iArr15[i65];
                    i56 = i64;
                    iArr10 = iArr16;
                    iArr9 = iArr17;
                    iArr14 = iArr18;
                    i13 = 258;
                    i57 = 49;
                } else {
                    i57--;
                    i12 = i58;
                    i13 = 258;
                }
                b(i12, i13, str5);
                int iA6 = a(aVar9, i12);
                int i66 = i12;
                while (iA6 > iArr9[i66]) {
                    i66++;
                    b(i66, i13, str5);
                    iA6 = (iA6 << 1) | a(aVar9, 1);
                }
                int i67 = iA6 - iArr10[i66];
                b(i67, i13, str3);
                i59 = iArr14[i67];
                i58 = i12;
                aVar2 = aVar9;
                iArr13 = iArr15;
                str2 = str5;
                i47 = i60;
            }
            int i68 = i59;
            int i69 = i47;
            byte[] bArr6 = bArr3;
            i59 = i68;
            int i70 = -1;
            int[] iArr19 = iArr14;
            int i71 = i56;
            int[] iArr20 = iArr10;
            int[] iArr21 = iArr9;
            int i72 = i58;
            int i73 = 1;
            while (true) {
                if (i59 != 0) {
                    i9 = i55;
                    if (i59 != 1) {
                        break;
                    } else {
                        i70 += i73 << 1;
                    }
                } else {
                    i70 += i73;
                    i9 = i55;
                }
                if (i57 == 0) {
                    int i74 = i71 + 1;
                    b(i74, 18002, str4);
                    int i75 = bArr4[i74] & 255;
                    b(i75, 6, "zt");
                    iArr20 = iArr6[i75];
                    iArr21 = iArr8[i75];
                    iArr19 = iArr11[i75];
                    i71 = i74;
                    i10 = iArr13[i75];
                    i11 = 258;
                    i57 = 49;
                } else {
                    i57--;
                    i10 = i72;
                    i11 = 258;
                }
                b(i10, i11, str5);
                int iA7 = a(aVar9, i10);
                int i76 = i10;
                while (iA7 > iArr21[i76]) {
                    int i77 = i76 + 1;
                    b(i77, 258, str5);
                    iA7 = (iA7 << 1) | a(aVar9, 1);
                    i76 = i77;
                    iArr8 = iArr8;
                }
                int i78 = iA7 - iArr20[i76];
                b(i78, 258, str3);
                i73 <<= 1;
                i72 = i10;
                i55 = i9;
                iArr8 = iArr8;
                i59 = iArr19[i78];
                str4 = str4;
            }
            int[][] iArr22 = iArr8;
            b(i70, this.A.f11645o.length, "s");
            char c14 = cArr[0];
            b(c14, 256, "yy");
            byte b10 = bArr5[c14];
            int i79 = b10 & 255;
            iArr[i79] = i70 + 1 + iArr[i79];
            int i80 = i9 + 1;
            int i81 = i70 + i80;
            b(i81, this.A.f11645o.length, "lastShadow");
            Arrays.fill(bArr6, i80, i81 + 1, b10);
            if (i81 >= i69) {
                throw new IOException(e.g(i81, "Block overrun while expanding RLE in MTF, ", i69, str));
            }
            i55 = i81;
            bArr3 = bArr6;
            i58 = i72;
            iArr9 = iArr21;
            iArr10 = iArr20;
            i56 = i71;
            iArr14 = iArr19;
            iArr8 = iArr22;
            str3 = str3;
            iArr13 = iArr13;
            i47 = i69;
            aVar2 = aVar9;
            str2 = str5;
        }
        this.f11646a = i55;
        this.f11648e.f11664a = -1;
        this.f11651h = 1;
    }

    public final int e() throws IOException {
        switch (this.f11651h) {
            case 0:
                return -1;
            case 1:
                return f();
            case 2:
                throw new IllegalStateException();
            case 3:
                if (this.f11656s != this.f11657t) {
                    this.f11651h = 2;
                    this.f11655r = 1;
                    return i();
                }
                int i9 = this.f11655r + 1;
                this.f11655r = i9;
                if (i9 < 4) {
                    this.f11651h = 2;
                    return i();
                }
                a aVar = this.A;
                byte[] bArr = aVar.f11645o;
                int i10 = this.f11661y;
                this.f11662z = (char) (bArr[i10] & 255);
                b(i10, aVar.f11644n.length, "su_tPos");
                this.f11661y = this.A.f11644n[this.f11661y];
                int i11 = this.f11660w;
                if (i11 == 0) {
                    int i12 = this.x;
                    this.f11660w = d.f11665a[i12] - 1;
                    int i13 = i12 + 1;
                    this.x = i13;
                    if (i13 == 512) {
                        this.x = 0;
                    }
                } else {
                    this.f11660w = i11 - 1;
                }
                this.f11659v = 0;
                this.f11651h = 4;
                if (this.f11660w == 1) {
                    this.f11662z = (char) (this.f11662z ^ 1);
                }
                return j();
            case 4:
                return j();
            case 5:
                throw new IllegalStateException();
            case 6:
                if (this.f11656s != this.f11657t) {
                    this.f11655r = 1;
                    return g();
                }
                int i14 = this.f11655r + 1;
                this.f11655r = i14;
                if (i14 < 4) {
                    return g();
                }
                b(this.f11661y, this.A.f11645o.length, "su_tPos");
                a aVar2 = this.A;
                byte[] bArr2 = aVar2.f11645o;
                int i15 = this.f11661y;
                this.f11662z = (char) (bArr2[i15] & 255);
                this.f11661y = aVar2.f11644n[i15];
                this.f11659v = 0;
                return h();
            case 7:
                return h();
            default:
                throw new IllegalStateException();
        }
    }

    public final int f() throws IOException {
        a aVar;
        if (this.f11651h == 0 || (aVar = this.A) == null) {
            return -1;
        }
        int i9 = this.f11646a + 1;
        int[] iArr = aVar.f11644n;
        if (iArr == null || iArr.length < i9) {
            iArr = new int[i9];
            aVar.f11644n = iArr;
        }
        int[] iArr2 = aVar.f11640j;
        iArr2[0] = 0;
        System.arraycopy(aVar.f11635e, 0, iArr2, 1, 256);
        int i10 = iArr2[0];
        for (int i11 = 1; i11 <= 256; i11++) {
            i10 += iArr2[i11];
            iArr2[i11] = i10;
        }
        int i12 = this.f11646a;
        for (int i13 = 0; i13 <= i12; i13++) {
            int i14 = aVar.f11645o[i13] & 255;
            int i15 = iArr2[i14];
            iArr2[i14] = i15 + 1;
            b(i15, i9, "tt index");
            iArr[i15] = i13;
        }
        int i16 = this.f11647b;
        if (i16 < 0 || i16 >= iArr.length) {
            throw new IOException("Stream corrupted");
        }
        this.f11661y = iArr[i16];
        this.f11655r = 0;
        this.f11658u = 0;
        this.f11656s = 256;
        if (!this.d) {
            return g();
        }
        this.f11660w = 0;
        this.x = 0;
        return i();
    }

    public final int g() throws IOException {
        if (this.f11658u > this.f11646a) {
            this.f11651h = 5;
            c();
            d();
            return f();
        }
        this.f11657t = this.f11656s;
        a aVar = this.A;
        byte[] bArr = aVar.f11645o;
        int i9 = this.f11661y;
        int i10 = bArr[i9] & 255;
        this.f11656s = i10;
        b(i9, aVar.f11644n.length, "su_tPos");
        this.f11661y = this.A.f11644n[this.f11661y];
        this.f11658u++;
        this.f11651h = 6;
        this.f11648e.a(i10);
        return i10;
    }

    public final int h() {
        if (this.f11659v >= this.f11662z) {
            this.f11658u++;
            this.f11655r = 0;
            return g();
        }
        int i9 = this.f11656s;
        this.f11648e.a(i9);
        this.f11659v++;
        this.f11651h = 7;
        return i9;
    }

    public final int i() throws IOException {
        if (this.f11658u > this.f11646a) {
            c();
            d();
            return f();
        }
        this.f11657t = this.f11656s;
        a aVar = this.A;
        byte[] bArr = aVar.f11645o;
        int i9 = this.f11661y;
        int i10 = bArr[i9] & 255;
        b(i9, aVar.f11644n.length, "su_tPos");
        this.f11661y = this.A.f11644n[this.f11661y];
        int i11 = this.f11660w;
        if (i11 == 0) {
            int i12 = this.x;
            this.f11660w = d.f11665a[i12] - 1;
            int i13 = i12 + 1;
            this.x = i13;
            if (i13 == 512) {
                this.x = 0;
            }
        } else {
            this.f11660w = i11 - 1;
        }
        int i14 = i10 ^ (this.f11660w == 1 ? 1 : 0);
        this.f11656s = i14;
        this.f11658u++;
        this.f11651h = 3;
        this.f11648e.a(i14);
        return i14;
    }

    public final int j() {
        if (this.f11659v < this.f11662z) {
            this.f11648e.a(this.f11656s);
            this.f11659v++;
            return this.f11656s;
        }
        this.f11651h = 2;
        this.f11658u++;
        this.f11655r = 0;
        return i();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f11650g != null) {
            return e();
        }
        throw new IOException("Stream closed");
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(e.h(i9, "offs(", ") < 0."));
        }
        if (i10 >= 0) {
            int i11 = i9 + i10;
            if (i11 <= bArr.length) {
                if (this.f11650g == null) {
                    throw new IOException("Stream closed");
                }
                if (i10 == 0) {
                    return 0;
                }
                int i12 = i9;
                while (i12 < i11) {
                    int iE = e();
                    if (iE < 0) {
                        break;
                    }
                    bArr[i12] = (byte) iE;
                    i12++;
                }
                if (i12 == i9) {
                    return -1;
                }
                return i12 - i9;
            }
            throw new IndexOutOfBoundsException(dc.a.h(e.t("offs(", i9, ") + len(", i10, ") > dest.length("), bArr.length, ")."));
        }
        throw new IndexOutOfBoundsException(e.h(i10, "len(", ") < 0."));
    }
}
