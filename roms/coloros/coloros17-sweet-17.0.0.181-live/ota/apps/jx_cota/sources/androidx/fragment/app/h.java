package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f1522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k1 f1523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1524c;

    public h(k1 k1Var, k1 k1Var2, boolean z10, l.b bVar) {
        this.f1522a = k1Var;
        this.f1523b = k1Var2;
        this.f1524c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k1 k1Var = this.f1522a;
        k1 k1Var2 = this.f1523b;
        e1 e1Var = z0.f1654a;
        if (this.f1524c) {
            k1Var2.f1547c.getEnterTransitionCallback();
        } else {
            k1Var.f1547c.getEnterTransitionCallback();
        }
    }
}
