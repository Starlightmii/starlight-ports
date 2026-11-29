package va;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.ReentrantLock;
import x9.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9882c;
    public final ReentrantLock d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f9883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9884f;
    private volatile /* synthetic */ int size;

    public f(int i7, int i10) {
        this.f9881b = i7;
        this.f9882c = i10;
        if (i7 < 1) {
            throw new IllegalArgumentException(a0.c.l("ArrayChannel capacity must be at least 1, but ", i7, " was specified").toString());
        }
        this.d = new ReentrantLock();
        int iMin = Math.min(i7, 8);
        Object[] objArr = new Object[iMin];
        j.G(objArr, c.f9877a, 0, iMin);
        this.f9883e = objArr;
        this.size = 0;
    }

    @Override // va.e
    public final String a() {
        return "(buffer:capacity=" + this.f9881b + ",size=" + this.size + ')';
    }

    @Override // va.e
    public final n1.c b(Object obj) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            int i7 = this.size;
            this.f9880a.j();
            int i10 = this.f9881b;
            n1.c cVar = c.f9878b;
            n1.c cVar2 = null;
            if (i7 < i10) {
                this.size = i7 + 1;
            } else {
                int iC = n.f.c(this.f9882c);
                if (iC == 0) {
                    cVar2 = c.f9879c;
                } else if (iC != 1) {
                    if (iC != 2) {
                        throw new a1.c();
                    }
                    cVar2 = cVar;
                }
            }
            if (cVar2 != null) {
                reentrantLock.unlock();
                return cVar2;
            }
            if (i7 == 0) {
                while (true) {
                    g gVarC = c();
                    if (gVarC == null) {
                        break;
                    }
                    a aVar = (a) gVarC;
                    if (aVar.o(obj) != null) {
                        this.size = i7;
                        reentrantLock.unlock();
                        aVar.d.f8692c = obj;
                        ta.d dVar = aVar.f9876e;
                        dVar.k(dVar.f9488c);
                        return cVar;
                    }
                }
            }
            d(i7, obj);
            reentrantLock.unlock();
            return cVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(int i7, Object obj) {
        int i10 = this.f9881b;
        if (i7 >= i10) {
            Object[] objArr = this.f9883e;
            int i11 = this.f9884f;
            objArr[i11 % objArr.length] = null;
            objArr[(i7 + i11) % objArr.length] = obj;
            this.f9884f = (i11 + 1) % objArr.length;
            return;
        }
        Object[] objArr2 = this.f9883e;
        if (i7 >= objArr2.length) {
            int iMin = Math.min(objArr2.length * 2, i10);
            Object[] objArr3 = new Object[iMin];
            for (int i12 = 0; i12 < i7; i12++) {
                Object[] objArr4 = this.f9883e;
                objArr3[i12] = objArr4[(this.f9884f + i12) % objArr4.length];
            }
            Arrays.fill(objArr3, i7, iMin, c.f9877a);
            this.f9883e = objArr3;
            this.f9884f = 0;
        }
        Object[] objArr5 = this.f9883e;
        objArr5[(this.f9884f + i7) % objArr5.length] = obj;
    }

    public final boolean e(a aVar) {
        char c5;
        kotlinx.coroutines.internal.g gVar = this.f9880a;
        b bVar = new b(aVar, this);
        do {
            kotlinx.coroutines.internal.j jVarJ = gVar.j();
            if (jVarJ instanceof d) {
                break;
            }
            kotlinx.coroutines.internal.j.f6768b.lazySet(aVar, jVarJ);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.f6767a;
            atomicReferenceFieldUpdater.lazySet(aVar, gVar);
            bVar.f6765c = gVar;
            if (atomicReferenceFieldUpdater.compareAndSet(jVarJ, gVar, bVar)) {
                c5 = bVar.a(jVarJ) == null ? (char) 1 : (char) 2;
            } else {
                c5 = 0;
            }
            if (c5 == 1) {
                return true;
            }
        } while (c5 != 2);
        return false;
    }

    public final boolean f() {
        return this.size == 0;
    }

    public final Object g() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            int i7 = this.size;
            n1.c cVar = c.d;
            if (i7 == 0) {
                this.f9880a.j();
                return cVar;
            }
            Object[] objArr = this.f9883e;
            int i10 = this.f9884f;
            Object obj = objArr[i10];
            kotlinx.coroutines.internal.j jVar = null;
            objArr[i10] = null;
            this.size = i7 - 1;
            if (i7 == this.f9881b) {
                kotlinx.coroutines.internal.g gVar = this.f9880a;
                while (true) {
                    kotlinx.coroutines.internal.j jVar2 = (kotlinx.coroutines.internal.j) gVar.h();
                    if (jVar2 == gVar || !(jVar2 instanceof d)) {
                        break;
                        break;
                    }
                    kotlinx.coroutines.internal.j jVarN = jVar2.n();
                    if (jVarN == null) {
                        jVar = jVar2;
                        break;
                    }
                    jVarN.k();
                }
            }
            this.f9884f = (this.f9884f + 1) % this.f9883e.length;
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }
}
