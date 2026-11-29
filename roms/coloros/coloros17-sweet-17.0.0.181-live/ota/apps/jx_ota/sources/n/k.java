package n;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k extends f {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f11759g0 = -1.0f;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f11760h0 = -1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f11761i0 = -1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public d f11762j0 = this.f11719z;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f11763k0 = 0;

    public k() {
        this.H.clear();
        this.H.add(this.f11762j0);
        int length = this.G.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.G[i9] = this.f11762j0;
        }
    }

    @Override // n.f
    public final void B(m.e eVar) {
        if (this.K == null) {
            return;
        }
        d dVar = this.f11762j0;
        eVar.getClass();
        int iM = m.e.m(dVar);
        if (this.f11763k0 == 1) {
            this.P = iM;
            this.Q = 0;
            w(this.K.j());
            z(0);
            return;
        }
        this.P = 0;
        this.Q = iM;
        z(this.K.m());
        w(0);
    }

    public final void C(int i9) {
        if (this.f11763k0 == i9) {
            return;
        }
        this.f11763k0 = i9;
        ArrayList arrayList = this.H;
        arrayList.clear();
        if (this.f11763k0 == 1) {
            this.f11762j0 = this.f11718y;
        } else {
            this.f11762j0 = this.f11719z;
        }
        arrayList.add(this.f11762j0);
        d[] dVarArr = this.G;
        int length = dVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            dVarArr[i10] = this.f11762j0;
        }
    }

    @Override // n.f
    public final void a(m.e eVar) {
        g gVar = (g) this.K;
        if (gVar == null) {
            return;
        }
        d dVarH = gVar.h(ConstraintAnchor$Type.LEFT);
        d dVarH2 = gVar.h(ConstraintAnchor$Type.RIGHT);
        f fVar = this.K;
        boolean z10 = fVar != null && fVar.J[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (this.f11763k0 == 0) {
            dVarH = gVar.h(ConstraintAnchor$Type.TOP);
            dVarH2 = gVar.h(ConstraintAnchor$Type.BOTTOM);
            f fVar2 = this.K;
            z10 = fVar2 != null && fVar2.J[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f11760h0 != -1) {
            m.i iVarJ = eVar.j(this.f11762j0);
            eVar.e(iVarJ, eVar.j(dVarH), this.f11760h0, 8);
            if (z10) {
                eVar.f(eVar.j(dVarH2), iVarJ, 0, 5);
                return;
            }
            return;
        }
        if (this.f11761i0 != -1) {
            m.i iVarJ2 = eVar.j(this.f11762j0);
            m.i iVarJ3 = eVar.j(dVarH2);
            eVar.e(iVarJ2, iVarJ3, -this.f11761i0, 8);
            if (z10) {
                eVar.f(iVarJ2, eVar.j(dVarH), 0, 5);
                eVar.f(iVarJ3, iVarJ2, 0, 5);
                return;
            }
            return;
        }
        if (this.f11759g0 != -1.0f) {
            m.i iVarJ4 = eVar.j(this.f11762j0);
            m.i iVarJ5 = eVar.j(dVarH2);
            float f3 = this.f11759g0;
            m.c cVarK = eVar.k();
            cVarK.d.f(iVarJ4, -1.0f);
            cVarK.d.f(iVarJ5, f3);
            eVar.c(cVarK);
        }
    }

    @Override // n.f
    public final boolean b() {
        return true;
    }

    @Override // n.f
    public final void f(f fVar, HashMap map) {
        super.f(fVar, map);
        k kVar = (k) fVar;
        this.f11759g0 = kVar.f11759g0;
        this.f11760h0 = kVar.f11760h0;
        this.f11761i0 = kVar.f11761i0;
        C(kVar.f11763k0);
    }

    @Override // n.f
    public final d h(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (j.f11758a[constraintAnchor$Type.ordinal()]) {
            case 1:
            case 2:
                if (this.f11763k0 == 1) {
                    return this.f11762j0;
                }
                break;
            case 3:
            case 4:
                if (this.f11763k0 == 0) {
                    return this.f11762j0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(constraintAnchor$Type.name());
    }
}
