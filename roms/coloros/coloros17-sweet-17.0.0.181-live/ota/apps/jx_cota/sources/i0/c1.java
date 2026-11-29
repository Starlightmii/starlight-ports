package i0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class c1 extends b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0.f f6303e;

    public c1(i1 i1Var, WindowInsets windowInsets) {
        super(i1Var, windowInsets);
        this.f6303e = null;
    }

    @Override // i0.g1
    public i1 b() {
        return i1.f(this.f6299c.consumeStableInsets(), null);
    }

    @Override // i0.g1
    public i1 c() {
        return i1.f(this.f6299c.consumeSystemWindowInsets(), null);
    }

    @Override // i0.g1
    public final a0.f g() {
        if (this.f6303e == null) {
            WindowInsets windowInsets = this.f6299c;
            this.f6303e = a0.f.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f6303e;
    }

    @Override // i0.g1
    public boolean k() {
        return this.f6299c.isConsumed();
    }
}
