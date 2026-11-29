package u1;

import v1.m;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f9544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9545c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f9547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f9548g = new m(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9550i;

    public e(a aVar, String str, String str2, String[] strArr) {
        if (aVar.f9527p == null) {
            aVar.f9527p = this;
        } else {
            aVar.f9528q.f9543a = this;
        }
        aVar.f9528q = this;
        this.f9544b = aVar;
        this.f9545c = aVar.d(str);
        this.d = aVar.d(str2);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.f9546e = length;
        this.f9547f = new int[length];
        for (int i7 = 0; i7 < this.f9546e; i7++) {
            this.f9547f[i7] = aVar.b(strArr[i7]).f9529a;
        }
    }

    public final void a(int i7, String str, String str2, String str3) {
        a aVar = this.f9544b;
        b bVar = aVar.f9520h;
        bVar.a(9, str, str2, str3);
        b bVarA = aVar.a(bVar);
        if (bVarA == null) {
            b bVarB = aVar.b(str);
            b bVarC = aVar.c(str2, str3);
            int i10 = bVarB.f9529a;
            m mVar = aVar.f9516c;
            mVar.d(9, i10);
            mVar.h(bVarC.f9529a);
            int i11 = aVar.f9515b;
            aVar.f9515b = i11 + 1;
            bVarA = new b(i11, bVar);
            aVar.e(bVarA);
        }
        this.f9548g.d(i7, bVarA.f9529a);
    }

    public final void b(int i7) {
        this.f9548g.e(i7);
    }

    public final void c(int i7, int i10) {
        this.f9548g.c(i7, i10);
    }

    public final void d(int i7, c cVar) {
        int i10 = cVar.f9536a & 2;
        m mVar = this.f9548g;
        if (i10 != 0 && cVar.f9537b - mVar.f9791a < -32768) {
            throw new UnsupportedOperationException();
        }
        mVar.e(i7);
        int i11 = mVar.f9791a;
        int i12 = i11 - 1;
        boolean z10 = i7 == 200;
        if ((cVar.f9536a & 2) != 0) {
            if (z10) {
                mVar.g(cVar.f9537b - i12);
                return;
            } else {
                mVar.h(cVar.f9537b - i12);
                return;
            }
        }
        if (z10) {
            cVar.a(i12, i11, 536870912);
            mVar.g(-1);
        } else {
            cVar.a(i12, i11, 268435456);
            mVar.h(-1);
        }
    }

    public final void e(c cVar) {
        m mVar = this.f9548g;
        int i7 = mVar.f9791a;
        byte[] bArr = (byte[]) mVar.f9792b;
        cVar.f9536a |= 2;
        cVar.f9537b = i7;
        int i10 = 0;
        while (i10 < cVar.f9538c) {
            int[] iArr = cVar.d;
            int i11 = i10 + 1;
            int i12 = iArr[i10];
            i10 += 2;
            int i13 = iArr[i11];
            int i14 = 268435455 & i13;
            int i15 = i7 - i12;
            if ((i13 & (-268435456)) == 268435456) {
                bArr[i14] = (byte) (i15 >>> 8);
                bArr[i14 + 1] = (byte) i15;
            } else {
                bArr[i14] = (byte) (i15 >>> 24);
                bArr[i14 + 1] = (byte) (i15 >>> 16);
                bArr[i14 + 2] = (byte) (i15 >>> 8);
                bArr[i14 + 3] = (byte) i15;
            }
        }
    }

    public final void f(Object obj) {
        b bVarB;
        a aVar = this.f9544b;
        boolean z10 = obj instanceof Integer;
        m mVar = aVar.f9516c;
        if (z10) {
            int iIntValue = ((Integer) obj).intValue();
            b bVar = aVar.f9518f;
            bVar.f9530b = 3;
            bVar.f9531c = iIntValue;
            bVar.f9534g = Integer.MAX_VALUE & (3 + iIntValue);
            bVarB = aVar.a(bVar);
            if (bVarB == null) {
                mVar.e(3);
                mVar.g(iIntValue);
                int i7 = aVar.f9515b;
                aVar.f9515b = i7 + 1;
                bVarB = new b(i7, bVar);
                aVar.e(bVarB);
            }
        } else if (obj instanceof String) {
            String str = (String) obj;
            b bVar2 = aVar.f9519g;
            bVar2.a(8, str, null, null);
            bVarB = aVar.a(bVar2);
            if (bVarB == null) {
                mVar.d(8, aVar.d(str));
                int i10 = aVar.f9515b;
                aVar.f9515b = i10 + 1;
                bVarB = new b(i10, bVar2);
                aVar.e(bVarB);
            }
        } else {
            if (!(obj instanceof f)) {
                throw new IllegalArgumentException(okio.a.g(obj, "value "));
            }
            f fVar = (f) obj;
            int i11 = fVar.f9559a;
            char[] cArr = fVar.f9560b;
            int i12 = fVar.d;
            int i13 = fVar.f9561c;
            bVarB = aVar.b(i11 == 10 ? new String(cArr, i13, i12) : new String(cArr, i13, i12));
        }
        int i14 = bVarB.f9530b;
        m mVar2 = this.f9548g;
        int i15 = bVarB.f9529a;
        if (i14 == 5 || i14 == 6) {
            mVar2.d(20, i15);
        } else if (i15 >= 256) {
            mVar2.d(19, i15);
        } else {
            mVar2.c(18, i15);
        }
    }

    public final void g(int i7, String str, String str2, String str3) {
        int i10;
        int i11 = 1;
        boolean z10 = i7 == 185;
        a aVar = this.f9544b;
        int i12 = z10 ? 11 : 10;
        b bVar = aVar.f9520h;
        bVar.a(i12, str, str2, str3);
        b bVarA = aVar.a(bVar);
        if (bVarA == null) {
            b bVarB = aVar.b(str);
            b bVarC = aVar.c(str2, str3);
            int i13 = bVarB.f9529a;
            m mVar = aVar.f9516c;
            mVar.d(i12, i13);
            mVar.h(bVarC.f9529a);
            int i14 = aVar.f9515b;
            aVar.f9515b = i14 + 1;
            bVarA = new b(i14, bVar);
            aVar.e(bVarA);
        }
        int i15 = bVarA.f9531c;
        m mVar2 = this.f9548g;
        int i16 = bVarA.f9529a;
        if (!z10) {
            mVar2.d(i7, i16);
            return;
        }
        if (i15 == 0) {
            int i17 = 1;
            int i18 = 1;
            while (true) {
                i10 = i17 + 1;
                char cCharAt = str3.charAt(i17);
                if (cCharAt == ')') {
                    break;
                }
                if (cCharAt == 'L') {
                    while (true) {
                        i17 = i10 + 1;
                        if (str3.charAt(i10) == ';') {
                            break;
                        } else {
                            i10 = i17;
                        }
                    }
                    i18++;
                } else {
                    i18 = (cCharAt == 'D' || cCharAt == 'J') ? i18 + 2 : i18 + 1;
                    i17 = i10;
                }
            }
            char cCharAt2 = str3.charAt(i10);
            int i19 = i18 << 2;
            if (cCharAt2 == 'V') {
                i11 = 0;
            } else if (cCharAt2 == 'D' || cCharAt2 == 'J') {
                i11 = 2;
            }
            i15 = i19 | i11;
            bVarA.f9531c = i15;
        }
        mVar2.d(185, i16);
        mVar2.c(i15 >> 2, 0);
    }

    public final void h(int i7, String str) {
        this.f9548g.d(i7, this.f9544b.b(str).f9529a);
    }

    public final void i(int i7, int i10) {
        m mVar = this.f9548g;
        if (i10 < 4 && i7 != 169) {
            mVar.e((i7 < 54 ? ((i7 - 21) << 2) + 26 : ((i7 - 54) << 2) + 59) + i10);
        } else if (i10 < 256) {
            mVar.c(i7, i10);
        } else {
            mVar.e(196);
            mVar.d(i7, i10);
        }
    }
}
