package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1 f11263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a1 f11264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f11265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f11266h;

    public z0(c1 c1Var, a1 a1Var, m mVar, Object obj) {
        this.f11263e = c1Var;
        this.f11264f = a1Var;
        this.f11265g = mVar;
        this.f11266h = obj;
    }

    @Override // kotlinx.coroutines.y0
    public final boolean j() {
        return false;
    }

    @Override // kotlinx.coroutines.y0
    public final void k(Throwable th) {
        m mVar = this.f11265g;
        c1 c1Var = this.f11263e;
        c1Var.getClass();
        m mVarT = c1.T(mVar);
        a1 a1Var = this.f11264f;
        Object obj = this.f11266h;
        if (mVarT == null || !c1Var.b0(a1Var, mVarT, obj)) {
            a1Var.f10995a.d(new kotlinx.coroutines.internal.g(2), 2);
            m mVarT2 = c1.T(mVar);
            if (mVarT2 == null || !c1Var.b0(a1Var, mVarT2, obj)) {
                c1Var.y(c1Var.H(a1Var, obj));
            }
        }
    }
}
