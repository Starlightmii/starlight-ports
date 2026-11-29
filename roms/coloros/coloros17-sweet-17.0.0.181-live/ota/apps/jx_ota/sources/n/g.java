package n;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.analyzer.n;
import androidx.constraintlayout.solver.widgets.analyzer.p;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ArrayList f11720g0 = new ArrayList();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final sd.a f11721h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.e f11722i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public androidx.constraintlayout.widget.f f11723j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f11724k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final m.e f11725l0;
    public int m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f11726n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f11727o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f11728p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public b[] f11729q0;
    public b[] r0;
    public int s0;
    public boolean t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f11730u0;

    public g() {
        sd.a aVar = new sd.a();
        aVar.f13067a = new ArrayList();
        aVar.f13068b = new androidx.constraintlayout.solver.widgets.analyzer.b();
        aVar.c = this;
        this.f11721h0 = aVar;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = new androidx.constraintlayout.solver.widgets.analyzer.e();
        eVar.f1151b = true;
        eVar.c = true;
        eVar.f1152e = new ArrayList();
        new ArrayList();
        eVar.f1153f = null;
        eVar.f1154g = new androidx.constraintlayout.solver.widgets.analyzer.b();
        eVar.f1155h = new ArrayList();
        eVar.f1150a = this;
        eVar.d = this;
        this.f11722i0 = eVar;
        this.f11723j0 = null;
        this.f11724k0 = false;
        this.f11725l0 = new m.e();
        this.f11727o0 = 0;
        this.f11728p0 = 0;
        this.f11729q0 = new b[4];
        this.r0 = new b[4];
        this.s0 = 263;
        this.t0 = false;
        this.f11730u0 = false;
    }

    @Override // n.f
    public final void A(boolean z10, boolean z11) {
        super.A(z10, z11);
        int size = this.f11720g0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((f) this.f11720g0.get(i9)).A(z10, z11);
        }
    }

    public final void C(f fVar, int i9) {
        if (i9 == 0) {
            int i10 = this.f11727o0 + 1;
            b[] bVarArr = this.r0;
            if (i10 >= bVarArr.length) {
                this.r0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.r0;
            int i11 = this.f11727o0;
            bVarArr2[i11] = new b(fVar, 0, this.f11724k0);
            this.f11727o0 = i11 + 1;
            return;
        }
        if (i9 == 1) {
            int i12 = this.f11728p0 + 1;
            b[] bVarArr3 = this.f11729q0;
            if (i12 >= bVarArr3.length) {
                this.f11729q0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f11729q0;
            int i13 = this.f11728p0;
            bVarArr4[i13] = new b(fVar, 1, this.f11724k0);
            this.f11728p0 = i13 + 1;
        }
    }

    public final void D(m.e eVar) {
        a(eVar);
        int size = this.f11720g0.size();
        boolean z10 = false;
        for (int i9 = 0; i9 < size; i9++) {
            f fVar = (f) this.f11720g0.get(i9);
            boolean[] zArr = fVar.I;
            zArr[0] = false;
            zArr[1] = false;
            if (fVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i10 = 0; i10 < size; i10++) {
                f fVar2 = (f) this.f11720g0.get(i10);
                if (fVar2 instanceof a) {
                    a aVar = (a) fVar2;
                    for (int i11 = 0; i11 < aVar.f11765h0; i11++) {
                        f fVar3 = aVar.f11764g0[i11];
                        int i12 = aVar.f11666i0;
                        if (i12 == 0 || i12 == 1) {
                            fVar3.I[0] = true;
                        } else if (i12 == 2 || i12 == 3) {
                            fVar3.I[1] = true;
                        }
                    }
                }
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            f fVar4 = (f) this.f11720g0.get(i13);
            fVar4.getClass();
            if ((fVar4 instanceof i) || (fVar4 instanceof k)) {
                fVar4.a(eVar);
            }
        }
        for (int i14 = 0; i14 < size; i14++) {
            f fVar5 = (f) this.f11720g0.get(i14);
            if (fVar5 instanceof g) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar5.J;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                    fVar5.x(ConstraintWidget$DimensionBehaviour.FIXED);
                }
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                    fVar5.y(ConstraintWidget$DimensionBehaviour.FIXED);
                }
                fVar5.a(eVar);
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                    fVar5.x(constraintWidget$DimensionBehaviour);
                }
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                    fVar5.y(constraintWidget$DimensionBehaviour2);
                }
            } else {
                fVar5.f11702h = -1;
                fVar5.f11703i = -1;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.J[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour5 && fVar5.J[0] == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                    d dVar = fVar5.f11718y;
                    int i15 = dVar.f11687e;
                    int iM = m();
                    d dVar2 = fVar5.A;
                    int i16 = iM - dVar2.f11687e;
                    dVar.f11689g = eVar.j(dVar);
                    dVar2.f11689g = eVar.j(dVar2);
                    eVar.d(dVar.f11689g, i15);
                    eVar.d(dVar2.f11689g, i16);
                    fVar5.f11702h = 2;
                    fVar5.P = i15;
                    int i17 = i16 - i15;
                    fVar5.L = i17;
                    int i18 = fVar5.S;
                    if (i17 < i18) {
                        fVar5.L = i18;
                    }
                }
                if (this.J[1] != constraintWidget$DimensionBehaviour5 && fVar5.J[1] == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                    d dVar3 = fVar5.f11719z;
                    int i19 = dVar3.f11687e;
                    int iJ = j();
                    d dVar4 = fVar5.B;
                    int i20 = iJ - dVar4.f11687e;
                    dVar3.f11689g = eVar.j(dVar3);
                    dVar4.f11689g = eVar.j(dVar4);
                    eVar.d(dVar3.f11689g, i19);
                    eVar.d(dVar4.f11689g, i20);
                    if (fVar5.R > 0 || fVar5.X == 8) {
                        d dVar5 = fVar5.C;
                        m.i iVarJ = eVar.j(dVar5);
                        dVar5.f11689g = iVarJ;
                        eVar.d(iVarJ, fVar5.R + i19);
                    }
                    fVar5.f11703i = 2;
                    fVar5.Q = i19;
                    int i21 = i20 - i19;
                    fVar5.M = i21;
                    int i22 = fVar5.T;
                    if (i21 < i22) {
                        fVar5.M = i22;
                    }
                }
                if (!(fVar5 instanceof i) && !(fVar5 instanceof k)) {
                    fVar5.a(eVar);
                }
            }
        }
        if (this.f11727o0 > 0) {
            m.a(this, eVar, 0);
        }
        if (this.f11728p0 > 0) {
            m.a(this, eVar, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    public final boolean E(int i9, boolean z10) {
        boolean z11;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = this.f11722i0;
        g gVar = eVar.f1150a;
        boolean z12 = false;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI = gVar.i(0);
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI2 = gVar.i(1);
        int iN = gVar.n();
        int iO = gVar.o();
        ArrayList<p> arrayList = eVar.f1152e;
        n nVar = gVar.f11697e;
        androidx.constraintlayout.solver.widgets.analyzer.k kVar = gVar.d;
        if (z10 && (constraintWidget$DimensionBehaviourI == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour)) {
            for (p pVar : arrayList) {
                if (pVar.f1178f == i9 && !pVar.k()) {
                    z10 = false;
                    break;
                }
            }
            if (i9 == 0) {
                if (z10 && constraintWidget$DimensionBehaviourI == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                    gVar.x(ConstraintWidget$DimensionBehaviour.FIXED);
                    gVar.z(eVar.d(gVar, 0));
                    kVar.f1177e.d(gVar.m());
                }
            } else if (z10 && constraintWidget$DimensionBehaviourI2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                gVar.y(ConstraintWidget$DimensionBehaviour.FIXED);
                gVar.w(eVar.d(gVar, 1));
                nVar.f1177e.d(gVar.j());
            }
        }
        if (i9 == 0) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = gVar.J[0];
            if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iM = gVar.m() + iN;
                kVar.f1181i.d(iM);
                kVar.f1177e.d(iM - iN);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = gVar.J[1];
            if (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iJ = gVar.j() + iO;
                nVar.f1181i.d(iJ);
                nVar.f1177e.d(iJ - iO);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        eVar.g();
        for (p pVar2 : arrayList) {
            if (pVar2.f1178f == i9 && (pVar2.f1176b != gVar || pVar2.f1179g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : arrayList) {
            if (pVar3.f1178f == i9 && (z11 || pVar3.f1176b != gVar)) {
                if (!pVar3.f1180h.f1163j || !pVar3.f1181i.f1163j || (!(pVar3 instanceof androidx.constraintlayout.solver.widgets.analyzer.c) && !pVar3.f1177e.f1163j)) {
                    gVar.x(constraintWidget$DimensionBehaviourI);
                    gVar.y(constraintWidget$DimensionBehaviourI2);
                    return z12;
                }
            }
        }
        z12 = true;
        gVar.x(constraintWidget$DimensionBehaviourI);
        gVar.y(constraintWidget$DimensionBehaviourI2);
        return z12;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f6 A[PHI: r0 r2
      0x01f6: PHI (r0v21 ??) = (r0v20 ??), (r0v23 ??), (r0v23 ??), (r0v23 ??) binds: [B:89:0x01ba, B:97:0x01de, B:98:0x01e0, B:100:0x01e6] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r2v12 boolean) = (r2v11 boolean), (r2v14 boolean), (r2v14 boolean), (r2v14 boolean) binds: [B:89:0x01ba, B:97:0x01de, B:98:0x01e0, B:100:0x01e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v13 */
    public final void F() {
        ?? r12;
        ?? r13;
        boolean z10;
        ?? r6;
        boolean z11;
        ?? r0;
        ?? r14;
        boolean z12;
        int i9 = 0;
        this.P = 0;
        this.Q = 0;
        int iMax = Math.max(0, m());
        int iMax2 = Math.max(0, j());
        this.t0 = false;
        this.f11730u0 = false;
        int i10 = this.s0;
        boolean z13 = true;
        boolean z14 = ((i10 & 64) == 64) || (i10 & 128) == 128;
        m.e eVar = this.f11725l0;
        eVar.getClass();
        eVar.f11484f = false;
        if (this.s0 != 0 && z14) {
            eVar.f11484f = true;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[1];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
        ArrayList arrayList = this.f11720g0;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        boolean z15 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3;
        this.f11727o0 = 0;
        this.f11728p0 = 0;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = (f) this.f11720g0.get(i11);
            if (fVar instanceof g) {
                ((g) fVar).F();
            }
        }
        int i12 = 0;
        boolean z16 = false;
        ?? r15 = 1;
        while (r15 != 0) {
            int i13 = i12 + 1;
            try {
                eVar.r();
                this.f11727o0 = i9;
                this.f11728p0 = i9;
                g(eVar);
                for (int i14 = i9; i14 < size; i14++) {
                    ((f) this.f11720g0.get(i14)).g(eVar);
                }
                D(eVar);
                try {
                    m.h hVar = eVar.f11482b;
                    if (eVar.f11484f) {
                        int i15 = i9;
                        while (true) {
                            if (i15 >= eVar.f11487i) {
                                for (int i16 = i9; i16 < eVar.f11487i; i16++) {
                                    m.c cVar = eVar.f11483e[i16];
                                    cVar.f11476a.f11501e = cVar.f11477b;
                                }
                                break;
                            }
                            if (!eVar.f11483e[i15].f11478e) {
                                eVar.o(hVar);
                                break;
                            }
                            i15++;
                        }
                    } else {
                        eVar.o(hVar);
                    }
                    r13 = z13;
                } catch (Exception e3) {
                    e = e3;
                    r12 = z13;
                    e.printStackTrace();
                    System.out.println("EXCEPTION : " + e);
                    r13 = r12;
                }
            } catch (Exception e10) {
                e = e10;
                r12 = r15;
            }
            boolean[] zArr = m.f11766a;
            if (r13 != 0) {
                zArr[2] = false;
                B(eVar);
                int size2 = this.f11720g0.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    ((f) this.f11720g0.get(i17)).B(eVar);
                }
            } else {
                B(eVar);
                for (int i18 = 0; i18 < size; i18++) {
                    ((f) this.f11720g0.get(i18)).B(eVar);
                }
            }
            if (z15 && i13 < 8 && zArr[2]) {
                int iMax3 = 0;
                int iMax4 = 0;
                for (int i19 = 0; i19 < size; i19++) {
                    f fVar2 = (f) this.f11720g0.get(i19);
                    iMax3 = Math.max(iMax3, fVar2.m() + fVar2.P);
                    iMax4 = Math.max(iMax4, fVar2.j() + fVar2.Q);
                }
                int iMax5 = Math.max(this.S, iMax3);
                int iMax6 = Math.max(this.T, iMax4);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour4 || m() >= iMax5) {
                    z10 = false;
                    z16 = z16;
                } else {
                    z(iMax5);
                    this.J[0] = constraintWidget$DimensionBehaviour4;
                    z10 = true;
                    z16 = true;
                }
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4 && j() < iMax6) {
                    w(iMax6);
                    this.J[1] = constraintWidget$DimensionBehaviour4;
                    z10 = true;
                    z16 = true;
                }
            } else {
                z10 = false;
            }
            int iMax7 = Math.max(this.S, m());
            boolean z17 = z10;
            boolean z18 = z16;
            if (iMax7 > m()) {
                z(iMax7);
                this.J[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                z17 = true;
                z18 = true;
            }
            int iMax8 = Math.max(this.T, j());
            if (iMax8 > j()) {
                w(iMax8);
                r6 = 1;
                this.J[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                r0 = 1;
                z11 = true;
            } else {
                r6 = 1;
                z11 = z18;
            }
            if (z11) {
                r0 = z17;
                r14 = r0;
                z12 = z11;
            } else {
                r0 = z17;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = this.J[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6 && iMax > 0) {
                    r0 = r0;
                    z11 = z11;
                    if (m() > iMax) {
                        this.t0 = r6;
                        this.J[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                        z(iMax);
                        ?? r1 = r6;
                        z11 = r1 == true ? 1 : 0;
                        r0 = r1;
                    }
                }
                r0 = r0;
                r0 = r0;
                z11 = z11;
                z11 = z11;
                if (this.J[r6] != constraintWidget$DimensionBehaviour6 || iMax2 <= 0 || j() <= iMax2) {
                    r0 = z17;
                    r14 = r0;
                    z12 = z11;
                } else {
                    this.f11730u0 = r6;
                    this.J[r6] = ConstraintWidget$DimensionBehaviour.FIXED;
                    w(iMax2);
                    r14 = 1;
                    z12 = true;
                }
            }
            i12 = i13;
            i9 = 0;
            z13 = true;
            r15 = r14;
            z16 = z12;
        }
        this.f11720g0 = arrayList;
        if (z16) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.J;
            constraintWidget$DimensionBehaviourArr2[0] = constraintWidget$DimensionBehaviour2;
            constraintWidget$DimensionBehaviourArr2[1] = constraintWidget$DimensionBehaviour;
        }
        v(eVar.f11489k);
    }

    public final void G() {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ArrayList arrayList = (ArrayList) this.f11721h0.f13067a;
        arrayList.clear();
        int size = this.f11720g0.size();
        for (int i9 = 0; i9 < size; i9++) {
            f fVar = (f) this.f11720g0.get(i9);
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar.J;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_PARENT) || (constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1]) == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                arrayList.add(fVar);
            }
        }
        this.f11722i0.f1151b = true;
    }

    @Override // n.f
    public final void t() {
        this.f11725l0.r();
        this.m0 = 0;
        this.f11726n0 = 0;
        this.f11720g0.clear();
        super.t();
    }

    @Override // n.f
    public final void v(jc.i iVar) {
        super.v(iVar);
        int size = this.f11720g0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((f) this.f11720g0.get(i9)).v(iVar);
        }
    }
}
