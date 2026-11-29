package u1;

import com.google.android.material.datepicker.u;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import v1.m;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9515b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f9516c = new m(3);
    public b[] d = new b[CpioConstants.C_IRUSR];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9517e = (int) (((double) CpioConstants.C_IRUSR) * 0.75d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9518f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f9519g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f9520h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9521i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f9524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f9525n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u f9526o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f9527p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f9528q;

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    public final b a(b bVar) {
        b[] bVarArr = this.d;
        for (b bVar2 = bVarArr[bVar.f9534g % bVarArr.length]; bVar2 != null; bVar2 = bVar2.f9535h) {
            int i7 = bVar2.f9530b;
            int i10 = bVar.f9530b;
            if (i7 == i10) {
                boolean zEquals = true;
                if (i10 == 1) {
                    zEquals = bVar2.d.equals(bVar.d);
                } else if (i10 != 15) {
                    if (i10 != 12) {
                        if (i10 != 13) {
                            switch (i10) {
                                case 3:
                                case 4:
                                    if (bVar2.f9531c != bVar.f9531c) {
                                        zEquals = false;
                                    }
                                    break;
                                case 5:
                                case 6:
                                    break;
                                case 7:
                                case 8:
                                    zEquals = bVar2.d.equals(bVar.d);
                                    break;
                                default:
                                    if (!bVar2.d.equals(bVar.d) || !bVar2.f9532e.equals(bVar.f9532e) || !bVar2.f9533f.equals(bVar.f9533f)) {
                                        zEquals = false;
                                    }
                                    break;
                            }
                        } else {
                            zEquals = bVar2.d.equals(bVar.d);
                        }
                    } else if (!bVar2.d.equals(bVar.d) || !bVar2.f9532e.equals(bVar.f9532e)) {
                        zEquals = false;
                    }
                }
                if (zEquals) {
                    return bVar2;
                }
            }
        }
        return bVar2;
    }

    public final b b(String str) {
        b bVar = this.f9519g;
        bVar.a(7, str, null, null);
        b bVarA = a(bVar);
        if (bVarA != null) {
            return bVarA;
        }
        this.f9516c.d(7, d(str));
        int i7 = this.f9515b;
        this.f9515b = i7 + 1;
        b bVar2 = new b(i7, bVar);
        e(bVar2);
        return bVar2;
    }

    public final b c(String str, String str2) {
        b bVar = this.f9519g;
        bVar.a(12, str, str2, null);
        b bVarA = a(bVar);
        if (bVarA != null) {
            return bVarA;
        }
        int iD = d(str);
        int iD2 = d(str2);
        m mVar = this.f9516c;
        mVar.d(12, iD);
        mVar.h(iD2);
        int i7 = this.f9515b;
        this.f9515b = i7 + 1;
        b bVar2 = new b(i7, bVar);
        e(bVar2);
        return bVar2;
    }

    public final int d(String str) {
        b bVar = this.f9518f;
        bVar.a(1, str, null, null);
        b bVarA = a(bVar);
        if (bVarA == null) {
            m mVar = this.f9516c;
            mVar.e(1);
            int length = str.length();
            int i7 = mVar.f9791a;
            int i10 = i7 + 2;
            if (i10 + length > ((byte[]) mVar.f9792b).length) {
                mVar.b(length + 2);
            }
            byte[] bArr = (byte[]) mVar.f9792b;
            bArr[i7] = (byte) (length >>> 8);
            bArr[i7 + 1] = (byte) length;
            int i11 = 0;
            while (i11 < length) {
                char cCharAt = str.charAt(i11);
                if ((cCharAt < 1 || cCharAt > 127) && (cCharAt < 19968 || cCharAt > 40959)) {
                    throw new UnsupportedOperationException();
                }
                bArr[i10] = (byte) cCharAt;
                i11++;
                i10++;
            }
            mVar.f9791a = i10;
            int i12 = this.f9515b;
            this.f9515b = i12 + 1;
            bVarA = new b(i12, bVar);
            e(bVarA);
        }
        return bVarA.f9529a;
    }

    public final void e(b bVar) {
        if (this.f9515b > this.f9517e) {
            int length = this.d.length;
            int i7 = (length * 2) + 1;
            b[] bVarArr = new b[i7];
            for (int i10 = length - 1; i10 >= 0; i10--) {
                b bVar2 = this.d[i10];
                while (bVar2 != null) {
                    int i11 = bVar2.f9534g % i7;
                    b bVar3 = bVar2.f9535h;
                    bVar2.f9535h = bVarArr[i11];
                    bVarArr[i11] = bVar2;
                    bVar2 = bVar3;
                }
            }
            this.d = bVarArr;
            this.f9517e = (int) (((double) i7) * 0.75d);
        }
        int i12 = bVar.f9534g;
        b[] bVarArr2 = this.d;
        int length2 = i12 % bVarArr2.length;
        bVar.f9535h = bVarArr2[length2];
        bVarArr2[length2] = bVar;
    }

    public final byte[] f() {
        int i7;
        int i10 = (this.f9523l * 2) + 24;
        int i11 = 0;
        for (u uVar = this.f9525n; uVar != null; uVar = (u) uVar.f4484c) {
            i11++;
            i10 += 8;
        }
        int i12 = 0;
        for (e eVar = this.f9527p; eVar != null; eVar = eVar.f9543a) {
            i12++;
            m mVar = eVar.f9548g;
            int i13 = mVar.f9791a;
            a aVar = eVar.f9544b;
            if (i13 > 0) {
                aVar.d(AttributeLayout.ATTRIBUTE_CODE);
                i7 = mVar.f9791a + 26;
            } else {
                i7 = 8;
            }
            int i14 = eVar.f9546e;
            if (i14 > 0) {
                aVar.d(AttributeLayout.ATTRIBUTE_EXCEPTIONS);
                i7 += (i14 * 2) + 8;
            }
            i10 += i7;
        }
        m mVar2 = this.f9516c;
        int i15 = i10 + mVar2.f9791a;
        m mVar3 = new m();
        mVar3.f9792b = new byte[i15];
        mVar3.g(-889275714);
        mVar3.g(this.f9514a);
        mVar3.h(this.f9515b);
        mVar3.f((byte[]) mVar2.f9792b, mVar2.f9791a);
        mVar3.h(this.f9521i & (-393217));
        mVar3.h(this.j);
        mVar3.h(this.f9522k);
        mVar3.h(this.f9523l);
        for (int i16 = 0; i16 < this.f9523l; i16++) {
            mVar3.h(this.f9524m[i16]);
        }
        mVar3.h(i11);
        for (u uVar2 = this.f9525n; uVar2 != null; uVar2 = (u) uVar2.f4484c) {
            mVar3.h(1);
            mVar3.h(uVar2.f4482a);
            mVar3.h(uVar2.f4483b);
            mVar3.h(0);
        }
        mVar3.h(i12);
        for (e eVar2 = this.f9527p; eVar2 != null; eVar2 = eVar2.f9543a) {
            mVar3.h(1);
            mVar3.h(eVar2.f9545c);
            mVar3.h(eVar2.d);
            m mVar4 = eVar2.f9548g;
            int i17 = mVar4.f9791a > 0 ? 1 : 0;
            int i18 = eVar2.f9546e;
            if (i18 > 0) {
                i17++;
            }
            mVar3.h(i17);
            int i19 = mVar4.f9791a;
            a aVar2 = eVar2.f9544b;
            if (i19 > 0) {
                mVar3.h(aVar2.d(AttributeLayout.ATTRIBUTE_CODE));
                mVar3.g(i19 + 12);
                mVar3.h(eVar2.f9549h);
                mVar3.h(eVar2.f9550i);
                mVar3.g(mVar4.f9791a);
                mVar3.f((byte[]) mVar4.f9792b, mVar4.f9791a);
                mVar3.h(0);
                mVar3.h(0);
            }
            if (i18 > 0) {
                mVar3.h(aVar2.d(AttributeLayout.ATTRIBUTE_EXCEPTIONS));
                mVar3.g((i18 * 2) + 2);
                mVar3.h(i18);
                for (int i20 = 0; i20 < i18; i20++) {
                    mVar3.h(eVar2.f9547f[i20]);
                }
            }
        }
        mVar3.h(0);
        return (byte[]) mVar3.f9792b;
    }

    public final void g(String str, String str2, String[] strArr) {
        this.f9514a = 49;
        this.f9521i = 33;
        this.j = b(str).f9529a;
        this.f9522k = str2 == null ? 0 : b(str2).f9529a;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.f9523l = length;
        this.f9524m = new int[length];
        for (int i7 = 0; i7 < this.f9523l; i7++) {
            this.f9524m[i7] = b(strArr[i7]).f9529a;
        }
    }
}
