package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f1967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v1 f1968b = new v1(0, this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i0 f1969c;
    public i0 d;

    public static int e(View view, androidx.emoji2.text.f fVar) {
        return ((fVar.c(view) / 2) + fVar.e(view)) - ((fVar.l() / 2) + fVar.k());
    }

    public static View f(a1 a1Var, androidx.emoji2.text.f fVar) {
        int iV = a1Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (fVar.l() / 2) + fVar.k();
        int i7 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = a1Var.u(i10);
            int iAbs = Math.abs(((fVar.c(viewU) / 2) + fVar.e(viewU)) - iL);
            if (iAbs < i7) {
                view = viewU;
                i7 = iAbs;
            }
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.d1
    public final boolean a(int i7, int i10) {
        int minFlingVelocity;
        boolean z10;
        o1 o1VarD;
        int iJ;
        PointF pointFA;
        a1 layoutManager = this.f1967a.getLayoutManager();
        if (layoutManager != 0 && this.f1967a.getAdapter() != null && ((Math.abs(i10) > (minFlingVelocity = this.f1967a.getMinFlingVelocity()) || Math.abs(i7) > minFlingVelocity) && ((z10 = layoutManager instanceof n1)) && (o1VarD = d(layoutManager)) != null)) {
            int iD = layoutManager.D();
            if (iD == 0) {
                iJ = -1;
            } else {
                View view = null;
                androidx.emoji2.text.f fVarI = layoutManager.e() ? i(layoutManager) : layoutManager.d() ? h(layoutManager) : null;
                if (fVarI == null) {
                    iJ = -1;
                } else {
                    int iV = layoutManager.v();
                    int i11 = Integer.MAX_VALUE;
                    int i12 = Integer.MIN_VALUE;
                    View view2 = null;
                    for (int i13 = 0; i13 < iV; i13++) {
                        View viewU = layoutManager.u(i13);
                        if (viewU != null) {
                            int iE = e(viewU, fVarI);
                            if (iE <= 0 && iE > i12) {
                                view2 = viewU;
                                i12 = iE;
                            }
                            if (iE >= 0 && iE < i11) {
                                view = viewU;
                                i11 = iE;
                            }
                        }
                    }
                    boolean z11 = !layoutManager.d() ? i10 <= 0 : i7 <= 0;
                    if (z11 && view != null) {
                        iJ = a1.J(view);
                    } else if (z11 || view2 == null) {
                        if (z11) {
                            view = view2;
                        }
                        if (view == null) {
                            iJ = -1;
                        } else {
                            iJ = ((z10 && (pointFA = ((n1) layoutManager).a(layoutManager.D() - 1)) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z11 ? -1 : 1) + a1.J(view);
                            if (iJ < 0 || iJ >= iD) {
                                iJ = -1;
                            }
                        }
                    } else {
                        iJ = a1.J(view2);
                    }
                }
            }
            if (iJ != -1) {
                o1VarD.m(iJ);
                layoutManager.C0(o1VarD);
                return true;
            }
        }
        return false;
    }

    public final void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1967a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        v1 v1Var = this.f1968b;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(v1Var);
            this.f1967a.setOnFlingListener(null);
        }
        this.f1967a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f1967a.addOnScrollListener(v1Var);
            this.f1967a.setOnFlingListener(this);
            new Scroller(this.f1967a.getContext(), new DecelerateInterpolator());
            j();
        }
    }

    public final int[] c(a1 a1Var, View view) {
        int[] iArr = new int[2];
        if (a1Var.d()) {
            iArr[0] = e(view, h(a1Var));
        } else {
            iArr[0] = 0;
        }
        if (a1Var.e()) {
            iArr[1] = e(view, i(a1Var));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public o1 d(a1 a1Var) {
        if (a1Var instanceof n1) {
            return new j0(this, this.f1967a.getContext());
        }
        return null;
    }

    public View g(a1 a1Var) {
        if (a1Var.e()) {
            return f(a1Var, i(a1Var));
        }
        if (a1Var.d()) {
            return f(a1Var, h(a1Var));
        }
        return null;
    }

    public final androidx.emoji2.text.f h(a1 a1Var) {
        i0 i0Var = this.d;
        if (i0Var == null || ((a1) i0Var.f1381b) != a1Var) {
            this.d = new i0(a1Var, 0);
        }
        return this.d;
    }

    public final androidx.emoji2.text.f i(a1 a1Var) {
        i0 i0Var = this.f1969c;
        if (i0Var == null || ((a1) i0Var.f1381b) != a1Var) {
            this.f1969c = new i0(a1Var, 1);
        }
        return this.f1969c;
    }

    public final void j() {
        a1 layoutManager;
        View viewG;
        RecyclerView recyclerView = this.f1967a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewG = g(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewG);
        int i7 = iArrC[0];
        if (i7 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f1967a.smoothScrollBy(i7, iArrC[1]);
    }
}
