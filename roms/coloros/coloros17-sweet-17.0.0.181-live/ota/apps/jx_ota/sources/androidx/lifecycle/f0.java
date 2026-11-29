package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f1831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1832b;
    public int c = -1;
    public final /* synthetic */ g0 d;

    public f0(g0 g0Var, m0 m0Var) {
        this.d = g0Var;
        this.f1831a = m0Var;
    }

    public final void a(boolean z10) {
        if (z10 == this.f1832b) {
            return;
        }
        this.f1832b = z10;
        int i9 = z10 ? 1 : -1;
        g0 g0Var = this.d;
        g0Var.changeActiveCounter(i9);
        if (this.f1832b) {
            g0Var.dispatchingValue(this);
        }
    }

    public void b() {
    }

    public boolean c(y yVar) {
        return false;
    }

    public abstract boolean d();
}
