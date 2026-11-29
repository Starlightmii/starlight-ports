package ta;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f9457f = AtomicIntegerFieldUpdater.newUpdater(l0.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f9458e;

    public l0(q0 q0Var) {
        this.f9458e = q0Var;
    }

    @Override // ja.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        p((Throwable) obj);
        return w9.k.f10214a;
    }

    @Override // ta.q0
    public final void p(Throwable th) {
        if (f9457f.compareAndSet(this, 0, 1)) {
            this.f9458e.invoke(th);
        }
    }
}
