package n;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends l {
    public f[] Q0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f11747i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f11748j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f11749k0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f11750l0 = 0;
    public int m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f11751n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f11752o0 = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f11753p0 = 0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f11754q0 = 0;
    public final androidx.constraintlayout.solver.widgets.analyzer.b r0 = new androidx.constraintlayout.solver.widgets.analyzer.b();
    public androidx.constraintlayout.widget.f s0 = null;
    public int t0 = -1;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f11755u0 = -1;
    public int v0 = -1;
    public int w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f11756x0 = -1;
    public int y0 = -1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float f11757z0 = 0.5f;
    public float A0 = 0.5f;
    public float B0 = 0.5f;
    public float C0 = 0.5f;
    public float D0 = 0.5f;
    public float E0 = 0.5f;
    public int F0 = 0;
    public int G0 = 0;
    public int H0 = 2;
    public int I0 = 2;
    public int J0 = 0;
    public int K0 = -1;
    public int L0 = 0;
    public final ArrayList M0 = new ArrayList();
    public f[] N0 = null;
    public f[] O0 = null;
    public int[] P0 = null;
    public int R0 = 0;

    @Override // n.l
    public final void D() {
        for (int i9 = 0; i9 < this.f11765h0; i9++) {
            f fVar = this.f11764g0[i9];
        }
    }

    public final int E(f fVar, int i9) {
        if (fVar == null) {
            return 0;
        }
        if (fVar.J[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i10 = fVar.f11705k;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (fVar.f11712r * i9);
                if (i11 != fVar.j()) {
                    G(fVar, fVar.J[0], fVar.m(), ConstraintWidget$DimensionBehaviour.FIXED, i11);
                }
                return i11;
            }
            if (i10 == 1) {
                return fVar.j();
            }
            if (i10 == 3) {
                return (int) ((fVar.m() * fVar.N) + 0.5f);
            }
        }
        return fVar.j();
    }

    public final int F(f fVar, int i9) {
        if (fVar == null) {
            return 0;
        }
        if (fVar.J[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i10 = fVar.f11704j;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (fVar.f11709o * i9);
                if (i11 != fVar.m()) {
                    G(fVar, ConstraintWidget$DimensionBehaviour.FIXED, i11, fVar.J[1], fVar.j());
                }
                return i11;
            }
            if (i10 == 1) {
                return fVar.m();
            }
            if (i10 == 3) {
                return (int) ((fVar.j() * fVar.N) + 0.5f);
            }
        }
        return fVar.m();
    }

    public final void G(f fVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i9, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i10) {
        androidx.constraintlayout.widget.f fVar2;
        f fVar3;
        while (true) {
            fVar2 = this.s0;
            if (fVar2 != null || (fVar3 = this.K) == null) {
                break;
            } else {
                this.s0 = ((g) fVar3).f11723j0;
            }
        }
        androidx.constraintlayout.solver.widgets.analyzer.b bVar = this.r0;
        bVar.f1140a = constraintWidget$DimensionBehaviour;
        bVar.f1141b = constraintWidget$DimensionBehaviour2;
        bVar.c = i9;
        bVar.d = i10;
        fVar2.a(fVar, bVar);
        fVar.z(bVar.f1142e);
        fVar.w(bVar.f1143f);
        fVar.f11717w = bVar.f1145h;
        int i11 = bVar.f1144g;
        fVar.R = i11;
        fVar.f11717w = i11 > 0;
    }

    @Override // n.f
    public final void a(m.e eVar) {
        f fVar;
        super.a(eVar);
        f fVar2 = this.K;
        boolean z10 = fVar2 != null ? ((g) fVar2).f11724k0 : false;
        int i9 = this.J0;
        ArrayList arrayList = this.M0;
        if (i9 != 0) {
            if (i9 == 1) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    ((h) arrayList.get(i10)).b(i10, z10, i10 == size + (-1));
                    i10++;
                }
            } else if (i9 == 2 && this.P0 != null && this.O0 != null && this.N0 != null) {
                for (int i11 = 0; i11 < this.R0; i11++) {
                    this.Q0[i11].u();
                }
                int[] iArr = this.P0;
                int i12 = iArr[0];
                int i13 = iArr[1];
                f fVar3 = null;
                for (int i14 = 0; i14 < i12; i14++) {
                    f fVar4 = this.O0[z10 ? (i12 - i14) - 1 : i14];
                    if (fVar4 != null && fVar4.X != 8) {
                        d dVar = fVar4.f11718y;
                        if (i14 == 0) {
                            fVar4.e(dVar, this.f11718y, this.m0);
                            fVar4.Z = this.t0;
                            fVar4.U = this.f11757z0;
                        }
                        if (i14 == i12 - 1) {
                            fVar4.e(fVar4.A, this.A, this.f11751n0);
                        }
                        if (i14 > 0) {
                            fVar4.e(dVar, fVar3.A, this.F0);
                            fVar3.e(fVar3.A, dVar, 0);
                        }
                        fVar3 = fVar4;
                    }
                }
                for (int i15 = 0; i15 < i13; i15++) {
                    f fVar5 = this.N0[i15];
                    if (fVar5 != null && fVar5.X != 8) {
                        d dVar2 = fVar5.f11719z;
                        if (i15 == 0) {
                            fVar5.e(dVar2, this.f11719z, this.f11747i0);
                            fVar5.f11693a0 = this.f11755u0;
                            fVar5.V = this.A0;
                        }
                        if (i15 == i13 - 1) {
                            fVar5.e(fVar5.B, this.B, this.f11748j0);
                        }
                        if (i15 > 0) {
                            fVar5.e(dVar2, fVar3.B, this.G0);
                            fVar3.e(fVar3.B, dVar2, 0);
                        }
                        fVar3 = fVar5;
                    }
                }
                for (int i16 = 0; i16 < i12; i16++) {
                    for (int i17 = 0; i17 < i13; i17++) {
                        int i18 = (i17 * i12) + i16;
                        if (this.L0 == 1) {
                            i18 = (i16 * i13) + i17;
                        }
                        f[] fVarArr = this.Q0;
                        if (i18 < fVarArr.length && (fVar = fVarArr[i18]) != null && fVar.X != 8) {
                            f fVar6 = this.O0[i16];
                            f fVar7 = this.N0[i17];
                            if (fVar != fVar6) {
                                fVar.e(fVar.f11718y, fVar6.f11718y, 0);
                                fVar.e(fVar.A, fVar6.A, 0);
                            }
                            if (fVar != fVar7) {
                                fVar.e(fVar.f11719z, fVar7.f11719z, 0);
                                fVar.e(fVar.B, fVar7.B, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((h) arrayList.get(0)).b(0, z10, true);
        }
        this.f11752o0 = false;
    }

    @Override // n.l, n.f
    public final void f(f fVar, HashMap map) {
        super.f(fVar, map);
        i iVar = (i) fVar;
        this.t0 = iVar.t0;
        this.f11755u0 = iVar.f11755u0;
        this.v0 = iVar.v0;
        this.w0 = iVar.w0;
        this.f11756x0 = iVar.f11756x0;
        this.y0 = iVar.y0;
        this.f11757z0 = iVar.f11757z0;
        this.A0 = iVar.A0;
        this.B0 = iVar.B0;
        this.C0 = iVar.C0;
        this.D0 = iVar.D0;
        this.E0 = iVar.E0;
        this.F0 = iVar.F0;
        this.G0 = iVar.G0;
        this.H0 = iVar.H0;
        this.I0 = iVar.I0;
        this.J0 = iVar.J0;
        this.K0 = iVar.K0;
        this.L0 = iVar.L0;
    }
}
