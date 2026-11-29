package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.SolverVariable$Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0680xe {
    public static int o = 1000;
    public static boolean p = true;
    public final Fi b;
    public A2[] e;
    public final R7 k;
    public A2 n;
    public int a = 0;
    public int c = 32;
    public int d = 32;
    public boolean f = false;
    public boolean[] g = new boolean[32];
    public int h = 1;
    public int i = 0;
    public int j = 32;
    public C0131dm[] l = new C0131dm[o];
    public int m = 0;

    public C0680xe() {
        this.e = null;
        this.e = new A2[32];
        q();
        R7 r7 = new R7();
        r7.a = new C0544si();
        r7.b = new C0544si();
        r7.c = new C0544si();
        r7.d = new C0131dm[32];
        this.k = r7;
        Fi fi = new Fi(r7);
        fi.f = new C0131dm[128];
        fi.g = new C0131dm[128];
        fi.h = 0;
        fi.i = new Ei(fi);
        this.b = fi;
        if (p) {
            this.n = new C0652we(r7);
        } else {
            this.n = new A2(r7);
        }
    }

    public static int m(Object obj) {
        C0131dm c0131dm = ((C0478q7) obj).g;
        if (c0131dm != null) {
            return (int) (c0131dm.e + 0.5f);
        }
        return 0;
    }

    public final C0131dm a(SolverVariable$Type solverVariable$Type) {
        C0131dm c0131dm = (C0131dm) ((C0544si) this.k.c).a();
        if (c0131dm == null) {
            c0131dm = new C0131dm(solverVariable$Type);
            c0131dm.i = solverVariable$Type;
        } else {
            c0131dm.c();
            c0131dm.i = solverVariable$Type;
        }
        int i = this.m;
        int i2 = o;
        if (i >= i2) {
            int i3 = i2 * 2;
            o = i3;
            this.l = (C0131dm[]) Arrays.copyOf(this.l, i3);
        }
        C0131dm[] c0131dmArr = this.l;
        int i4 = this.m;
        this.m = i4 + 1;
        c0131dmArr[i4] = c0131dm;
        return c0131dm;
    }

    public final void b(C0131dm c0131dm, C0131dm c0131dm2, int i, float f, C0131dm c0131dm3, C0131dm c0131dm4, int i2, int i3) {
        A2 a2K = k();
        if (c0131dm2 == c0131dm3) {
            a2K.d.b(c0131dm, 1.0f);
            a2K.d.b(c0131dm4, 1.0f);
            a2K.d.b(c0131dm2, -2.0f);
        } else if (f == 0.5f) {
            a2K.d.b(c0131dm, 1.0f);
            a2K.d.b(c0131dm2, -1.0f);
            a2K.d.b(c0131dm3, -1.0f);
            a2K.d.b(c0131dm4, 1.0f);
            if (i > 0 || i2 > 0) {
                a2K.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            a2K.d.b(c0131dm, -1.0f);
            a2K.d.b(c0131dm2, 1.0f);
            a2K.b = i;
        } else if (f >= 1.0f) {
            a2K.d.b(c0131dm4, -1.0f);
            a2K.d.b(c0131dm3, 1.0f);
            a2K.b = -i2;
        } else {
            float f2 = 1.0f - f;
            a2K.d.b(c0131dm, f2 * 1.0f);
            a2K.d.b(c0131dm2, f2 * (-1.0f));
            a2K.d.b(c0131dm3, (-1.0f) * f);
            a2K.d.b(c0131dm4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                a2K.b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            a2K.a(this, i3);
        }
        c(a2K);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2  */
    public final void c(A2 a2) {
        boolean z;
        SolverVariable$Type solverVariable$Type;
        boolean z2;
        C0131dm c0131dmE;
        ArrayList arrayList;
        boolean z3 = true;
        if (this.i + 1 >= this.j || this.h + 1 >= this.d) {
            n();
        }
        if (a2.e) {
            z = false;
        } else {
            if (this.e.length != 0) {
                boolean z4 = false;
                while (!z4) {
                    int iD = a2.d.d();
                    int i = 0;
                    while (true) {
                        arrayList = a2.c;
                        if (i >= iD) {
                            break;
                        }
                        C0131dm c0131dmH = a2.d.h(i);
                        if (c0131dmH.c != -1 || c0131dmH.f) {
                            arrayList.add(c0131dmH);
                        }
                        i++;
                    }
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            C0131dm c0131dm = (C0131dm) obj;
                            if (c0131dm.f) {
                                a2.g(c0131dm, true);
                            } else {
                                a2.h(this.e[c0131dm.c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z4 = true;
                    }
                }
            }
            float f = 0.0f;
            if (a2.a == null && a2.b == 0.0f && a2.d.d() == 0) {
                return;
            }
            float f2 = a2.b;
            if (f2 < 0.0f) {
                a2.b = f2 * (-1.0f);
                a2.d.j();
            }
            int iD2 = a2.d.d();
            float f3 = 0.0f;
            float f4 = 0.0f;
            C0131dm c0131dm2 = null;
            C0131dm c0131dm3 = null;
            int i3 = 0;
            boolean z5 = false;
            boolean z6 = false;
            while (true) {
                solverVariable$Type = SolverVariable$Type.b;
                if (i3 >= iD2) {
                    break;
                }
                float fA = a2.d.a(i3);
                float f5 = f;
                C0131dm c0131dmH2 = a2.d.h(i3);
                if (c0131dmH2.i == solverVariable$Type) {
                    if (c0131dm2 == null) {
                        if (c0131dmH2.l <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        f3 = fA;
                        c0131dm2 = c0131dmH2;
                    } else {
                        if (f3 > fA) {
                            if (c0131dmH2.l > 1) {
                                z5 = false;
                            }
                            f3 = fA;
                            c0131dm2 = c0131dmH2;
                        } else if (z5 || c0131dmH2.l > 1) {
                        }
                        z5 = true;
                        f3 = fA;
                        c0131dm2 = c0131dmH2;
                    }
                } else if (c0131dm2 == null && fA < f5) {
                    if (c0131dm3 == null) {
                        if (c0131dmH2.l <= 1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        f4 = fA;
                        c0131dm3 = c0131dmH2;
                    } else {
                        if (f4 > fA) {
                            if (c0131dmH2.l > 1) {
                                z6 = false;
                            }
                            f4 = fA;
                            c0131dm3 = c0131dmH2;
                        } else if (z6 || c0131dmH2.l > 1) {
                        }
                        z6 = true;
                        f4 = fA;
                        c0131dm3 = c0131dmH2;
                    }
                }
                i3++;
                f = f5;
            }
            float f6 = f;
            if (c0131dm2 == null) {
                c0131dm2 = c0131dm3;
            }
            if (c0131dm2 == null) {
                z2 = true;
            } else {
                a2.f(c0131dm2);
                z2 = false;
            }
            if (a2.d.d() == 0) {
                a2.e = true;
            }
            if (z2) {
                if (this.h + 1 >= this.d) {
                    n();
                }
                C0131dm c0131dmA = a(SolverVariable$Type.c);
                int i4 = this.a + 1;
                this.a = i4;
                this.h++;
                c0131dmA.b = i4;
                ((C0131dm[]) this.k.d)[i4] = c0131dmA;
                a2.a = c0131dmA;
                h(a2);
                A2 a3 = this.n;
                a3.a = null;
                a3.d.clear();
                for (int i5 = 0; i5 < a2.d.d(); i5++) {
                    a3.d.k(a2.d.h(i5), a2.d.a(i5), true);
                }
                p(this.n);
                if (c0131dmA.c == -1) {
                    if (a2.a == c0131dmA && (c0131dmE = a2.e(null, c0131dmA)) != null) {
                        a2.f(c0131dmE);
                    }
                    if (!a2.e) {
                        a2.a.d(a2);
                    }
                    this.i--;
                }
            } else {
                z3 = false;
            }
            C0131dm c0131dm4 = a2.a;
            if (c0131dm4 == null) {
                return;
            }
            if (c0131dm4.i != solverVariable$Type && a2.b < f6) {
                return;
            } else {
                z = z3;
            }
        }
        if (z) {
            return;
        }
        h(a2);
    }

    public final void d(C0131dm c0131dm, int i) {
        int i2 = c0131dm.c;
        if (i2 == -1) {
            c0131dm.e = i;
            c0131dm.f = true;
            int i3 = c0131dm.k;
            for (int i4 = 0; i4 < i3; i4++) {
                c0131dm.j[i4].g(c0131dm, false);
            }
            c0131dm.k = 0;
            return;
        }
        if (i2 == -1) {
            A2 a2K = k();
            a2K.a = c0131dm;
            float f = i;
            c0131dm.e = f;
            a2K.b = f;
            a2K.e = true;
            c(a2K);
            return;
        }
        A2 a2 = this.e[i2];
        if (a2.e) {
            a2.b = i;
            return;
        }
        if (a2.d.d() == 0) {
            a2.e = true;
            a2.b = i;
            return;
        }
        A2 a2K2 = k();
        if (i < 0) {
            a2K2.b = i * (-1);
            a2K2.d.b(c0131dm, 1.0f);
        } else {
            a2K2.b = i;
            a2K2.d.b(c0131dm, -1.0f);
        }
        c(a2K2);
    }

    public final void e(C0131dm c0131dm, C0131dm c0131dm2, int i, int i2) {
        boolean z = false;
        if (i2 == 8 && c0131dm2.f && c0131dm.c == -1) {
            c0131dm.e = c0131dm2.e + i;
            c0131dm.f = true;
            int i3 = c0131dm.k;
            for (int i4 = 0; i4 < i3; i4++) {
                c0131dm.j[i4].g(c0131dm, false);
            }
            c0131dm.k = 0;
            return;
        }
        A2 a2K = k();
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            a2K.b = i;
        }
        if (z) {
            a2K.d.b(c0131dm, 1.0f);
            a2K.d.b(c0131dm2, -1.0f);
        } else {
            a2K.d.b(c0131dm, -1.0f);
            a2K.d.b(c0131dm2, 1.0f);
        }
        if (i2 != 8) {
            a2K.a(this, i2);
        }
        c(a2K);
    }

    public final void f(C0131dm c0131dm, C0131dm c0131dm2, int i, int i2) {
        A2 a2K = k();
        C0131dm c0131dmL = l();
        c0131dmL.d = 0;
        a2K.b(c0131dm, c0131dm2, c0131dmL, i);
        if (i2 != 8) {
            a2K.d.b(i(i2), (int) (a2K.d.e(c0131dmL) * (-1.0f)));
        }
        c(a2K);
    }

    public final void g(C0131dm c0131dm, C0131dm c0131dm2, int i, int i2) {
        A2 a2K = k();
        C0131dm c0131dmL = l();
        c0131dmL.d = 0;
        a2K.c(c0131dm, c0131dm2, c0131dmL, i);
        if (i2 != 8) {
            a2K.d.b(i(i2), (int) (a2K.d.e(c0131dmL) * (-1.0f)));
        }
        c(a2K);
    }

    public final void h(A2 a2) {
        boolean z = p;
        R7 r7 = this.k;
        if (z) {
            A2 a3 = this.e[this.i];
            if (a3 != null) {
                ((C0544si) r7.a).b(a3);
            }
        } else {
            A2 a4 = this.e[this.i];
            if (a4 != null) {
                ((C0544si) r7.b).b(a4);
            }
        }
        A2[] a2Arr = this.e;
        int i = this.i;
        a2Arr[i] = a2;
        C0131dm c0131dm = a2.a;
        c0131dm.c = i;
        this.i = i + 1;
        c0131dm.d(a2);
    }

    public final C0131dm i(int i) {
        if (this.h + 1 >= this.d) {
            n();
        }
        C0131dm c0131dmA = a(SolverVariable$Type.d);
        int i2 = this.a + 1;
        this.a = i2;
        this.h++;
        c0131dmA.b = i2;
        c0131dmA.d = i;
        ((C0131dm[]) this.k.d)[i2] = c0131dmA;
        Fi fi = this.b;
        fi.i.b = c0131dmA;
        float[] fArr = c0131dmA.h;
        Arrays.fill(fArr, 0.0f);
        fArr[c0131dmA.d] = 1.0f;
        fi.i(c0131dmA);
        return c0131dmA;
    }

    public final C0131dm j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.h + 1 >= this.d) {
            n();
        }
        if (!(obj instanceof C0478q7)) {
            return null;
        }
        C0478q7 c0478q7 = (C0478q7) obj;
        C0131dm c0131dm = c0478q7.g;
        if (c0131dm == null) {
            c0478q7.f();
            c0131dm = c0478q7.g;
        }
        int i = c0131dm.b;
        R7 r7 = this.k;
        if (i != -1 && i <= this.a && ((C0131dm[]) r7.d)[i] != null) {
            return c0131dm;
        }
        if (i != -1) {
            c0131dm.c();
        }
        int i2 = this.a + 1;
        this.a = i2;
        this.h++;
        c0131dm.b = i2;
        c0131dm.i = SolverVariable$Type.b;
        ((C0131dm[]) r7.d)[i2] = c0131dm;
        return c0131dm;
    }

    public final A2 k() {
        boolean z = p;
        R7 r7 = this.k;
        if (z) {
            A2 a2 = (A2) ((C0544si) r7.a).a();
            if (a2 == null) {
                return new C0652we(r7);
            }
            a2.a = null;
            a2.d.clear();
            a2.b = 0.0f;
            a2.e = false;
            return a2;
        }
        A2 a3 = (A2) ((C0544si) r7.b).a();
        if (a3 == null) {
            return new A2(r7);
        }
        a3.a = null;
        a3.d.clear();
        a3.b = 0.0f;
        a3.e = false;
        return a3;
    }

    public final C0131dm l() {
        if (this.h + 1 >= this.d) {
            n();
        }
        C0131dm c0131dmA = a(SolverVariable$Type.c);
        int i = this.a + 1;
        this.a = i;
        this.h++;
        c0131dmA.b = i;
        ((C0131dm[]) this.k.d)[i] = c0131dmA;
        return c0131dmA;
    }

    public final void n() {
        int i = this.c * 2;
        this.c = i;
        this.e = (A2[]) Arrays.copyOf(this.e, i);
        R7 r7 = this.k;
        r7.d = (C0131dm[]) Arrays.copyOf((C0131dm[]) r7.d, this.c);
        int i2 = this.c;
        this.g = new boolean[i2];
        this.d = i2;
        this.j = i2;
    }

    public final void o(Fi fi) {
        R7 r7;
        for (int i = 0; i < this.i; i++) {
            A2 a2 = this.e[i];
            SolverVariable$Type solverVariable$Type = a2.a.i;
            SolverVariable$Type solverVariable$Type2 = SolverVariable$Type.b;
            if (solverVariable$Type != solverVariable$Type2) {
                float f = 0.0f;
                if (a2.b < 0.0f) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        int i3 = 1;
                        i2++;
                        float f2 = Float.MAX_VALUE;
                        int i4 = 0;
                        int i5 = -1;
                        int i6 = -1;
                        int i7 = 0;
                        while (true) {
                            int i8 = this.i;
                            r7 = this.k;
                            if (i4 >= i8) {
                                break;
                            }
                            A2 a3 = this.e[i4];
                            if (a3.a.i != solverVariable$Type2 && !a3.e && a3.b < f) {
                                int i9 = i3;
                                while (i9 < this.h) {
                                    C0131dm c0131dm = ((C0131dm[]) r7.d)[i9];
                                    float f3 = f;
                                    float fE = a3.d.e(c0131dm);
                                    if (fE > f3) {
                                        for (int i10 = 0; i10 < 9; i10++) {
                                            float f4 = c0131dm.g[i10] / fE;
                                            if ((f4 < f2 && i10 == i7) || i10 > i7) {
                                                i7 = i10;
                                                f2 = f4;
                                                i5 = i4;
                                                i6 = i9;
                                            }
                                        }
                                    }
                                    i9++;
                                    f = f3;
                                }
                            }
                            i4++;
                            f = f;
                            i3 = 1;
                        }
                        float f5 = f;
                        if (i5 != -1) {
                            A2 a4 = this.e[i5];
                            a4.a.c = -1;
                            a4.f(((C0131dm[]) r7.d)[i6]);
                            C0131dm c0131dm2 = a4.a;
                            c0131dm2.c = i5;
                            c0131dm2.d(a4);
                        } else {
                            z = true;
                        }
                        if (i2 > this.h / 2) {
                            z = true;
                        }
                        f = f5;
                    }
                    break;
                }
            }
        }
        p(fi);
        for (int i11 = 0; i11 < this.i; i11++) {
            A2 a5 = this.e[i11];
            a5.a.e = a5.b;
        }
    }

    public final void p(A2 a2) {
        for (int i = 0; i < this.h; i++) {
            this.g[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.h * 2) {
                return;
            }
            C0131dm c0131dm = a2.a;
            if (c0131dm != null) {
                this.g[c0131dm.b] = true;
            }
            C0131dm c0131dmD = a2.d(this.g);
            if (c0131dmD != null) {
                boolean[] zArr = this.g;
                int i3 = c0131dmD.b;
                if (zArr[i3]) {
                    return;
                } else {
                    zArr[i3] = true;
                }
            }
            if (c0131dmD != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.i; i5++) {
                    A2 a3 = this.e[i5];
                    if (a3.a.i != SolverVariable$Type.b && !a3.e && a3.d.f(c0131dmD)) {
                        float fE = a3.d.e(c0131dmD);
                        if (fE < 0.0f) {
                            float f2 = (-a3.b) / fE;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    A2 a4 = this.e[i4];
                    a4.a.c = -1;
                    a4.f(c0131dmD);
                    C0131dm c0131dm2 = a4.a;
                    c0131dm2.c = i4;
                    c0131dm2.d(a4);
                }
            } else {
                z = true;
            }
        }
    }

    public final void q() {
        boolean z = p;
        R7 r7 = this.k;
        int i = 0;
        if (z) {
            while (true) {
                A2[] a2Arr = this.e;
                if (i >= a2Arr.length) {
                    return;
                }
                A2 a2 = a2Arr[i];
                if (a2 != null) {
                    ((C0544si) r7.a).b(a2);
                }
                this.e[i] = null;
                i++;
            }
        } else {
            while (true) {
                A2[] a2Arr2 = this.e;
                if (i >= a2Arr2.length) {
                    return;
                }
                A2 a3 = a2Arr2[i];
                if (a3 != null) {
                    ((C0544si) r7.b).b(a3);
                }
                this.e[i] = null;
                i++;
            }
        }
    }

    public final void r() {
        R7 r7;
        int i = 0;
        while (true) {
            r7 = this.k;
            C0131dm[] c0131dmArr = (C0131dm[]) r7.d;
            if (i >= c0131dmArr.length) {
                break;
            }
            C0131dm c0131dm = c0131dmArr[i];
            if (c0131dm != null) {
                c0131dm.c();
            }
            i++;
        }
        C0544si c0544si = (C0544si) r7.c;
        C0131dm[] c0131dmArr2 = this.l;
        int length = this.m;
        c0544si.getClass();
        if (length > c0131dmArr2.length) {
            length = c0131dmArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            C0131dm c0131dm2 = c0131dmArr2[i2];
            int i3 = c0544si.c;
            Object[] objArr = c0544si.b;
            if (i3 < objArr.length) {
                objArr[i3] = c0131dm2;
                c0544si.c = i3 + 1;
            }
        }
        this.m = 0;
        Arrays.fill((C0131dm[]) r7.d, (Object) null);
        this.a = 0;
        Fi fi = this.b;
        fi.h = 0;
        fi.b = 0.0f;
        this.h = 1;
        for (int i4 = 0; i4 < this.i; i4++) {
            this.e[i4].getClass();
        }
        q();
        this.i = 0;
        if (p) {
            this.n = new C0652we(r7);
        } else {
            this.n = new A2(r7);
        }
    }
}
