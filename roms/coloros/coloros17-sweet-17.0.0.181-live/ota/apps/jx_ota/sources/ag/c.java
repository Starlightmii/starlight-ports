package ag;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.o;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f277h = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f278i = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f279j = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.internal.b f280p = new com.google.gson.internal.b("NOT_IN_STACK", 2);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f282b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f285g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public c(int i9, int i10, long j2, String str) {
        this.f281a = i9;
        this.f282b = i10;
        this.c = j2;
        this.d = str;
        if (i9 < 1) {
            throw new IllegalArgumentException(androidx.view.e.h(i9, "Core pool size ", " should be at least 1").toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(androidx.view.e.g(i10, "Max pool size ", i9, " should be greater than or equals to core pool size ").toString());
        }
        if (i10 > 2097150) {
            throw new IllegalArgumentException(androidx.view.e.h(i10, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.f283e = new f();
        this.f284f = new f();
        this.f285g = new o((i9 + 1) * 2);
        this.controlState$volatile = ((long) i9) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void c(c cVar, Runnable runnable, boolean z10, int i9) {
        if ((i9 & 4) != 0) {
            z10 = false;
        }
        cVar.b(runnable, false, z10);
    }

    public final int a() {
        synchronized (this.f285g) {
            try {
                if (f279j.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f278i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i9 = (int) (j2 & 2097151);
                int i10 = i9 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i10 < 0) {
                    i10 = 0;
                }
                if (i10 >= this.f281a) {
                    return 0;
                }
                if (i9 >= this.f282b) {
                    return 0;
                }
                int i11 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f285g.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(this, i11);
                this.f285g.c(i11, bVar);
                if (i11 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = i10 + 1;
                bVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, boolean z10, boolean z11) {
        i jVar;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState;
        k.f292f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f287a = jNanoTime;
            jVar.f288b = z10;
        } else {
            jVar = new j(runnable, jNanoTime, z10);
        }
        boolean z12 = jVar.f288b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f278i;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar == null || !kotlin.jvm.internal.j.b(bVar.f276h, this)) {
            bVar = null;
        }
        if (bVar != null && (coroutineScheduler$WorkerState = bVar.c) != CoroutineScheduler$WorkerState.TERMINATED && (jVar.f288b || coroutineScheduler$WorkerState != CoroutineScheduler$WorkerState.BLOCKING)) {
            bVar.f275g = true;
            m mVar = bVar.f271a;
            if (z11) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f293b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f288b ? this.f284f.a(jVar) : this.f283e.a(jVar))) {
                throw new RejectedExecutionException(androidx.view.e.p(new StringBuilder(), this.d, " was terminated"));
            }
        }
        boolean z13 = z11 && bVar != null;
        if (z12) {
            if (z13 || f() || e(jAddAndGet)) {
                return;
            }
            f();
            return;
        }
        if (z13 || f() || e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        f();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i9;
        i iVarA;
        if (f279j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
            if (bVar == null || !kotlin.jvm.internal.j.b(bVar.f276h, this)) {
                bVar = null;
            }
            synchronized (this.f285g) {
                i9 = (int) (f278i.get(this) & 2097151);
            }
            if (1 <= i9) {
                int i10 = 1;
                while (true) {
                    Object objB = this.f285g.b(i10);
                    kotlin.jvm.internal.j.d(objB);
                    b bVar2 = (b) objB;
                    if (bVar2 != bVar) {
                        while (bVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(10000L);
                        }
                        m mVar = bVar2.f271a;
                        f fVar = this.f284f;
                        mVar.getClass();
                        i iVar = (i) m.f293b.getAndSet(mVar, null);
                        if (iVar != null) {
                            fVar.a(iVar);
                        }
                        while (true) {
                            i iVarB = mVar.b();
                            if (iVarB == null) {
                                break;
                            } else {
                                fVar.a(iVarB);
                            }
                        }
                    }
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            f fVar2 = this.f284f;
            fVar2.getClass();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.i.f11170a;
                kotlinx.coroutines.internal.k kVar = (kotlinx.coroutines.internal.k) atomicReferenceFieldUpdater.get(fVar2);
                if (kVar.b()) {
                    break;
                } else {
                    atomicReferenceFieldUpdater.compareAndSet(fVar2, kVar, kVar.c());
                }
            }
            f fVar3 = this.f283e;
            fVar3.getClass();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.i.f11170a;
                kotlinx.coroutines.internal.k kVar2 = (kotlinx.coroutines.internal.k) atomicReferenceFieldUpdater2.get(fVar3);
                if (kVar2.b()) {
                    break;
                } else {
                    atomicReferenceFieldUpdater2.compareAndSet(fVar3, kVar2, kVar2.c());
                }
            }
            while (true) {
                if (bVar != null) {
                    iVarA = bVar.a(true);
                    if (iVarA == null) {
                        iVarA = (i) this.f283e.c();
                        if (iVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    iVarA = (i) this.f283e.c();
                    if (iVarA == null && (iVarA = (i) this.f284f.c()) == null) {
                        break;
                    }
                }
                try {
                    iVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (bVar != null) {
                bVar.j(CoroutineScheduler$WorkerState.TERMINATED);
            }
            f277h.set(this, 0L);
            f278i.set(this, 0L);
        }
    }

    public final void d(b bVar, int i9, int i10) {
        while (true) {
            long j2 = f277h.get(this);
            int i11 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i11 == i9) {
                if (i10 == 0) {
                    Object objC = bVar.c();
                    while (true) {
                        if (objC == f280p) {
                            i11 = -1;
                            break;
                        }
                        if (objC == null) {
                            i11 = 0;
                            break;
                        }
                        b bVar2 = (b) objC;
                        int iB = bVar2.b();
                        if (iB != 0) {
                            i11 = iB;
                            break;
                        }
                        objC = bVar2.c();
                    }
                } else {
                    i11 = i10;
                }
            }
            if (i11 >= 0) {
                if (f277h.compareAndSet(this, j2, ((long) i11) | j3)) {
                    return;
                }
            }
        }
    }

    public final boolean e(long j2) {
        int i9 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i9 < 0) {
            i9 = 0;
        }
        int i10 = this.f281a;
        if (i9 < i10) {
            int iA = a();
            if (iA == 1 && i10 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(this, runnable, false, 6);
    }

    public final boolean f() {
        com.google.gson.internal.b bVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f277h;
            long j2 = atomicLongFieldUpdater.get(this);
            b bVar2 = (b) this.f285g.b((int) (2097151 & j2));
            if (bVar2 == null) {
                bVar2 = null;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = bVar2.c();
                while (true) {
                    bVar = f280p;
                    if (objC == bVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    b bVar3 = (b) objC;
                    iB = bVar3.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = bVar3.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j2, j3 | ((long) iB))) {
                    bVar2.i(bVar);
                }
            }
            if (bVar2 == null) {
                return false;
            }
            if (b.f270i.compareAndSet(bVar2, -1, 0)) {
                LockSupport.unpark(bVar2);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        o oVar = this.f285g;
        int iA = oVar.a();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < iA; i14++) {
            b bVar = (b) oVar.b(i14);
            if (bVar != null) {
                m mVar = bVar.f271a;
                mVar.getClass();
                int i15 = m.f293b.get(mVar) != null ? (m.c.get(mVar) - m.d.get(mVar)) + 1 : m.c.get(mVar) - m.d.get(mVar);
                int i16 = a.$EnumSwitchMapping$0[bVar.c.ordinal()];
                if (i16 == 1) {
                    i11++;
                } else if (i16 == 2) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i15);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i9++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i15);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i12++;
                    if (i15 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i15);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i16 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i13++;
                }
            }
        }
        long j2 = f278i.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.d);
        sb5.append('@');
        sb5.append(a0.j(this));
        sb5.append("[Pool Size {core = ");
        int i17 = this.f281a;
        sb5.append(i17);
        sb5.append(", max = ");
        androidx.view.e.A(sb5, this.f282b, "}, Worker States {CPU = ", i9, ", blocking = ");
        androidx.view.e.A(sb5, i10, ", parked = ", i11, ", dormant = ");
        androidx.view.e.A(sb5, i12, ", terminated = ", i13, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f283e.b());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f284f.b());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j2));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j2) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i17 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
