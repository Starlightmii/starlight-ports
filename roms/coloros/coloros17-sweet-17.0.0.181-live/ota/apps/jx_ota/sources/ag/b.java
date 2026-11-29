package ag;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f270i = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ref$ObjectRef f272b;
    public CoroutineScheduler$WorkerState c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f276h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public b(c cVar, int i9) {
        this.f276h = cVar;
        setDaemon(true);
        setContextClassLoader(cVar.getClass().getClassLoader());
        this.f271a = new m();
        this.f272b = new Ref$ObjectRef();
        this.c = CoroutineScheduler$WorkerState.DORMANT;
        this.nextParkedWorker = c.f280p;
        int iNanoTime = (int) System.nanoTime();
        this.f274f = iNanoTime == 0 ? 42 : iNanoTime;
        g(i9);
    }

    public final i a(boolean z10) {
        i iVarF;
        i iVarF2;
        c cVar;
        long j2;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.c;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        i iVar = null;
        m mVar = this.f271a;
        c cVar2 = this.f276h;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f278i;
            do {
                cVar = this.f276h;
                j2 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    mVar.getClass();
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f293b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || !iVar2.f288b) {
                            int i9 = m.d.get(mVar);
                            int i10 = m.c.get(mVar);
                            while (i9 != i10 && m.f294e.get(mVar) != 0) {
                                i10--;
                                i iVarC = mVar.c(i10, true);
                                if (iVarC != null) {
                                    iVar = iVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                            iVar = iVar2;
                            break;
                        }
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar2.f284f.c();
                    return iVar3 == null ? k(1) : iVar3;
                }
            } while (!c.f278i.compareAndSet(cVar, j2, j2 - 4398046511104L));
            this.c = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        }
        if (z10) {
            boolean z11 = e(cVar2.f281a * 2) == 0;
            if (z11 && (iVarF2 = f()) != null) {
                return iVarF2;
            }
            mVar.getClass();
            i iVarB = (i) m.f293b.getAndSet(mVar, null);
            if (iVarB == null) {
                iVarB = mVar.b();
            }
            if (iVarB != null) {
                return iVarB;
            }
            if (!z11 && (iVarF = f()) != null) {
                return iVarF;
            }
        } else {
            i iVarF3 = f();
            if (iVarF3 != null) {
                return iVarF3;
            }
        }
        return k(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int e(int i9) {
        int i10 = this.f274f;
        int i11 = i10 ^ (i10 << 13);
        int i12 = i11 ^ (i11 >> 17);
        int i13 = i12 ^ (i12 << 5);
        this.f274f = i13;
        int i14 = i9 - 1;
        return (i14 & i9) == 0 ? i14 & i13 : (Integer.MAX_VALUE & i13) % i9;
    }

    public final i f() {
        int iE = e(2);
        c cVar = this.f276h;
        if (iE == 0) {
            i iVar = (i) cVar.f283e.c();
            return iVar != null ? iVar : (i) cVar.f284f.c();
        }
        i iVar2 = (i) cVar.f284f.c();
        return iVar2 != null ? iVar2 : (i) cVar.f283e.c();
    }

    public final void g(int i9) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f276h.d);
        sb2.append("-worker-");
        sb2.append(i9 == 0 ? "TERMINATED" : String.valueOf(i9));
        setName(sb2.toString());
        this.indexInArray = i9;
    }

    public final void i(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean j(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.c;
        boolean z10 = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        if (z10) {
            c.f278i.addAndGet(this.f276h, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.c = coroutineScheduler$WorkerState;
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, ag.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [ag.i] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [ag.i] */
    public final i k(int i9) {
        T tC;
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f278i;
        c cVar = this.f276h;
        int i10 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        if (i10 < 2) {
            return null;
        }
        int iE = e(i10);
        long jMin = Long.MAX_VALUE;
        for (int i11 = 0; i11 < i10; i11++) {
            iE++;
            if (iE > i10) {
                iE = 1;
            }
            b bVar = (b) cVar.f285g.b(iE);
            if (bVar != null && bVar != this) {
                m mVar = bVar.f271a;
                if (i9 != 3) {
                    mVar.getClass();
                    int i12 = m.d.get(mVar);
                    int i13 = m.c.get(mVar);
                    boolean z10 = i9 == 1;
                    while (true) {
                        if (i12 == i13 || (z10 && m.f294e.get(mVar) == 0)) {
                            tC = 0;
                            break;
                        }
                        int i14 = i12 + 1;
                        tC = mVar.c(i12, z10);
                        if (tC != 0) {
                            break;
                        }
                        i12 = i14;
                    }
                } else {
                    tC = mVar.b();
                }
                Ref$ObjectRef ref$ObjectRef = this.f272b;
                if (tC != 0) {
                    ref$ObjectRef.element = tC;
                    j3 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f293b;
                        ?? r13 = (i) atomicReferenceFieldUpdater.get(mVar);
                        j2 = -2;
                        if (r13 == 0) {
                            break;
                        }
                        if (((r13.f288b ? 1 : 2) & i9) == 0) {
                            break;
                        }
                        k.f292f.getClass();
                        long jNanoTime = System.nanoTime() - r13.f287a;
                        long j4 = k.f290b;
                        if (jNanoTime < j4) {
                            j2 = j4 - jNanoTime;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.compareAndSet(mVar, r13, null)) {
                            ref$ObjectRef.element = r13;
                            j2 = -1;
                            break;
                        }
                    }
                    j3 = j2;
                }
                if (j3 == -1) {
                    i iVar = (i) ref$ObjectRef.element;
                    ref$ObjectRef.element = null;
                    return iVar;
                }
                if (j3 > 0) {
                    jMin = Math.min(jMin, j3);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f273e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11 = false;
        loop0: while (true) {
            boolean z12 = z11;
            while (true) {
                c cVar = this.f276h;
                cVar.getClass();
                if (c.f279j.get(cVar) == 0) {
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.c;
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.TERMINATED;
                    if (coroutineScheduler$WorkerState == coroutineScheduler$WorkerState2) {
                        break loop0;
                    }
                    i iVarA = a(this.f275g);
                    long j2 = -2097152;
                    if (iVarA != null) {
                        this.f273e = 0L;
                        this.d = 0L;
                        if (this.c == CoroutineScheduler$WorkerState.PARKING) {
                            this.c = CoroutineScheduler$WorkerState.BLOCKING;
                        }
                        boolean z13 = iVarA.f288b;
                        c cVar2 = this.f276h;
                        if (!z13) {
                            cVar2.getClass();
                            try {
                                iVarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (j(CoroutineScheduler$WorkerState.BLOCKING) && !cVar2.f() && !cVar2.e(c.f278i.get(cVar2))) {
                            cVar2.f();
                        }
                        cVar2.getClass();
                        try {
                            iVarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        c.f278i.addAndGet(cVar2, -2097152L);
                        if (this.c == coroutineScheduler$WorkerState2) {
                            break;
                        }
                        this.c = CoroutineScheduler$WorkerState.DORMANT;
                        break;
                    }
                    this.f275g = z11;
                    if (this.f273e == 0) {
                        Object obj = this.nextParkedWorker;
                        com.google.gson.internal.b bVar = c.f280p;
                        if (obj != bVar ? true : z11) {
                            f270i.set(this, -1);
                            while (this.nextParkedWorker != c.f280p) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f270i;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar3 = this.f276h;
                                cVar3.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.f279j;
                                if (atomicIntegerFieldUpdater2.get(cVar3) != 0) {
                                    break;
                                }
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState3 = this.c;
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState4 = CoroutineScheduler$WorkerState.TERMINATED;
                                if (coroutineScheduler$WorkerState3 == coroutineScheduler$WorkerState4) {
                                    break;
                                }
                                j(CoroutineScheduler$WorkerState.PARKING);
                                Thread.interrupted();
                                if (this.d == 0) {
                                    this.d = System.nanoTime() + this.f276h.c;
                                }
                                LockSupport.parkNanos(this.f276h.c);
                                if (System.nanoTime() - this.d >= 0) {
                                    this.d = 0L;
                                    c cVar4 = this.f276h;
                                    synchronized (cVar4.f285g) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar4) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.f278i;
                                                if (((int) (atomicLongFieldUpdater.get(cVar4) & 2097151)) > cVar4.f281a && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i9 = this.indexInArray;
                                                    z10 = false;
                                                    g(0);
                                                    cVar4.d(this, i9, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar4) & 2097151);
                                                    if (andDecrement != i9) {
                                                        Object objB = cVar4.f285g.b(andDecrement);
                                                        kotlin.jvm.internal.j.d(objB);
                                                        b bVar2 = (b) objB;
                                                        cVar4.f285g.c(i9, bVar2);
                                                        bVar2.g(i9);
                                                        cVar4.d(bVar2, andDecrement, i9);
                                                    }
                                                    cVar4.f285g.c(andDecrement, null);
                                                    this.c = coroutineScheduler$WorkerState4;
                                                }
                                            }
                                            z10 = false;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                } else {
                                    z10 = false;
                                }
                                z11 = z10;
                            }
                        } else {
                            c cVar5 = this.f276h;
                            cVar5.getClass();
                            if (this.nextParkedWorker == bVar) {
                                while (true) {
                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f277h;
                                    long j3 = atomicLongFieldUpdater2.get(cVar5);
                                    int i10 = this.indexInArray;
                                    this.nextParkedWorker = cVar5.f285g.b((int) (j3 & 2097151));
                                    if (atomicLongFieldUpdater2.compareAndSet(cVar5, j3, ((2097152 + j3) & j2) | ((long) i10))) {
                                        break;
                                    } else {
                                        j2 = -2097152;
                                    }
                                }
                            }
                        }
                        z11 = z11;
                    } else {
                        if (z12) {
                            j(CoroutineScheduler$WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f273e);
                            this.f273e = 0L;
                            break;
                        }
                        z12 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        j(CoroutineScheduler$WorkerState.TERMINATED);
    }
}
