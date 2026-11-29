package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.SolverVariable$Type;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import java.util.HashSet;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0478q7 {
    public final E7 b;
    public final ConstraintAnchor$Type c;
    public C0478q7 d;
    public C0131dm g;
    public HashSet a = null;
    public int e = 0;
    public int f = -1;

    public C0478q7(E7 e7, ConstraintAnchor$Type constraintAnchor$Type) {
        this.b = e7;
        this.c = constraintAnchor$Type;
    }

    public final void a(C0478q7 c0478q7, int i, int i2) {
        if (c0478q7 == null) {
            e();
            return;
        }
        this.d = c0478q7;
        if (c0478q7.a == null) {
            c0478q7.a = new HashSet();
        }
        this.d.a.add(this);
        if (i > 0) {
            this.e = i;
        } else {
            this.e = 0;
        }
        this.f = i2;
    }

    public final int b() {
        C0478q7 c0478q7;
        if (this.b.W == 8) {
            return 0;
        }
        int i = this.f;
        return (i <= -1 || (c0478q7 = this.d) == null || c0478q7.b.W != 8) ? this.e : i;
    }

    public final boolean c() {
        C0478q7 c0478q7;
        HashSet<C0478q7> hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        for (C0478q7 c0478q8 : hashSet) {
            ConstraintAnchor$Type constraintAnchor$Type = c0478q8.c;
            int iOrdinal = constraintAnchor$Type.ordinal();
            E7 e7 = c0478q8.b;
            switch (iOrdinal) {
                case 0:
                case 5:
                case 6:
                case 7:
                case 8:
                    c0478q7 = null;
                    break;
                case 1:
                    c0478q7 = e7.z;
                    break;
                case 2:
                    c0478q7 = e7.A;
                    break;
                case 3:
                    c0478q7 = e7.x;
                    break;
                case 4:
                    c0478q7 = e7.y;
                    break;
                default:
                    throw new AssertionError(constraintAnchor$Type.name());
            }
            if (c0478q7.d()) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        return this.d != null;
    }

    public final void e() {
        HashSet hashSet;
        C0478q7 c0478q7 = this.d;
        if (c0478q7 != null && (hashSet = c0478q7.a) != null) {
            hashSet.remove(this);
        }
        this.d = null;
        this.e = 0;
        this.f = -1;
    }

    public final void f() {
        C0131dm c0131dm = this.g;
        if (c0131dm == null) {
            this.g = new C0131dm(SolverVariable$Type.b);
        } else {
            c0131dm.c();
        }
    }

    public final String toString() {
        return this.b.X + ":" + this.c.toString();
    }
}
