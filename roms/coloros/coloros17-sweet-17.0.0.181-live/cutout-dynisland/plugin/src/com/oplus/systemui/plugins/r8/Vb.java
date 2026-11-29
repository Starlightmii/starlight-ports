package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Vb extends E7 {
    public float d0 = -1.0f;
    public int e0 = -1;
    public int f0 = -1;
    public C0478q7 g0 = this.y;
    public int h0 = 0;

    public Vb() {
        this.G.clear();
        this.G.add(this.g0);
        int length = this.F.length;
        for (int i = 0; i < length; i++) {
            this.F[i] = this.g0;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final void a(C0680xe c0680xe) {
        F7 f7 = (F7) this.J;
        if (f7 == null) {
            return;
        }
        C0478q7 c0478q7E = f7.e(ConstraintAnchor$Type.b);
        C0478q7 c0478q7E2 = f7.e(ConstraintAnchor$Type.d);
        E7 e7 = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.c;
        boolean z = e7 != null && e7.I[0] == constraintWidget$DimensionBehaviour;
        if (this.h0 == 0) {
            c0478q7E = f7.e(ConstraintAnchor$Type.c);
            c0478q7E2 = f7.e(ConstraintAnchor$Type.e);
            E7 e8 = this.J;
            z = e8 != null && e8.I[1] == constraintWidget$DimensionBehaviour;
        }
        if (this.e0 != -1) {
            C0131dm c0131dmJ = c0680xe.j(this.g0);
            c0680xe.e(c0131dmJ, c0680xe.j(c0478q7E), this.e0, 8);
            if (z) {
                c0680xe.f(c0680xe.j(c0478q7E2), c0131dmJ, 0, 5);
                return;
            }
            return;
        }
        if (this.f0 != -1) {
            C0131dm c0131dmJ2 = c0680xe.j(this.g0);
            C0131dm c0131dmJ3 = c0680xe.j(c0478q7E2);
            c0680xe.e(c0131dmJ2, c0131dmJ3, -this.f0, 8);
            if (z) {
                c0680xe.f(c0131dmJ2, c0680xe.j(c0478q7E), 0, 5);
                c0680xe.f(c0131dmJ3, c0131dmJ2, 0, 5);
                return;
            }
            return;
        }
        if (this.d0 != -1.0f) {
            C0131dm c0131dmJ4 = c0680xe.j(this.g0);
            C0131dm c0131dmJ5 = c0680xe.j(c0478q7E2);
            float f = this.d0;
            A2 a2K = c0680xe.k();
            a2K.d.b(c0131dmJ4, -1.0f);
            a2K.d.b(c0131dmJ5, f);
            c0680xe.c(a2K);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final boolean b() {
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final C0478q7 e(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (constraintAnchor$Type.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.h0 == 1) {
                    return this.g0;
                }
                break;
            case 2:
            case 4:
                if (this.h0 == 0) {
                    return this.g0;
                }
                break;
        }
        throw new AssertionError(constraintAnchor$Type.name());
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final void x(C0680xe c0680xe) {
        if (this.J == null) {
            return;
        }
        C0478q7 c0478q7 = this.g0;
        c0680xe.getClass();
        int iM = C0680xe.m(c0478q7);
        if (this.h0 == 1) {
            this.O = iM;
            this.P = 0;
            s(this.J.g());
            v(0);
            return;
        }
        this.O = 0;
        this.P = iM;
        v(this.J.j());
        s(0);
    }

    public final void y(int i) {
        if (this.h0 == i) {
            return;
        }
        this.h0 = i;
        ArrayList arrayList = this.G;
        arrayList.clear();
        if (this.h0 == 1) {
            this.g0 = this.x;
        } else {
            this.g0 = this.y;
        }
        arrayList.add(this.g0);
        C0478q7[] c0478q7Arr = this.F;
        int length = c0478q7Arr.length;
        for (int i2 = 0; i2 < length; i2++) {
            c0478q7Arr[i2] = this.g0;
        }
    }
}
