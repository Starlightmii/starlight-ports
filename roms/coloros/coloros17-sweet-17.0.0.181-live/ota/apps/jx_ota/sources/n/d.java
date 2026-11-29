package n;

import androidx.constraintlayout.solver.SolverVariable$Type;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f11686b;
    public final ConstraintAnchor$Type c;
    public d d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m.i f11689g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f11685a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11687e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11688f = -1;

    public d(f fVar, ConstraintAnchor$Type constraintAnchor$Type) {
        this.f11686b = fVar;
        this.c = constraintAnchor$Type;
    }

    public final void a(d dVar, int i9) {
        b(dVar, i9, -1, false);
    }

    public final boolean b(d dVar, int i9, int i10, boolean z10) {
        if (dVar == null) {
            h();
            return true;
        }
        if (!z10 && !g(dVar)) {
            return false;
        }
        this.d = dVar;
        if (dVar.f11685a == null) {
            dVar.f11685a = new HashSet();
        }
        this.d.f11685a.add(this);
        if (i9 > 0) {
            this.f11687e = i9;
        } else {
            this.f11687e = 0;
        }
        this.f11688f = i10;
        return true;
    }

    public final int c() {
        d dVar;
        if (this.f11686b.X == 8) {
            return 0;
        }
        int i9 = this.f11688f;
        return (i9 <= -1 || (dVar = this.d) == null || dVar.f11686b.X != 8) ? this.f11687e : i9;
    }

    public final d d() {
        int[] iArr = c.f11684a;
        ConstraintAnchor$Type constraintAnchor$Type = this.c;
        int i9 = iArr[constraintAnchor$Type.ordinal()];
        f fVar = this.f11686b;
        switch (i9) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return fVar.A;
            case 3:
                return fVar.f11718y;
            case 4:
                return fVar.B;
            case 5:
                return fVar.f11719z;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final boolean e() {
        HashSet hashSet = this.f11685a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).d().f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.d != null;
    }

    public final boolean g(d dVar) {
        if (dVar == null) {
            return false;
        }
        ConstraintAnchor$Type constraintAnchor$Type = this.c;
        f fVar = dVar.f11686b;
        ConstraintAnchor$Type constraintAnchor$Type2 = dVar.c;
        if (constraintAnchor$Type2 == constraintAnchor$Type) {
            return constraintAnchor$Type != ConstraintAnchor$Type.BASELINE || (fVar.f11717w && this.f11686b.f11717w);
        }
        switch (c.f11684a[constraintAnchor$Type.ordinal()]) {
            case 1:
                return (constraintAnchor$Type2 == ConstraintAnchor$Type.BASELINE || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_X || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = constraintAnchor$Type2 == ConstraintAnchor$Type.LEFT || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT;
                if (fVar instanceof k) {
                    return z10 || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = constraintAnchor$Type2 == ConstraintAnchor$Type.TOP || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM;
                if (fVar instanceof k) {
                    return z11 || constraintAnchor$Type2 == ConstraintAnchor$Type.CENTER_Y;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final void h() {
        HashSet hashSet;
        d dVar = this.d;
        if (dVar != null && (hashSet = dVar.f11685a) != null) {
            hashSet.remove(this);
        }
        this.d = null;
        this.f11687e = 0;
        this.f11688f = -1;
    }

    public final void i() {
        m.i iVar = this.f11689g;
        if (iVar == null) {
            this.f11689g = new m.i(SolverVariable$Type.UNRESTRICTED);
        } else {
            iVar.c();
        }
    }

    public final String toString() {
        return this.f11686b.Y + ":" + this.c.toString();
    }
}
