package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f1385a;

    public d1() {
        this.f1385a = new WindowInsets.Builder();
    }

    @Override // androidx.core.view.f1
    public n1 b() {
        a();
        n1 n1VarF = n1.f(this.f1385a.build(), null);
        n1VarF.f1401a.m(null);
        return n1VarF;
    }

    public void c(u.c cVar) {
        this.f1385a.setStableInsets(cVar.b());
    }

    public void d(u.c cVar) {
        this.f1385a.setSystemWindowInsets(cVar.b());
    }

    public d1(n1 n1Var) {
        WindowInsets.Builder builder;
        super(n1Var);
        WindowInsets windowInsetsE = n1Var.e();
        if (windowInsetsE != null) {
            builder = new WindowInsets.Builder(windowInsetsE);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.f1385a = builder;
    }
}
