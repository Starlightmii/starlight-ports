package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.allawn.cryptography.util.cbor.CborTagType;

/* JADX INFO: loaded from: classes.dex */
public class o0 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f2174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1 f2175b = new z1(this, 0);
    public m0 c;
    public m0 d;

    public static int e(View view, androidx.emoji2.text.f fVar) {
        return ((fVar.c(view) / 2) + fVar.e(view)) - ((fVar.l() / 2) + fVar.k());
    }

    public static View f(e1 e1Var, androidx.emoji2.text.f fVar) {
        int iV = e1Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (fVar.l() / 2) + fVar.k();
        int i9 = CborTagType.MAX_VALUE;
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = e1Var.u(i10);
            int iAbs = Math.abs(((fVar.c(viewU) / 2) + fVar.e(viewU)) - iL);
            if (iAbs < i9) {
                view = viewU;
                i9 = iAbs;
            }
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.h1
    public final boolean a(int i9, int i10) {
        boolean z10;
        s1 s1VarD;
        int iJ;
        PointF pointFA;
        e1 layoutManager = this.f2174a.getLayoutManager();
        if (layoutManager == 0 || this.f2174a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f2174a.getMinFlingVelocity();
        if ((Math.abs(i10) <= minFlingVelocity && Math.abs(i9) <= minFlingVelocity) || !((z10 = layoutManager instanceof r1)) || (s1VarD = d(layoutManager)) == null) {
            return false;
        }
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
                boolean z11 = !layoutManager.d() ? i10 <= 0 : i9 <= 0;
                if (z11 && view != null) {
                    iJ = e1.J(view);
                } else if (z11 || view2 == null) {
                    if (z11) {
                        view = view2;
                    }
                    if (view == null) {
                        iJ = -1;
                    } else {
                        iJ = ((z10 && (pointFA = ((r1) layoutManager).a(layoutManager.D() - 1)) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z11 ? -1 : 1) + e1.J(view);
                        if (iJ < 0 || iJ >= iD) {
                            iJ = -1;
                        }
                    }
                } else {
                    iJ = e1.J(view2);
                }
            }
        }
        if (iJ == -1) {
            return false;
        }
        s1VarD.m(iJ);
        layoutManager.C0(s1VarD);
        return true;
    }

    public final void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2174a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        z1 z1Var = this.f2175b;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(z1Var);
            this.f2174a.setOnFlingListener(null);
        }
        this.f2174a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f2174a.addOnScrollListener(z1Var);
            this.f2174a.setOnFlingListener(this);
            new Scroller(this.f2174a.getContext(), new DecelerateInterpolator());
            j();
        }
    }

    public final int[] c(e1 e1Var, View view) {
        int[] iArr = new int[2];
        if (e1Var.d()) {
            iArr[0] = e(view, h(e1Var));
        } else {
            iArr[0] = 0;
        }
        if (e1Var.e()) {
            iArr[1] = e(view, i(e1Var));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public s1 d(e1 e1Var) {
        if (e1Var instanceof r1) {
            return new n0(this, this.f2174a.getContext());
        }
        return null;
    }

    public View g(e1 e1Var) {
        if (e1Var.e()) {
            return f(e1Var, i(e1Var));
        }
        if (e1Var.d()) {
            return f(e1Var, h(e1Var));
        }
        return null;
    }

    public final androidx.emoji2.text.f h(e1 e1Var) {
        m0 m0Var = this.d;
        if (m0Var == null || ((e1) m0Var.f1554b) != e1Var) {
            this.d = new m0(e1Var, 0);
        }
        return this.d;
    }

    public final androidx.emoji2.text.f i(e1 e1Var) {
        m0 m0Var = this.c;
        if (m0Var == null || ((e1) m0Var.f1554b) != e1Var) {
            this.c = new m0(e1Var, 1);
        }
        return this.c;
    }

    public final void j() {
        e1 layoutManager;
        View viewG;
        RecyclerView recyclerView = this.f2174a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewG = g(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewG);
        int i9 = iArrC[0];
        if (i9 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f2174a.smoothScrollBy(i9, iArrC[1]);
    }
}
