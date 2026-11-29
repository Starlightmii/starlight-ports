package ta;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 extends f0 implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9438f = AtomicReferenceFieldUpdater.newUpdater(e0.class, Object.class, "_queue");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    static {
        AtomicReferenceFieldUpdater.newUpdater(e0.class, Object.class, "_delayed");
    }

    @Override // ta.o
    public final void E(aa.k kVar, Runnable runnable) {
        L(runnable);
    }

    public void L(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (this._isCompleted == 0) {
                if (obj == null) {
                    if (f9438f.compareAndSet(this, null, runnable)) {
                        break;
                    }
                } else if (obj instanceof kotlinx.coroutines.internal.m) {
                    kotlinx.coroutines.internal.m mVar = (kotlinx.coroutines.internal.m) obj;
                    int iA = mVar.a(runnable);
                    if (iA == 0) {
                        break;
                    } else if (iA == 1) {
                        f9438f.compareAndSet(this, obj, mVar.e());
                    } else if (iA != 2) {
                    }
                } else if (obj != t.f9474b) {
                    kotlinx.coroutines.internal.m mVar2 = new kotlinx.coroutines.internal.m(8, true);
                    mVar2.a((Runnable) obj);
                    mVar2.a(runnable);
                    if (f9438f.compareAndSet(this, obj, mVar2)) {
                        break;
                    }
                }
            }
            u.f9482g.L(runnable);
            return;
        }
        Thread threadI = I();
        if (Thread.currentThread() != threadI) {
            LockSupport.unpark(threadI);
        }
    }

    public final boolean M() {
        com.google.android.material.datepicker.u uVar = this.f9442e;
        if (uVar == null || uVar.f4482a == uVar.f4483b) {
            Object obj = this._queue;
            if (obj != null) {
                if (obj instanceof kotlinx.coroutines.internal.m) {
                    return ((kotlinx.coroutines.internal.m) obj).d();
                }
                if (obj == t.f9474b) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x006d, code lost:
    
        if (((kotlinx.coroutines.internal.m) r0).d() == false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long N() {
        /*
            r7 = this;
            boolean r0 = r7.K()
            r1 = 0
            if (r0 == 0) goto La
            goto L75
        La:
            java.lang.Object r0 = r7._delayed
            ta.d0 r0 = (ta.d0) r0
        Le:
            java.lang.Object r0 = r7._queue
            r3 = 0
            if (r0 != 0) goto L14
            goto L41
        L14:
            boolean r4 = r0 instanceof kotlinx.coroutines.internal.m
            if (r4 == 0) goto L31
            r3 = r0
            kotlinx.coroutines.internal.m r3 = (kotlinx.coroutines.internal.m) r3
            java.lang.Object r4 = r3.f()
            n1.c r5 = kotlinx.coroutines.internal.m.f6774g
            if (r4 == r5) goto L27
            r3 = r4
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            goto L41
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = ta.e0.f9438f
            kotlinx.coroutines.internal.m r3 = r3.e()
            r4.compareAndSet(r7, r0, r3)
            goto Le
        L31:
            n1.c r4 = ta.t.f9474b
            if (r0 != r4) goto L36
            goto L41
        L36:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = ta.e0.f9438f
            boolean r3 = r4.compareAndSet(r7, r0, r3)
            if (r3 == 0) goto Le
            r3 = r0
            java.lang.Runnable r3 = (java.lang.Runnable) r3
        L41:
            if (r3 == 0) goto L47
            r3.run()
            return r1
        L47:
            com.google.android.material.datepicker.u r0 = r7.f9442e
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 != 0) goto L52
        L50:
            r5 = r3
            goto L5a
        L52:
            int r5 = r0.f4482a
            int r0 = r0.f4483b
            if (r5 != r0) goto L59
            goto L50
        L59:
            r5 = r1
        L5a:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L5f
            goto L75
        L5f:
            java.lang.Object r0 = r7._queue
            if (r0 == 0) goto L76
            boolean r5 = r0 instanceof kotlinx.coroutines.internal.m
            if (r5 == 0) goto L70
            kotlinx.coroutines.internal.m r0 = (kotlinx.coroutines.internal.m) r0
            boolean r0 = r0.d()
            if (r0 != 0) goto L76
            goto L75
        L70:
            n1.c r7 = ta.t.f9474b
            if (r0 != r7) goto L75
            goto L7a
        L75:
            return r1
        L76:
            java.lang.Object r7 = r7._delayed
            ta.d0 r7 = (ta.d0) r7
        L7a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ta.e0.N():long");
    }

    public final void O() {
        this._queue = null;
        this._delayed = null;
    }

    @Override // ta.f0
    public void shutdown() {
        d1.f9436a.set(null);
        this._isCompleted = 1;
        while (true) {
            Object obj = this._queue;
            n1.c cVar = t.f9474b;
            if (obj == null) {
                if (f9438f.compareAndSet(this, null, cVar)) {
                    break;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.m) {
                ((kotlinx.coroutines.internal.m) obj).b();
                break;
            } else {
                if (obj == cVar) {
                    break;
                }
                kotlinx.coroutines.internal.m mVar = new kotlinx.coroutines.internal.m(8, true);
                mVar.a((Runnable) obj);
                if (f9438f.compareAndSet(this, obj, mVar)) {
                    break;
                }
            }
        }
        while (N() <= 0) {
        }
        System.nanoTime();
    }
}
