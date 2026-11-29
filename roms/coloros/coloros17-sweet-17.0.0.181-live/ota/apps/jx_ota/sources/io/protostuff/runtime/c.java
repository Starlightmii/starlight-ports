package io.protostuff.runtime;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s0 f10048b;
    public final boolean c;

    public c(n0 n0Var, s0 s0Var) {
        super(n0Var);
        this.f10048b = s0Var;
        this.c = (n0Var.f10103a & 4) != 0;
    }

    @Override // io.protostuff.q
    public final void d(io.protostuff.b bVar, Object obj) {
        e(g(bVar, obj), obj);
    }

    @Override // io.protostuff.runtime.t0
    public void e(Object obj, Object obj2) {
        this.f10048b.a(obj, obj2);
    }

    public abstract Object g(io.protostuff.b bVar, Object obj);
}
