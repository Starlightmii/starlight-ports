package q;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p.f f8321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8323c;
    public p.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f8324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.constraintlayout.widget.d f8325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f8326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f8327h;

    public final void a(f fVar, int i7, ArrayList arrayList, l lVar) {
        o oVar = fVar.d;
        if (oVar.f8352c == null) {
            p.f fVar2 = this.f8321a;
            if (oVar == fVar2.d || oVar == fVar2.f8027e) {
                return;
            }
            if (lVar == null) {
                lVar = new l();
                lVar.f8341a = null;
                lVar.f8342b = new ArrayList();
                lVar.f8341a = oVar;
                arrayList.add(lVar);
            }
            oVar.f8352c = lVar;
            lVar.f8342b.add(oVar);
            f fVar3 = oVar.f8356h;
            ArrayList arrayList2 = fVar3.f8336k;
            int size = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList2.get(i11);
                i11++;
                d dVar = (d) obj;
                if (dVar instanceof f) {
                    a((f) dVar, i7, arrayList, lVar);
                }
            }
            f fVar4 = oVar.f8357i;
            ArrayList arrayList3 = fVar4.f8336k;
            int size2 = arrayList3.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList3.get(i12);
                i12++;
                d dVar2 = (d) obj2;
                if (dVar2 instanceof f) {
                    a((f) dVar2, i7, arrayList, lVar);
                }
            }
            if (i7 == 1 && (oVar instanceof m)) {
                ArrayList arrayList4 = ((m) oVar).f8343k.f8336k;
                int size3 = arrayList4.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList4.get(i13);
                    i13++;
                    d dVar3 = (d) obj3;
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i7, arrayList, lVar);
                    }
                }
            }
            ArrayList arrayList5 = fVar3.f8337l;
            int size4 = arrayList5.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj4 = arrayList5.get(i14);
                i14++;
                a((f) obj4, i7, arrayList, lVar);
            }
            ArrayList arrayList6 = fVar4.f8337l;
            int size5 = arrayList6.size();
            int i15 = 0;
            while (i15 < size5) {
                Object obj5 = arrayList6.get(i15);
                i15++;
                a((f) obj5, i7, arrayList, lVar);
            }
            if (i7 == 1 && (oVar instanceof m)) {
                ArrayList arrayList7 = ((m) oVar).f8343k.f8337l;
                int size6 = arrayList7.size();
                while (i10 < size6) {
                    Object obj6 = arrayList7.get(i10);
                    i10++;
                    a((f) obj6, i7, arrayList, lVar);
                }
            }
        }
    }

    public final void b(p.f fVar) {
        int i7;
        p.d dVar;
        p.d dVar2;
        p.d dVar3;
        p.d dVar4;
        ArrayList arrayList = fVar.f8064u0;
        int size = arrayList.size();
        char c5 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            p.e eVar = (p.e) obj;
            p.d[] dVarArr = eVar.U;
            p.d dVar5 = dVarArr[c5];
            p.d dVar6 = dVarArr[1];
            if (eVar.f8036i0 == 8) {
                eVar.f8021a = true;
            } else {
                float f2 = eVar.f8060w;
                p.d dVar7 = p.d.f8019c;
                if (f2 < 1.0f && dVar5 == dVar7) {
                    eVar.f8052r = 2;
                }
                float f10 = eVar.f8063z;
                if (f10 < 1.0f && dVar6 == dVar7) {
                    eVar.f8054s = 2;
                }
                float f11 = eVar.Y;
                p.d dVar8 = p.d.f8018b;
                char c10 = c5;
                p.d dVar9 = p.d.f8017a;
                if (f11 > 0.0f) {
                    if (dVar5 == dVar7 && (dVar6 == dVar8 || dVar6 == dVar9)) {
                        eVar.f8052r = 3;
                    } else if (dVar6 == dVar7 && (dVar5 == dVar8 || dVar5 == dVar9)) {
                        eVar.f8054s = 3;
                    } else if (dVar5 == dVar7 && dVar6 == dVar7) {
                        if (eVar.f8052r == 0) {
                            eVar.f8052r = 3;
                        }
                        if (eVar.f8054s == 0) {
                            eVar.f8054s = 3;
                        }
                    }
                }
                p.c cVar = eVar.L;
                p.c cVar2 = eVar.J;
                if (dVar5 == dVar7 && eVar.f8052r == 1 && (cVar2.f8013f == null || cVar.f8013f == null)) {
                    dVar5 = dVar8;
                }
                p.c cVar3 = eVar.M;
                p.c cVar4 = eVar.K;
                ArrayList arrayList2 = arrayList;
                if (dVar6 == dVar7) {
                    i7 = size;
                    if (eVar.f8054s == 1 && (cVar4.f8013f == null || cVar3.f8013f == null)) {
                        dVar6 = dVar8;
                    }
                } else {
                    i7 = size;
                }
                k kVar = eVar.d;
                kVar.d = dVar5;
                int i11 = eVar.f8052r;
                kVar.f8350a = i11;
                m mVar = eVar.f8027e;
                mVar.d = dVar6;
                int i12 = eVar.f8054s;
                mVar.f8350a = i12;
                p.d dVar10 = p.d.d;
                if ((dVar5 == dVar10 || dVar5 == dVar9 || dVar5 == dVar8) && (dVar6 == dVar10 || dVar6 == dVar9 || dVar6 == dVar8)) {
                    p.d dVar11 = dVar6;
                    p.d dVar12 = dVar5;
                    int iR = eVar.r();
                    if (dVar12 == dVar10) {
                        iR = (fVar.r() - cVar2.f8014g) - cVar.f8014g;
                        dVar12 = dVar9;
                    }
                    int i13 = iR;
                    int iL = eVar.l();
                    if (dVar11 == dVar10) {
                        iL = (fVar.l() - cVar4.f8014g) - cVar3.f8014g;
                        dVar11 = dVar9;
                    }
                    f(eVar, dVar12, i13, dVar11, iL);
                    eVar.d.f8353e.d(eVar.r());
                    eVar.f8027e.f8353e.d(eVar.l());
                    eVar.f8021a = true;
                } else {
                    p.c[] cVarArr = eVar.R;
                    if (dVar5 != dVar7 || (dVar6 != dVar8 && dVar6 != dVar9)) {
                        dVar = dVar6;
                        dVar2 = dVar7;
                        dVar3 = dVar9;
                    } else if (i11 == 3) {
                        if (dVar6 == dVar8) {
                            f(eVar, dVar8, 0, dVar8, 0);
                        }
                        int iL2 = eVar.l();
                        f(eVar, dVar9, (int) ((iL2 * eVar.Y) + 0.5f), dVar9, iL2);
                        eVar.d.f8353e.d(eVar.r());
                        eVar.f8027e.f8353e.d(eVar.l());
                        eVar.f8021a = true;
                    } else {
                        dVar3 = dVar9;
                        if (i11 == 1) {
                            f(eVar, dVar8, 0, dVar6, 0);
                            eVar.d.f8353e.f8338m = eVar.r();
                        } else {
                            dVar = dVar6;
                            dVar2 = dVar7;
                            if (i11 == 2) {
                                p.d dVar13 = fVar.U[c10];
                                if (dVar13 == dVar3 || dVar13 == dVar10) {
                                    f(eVar, dVar3, (int) ((f2 * fVar.r()) + 0.5f), dVar, eVar.l());
                                    eVar.d.f8353e.d(eVar.r());
                                    eVar.f8027e.f8353e.d(eVar.l());
                                    eVar.f8021a = true;
                                }
                            } else if (cVarArr[c10].f8013f == null || cVarArr[1].f8013f == null) {
                                f(eVar, dVar8, 0, dVar, 0);
                                eVar.d.f8353e.d(eVar.r());
                                eVar.f8027e.f8353e.d(eVar.l());
                                eVar.f8021a = true;
                            }
                        }
                    }
                    if (dVar != dVar2 || (dVar5 != dVar8 && dVar5 != dVar3)) {
                        dVar4 = dVar5;
                    } else if (i12 == 3) {
                        if (dVar5 == dVar8) {
                            f(eVar, dVar8, 0, dVar8, 0);
                        }
                        int iR2 = eVar.r();
                        float f12 = eVar.Y;
                        if (eVar.Z == -1) {
                            f12 = 1.0f / f12;
                        }
                        f(eVar, dVar3, iR2, dVar3, (int) ((iR2 * f12) + 0.5f));
                        eVar.d.f8353e.d(eVar.r());
                        eVar.f8027e.f8353e.d(eVar.l());
                        eVar.f8021a = true;
                    } else if (i12 == 1) {
                        f(eVar, dVar5, 0, dVar8, 0);
                        eVar.f8027e.f8353e.f8338m = eVar.l();
                    } else {
                        p.d dVar14 = dVar5;
                        if (i12 == 2) {
                            p.d dVar15 = fVar.U[1];
                            if (dVar15 == dVar3 || dVar15 == dVar10) {
                                f(eVar, dVar14, eVar.r(), dVar3, (int) ((f10 * fVar.l()) + 0.5f));
                                eVar.d.f8353e.d(eVar.r());
                                eVar.f8027e.f8353e.d(eVar.l());
                                eVar.f8021a = true;
                            } else {
                                dVar4 = dVar14;
                            }
                        } else {
                            dVar4 = dVar14;
                            if (cVarArr[2].f8013f == null || cVarArr[3].f8013f == null) {
                                f(eVar, dVar8, 0, dVar, 0);
                                eVar.d.f8353e.d(eVar.r());
                                eVar.f8027e.f8353e.d(eVar.l());
                                eVar.f8021a = true;
                            }
                        }
                    }
                    if (dVar4 == dVar2 && dVar == dVar2) {
                        if (i11 == 1 || i12 == 1) {
                            f(eVar, dVar8, 0, dVar8, 0);
                            eVar.d.f8353e.f8338m = eVar.r();
                            eVar.f8027e.f8353e.f8338m = eVar.l();
                        } else if (i12 == 2 && i11 == 2) {
                            p.d[] dVarArr2 = fVar.U;
                            if (dVarArr2[c10] == dVar3 && dVarArr2[1] == dVar3) {
                                f(eVar, dVar3, (int) ((f2 * fVar.r()) + 0.5f), dVar3, (int) ((f10 * fVar.l()) + 0.5f));
                                eVar.d.f8353e.d(eVar.r());
                                eVar.f8027e.f8353e.d(eVar.l());
                                eVar.f8021a = true;
                            }
                        }
                    }
                }
                c5 = c10;
                arrayList = arrayList2;
                size = i7;
                i10 = i10;
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.f8324e;
        arrayList.clear();
        p.f fVar = this.d;
        fVar.d.f();
        fVar.f8027e.f();
        arrayList.add(fVar.d);
        arrayList.add(fVar.f8027e);
        ArrayList arrayList2 = fVar.f8064u0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            p.e eVar = (p.e) obj;
            if (eVar instanceof p.i) {
                i iVar = new i(eVar);
                eVar.d.f();
                eVar.f8027e.f();
                iVar.f8354f = ((p.i) eVar).f8095y0;
                arrayList.add(iVar);
            } else {
                if (eVar.y()) {
                    if (eVar.f8023b == null) {
                        eVar.f8023b = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f8023b);
                } else {
                    arrayList.add(eVar.d);
                }
                if (eVar.z()) {
                    if (eVar.f8025c == null) {
                        eVar.f8025c = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f8025c);
                } else {
                    arrayList.add(eVar.f8027e);
                }
                if (eVar instanceof p.j) {
                    arrayList.add(new j(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            ((o) obj2).f();
        }
        int size3 = arrayList.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList.get(i11);
            i11++;
            o oVar = (o) obj3;
            if (oVar.f8351b != fVar) {
                oVar.d();
            }
        }
        ArrayList arrayList3 = this.f8327h;
        arrayList3.clear();
        p.f fVar2 = this.f8321a;
        e(fVar2.d, 0, arrayList3);
        e(fVar2.f8027e, 1, arrayList3);
        this.f8322b = false;
    }

    public final int d(p.f fVar, int i7) {
        ArrayList arrayList;
        int i10;
        long j;
        float f2;
        long j3;
        ArrayList arrayList2 = this.f8327h;
        int size = arrayList2.size();
        long j4 = 0;
        int i11 = 0;
        long jMax = 0;
        while (i11 < size) {
            o oVar = ((l) arrayList2.get(i11)).f8341a;
            if (!(oVar instanceof c) ? !(i7 != 0 ? (oVar instanceof m) : (oVar instanceof k)) : ((c) oVar).f8354f != i7) {
                f fVar2 = (i7 == 0 ? fVar.d : fVar.f8027e).f8356h;
                f fVar3 = (i7 == 0 ? fVar.d : fVar.f8027e).f8357i;
                boolean zContains = oVar.f8356h.f8337l.contains(fVar2);
                f fVar4 = oVar.f8357i;
                boolean zContains2 = fVar4.f8337l.contains(fVar3);
                long j6 = oVar.j();
                f fVar5 = oVar.f8356h;
                if (zContains && zContains2) {
                    long jB = l.b(fVar5, j4);
                    arrayList = arrayList2;
                    long jA = l.a(fVar4, j4);
                    long j7 = jB - j6;
                    int i12 = fVar4.f8332f;
                    i10 = i11;
                    if (j7 >= (-i12)) {
                        j7 += (long) i12;
                    }
                    long j10 = fVar5.f8332f;
                    long j11 = ((-jA) - j6) - j10;
                    if (j11 >= j10) {
                        j11 -= j10;
                    }
                    p.e eVar = oVar.f8351b;
                    if (i7 == 0) {
                        f2 = eVar.f8030f0;
                    } else if (i7 == 1) {
                        f2 = eVar.f8032g0;
                    } else {
                        eVar.getClass();
                        f2 = -1.0f;
                    }
                    if (f2 > 0.0f) {
                        j3 = (long) ((j7 / (1.0f - f2)) + (j11 / f2));
                    } else {
                        j3 = 0;
                    }
                    float f10 = j3;
                    j = (((long) fVar5.f8332f) + ((((long) ((f10 * f2) + 0.5f)) + j6) + ((long) okio.a.c(1.0f, f2, f10, 0.5f)))) - ((long) fVar4.f8332f);
                } else {
                    arrayList = arrayList2;
                    i10 = i11;
                    if (zContains) {
                        j = Math.max(l.b(fVar5, fVar5.f8332f), ((long) fVar5.f8332f) + j6);
                    } else if (zContains2) {
                        j = Math.max(-l.a(fVar4, fVar4.f8332f), ((long) (-fVar4.f8332f)) + j6);
                    } else {
                        j = (oVar.j() + ((long) fVar5.f8332f)) - ((long) fVar4.f8332f);
                    }
                }
            } else {
                arrayList = arrayList2;
                j = j4;
                i10 = i11;
            }
            jMax = Math.max(jMax, j);
            i11 = i10 + 1;
            arrayList2 = arrayList;
            j4 = 0;
        }
        return (int) jMax;
    }

    public final void e(o oVar, int i7, ArrayList arrayList) {
        f fVar;
        ArrayList arrayList2 = oVar.f8356h.f8336k;
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            fVar = oVar.f8357i;
            if (i11 >= size) {
                break;
            }
            Object obj = arrayList2.get(i11);
            i11++;
            d dVar = (d) obj;
            if (dVar instanceof f) {
                a((f) dVar, i7, arrayList, null);
            } else if (dVar instanceof o) {
                a(((o) dVar).f8356h, i7, arrayList, null);
            }
        }
        ArrayList arrayList3 = fVar.f8336k;
        int size2 = arrayList3.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList3.get(i12);
            i12++;
            d dVar2 = (d) obj2;
            if (dVar2 instanceof f) {
                a((f) dVar2, i7, arrayList, null);
            } else if (dVar2 instanceof o) {
                a(((o) dVar2).f8357i, i7, arrayList, null);
            }
        }
        if (i7 == 1) {
            ArrayList arrayList4 = ((m) oVar).f8343k.f8336k;
            int size3 = arrayList4.size();
            while (i10 < size3) {
                Object obj3 = arrayList4.get(i10);
                i10++;
                d dVar3 = (d) obj3;
                if (dVar3 instanceof f) {
                    a((f) dVar3, i7, arrayList, null);
                }
            }
        }
    }

    public final void f(p.e eVar, p.d dVar, int i7, p.d dVar2, int i10) {
        b bVar = this.f8326g;
        bVar.f8311a = dVar;
        bVar.f8312b = dVar2;
        bVar.f8313c = i7;
        bVar.d = i10;
        this.f8325f.b(eVar, bVar);
        eVar.P(bVar.f8314e);
        eVar.M(bVar.f8315f);
        eVar.E = bVar.f8317h;
        eVar.J(bVar.f8316g);
    }

    public final void g() {
        a aVar;
        e eVar = this;
        ArrayList arrayList = eVar.f8321a.f8064u0;
        int size = arrayList.size();
        char c5 = 0;
        int i7 = 0;
        while (i7 < size) {
            int i10 = i7 + 1;
            p.e eVar2 = (p.e) arrayList.get(i7);
            if (!eVar2.f8021a) {
                p.d[] dVarArr = eVar2.U;
                p.d dVar = dVarArr[c5];
                p.d dVar2 = dVarArr[1];
                int i11 = eVar2.f8052r;
                int i12 = eVar2.f8054s;
                p.d dVar3 = p.d.f8018b;
                p.d dVar4 = p.d.f8019c;
                char c10 = (dVar == dVar3 || (dVar == dVar4 && i11 == 1)) ? (char) 1 : c5;
                char c11 = (dVar2 == dVar3 || (dVar2 == dVar4 && i12 == 1)) ? (char) 1 : c5;
                g gVar = eVar2.d.f8353e;
                boolean z10 = gVar.j;
                g gVar2 = eVar2.f8027e.f8353e;
                boolean z11 = gVar2.j;
                char c12 = c10;
                p.d dVar5 = p.d.f8017a;
                if (z10 && z11) {
                    eVar.f(eVar2, dVar5, gVar.f8333g, dVar5, gVar2.f8333g);
                    eVar2.f8021a = true;
                } else if (z10 && c11 != 0) {
                    f(eVar2, dVar5, gVar.f8333g, dVar3, gVar2.f8333g);
                    if (dVar2 == dVar4) {
                        eVar2.f8027e.f8353e.f8338m = eVar2.l();
                    } else {
                        eVar2.f8027e.f8353e.d(eVar2.l());
                        eVar2.f8021a = true;
                    }
                } else if (z11 && c12 != 0) {
                    f(eVar2, dVar3, gVar.f8333g, dVar5, gVar2.f8333g);
                    if (dVar == dVar4) {
                        eVar2.d.f8353e.f8338m = eVar2.r();
                    } else {
                        eVar2.d.f8353e.d(eVar2.r());
                        eVar2.f8021a = true;
                    }
                }
                if (eVar2.f8021a && (aVar = eVar2.f8027e.f8344l) != null) {
                    aVar.d(eVar2.f8026c0);
                }
                c5 = 0;
                eVar = this;
            }
            i7 = i10;
        }
    }
}
