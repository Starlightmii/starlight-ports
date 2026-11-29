package i0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f6345a;

    public y0() {
        this.f6345a = new WindowInsets.Builder();
    }

    @Override // i0.a1
    public i1 b() {
        a();
        i1 i1VarF = i1.f(this.f6345a.build(), null);
        i1VarF.f6318a.n(null);
        return i1VarF;
    }

    @Override // i0.a1
    public void c(a0.f fVar) {
        this.f6345a.setSystemWindowInsets(fVar.b());
    }

    public void d(a0.f fVar) {
        this.f6345a.setStableInsets(fVar.b());
    }

    public y0(i1 i1Var) {
        WindowInsets.Builder builder;
        super(i1Var);
        WindowInsets windowInsetsE = i1Var.e();
        if (windowInsetsE != null) {
            builder = new WindowInsets.Builder(windowInsetsE);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.f6345a = builder;
    }
}
