package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.n;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends h implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11240g = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public e(boolean z10) {
        super(z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : f.f11241a;
    }

    public final Object c(ContinuationImpl continuationImpl) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        char c;
        while (true) {
            atomicIntegerFieldUpdater = h.f11245f;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 > 1) {
                do {
                    i9 = atomicIntegerFieldUpdater.get(this);
                    if (i9 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 1));
            } else {
                if (i10 <= 0) {
                    c = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    f11240g.set(this, null);
                    c = 0;
                    break;
                }
            }
        }
        n nVar = n.f10928a;
        if (c == 0) {
            return nVar;
        }
        if (c != 1) {
            if (c != 2) {
                throw new IllegalStateException("unexpected");
            }
            throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
        }
        kotlinx.coroutines.i iVarL = a0.l(v6.a.A(continuationImpl));
        try {
            c cVar = new c(this, iVarL);
            while (true) {
                int andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
                if (andDecrement <= 1) {
                    if (andDecrement > 0) {
                        cVar.l(nVar, this.f11246a);
                        break;
                    }
                    if (a(cVar)) {
                        break;
                    }
                }
            }
            Object objU = iVarL.u();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objU != coroutineSingletons) {
                objU = nVar;
            }
            return objU == coroutineSingletons ? objU : nVar;
        } catch (Throwable th) {
            iVarL.B();
            throw th;
        }
    }

    public final void d(Object obj) {
        while (Math.max(h.f11245f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11240g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            com.google.gson.internal.b bVar = f.f11241a;
            if (obj2 != bVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, bVar)) {
                    b();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Mutex@");
        sb2.append(a0.j(this));
        sb2.append("[isLocked=");
        sb2.append(Math.max(h.f11245f.get(this), 0) == 0);
        sb2.append(",owner=");
        sb2.append(f11240g.get(this));
        sb2.append(']');
        return sb2.toString();
    }
}
