package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11168a = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11169b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean d(h hVar, int i9) {
        h hVarE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            hVarE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f11169b;
            if (hVarE == null) {
                Object obj = atomicReferenceFieldUpdater2.get(this);
                while (true) {
                    hVarE = (h) obj;
                    if (!hVarE.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater2.get(hVarE);
                }
            }
            if (hVarE instanceof g) {
                return (((g) hVarE).d & i9) == 0 && hVarE.d(hVar, i9);
            }
            atomicReferenceFieldUpdater2.set(hVar, hVarE);
            atomicReferenceFieldUpdater = f11168a;
            atomicReferenceFieldUpdater.set(hVar, this);
        } while (!atomicReferenceFieldUpdater.compareAndSet(hVarE, this, hVar));
        hVar.f(this);
        return true;
    }

    public final h e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f11169b;
            h hVar = (h) atomicReferenceFieldUpdater2.get(this);
            h hVar2 = hVar;
            while (true) {
                h hVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f11168a;
                    obj = atomicReferenceFieldUpdater.get(hVar2);
                    if (obj == this) {
                        if (hVar != hVar2 && !atomicReferenceFieldUpdater2.compareAndSet(this, hVar, hVar2)) {
                            break;
                        }
                        return hVar2;
                    }
                    if (h()) {
                        return null;
                    }
                    if (!(obj instanceof n)) {
                        kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        hVar3 = hVar2;
                        hVar2 = (h) obj;
                    } else {
                        if (hVar3 != null) {
                            break;
                        }
                        hVar2 = (h) atomicReferenceFieldUpdater2.get(hVar2);
                    }
                }
                if (!atomicReferenceFieldUpdater.compareAndSet(hVar3, hVar2, ((n) obj).f11179a)) {
                    break;
                }
                hVar2 = hVar3;
            }
        }
    }

    public final void f(h hVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h hVar2;
        do {
            atomicReferenceFieldUpdater = f11169b;
            hVar2 = (h) atomicReferenceFieldUpdater.get(hVar);
            if (f11168a.get(this) != hVar) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(hVar, hVar2, this));
        if (h()) {
            hVar.e();
        }
    }

    public final h g() {
        h hVar;
        Object obj = f11168a.get(this);
        n nVar = obj instanceof n ? (n) obj : null;
        if (nVar != null && (hVar = nVar.f11179a) != null) {
            return hVar;
        }
        kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (h) obj;
    }

    public boolean h() {
        return f11168a.get(this) instanceof n;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0
            public Object get() {
                return this.receiver.getClass().getSimpleName();
            }
        } + '@' + a0.j(this);
    }
}
