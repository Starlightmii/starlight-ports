package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0296jl extends AbstractC0199g7 implements InterfaceC0098ch {
    public static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(AbstractC0296jl.class, "cleanedAndPointers");

    @Volatile
    private volatile int cleanedAndPointers;
    public final long d;

    public AbstractC0296jl(long j, C0309k6 c0309k6, int i) {
        super(c0309k6);
        this.d = j;
        this.cleanedAndPointers = i << 16;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0199g7
    public final boolean c() {
        return e.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return e.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i, CoroutineContext coroutineContext);

    public final void h() {
        if (e.incrementAndGet(this) == AbstractC0474q3.b) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = e;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
