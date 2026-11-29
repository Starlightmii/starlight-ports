package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6787h = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f6788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6790c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f6793g;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    volatile /* synthetic */ int workerCtl;

    public a(b bVar, int i7) {
        this.f6793g = bVar;
        setDaemon(true);
        this.f6788a = new m();
        this.f6789b = 4;
        this.workerCtl = 0;
        this.nextParkedWorker = b.j;
        na.e eVar = na.f.f7366a;
        this.f6791e = na.f.f7367b.a().nextInt();
        f(i7);
    }

    public final h a(boolean z10) {
        h hVarE;
        h hVarE2;
        long j;
        h hVarC;
        if (this.f6789b != 1) {
            b bVar = this.f6793g;
            do {
                j = bVar.controlState;
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    if (z10) {
                        m mVar = this.f6788a;
                        mVar.getClass();
                        hVarC = (h) m.f6816b.getAndSet(mVar, null);
                        if (hVarC == null) {
                            hVarC = mVar.c();
                        }
                        if (hVarC == null) {
                            hVarC = (h) this.f6793g.f6800e.d();
                        }
                    } else {
                        hVarC = (h) this.f6793g.f6800e.d();
                    }
                    return hVarC == null ? i(true) : hVarC;
                }
            } while (!b.f6795h.compareAndSet(bVar, j, j - 4398046511104L));
            this.f6789b = 1;
        }
        if (z10) {
            boolean z11 = d(this.f6793g.f6797a * 2) == 0;
            if (z11 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            m mVar2 = this.f6788a;
            mVar2.getClass();
            h hVarC2 = (h) m.f6816b.getAndSet(mVar2, null);
            if (hVarC2 == null) {
                hVarC2 = mVar2.c();
            }
            if (hVarC2 != null) {
                return hVarC2;
            }
            if (!z11 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(false);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i7) {
        int i10 = this.f6791e;
        int i11 = i10 ^ (i10 << 13);
        int i12 = i11 ^ (i11 >> 17);
        int i13 = i12 ^ (i12 << 5);
        this.f6791e = i13;
        int i14 = i7 - 1;
        return (i14 & i7) == 0 ? i14 & i13 : (Integer.MAX_VALUE & i13) % i7;
    }

    public final h e() {
        int iD = d(2);
        b bVar = this.f6793g;
        if (iD == 0) {
            h hVar = (h) bVar.d.d();
            return hVar != null ? hVar : (h) bVar.f6800e.d();
        }
        h hVar2 = (h) bVar.f6800e.d();
        return hVar2 != null ? hVar2 : (h) bVar.d.d();
    }

    public final void f(int i7) {
        StringBuilder sb = new StringBuilder("DefaultDispatcher-worker-");
        this.f6793g.getClass();
        sb.append(i7 == 0 ? "TERMINATED" : String.valueOf(i7));
        setName(sb.toString());
        this.indexInArray = i7;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i7) {
        int i10 = this.f6789b;
        boolean z10 = i10 == 1;
        if (z10) {
            b.f6795h.addAndGet(this.f6793g, 4398046511104L);
        }
        if (i10 != i7) {
            this.f6789b = i7;
        }
        return z10;
    }

    public final h i(boolean z10) {
        long jE;
        int i7 = (int) (this.f6793g.controlState & TarConstants.MAXID);
        if (i7 < 2) {
            return null;
        }
        int iD = d(i7);
        b bVar = this.f6793g;
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < i7; i10++) {
            iD++;
            if (iD > i7) {
                iD = 1;
            }
            a aVar = (a) bVar.f6801f.b(iD);
            if (aVar != null && aVar != this) {
                if (z10) {
                    jE = this.f6788a.d(aVar.f6788a);
                } else {
                    m mVar = this.f6788a;
                    m mVar2 = aVar.f6788a;
                    mVar.getClass();
                    h hVarC = mVar2.c();
                    if (hVarC != null) {
                        h hVar = (h) m.f6816b.getAndSet(mVar, hVarC);
                        if (hVar != null) {
                            mVar.a(hVar);
                        }
                        jE = -1;
                    } else {
                        jE = mVar.e(mVar2, false);
                    }
                }
                if (jE == -1) {
                    m mVar3 = this.f6788a;
                    mVar3.getClass();
                    h hVar2 = (h) m.f6816b.getAndSet(mVar3, null);
                    return hVar2 == null ? mVar3.c() : hVar2;
                }
                if (jE > 0) {
                    jMin = Math.min(jMin, jE);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.d = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z10 = false;
            while (true) {
                if (this.f6793g.isTerminated() || this.f6789b == 5) {
                    break loop0;
                }
                h hVarA = a(this.f6792f);
                if (hVarA != null) {
                    this.d = 0L;
                    int i7 = hVarA.f6806b.f6807a;
                    this.f6790c = 0L;
                    if (this.f6789b == 3) {
                        this.f6789b = 2;
                    }
                    b bVar = this.f6793g;
                    if (i7 != 0 && h(2) && !bVar.E() && !bVar.D(bVar.controlState)) {
                        bVar.E();
                    }
                    bVar.getClass();
                    try {
                        hVarA.run();
                    } catch (Throwable th) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                    }
                    if (i7 != 0) {
                        b.f6795h.addAndGet(bVar, -2097152L);
                        if (this.f6789b == 5) {
                            break;
                        }
                        this.f6789b = 4;
                        break;
                    }
                    break;
                }
                this.f6792f = false;
                if (this.d != 0) {
                    if (z10) {
                        h(3);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.d);
                        this.d = 0L;
                        break;
                    }
                    z10 = true;
                } else if (this.nextParkedWorker != b.j) {
                    this.workerCtl = -1;
                    while (this.nextParkedWorker != b.j && this.workerCtl == -1 && !this.f6793g.isTerminated() && this.f6789b != 5) {
                        h(3);
                        Thread.interrupted();
                        if (this.f6790c == 0) {
                            this.f6790c = System.nanoTime() + this.f6793g.f6799c;
                        }
                        LockSupport.parkNanos(this.f6793g.f6799c);
                        if (System.nanoTime() - this.f6790c >= 0) {
                            this.f6790c = 0L;
                            b bVar2 = this.f6793g;
                            synchronized (bVar2.f6801f) {
                                try {
                                    if (!bVar2.isTerminated()) {
                                        if (((int) (bVar2.controlState & TarConstants.MAXID)) > bVar2.f6797a) {
                                            if (f6787h.compareAndSet(this, -1, 1)) {
                                                int i10 = this.indexInArray;
                                                f(0);
                                                bVar2.o(this, i10, 0);
                                                int andDecrement = (int) (b.f6795h.getAndDecrement(bVar2) & TarConstants.MAXID);
                                                if (andDecrement != i10) {
                                                    Object objB = bVar2.f6801f.b(andDecrement);
                                                    ka.i.b(objB);
                                                    a aVar = (a) objB;
                                                    bVar2.f6801f.c(i10, aVar);
                                                    aVar.f(i10);
                                                    bVar2.o(aVar, andDecrement, i10);
                                                }
                                                bVar2.f6801f.c(andDecrement, null);
                                                this.f6789b = 5;
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                } else {
                    this.f6793g.n(this);
                }
            }
        }
        h(5);
    }
}
