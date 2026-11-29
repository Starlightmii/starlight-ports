package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0568te extends kotlinx.coroutines.c implements F8 {
    public static final AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(C0568te.class, "runningWorkers");
    public final Xo c;
    public final int d;
    public final /* synthetic */ F8 e;
    public final Ve f;
    public final Object g;

    @Volatile
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public C0568te(Xo xo, int i) {
        this.c = xo;
        this.d = i;
        F8 f8 = xo instanceof F8 ? (F8) xo : null;
        this.e = f8 == null ? AbstractC0562t8.a : f8;
        this.f = new Ve();
        this.g = new Object();
    }

    @Override // kotlinx.coroutines.c
    public final void A(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableD;
        this.f.a(runnable);
        if (h.get(this) >= this.d || !E() || (runnableD = D()) == null) {
            return;
        }
        this.c.A(this, new RunnableC0192g0(5, this, runnableD));
    }

    @Override // kotlinx.coroutines.c
    public final void B(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableD;
        this.f.a(runnable);
        if (h.get(this) >= this.d || !E() || (runnableD = D()) == null) {
            return;
        }
        this.c.B(this, new RunnableC0192g0(5, this, runnableD));
    }

    public final Runnable D() {
        while (true) {
            Runnable runnable = (Runnable) this.f.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean E() {
        synchronized (this.g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
            if (atomicIntegerFieldUpdater.get(this) >= this.d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.F8
    public final V8 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return this.e.m(j, runnable, coroutineContext);
    }

    @Override // com.oplus.systemui.plugins.r8.F8
    public final void p(long j, C5 c5) {
        this.e.p(j, c5);
    }
}
