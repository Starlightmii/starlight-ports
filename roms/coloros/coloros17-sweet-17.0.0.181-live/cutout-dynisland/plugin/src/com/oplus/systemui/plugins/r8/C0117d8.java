package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.d8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0117d8 extends Thread {
    public static final AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(C0117d8.class, "workerCtl");
    public final Xq b;
    public final Ref.ObjectRef c;
    public CoroutineScheduler$WorkerState d;
    public long e;
    public long f;
    public int g;
    public boolean h;
    public final /* synthetic */ ExecutorC0144e8 i;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;

    @Volatile
    private volatile int workerCtl;

    public C0117d8(ExecutorC0144e8 executorC0144e8, int i) {
        this.i = executorC0144e8;
        setDaemon(true);
        this.b = new Xq();
        this.c = new Ref.ObjectRef();
        this.d = CoroutineScheduler$WorkerState.e;
        this.nextParkedWorker = ExecutorC0144e8.l;
        AbstractC0266ij.b.getClass();
        this.g = AbstractC0266ij.c.b();
        f(i);
    }

    public final AbstractRunnableC0410nn a(boolean z) {
        AbstractRunnableC0410nn abstractRunnableC0410nnE;
        AbstractRunnableC0410nn abstractRunnableC0410nnE2;
        ExecutorC0144e8 executorC0144e8;
        long j2;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.d;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.b;
        AbstractRunnableC0410nn abstractRunnableC0410nn = null;
        Xq xq = this.b;
        ExecutorC0144e8 executorC0144e9 = this.i;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0144e8.j;
            do {
                executorC0144e8 = this.i;
                j2 = atomicLongFieldUpdater.get(executorC0144e8);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    xq.getClass();
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Xq.b;
                        AbstractRunnableC0410nn abstractRunnableC0410nn2 = (AbstractRunnableC0410nn) atomicReferenceFieldUpdater.get(xq);
                        if (abstractRunnableC0410nn2 == null || abstractRunnableC0410nn2.c.b != 1) {
                            int i = Xq.d.get(xq);
                            int i2 = Xq.c.get(xq);
                            while (i != i2 && Xq.e.get(xq) != 0) {
                                i2--;
                                AbstractRunnableC0410nn abstractRunnableC0410nnC = xq.c(i2, true);
                                if (abstractRunnableC0410nnC != null) {
                                    abstractRunnableC0410nn = abstractRunnableC0410nnC;
                                    break;
                                }
                            }
                            break;
                        }
                        if (atomicReferenceFieldUpdater.compareAndSet(xq, abstractRunnableC0410nn2, null)) {
                            abstractRunnableC0410nn = abstractRunnableC0410nn2;
                            break;
                        }
                    }
                    if (abstractRunnableC0410nn != null) {
                        return abstractRunnableC0410nn;
                    }
                    AbstractRunnableC0410nn abstractRunnableC0410nn3 = (AbstractRunnableC0410nn) executorC0144e9.g.c();
                    return abstractRunnableC0410nn3 == null ? i(1) : abstractRunnableC0410nn3;
                }
            } while (!ExecutorC0144e8.j.compareAndSet(executorC0144e8, j2, j2 - 4398046511104L));
            this.d = coroutineScheduler$WorkerState2;
        }
        if (z) {
            boolean z2 = d(executorC0144e9.b * 2) == 0;
            if (z2 && (abstractRunnableC0410nnE2 = e()) != null) {
                return abstractRunnableC0410nnE2;
            }
            xq.getClass();
            AbstractRunnableC0410nn abstractRunnableC0410nnB = (AbstractRunnableC0410nn) Xq.b.getAndSet(xq, null);
            if (abstractRunnableC0410nnB == null) {
                abstractRunnableC0410nnB = xq.b();
            }
            if (abstractRunnableC0410nnB != null) {
                return abstractRunnableC0410nnB;
            }
            if (!z2 && (abstractRunnableC0410nnE = e()) != null) {
                return abstractRunnableC0410nnE;
            }
        } else {
            AbstractRunnableC0410nn abstractRunnableC0410nnE3 = e();
            if (abstractRunnableC0410nnE3 != null) {
                return abstractRunnableC0410nnE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.g;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.g = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final AbstractRunnableC0410nn e() {
        int iD = d(2);
        ExecutorC0144e8 executorC0144e8 = this.i;
        if (iD == 0) {
            AbstractRunnableC0410nn abstractRunnableC0410nn = (AbstractRunnableC0410nn) executorC0144e8.f.c();
            return abstractRunnableC0410nn != null ? abstractRunnableC0410nn : (AbstractRunnableC0410nn) executorC0144e8.g.c();
        }
        AbstractRunnableC0410nn abstractRunnableC0410nn2 = (AbstractRunnableC0410nn) executorC0144e8.g.c();
        return abstractRunnableC0410nn2 != null ? abstractRunnableC0410nn2 : (AbstractRunnableC0410nn) executorC0144e8.f.c();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i.e);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.d;
        boolean z = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.b;
        if (z) {
            ExecutorC0144e8.j.addAndGet(this.i, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.d = coroutineScheduler$WorkerState;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, com.oplus.systemui.plugins.r8.nn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.oplus.systemui.plugins.r8.nn] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.oplus.systemui.plugins.r8.nn] */
    public final AbstractRunnableC0410nn i(int i) {
        int i2;
        long j2;
        T tC;
        long j3;
        long j4;
        T t;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0144e8.j;
        ExecutorC0144e8 executorC0144e8 = this.i;
        int i3 = (int) (atomicLongFieldUpdater.get(executorC0144e8) & 2097151);
        Object obj = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = LongCompanionObject.MAX_VALUE;
        while (i4 < i3) {
            int i5 = iD + 1;
            if (i5 > i3) {
                i5 = 1;
            }
            C0117d8 c0117d8 = (C0117d8) executorC0144e8.h.b(i5);
            if (c0117d8 == null || c0117d8 == this) {
                i2 = i5;
            } else {
                Xq xq = c0117d8.b;
                if (i != 3) {
                    xq.getClass();
                    int i6 = Xq.d.get(xq);
                    int i7 = Xq.c.get(xq);
                    boolean z = i == 1;
                    while (true) {
                        if (i6 != i7) {
                            j2 = 0;
                            if (!z || Xq.e.get(xq) != 0) {
                                int i8 = i6 + 1;
                                tC = xq.c(i6, z);
                                if (tC != 0) {
                                    break;
                                }
                                i6 = i8;
                            }
                        } else {
                            j2 = 0;
                        }
                        tC = obj;
                        break;
                    }
                } else {
                    tC = xq.b();
                    j2 = 0;
                }
                Ref.ObjectRef objectRef = this.c;
                Object obj2 = obj;
                if (tC == 0) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Xq.b;
                        ?? r14 = (AbstractRunnableC0410nn) atomicReferenceFieldUpdater.get(xq);
                        if (r14 == 0) {
                            j3 = -1;
                        } else {
                            j3 = -1;
                            if (((r14.c.b == 1 ? 1 : 2) & i) != 0) {
                                AbstractC0466pn.f.getClass();
                                i2 = i5;
                                long jNanoTime = System.nanoTime() - r14.b;
                                long j5 = AbstractC0466pn.b;
                                if (jNanoTime < j5) {
                                    j4 = j5 - jNanoTime;
                                    t = 0;
                                    break;
                                }
                                t = 0;
                                obj2 = null;
                                if (atomicReferenceFieldUpdater.compareAndSet(xq, r14, null)) {
                                    objectRef.element = r14;
                                    j4 = -1;
                                    break;
                                }
                                i5 = i2;
                            }
                        }
                        j4 = -2;
                        i2 = i5;
                        t = obj2;
                        break;
                    }
                } else {
                    objectRef.element = tC;
                    i2 = i5;
                    j4 = -1;
                    j3 = -1;
                    t = obj;
                }
                if (j4 == j3) {
                    AbstractRunnableC0410nn abstractRunnableC0410nn = (AbstractRunnableC0410nn) objectRef.element;
                    objectRef.element = t;
                    return abstractRunnableC0410nn;
                }
                if (j4 > j2) {
                    jMin = Math.min(jMin, j4);
                }
            }
            i4++;
            iD = i2;
            obj = null;
        }
        if (jMin == LongCompanionObject.MAX_VALUE) {
            jMin = 0;
        }
        this.f = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        int i;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                ExecutorC0144e8 executorC0144e8 = this.i;
                executorC0144e8.getClass();
                if (ExecutorC0144e8.k.get(executorC0144e8) == 0) {
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.d;
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.f;
                    if (coroutineScheduler$WorkerState == coroutineScheduler$WorkerState2) {
                        break loop0;
                    }
                    AbstractRunnableC0410nn abstractRunnableC0410nnA = a(this.h);
                    if (abstractRunnableC0410nnA == null) {
                        this.h = false;
                        if (this.f == 0) {
                            Object obj = this.nextParkedWorker;
                            C0248i0 c0248i0 = ExecutorC0144e8.l;
                            long j3 = 2097151;
                            if (obj != c0248i0) {
                                j.set(this, -1);
                                while (this.nextParkedWorker != ExecutorC0144e8.l) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j;
                                    if (atomicIntegerFieldUpdater.get(this) != -1) {
                                        break;
                                    }
                                    ExecutorC0144e8 executorC0144e9 = this.i;
                                    executorC0144e9.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC0144e8.k;
                                    if (atomicIntegerFieldUpdater2.get(executorC0144e9) != 0) {
                                        break;
                                    }
                                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState3 = this.d;
                                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState4 = CoroutineScheduler$WorkerState.f;
                                    if (coroutineScheduler$WorkerState3 == coroutineScheduler$WorkerState4) {
                                        break;
                                    }
                                    h(CoroutineScheduler$WorkerState.d);
                                    Thread.interrupted();
                                    if (this.e == 0) {
                                        this.e = System.nanoTime() + this.i.d;
                                    }
                                    LockSupport.parkNanos(this.i.d);
                                    if (System.nanoTime() - this.e >= 0) {
                                        this.e = 0L;
                                        ExecutorC0144e8 executorC0144e10 = this.i;
                                        synchronized (executorC0144e10.h) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater2.get(executorC0144e10) != 0)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC0144e8.j;
                                                    if (((int) (atomicLongFieldUpdater2.get(executorC0144e10) & j3)) > executorC0144e10.b) {
                                                        if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i2 = this.indexInArray;
                                                            f(0);
                                                            executorC0144e10.p(this, i2, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(executorC0144e10) & j3);
                                                            if (andDecrement != i2) {
                                                                Object objB = executorC0144e10.h.b(andDecrement);
                                                                Intrinsics.checkNotNull(objB);
                                                                C0117d8 c0117d8 = (C0117d8) objB;
                                                                executorC0144e10.h.c(i2, c0117d8);
                                                                c0117d8.f(i2);
                                                                executorC0144e10.p(c0117d8, andDecrement, i2);
                                                            }
                                                            executorC0144e10.h.c(andDecrement, null);
                                                            Unit unit = Unit.a;
                                                            this.d = coroutineScheduler$WorkerState4;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    j3 = j3;
                                }
                            } else {
                                ExecutorC0144e8 executorC0144e11 = this.i;
                                executorC0144e11.getClass();
                                if (this.nextParkedWorker == c0248i0) {
                                    do {
                                        atomicLongFieldUpdater = ExecutorC0144e8.i;
                                        j2 = atomicLongFieldUpdater.get(executorC0144e11);
                                        i = this.indexInArray;
                                        this.nextParkedWorker = executorC0144e11.h.b((int) (j2 & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(executorC0144e11, j2, ((2097152 + j2) & (-2097152)) | ((long) i)));
                                }
                            }
                        } else {
                            if (z) {
                                h(CoroutineScheduler$WorkerState.d);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f);
                                this.f = 0L;
                                break;
                            }
                            z = true;
                        }
                    } else {
                        this.f = 0L;
                        int i3 = abstractRunnableC0410nnA.c.b;
                        this.e = 0L;
                        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState5 = this.d;
                        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState6 = CoroutineScheduler$WorkerState.d;
                        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState7 = CoroutineScheduler$WorkerState.c;
                        if (coroutineScheduler$WorkerState5 == coroutineScheduler$WorkerState6) {
                            this.d = coroutineScheduler$WorkerState7;
                        }
                        ExecutorC0144e8 executorC0144e12 = this.i;
                        if (i3 != 0 && h(coroutineScheduler$WorkerState7) && !executorC0144e12.B() && !executorC0144e12.A(ExecutorC0144e8.j.get(executorC0144e12))) {
                            executorC0144e12.B();
                        }
                        executorC0144e12.getClass();
                        try {
                            abstractRunnableC0410nnA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                        }
                        if (i3 != 0) {
                            ExecutorC0144e8.j.addAndGet(executorC0144e12, -2097152L);
                            if (this.d == coroutineScheduler$WorkerState2) {
                                break;
                            }
                            this.d = CoroutineScheduler$WorkerState.e;
                            break;
                        }
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(CoroutineScheduler$WorkerState.f);
    }
}
