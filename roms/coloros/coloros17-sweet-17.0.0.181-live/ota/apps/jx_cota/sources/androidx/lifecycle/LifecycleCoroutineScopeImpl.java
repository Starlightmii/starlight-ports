package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl implements s, ta.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f1661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aa.k f1662b;

    public LifecycleCoroutineScopeImpl(o oVar, aa.k kVar) {
        ka.i.e(kVar, "coroutineContext");
        this.f1661a = oVar;
        this.f1662b = kVar;
        if (((w) oVar).d == n.f1715a) {
            ta.t.a(kVar, null);
        }
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, m mVar) {
        o oVar = this.f1661a;
        if (((w) oVar).d.compareTo(n.f1715a) <= 0) {
            oVar.b(this);
            ta.t.a(this.f1662b, null);
        }
    }

    @Override // ta.r
    public final aa.k c() {
        return this.f1662b;
    }
}
