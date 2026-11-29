package i0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class b1 extends g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f6299c;
    public a0.f d;

    public b1(i1 i1Var, WindowInsets windowInsets) {
        super(i1Var);
        this.d = null;
        this.f6299c = windowInsets;
    }

    @Override // i0.g1
    public final a0.f i() {
        if (this.d == null) {
            WindowInsets windowInsets = this.f6299c;
            this.d = a0.f.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.d;
    }

    @Override // i0.g1
    public boolean l() {
        return this.f6299c.isRound();
    }

    @Override // i0.g1
    public void n(a0.f[] fVarArr) {
    }

    @Override // i0.g1
    public void o(i1 i1Var) {
    }
}
