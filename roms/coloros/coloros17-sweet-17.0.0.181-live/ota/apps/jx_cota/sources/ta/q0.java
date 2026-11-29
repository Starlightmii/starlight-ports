package ta;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 extends kotlinx.coroutines.internal.j implements b0, j0, ja.l {
    public u0 d;

    @Override // kotlinx.coroutines.internal.j, ta.b0
    public final void a() {
        Object objU;
        u0 u0VarO = o();
        do {
            objU = u0VarO.u();
            if (!(objU instanceof q0)) {
                if (!(objU instanceof j0) || ((j0) objU).d() == null) {
                    return;
                }
                m();
                return;
            }
            if (objU != this) {
                return;
            }
        } while (!u0.f9484a.compareAndSet(u0VarO, objU, t.f9480i));
    }

    @Override // ta.j0
    public final boolean b() {
        return true;
    }

    @Override // ta.j0
    public final v0 d() {
        return null;
    }

    public m0 getParent() {
        return o();
    }

    public final u0 o() {
        u0 u0Var = this.d;
        if (u0Var != null) {
            return u0Var;
        }
        ka.i.h("job");
        throw null;
    }

    public abstract void p(Throwable th);

    @Override // kotlinx.coroutines.internal.j
    public final String toString() {
        return getClass().getSimpleName() + '@' + t.e(this) + "[job@" + t.e(o()) + ']';
    }
}
