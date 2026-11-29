package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f1837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f1838b;
    public int c = -1;

    public j0(g0 g0Var, m0 m0Var) {
        this.f1837a = g0Var;
        this.f1838b = m0Var;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        int i9 = this.c;
        g0 g0Var = this.f1837a;
        if (i9 != g0Var.getVersion()) {
            this.c = g0Var.getVersion();
            this.f1838b.onChanged(obj);
        }
    }
}
