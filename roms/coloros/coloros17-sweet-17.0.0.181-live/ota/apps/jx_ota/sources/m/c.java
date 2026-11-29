package m;

import androidx.constraintlayout.solver.SolverVariable$Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public b d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f11476a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11477b = 0.0f;
    public ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11478e = false;

    public c(jc.i iVar) {
        this.d = new a(this, iVar);
    }

    public final void a(e eVar, int i9) {
        this.d.f(eVar.i(i9), 1.0f);
        this.d.f(eVar.i(i9), -1.0f);
    }

    public final void b(i iVar, i iVar2, i iVar3, int i9) {
        boolean z10 = false;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z10 = true;
            }
            this.f11477b = i9;
        }
        if (z10) {
            this.d.f(iVar, 1.0f);
            this.d.f(iVar2, -1.0f);
            this.d.f(iVar3, -1.0f);
        } else {
            this.d.f(iVar, -1.0f);
            this.d.f(iVar2, 1.0f);
            this.d.f(iVar3, 1.0f);
        }
    }

    public final void c(i iVar, i iVar2, i iVar3, int i9) {
        boolean z10 = false;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z10 = true;
            }
            this.f11477b = i9;
        }
        if (z10) {
            this.d.f(iVar, 1.0f);
            this.d.f(iVar2, -1.0f);
            this.d.f(iVar3, 1.0f);
        } else {
            this.d.f(iVar, -1.0f);
            this.d.f(iVar2, 1.0f);
            this.d.f(iVar3, -1.0f);
        }
    }

    public i d(boolean[] zArr) {
        return e(zArr, null);
    }

    public final i e(boolean[] zArr, i iVar) {
        SolverVariable$Type solverVariable$Type;
        int iE = this.d.e();
        i iVar2 = null;
        float f3 = 0.0f;
        for (int i9 = 0; i9 < iE; i9++) {
            float fA = this.d.a(i9);
            if (fA < 0.0f) {
                i iVarG = this.d.g(i9);
                if ((zArr == null || !zArr[iVarG.f11500b]) && iVarG != iVar && (((solverVariable$Type = iVarG.f11505i) == SolverVariable$Type.SLACK || solverVariable$Type == SolverVariable$Type.ERROR) && fA < f3)) {
                    f3 = fA;
                    iVar2 = iVarG;
                }
            }
        }
        return iVar2;
    }

    public final void f(i iVar) {
        i iVar2 = this.f11476a;
        if (iVar2 != null) {
            this.d.f(iVar2, -1.0f);
            this.f11476a = null;
        }
        float fJ = this.d.j(iVar, true) * (-1.0f);
        this.f11476a = iVar;
        if (fJ == 1.0f) {
            return;
        }
        this.f11477b /= fJ;
        this.d.h(fJ);
    }

    public final void g(i iVar, boolean z10) {
        if (iVar.f11502f) {
            float fD = this.d.d(iVar);
            this.f11477b = (iVar.f11501e * fD) + this.f11477b;
            this.d.j(iVar, z10);
            if (z10) {
                iVar.b(this);
            }
        }
    }

    public void h(c cVar, boolean z10) {
        float fI = this.d.i(cVar, z10);
        this.f11477b = (cVar.f11477b * fI) + this.f11477b;
        if (z10) {
            cVar.f11476a.b(this);
        }
    }

    public String toString() {
        boolean z10;
        String strL = androidx.view.e.l(this.f11476a == null ? "0" : "" + this.f11476a, " = ");
        if (this.f11477b != 0.0f) {
            StringBuilder sbS = androidx.view.e.s(strL);
            sbS.append(this.f11477b);
            strL = sbS.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iE = this.d.e();
        for (int i9 = 0; i9 < iE; i9++) {
            i iVarG = this.d.g(i9);
            if (iVarG != null) {
                float fA = this.d.a(i9);
                if (fA != 0.0f) {
                    String string = iVarG.toString();
                    if (z10) {
                        if (fA > 0.0f) {
                            strL = androidx.view.e.l(strL, " + ");
                        } else {
                            strL = androidx.view.e.l(strL, " - ");
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        strL = androidx.view.e.l(strL, "- ");
                        fA *= -1.0f;
                    }
                    strL = fA == 1.0f ? androidx.view.e.l(strL, string) : strL + fA + " " + string;
                    z10 = true;
                }
            }
        }
        return !z10 ? androidx.view.e.l(strL, "0.0") : strL;
    }
}
