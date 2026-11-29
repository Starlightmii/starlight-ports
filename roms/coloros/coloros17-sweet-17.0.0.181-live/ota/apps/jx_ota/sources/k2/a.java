package k2;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.m0;
import androidx.recyclerview.widget.z1;
import com.allawn.cryptography.util.cbor.CborTagType;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public COUIRecyclerView f10627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10628b;
    public m0 c;
    public e1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f10629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z1 f10630f;

    public static boolean c(Context context) {
        return context != null && context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0 A[SYNTHETIC] */
    public final View a(e1 e1Var) {
        int iG;
        View viewU;
        int iE;
        int iAbs;
        View view = null;
        if (e1Var.d()) {
            int i9 = this.f10628b;
            int i10 = 0;
            int i11 = CborTagType.MAX_VALUE;
            if (i9 == 2) {
                androidx.emoji2.text.f fVarB = b(e1Var);
                int iV = e1Var.v();
                if (iV != 0) {
                    int iL = (fVarB.l() / 2) + ((e1) ((m0) fVarB).f1554b).G();
                    while (i10 < iV) {
                        View viewU2 = e1Var.u(i10);
                        int iAbs2 = Math.abs(((e1.A(viewU2) / 2) + e1.z(viewU2)) - iL);
                        if (iAbs2 < i11) {
                            view = viewU2;
                            i11 = iAbs2;
                        }
                        i10++;
                    }
                }
                return view;
            }
            if (i9 == 1) {
                androidx.emoji2.text.f fVarB2 = b(e1Var);
                int iV2 = e1Var.v();
                if (iV2 != 0) {
                    if (e1Var instanceof LinearLayoutManager) {
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) e1Var;
                        View viewR0 = linearLayoutManager.R0(0, linearLayoutManager.v(), true, false);
                        boolean z10 = (viewR0 == null ? -1 : e1.J(viewR0)) == e1Var.D() - 1;
                        View viewR1 = linearLayoutManager.R0(linearLayoutManager.v() - 1, -1, true, false);
                        boolean z11 = (viewR1 != null ? e1.J(viewR1) : -1) == e1Var.D() - 1;
                        if (!z10 && !z11) {
                            if (c(this.f10629e)) {
                                iG = fVarB2.g();
                            } else {
                                iG = ((e1) ((m0) fVarB2).f1554b).G();
                            }
                            while (i10 < iV2) {
                                viewU = e1Var.u(i10);
                                if (c(this.f10629e)) {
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
                        if (c(this.f10629e)) {
                            iG = fVarB2.g();
                        } else {
                            iG = ((e1) ((m0) fVarB2).f1554b).G();
                        }
                        while (i10 < iV2) {
                            viewU = e1Var.u(i10);
                            if (c(this.f10629e)) {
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
        return view;
    }

    public final androidx.emoji2.text.f b(e1 e1Var) {
        m0 m0Var = this.c;
        if (m0Var == null || ((e1) m0Var.f1554b) != e1Var) {
            this.c = new m0(e1Var, 0);
        }
        return this.c;
    }

    public final void d() {
        View viewA;
        int iE;
        int iG;
        e1 e1Var = this.d;
        if (e1Var == null || e1Var != this.f10627a.getLayoutManager()) {
            this.d = this.f10627a.getLayoutManager();
        }
        e1 e1Var2 = this.d;
        if (e1Var2 == null || (viewA = a(e1Var2)) == null) {
            return;
        }
        int i9 = this.f10628b;
        if (i9 == 2) {
            int iL = (b(e1Var2).l() / 2) + ((e1) ((m0) b(e1Var2)).f1554b).G();
            int iD = e1Var2.D() - 1;
            if (e1.J(viewA) == 0) {
                iL = c(this.f10629e) ? b(e1Var2).g() - (b(e1Var2).c(viewA) / 2) : (b(e1Var2).c(viewA) / 2) + ((e1) ((m0) b(e1Var2)).f1554b).G();
            }
            if (e1.J(viewA) == iD) {
                iL = c(this.f10629e) ? (b(e1Var2).c(viewA) / 2) + ((e1) ((m0) b(e1Var2)).f1554b).G() : b(e1Var2).g() - (b(e1Var2).c(viewA) / 2);
            }
            int iC = ((b(e1Var2).c(viewA) / 2) + b(e1Var2).e(viewA)) - iL;
            if (Math.abs(iC) > 1.0f) {
                this.f10627a.smoothScrollBy(iC, 0);
                return;
            }
            return;
        }
        if (i9 == 1) {
            if (c(this.f10629e)) {
                iE = b(e1Var2).b(viewA);
                iG = b(e1Var2).g();
            } else {
                iE = b(e1Var2).e(viewA);
                iG = ((e1) ((m0) b(e1Var2)).f1554b).G();
            }
            int i10 = iE - iG;
            if (Math.abs(i10) > 1.0f) {
                this.f10627a.smoothScrollBy(i10, 0);
            }
        }
    }
}
