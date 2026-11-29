package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class J8 {
    public F7 a;
    public boolean b;
    public boolean c;
    public F7 d;
    public ArrayList e;
    public C0617v7 f;
    public C0167f3 g;
    public ArrayList h;

    public final void a(androidx.constraintlayout.solver.widgets.analyzer.a aVar, int i, ArrayList arrayList, C0101ck c0101ck) {
        androidx.constraintlayout.solver.widgets.analyzer.f fVar = aVar.d;
        if (fVar.c == null) {
            F7 f7 = this.a;
            if (fVar == f7.d || fVar == f7.e) {
                return;
            }
            if (c0101ck == null) {
                c0101ck = new C0101ck();
                c0101ck.a = null;
                c0101ck.b = new ArrayList();
                c0101ck.a = fVar;
                arrayList.add(c0101ck);
            }
            fVar.c = c0101ck;
            c0101ck.b.add(fVar);
            androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = fVar.h;
            ArrayList arrayList2 = aVar2.k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                I8 i8 = (I8) obj;
                if (i8 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) i8, i, arrayList, c0101ck);
                }
            }
            androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar.i;
            ArrayList arrayList3 = aVar3.k;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                I8 i9 = (I8) obj2;
                if (i9 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) i9, i, arrayList, c0101ck);
                }
            }
            if (i == 1 && (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.e)) {
                ArrayList arrayList4 = ((androidx.constraintlayout.solver.widgets.analyzer.e) fVar).k.k;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    I8 i10 = (I8) obj3;
                    if (i10 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                        a((androidx.constraintlayout.solver.widgets.analyzer.a) i10, i, arrayList, c0101ck);
                    }
                }
            }
            ArrayList arrayList5 = aVar2.l;
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                a((androidx.constraintlayout.solver.widgets.analyzer.a) obj4, i, arrayList, c0101ck);
            }
            ArrayList arrayList6 = aVar3.l;
            int size5 = arrayList6.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                a((androidx.constraintlayout.solver.widgets.analyzer.a) obj5, i, arrayList, c0101ck);
            }
            if (i == 1 && (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.e)) {
                ArrayList arrayList7 = ((androidx.constraintlayout.solver.widgets.analyzer.e) fVar).k.l;
                int size6 = arrayList7.size();
                while (i2 < size6) {
                    Object obj6 = arrayList7.get(i2);
                    i2++;
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) obj6, i, arrayList, c0101ck);
                }
            }
        }
    }

    public final void b(F7 f7) {
        int i;
        int iG;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar;
        float f;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ArrayList arrayList = f7.d0;
        int size = arrayList.size();
        char c = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            E7 e7 = (E7) obj;
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = e7.I;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviourArr[c];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviourArr[1];
            if (e7.W == 8) {
                e7.a = true;
            } else {
                float f2 = e7.o;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.d;
                if (f2 < 1.0f && constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour9) {
                    e7.j = 2;
                }
                float f3 = e7.r;
                if (f3 < 1.0f && constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour9) {
                    e7.k = 2;
                }
                float f4 = e7.M;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.c;
                char c2 = c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.b;
                if (f4 > 0.0f) {
                    if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour9 && (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour11)) {
                        e7.j = 3;
                    } else if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour9 && (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour11)) {
                        e7.k = 3;
                    } else if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour9 && constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour9) {
                        if (e7.j == 0) {
                            e7.j = 3;
                        }
                        if (e7.k == 0) {
                            e7.k = 3;
                        }
                    }
                }
                C0478q7 c0478q7 = e7.z;
                C0478q7 c0478q8 = e7.x;
                if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour9 && e7.j == 1 && (c0478q8.d == null || c0478q7.d == null)) {
                    constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviour10;
                }
                C0478q7 c0478q9 = e7.A;
                C0478q7 c0478q10 = e7.y;
                ArrayList arrayList2 = arrayList;
                if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour9) {
                    i = size;
                    if (e7.k == 1 && (c0478q10.d == null || c0478q9.d == null)) {
                        constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviour10;
                    }
                } else {
                    i = size;
                }
                androidx.constraintlayout.solver.widgets.analyzer.d dVar = e7.d;
                dVar.d = constraintWidget$DimensionBehaviour7;
                int i3 = e7.j;
                dVar.a = i3;
                androidx.constraintlayout.solver.widgets.analyzer.e eVar2 = e7.e;
                eVar2.d = constraintWidget$DimensionBehaviour8;
                int i4 = e7.k;
                eVar2.a = i4;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = ConstraintWidget$DimensionBehaviour.e;
                if ((constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour12 || constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour11 || constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour10) && (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour12 || constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour11 || constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour10)) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = constraintWidget$DimensionBehaviour8;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = constraintWidget$DimensionBehaviour7;
                    int iJ = e7.j();
                    if (constraintWidget$DimensionBehaviour14 == constraintWidget$DimensionBehaviour12) {
                        iJ = (f7.j() - c0478q8.e) - c0478q7.e;
                        constraintWidget$DimensionBehaviour14 = constraintWidget$DimensionBehaviour11;
                    }
                    int iG2 = e7.g();
                    if (constraintWidget$DimensionBehaviour13 == constraintWidget$DimensionBehaviour12) {
                        constraintWidget$DimensionBehaviour13 = constraintWidget$DimensionBehaviour11;
                        iG = (f7.g() - c0478q10.e) - c0478q9.e;
                    } else {
                        iG = iG2;
                    }
                    f(e7, constraintWidget$DimensionBehaviour14, iJ, constraintWidget$DimensionBehaviour13, iG);
                    dVar.e.d(e7.j());
                    eVar2.e.d(e7.g());
                    e7.a = true;
                } else {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = f7.I;
                    C0478q7[] c0478q7Arr = e7.F;
                    if (constraintWidget$DimensionBehaviour7 != constraintWidget$DimensionBehaviour9 || (constraintWidget$DimensionBehaviour8 != constraintWidget$DimensionBehaviour10 && constraintWidget$DimensionBehaviour8 != constraintWidget$DimensionBehaviour11)) {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour8;
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour9;
                        eVar = eVar2;
                        f = 0.5f;
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour11;
                    } else if (i3 == 3) {
                        if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour10) {
                            f(e7, constraintWidget$DimensionBehaviour10, 0, constraintWidget$DimensionBehaviour10, 0);
                        }
                        int iG3 = e7.g();
                        f(e7, constraintWidget$DimensionBehaviour11, (int) ((iG3 * e7.M) + 0.5f), constraintWidget$DimensionBehaviour11, iG3);
                        dVar.e.d(e7.j());
                        eVar2.e.d(e7.g());
                        e7.a = true;
                    } else {
                        eVar = eVar2;
                        f = 0.5f;
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour11;
                        if (i3 == 1) {
                            f(e7, constraintWidget$DimensionBehaviour10, 0, constraintWidget$DimensionBehaviour8, 0);
                            dVar.e.m = e7.j();
                        } else {
                            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour8;
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour9;
                            if (i3 == 2) {
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = constraintWidget$DimensionBehaviourArr2[c2];
                                if (constraintWidget$DimensionBehaviour15 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour15 == constraintWidget$DimensionBehaviour12) {
                                    f(e7, constraintWidget$DimensionBehaviour3, (int) ((f2 * f7.j()) + 0.5f), constraintWidget$DimensionBehaviour, e7.g());
                                    dVar.e.d(e7.j());
                                    eVar.e.d(e7.g());
                                    e7.a = true;
                                }
                            } else if (c0478q7Arr[c2].d == null || c0478q7Arr[1].d == null) {
                                f(e7, constraintWidget$DimensionBehaviour10, 0, constraintWidget$DimensionBehaviour, 0);
                                dVar.e.d(e7.j());
                                eVar.e.d(e7.g());
                                e7.a = true;
                            }
                        }
                    }
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || (constraintWidget$DimensionBehaviour7 != constraintWidget$DimensionBehaviour10 && constraintWidget$DimensionBehaviour7 != constraintWidget$DimensionBehaviour3)) {
                        constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour7;
                    } else if (i4 == 3) {
                        if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour10) {
                            f(e7, constraintWidget$DimensionBehaviour10, 0, constraintWidget$DimensionBehaviour10, 0);
                        }
                        int iJ2 = e7.j();
                        float f5 = e7.M;
                        if (e7.N == -1) {
                            f5 = 1.0f / f5;
                        }
                        f(e7, constraintWidget$DimensionBehaviour3, iJ2, constraintWidget$DimensionBehaviour3, (int) ((iJ2 * f5) + f));
                        dVar.e.d(e7.j());
                        eVar.e.d(e7.g());
                        e7.a = true;
                    } else if (i4 == 1) {
                        f(e7, constraintWidget$DimensionBehaviour7, 0, constraintWidget$DimensionBehaviour10, 0);
                        eVar.e.m = e7.g();
                    } else {
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = constraintWidget$DimensionBehaviour7;
                        if (i4 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = constraintWidget$DimensionBehaviourArr2[1];
                            if (constraintWidget$DimensionBehaviour17 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour17 == constraintWidget$DimensionBehaviour12) {
                                f(e7, constraintWidget$DimensionBehaviour16, e7.j(), constraintWidget$DimensionBehaviour3, (int) ((f7.g() * f3) + f));
                                dVar.e.d(e7.j());
                                eVar.e.d(e7.g());
                                e7.a = true;
                            } else {
                                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour16;
                            }
                        } else {
                            constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour16;
                            if (c0478q7Arr[2].d == null || c0478q7Arr[3].d == null) {
                                f(e7, constraintWidget$DimensionBehaviour10, 0, constraintWidget$DimensionBehaviour, 0);
                                dVar.e.d(e7.j());
                                eVar.e.d(e7.g());
                                e7.a = true;
                            }
                        }
                    }
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour2 && constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                        if (i3 == 1 || i4 == 1) {
                            f(e7, constraintWidget$DimensionBehaviour10, 0, constraintWidget$DimensionBehaviour10, 0);
                            dVar.e.m = e7.j();
                            eVar.e.m = e7.g();
                        } else if (i4 == 2 && i3 == 2 && (((constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr2[c2]) == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3) && ((constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr2[1]) == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour3))) {
                            f(e7, constraintWidget$DimensionBehaviour3, (int) ((f2 * f7.j()) + f), constraintWidget$DimensionBehaviour3, (int) ((f7.g() * f3) + f));
                            dVar.e.d(e7.j());
                            eVar.e.d(e7.g());
                            e7.a = true;
                        }
                    }
                }
                c = c2;
                arrayList = arrayList2;
                size = i;
                i2 = i2;
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        F7 f7 = this.d;
        f7.d.f();
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = f7.e;
        eVar.f();
        arrayList.add(f7.d);
        arrayList.add(eVar);
        ArrayList arrayList2 = f7.d0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            E7 e7 = (E7) obj;
            if (e7 instanceof Vb) {
                Wb wb = new Wb(e7);
                e7.d.f();
                e7.e.f();
                wb.f = ((Vb) e7).h0;
                arrayList.add(wb);
            } else {
                if (e7.o()) {
                    if (e7.b == null) {
                        e7.b = new V5(e7, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(e7.b);
                } else {
                    arrayList.add(e7.d);
                }
                if (e7.p()) {
                    if (e7.c == null) {
                        e7.c = new V5(e7, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(e7.c);
                } else {
                    arrayList.add(e7.e);
                }
                if (e7 instanceof P2) {
                    arrayList.add(new androidx.constraintlayout.solver.widgets.analyzer.c(e7));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ((androidx.constraintlayout.solver.widgets.analyzer.f) obj2).f();
        }
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) obj3;
            if (fVar.b != f7) {
                fVar.d();
            }
        }
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        F7 f8 = this.a;
        e(f8.d, 0, arrayList3);
        e(f8.e, 1, arrayList3);
        this.b = false;
    }

    public final int d(F7 f7, int i) {
        ArrayList arrayList;
        int i2;
        long j;
        float f;
        long j2;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        long j3 = 0;
        int i3 = 0;
        long jMax = 0;
        while (i3 < size) {
            androidx.constraintlayout.solver.widgets.analyzer.f fVar = ((C0101ck) arrayList2.get(i3)).a;
            if (!(fVar instanceof V5) ? !(i != 0 ? (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.e) : (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.d)) : ((V5) fVar).f != i) {
                androidx.constraintlayout.solver.widgets.analyzer.a aVar = (i == 0 ? f7.d : f7.e).h;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = (i == 0 ? f7.d : f7.e).i;
                boolean zContains = fVar.h.l.contains(aVar);
                androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar.i;
                boolean zContains2 = aVar3.l.contains(aVar2);
                long j4 = fVar.j();
                androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = fVar.h;
                if (zContains && zContains2) {
                    long jB = C0101ck.b(aVar4, j3);
                    arrayList = arrayList2;
                    long jA = C0101ck.a(aVar3, j3);
                    long j5 = jB - j4;
                    int i4 = aVar3.f;
                    i2 = i3;
                    if (j5 >= (-i4)) {
                        j5 += (long) i4;
                    }
                    long j6 = aVar4.f;
                    long j7 = ((-jA) - j4) - j6;
                    if (j7 >= j6) {
                        j7 -= j6;
                    }
                    E7 e7 = fVar.b;
                    if (i == 0) {
                        f = e7.T;
                    } else if (i == 1) {
                        f = e7.U;
                    } else {
                        e7.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j2 = (long) ((j5 / (1.0f - f)) + (j7 / f));
                    } else {
                        j2 = 0;
                    }
                    float f2 = j2;
                    j = (((long) aVar4.f) + ((((long) ((f2 * f) + 0.5f)) + j4) + ((long) com.heytap.log.a.a(1.0f, f, f2, 0.5f)))) - ((long) aVar3.f);
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    if (zContains) {
                        j = Math.max(C0101ck.b(aVar4, aVar4.f), ((long) aVar4.f) + j4);
                    } else if (zContains2) {
                        j = Math.max(-C0101ck.a(aVar3, aVar3.f), ((long) (-aVar3.f)) + j4);
                    } else {
                        j = (fVar.j() + ((long) aVar4.f)) - ((long) aVar3.f);
                    }
                }
            } else {
                arrayList = arrayList2;
                j = j3;
                i2 = i3;
            }
            jMax = Math.max(jMax, j);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            j3 = 0;
        }
        return (int) jMax;
    }

    public final void e(androidx.constraintlayout.solver.widgets.analyzer.f fVar, int i, ArrayList arrayList) {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar;
        ArrayList arrayList2 = fVar.h.k;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            aVar = fVar.i;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList2.get(i3);
            i3++;
            I8 i8 = (I8) obj;
            if (i8 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                a((androidx.constraintlayout.solver.widgets.analyzer.a) i8, i, arrayList, null);
            } else if (i8 instanceof androidx.constraintlayout.solver.widgets.analyzer.f) {
                a(((androidx.constraintlayout.solver.widgets.analyzer.f) i8).h, i, arrayList, null);
            }
        }
        ArrayList arrayList3 = aVar.k;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            I8 i9 = (I8) obj2;
            if (i9 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                a((androidx.constraintlayout.solver.widgets.analyzer.a) i9, i, arrayList, null);
            } else if (i9 instanceof androidx.constraintlayout.solver.widgets.analyzer.f) {
                a(((androidx.constraintlayout.solver.widgets.analyzer.f) i9).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            ArrayList arrayList4 = ((androidx.constraintlayout.solver.widgets.analyzer.e) fVar).k.k;
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj3 = arrayList4.get(i2);
                i2++;
                I8 i10 = (I8) obj3;
                if (i10 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) i10, i, arrayList, null);
                }
            }
        }
    }

    public final void f(E7 e7, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i2) {
        C0167f3 c0167f3 = this.g;
        c0167f3.a = constraintWidget$DimensionBehaviour;
        c0167f3.b = constraintWidget$DimensionBehaviour2;
        c0167f3.c = i;
        c0167f3.d = i2;
        this.f.a(e7, c0167f3);
        e7.v(c0167f3.e);
        e7.s(c0167f3.f);
        e7.w = c0167f3.h;
        int i3 = c0167f3.g;
        e7.Q = i3;
        e7.w = i3 > 0;
    }

    public final void g() {
        C0139e3 c0139e3;
        ArrayList arrayList = this.a.d0;
        int size = arrayList.size();
        char c = 0;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            E7 e7 = (E7) arrayList.get(i);
            if (!e7.a) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = e7.I;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[c];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                int i3 = e7.j;
                int i4 = e7.k;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.d;
                char c2 = (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4 && i3 == 1)) ? (char) 1 : c;
                char c3 = (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 && i4 == 1)) ? (char) 1 : c;
                androidx.constraintlayout.solver.widgets.analyzer.d dVar = e7.d;
                androidx.constraintlayout.solver.widgets.analyzer.b bVar = dVar.e;
                boolean z = bVar.j;
                androidx.constraintlayout.solver.widgets.analyzer.e eVar = e7.e;
                androidx.constraintlayout.solver.widgets.analyzer.b bVar2 = eVar.e;
                boolean z2 = bVar2.j;
                char c4 = c2;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.b;
                if (z && z2) {
                    f(e7, constraintWidget$DimensionBehaviour5, bVar.g, constraintWidget$DimensionBehaviour5, bVar2.g);
                    e7.a = true;
                } else if (z && c3 != 0) {
                    f(e7, constraintWidget$DimensionBehaviour5, bVar.g, constraintWidget$DimensionBehaviour3, bVar2.g);
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4) {
                        eVar.e.m = e7.g();
                    } else {
                        eVar.e.d(e7.g());
                        e7.a = true;
                    }
                } else if (z2 && c4 != 0) {
                    f(e7, constraintWidget$DimensionBehaviour3, bVar.g, constraintWidget$DimensionBehaviour5, bVar2.g);
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4) {
                        dVar.e.m = e7.j();
                    } else {
                        dVar.e.d(e7.j());
                        e7.a = true;
                    }
                }
                if (e7.a && (c0139e3 = eVar.l) != null) {
                    c0139e3.d(e7.Q);
                }
                c = 0;
            }
            i = i2;
        }
    }
}
