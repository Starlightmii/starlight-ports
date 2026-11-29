package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n.g f1150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1151b;
    public boolean c;
    public n.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f1152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.constraintlayout.widget.f f1153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f1154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1155h;

    public final void a(f fVar, int i9, ArrayList arrayList, l lVar) {
        p pVar = fVar.d;
        if (pVar.c == null) {
            n.g gVar = this.f1150a;
            if (pVar == gVar.d || pVar == gVar.f11697e) {
                return;
            }
            if (lVar == null) {
                lVar = new l();
                lVar.f1169a = null;
                lVar.f1170b = new ArrayList();
                lVar.f1169a = pVar;
                arrayList.add(lVar);
            }
            pVar.c = lVar;
            lVar.f1170b.add(pVar);
            f fVar2 = pVar.f1180h;
            for (d dVar : fVar2.f1164k) {
                if (dVar instanceof f) {
                    a((f) dVar, i9, arrayList, lVar);
                }
            }
            f fVar3 = pVar.f1181i;
            for (d dVar2 : fVar3.f1164k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i9, arrayList, lVar);
                }
            }
            if (i9 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f1172k.f1164k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i9, arrayList, lVar);
                    }
                }
            }
            Iterator it = fVar2.f1165l.iterator();
            while (it.hasNext()) {
                a((f) it.next(), i9, arrayList, lVar);
            }
            Iterator it2 = fVar3.f1165l.iterator();
            while (it2.hasNext()) {
                a((f) it2.next(), i9, arrayList, lVar);
            }
            if (i9 == 1 && (pVar instanceof n)) {
                Iterator it3 = ((n) pVar).f1172k.f1165l.iterator();
                while (it3.hasNext()) {
                    a((f) it3.next(), i9, arrayList, lVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:128:0x0277 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x02c7  */
    public final void b(n.g gVar) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        int iJ;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        k kVar;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7;
        Iterator it = gVar.f11720g0.iterator();
        while (it.hasNext()) {
            n.f fVar = (n.f) it.next();
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = fVar.J;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviourArr2[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviourArr2[1];
            if (fVar.X == 8) {
                fVar.f11692a = true;
            } else {
                float f3 = fVar.f11709o;
                if (f3 < 1.0f && constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    fVar.f11704j = 2;
                }
                float f10 = fVar.f11712r;
                if (f10 < 1.0f && constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    fVar.f11705k = 2;
                }
                if (fVar.N > 0.0f) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour10 && (constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        fVar.f11704j = 3;
                    } else if (constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour10 && (constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        fVar.f11705k = 3;
                    } else if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour10 && constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour10) {
                        if (fVar.f11704j == 0) {
                            fVar.f11704j = 3;
                        }
                        if (fVar.f11705k == 0) {
                            fVar.f11705k = 3;
                        }
                    }
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                n.d dVar = fVar.A;
                n.d dVar2 = fVar.f11718y;
                if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour11 && fVar.f11704j == 1 && (dVar2.d == null || dVar.d == null)) {
                    constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                n.d dVar3 = fVar.B;
                n.d dVar4 = fVar.f11719z;
                if (constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour11 && fVar.f11705k == 1 && (dVar4.d == null || dVar3.d == null)) {
                    constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = constraintWidget$DimensionBehaviour9;
                k kVar2 = fVar.d;
                kVar2.d = constraintWidget$DimensionBehaviour8;
                int i9 = fVar.f11704j;
                kVar2.f1175a = i9;
                n nVar = fVar.f11697e;
                nVar.d = constraintWidget$DimensionBehaviour12;
                int i10 = fVar.f11705k;
                nVar.f1175a = i10;
                Iterator it2 = it;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if ((constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour13 || constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && (constraintWidget$DimensionBehaviour12 == constraintWidget$DimensionBehaviour13 || constraintWidget$DimensionBehaviour12 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour12 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT)) {
                    int iM = fVar.m();
                    if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour13) {
                        iM = (gVar.m() - dVar2.f11687e) - dVar.f11687e;
                        constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.FIXED;
                    }
                    int i11 = iM;
                    int iJ2 = fVar.j();
                    if (constraintWidget$DimensionBehaviour12 == constraintWidget$DimensionBehaviour13) {
                        iJ = (gVar.j() - dVar4.f11687e) - dVar3.f11687e;
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
                    } else {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour12;
                        iJ = iJ2;
                    }
                    f(fVar, constraintWidget$DimensionBehaviour8, i11, constraintWidget$DimensionBehaviour, iJ);
                    kVar2.f1177e.d(fVar.m());
                    nVar.f1177e.d(fVar.j());
                    fVar.f11692a = true;
                } else {
                    n.d[] dVarArr = fVar.G;
                    if (constraintWidget$DimensionBehaviour8 != constraintWidget$DimensionBehaviour11 || (constraintWidget$DimensionBehaviour12 != (constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour12 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour12;
                        kVar = kVar2;
                    } else if (i9 == 3) {
                        if (constraintWidget$DimensionBehaviour12 == constraintWidget$DimensionBehaviour7) {
                            f(fVar, constraintWidget$DimensionBehaviour7, 0, constraintWidget$DimensionBehaviour7, 0);
                        }
                        int iJ3 = fVar.j();
                        int i12 = (int) ((iJ3 * fVar.N) + 0.5f);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = ConstraintWidget$DimensionBehaviour.FIXED;
                        f(fVar, constraintWidget$DimensionBehaviour14, i12, constraintWidget$DimensionBehaviour14, iJ3);
                        kVar2.f1177e.d(fVar.m());
                        nVar.f1177e.d(fVar.j());
                        fVar.f11692a = true;
                    } else {
                        kVar = kVar2;
                        if (i9 == 1) {
                            f(fVar, constraintWidget$DimensionBehaviour7, 0, constraintWidget$DimensionBehaviour12, 0);
                            kVar.f1177e.f1166m = fVar.m();
                        } else {
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour12;
                            if (i9 == 2) {
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = gVar.J[0];
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = ConstraintWidget$DimensionBehaviour.FIXED;
                                if (constraintWidget$DimensionBehaviour15 == constraintWidget$DimensionBehaviour16 || constraintWidget$DimensionBehaviour15 == constraintWidget$DimensionBehaviour13) {
                                    f(fVar, constraintWidget$DimensionBehaviour16, (int) ((f3 * gVar.m()) + 0.5f), constraintWidget$DimensionBehaviour2, fVar.j());
                                    kVar.f1177e.d(fVar.m());
                                    nVar.f1177e.d(fVar.j());
                                    fVar.f11692a = true;
                                }
                            } else if (dVarArr[0].d == null || dVarArr[1].d == null) {
                                f(fVar, constraintWidget$DimensionBehaviour7, 0, constraintWidget$DimensionBehaviour2, 0);
                                kVar.f1177e.d(fVar.m());
                                nVar.f1177e.d(fVar.j());
                                fVar.f11692a = true;
                            }
                        }
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour11 && (constraintWidget$DimensionBehaviour8 == (constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        if (i10 == 3) {
                            if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour6) {
                                f(fVar, constraintWidget$DimensionBehaviour6, 0, constraintWidget$DimensionBehaviour6, 0);
                            }
                            int iM2 = fVar.m();
                            float f11 = fVar.N;
                            if (fVar.O == -1) {
                                f11 = 1.0f / f11;
                            }
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = ConstraintWidget$DimensionBehaviour.FIXED;
                            f(fVar, constraintWidget$DimensionBehaviour17, iM2, constraintWidget$DimensionBehaviour17, (int) ((iM2 * f11) + 0.5f));
                            kVar.f1177e.d(fVar.m());
                            nVar.f1177e.d(fVar.j());
                            fVar.f11692a = true;
                        } else if (i10 == 1) {
                            f(fVar, constraintWidget$DimensionBehaviour8, 0, constraintWidget$DimensionBehaviour6, 0);
                            nVar.f1177e.f1166m = fVar.j();
                        } else if (i10 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = gVar.J[1];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour19 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour18 == constraintWidget$DimensionBehaviour19 || constraintWidget$DimensionBehaviour18 == constraintWidget$DimensionBehaviour13) {
                                f(fVar, constraintWidget$DimensionBehaviour8, fVar.m(), constraintWidget$DimensionBehaviour19, (int) ((f10 * gVar.j()) + 0.5f));
                                kVar.f1177e.d(fVar.m());
                                nVar.f1177e.d(fVar.j());
                                fVar.f11692a = true;
                            } else if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour11) {
                                if (i9 != 1) {
                                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour20 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                    f(fVar, constraintWidget$DimensionBehaviour20, 0, constraintWidget$DimensionBehaviour20, 0);
                                    kVar.f1177e.f1166m = fVar.m();
                                    nVar.f1177e.f1166m = fVar.j();
                                } else {
                                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour21 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                    f(fVar, constraintWidget$DimensionBehaviour21, 0, constraintWidget$DimensionBehaviour21, 0);
                                    kVar.f1177e.f1166m = fVar.m();
                                    nVar.f1177e.f1166m = fVar.j();
                                }
                            }
                        } else if (dVarArr[2].d == null || dVarArr[3].d == null) {
                            f(fVar, constraintWidget$DimensionBehaviour6, 0, constraintWidget$DimensionBehaviour2, 0);
                            kVar.f1177e.d(fVar.m());
                            nVar.f1177e.d(fVar.j());
                            fVar.f11692a = true;
                        } else if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour11) {
                            if (i9 != 1) {
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour22 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                f(fVar, constraintWidget$DimensionBehaviour22, 0, constraintWidget$DimensionBehaviour22, 0);
                                kVar.f1177e.f1166m = fVar.m();
                                nVar.f1177e.f1166m = fVar.j();
                            } else {
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour23 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                f(fVar, constraintWidget$DimensionBehaviour23, 0, constraintWidget$DimensionBehaviour23, 0);
                                kVar.f1177e.f1166m = fVar.m();
                                nVar.f1177e.f1166m = fVar.j();
                            }
                        }
                    } else if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour11 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour11) {
                        if (i9 != 1 || i10 == 1) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour24 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            f(fVar, constraintWidget$DimensionBehaviour24, 0, constraintWidget$DimensionBehaviour24, 0);
                            kVar.f1177e.f1166m = fVar.m();
                            nVar.f1177e.f1166m = fVar.j();
                        } else if (i10 == 2 && i9 == 2 && (((constraintWidget$DimensionBehaviour3 = (constraintWidget$DimensionBehaviourArr = gVar.J)[0]) == (constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED) || constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) && ((constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr[1]) == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour4))) {
                            f(fVar, constraintWidget$DimensionBehaviour4, (int) ((f3 * gVar.m()) + 0.5f), constraintWidget$DimensionBehaviour4, (int) ((f10 * gVar.j()) + 0.5f));
                            kVar.f1177e.d(fVar.m());
                            nVar.f1177e.d(fVar.j());
                            fVar.f11692a = true;
                        }
                    }
                }
                it = it2;
            }
        }
    }

    public final void c() {
        ArrayList<p> arrayList = this.f1152e;
        arrayList.clear();
        n.g gVar = this.d;
        gVar.d.f();
        n nVar = gVar.f11697e;
        nVar.f();
        arrayList.add(gVar.d);
        arrayList.add(nVar);
        HashSet hashSet = null;
        for (n.f fVar : gVar.f11720g0) {
            if (fVar instanceof n.k) {
                h hVar = new h(fVar);
                fVar.d.f();
                fVar.f11697e.f();
                hVar.f1178f = ((n.k) fVar).f11763k0;
                arrayList.add(hVar);
            } else {
                if (fVar.r()) {
                    if (fVar.f11694b == null) {
                        fVar.f11694b = new c(fVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(fVar.f11694b);
                } else {
                    arrayList.add(fVar.d);
                }
                if (fVar.s()) {
                    if (fVar.c == null) {
                        fVar.c = new c(fVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(fVar.c);
                } else {
                    arrayList.add(fVar.f11697e);
                }
                if (fVar instanceof n.l) {
                    arrayList.add(new i(fVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
        for (p pVar : arrayList) {
            if (pVar.f1176b != gVar) {
                pVar.d();
            }
        }
        ArrayList arrayList2 = this.f1155h;
        arrayList2.clear();
        n.g gVar2 = this.f1150a;
        e(gVar2.d, 0, arrayList2);
        e(gVar2.f11697e, 1, arrayList2);
        this.f1151b = false;
    }

    public final int d(n.g gVar, int i9) {
        ArrayList arrayList;
        int i10;
        long j2;
        float f3;
        long j3;
        ArrayList arrayList2 = this.f1155h;
        int size = arrayList2.size();
        long j4 = 0;
        int i11 = 0;
        long jMax = 0;
        while (i11 < size) {
            p pVar = ((l) arrayList2.get(i11)).f1169a;
            if (!(pVar instanceof c) ? !(i9 != 0 ? (pVar instanceof n) : (pVar instanceof k)) : ((c) pVar).f1178f != i9) {
                f fVar = (i9 == 0 ? gVar.d : gVar.f11697e).f1180h;
                f fVar2 = (i9 == 0 ? gVar.d : gVar.f11697e).f1181i;
                boolean zContains = pVar.f1180h.f1165l.contains(fVar);
                f fVar3 = pVar.f1181i;
                boolean zContains2 = fVar3.f1165l.contains(fVar2);
                long j10 = pVar.j();
                f fVar4 = pVar.f1180h;
                if (zContains && zContains2) {
                    long jB = l.b(fVar4, j4);
                    arrayList = arrayList2;
                    long jA = l.a(fVar3, j4);
                    long j11 = jB - j10;
                    int i12 = fVar3.f1159f;
                    i10 = i11;
                    if (j11 >= (-i12)) {
                        j11 += (long) i12;
                    }
                    long j12 = fVar4.f1159f;
                    long j13 = ((-jA) - j10) - j12;
                    if (j13 >= j12) {
                        j13 -= j12;
                    }
                    n.f fVar5 = pVar.f1176b;
                    if (i9 == 0) {
                        f3 = fVar5.U;
                    } else if (i9 == 1) {
                        f3 = fVar5.V;
                    } else {
                        fVar5.getClass();
                        f3 = -1.0f;
                    }
                    if (f3 > 0.0f) {
                        j3 = (long) ((j11 / (1.0f - f3)) + (j13 / f3));
                    } else {
                        j3 = 0;
                    }
                    float f10 = j3;
                    j2 = (((long) fVar4.f1159f) + ((((long) ((f10 * f3) + 0.5f)) + j10) + ((long) androidx.view.e.a(1.0f, f3, f10, 0.5f)))) - ((long) fVar3.f1159f);
                } else {
                    arrayList = arrayList2;
                    i10 = i11;
                    if (zContains) {
                        j2 = Math.max(l.b(fVar4, fVar4.f1159f), ((long) fVar4.f1159f) + j10);
                    } else if (zContains2) {
                        j2 = Math.max(-l.a(fVar3, fVar3.f1159f), ((long) (-fVar3.f1159f)) + j10);
                    } else {
                        j2 = (pVar.j() + ((long) fVar4.f1159f)) - ((long) fVar3.f1159f);
                    }
                }
            } else {
                arrayList = arrayList2;
                j2 = j4;
                i10 = i11;
            }
            jMax = Math.max(jMax, j2);
            i11 = i10 + 1;
            arrayList2 = arrayList;
            j4 = 0;
        }
        return (int) jMax;
    }

    public final void e(p pVar, int i9, ArrayList arrayList) {
        f fVar;
        Iterator it = pVar.f1180h.f1164k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fVar = pVar.f1181i;
            if (!zHasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                a((f) dVar, i9, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f1180h, i9, arrayList, null);
            }
        }
        for (d dVar2 : fVar.f1164k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i9, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f1181i, i9, arrayList, null);
            }
        }
        if (i9 == 1) {
            for (d dVar3 : ((n) pVar).f1172k.f1164k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i9, arrayList, null);
                }
            }
        }
    }

    public final void f(n.f fVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i9, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i10) {
        b bVar = this.f1154g;
        bVar.f1140a = constraintWidget$DimensionBehaviour;
        bVar.f1141b = constraintWidget$DimensionBehaviour2;
        bVar.c = i9;
        bVar.d = i10;
        this.f1153f.a(fVar, bVar);
        fVar.z(bVar.f1142e);
        fVar.w(bVar.f1143f);
        fVar.f11717w = bVar.f1145h;
        int i11 = bVar.f1144g;
        fVar.R = i11;
        fVar.f11717w = i11 > 0;
    }

    public final void g() {
        a aVar;
        for (n.f fVar : this.f1150a.f11720g0) {
            if (!fVar.f11692a) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar.J;
                boolean z10 = false;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                int i9 = fVar.f11704j;
                int i10 = fVar.f11705k;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                boolean z11 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i9 == 1);
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i10 == 1)) {
                    z10 = true;
                }
                k kVar = fVar.d;
                g gVar = kVar.f1177e;
                boolean z12 = gVar.f1163j;
                n nVar = fVar.f11697e;
                g gVar2 = nVar.f1177e;
                boolean z13 = gVar2.f1163j;
                if (z12 && z13) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                    f(fVar, constraintWidget$DimensionBehaviour4, gVar.f1160g, constraintWidget$DimensionBehaviour4, gVar2.f1160g);
                    fVar.f11692a = true;
                } else if (z12 && z10) {
                    f(fVar, ConstraintWidget$DimensionBehaviour.FIXED, gVar.f1160g, constraintWidget$DimensionBehaviour3, gVar2.f1160g);
                    if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        nVar.f1177e.f1166m = fVar.j();
                    } else {
                        nVar.f1177e.d(fVar.j());
                        fVar.f11692a = true;
                    }
                } else if (z13 && z11) {
                    f(fVar, constraintWidget$DimensionBehaviour3, gVar.f1160g, ConstraintWidget$DimensionBehaviour.FIXED, gVar2.f1160g);
                    if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        kVar.f1177e.f1166m = fVar.m();
                    } else {
                        kVar.f1177e.d(fVar.m());
                        fVar.f11692a = true;
                    }
                }
                if (fVar.f11692a && (aVar = nVar.f1173l) != null) {
                    aVar.d(fVar.R);
                }
            }
        }
    }
}
