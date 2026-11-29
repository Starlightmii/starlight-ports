package p;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public float f8091u0 = -1.0f;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f8092v0 = -1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f8093w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public c f8094x0 = this.K;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f8095y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f8096z0;

    public i() {
        this.S.clear();
        this.S.add(this.f8094x0);
        int length = this.R.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.R[i7] = this.f8094x0;
        }
    }

    @Override // p.e
    public final boolean B() {
        return this.f8096z0;
    }

    @Override // p.e
    public final boolean C() {
        return this.f8096z0;
    }

    @Override // p.e
    public final void R(n.c cVar, boolean z10) {
        if (this.V == null) {
            return;
        }
        c cVar2 = this.f8094x0;
        cVar.getClass();
        int iN = n.c.n(cVar2);
        if (this.f8095y0 == 1) {
            this.f8022a0 = iN;
            this.f8024b0 = 0;
            M(this.V.l());
            P(0);
            return;
        }
        this.f8022a0 = 0;
        this.f8024b0 = iN;
        P(this.V.r());
        M(0);
    }

    public final void S(int i7) {
        this.f8094x0.l(i7);
        this.f8096z0 = true;
    }

    public final void T(int i7) {
        if (this.f8095y0 == i7) {
            return;
        }
        this.f8095y0 = i7;
        ArrayList arrayList = this.S;
        arrayList.clear();
        if (this.f8095y0 == 1) {
            this.f8094x0 = this.J;
        } else {
            this.f8094x0 = this.K;
        }
        arrayList.add(this.f8094x0);
        c[] cVarArr = this.R;
        int length = cVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            cVarArr[i10] = this.f8094x0;
        }
    }

    @Override // p.e
    public final void b(n.c cVar, boolean z10) {
        f fVar = (f) this.V;
        if (fVar == null) {
            return;
        }
        Object objJ = fVar.j(2);
        Object objJ2 = fVar.j(4);
        e eVar = this.V;
        d dVar = d.f8018b;
        boolean z11 = eVar != null && eVar.U[0] == dVar;
        if (this.f8095y0 == 0) {
            objJ = fVar.j(3);
            objJ2 = fVar.j(5);
            e eVar2 = this.V;
            z11 = eVar2 != null && eVar2.U[1] == dVar;
        }
        if (this.f8096z0) {
            c cVar2 = this.f8094x0;
            if (cVar2.f8011c) {
                n.g gVarK = cVar.k(cVar2);
                cVar.d(gVarK, this.f8094x0.d());
                if (this.f8092v0 != -1) {
                    if (z11) {
                        cVar.f(cVar.k(objJ2), gVarK, 0, 5);
                    }
                } else if (this.f8093w0 != -1 && z11) {
                    n.g gVarK2 = cVar.k(objJ2);
                    cVar.f(gVarK, cVar.k(objJ), 0, 5);
                    cVar.f(gVarK2, gVarK, 0, 5);
                }
                this.f8096z0 = false;
                return;
            }
        }
        if (this.f8092v0 != -1) {
            n.g gVarK3 = cVar.k(this.f8094x0);
            cVar.e(gVarK3, cVar.k(objJ), this.f8092v0, 8);
            if (z11) {
                cVar.f(cVar.k(objJ2), gVarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f8093w0 != -1) {
            n.g gVarK4 = cVar.k(this.f8094x0);
            n.g gVarK5 = cVar.k(objJ2);
            cVar.e(gVarK4, gVarK5, -this.f8093w0, 8);
            if (z11) {
                cVar.f(gVarK4, cVar.k(objJ), 0, 5);
                cVar.f(gVarK5, gVarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f8091u0 != -1.0f) {
            n.g gVarK6 = cVar.k(this.f8094x0);
            n.g gVarK7 = cVar.k(objJ2);
            float f2 = this.f8091u0;
            n.b bVarL = cVar.l();
            bVarL.d.g(gVarK6, -1.0f);
            bVarL.d.g(gVarK7, f2);
            cVar.c(bVarL);
        }
    }

    @Override // p.e
    public final boolean c() {
        return true;
    }

    @Override // p.e
    public final void g(e eVar, HashMap map) {
        super.g(eVar, map);
        i iVar = (i) eVar;
        this.f8091u0 = iVar.f8091u0;
        this.f8092v0 = iVar.f8092v0;
        this.f8093w0 = iVar.f8093w0;
        T(iVar.f8095y0);
    }

    @Override // p.e
    public final c j(int i7) {
        int iC = n.f.c(i7);
        if (iC != 1) {
            if (iC != 2) {
                if (iC != 3) {
                    if (iC != 4) {
                        return null;
                    }
                }
            }
            if (this.f8095y0 == 0) {
                return this.f8094x0;
            }
            return null;
        }
        if (this.f8095y0 == 1) {
            return this.f8094x0;
        }
        return null;
    }
}
