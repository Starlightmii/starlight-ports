package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends y0 implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1 f11189e;

    public m(c1 c1Var) {
        this.f11189e = c1Var;
    }

    @Override // kotlinx.coroutines.l
    public final boolean b(Throwable th) {
        return i().E(th);
    }

    @Override // kotlinx.coroutines.y0
    public final boolean j() {
        return true;
    }

    @Override // kotlinx.coroutines.y0
    public final void k(Throwable th) {
        this.f11189e.A(i());
    }
}
