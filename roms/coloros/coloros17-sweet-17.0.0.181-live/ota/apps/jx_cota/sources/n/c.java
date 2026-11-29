package n;

import java.util.ArrayList;
import java.util.Arrays;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f7177p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f7178q = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f7181c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f7183f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t8.a f7188l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b f7191o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7179a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7180b = 0;
    public int d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7182e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7184g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f7185h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7186i = 1;
    public int j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7187k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g[] f7189m = new g[f7178q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7190n = 0;

    public c() {
        this.f7183f = null;
        this.f7183f = new b[32];
        s();
        t8.a aVar = new t8.a(15);
        aVar.f9424b = new h0.c();
        aVar.f9425c = new h0.c();
        aVar.d = new g[32];
        this.f7188l = aVar;
        e eVar = new e(aVar);
        eVar.f7192f = new g[128];
        eVar.f7193g = new g[128];
        eVar.f7194h = 0;
        eVar.f7195i = new y(eVar);
        this.f7181c = eVar;
        this.f7191o = new b(aVar);
    }

    public static int n(Object obj) {
        g gVar = ((p.c) obj).f8016i;
        if (gVar != null) {
            return (int) (gVar.f7200e + 0.5f);
        }
        return 0;
    }

    public final g a(int i7) {
        h0.c cVar = (h0.c) this.f7188l.f9425c;
        int i10 = cVar.f6118b;
        Object obj = null;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = cVar.f6117a;
            Object obj2 = objArr[i11];
            objArr[i11] = null;
            cVar.f6118b = i11;
            obj = obj2;
        }
        g gVar = (g) obj;
        if (gVar == null) {
            gVar = new g(i7);
            gVar.f7206l = i7;
        } else {
            gVar.c();
            gVar.f7206l = i7;
        }
        int i12 = this.f7190n;
        int i13 = f7178q;
        if (i12 >= i13) {
            int i14 = i13 * 2;
            f7178q = i14;
            this.f7189m = (g[]) Arrays.copyOf(this.f7189m, i14);
        }
        g[] gVarArr = this.f7189m;
        int i15 = this.f7190n;
        this.f7190n = i15 + 1;
        gVarArr[i15] = gVar;
        return gVar;
    }

    public final void b(g gVar, g gVar2, int i7, float f2, g gVar3, g gVar4, int i10, int i11) {
        b bVarL = l();
        if (gVar2 == gVar3) {
            bVarL.d.g(gVar, 1.0f);
            bVarL.d.g(gVar4, 1.0f);
            bVarL.d.g(gVar2, -2.0f);
        } else if (f2 == 0.5f) {
            bVarL.d.g(gVar, 1.0f);
            bVarL.d.g(gVar2, -1.0f);
            bVarL.d.g(gVar3, -1.0f);
            bVarL.d.g(gVar4, 1.0f);
            if (i7 > 0 || i10 > 0) {
                bVarL.f7174b = (-i7) + i10;
            }
        } else if (f2 <= 0.0f) {
            bVarL.d.g(gVar, -1.0f);
            bVarL.d.g(gVar2, 1.0f);
            bVarL.f7174b = i7;
        } else if (f2 >= 1.0f) {
            bVarL.d.g(gVar4, -1.0f);
            bVarL.d.g(gVar3, 1.0f);
            bVarL.f7174b = -i10;
        } else {
            float f10 = 1.0f - f2;
            bVarL.d.g(gVar, f10 * 1.0f);
            bVarL.d.g(gVar2, f10 * (-1.0f));
            bVarL.d.g(gVar3, (-1.0f) * f2);
            bVarL.d.g(gVar4, 1.0f * f2);
            if (i7 > 0 || i10 > 0) {
                bVarL.f7174b = (i10 * f2) + ((-i7) * f10);
            }
        }
        if (i11 != 8) {
            bVarL.a(this, i11);
        }
        c(bVarL);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
    public final void c(b bVar) {
        boolean z10;
        boolean z11;
        g gVarF;
        ArrayList arrayList;
        if (this.j + 1 >= this.f7187k || this.f7186i + 1 >= this.f7182e) {
            o();
        }
        if (bVar.f7176e) {
            z10 = false;
        } else {
            if (this.f7183f.length != 0) {
                boolean z12 = false;
                while (!z12) {
                    int iD = bVar.d.d();
                    int i7 = 0;
                    while (true) {
                        arrayList = bVar.f7175c;
                        if (i7 >= iD) {
                            break;
                        }
                        g gVarE = bVar.d.e(i7);
                        if (gVarE.f7199c != -1 || gVarE.f7201f) {
                            arrayList.add(gVarE);
                        }
                        i7++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i10 = 0; i10 < size; i10++) {
                            g gVar = (g) arrayList.get(i10);
                            if (gVar.f7201f) {
                                bVar.h(this, gVar, true);
                            } else {
                                bVar.i(this, this.f7183f[gVar.f7199c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z12 = true;
                    }
                }
                if (bVar.f7173a != null && bVar.d.d() == 0) {
                    bVar.f7176e = true;
                    this.f7179a = true;
                }
            }
            if (bVar.e()) {
                return;
            }
            float f2 = bVar.f7174b;
            float f10 = 0.0f;
            if (f2 < 0.0f) {
                bVar.f7174b = f2 * (-1.0f);
                a aVar = bVar.d;
                int i11 = aVar.f7171h;
                for (int i12 = 0; i11 != -1 && i12 < aVar.f7165a; i12++) {
                    float[] fArr = aVar.f7170g;
                    fArr[i11] = fArr[i11] * (-1.0f);
                    i11 = aVar.f7169f[i11];
                }
            }
            int iD2 = bVar.d.d();
            float f11 = 0.0f;
            float f12 = 0.0f;
            g gVar2 = null;
            g gVar3 = null;
            int i13 = 0;
            boolean z13 = false;
            boolean z14 = false;
            while (i13 < iD2) {
                float f13 = bVar.d.f(i13);
                g gVarE2 = bVar.d.e(i13);
                float f14 = f10;
                if (gVarE2.f7206l == 1) {
                    if (gVar2 == null) {
                        if (gVarE2.f7205k <= 1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        gVar2 = gVarE2;
                        f11 = f13;
                    } else {
                        if (f11 > f13) {
                            if (gVarE2.f7205k > 1) {
                                z13 = false;
                            }
                            gVar2 = gVarE2;
                            f11 = f13;
                        } else if (z13 || gVarE2.f7205k > 1) {
                        }
                        z13 = true;
                        gVar2 = gVarE2;
                        f11 = f13;
                    }
                } else if (gVar2 == null && f13 < f14) {
                    if (gVar3 == null) {
                        if (gVarE2.f7205k <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        gVar3 = gVarE2;
                        f12 = f13;
                    } else {
                        if (f12 > f13) {
                            if (gVarE2.f7205k > 1) {
                                z14 = false;
                            }
                            gVar3 = gVarE2;
                            f12 = f13;
                        } else if (z14 || gVarE2.f7205k > 1) {
                        }
                        z14 = true;
                        gVar3 = gVarE2;
                        f12 = f13;
                    }
                }
                i13++;
                f10 = f14;
            }
            float f15 = f10;
            if (gVar2 == null) {
                gVar2 = gVar3;
            }
            if (gVar2 == null) {
                z11 = true;
            } else {
                bVar.g(gVar2);
                z11 = false;
            }
            if (bVar.d.d() == 0) {
                bVar.f7176e = true;
            }
            if (z11) {
                if (this.f7186i + 1 >= this.f7182e) {
                    o();
                }
                g gVarA = a(3);
                int i14 = this.f7180b + 1;
                this.f7180b = i14;
                this.f7186i++;
                gVarA.f7198b = i14;
                t8.a aVar2 = this.f7188l;
                ((g[]) aVar2.d)[i14] = gVarA;
                bVar.f7173a = gVarA;
                int i15 = this.j;
                h(bVar);
                if (this.j == i15 + 1) {
                    b bVar2 = this.f7191o;
                    bVar2.f7173a = null;
                    bVar2.d.b();
                    for (int i16 = 0; i16 < bVar.d.d(); i16++) {
                        bVar2.d.a(bVar.d.e(i16), bVar.d.f(i16), true);
                    }
                    r(this.f7191o);
                    if (gVarA.f7199c == -1) {
                        if (bVar.f7173a == gVarA && (gVarF = bVar.f(null, gVarA)) != null) {
                            bVar.g(gVarF);
                        }
                        if (!bVar.f7176e) {
                            bVar.f7173a.e(this, bVar);
                        }
                        ((h0.c) aVar2.f9424b).b(bVar);
                        this.j--;
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            g gVar4 = bVar.f7173a;
            if (gVar4 == null) {
                return;
            }
            if (gVar4.f7206l != 1 && bVar.f7174b < f15) {
                return;
            }
        }
        if (z10) {
            return;
        }
        h(bVar);
    }

    public final void d(g gVar, int i7) {
        int i10 = gVar.f7199c;
        if (i10 == -1) {
            gVar.d(this, i7);
            for (int i11 = 0; i11 < this.f7180b + 1; i11++) {
                g gVar2 = ((g[]) this.f7188l.d)[i11];
            }
            return;
        }
        if (i10 == -1) {
            b bVarL = l();
            bVarL.f7173a = gVar;
            float f2 = i7;
            gVar.f7200e = f2;
            bVarL.f7174b = f2;
            bVarL.f7176e = true;
            c(bVarL);
            return;
        }
        b bVar = this.f7183f[i10];
        if (bVar.f7176e) {
            bVar.f7174b = i7;
            return;
        }
        if (bVar.d.d() == 0) {
            bVar.f7176e = true;
            bVar.f7174b = i7;
            return;
        }
        b bVarL2 = l();
        if (i7 < 0) {
            bVarL2.f7174b = i7 * (-1);
            bVarL2.d.g(gVar, 1.0f);
        } else {
            bVarL2.f7174b = i7;
            bVarL2.d.g(gVar, -1.0f);
        }
        c(bVarL2);
    }

    public final void e(g gVar, g gVar2, int i7, int i10) {
        if (i10 == 8 && gVar2.f7201f && gVar.f7199c == -1) {
            gVar.d(this, gVar2.f7200e + i7);
            return;
        }
        b bVarL = l();
        boolean z10 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z10 = true;
            }
            bVarL.f7174b = i7;
        }
        if (z10) {
            bVarL.d.g(gVar, 1.0f);
            bVarL.d.g(gVar2, -1.0f);
        } else {
            bVarL.d.g(gVar, -1.0f);
            bVarL.d.g(gVar2, 1.0f);
        }
        if (i10 != 8) {
            bVarL.a(this, i10);
        }
        c(bVarL);
    }

    public final void f(g gVar, g gVar2, int i7, int i10) {
        b bVarL = l();
        g gVarM = m();
        gVarM.d = 0;
        bVarL.b(gVar, gVar2, gVarM, i7);
        if (i10 != 8) {
            bVarL.d.g(j(i10), (int) (bVarL.d.c(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void g(g gVar, g gVar2, int i7, int i10) {
        b bVarL = l();
        g gVarM = m();
        gVarM.d = 0;
        bVarL.c(gVar, gVar2, gVarM, i7);
        if (i10 != 8) {
            bVarL.d.g(j(i10), (int) (bVarL.d.c(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void h(b bVar) {
        int i7;
        if (bVar.f7176e) {
            bVar.f7173a.d(this, bVar.f7174b);
        } else {
            b[] bVarArr = this.f7183f;
            int i10 = this.j;
            bVarArr[i10] = bVar;
            g gVar = bVar.f7173a;
            gVar.f7199c = i10;
            this.j = i10 + 1;
            gVar.e(this, bVar);
        }
        if (this.f7179a) {
            int i11 = 0;
            while (i11 < this.j) {
                if (this.f7183f[i11] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f7183f[i11];
                if (bVar2 != null && bVar2.f7176e) {
                    bVar2.f7173a.d(this, bVar2.f7174b);
                    ((h0.c) this.f7188l.f9424b).b(bVar2);
                    this.f7183f[i11] = null;
                    int i12 = i11 + 1;
                    int i13 = i12;
                    while (true) {
                        i7 = this.j;
                        if (i12 >= i7) {
                            break;
                        }
                        b[] bVarArr2 = this.f7183f;
                        int i14 = i12 - 1;
                        b bVar3 = bVarArr2[i12];
                        bVarArr2[i14] = bVar3;
                        g gVar2 = bVar3.f7173a;
                        if (gVar2.f7199c == i12) {
                            gVar2.f7199c = i14;
                        }
                        i13 = i12;
                        i12++;
                    }
                    if (i13 < i7) {
                        this.f7183f[i13] = null;
                    }
                    this.j = i7 - 1;
                    i11--;
                }
                i11++;
            }
            this.f7179a = false;
        }
    }

    public final void i() {
        for (int i7 = 0; i7 < this.j; i7++) {
            b bVar = this.f7183f[i7];
            bVar.f7173a.f7200e = bVar.f7174b;
        }
    }

    public final g j(int i7) {
        if (this.f7186i + 1 >= this.f7182e) {
            o();
        }
        g gVarA = a(4);
        int i10 = this.f7180b + 1;
        this.f7180b = i10;
        this.f7186i++;
        gVarA.f7198b = i10;
        gVarA.d = i7;
        ((g[]) this.f7188l.d)[i10] = gVarA;
        e eVar = this.f7181c;
        eVar.f7195i.f8691b = gVarA;
        float[] fArr = gVarA.f7203h;
        Arrays.fill(fArr, 0.0f);
        fArr[gVarA.d] = 1.0f;
        eVar.j(gVarA);
        return gVarA;
    }

    public final g k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f7186i + 1 >= this.f7182e) {
            o();
        }
        if (!(obj instanceof p.c)) {
            return null;
        }
        p.c cVar = (p.c) obj;
        g gVar = cVar.f8016i;
        if (gVar == null) {
            cVar.k();
            gVar = cVar.f8016i;
        }
        int i7 = gVar.f7198b;
        t8.a aVar = this.f7188l;
        if (i7 != -1 && i7 <= this.f7180b && ((g[]) aVar.d)[i7] != null) {
            return gVar;
        }
        if (i7 != -1) {
            gVar.c();
        }
        int i10 = this.f7180b + 1;
        this.f7180b = i10;
        this.f7186i++;
        gVar.f7198b = i10;
        gVar.f7206l = 1;
        ((g[]) aVar.d)[i10] = gVar;
        return gVar;
    }

    public final b l() {
        Object obj;
        t8.a aVar = this.f7188l;
        h0.c cVar = (h0.c) aVar.f9424b;
        int i7 = cVar.f6118b;
        if (i7 > 0) {
            int i10 = i7 - 1;
            Object[] objArr = cVar.f6117a;
            obj = objArr[i10];
            objArr[i10] = null;
            cVar.f6118b = i10;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(aVar);
        }
        bVar.f7173a = null;
        bVar.d.b();
        bVar.f7174b = 0.0f;
        bVar.f7176e = false;
        return bVar;
    }

    public final g m() {
        if (this.f7186i + 1 >= this.f7182e) {
            o();
        }
        g gVarA = a(3);
        int i7 = this.f7180b + 1;
        this.f7180b = i7;
        this.f7186i++;
        gVarA.f7198b = i7;
        ((g[]) this.f7188l.d)[i7] = gVarA;
        return gVarA;
    }

    public final void o() {
        int i7 = this.d * 2;
        this.d = i7;
        this.f7183f = (b[]) Arrays.copyOf(this.f7183f, i7);
        t8.a aVar = this.f7188l;
        aVar.d = (g[]) Arrays.copyOf((g[]) aVar.d, this.d);
        int i10 = this.d;
        this.f7185h = new boolean[i10];
        this.f7182e = i10;
        this.f7187k = i10;
    }

    public final void p() {
        e eVar = this.f7181c;
        if (eVar.e()) {
            i();
            return;
        }
        if (!this.f7184g) {
            q(eVar);
            return;
        }
        for (int i7 = 0; i7 < this.j; i7++) {
            if (!this.f7183f[i7].f7176e) {
                q(eVar);
                return;
            }
        }
        i();
    }

    public final void q(e eVar) {
        for (int i7 = 0; i7 < this.j; i7++) {
            b bVar = this.f7183f[i7];
            int i10 = 1;
            if (bVar.f7173a.f7206l != 1) {
                float f2 = 0.0f;
                if (bVar.f7174b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11 += i10;
                        float f10 = Float.MAX_VALUE;
                        int i12 = -1;
                        int i13 = -1;
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < this.j) {
                            b bVar2 = this.f7183f[i14];
                            if (bVar2.f7173a.f7206l != i10 && !bVar2.f7176e && bVar2.f7174b < f2) {
                                int iD = bVar2.d.d();
                                int i16 = 0;
                                while (i16 < iD) {
                                    g gVarE = bVar2.d.e(i16);
                                    float fC = bVar2.d.c(gVarE);
                                    if (fC > f2) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f11 = gVarE.f7202g[i17] / fC;
                                            if ((f11 < f10 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i13 = gVarE.f7198b;
                                                i12 = i14;
                                                f10 = f11;
                                            }
                                        }
                                    }
                                    i16++;
                                    f2 = 0.0f;
                                }
                            }
                            i14++;
                            f2 = 0.0f;
                            i10 = 1;
                        }
                        if (i12 != -1) {
                            b bVar3 = this.f7183f[i12];
                            bVar3.f7173a.f7199c = -1;
                            bVar3.g(((g[]) this.f7188l.d)[i13]);
                            g gVar = bVar3.f7173a;
                            gVar.f7199c = i12;
                            gVar.e(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f7186i / 2) {
                            z10 = true;
                        }
                        f2 = 0.0f;
                        i10 = 1;
                    }
                    break;
                }
            }
        }
        r(eVar);
        i();
    }

    public final void r(b bVar) {
        boolean z10;
        int i7 = 0;
        for (int i10 = 0; i10 < this.f7186i; i10++) {
            this.f7185h[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            int i12 = 1;
            i11++;
            if (i11 >= this.f7186i * 2) {
                return;
            }
            g gVar = bVar.f7173a;
            if (gVar != null) {
                this.f7185h[gVar.f7198b] = true;
            }
            g gVarD = bVar.d(this.f7185h);
            if (gVarD != null) {
                boolean[] zArr = this.f7185h;
                int i13 = gVarD.f7198b;
                if (zArr[i13]) {
                    return;
                } else {
                    zArr[i13] = true;
                }
            }
            if (gVarD != null) {
                float f2 = Float.MAX_VALUE;
                int i14 = i7;
                int i15 = -1;
                while (i14 < this.j) {
                    b bVar2 = this.f7183f[i14];
                    if (bVar2.f7173a.f7206l != i12 && !bVar2.f7176e) {
                        a aVar = bVar2.d;
                        int i16 = aVar.f7171h;
                        if (i16 == -1) {
                            z10 = false;
                            break;
                        }
                        int i17 = 0;
                        while (true) {
                            if (i16 == -1 || i17 >= aVar.f7165a) {
                                z10 = false;
                                break;
                            } else if (aVar.f7168e[i16] == gVarD.f7198b) {
                                z10 = true;
                                break;
                            } else {
                                i16 = aVar.f7169f[i16];
                                i17++;
                            }
                        }
                        if (z10) {
                            float fC = bVar2.d.c(gVarD);
                            if (fC < 0.0f) {
                                float f10 = (-bVar2.f7174b) / fC;
                                if (f10 < f2) {
                                    f2 = f10;
                                    i15 = i14;
                                }
                            }
                        }
                    }
                    i14++;
                    i12 = 1;
                }
                if (i15 > -1) {
                    b bVar3 = this.f7183f[i15];
                    bVar3.f7173a.f7199c = -1;
                    bVar3.g(gVarD);
                    g gVar2 = bVar3.f7173a;
                    gVar2.f7199c = i15;
                    gVar2.e(this, bVar3);
                }
            } else {
                z11 = true;
            }
            i7 = 0;
        }
    }

    public final void s() {
        for (int i7 = 0; i7 < this.j; i7++) {
            b bVar = this.f7183f[i7];
            if (bVar != null) {
                ((h0.c) this.f7188l.f9424b).b(bVar);
            }
            this.f7183f[i7] = null;
        }
    }

    public final void t() {
        t8.a aVar;
        int i7 = 0;
        while (true) {
            aVar = this.f7188l;
            g[] gVarArr = (g[]) aVar.d;
            if (i7 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i7];
            if (gVar != null) {
                gVar.c();
            }
            i7++;
        }
        h0.c cVar = (h0.c) aVar.f9425c;
        g[] gVarArr2 = this.f7189m;
        int length = this.f7190n;
        cVar.getClass();
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i10 = 0; i10 < length; i10++) {
            g gVar2 = gVarArr2[i10];
            int i11 = cVar.f6118b;
            Object[] objArr = cVar.f6117a;
            if (i11 < objArr.length) {
                objArr[i11] = gVar2;
                cVar.f6118b = i11 + 1;
            }
        }
        this.f7190n = 0;
        Arrays.fill((g[]) aVar.d, (Object) null);
        this.f7180b = 0;
        e eVar = this.f7181c;
        eVar.f7194h = 0;
        eVar.f7174b = 0.0f;
        this.f7186i = 1;
        for (int i12 = 0; i12 < this.j; i12++) {
            b bVar = this.f7183f[i12];
        }
        s();
        this.j = 0;
        this.f7191o = new b(aVar);
    }
}
