package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0562t8;
import com.oplus.systemui.plugins.r8.AbstractC0745zn;
import com.oplus.systemui.plugins.r8.An;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0473q2;
import com.oplus.systemui.plugins.r8.C0727z5;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.F8;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.r8.V9;
import com.oplus.systemui.plugins.r8.X9;
import com.oplus.systemui.plugins.r8.Xe;
import com.oplus.systemui.plugins.r8.Y9;
import com.oplus.systemui.plugins.r8.Z9;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends Z9 implements F8 {
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_queue");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_delayed");
    public static final AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(e.class, "_isCompleted");

    @Volatile
    private volatile Object _delayed;

    @Volatile
    private volatile int _isCompleted = 0;

    @Volatile
    private volatile Object _queue;

    @Override // kotlinx.coroutines.c
    public final void A(CoroutineContext coroutineContext, Runnable runnable) {
        L(runnable);
    }

    @Override // com.oplus.systemui.plugins.r8.U9
    public final long G() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Runnable runnable;
        X9 x9;
        X9 x9B;
        if (!H()) {
            Y9 y9 = (Y9) h.get(this);
            if (y9 != null && An.b.get(y9) != 0) {
                long jNanoTime = System.nanoTime();
                do {
                    synchronized (y9) {
                        try {
                            X9[] x9Arr = y9.a;
                            X9 x10 = x9Arr != null ? x9Arr[0] : null;
                            if (x10 == null) {
                                x9B = null;
                            } else {
                                x9B = ((jNanoTime - x10.b) > 0L ? 1 : ((jNanoTime - x10.b) == 0L ? 0 : -1)) >= 0 ? M(x10) : false ? y9.b(0) : null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (x9B != null);
            }
            while (true) {
                atomicReferenceFieldUpdater = g;
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof Xe) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                        Xe xe = (Xe) obj;
                        Object objD = xe.d();
                        if (objD != Xe.g) {
                            runnable = (Runnable) objD;
                            break;
                        }
                        atomicReferenceFieldUpdater.compareAndSet(this, obj, xe.c());
                    } else if (obj != AbstractC0324kl.g) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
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
            C0473q2 c0473q2 = this.e;
            if (((c0473q2 == null || c0473q2.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof Xe) {
                        long j = Xe.f.get((Xe) obj2);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                        }
                    } else if (obj2 == AbstractC0324kl.g) {
                        return LongCompanionObject.MAX_VALUE;
                    }
                }
                Y9 y10 = (Y9) h.get(this);
                if (y10 != null) {
                    synchronized (y10) {
                        X9[] x9Arr2 = y10.a;
                        x9 = x9Arr2 != null ? x9Arr2[0] : null;
                    }
                    if (x9 != null) {
                        long jNanoTime2 = x9.b - System.nanoTime();
                        if (jNanoTime2 >= 0) {
                            return jNanoTime2;
                        }
                    }
                }
                return LongCompanionObject.MAX_VALUE;
            }
        }
        return 0L;
    }

    @Override // com.oplus.systemui.plugins.r8.U9
    public void I() {
        X9 x9B;
        AbstractC0745zn.a.set(null);
        i.set(this, 1);
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C0248i0 c0248i0 = AbstractC0324kl.g;
            if (obj == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, c0248i0)) {
                    break;
                }
            } else if (obj instanceof Xe) {
                ((Xe) obj).b();
                break;
            } else {
                if (obj == c0248i0) {
                    break;
                }
                Xe xe = new Xe(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                xe.a((Runnable) obj);
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, xe)) {
                    break;
                }
            }
        }
        while (G() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            Y9 y9 = (Y9) h.get(this);
            if (y9 == null) {
                return;
            }
            synchronized (y9) {
                x9B = An.b.get(y9) > 0 ? y9.b(0) : null;
            }
            if (x9B == null) {
                return;
            } else {
                K(jNanoTime, x9B);
            }
        }
    }

    public void L(Runnable runnable) {
        if (!M(runnable)) {
            d.j.L(runnable);
            return;
        }
        Thread threadJ = J();
        if (Thread.currentThread() != threadJ) {
            LockSupport.unpark(threadJ);
        }
    }

    public final boolean M(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (i.get(this) != 0) {
                break;
            }
            if (obj == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof Xe) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                Xe xe = (Xe) obj;
                int iA = xe.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    atomicReferenceFieldUpdater.compareAndSet(this, obj, xe.c());
                } else if (iA == 2) {
                    break;
                }
            } else {
                if (obj == AbstractC0324kl.g) {
                    break;
                }
                Xe xe2 = new Xe(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                xe2.a((Runnable) obj);
                xe2.a(runnable);
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, xe2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N() {
        Y9 y9;
        C0473q2 c0473q2 = this.e;
        if (!(c0473q2 != null ? c0473q2.isEmpty() : true) || ((y9 = (Y9) h.get(this)) != null && An.b.get(y9) != 0)) {
            return false;
        }
        Object obj = g.get(this);
        if (obj != null) {
            if (obj instanceof Xe) {
                long j = Xe.f.get((Xe) obj);
                return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
            }
            if (obj != AbstractC0324kl.g) {
                return false;
            }
        }
        return true;
    }

    public final void O(long j, X9 x9) {
        int iA;
        Thread threadJ;
        boolean z = i.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        X9 x10 = null;
        if (z) {
            iA = 1;
        } else {
            Y9 y9 = (Y9) atomicReferenceFieldUpdater.get(this);
            if (y9 == null) {
                Y9 y10 = new Y9();
                y10.c = j;
                atomicReferenceFieldUpdater.compareAndSet(this, null, y10);
                Object obj = atomicReferenceFieldUpdater.get(this);
                Intrinsics.checkNotNull(obj);
                y9 = (Y9) obj;
            }
            iA = x9.a(j, y9, this);
        }
        if (iA != 0) {
            if (iA == 1) {
                K(j, x9);
                return;
            } else {
                if (iA != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        Y9 y11 = (Y9) atomicReferenceFieldUpdater.get(this);
        if (y11 != null) {
            synchronized (y11) {
                X9[] x9Arr = y11.a;
                x10 = x9Arr != null ? x9Arr[0] : null;
            }
        }
        if (x10 != x9 || Thread.currentThread() == (threadJ = J())) {
            return;
        }
        LockSupport.unpark(threadJ);
    }

    public V8 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return AbstractC0562t8.a.m(j, runnable, coroutineContext);
    }

    @Override // com.oplus.systemui.plugins.r8.F8
    public final void p(long j, C5 c5) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? LongCompanionObject.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            V9 v9 = new V9(this, j2 + jNanoTime, c5);
            O(jNanoTime, v9);
            c5.q(new C0727z5(1, v9));
        }
    }
}
