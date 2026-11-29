package n;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f11666i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f11667j0 = true;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f11668k0 = 0;

    @Override // n.f
    public final void a(m.e eVar) {
        boolean z10;
        int i9;
        int i10;
        d[] dVarArr = this.G;
        d dVar = this.f11718y;
        dVarArr[0] = dVar;
        d dVar2 = this.f11719z;
        int i11 = 2;
        dVarArr[2] = dVar2;
        d dVar3 = this.A;
        dVarArr[1] = dVar3;
        d dVar4 = this.B;
        dVarArr[3] = dVar4;
        for (d dVar5 : dVarArr) {
            dVar5.f11689g = eVar.j(dVar5);
        }
        int i12 = this.f11666i0;
        if (i12 < 0 || i12 >= 4) {
            return;
        }
        d dVar6 = dVarArr[i12];
        int i13 = 0;
        while (true) {
            if (i13 >= this.f11765h0) {
                z10 = false;
                break;
            }
            f fVar = this.f11764g0[i13];
            if ((this.f11667j0 || fVar.b()) && ((((i10 = this.f11666i0) == 0 || i10 == 1) && fVar.J[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && fVar.f11718y.d != null && fVar.A.d != null) || ((i10 == 2 || i10 == 3) && fVar.J[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && fVar.f11719z.d != null && fVar.B.d != null))) {
                z10 = true;
                break;
            }
            i13++;
        }
        boolean z11 = dVar.e() || dVar3.e();
        boolean z12 = dVar2.e() || dVar4.e();
        int i14 = (z10 || !(((i9 = this.f11666i0) == 0 && z11) || ((i9 == 2 && z12) || ((i9 == 1 && z11) || (i9 == 3 && z12))))) ? 4 : 5;
        int i15 = 0;
        while (i15 < this.f11765h0) {
            f fVar2 = this.f11764g0[i15];
            if (this.f11667j0 || fVar2.b()) {
                m.i iVarJ = eVar.j(fVar2.G[this.f11666i0]);
                int i16 = this.f11666i0;
                d dVar7 = fVar2.G[i16];
                dVar7.f11689g = iVarJ;
                d dVar8 = dVar7.d;
                int i17 = (dVar8 == null || dVar8.f11686b != this) ? 0 : dVar7.f11687e;
                if (i16 == 0 || i16 == i11) {
                    m.i iVar = dVar6.f11689g;
                    int i18 = this.f11668k0 - i17;
                    m.c cVarK = eVar.k();
                    m.i iVarL = eVar.l();
                    iVarL.d = 0;
                    cVarK.c(iVar, iVarJ, iVarL, i18);
                    eVar.c(cVarK);
                } else {
                    m.i iVar2 = dVar6.f11689g;
                    int i19 = this.f11668k0 + i17;
                    m.c cVarK2 = eVar.k();
                    m.i iVarL2 = eVar.l();
                    iVarL2.d = 0;
                    cVarK2.b(iVar2, iVarJ, iVarL2, i19);
                    eVar.c(cVarK2);
                }
                eVar.e(dVar6.f11689g, iVarJ, this.f11668k0 + i17, i14);
            }
            i15++;
            i11 = 2;
        }
        int i20 = this.f11666i0;
        if (i20 == 0) {
            eVar.e(dVar3.f11689g, dVar.f11689g, 0, 8);
            eVar.e(dVar.f11689g, this.K.A.f11689g, 0, 4);
            eVar.e(dVar.f11689g, this.K.f11718y.f11689g, 0, 0);
            return;
        }
        if (i20 == 1) {
            eVar.e(dVar.f11689g, dVar3.f11689g, 0, 8);
            eVar.e(dVar.f11689g, this.K.f11718y.f11689g, 0, 4);
            eVar.e(dVar.f11689g, this.K.A.f11689g, 0, 0);
        } else if (i20 == 2) {
            eVar.e(dVar4.f11689g, dVar2.f11689g, 0, 8);
            eVar.e(dVar2.f11689g, this.K.B.f11689g, 0, 4);
            eVar.e(dVar2.f11689g, this.K.f11719z.f11689g, 0, 0);
        } else if (i20 == 3) {
            eVar.e(dVar2.f11689g, dVar4.f11689g, 0, 8);
            eVar.e(dVar2.f11689g, this.K.f11719z.f11689g, 0, 4);
            eVar.e(dVar2.f11689g, this.K.B.f11689g, 0, 0);
        }
    }

    @Override // n.f
    public final boolean b() {
        return true;
    }

    @Override // n.l, n.f
    public final void f(f fVar, HashMap map) {
        super.f(fVar, map);
        a aVar = (a) fVar;
        this.f11666i0 = aVar.f11666i0;
        this.f11667j0 = aVar.f11667j0;
        this.f11668k0 = aVar.f11668k0;
    }

    @Override // n.f
    public final String toString() {
        String strP = androidx.view.e.p(new StringBuilder("[Barrier] "), this.Y, " {");
        for (int i9 = 0; i9 < this.f11765h0; i9++) {
            f fVar = this.f11764g0[i9];
            if (i9 > 0) {
                strP = androidx.view.e.l(strP, ", ");
            }
            StringBuilder sbS = androidx.view.e.s(strP);
            sbS.append(fVar.Y);
            strP = sbS.toString();
        }
        return androidx.view.e.l(strP, "}");
    }
}
