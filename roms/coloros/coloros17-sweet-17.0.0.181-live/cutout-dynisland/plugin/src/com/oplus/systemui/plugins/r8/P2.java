package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public final class P2 extends E7 {
    public E7[] d0;
    public int e0;
    public int f0;
    public boolean g0;
    public int h0;

    @Override // com.oplus.systemui.plugins.r8.E7
    public final void a(C0680xe c0680xe) {
        boolean z;
        int i;
        C0478q7[] c0478q7Arr = this.F;
        C0478q7 c0478q7 = this.x;
        c0478q7Arr[0] = c0478q7;
        C0478q7 c0478q8 = this.y;
        int i2 = 2;
        c0478q7Arr[2] = c0478q8;
        C0478q7 c0478q9 = this.z;
        c0478q7Arr[1] = c0478q9;
        C0478q7 c0478q10 = this.A;
        c0478q7Arr[3] = c0478q10;
        for (C0478q7 c0478q11 : c0478q7Arr) {
            c0478q11.g = c0680xe.j(c0478q11);
        }
        int i3 = this.f0;
        if (i3 < 0 || i3 >= 4) {
            return;
        }
        C0478q7 c0478q12 = c0478q7Arr[i3];
        int i4 = 0;
        while (true) {
            if (i4 >= this.e0) {
                z = false;
                break;
            }
            E7 e7 = this.d0[i4];
            if (this.g0 || e7.b()) {
                int i5 = this.f0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                if (((i5 == 0 || i5 == 1) && e7.I[0] == constraintWidget$DimensionBehaviour && e7.x.d != null && e7.z.d != null) || ((i5 == 2 || i5 == 3) && e7.I[1] == constraintWidget$DimensionBehaviour && e7.y.d != null && e7.A.d != null)) {
                    z = true;
                    break;
                }
            }
            i4++;
        }
        boolean z2 = c0478q7.c() || c0478q9.c();
        boolean z3 = c0478q8.c() || c0478q10.c();
        int i6 = (z || !(((i = this.f0) == 0 && z2) || ((i == 2 && z3) || ((i == 1 && z2) || (i == 3 && z3))))) ? 4 : 5;
        int i7 = 0;
        while (i7 < this.e0) {
            E7 e8 = this.d0[i7];
            if (this.g0 || e8.b()) {
                C0131dm c0131dmJ = c0680xe.j(e8.F[this.f0]);
                int i8 = this.f0;
                C0478q7 c0478q13 = e8.F[i8];
                c0478q13.g = c0131dmJ;
                C0478q7 c0478q14 = c0478q13.d;
                int i9 = (c0478q14 == null || c0478q14.b != this) ? 0 : c0478q13.e;
                if (i8 == 0 || i8 == i2) {
                    C0131dm c0131dm = c0478q12.g;
                    int i10 = this.h0 - i9;
                    A2 a2K = c0680xe.k();
                    C0131dm c0131dmL = c0680xe.l();
                    c0131dmL.d = 0;
                    a2K.c(c0131dm, c0131dmJ, c0131dmL, i10);
                    c0680xe.c(a2K);
                } else {
                    C0131dm c0131dm2 = c0478q12.g;
                    int i11 = this.h0 + i9;
                    A2 a2K2 = c0680xe.k();
                    C0131dm c0131dmL2 = c0680xe.l();
                    c0131dmL2.d = 0;
                    a2K2.b(c0131dm2, c0131dmJ, c0131dmL2, i11);
                    c0680xe.c(a2K2);
                }
                c0680xe.e(c0478q12.g, c0131dmJ, this.h0 + i9, i6);
            }
            i7++;
            i2 = 2;
        }
        int i12 = this.f0;
        if (i12 == 0) {
            c0680xe.e(c0478q9.g, c0478q7.g, 0, 8);
            c0680xe.e(c0478q7.g, this.J.z.g, 0, 4);
            c0680xe.e(c0478q7.g, this.J.x.g, 0, 0);
            return;
        }
        if (i12 == 1) {
            c0680xe.e(c0478q7.g, c0478q9.g, 0, 8);
            c0680xe.e(c0478q7.g, this.J.x.g, 0, 4);
            c0680xe.e(c0478q7.g, this.J.z.g, 0, 0);
        } else if (i12 == 2) {
            c0680xe.e(c0478q10.g, c0478q8.g, 0, 8);
            c0680xe.e(c0478q8.g, this.J.A.g, 0, 4);
            c0680xe.e(c0478q8.g, this.J.y.g, 0, 0);
        } else if (i12 == 3) {
            c0680xe.e(c0478q8.g, c0478q10.g, 0, 8);
            c0680xe.e(c0478q8.g, this.J.y.g, 0, 4);
            c0680xe.e(c0478q8.g, this.J.A.g, 0, 0);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final boolean b() {
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final String toString() {
        String strJ = com.heytap.log.a.j(new StringBuilder("[Barrier] "), this.X, " {");
        for (int i = 0; i < this.e0; i++) {
            E7 e7 = this.d0[i];
            if (i > 0) {
                strJ = com.heytap.log.a.f(strJ, ", ");
            }
            StringBuilder sbM = com.heytap.log.a.m(strJ);
            sbM.append(e7.X);
            strJ = sbM.toString();
        }
        return com.heytap.log.a.f(strJ, "}");
    }
}
