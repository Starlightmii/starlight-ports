package d5;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.i0;
import androidx.recyclerview.widget.v1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public COUIRecyclerView f5417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i0 f5419c;
    public a1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f5420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v1 f5421f;

    public static boolean c(Context context) {
        return context != null && context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d1 A[SYNTHETIC] */
    public final View a(a1 a1Var) {
        int iG;
        View viewU;
        int iE;
        int iAbs;
        View view = null;
        if (a1Var.d()) {
            int i7 = this.f5418b;
            int i10 = 0;
            int i11 = Integer.MAX_VALUE;
            if (i7 == 2) {
                androidx.emoji2.text.f fVarB = b(a1Var);
                int iV = a1Var.v();
                if (iV != 0) {
                    int iL = (fVarB.l() / 2) + ((a1) ((i0) fVarB).f1381b).G();
                    while (i10 < iV) {
                        View viewU2 = a1Var.u(i10);
                        int iAbs2 = Math.abs(((a1.A(viewU2) / 2) + a1.z(viewU2)) - iL);
                        if (iAbs2 < i11) {
                            view = viewU2;
                            i11 = iAbs2;
                        }
                        i10++;
                    }
                    return view;
                }
            } else {
                if (i7 == 1) {
                    androidx.emoji2.text.f fVarB2 = b(a1Var);
                    int iV2 = a1Var.v();
                    if (iV2 != 0) {
                        if (a1Var instanceof LinearLayoutManager) {
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) a1Var;
                            View viewR0 = linearLayoutManager.R0(0, linearLayoutManager.v(), true, false);
                            boolean z10 = (viewR0 == null ? -1 : a1.J(viewR0)) == a1Var.D() - 1;
                            View viewR1 = linearLayoutManager.R0(linearLayoutManager.v() - 1, -1, true, false);
                            boolean z11 = (viewR1 != null ? a1.J(viewR1) : -1) == a1Var.D() - 1;
                            if (!z10 && !z11) {
                                if (c(this.f5420e)) {
                                    iG = fVarB2.g();
                                } else {
                                    iG = ((a1) ((i0) fVarB2).f1381b).G();
                                }
                                while (i10 < iV2) {
                                    viewU = a1Var.u(i10);
                                    if (c(this.f5420e)) {
                                        iE = fVarB2.b(viewU);
                                    } else {
                                        iE = fVarB2.e(viewU);
                                    }
                                    iAbs = Math.abs(iE - iG);
                                    if (iAbs < i11) {
                                        view = viewU;
                                        i11 = iAbs;
                                    }
                                    i10++;
                                }
                            }
                        } else {
                            if (c(this.f5420e)) {
                                iG = fVarB2.g();
                            } else {
                                iG = ((a1) ((i0) fVarB2).f1381b).G();
                            }
                            while (i10 < iV2) {
                                viewU = a1Var.u(i10);
                                if (c(this.f5420e)) {
                                    iE = fVarB2.b(viewU);
                                } else {
                                    iE = fVarB2.e(viewU);
                                }
                                iAbs = Math.abs(iE - iG);
                                if (iAbs < i11) {
                                    view = viewU;
                                    i11 = iAbs;
                                }
                                i10++;
                            }
                        }
                    }
                }
            }
        }
        return view;
    }

    public final androidx.emoji2.text.f b(a1 a1Var) {
        i0 i0Var = this.f5419c;
        if (i0Var == null || ((a1) i0Var.f1381b) != a1Var) {
            this.f5419c = new i0(a1Var, 0);
        }
        return this.f5419c;
    }

    public final void d() {
        View viewA;
        int iE;
        int iG;
        a1 a1Var = this.d;
        if (a1Var == null || a1Var != this.f5417a.getLayoutManager()) {
            this.d = this.f5417a.getLayoutManager();
        }
        a1 a1Var2 = this.d;
        if (a1Var2 == null || (viewA = a(a1Var2)) == null) {
            return;
        }
        int i7 = this.f5418b;
        if (i7 == 2) {
            int iL = (b(a1Var2).l() / 2) + ((a1) ((i0) b(a1Var2)).f1381b).G();
            int iD = a1Var2.D() - 1;
            if (a1.J(viewA) == 0) {
                iL = c(this.f5420e) ? b(a1Var2).g() - (b(a1Var2).c(viewA) / 2) : (b(a1Var2).c(viewA) / 2) + ((a1) ((i0) b(a1Var2)).f1381b).G();
            }
            if (a1.J(viewA) == iD) {
                iL = c(this.f5420e) ? (b(a1Var2).c(viewA) / 2) + ((a1) ((i0) b(a1Var2)).f1381b).G() : b(a1Var2).g() - (b(a1Var2).c(viewA) / 2);
            }
            int iC = ((b(a1Var2).c(viewA) / 2) + b(a1Var2).e(viewA)) - iL;
            if (Math.abs(iC) > 1.0f) {
                this.f5417a.smoothScrollBy(iC, 0);
                return;
            }
            return;
        }
        if (i7 == 1) {
            if (c(this.f5420e)) {
                iE = b(a1Var2).b(viewA);
                iG = b(a1Var2).g();
            } else {
                iE = b(a1Var2).e(viewA);
                iG = ((a1) ((i0) b(a1Var2)).f1381b).G();
            }
            int i10 = iE - iG;
            if (Math.abs(i10) > 1.0f) {
                this.f5417a.smoothScrollBy(i10, 0);
            }
        }
    }
}
