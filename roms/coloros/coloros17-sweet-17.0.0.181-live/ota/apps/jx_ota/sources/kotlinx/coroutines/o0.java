package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o0 extends p0 implements d0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11193g = AtomicReferenceFieldUpdater.newUpdater(o0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11194h = AtomicReferenceFieldUpdater.newUpdater(o0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11195i = AtomicIntegerFieldUpdater.newUpdater(o0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    public final boolean A(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11193g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f11195i.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.k) {
                kotlinx.coroutines.internal.k kVar = (kotlinx.coroutines.internal.k) obj;
                int iA = kVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar.c());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == a0.c) {
                    return false;
                }
                kotlinx.coroutines.internal.k kVar2 = new kotlinx.coroutines.internal.k(8, true);
                kVar2.a((Runnable) obj);
                kVar2.a(runnable);
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar2)) {
                    return true;
                }
            }
        }
    }

    public final boolean B() {
        kotlin.collections.j jVar = this.f11203e;
        if (!(jVar != null ? jVar.isEmpty() : true)) {
            return false;
        }
        n0 n0Var = (n0) f11194h.get(this);
        if (n0Var != null && kotlinx.coroutines.internal.t.f11182b.get(n0Var) != 0) {
            return false;
        }
        Object obj = f11193g.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof kotlinx.coroutines.internal.k) {
            long j2 = kotlinx.coroutines.internal.k.f11173f.get((kotlinx.coroutines.internal.k) obj);
            if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == a0.c) {
            return true;
        }
        return false;
    }

    public final void C(long j2, m0 m0Var) {
        int iA;
        Thread threadO;
        boolean z10 = f11195i.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11194h;
        m0 m0Var2 = null;
        if (z10) {
            iA = 1;
        } else {
            n0 n0Var = (n0) atomicReferenceFieldUpdater.get(this);
            if (n0Var == null) {
                n0 n0Var2 = new n0();
                n0Var2.c = j2;
                atomicReferenceFieldUpdater.compareAndSet(this, null, n0Var2);
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.j.d(obj);
                n0Var = (n0) obj;
            }
            iA = m0Var.a(j2, n0Var, this);
        }
        if (iA != 0) {
            if (iA == 1) {
                x(j2, m0Var);
                return;
            } else {
                if (iA != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        n0 n0Var3 = (n0) atomicReferenceFieldUpdater.get(this);
        if (n0Var3 != null) {
            synchronized (n0Var3) {
                m0[] m0VarArr = n0Var3.f11183a;
                m0Var2 = m0VarArr != null ? m0VarArr[0] : null;
            }
        }
        if (m0Var2 != m0Var || Thread.currentThread() == (threadO = o())) {
            return;
        }
        LockSupport.unpark(threadO);
    }

    public h0 e(long j2, Runnable runnable, kotlin.coroutines.i iVar) {
        return c0.f11003a.e(j2, runnable, iVar);
    }

    @Override // kotlinx.coroutines.d0
    public final void f(long j2, i iVar) {
        long jF = a0.f(j2);
        if (jF < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            k0 k0Var = new k0(this, jF + jNanoTime, iVar);
            C(jNanoTime, k0Var);
            iVar.y(new e(k0Var, 1));
        }
    }

    @Override // kotlinx.coroutines.u
    public final void g(kotlin.coroutines.i iVar, Runnable runnable) {
        y(runnable);
    }

    @Override // kotlinx.coroutines.p0
    public void shutdown() {
        m0 m0VarB;
        n1.f11192a.set(null);
        f11195i.set(this, 1);
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11193g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            com.google.gson.internal.b bVar = a0.c;
            if (obj == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, bVar)) {
                    break;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.k) {
                ((kotlinx.coroutines.internal.k) obj).b();
                break;
            } else {
                if (obj == bVar) {
                    break;
                }
                kotlinx.coroutines.internal.k kVar = new kotlinx.coroutines.internal.k(8, true);
                kVar.a((Runnable) obj);
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar)) {
                    break;
                }
            }
        }
        while (v() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            n0 n0Var = (n0) f11194h.get(this);
            if (n0Var == null) {
                return;
            }
            synchronized (n0Var) {
                m0VarB = kotlinx.coroutines.internal.t.f11182b.get(n0Var) > 0 ? n0Var.b(0) : null;
            }
            if (m0VarB == null) {
                return;
            } else {
                x(jNanoTime, m0VarB);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #0 {, blocks: (B:45:0x0090, B:47:0x0094), top: B:59:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // kotlinx.coroutines.p0
    public final long v() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        com.google.gson.internal.b bVar;
        Runnable runnable;
        n0 n0Var;
        m0 m0Var;
        long jNanoTime;
        if (w()) {
            return 0L;
        }
        z();
        while (true) {
            atomicReferenceFieldUpdater = f11193g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            bVar = a0.c;
            if (obj != null) {
                if (obj instanceof kotlinx.coroutines.internal.k) {
                    kotlinx.coroutines.internal.k kVar = (kotlinx.coroutines.internal.k) obj;
                    Object objD = kVar.d();
                    if (objD != kotlinx.coroutines.internal.k.f11174g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar.c());
                } else if (obj != bVar) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        runnable = (Runnable) obj;
                        break;
                    }
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        kotlin.collections.j jVar = this.f11203e;
        if (((jVar == null || jVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        if (obj2 == null) {
            n0Var = (n0) f11194h.get(this);
            if (n0Var != null) {
                synchronized (n0Var) {
                    m0[] m0VarArr = n0Var.f11183a;
                    m0Var = m0VarArr != null ? m0VarArr[0] : null;
                }
                if (m0Var != null) {
                    jNanoTime = m0Var.f11190a - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj2 instanceof kotlinx.coroutines.internal.k) {
            long j2 = kotlinx.coroutines.internal.k.f11173f.get((kotlinx.coroutines.internal.k) obj2);
            if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
            n0Var = (n0) f11194h.get(this);
            if (n0Var != null) {
                synchronized (n0Var) {
                    m0[] m0VarArr2 = n0Var.f11183a;
                    if (m0VarArr2 != null) {
                    }
                    if (m0Var != null) {
                        jNanoTime = m0Var.f11190a - System.nanoTime();
                        if (jNanoTime < 0) {
                            return 0L;
                        }
                        return jNanoTime;
                    }
                }
            }
        } else if (obj2 != bVar) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    public void y(Runnable runnable) {
        z();
        if (!A(runnable)) {
            b0.f10997j.y(runnable);
            return;
        }
        Thread threadO = o();
        if (Thread.currentThread() != threadO) {
            LockSupport.unpark(threadO);
        }
    }

    public final void z() {
        m0 m0VarB;
        n0 n0Var = (n0) f11194h.get(this);
        if (n0Var == null || kotlinx.coroutines.internal.t.f11182b.get(n0Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (n0Var) {
                try {
                    m0[] m0VarArr = n0Var.f11183a;
                    m0VarB = null;
                    m0 m0Var = m0VarArr != null ? m0VarArr[0] : null;
                    if (m0Var != null) {
                        m0VarB = ((jNanoTime - m0Var.f11190a) > 0L ? 1 : ((jNanoTime - m0Var.f11190a) == 0L ? 0 : -1)) >= 0 ? A(m0Var) : false ? n0Var.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (m0VarB != null);
    }
}
