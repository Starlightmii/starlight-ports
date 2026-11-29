package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.SolverVariable$Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class A2 {
    public InterfaceC0724z2 d;
    public C0131dm a = null;
    public float b = 0.0f;
    public ArrayList c = new ArrayList();
    public boolean e = false;

    public A2(R7 r7) {
        this.d = new C0500r2(this, r7);
    }

    public final void a(C0680xe c0680xe, int i) {
        this.d.b(c0680xe.i(i), 1.0f);
        this.d.b(c0680xe.i(i), -1.0f);
    }

    public final void b(C0131dm c0131dm, C0131dm c0131dm2, C0131dm c0131dm3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.b(c0131dm, 1.0f);
            this.d.b(c0131dm2, -1.0f);
            this.d.b(c0131dm3, -1.0f);
        } else {
            this.d.b(c0131dm, -1.0f);
            this.d.b(c0131dm2, 1.0f);
            this.d.b(c0131dm3, 1.0f);
        }
    }

    public final void c(C0131dm c0131dm, C0131dm c0131dm2, C0131dm c0131dm3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.b(c0131dm, 1.0f);
            this.d.b(c0131dm2, -1.0f);
            this.d.b(c0131dm3, 1.0f);
        } else {
            this.d.b(c0131dm, -1.0f);
            this.d.b(c0131dm2, 1.0f);
            this.d.b(c0131dm3, -1.0f);
        }
    }

    public C0131dm d(boolean[] zArr) {
        return e(zArr, null);
    }

    public final C0131dm e(boolean[] zArr, C0131dm c0131dm) {
        SolverVariable$Type solverVariable$Type;
        int iD = this.d.d();
        C0131dm c0131dm2 = null;
        float f = 0.0f;
        for (int i = 0; i < iD; i++) {
            float fA = this.d.a(i);
            if (fA < 0.0f) {
                C0131dm c0131dmH = this.d.h(i);
                if ((zArr == null || !zArr[c0131dmH.b]) && c0131dmH != c0131dm && (((solverVariable$Type = c0131dmH.i) == SolverVariable$Type.c || solverVariable$Type == SolverVariable$Type.d) && fA < f)) {
                    f = fA;
                    c0131dm2 = c0131dmH;
                }
            }
        }
        return c0131dm2;
    }

    public final void f(C0131dm c0131dm) {
        C0131dm c0131dm2 = this.a;
        if (c0131dm2 != null) {
            this.d.b(c0131dm2, -1.0f);
            this.a = null;
        }
        float fG = this.d.g(c0131dm, true) * (-1.0f);
        this.a = c0131dm;
        if (fG == 1.0f) {
            return;
        }
        this.b /= fG;
        this.d.i(fG);
    }

    public final void g(C0131dm c0131dm, boolean z) {
        if (c0131dm.f) {
            float fE = this.d.e(c0131dm);
            this.b = (c0131dm.e * fE) + this.b;
            this.d.g(c0131dm, z);
            if (z) {
                c0131dm.b(this);
            }
        }
    }

    public void h(A2 a2, boolean z) {
        float fC = this.d.c(a2, z);
        this.b = (a2.b * fC) + this.b;
        if (z) {
            a2.a.b(this);
        }
    }

    public String toString() {
        boolean z;
        String strF = com.heytap.log.a.f(this.a == null ? "0" : "" + this.a, " = ");
        if (this.b != 0.0f) {
            StringBuilder sbM = com.heytap.log.a.m(strF);
            sbM.append(this.b);
            strF = sbM.toString();
            z = true;
        } else {
            z = false;
        }
        int iD = this.d.d();
        for (int i = 0; i < iD; i++) {
            C0131dm c0131dmH = this.d.h(i);
            if (c0131dmH != null) {
                float fA = this.d.a(i);
                if (fA != 0.0f) {
                    String string = c0131dmH.toString();
                    if (z) {
                        if (fA > 0.0f) {
                            strF = com.heytap.log.a.f(strF, " + ");
                        } else {
                            strF = com.heytap.log.a.f(strF, " - ");
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        strF = com.heytap.log.a.f(strF, "- ");
                        fA *= -1.0f;
                    }
                    strF = fA == 1.0f ? com.heytap.log.a.f(strF, string) : strF + fA + " " + string;
                    z = true;
                }
            }
        }
        return !z ? com.heytap.log.a.f(strF, "0.0") : strF;
    }
}
