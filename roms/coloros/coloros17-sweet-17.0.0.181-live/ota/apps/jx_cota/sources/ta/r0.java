package ta;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends q0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u0 f9468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s0 f9469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f9470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f9471h;

    public r0(u0 u0Var, s0 s0Var, h hVar, Object obj) {
        this.f9468e = u0Var;
        this.f9469f = s0Var;
        this.f9470g = hVar;
        this.f9471h = obj;
    }

    @Override // ja.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        p((Throwable) obj);
        return w9.k.f10214a;
    }

    @Override // ta.q0
    public final void p(Throwable th) {
        h hVar = this.f9470g;
        u0 u0Var = this.f9468e;
        u0Var.getClass();
        h hVarA = u0.A(hVar);
        s0 s0Var = this.f9469f;
        Object obj = this.f9471h;
        if (hVarA != null) {
            while (t.h(hVarA.f9444e, new r0(u0Var, s0Var, hVarA, obj), 1) == w0.f9486a) {
                hVarA = u0.A(hVarA);
                if (hVarA == null) {
                }
            }
            return;
        }
        u0Var.a(u0Var.m(s0Var, obj));
    }
}
