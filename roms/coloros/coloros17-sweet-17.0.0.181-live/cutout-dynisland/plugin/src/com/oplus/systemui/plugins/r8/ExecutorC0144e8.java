package com.oplus.systemui.plugins.r8;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.e8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0144e8 implements Executor, Closeable, AutoCloseable {
    public static final AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(ExecutorC0144e8.class, "parkedWorkersStack");
    public static final AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(ExecutorC0144e8.class, "controlState");
    public static final AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(ExecutorC0144e8.class, "_isTerminated");
    public static final C0248i0 l = new C0248i0(12, "NOT_IN_STACK");

    @Volatile
    private volatile int _isTerminated;
    public final int b;
    public final int c;

    @Volatile
    private volatile long controlState;
    public final long d;
    public final String e;
    public final Db f;
    public final Db g;
    public final Lj h;

    @Volatile
    private volatile long parkedWorkersStack;

    public ExecutorC0144e8(int i2, int i3, long j2, String str) {
        this.b = i2;
        this.c = i3;
        this.d = j2;
        this.e = str;
        if (i2 < 1) {
            throw new IllegalArgumentException(com.heytap.log.a.e(i2, "Core pool size ", " should be at least 1").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(AbstractC0517rj.g(i3, i2, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i3 > 2097150) {
            throw new IllegalArgumentException(com.heytap.log.a.e(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.f = new Db();
        this.g = new Db();
        this.h = new Lj((i2 + 1) * 2);
        this.controlState = ((long) i2) << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void m(ExecutorC0144e8 executorC0144e8, Runnable runnable, int i2) {
        executorC0144e8.b(runnable, AbstractC0466pn.g, (i2 & 4) == 0);
    }

    public final boolean A(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.b;
        if (i2 < i3) {
            int iA = a();
            if (iA == 1 && i3 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean B() {
        ExecutorC0144e8 executorC0144e8;
        C0248i0 c0248i0;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = i;
            long j2 = atomicLongFieldUpdater.get(this);
            C0117d8 c0117d8 = (C0117d8) this.h.b((int) (2097151 & j2));
            if (c0117d8 == null) {
                c0117d8 = null;
                executorC0144e8 = this;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = c0117d8.c();
                while (true) {
                    c0248i0 = l;
                    if (objC == c0248i0) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    C0117d8 c0117d9 = (C0117d8) objC;
                    iB = c0117d9.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = c0117d9.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iB >= 0) {
                    ExecutorC0144e8 executorC0144e9 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(executorC0144e9, j2, j3 | ((long) iB));
                    executorC0144e8 = executorC0144e9;
                    if (zCompareAndSet) {
                        c0117d8.g(c0248i0);
                    }
                    this = executorC0144e8;
                } else {
                    continue;
                }
            }
            if (c0117d8 == null) {
                return false;
            }
            if (C0117d8.j.compareAndSet(c0117d8, -1, 0)) {
                LockSupport.unpark(c0117d8);
                return true;
            }
            this = executorC0144e8;
        }
    }

    public final int a() {
        synchronized (this.h) {
            try {
                if (k.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = j;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.b) {
                    return 0;
                }
                if (i2 >= this.c) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.h.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C0117d8 c0117d8 = new C0117d8(this, i4);
                this.h.c(i4, c0117d8);
                if (i4 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = i3 + 1;
                c0117d8.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, Gb gb, boolean z) {
        AbstractRunnableC0410nn c0438on;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState;
        AbstractC0466pn.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC0410nn) {
            c0438on = (AbstractRunnableC0410nn) runnable;
            c0438on.b = jNanoTime;
            c0438on.c = gb;
        } else {
            c0438on = new C0438on(runnable, jNanoTime, gb);
        }
        boolean z2 = false;
        boolean z3 = c0438on.c.b == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = j;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C0117d8 c0117d8 = threadCurrentThread instanceof C0117d8 ? (C0117d8) threadCurrentThread : null;
        if (c0117d8 == null || !Intrinsics.areEqual(c0117d8.i, this)) {
            c0117d8 = null;
        }
        if (c0117d8 != null && (coroutineScheduler$WorkerState = c0117d8.d) != CoroutineScheduler$WorkerState.f && (c0438on.c.b != 0 || coroutineScheduler$WorkerState != CoroutineScheduler$WorkerState.c)) {
            c0117d8.h = true;
            Xq xq = c0117d8.b;
            if (z) {
                c0438on = xq.a(c0438on);
            } else {
                xq.getClass();
                AbstractRunnableC0410nn abstractRunnableC0410nn = (AbstractRunnableC0410nn) Xq.b.getAndSet(xq, c0438on);
                c0438on = abstractRunnableC0410nn == null ? null : xq.a(abstractRunnableC0410nn);
            }
        }
        if (c0438on != null) {
            if (!(c0438on.c.b == 1 ? this.g.a(c0438on) : this.f.a(c0438on))) {
                throw new RejectedExecutionException(com.heytap.log.a.j(new StringBuilder(), this.e, " was terminated"));
            }
        }
        if (z && c0117d8 != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || B() || A(jAddAndGet)) {
                return;
            }
            B();
            return;
        }
        if (z2 || B() || A(atomicLongFieldUpdater.get(this))) {
            return;
        }
        B();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i2;
        AbstractRunnableC0410nn abstractRunnableC0410nnA;
        if (k.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            C0117d8 c0117d8 = threadCurrentThread instanceof C0117d8 ? (C0117d8) threadCurrentThread : null;
            if (c0117d8 == null || !Intrinsics.areEqual(c0117d8.i, this)) {
                c0117d8 = null;
            }
            synchronized (this.h) {
                i2 = (int) (j.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object objB = this.h.b(i3);
                    Intrinsics.checkNotNull(objB);
                    C0117d8 c0117d9 = (C0117d8) objB;
                    if (c0117d9 != c0117d8) {
                        while (c0117d9.isAlive()) {
                            LockSupport.unpark(c0117d9);
                            c0117d9.join(10000L);
                        }
                        Xq xq = c0117d9.b;
                        Db db = this.g;
                        xq.getClass();
                        AbstractRunnableC0410nn abstractRunnableC0410nn = (AbstractRunnableC0410nn) Xq.b.getAndSet(xq, null);
                        if (abstractRunnableC0410nn != null) {
                            db.a(abstractRunnableC0410nn);
                        }
                        while (true) {
                            AbstractRunnableC0410nn abstractRunnableC0410nnB = xq.b();
                            if (abstractRunnableC0410nnB == null) {
                                break;
                            } else {
                                db.a(abstractRunnableC0410nnB);
                            }
                        }
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            Db db2 = this.g;
            db2.getClass();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Ve.a;
                Xe xe = (Xe) atomicReferenceFieldUpdater.get(db2);
                if (xe.b()) {
                    break;
                } else {
                    atomicReferenceFieldUpdater.compareAndSet(db2, xe, xe.c());
                }
            }
            Db db3 = this.f;
            db3.getClass();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Ve.a;
                Xe xe2 = (Xe) atomicReferenceFieldUpdater2.get(db3);
                if (xe2.b()) {
                    break;
                } else {
                    atomicReferenceFieldUpdater2.compareAndSet(db3, xe2, xe2.c());
                }
            }
            while (true) {
                if (c0117d8 != null) {
                    abstractRunnableC0410nnA = c0117d8.a(true);
                    if (abstractRunnableC0410nnA == null) {
                        abstractRunnableC0410nnA = (AbstractRunnableC0410nn) this.f.c();
                        if (abstractRunnableC0410nnA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    abstractRunnableC0410nnA = (AbstractRunnableC0410nn) this.f.c();
                    if (abstractRunnableC0410nnA == null && (abstractRunnableC0410nnA = (AbstractRunnableC0410nn) this.g.c()) == null) {
                        break;
                    }
                }
                try {
                    abstractRunnableC0410nnA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (c0117d8 != null) {
                c0117d8.h(CoroutineScheduler$WorkerState.f);
            }
            i.set(this, 0L);
            j.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m(this, runnable, 6);
    }

    public final void p(C0117d8 c0117d8, int i2, int i3) {
        while (true) {
            long j2 = i.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    Object objC = c0117d8.c();
                    while (true) {
                        if (objC == l) {
                            i4 = -1;
                            break;
                        }
                        if (objC == null) {
                            i4 = 0;
                            break;
                        }
                        C0117d8 c0117d9 = (C0117d8) objC;
                        int iB = c0117d9.b();
                        if (iB != 0) {
                            i4 = iB;
                            break;
                        }
                        objC = c0117d9.c();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                ExecutorC0144e8 executorC0144e8 = this;
                if (i.compareAndSet(executorC0144e8, j2, ((long) i4) | j3)) {
                    return;
                } else {
                    this = executorC0144e8;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Lj lj = this.h;
        int iA = lj.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            C0117d8 c0117d8 = (C0117d8) lj.b(i7);
            if (c0117d8 != null) {
                Xq xq = c0117d8.b;
                xq.getClass();
                int i8 = Xq.b.get(xq) != null ? (Xq.c.get(xq) - Xq.d.get(xq)) + 1 : Xq.c.get(xq) - Xq.d.get(xq);
                int iOrdinal = c0117d8.d.ordinal();
                if (iOrdinal == 0) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i8);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i3++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i8);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i4++;
                } else if (iOrdinal == 3) {
                    i5++;
                    if (i8 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i8);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iOrdinal == 4) {
                    i6++;
                }
            }
        }
        long j2 = j.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.e);
        sb4.append('@');
        sb4.append(AbstractC0423o8.t(this));
        sb4.append("[Pool Size {core = ");
        int i9 = this.b;
        sb4.append(i9);
        sb4.append(", max = ");
        com.heytap.log.a.x(sb4, this.c, "}, Worker States {CPU = ", i2, ", blocking = ");
        com.heytap.log.a.x(sb4, i3, ", parked = ", i4, ", dormant = ");
        com.heytap.log.a.x(sb4, i5, ", terminated = ", i6, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f.b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.g.b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i9 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
