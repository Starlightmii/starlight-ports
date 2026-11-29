package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class g1 extends l1 {
    public final WindowInsets c;
    public u.c d;

    public g1(n1 n1Var, WindowInsets windowInsets) {
        super(n1Var);
        this.d = null;
        this.c = windowInsets;
    }

    @Override // androidx.core.view.l1
    public final u.c i() {
        if (this.d == null) {
            WindowInsets windowInsets = this.c;
            this.d = u.c.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.d;
    }

    @Override // androidx.core.view.l1
    public boolean l() {
        return this.c.isRound();
    }

    @Override // androidx.core.view.l1
    public void m(u.c[] cVarArr) {
    }

    @Override // androidx.core.view.l1
    public void n(n1 n1Var) {
    }
}
