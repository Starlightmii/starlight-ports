package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.i1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends b implements i1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(q.class, "cleanedAndPointers$volatile");
    public final long c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public q(long j2, q qVar, int i9) {
        super(qVar);
        this.c = j2;
        this.cleanedAndPointers$volatile = i9 << 16;
    }

    @Override // kotlinx.coroutines.internal.b
    public final boolean c() {
        return d.get(this) == g() && b() != null;
    }

    public final boolean f() {
        return d.addAndGet(this, -65536) == g() && b() != null;
    }

    public abstract int g();

    public abstract void h(int i9, kotlin.coroutines.i iVar);

    public final void i() {
        if (d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = d;
            i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 == g() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 65536 + i9));
        return true;
    }
}
