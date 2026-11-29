package m;

import androidx.constraintlayout.solver.SolverVariable$Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f11479o = 1000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f11480p = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f11482b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c[] f11483e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final jc.i f11489k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f11492n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11481a = 0;
    public int c = 32;
    public int d = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11484f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f11485g = new boolean[32];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11486h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11487i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11488j = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i[] f11490l = new i[f11479o];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11491m = 0;

    public e() {
        this.f11483e = null;
        this.f11483e = new c[32];
        q();
        jc.i iVar = new jc.i();
        iVar.f10448a = new androidx.core.util.e();
        iVar.f10449b = new androidx.core.util.e();
        iVar.c = new androidx.core.util.e();
        iVar.d = new i[32];
        this.f11489k = iVar;
        h hVar = new h(iVar);
        hVar.f11495f = new i[128];
        hVar.f11496g = new i[128];
        hVar.f11497h = 0;
        hVar.f11498i = new g(hVar);
        this.f11482b = hVar;
        if (f11480p) {
            this.f11492n = new d(iVar);
        } else {
            this.f11492n = new c(iVar);
        }
    }

    public static int m(Object obj) {
        i iVar = ((n.d) obj).f11689g;
        if (iVar != null) {
            return (int) (iVar.f11501e + 0.5f);
        }
        return 0;
    }

    public final i a(SolverVariable$Type solverVariable$Type) {
        i iVar = (i) ((androidx.core.util.e) this.f11489k.c).b();
        if (iVar == null) {
            iVar = new i(solverVariable$Type);
            iVar.f11505i = solverVariable$Type;
        } else {
            iVar.c();
            iVar.f11505i = solverVariable$Type;
        }
        int i9 = this.f11491m;
        int i10 = f11479o;
        if (i9 >= i10) {
            int i11 = i10 * 2;
            f11479o = i11;
            this.f11490l = (i[]) Arrays.copyOf(this.f11490l, i11);
        }
        i[] iVarArr = this.f11490l;
        int i12 = this.f11491m;
        this.f11491m = i12 + 1;
        iVarArr[i12] = iVar;
        return iVar;
    }

    public final void b(i iVar, i iVar2, int i9, float f3, i iVar3, i iVar4, int i10, int i11) {
        c cVarK = k();
        if (iVar2 == iVar3) {
            cVarK.d.f(iVar, 1.0f);
            cVarK.d.f(iVar4, 1.0f);
            cVarK.d.f(iVar2, -2.0f);
        } else if (f3 == 0.5f) {
            cVarK.d.f(iVar, 1.0f);
            cVarK.d.f(iVar2, -1.0f);
            cVarK.d.f(iVar3, -1.0f);
            cVarK.d.f(iVar4, 1.0f);
            if (i9 > 0 || i10 > 0) {
                cVarK.f11477b = (-i9) + i10;
            }
        } else if (f3 <= 0.0f) {
            cVarK.d.f(iVar, -1.0f);
            cVarK.d.f(iVar2, 1.0f);
            cVarK.f11477b = i9;
        } else if (f3 >= 1.0f) {
            cVarK.d.f(iVar4, -1.0f);
            cVarK.d.f(iVar3, 1.0f);
            cVarK.f11477b = -i10;
        } else {
            float f10 = 1.0f - f3;
            cVarK.d.f(iVar, f10 * 1.0f);
            cVarK.d.f(iVar2, f10 * (-1.0f));
            cVarK.d.f(iVar3, (-1.0f) * f3);
            cVarK.d.f(iVar4, 1.0f * f3);
            if (i9 > 0 || i10 > 0) {
                cVarK.f11477b = (i10 * f3) + ((-i9) * f10);
            }
        }
        if (i11 != 8) {
            cVarK.a(this, i11);
        }
        c(cVarK);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00df  */
    public final void c(c cVar) {
        boolean z10;
        boolean z11;
        i iVarE;
        ArrayList<i> arrayList;
        boolean z12 = true;
        if (this.f11487i + 1 >= this.f11488j || this.f11486h + 1 >= this.d) {
            n();
        }
        if (cVar.f11478e) {
            z10 = false;
        } else {
            if (this.f11483e.length != 0) {
                boolean z13 = false;
                while (!z13) {
                    int iE = cVar.d.e();
                    int i9 = 0;
                    while (true) {
                        arrayList = cVar.c;
                        if (i9 >= iE) {
                            break;
                        }
                        i iVarG = cVar.d.g(i9);
                        if (iVarG.c != -1 || iVarG.f11502f) {
                            arrayList.add(iVarG);
                        }
                        i9++;
                    }
                    if (arrayList.size() > 0) {
                        for (i iVar : arrayList) {
                            if (iVar.f11502f) {
                                cVar.g(iVar, true);
                            } else {
                                cVar.h(this.f11483e[iVar.c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z13 = true;
                    }
                }
            }
            if (cVar.f11476a == null && cVar.f11477b == 0.0f && cVar.d.e() == 0) {
                return;
            }
            float f3 = cVar.f11477b;
            if (f3 < 0.0f) {
                cVar.f11477b = f3 * (-1.0f);
                cVar.d.k();
            }
            int iE2 = cVar.d.e();
            float f10 = 0.0f;
            float f11 = 0.0f;
            i iVar2 = null;
            i iVar3 = null;
            boolean z14 = false;
            boolean z15 = false;
            for (int i10 = 0; i10 < iE2; i10++) {
                float fA = cVar.d.a(i10);
                i iVarG2 = cVar.d.g(i10);
                if (iVarG2.f11505i == SolverVariable$Type.UNRESTRICTED) {
                    if (iVar2 == null) {
                        if (iVarG2.f11508l <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        iVar2 = iVarG2;
                        f10 = fA;
                    } else {
                        if (f10 > fA) {
                            if (iVarG2.f11508l > 1) {
                                z14 = false;
                            }
                            iVar2 = iVarG2;
                            f10 = fA;
                        } else if (z14 || iVarG2.f11508l > 1) {
                        }
                        z14 = true;
                        iVar2 = iVarG2;
                        f10 = fA;
                    }
                } else if (iVar2 == null && fA < 0.0f) {
                    if (iVar3 == null) {
                        if (iVarG2.f11508l <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        iVar3 = iVarG2;
                        f11 = fA;
                    } else {
                        if (f11 > fA) {
                            if (iVarG2.f11508l > 1) {
                                z15 = false;
                            }
                            iVar3 = iVarG2;
                            f11 = fA;
                        } else if (z15 || iVarG2.f11508l > 1) {
                        }
                        z15 = true;
                        iVar3 = iVarG2;
                        f11 = fA;
                    }
                }
            }
            if (iVar2 == null) {
                iVar2 = iVar3;
            }
            if (iVar2 == null) {
                z11 = true;
            } else {
                cVar.f(iVar2);
                z11 = false;
            }
            if (cVar.d.e() == 0) {
                cVar.f11478e = true;
            }
            if (z11) {
                if (this.f11486h + 1 >= this.d) {
                    n();
                }
                i iVarA = a(SolverVariable$Type.SLACK);
                int i11 = this.f11481a + 1;
                this.f11481a = i11;
                this.f11486h++;
                iVarA.f11500b = i11;
                ((i[]) this.f11489k.d)[i11] = iVarA;
                cVar.f11476a = iVarA;
                h(cVar);
                c cVar2 = this.f11492n;
                cVar2.f11476a = null;
                cVar2.d.clear();
                for (int i12 = 0; i12 < cVar.d.e(); i12++) {
                    cVar2.d.b(cVar.d.g(i12), cVar.d.a(i12), true);
                }
                p(this.f11492n);
                if (iVarA.c == -1) {
                    if (cVar.f11476a == iVarA && (iVarE = cVar.e(null, iVarA)) != null) {
                        cVar.f(iVarE);
                    }
                    if (!cVar.f11478e) {
                        cVar.f11476a.d(cVar);
                    }
                    this.f11487i--;
                }
            } else {
                z12 = false;
            }
            i iVar4 = cVar.f11476a;
            if (iVar4 == null) {
                return;
            }
            if (iVar4.f11505i != SolverVariable$Type.UNRESTRICTED && cVar.f11477b < 0.0f) {
                return;
            } else {
                z10 = z12;
            }
        }
        if (z10) {
            return;
        }
        h(cVar);
    }

    public final void d(i iVar, int i9) {
        int i10 = iVar.c;
        if (i10 == -1) {
            iVar.f11501e = i9;
            iVar.f11502f = true;
            int i11 = iVar.f11507k;
            for (int i12 = 0; i12 < i11; i12++) {
                iVar.f11506j[i12].g(iVar, false);
            }
            iVar.f11507k = 0;
            return;
        }
        if (i10 == -1) {
            c cVarK = k();
            cVarK.f11476a = iVar;
            float f3 = i9;
            iVar.f11501e = f3;
            cVarK.f11477b = f3;
            cVarK.f11478e = true;
            c(cVarK);
            return;
        }
        c cVar = this.f11483e[i10];
        if (cVar.f11478e) {
            cVar.f11477b = i9;
            return;
        }
        if (cVar.d.e() == 0) {
            cVar.f11478e = true;
            cVar.f11477b = i9;
            return;
        }
        c cVarK2 = k();
        if (i9 < 0) {
            cVarK2.f11477b = i9 * (-1);
            cVarK2.d.f(iVar, 1.0f);
        } else {
            cVarK2.f11477b = i9;
            cVarK2.d.f(iVar, -1.0f);
        }
        c(cVarK2);
    }

    public final void e(i iVar, i iVar2, int i9, int i10) {
        boolean z10 = false;
        if (i10 == 8 && iVar2.f11502f && iVar.c == -1) {
            iVar.f11501e = iVar2.f11501e + i9;
            iVar.f11502f = true;
            int i11 = iVar.f11507k;
            for (int i12 = 0; i12 < i11; i12++) {
                iVar.f11506j[i12].g(iVar, false);
            }
            iVar.f11507k = 0;
            return;
        }
        c cVarK = k();
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z10 = true;
            }
            cVarK.f11477b = i9;
        }
        if (z10) {
            cVarK.d.f(iVar, 1.0f);
            cVarK.d.f(iVar2, -1.0f);
        } else {
            cVarK.d.f(iVar, -1.0f);
            cVarK.d.f(iVar2, 1.0f);
        }
        if (i10 != 8) {
            cVarK.a(this, i10);
        }
        c(cVarK);
    }

    public final void f(i iVar, i iVar2, int i9, int i10) {
        c cVarK = k();
        i iVarL = l();
        iVarL.d = 0;
        cVarK.b(iVar, iVar2, iVarL, i9);
        if (i10 != 8) {
            cVarK.d.f(i(i10), (int) (cVarK.d.d(iVarL) * (-1.0f)));
        }
        c(cVarK);
    }

    public final void g(i iVar, i iVar2, int i9, int i10) {
        c cVarK = k();
        i iVarL = l();
        iVarL.d = 0;
        cVarK.c(iVar, iVar2, iVarL, i9);
        if (i10 != 8) {
            cVarK.d.f(i(i10), (int) (cVarK.d.d(iVarL) * (-1.0f)));
        }
        c(cVarK);
    }

    public final void h(c cVar) {
        boolean z10 = f11480p;
        jc.i iVar = this.f11489k;
        if (z10) {
            c cVar2 = this.f11483e[this.f11487i];
            if (cVar2 != null) {
                ((androidx.core.util.e) iVar.f10448a).c(cVar2);
            }
        } else {
            c cVar3 = this.f11483e[this.f11487i];
            if (cVar3 != null) {
                ((androidx.core.util.e) iVar.f10449b).c(cVar3);
            }
        }
        c[] cVarArr = this.f11483e;
        int i9 = this.f11487i;
        cVarArr[i9] = cVar;
        i iVar2 = cVar.f11476a;
        iVar2.c = i9;
        this.f11487i = i9 + 1;
        iVar2.d(cVar);
    }

    public final i i(int i9) {
        if (this.f11486h + 1 >= this.d) {
            n();
        }
        i iVarA = a(SolverVariable$Type.ERROR);
        int i10 = this.f11481a + 1;
        this.f11481a = i10;
        this.f11486h++;
        iVarA.f11500b = i10;
        iVarA.d = i9;
        ((i[]) this.f11489k.d)[i10] = iVarA;
        h hVar = this.f11482b;
        hVar.f11498i.f11493a = iVarA;
        float[] fArr = iVarA.f11504h;
        Arrays.fill(fArr, 0.0f);
        fArr[iVarA.d] = 1.0f;
        hVar.i(iVarA);
        return iVarA;
    }

    public final i j(Object obj) {
        i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f11486h + 1 >= this.d) {
            n();
        }
        if (obj instanceof n.d) {
            n.d dVar = (n.d) obj;
            iVar = dVar.f11689g;
            if (iVar == null) {
                dVar.i();
                iVar = dVar.f11689g;
            }
            int i9 = iVar.f11500b;
            jc.i iVar2 = this.f11489k;
            if (i9 == -1 || i9 > this.f11481a || ((i[]) iVar2.d)[i9] == null) {
                if (i9 != -1) {
                    iVar.c();
                }
                int i10 = this.f11481a + 1;
                this.f11481a = i10;
                this.f11486h++;
                iVar.f11500b = i10;
                iVar.f11505i = SolverVariable$Type.UNRESTRICTED;
                ((i[]) iVar2.d)[i10] = iVar;
            }
        }
        return iVar;
    }

    public final c k() {
        boolean z10 = f11480p;
        jc.i iVar = this.f11489k;
        if (z10) {
            c cVar = (c) ((androidx.core.util.e) iVar.f10448a).b();
            if (cVar == null) {
                return new d(iVar);
            }
            cVar.f11476a = null;
            cVar.d.clear();
            cVar.f11477b = 0.0f;
            cVar.f11478e = false;
            return cVar;
        }
        c cVar2 = (c) ((androidx.core.util.e) iVar.f10449b).b();
        if (cVar2 == null) {
            return new c(iVar);
        }
        cVar2.f11476a = null;
        cVar2.d.clear();
        cVar2.f11477b = 0.0f;
        cVar2.f11478e = false;
        return cVar2;
    }

    public final i l() {
        if (this.f11486h + 1 >= this.d) {
            n();
        }
        i iVarA = a(SolverVariable$Type.SLACK);
        int i9 = this.f11481a + 1;
        this.f11481a = i9;
        this.f11486h++;
        iVarA.f11500b = i9;
        ((i[]) this.f11489k.d)[i9] = iVarA;
        return iVarA;
    }

    public final void n() {
        int i9 = this.c * 2;
        this.c = i9;
        this.f11483e = (c[]) Arrays.copyOf(this.f11483e, i9);
        jc.i iVar = this.f11489k;
        iVar.d = (i[]) Arrays.copyOf((i[]) iVar.d, this.c);
        int i10 = this.c;
        this.f11485g = new boolean[i10];
        this.d = i10;
        this.f11488j = i10;
    }

    public final void o(h hVar) {
        jc.i iVar;
        for (int i9 = 0; i9 < this.f11487i; i9++) {
            c cVar = this.f11483e[i9];
            if (cVar.f11476a.f11505i != SolverVariable$Type.UNRESTRICTED) {
                float f3 = 0.0f;
                if (cVar.f11477b < 0.0f) {
                    boolean z10 = false;
                    int i10 = 0;
                    while (!z10) {
                        int i11 = 1;
                        i10++;
                        float f10 = Float.MAX_VALUE;
                        int i12 = -1;
                        int i13 = -1;
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            int i16 = this.f11487i;
                            iVar = this.f11489k;
                            if (i14 >= i16) {
                                break;
                            }
                            c cVar2 = this.f11483e[i14];
                            if (cVar2.f11476a.f11505i != SolverVariable$Type.UNRESTRICTED && !cVar2.f11478e && cVar2.f11477b < f3) {
                                int i17 = i11;
                                while (i17 < this.f11486h) {
                                    i iVar2 = ((i[]) iVar.d)[i17];
                                    float fD = cVar2.d.d(iVar2);
                                    if (fD > f3) {
                                        for (int i18 = 0; i18 < 9; i18++) {
                                            float f11 = iVar2.f11503g[i18] / fD;
                                            if ((f11 < f10 && i18 == i15) || i18 > i15) {
                                                i15 = i18;
                                                f10 = f11;
                                                i12 = i14;
                                                i13 = i17;
                                            }
                                        }
                                    }
                                    i17++;
                                    f3 = 0.0f;
                                }
                            }
                            i14++;
                            f3 = 0.0f;
                            i11 = 1;
                        }
                        if (i12 != -1) {
                            c cVar3 = this.f11483e[i12];
                            cVar3.f11476a.c = -1;
                            cVar3.f(((i[]) iVar.d)[i13]);
                            i iVar3 = cVar3.f11476a;
                            iVar3.c = i12;
                            iVar3.d(cVar3);
                        } else {
                            z10 = true;
                        }
                        if (i10 > this.f11486h / 2) {
                            z10 = true;
                        }
                        f3 = 0.0f;
                    }
                    break;
                }
            }
        }
        p(hVar);
        for (int i19 = 0; i19 < this.f11487i; i19++) {
            c cVar4 = this.f11483e[i19];
            cVar4.f11476a.f11501e = cVar4.f11477b;
        }
    }

    public final void p(c cVar) {
        for (int i9 = 0; i9 < this.f11486h; i9++) {
            this.f11485g[i9] = false;
        }
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            i10++;
            if (i10 >= this.f11486h * 2) {
                return;
            }
            i iVar = cVar.f11476a;
            if (iVar != null) {
                this.f11485g[iVar.f11500b] = true;
            }
            i iVarD = cVar.d(this.f11485g);
            if (iVarD != null) {
                boolean[] zArr = this.f11485g;
                int i11 = iVarD.f11500b;
                if (zArr[i11]) {
                    return;
                } else {
                    zArr[i11] = true;
                }
            }
            if (iVarD != null) {
                float f3 = Float.MAX_VALUE;
                int i12 = -1;
                for (int i13 = 0; i13 < this.f11487i; i13++) {
                    c cVar2 = this.f11483e[i13];
                    if (cVar2.f11476a.f11505i != SolverVariable$Type.UNRESTRICTED && !cVar2.f11478e && cVar2.d.c(iVarD)) {
                        float fD = cVar2.d.d(iVarD);
                        if (fD < 0.0f) {
                            float f10 = (-cVar2.f11477b) / fD;
                            if (f10 < f3) {
                                i12 = i13;
                                f3 = f10;
                            }
                        }
                    }
                }
                if (i12 > -1) {
                    c cVar3 = this.f11483e[i12];
                    cVar3.f11476a.c = -1;
                    cVar3.f(iVarD);
                    i iVar2 = cVar3.f11476a;
                    iVar2.c = i12;
                    iVar2.d(cVar3);
                }
            } else {
                z10 = true;
            }
        }
    }

    public final void q() {
        boolean z10 = f11480p;
        jc.i iVar = this.f11489k;
        int i9 = 0;
        if (z10) {
            while (true) {
                c[] cVarArr = this.f11483e;
                if (i9 >= cVarArr.length) {
                    return;
                }
                c cVar = cVarArr[i9];
                if (cVar != null) {
                    ((androidx.core.util.e) iVar.f10448a).c(cVar);
                }
                this.f11483e[i9] = null;
                i9++;
            }
        } else {
            while (true) {
                c[] cVarArr2 = this.f11483e;
                if (i9 >= cVarArr2.length) {
                    return;
                }
                c cVar2 = cVarArr2[i9];
                if (cVar2 != null) {
                    ((androidx.core.util.e) iVar.f10449b).c(cVar2);
                }
                this.f11483e[i9] = null;
                i9++;
            }
        }
    }

    public final void r() {
        jc.i iVar;
        int i9 = 0;
        while (true) {
            iVar = this.f11489k;
            i[] iVarArr = (i[]) iVar.d;
            if (i9 >= iVarArr.length) {
                break;
            }
            i iVar2 = iVarArr[i9];
            if (iVar2 != null) {
                iVar2.c();
            }
            i9++;
        }
        androidx.core.util.e eVar = (androidx.core.util.e) iVar.c;
        i[] iVarArr2 = this.f11490l;
        int length = this.f11491m;
        eVar.getClass();
        if (length > iVarArr2.length) {
            length = iVarArr2.length;
        }
        for (int i10 = 0; i10 < length; i10++) {
            i iVar3 = iVarArr2[i10];
            int i11 = eVar.c;
            Object[] objArr = eVar.f1377b;
            if (i11 < objArr.length) {
                objArr[i11] = iVar3;
                eVar.c = i11 + 1;
            }
        }
        this.f11491m = 0;
        Arrays.fill((i[]) iVar.d, (Object) null);
        this.f11481a = 0;
        h hVar = this.f11482b;
        hVar.f11497h = 0;
        hVar.f11477b = 0.0f;
        this.f11486h = 1;
        for (int i12 = 0; i12 < this.f11487i; i12++) {
            this.f11483e[i12].getClass();
        }
        q();
        this.f11487i = 0;
        if (f11480p) {
            this.f11492n = new d(iVar);
        } else {
            this.f11492n = new c(iVar);
        }
    }
}
