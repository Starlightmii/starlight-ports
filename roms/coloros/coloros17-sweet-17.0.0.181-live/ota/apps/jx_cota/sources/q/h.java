package q;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8339a = new b();

    public static boolean a(p.e eVar) {
        p.d[] dVarArr = eVar.U;
        p.d dVar = dVarArr[0];
        p.d dVar2 = dVarArr[1];
        p.e eVar2 = eVar.V;
        p.f fVar = eVar2 != null ? (p.f) eVar2 : null;
        p.d dVar3 = p.d.f8017a;
        if (fVar != null) {
            p.d dVar4 = fVar.U[0];
        }
        if (fVar != null) {
            p.d dVar5 = fVar.U[1];
        }
        p.d dVar6 = p.d.f8019c;
        p.d dVar7 = p.d.f8018b;
        boolean z10 = dVar == dVar3 || eVar.B() || dVar == dVar7 || (dVar == dVar6 && eVar.f8052r == 0 && eVar.Y == 0.0f && eVar.u(0)) || (dVar == dVar6 && eVar.f8052r == 1 && eVar.v(0, eVar.r()));
        boolean z11 = dVar2 == dVar3 || eVar.C() || dVar2 == dVar7 || (dVar2 == dVar6 && eVar.f8054s == 0 && eVar.Y == 0.0f && eVar.u(1)) || (dVar2 == dVar6 && eVar.f8054s == 1 && eVar.v(1, eVar.l()));
        return (eVar.Y > 0.0f && (z10 || z11)) || (z10 && z11);
    }

    public static n b(p.e eVar, int i7, ArrayList arrayList, n nVar) {
        int i10;
        int i11 = i7 == 0 ? eVar.f8055s0 : eVar.f8057t0;
        if (i11 != -1 && (nVar == null || i11 != nVar.f8347b)) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                n nVar2 = (n) arrayList.get(i12);
                if (nVar2.f8347b == i11) {
                    if (nVar != null) {
                        nVar.c(i7, nVar2);
                        arrayList.remove(nVar);
                    }
                    nVar = nVar2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return nVar;
        }
        if (nVar == null) {
            if (eVar instanceof p.j) {
                p.j jVar = (p.j) eVar;
                int i13 = 0;
                while (true) {
                    if (i13 >= jVar.f8098v0) {
                        i10 = -1;
                        break;
                    }
                    p.e eVar2 = jVar.f8097u0[i13];
                    if ((i7 == 0 && (i10 = eVar2.f8055s0) != -1) || (i7 == 1 && (i10 = eVar2.f8057t0) != -1)) {
                        break;
                    }
                    i13++;
                }
                if (i10 != -1) {
                    for (int i14 = 0; i14 < arrayList.size(); i14++) {
                        n nVar3 = (n) arrayList.get(i14);
                        if (nVar3.f8347b == i10) {
                            nVar = nVar3;
                            break;
                        }
                    }
                }
            }
            if (nVar == null) {
                nVar = new n();
                nVar.f8346a = new ArrayList();
                nVar.d = null;
                nVar.f8349e = -1;
                int i15 = n.f8345f;
                n.f8345f = i15 + 1;
                nVar.f8347b = i15;
                nVar.f8348c = i7;
            }
            arrayList.add(nVar);
        }
        ArrayList arrayList2 = nVar.f8346a;
        if (arrayList2.contains(eVar)) {
            return nVar;
        }
        arrayList2.add(eVar);
        if (eVar instanceof p.i) {
            p.i iVar = (p.i) eVar;
            iVar.f8094x0.c(iVar.f8095y0 == 0 ? 1 : 0, arrayList, nVar);
        }
        int i16 = nVar.f8347b;
        if (i7 == 0) {
            eVar.f8055s0 = i16;
            eVar.J.c(i7, arrayList, nVar);
            eVar.L.c(i7, arrayList, nVar);
        } else {
            eVar.f8057t0 = i16;
            eVar.K.c(i7, arrayList, nVar);
            eVar.N.c(i7, arrayList, nVar);
            eVar.M.c(i7, arrayList, nVar);
        }
        eVar.Q.c(i7, arrayList, nVar);
        return nVar;
    }

    public static void c(int i7, androidx.constraintlayout.widget.d dVar, p.e eVar, boolean z10) {
        p.c cVar;
        p.c cVar2;
        char c5;
        p.c cVar3;
        p.c cVar4;
        if (eVar.f8042m) {
            return;
        }
        if (!(eVar instanceof p.f) && eVar.A() && a(eVar)) {
            p.f.W(eVar, dVar, new b());
        }
        p.c cVarJ = eVar.j(2);
        p.c cVarJ2 = eVar.j(4);
        int iD = cVarJ.d();
        int iD2 = cVarJ2.d();
        HashSet<p.c> hashSet = cVarJ.f8009a;
        p.d dVar2 = p.d.f8019c;
        if (hashSet != null && cVarJ.f8011c) {
            for (p.c cVar5 : hashSet) {
                p.e eVar2 = cVar5.d;
                int i10 = i7 + 1;
                boolean zA = a(eVar2);
                if (eVar2.A() && zA) {
                    c5 = 0;
                    p.f.W(eVar2, dVar, new b());
                } else {
                    c5 = 0;
                }
                p.c cVar6 = eVar2.J;
                p.c cVar7 = eVar2.L;
                char c10 = ((cVar5 == cVar6 && (cVar4 = cVar7.f8013f) != null && cVar4.f8011c) || (cVar5 == cVar7 && (cVar3 = cVar6.f8013f) != null && cVar3.f8011c)) ? (char) 1 : c5;
                p.d dVar3 = eVar2.U[c5];
                if (dVar3 != dVar2 || zA) {
                    if (!eVar2.A()) {
                        if (cVar5 == cVar6 && cVar7.f8013f == null) {
                            int iE = cVar6.e() + iD;
                            eVar2.K(iE, eVar2.r() + iE);
                            c(i10, dVar, eVar2, z10);
                        } else if (cVar5 == cVar7 && cVar6.f8013f == null) {
                            int iE2 = iD - cVar7.e();
                            eVar2.K(iE2 - eVar2.r(), iE2);
                            c(i10, dVar, eVar2, z10);
                        } else if (c10 != 0 && !eVar2.y()) {
                            d(i10, dVar, eVar2, z10);
                        }
                    }
                } else if (dVar3 == dVar2 && eVar2.f8059v >= 0 && eVar2.f8058u >= 0 && (eVar2.f8036i0 == 8 || (eVar2.f8052r == 0 && eVar2.Y == 0.0f))) {
                    if (!eVar2.y() && !eVar2.G && c10 != 0 && !eVar2.y()) {
                        e(i10, eVar, dVar, eVar2, z10);
                    }
                }
            }
        }
        if (eVar instanceof p.i) {
            return;
        }
        HashSet<p.c> hashSet2 = cVarJ2.f8009a;
        if (hashSet2 != null && cVarJ2.f8011c) {
            for (p.c cVar8 : hashSet2) {
                p.e eVar3 = cVar8.d;
                int i11 = i7 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.A() && zA2) {
                    p.f.W(eVar3, dVar, new b());
                }
                p.c cVar9 = eVar3.J;
                p.c cVar10 = eVar3.L;
                boolean z11 = (cVar8 == cVar9 && (cVar2 = cVar10.f8013f) != null && cVar2.f8011c) || (cVar8 == cVar10 && (cVar = cVar9.f8013f) != null && cVar.f8011c);
                p.d dVar4 = eVar3.U[0];
                if (dVar4 != dVar2 || zA2) {
                    if (!eVar3.A()) {
                        if (cVar8 == cVar9 && cVar10.f8013f == null) {
                            int iE3 = cVar9.e() + iD2;
                            eVar3.K(iE3, eVar3.r() + iE3);
                            c(i11, dVar, eVar3, z10);
                        } else if (cVar8 == cVar10 && cVar9.f8013f == null) {
                            int iE4 = iD2 - cVar10.e();
                            eVar3.K(iE4 - eVar3.r(), iE4);
                            c(i11, dVar, eVar3, z10);
                        } else if (z11 && !eVar3.y()) {
                            d(i11, dVar, eVar3, z10);
                        }
                    }
                } else if (dVar4 == dVar2 && eVar3.f8059v >= 0 && eVar3.f8058u >= 0) {
                    if (eVar3.f8036i0 == 8 || (eVar3.f8052r == 0 && eVar3.Y == 0.0f)) {
                        if (!eVar3.y() && !eVar3.G && z11 && !eVar3.y()) {
                            e(i11, eVar, dVar, eVar3, z10);
                        }
                    }
                }
            }
        }
        eVar.f8042m = true;
    }

    public static void d(int i7, androidx.constraintlayout.widget.d dVar, p.e eVar, boolean z10) {
        float f2 = eVar.f8030f0;
        p.c cVar = eVar.J;
        int iD = cVar.f8013f.d();
        p.c cVar2 = eVar.L;
        int iD2 = cVar2.f8013f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iR = eVar.r();
        int i10 = (iD2 - iD) - iR;
        if (iD > iD2) {
            i10 = (iD - iD2) - iR;
        }
        int i11 = ((int) (i10 > 0 ? (f2 * i10) + 0.5f : f2 * i10)) + iD;
        int i12 = i11 + iR;
        if (iD > iD2) {
            i12 = i11 - iR;
        }
        eVar.K(i11, i12);
        c(i7 + 1, dVar, eVar, z10);
    }

    public static void e(int i7, p.e eVar, androidx.constraintlayout.widget.d dVar, p.e eVar2, boolean z10) {
        float f2 = eVar2.f8030f0;
        p.c cVar = eVar2.J;
        int iE = cVar.e() + cVar.f8013f.d();
        p.c cVar2 = eVar2.L;
        int iD = cVar2.f8013f.d() - cVar2.e();
        if (iD >= iE) {
            int iR = eVar2.r();
            if (eVar2.f8036i0 != 8) {
                int i10 = eVar2.f8052r;
                if (i10 == 2) {
                    iR = (int) (eVar2.f8030f0 * 0.5f * (eVar instanceof p.f ? eVar.r() : eVar.V.r()));
                } else if (i10 == 0) {
                    iR = iD - iE;
                }
                iR = Math.max(eVar2.f8058u, iR);
                int i11 = eVar2.f8059v;
                if (i11 > 0) {
                    iR = Math.min(i11, iR);
                }
            }
            int i12 = iE + ((int) ((f2 * ((iD - iE) - iR)) + 0.5f));
            eVar2.K(i12, iR + i12);
            c(i7 + 1, dVar, eVar2, z10);
        }
    }

    public static void f(int i7, androidx.constraintlayout.widget.d dVar, p.e eVar) {
        float f2 = eVar.f8032g0;
        p.c cVar = eVar.K;
        int iD = cVar.f8013f.d();
        p.c cVar2 = eVar.M;
        int iD2 = cVar2.f8013f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iL = eVar.l();
        int i10 = (iD2 - iD) - iL;
        if (iD > iD2) {
            i10 = (iD - iD2) - iL;
        }
        int i11 = (int) (i10 > 0 ? (f2 * i10) + 0.5f : f2 * i10);
        int i12 = iD + i11;
        int i13 = i12 + iL;
        if (iD > iD2) {
            i12 = iD - i11;
            i13 = i12 - iL;
        }
        eVar.L(i12, i13);
        i(i7 + 1, dVar, eVar);
    }

    public static void g(int i7, p.e eVar, androidx.constraintlayout.widget.d dVar, p.e eVar2) {
        float f2 = eVar2.f8032g0;
        p.c cVar = eVar2.K;
        int iE = cVar.e() + cVar.f8013f.d();
        p.c cVar2 = eVar2.M;
        int iD = cVar2.f8013f.d() - cVar2.e();
        if (iD >= iE) {
            int iL = eVar2.l();
            if (eVar2.f8036i0 != 8) {
                int i10 = eVar2.f8054s;
                if (i10 == 2) {
                    iL = (int) (f2 * 0.5f * (eVar instanceof p.f ? eVar.l() : eVar.V.l()));
                } else if (i10 == 0) {
                    iL = iD - iE;
                }
                iL = Math.max(eVar2.f8061x, iL);
                int i11 = eVar2.f8062y;
                if (i11 > 0) {
                    iL = Math.min(i11, iL);
                }
            }
            int i12 = iE + ((int) ((f2 * ((iD - iE) - iL)) + 0.5f));
            eVar2.L(i12, iL + i12);
            i(i7 + 1, dVar, eVar2);
        }
    }

    public static boolean h(p.d dVar, p.d dVar2, p.d dVar3, p.d dVar4) {
        p.d dVar5 = p.d.f8017a;
        p.d dVar6 = p.d.d;
        p.d dVar7 = p.d.f8018b;
        return (dVar3 == dVar5 || dVar3 == dVar7 || (dVar3 == dVar6 && dVar != dVar7)) || (dVar4 == dVar5 || dVar4 == dVar7 || (dVar4 == dVar6 && dVar2 != dVar7));
    }

    public static void i(int i7, androidx.constraintlayout.widget.d dVar, p.e eVar) {
        boolean z10;
        p.c cVar;
        p.c cVar2;
        p.c cVar3;
        p.c cVar4;
        if (eVar.f8044n) {
            return;
        }
        if (!(eVar instanceof p.f) && eVar.A() && a(eVar)) {
            p.f.W(eVar, dVar, new b());
        }
        p.c cVarJ = eVar.j(3);
        p.c cVarJ2 = eVar.j(5);
        int iD = cVarJ.d();
        int iD2 = cVarJ2.d();
        HashSet<p.c> hashSet = cVarJ.f8009a;
        p.d dVar2 = p.d.f8019c;
        if (hashSet != null && cVarJ.f8011c) {
            for (p.c cVar5 : hashSet) {
                p.e eVar2 = cVar5.d;
                int i10 = i7 + 1;
                boolean zA = a(eVar2);
                if (eVar2.A() && zA) {
                    p.f.W(eVar2, dVar, new b());
                }
                p.c cVar6 = eVar2.K;
                p.c cVar7 = eVar2.M;
                boolean z11 = (cVar5 == cVar6 && (cVar4 = cVar7.f8013f) != null && cVar4.f8011c) || (cVar5 == cVar7 && (cVar3 = cVar6.f8013f) != null && cVar3.f8011c);
                p.d dVar3 = eVar2.U[1];
                if (dVar3 != dVar2 || zA) {
                    if (!eVar2.A()) {
                        if (cVar5 == cVar6 && cVar7.f8013f == null) {
                            int iE = cVar6.e() + iD;
                            eVar2.L(iE, eVar2.l() + iE);
                            i(i10, dVar, eVar2);
                        } else if (cVar5 == cVar7 && cVar6.f8013f == null) {
                            int iE2 = iD - cVar7.e();
                            eVar2.L(iE2 - eVar2.l(), iE2);
                            i(i10, dVar, eVar2);
                        } else if (z11 && !eVar2.z()) {
                            f(i10, dVar, eVar2);
                        }
                    }
                } else if (dVar3 == dVar2 && eVar2.f8062y >= 0 && eVar2.f8061x >= 0 && (eVar2.f8036i0 == 8 || (eVar2.f8054s == 0 && eVar2.Y == 0.0f))) {
                    if (!eVar2.z() && !eVar2.G && z11 && !eVar2.z()) {
                        g(i10, eVar, dVar, eVar2);
                    }
                }
            }
        }
        boolean z12 = true;
        z12 = true;
        z12 = true;
        if (eVar instanceof p.i) {
            return;
        }
        HashSet<p.c> hashSet2 = cVarJ2.f8009a;
        if (hashSet2 != null && cVarJ2.f8011c) {
            for (p.c cVar8 : hashSet2) {
                p.e eVar3 = cVar8.d;
                int i11 = i7 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.A() && zA2) {
                    p.f.W(eVar3, dVar, new b());
                }
                p.c cVar9 = eVar3.K;
                p.c cVar10 = eVar3.M;
                boolean z13 = (cVar8 == cVar9 && (cVar2 = cVar10.f8013f) != null && cVar2.f8011c) || (cVar8 == cVar10 && (cVar = cVar9.f8013f) != null && cVar.f8011c);
                p.d dVar4 = eVar3.U[1];
                if (dVar4 != dVar2 || zA2) {
                    if (!eVar3.A()) {
                        if (cVar8 == cVar9 && cVar10.f8013f == null) {
                            int iE3 = cVar9.e() + iD2;
                            eVar3.L(iE3, eVar3.l() + iE3);
                            i(i11, dVar, eVar3);
                        } else if (cVar8 == cVar10 && cVar9.f8013f == null) {
                            int iE4 = iD2 - cVar10.e();
                            eVar3.L(iE4 - eVar3.l(), iE4);
                            i(i11, dVar, eVar3);
                        } else if (z13 && !eVar3.z()) {
                            f(i11, dVar, eVar3);
                        }
                    }
                } else if (dVar4 == dVar2 && eVar3.f8062y >= 0 && eVar3.f8061x >= 0 && (eVar3.f8036i0 == 8 || (eVar3.f8054s == 0 && eVar3.Y == 0.0f))) {
                    if (!eVar3.z() && !eVar3.G && z13 && !eVar3.z()) {
                        g(i11, eVar, dVar, eVar3);
                    }
                }
            }
        }
        p.c cVarJ3 = eVar.j(6);
        if (cVarJ3.f8009a != null && cVarJ3.f8011c) {
            int iD3 = cVarJ3.d();
            for (p.c cVar11 : cVarJ3.f8009a) {
                p.e eVar4 = cVar11.d;
                int i12 = i7 + 1;
                boolean zA3 = a(eVar4);
                if (eVar4.A() && zA3) {
                    p.f.W(eVar4, dVar, new b());
                }
                if (eVar4.U[z12 ? 1 : 0] != dVar2 || zA3) {
                    if (!eVar4.A()) {
                        p.c cVar12 = eVar4.N;
                        if (cVar11 == cVar12) {
                            int iE5 = cVar11.e() + iD3;
                            if (eVar4.E) {
                                int i13 = iE5 - eVar4.f8026c0;
                                int i14 = eVar4.X + i13;
                                eVar4.f8024b0 = i13;
                                eVar4.K.l(i13);
                                eVar4.M.l(i14);
                                cVar12.l(iE5);
                                z10 = z12 ? 1 : 0;
                                eVar4.f8040l = z10;
                            } else {
                                z10 = z12 ? 1 : 0;
                            }
                            i(i12, dVar, eVar4);
                        }
                        z12 = z10;
                    }
                }
                z10 = z12 ? 1 : 0;
                z12 = z10;
            }
        }
        eVar.f8044n = z12;
    }
}
