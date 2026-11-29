package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.internal.q;
import org.apache.commons.compress.archivers.tar.TarConstants;
import ta.t;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6799c;
    volatile /* synthetic */ long controlState;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f6800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f6801f;
    private volatile /* synthetic */ long parkedWorkersStack;
    public static final n1.c j = new n1.c(9, "NOT_IN_STACK");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6794g = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6795h = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6796i = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");

    public b(long j3, int i7, int i10) {
        this.f6797a = i7;
        this.f6798b = i10;
        this.f6799c = j3;
        if (i7 < 1) {
            throw new IllegalArgumentException(a0.c.l("Core pool size ", i7, " should be at least 1").toString());
        }
        if (i10 < i7) {
            throw new IllegalArgumentException(okio.a.i("Max pool size ", i10, i7, " should be greater than or equals to core pool size ").toString());
        }
        if (i10 > 2097150) {
            throw new IllegalArgumentException(a0.c.l("Max pool size ", i10, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j3 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j3 + " must be positive").toString());
        }
        this.d = new e();
        this.f6800e = new e();
        this.parkedWorkersStack = 0L;
        this.f6801f = new q(i7 + 1);
        this.controlState = ((long) i7) << 42;
        this._isTerminated = 0;
    }

    public final boolean D(long j3) {
        int i7 = ((int) (TarConstants.MAXID & j3)) - ((int) ((j3 & 4398044413952L) >> 21));
        if (i7 < 0) {
            i7 = 0;
        }
        int i10 = this.f6797a;
        if (i7 < i10) {
            int iB = b();
            if (iB == 1 && i10 > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean E() {
        n1.c cVar;
        int iB;
        b bVar;
        while (true) {
            long j3 = this.parkedWorkersStack;
            a aVar = (a) this.f6801f.b((int) (TarConstants.MAXID & j3));
            if (aVar == null) {
                aVar = null;
                bVar = this;
            } else {
                long j4 = (2097152 + j3) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    cVar = j;
                    if (objC == cVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                    j4 = j4;
                }
                if (iB >= 0) {
                    bVar = this;
                    if (f6794g.compareAndSet(bVar, j3, ((long) iB) | j4)) {
                        aVar.g(cVar);
                    } else {
                        continue;
                    }
                } else {
                    bVar = this;
                }
                this = bVar;
            }
            if (aVar == null) {
                return false;
            }
            if (a.f6787h.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
            this = bVar;
        }
    }

    public final int b() {
        synchronized (this.f6801f) {
            if (this._isTerminated != 0) {
                return -1;
            }
            long j3 = this.controlState;
            int i7 = (int) (j3 & TarConstants.MAXID);
            int i10 = i7 - ((int) ((j3 & 4398044413952L) >> 21));
            if (i10 < 0) {
                i10 = 0;
            }
            if (i10 >= this.f6797a) {
                return 0;
            }
            if (i7 >= this.f6798b) {
                return 0;
            }
            int i11 = ((int) (this.controlState & TarConstants.MAXID)) + 1;
            if (i11 <= 0 || this.f6801f.b(i11) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            a aVar = new a(this, i11);
            this.f6801f.c(i11, aVar);
            if (i11 != ((int) (TarConstants.MAXID & f6795h.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            aVar.start();
            return i10 + 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i7;
        h hVarA;
        if (f6796i.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !ka.i.a(aVar.f6793g, this)) {
                aVar = null;
            }
            synchronized (this.f6801f) {
                i7 = (int) (this.controlState & TarConstants.MAXID);
            }
            if (1 <= i7) {
                int i10 = 1;
                while (true) {
                    Object objB = this.f6801f.b(i10);
                    ka.i.b(objB);
                    a aVar2 = (a) objB;
                    if (aVar2 != aVar) {
                        while (aVar2.isAlive()) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(com.heytap.mcssdk.constant.a.f5014q);
                        }
                        m mVar = aVar2.f6788a;
                        e eVar = this.f6800e;
                        mVar.getClass();
                        h hVar = (h) m.f6816b.getAndSet(mVar, null);
                        if (hVar != null) {
                            eVar.a(hVar);
                        }
                        while (true) {
                            h hVarC = mVar.c();
                            if (hVarC == null) {
                                break;
                            } else {
                                eVar.a(hVarC);
                            }
                        }
                    }
                    if (i10 == i7) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f6800e.b();
            this.d.b();
            while (true) {
                if (aVar != null) {
                    hVarA = aVar.a(true);
                    if (hVarA == null) {
                        hVarA = (h) this.d.d();
                        if (hVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    hVarA = (h) this.d.d();
                    if (hVarA == null && (hVarA = (h) this.f6800e.d()) == null) {
                        break;
                    }
                }
                try {
                    hVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (aVar != null) {
                aVar.h(5);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        j(runnable, k.f6813f);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final void j(Runnable runnable, i iVar) {
        h jVar;
        int i7;
        k.f6812e.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof h) {
            jVar = (h) runnable;
            jVar.f6805a = jNanoTime;
            jVar.f6806b = iVar;
        } else {
            jVar = new j(runnable, jNanoTime, iVar);
        }
        Thread threadCurrentThread = Thread.currentThread();
        h hVarA = null;
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !ka.i.a(aVar.f6793g, this)) {
            aVar = null;
        }
        if (aVar == null || (i7 = aVar.f6789b) == 5 || (jVar.f6806b.f6807a == 0 && i7 == 2)) {
            hVarA = jVar;
        } else {
            aVar.f6792f = true;
            m mVar = aVar.f6788a;
            mVar.getClass();
            h hVar = (h) m.f6816b.getAndSet(mVar, jVar);
            if (hVar != null) {
                hVarA = mVar.a(hVar);
            }
        }
        if (hVarA != null) {
            if (!(hVarA.f6806b.f6807a == 1 ? this.f6800e.a(hVarA) : this.d.a(hVarA))) {
                throw new RejectedExecutionException("DefaultDispatcher was terminated");
            }
        }
        if (jVar.f6806b.f6807a == 0) {
            if (E() || D(this.controlState)) {
                return;
            }
            E();
            return;
        }
        long jAddAndGet = f6795h.addAndGet(this, 2097152L);
        if (E() || D(jAddAndGet)) {
            return;
        }
        E();
    }

    public final void n(a aVar) {
        if (aVar.c() != j) {
            return;
        }
        while (true) {
            long j3 = this.parkedWorkersStack;
            int i7 = (int) (TarConstants.MAXID & j3);
            int iB = aVar.b();
            aVar.g(this.f6801f.b(i7));
            long j4 = iB;
            b bVar = this;
            if (f6794g.compareAndSet(bVar, j3, j4 | ((2097152 + j3) & (-2097152)))) {
                return;
            } else {
                this = bVar;
            }
        }
    }

    public final void o(a aVar, int i7, int i10) {
        b bVar;
        while (true) {
            long j3 = this.parkedWorkersStack;
            int i11 = (int) (TarConstants.MAXID & j3);
            long j4 = (2097152 + j3) & (-2097152);
            if (i11 == i7) {
                if (i10 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == j) {
                            i11 = -1;
                            break;
                        }
                        if (objC == null) {
                            i11 = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        int iB = aVar2.b();
                        if (iB != 0) {
                            i11 = iB;
                            break;
                        }
                        objC = aVar2.c();
                    }
                } else {
                    i11 = i10;
                }
            }
            if (i11 >= 0) {
                bVar = this;
                if (f6794g.compareAndSet(bVar, j3, j4 | ((long) i11))) {
                    return;
                }
            } else {
                bVar = this;
            }
            this = bVar;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f6801f.a();
        int i7 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < iA; i14++) {
            a aVar = (a) this.f6801f.b(i14);
            if (aVar != null) {
                int iB = aVar.f6788a.b();
                int iC = n.f.c(aVar.f6789b);
                if (iC == 0) {
                    i7++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iB);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iC == 1) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iB);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iC == 2) {
                    i11++;
                } else if (iC == 3) {
                    i12++;
                    if (iB > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iB);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iC == 4) {
                    i13++;
                }
            }
        }
        long j3 = this.controlState;
        StringBuilder sb4 = new StringBuilder("DefaultDispatcher@");
        sb4.append(t.e(this));
        sb4.append("[Pool Size {core = ");
        sb4.append(this.f6797a);
        sb4.append(", max = ");
        okio.a.t(sb4, this.f6798b, "}, Worker States {CPU = ", i7, ", blocking = ");
        okio.a.t(sb4, i10, ", parked = ", i11, ", dormant = ");
        okio.a.t(sb4, i12, ", terminated = ", i13, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.d.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f6800e.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (TarConstants.MAXID & j3));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j3) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(this.f6797a - ((int) ((9223367638808264704L & j3) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
