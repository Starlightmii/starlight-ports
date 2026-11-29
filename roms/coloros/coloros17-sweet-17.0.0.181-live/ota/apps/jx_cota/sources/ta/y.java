package ta;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class y extends kotlinx.coroutines.internal.r {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(y.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public y(aa.k kVar, androidx.lifecycle.k0 k0Var) {
        super(kVar, k0Var);
        this._decision = 0;
    }

    public final Object I() throws Throwable {
        j0 j0Var;
        do {
            int i7 = this._decision;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                Object objU = u();
                k0 k0Var = objU instanceof k0 ? (k0) objU : null;
                if (k0Var != null && (j0Var = k0Var.f9453a) != null) {
                    objU = j0Var;
                }
                if (objU instanceof j) {
                    throw ((j) objU).f9452a;
                }
                return objU;
            }
        } while (!d.compareAndSet(this, 0, 1));
        return ba.a.f2642a;
    }

    @Override // kotlinx.coroutines.internal.r, ta.u0
    public final void a(Object obj) {
        d(obj);
    }

    @Override // kotlinx.coroutines.internal.r, ta.u0
    public final void d(Object obj) {
        do {
            int i7 = this._decision;
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                kotlinx.coroutines.internal.a.b(x1.j.i(this.f6780c), t.j(obj));
                return;
            }
        } while (!d.compareAndSet(this, 0, 2));
    }
}
