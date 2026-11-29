package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.c0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.h0;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends kotlinx.coroutines.u implements d0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11163i = AtomicIntegerFieldUpdater.newUpdater(f.class, "runningWorkers$volatile");
    public final /* synthetic */ d0 c;
    public final kotlinx.coroutines.u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f11166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f11167h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public f(kotlinx.coroutines.u uVar, int i9, String str) {
        d0 d0Var = uVar instanceof d0 ? (d0) uVar : null;
        this.c = d0Var == null ? c0.f11003a : d0Var;
        this.d = uVar;
        this.f11164e = i9;
        this.f11165f = str;
        this.f11166g = new i();
        this.f11167h = new Object();
    }

    @Override // kotlinx.coroutines.d0
    public final h0 e(long j2, Runnable runnable, kotlin.coroutines.i iVar) {
        return this.c.e(j2, runnable, iVar);
    }

    @Override // kotlinx.coroutines.d0
    public final void f(long j2, kotlinx.coroutines.i iVar) {
        this.c.f(j2, iVar);
    }

    @Override // kotlinx.coroutines.u
    public final void g(kotlin.coroutines.i iVar, Runnable runnable) {
        Runnable runnableM;
        this.f11166g.a(runnable);
        if (f11163i.get(this) >= this.f11164e || !n() || (runnableM = m()) == null) {
            return;
        }
        this.d.g(this, new a5.e(25, this, runnableM));
    }

    @Override // kotlinx.coroutines.u
    public final void j(kotlin.coroutines.i iVar, Runnable runnable) {
        Runnable runnableM;
        this.f11166g.a(runnable);
        if (f11163i.get(this) >= this.f11164e || !n() || (runnableM = m()) == null) {
            return;
        }
        this.d.j(this, new a5.e(25, this, runnableM));
    }

    public final Runnable m() {
        while (true) {
            Runnable runnable = (Runnable) this.f11166g.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f11167h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11163i;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f11166g.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean n() {
        synchronized (this.f11167h) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11163i;
            if (atomicIntegerFieldUpdater.get(this) >= this.f11164e) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.u
    public final String toString() {
        String str = this.f11165f;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.d);
        sb2.append(".limitedParallelism(");
        return dc.a.g(sb2, this.f11164e, ')');
    }
}
