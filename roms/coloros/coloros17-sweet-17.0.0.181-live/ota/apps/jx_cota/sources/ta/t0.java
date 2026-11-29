package ta;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends kotlinx.coroutines.internal.h {
    public final /* synthetic */ u0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f9481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(q0 q0Var, u0 u0Var, j0 j0Var) {
        super(q0Var);
        this.d = u0Var;
        this.f9481e = j0Var;
    }

    @Override // kotlinx.coroutines.internal.b
    public final n1.c c(Object obj) {
        if (this.d.u() == this.f9481e) {
            return null;
        }
        return kotlinx.coroutines.internal.a.d;
    }
}
