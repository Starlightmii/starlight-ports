package p;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f7990w0 = 0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f7991x0 = true;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f7992y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f7993z0 = false;

    @Override // p.e
    public final boolean B() {
        return this.f7993z0;
    }

    @Override // p.e
    public final boolean C() {
        return this.f7993z0;
    }

    public final boolean V() {
        int i7;
        int i10;
        int i11;
        boolean z10 = true;
        int i12 = 0;
        while (true) {
            i7 = this.f8098v0;
            if (i12 >= i7) {
                break;
            }
            e eVar = this.f8097u0[i12];
            if ((this.f7991x0 || eVar.c()) && ((((i10 = this.f7990w0) == 0 || i10 == 1) && !eVar.B()) || (((i11 = this.f7990w0) == 2 || i11 == 3) && !eVar.C()))) {
                z10 = false;
            }
            i12++;
        }
        if (!z10 || i7 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i13 = 0; i13 < this.f8098v0; i13++) {
            e eVar2 = this.f8097u0[i13];
            if (this.f7991x0 || eVar2.c()) {
                if (!z11) {
                    int i14 = this.f7990w0;
                    if (i14 == 0) {
                        iMax = eVar2.j(2).d();
                    } else if (i14 == 1) {
                        iMax = eVar2.j(4).d();
                    } else if (i14 == 2) {
                        iMax = eVar2.j(3).d();
                    } else if (i14 == 3) {
                        iMax = eVar2.j(5).d();
                    }
                    z11 = true;
                }
                int i15 = this.f7990w0;
                if (i15 == 0) {
                    iMax = Math.min(iMax, eVar2.j(2).d());
                } else if (i15 == 1) {
                    iMax = Math.max(iMax, eVar2.j(4).d());
                } else if (i15 == 2) {
                    iMax = Math.min(iMax, eVar2.j(3).d());
                } else if (i15 == 3) {
                    iMax = Math.max(iMax, eVar2.j(5).d());
                }
            }
        }
        int i16 = iMax + this.f7992y0;
        int i17 = this.f7990w0;
        if (i17 == 0 || i17 == 1) {
            K(i16, i16);
        } else {
            L(i16, i16);
        }
        this.f7993z0 = true;
        return true;
    }

    public final int W() {
        int i7 = this.f7990w0;
        if (i7 == 0 || i7 == 1) {
            return 0;
        }
        return (i7 == 2 || i7 == 3) ? 1 : -1;
    }

    @Override // p.e
    public final void b(n.c cVar, boolean z10) {
        boolean z11;
        int i7;
        c[] cVarArr = this.R;
        c cVar2 = this.J;
        cVarArr[0] = cVar2;
        c cVar3 = this.K;
        int i10 = 2;
        cVarArr[2] = cVar3;
        c cVar4 = this.L;
        cVarArr[1] = cVar4;
        c cVar5 = this.M;
        cVarArr[3] = cVar5;
        for (c cVar6 : cVarArr) {
            cVar6.f8016i = cVar.k(cVar6);
        }
        int i11 = this.f7990w0;
        if (i11 < 0 || i11 >= 4) {
            return;
        }
        c cVar7 = cVarArr[i11];
        if (!this.f7993z0) {
            V();
        }
        if (this.f7993z0) {
            this.f7993z0 = false;
            int i12 = this.f7990w0;
            if (i12 == 0 || i12 == 1) {
                cVar.d(cVar2.f8016i, this.f8022a0);
                cVar.d(cVar4.f8016i, this.f8022a0);
                return;
            } else {
                if (i12 == 2 || i12 == 3) {
                    cVar.d(cVar3.f8016i, this.f8024b0);
                    cVar.d(cVar5.f8016i, this.f8024b0);
                    return;
                }
                return;
            }
        }
        int i13 = 0;
        while (true) {
            if (i13 >= this.f8098v0) {
                z11 = false;
                break;
            }
            e eVar = this.f8097u0[i13];
            if (this.f7991x0 || eVar.c()) {
                int i14 = this.f7990w0;
                d dVar = d.f8019c;
                if (((i14 == 0 || i14 == 1) && eVar.U[0] == dVar && eVar.J.f8013f != null && eVar.L.f8013f != null) || ((i14 == 2 || i14 == 3) && eVar.U[1] == dVar && eVar.K.f8013f != null && eVar.M.f8013f != null)) {
                    z11 = true;
                    break;
                }
            }
            i13++;
        }
        boolean z12 = cVar2.g() || cVar4.g();
        boolean z13 = cVar3.g() || cVar5.g();
        int i15 = (z11 || !(((i7 = this.f7990w0) == 0 && z12) || ((i7 == 2 && z13) || ((i7 == 1 && z12) || (i7 == 3 && z13))))) ? 4 : 5;
        int i16 = 0;
        while (i16 < this.f8098v0) {
            e eVar2 = this.f8097u0[i16];
            if (this.f7991x0 || eVar2.c()) {
                n.g gVarK = cVar.k(eVar2.R[this.f7990w0]);
                int i17 = this.f7990w0;
                c cVar8 = eVar2.R[i17];
                cVar8.f8016i = gVarK;
                c cVar9 = cVar8.f8013f;
                int i18 = (cVar9 == null || cVar9.d != this) ? 0 : cVar8.f8014g;
                if (i17 == 0 || i17 == i10) {
                    n.g gVar = cVar7.f8016i;
                    int i19 = this.f7992y0 - i18;
                    n.b bVarL = cVar.l();
                    n.g gVarM = cVar.m();
                    gVarM.d = 0;
                    bVarL.c(gVar, gVarK, gVarM, i19);
                    cVar.c(bVarL);
                } else {
                    n.g gVar2 = cVar7.f8016i;
                    int i20 = this.f7992y0 + i18;
                    n.b bVarL2 = cVar.l();
                    n.g gVarM2 = cVar.m();
                    gVarM2.d = 0;
                    bVarL2.b(gVar2, gVarK, gVarM2, i20);
                    cVar.c(bVarL2);
                }
                cVar.e(cVar7.f8016i, gVarK, this.f7992y0 + i18, i15);
            }
            i16++;
            i10 = 2;
        }
        int i21 = this.f7990w0;
        if (i21 == 0) {
            cVar.e(cVar4.f8016i, cVar2.f8016i, 0, 8);
            cVar.e(cVar2.f8016i, this.V.L.f8016i, 0, 4);
            cVar.e(cVar2.f8016i, this.V.J.f8016i, 0, 0);
            return;
        }
        if (i21 == 1) {
            cVar.e(cVar2.f8016i, cVar4.f8016i, 0, 8);
            cVar.e(cVar2.f8016i, this.V.J.f8016i, 0, 4);
            cVar.e(cVar2.f8016i, this.V.L.f8016i, 0, 0);
        } else if (i21 == 2) {
            cVar.e(cVar5.f8016i, cVar3.f8016i, 0, 8);
            cVar.e(cVar3.f8016i, this.V.M.f8016i, 0, 4);
            cVar.e(cVar3.f8016i, this.V.K.f8016i, 0, 0);
        } else if (i21 == 3) {
            cVar.e(cVar3.f8016i, cVar5.f8016i, 0, 8);
            cVar.e(cVar3.f8016i, this.V.K.f8016i, 0, 4);
            cVar.e(cVar3.f8016i, this.V.M.f8016i, 0, 0);
        }
    }

    @Override // p.e
    public final boolean c() {
        return true;
    }

    @Override // p.j, p.e
    public final void g(e eVar, HashMap map) {
        super.g(eVar, map);
        a aVar = (a) eVar;
        this.f7990w0 = aVar.f7990w0;
        this.f7991x0 = aVar.f7991x0;
        this.f7992y0 = aVar.f7992y0;
    }

    @Override // p.e
    public final String toString() {
        String strQ = a0.c.q(new StringBuilder("[Barrier] "), this.f8039k0, " {");
        for (int i7 = 0; i7 < this.f8098v0; i7++) {
            e eVar = this.f8097u0[i7];
            if (i7 > 0) {
                strQ = a0.c.n(strQ, ", ");
            }
            StringBuilder sbA = n.f.a(strQ);
            sbA.append(eVar.f8039k0);
            strQ = sbA.toString();
        }
        return a0.c.n(strQ, "}");
    }
}
