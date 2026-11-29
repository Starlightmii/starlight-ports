package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class LiveData$LifecycleBoundObserver extends f0 implements w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f1800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f1801f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveData$LifecycleBoundObserver(g0 g0Var, y yVar, m0 m0Var) {
        super(g0Var, m0Var);
        this.f1801f = g0Var;
        this.f1800e = yVar;
    }

    @Override // androidx.lifecycle.f0
    public final void b() {
        this.f1800e.getLifecycle().b(this);
    }

    @Override // androidx.lifecycle.f0
    public final boolean c(y yVar) {
        return this.f1800e == yVar;
    }

    @Override // androidx.lifecycle.f0
    public final boolean d() {
        return ((b0) this.f1800e.getLifecycle()).c.isAtLeast(Lifecycle$State.STARTED);
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        y yVar2 = this.f1800e;
        Lifecycle$State lifecycle$State = ((b0) yVar2.getLifecycle()).c;
        if (lifecycle$State == Lifecycle$State.DESTROYED) {
            this.f1801f.removeObserver(this.f1831a);
            return;
        }
        Lifecycle$State lifecycle$State2 = null;
        while (lifecycle$State2 != lifecycle$State) {
            a(d());
            lifecycle$State2 = lifecycle$State;
            lifecycle$State = ((b0) yVar2.getLifecycle()).c;
        }
    }
}
