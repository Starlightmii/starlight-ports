package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u.c f1388e;

    public h1(n1 n1Var, WindowInsets windowInsets) {
        super(n1Var, windowInsets);
        this.f1388e = null;
    }

    @Override // androidx.core.view.l1
    public n1 b() {
        return n1.f(this.c.consumeStableInsets(), null);
    }

    @Override // androidx.core.view.l1
    public n1 c() {
        return n1.f(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // androidx.core.view.l1
    public final u.c g() {
        if (this.f1388e == null) {
            WindowInsets windowInsets = this.c;
            this.f1388e = u.c.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f1388e;
    }

    @Override // androidx.core.view.l1
    public boolean k() {
        return this.c.isConsumed();
    }
}
