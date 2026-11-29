package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.n;
import kotlinx.coroutines.internal.q;
import kotlinx.coroutines.t1;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11243b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f11244e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11245f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.h f11246a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h(int i9) {
        if (i9 < 0 || i9 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        j jVar = new j(0L, null, 2);
        this.head$volatile = jVar;
        this.tail$volatile = jVar;
        this._availablePermits$volatile = 1 - i9;
        this.f11246a = new kotlinx.coroutines.h(this, 2);
    }

    public final boolean a(t1 t1Var) {
        Object objD;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f11244e.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long j2 = andIncrement / ((long) i.f11250f);
        loop0: while (true) {
            objD = kotlinx.coroutines.internal.a.d(jVar, j2, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!kotlinx.coroutines.internal.a.g(objD)) {
                q qVarE = kotlinx.coroutines.internal.a.e(objD);
                while (true) {
                    q qVar = (q) atomicReferenceFieldUpdater.get(this);
                    if (qVar.c >= qVarE.c) {
                        break loop0;
                    }
                    if (!qVarE.j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, qVar, qVarE)) {
                        if (!qVar.f()) {
                            break loop0;
                        }
                        qVar.e();
                        break loop0;
                    }
                    if (qVarE.f()) {
                        qVarE.e();
                    }
                }
            } else {
                break;
            }
        }
        j jVar2 = (j) kotlinx.coroutines.internal.a.e(objD);
        int i9 = (int) (andIncrement % ((long) i.f11250f));
        AtomicReferenceArray atomicReferenceArray = jVar2.f11251e;
        if (atomicReferenceArray.compareAndSet(i9, null, t1Var)) {
            t1Var.b(jVar2, i9);
            return true;
        }
        if (!atomicReferenceArray.compareAndSet(i9, i.f11248b, i.c)) {
            return false;
        }
        boolean z10 = t1Var instanceof kotlinx.coroutines.g;
        n nVar = n.f10928a;
        if (z10) {
            ((kotlinx.coroutines.g) t1Var).l(nVar, this.f11246a);
        } else {
            if (!(t1Var instanceof kotlinx.coroutines.selects.f)) {
                throw new IllegalStateException(("unexpected: " + t1Var).toString());
            }
            ((kotlinx.coroutines.selects.f) t1Var).e(nVar);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    public final void b() {
        boolean zC;
        int i9;
        Object objD;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11245f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            zC = true;
            if (andIncrement >= 1) {
                do {
                    i9 = atomicIntegerFieldUpdater.get(this);
                    if (i9 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11243b;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = c.getAndIncrement(this);
            long j2 = andIncrement2 / ((long) i.f11250f);
            SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
            while (true) {
                objD = kotlinx.coroutines.internal.a.d(jVar, j2, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (!kotlinx.coroutines.internal.a.g(objD)) {
                    q qVarE = kotlinx.coroutines.internal.a.e(objD);
                    while (true) {
                        q qVar = (q) atomicReferenceFieldUpdater.get(this);
                        if (qVar.c >= qVarE.c) {
                            break;
                        }
                        if (!qVarE.j()) {
                            break;
                        }
                        if (atomicReferenceFieldUpdater.compareAndSet(this, qVar, qVarE)) {
                            if (!qVar.f()) {
                                break;
                            }
                            qVar.e();
                            break;
                        } else if (qVarE.f()) {
                            qVarE.e();
                        }
                    }
                } else {
                    break;
                }
            }
            j jVar2 = (j) kotlinx.coroutines.internal.a.e(objD);
            jVar2.a();
            int i10 = 0;
            if (jVar2.c > j2) {
                zC = false;
            } else {
                int i11 = (int) (andIncrement2 % ((long) i.f11250f));
                com.google.gson.internal.b bVar = i.f11248b;
                AtomicReferenceArray atomicReferenceArray = jVar2.f11251e;
                Object andSet = atomicReferenceArray.getAndSet(i11, bVar);
                if (andSet == null) {
                    int i12 = i.f11247a;
                    while (true) {
                        if (i10 >= i12) {
                            zC = true ^ atomicReferenceArray.compareAndSet(i11, i.f11248b, i.d);
                            break;
                        } else if (atomicReferenceArray.get(i11) == i.c) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                } else if (andSet == i.f11249e) {
                    zC = false;
                } else {
                    boolean z10 = andSet instanceof kotlinx.coroutines.g;
                    n nVar = n.f10928a;
                    if (z10) {
                        kotlinx.coroutines.g gVar = (kotlinx.coroutines.g) andSet;
                        com.google.gson.internal.b bVarO = gVar.o(nVar, this.f11246a);
                        if (bVarO != null) {
                            gVar.x(bVarO);
                        } else {
                            zC = false;
                        }
                    } else {
                        if (!(andSet instanceof kotlinx.coroutines.selects.f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        zC = ((kotlinx.coroutines.selects.f) andSet).c(this, nVar);
                    }
                }
            }
        } while (!zC);
    }
}
