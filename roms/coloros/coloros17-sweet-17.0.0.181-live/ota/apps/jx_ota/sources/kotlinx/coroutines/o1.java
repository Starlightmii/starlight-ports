package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends y0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11196g = AtomicIntegerFieldUpdater.newUpdater(o1.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Thread f11197e = Thread.currentThread();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h0 f11198f;

    public static void m(int i9) {
        throw new IllegalStateException(("Illegal state " + i9).toString());
    }

    @Override // kotlinx.coroutines.y0
    public final boolean j() {
        return true;
    }

    @Override // kotlinx.coroutines.y0
    public final void k(Throwable th) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f11196g;
            i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 != 0) {
                if (i9 == 1 || i9 == 2 || i9 == 3) {
                    return;
                }
                m(i9);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 2));
        this.f11197e.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    public final void l() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11196g;
            int i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 != 0) {
                if (i9 != 2) {
                    if (i9 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m(i9);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i9, 1)) {
                h0 h0Var = this.f11198f;
                if (h0Var != null) {
                    h0Var.dispose();
                    return;
                }
                return;
            }
        }
    }
}
