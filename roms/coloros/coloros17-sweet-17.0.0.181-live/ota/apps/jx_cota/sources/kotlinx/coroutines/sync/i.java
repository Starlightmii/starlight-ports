package kotlinx.coroutines.sync;

import androidx.lifecycle.i0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.o;
import kotlinx.coroutines.internal.p;
import ta.t;
import ta.z0;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6828a = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_state");
    volatile /* synthetic */ Object _state;

    public final Object a(i0 i0Var) throws Throwable {
        a aVar;
        n1.c cVar;
        k kVar;
        while (true) {
            Object obj = this._state;
            boolean z10 = obj instanceof a;
            aVar = j.d;
            cVar = j.f6831c;
            kVar = k.f10214a;
            if (z10) {
                if (((a) obj).f6820a != cVar) {
                    break;
                }
                if (f6828a.compareAndSet(this, obj, aVar)) {
                }
            } else {
                if (obj instanceof f) {
                    if (((f) obj).owner != null) {
                        break;
                    }
                    throw new IllegalStateException("Already locked by null".toString());
                }
                if (!(obj instanceof o)) {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
                ((o) obj).a(this);
            }
        }
        ta.d dVarF = t.f(x1.j.i(i0Var));
        d dVar = new d(this, dVarF);
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof a) {
                a aVar2 = (a) obj2;
                if (aVar2.f6820a != cVar) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6828a;
                    n1.c cVar2 = aVar2.f6820a;
                    f fVar = new f();
                    fVar.owner = cVar2;
                    atomicReferenceFieldUpdater.compareAndSet(this, obj2, fVar);
                } else if (f6828a.compareAndSet(this, obj2, aVar)) {
                    dVarF.s(kVar, dVarF.f9488c, new h(0, this));
                    break;
                }
            } else if (obj2 instanceof f) {
                f fVar2 = (f) obj2;
                if (fVar2.owner == null) {
                    throw new IllegalStateException("Already locked by null".toString());
                }
                while (!fVar2.j().e(dVar, fVar2)) {
                }
                if (this._state == obj2 || !e.d.compareAndSet(dVar, 0, 1)) {
                    dVarF.o(new z0(dVar));
                    break;
                }
                dVar = new d(this, dVarF);
            } else {
                if (!(obj2 instanceof o)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((o) obj2).a(this);
            }
        }
        Object objL = dVarF.l();
        ba.a aVar3 = ba.a.f2642a;
        if (objL != aVar3) {
            objL = kVar;
        }
        return objL == aVar3 ? objL : kVar;
    }

    public final void b() {
        kotlinx.coroutines.internal.j jVar;
        while (true) {
            Object obj = this._state;
            if (obj instanceof a) {
                if (((a) obj).f6820a == j.f6831c) {
                    throw new IllegalStateException("Mutex is not locked");
                }
                if (f6828a.compareAndSet(this, obj, j.f6832e)) {
                    return;
                }
            } else if (obj instanceof o) {
                ((o) obj).a(this);
            } else {
                if (!(obj instanceof f)) {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
                f fVar = (f) obj;
                while (true) {
                    jVar = (kotlinx.coroutines.internal.j) fVar.h();
                    if (jVar == fVar) {
                        jVar = null;
                        break;
                    } else if (jVar.m()) {
                        break;
                    } else {
                        ((p) jVar.h()).f6779a.k();
                    }
                }
                if (jVar == null) {
                    g gVar = new g(fVar);
                    if (f6828a.compareAndSet(this, obj, gVar) && gVar.a(this) == null) {
                        return;
                    }
                } else {
                    e eVar = (e) jVar;
                    if (eVar.p()) {
                        fVar.owner = j.f6830b;
                        eVar.o();
                        return;
                    }
                }
            }
        }
    }

    public final String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof a) {
                return "Mutex[" + ((a) obj).f6820a + ']';
            }
            if (!(obj instanceof o)) {
                if (!(obj instanceof f)) {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
                return "Mutex[" + ((f) obj).owner + ']';
            }
            ((o) obj).a(this);
        }
    }
}
