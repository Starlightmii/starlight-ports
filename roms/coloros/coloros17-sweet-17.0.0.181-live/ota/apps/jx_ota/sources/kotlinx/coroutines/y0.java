package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y0 extends kotlinx.coroutines.internal.h implements h0, t0 {
    public c1 d;

    @Override // kotlinx.coroutines.t0
    public final boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.t0
    public final f1 c() {
        return null;
    }

    @Override // kotlinx.coroutines.h0
    public final void dispose() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        Object obj2;
        kotlinx.coroutines.internal.h hVar;
        kotlinx.coroutines.internal.n nVar;
        c1 c1VarI = i();
        do {
            atomicReferenceFieldUpdater = c1.f11004a;
            obj = atomicReferenceFieldUpdater.get(c1VarI);
            if (!(obj instanceof y0)) {
                if (!(obj instanceof t0) || ((t0) obj).c() == null) {
                    return;
                }
                do {
                    atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.h.f11168a;
                    obj2 = atomicReferenceFieldUpdater2.get(this);
                    if (obj2 instanceof kotlinx.coroutines.internal.n) {
                        kotlinx.coroutines.internal.h hVar2 = ((kotlinx.coroutines.internal.n) obj2).f11179a;
                        return;
                    }
                    if (obj2 == this) {
                        return;
                    }
                    kotlin.jvm.internal.j.e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                    hVar = (kotlinx.coroutines.internal.h) obj2;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = kotlinx.coroutines.internal.h.c;
                    nVar = (kotlinx.coroutines.internal.n) atomicReferenceFieldUpdater3.get(hVar);
                    if (nVar == null) {
                        nVar = new kotlinx.coroutines.internal.n(hVar);
                        atomicReferenceFieldUpdater3.set(hVar, nVar);
                    }
                } while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, nVar));
                hVar.e();
                return;
            }
            if (obj != this) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(c1VarI, obj, a0.f10993j));
    }

    public w0 getParent() {
        return i();
    }

    public final c1 i() {
        c1 c1Var = this.d;
        if (c1Var != null) {
            return c1Var;
        }
        kotlin.jvm.internal.j.n("job");
        throw null;
    }

    public abstract boolean j();

    public abstract void k(Throwable th);

    @Override // kotlinx.coroutines.internal.h
    public final String toString() {
        return getClass().getSimpleName() + '@' + a0.j(this) + "[job@" + a0.j(i()) + ']';
    }
}
