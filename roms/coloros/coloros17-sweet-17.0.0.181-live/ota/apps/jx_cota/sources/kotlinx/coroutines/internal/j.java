package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6767a = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6768b = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_prev");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6769c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public void a() {
        m();
    }

    public final boolean e(j jVar, j jVar2) {
        f6768b.lazySet(jVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6767a;
        atomicReferenceFieldUpdater.lazySet(jVar, jVar2);
        if (!atomicReferenceFieldUpdater.compareAndSet(this, jVar2, jVar)) {
            return false;
        }
        jVar.g(jVar2);
        return true;
    }

    public final j f() {
        j jVar;
        Object obj;
        loop0: while (true) {
            j jVar2 = (j) this._prev;
            jVar = jVar2;
            while (true) {
                j jVar3 = null;
                while (true) {
                    obj = jVar._next;
                    if (obj == this) {
                        if (jVar2 != jVar && !f6768b.compareAndSet(this, jVar2, jVar)) {
                            break;
                        }
                        break;
                    }
                    if (l()) {
                        return null;
                    }
                    if (obj == null) {
                        break loop0;
                    }
                    if (obj instanceof o) {
                        ((o) obj).a(jVar);
                        break;
                    }
                    if (!(obj instanceof p)) {
                        jVar3 = jVar;
                        jVar = (j) obj;
                    } else {
                        if (jVar3 != null) {
                            break;
                        }
                        jVar = (j) jVar._prev;
                    }
                }
                if (!f6767a.compareAndSet(jVar3, jVar, ((p) obj).f6779a)) {
                    break;
                }
                jVar = jVar3;
            }
        }
        return jVar;
    }

    public final void g(j jVar) {
        j jVar2;
        do {
            jVar2 = (j) jVar._prev;
            if (h() != jVar) {
                return;
            }
        } while (!f6768b.compareAndSet(jVar, jVar2, this));
        if (l()) {
            jVar.f();
        }
    }

    public final Object h() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof o)) {
                return obj;
            }
            ((o) obj).a(this);
        }
    }

    public final j i() {
        j jVar;
        Object objH = h();
        p pVar = objH instanceof p ? (p) objH : null;
        return (pVar == null || (jVar = pVar.f6779a) == null) ? (j) objH : jVar;
    }

    public final j j() {
        j jVarF = f();
        if (jVarF != null) {
            return jVarF;
        }
        Object obj = this._prev;
        while (true) {
            j jVar = (j) obj;
            if (!jVar.l()) {
                return jVar;
            }
            obj = jVar._prev;
        }
    }

    public final void k() {
        while (true) {
            Object objH = this.h();
            if (!(objH instanceof p)) {
                this.f();
                return;
            }
            this = ((p) objH).f6779a;
        }
    }

    public boolean l() {
        return h() instanceof p;
    }

    public boolean m() {
        return n() == null;
    }

    public final j n() {
        Object objH;
        j jVar;
        p pVar;
        do {
            objH = h();
            if (objH instanceof p) {
                return ((p) objH).f6779a;
            }
            if (objH == this) {
                return (j) objH;
            }
            jVar = (j) objH;
            pVar = (p) jVar._removedRef;
            if (pVar == null) {
                pVar = new p(jVar);
                f6769c.lazySet(jVar, pVar);
            }
        } while (!f6767a.compareAndSet(this, objH, pVar));
        jVar.f();
        return null;
    }

    public String toString() {
        return new i(this) + '@' + ta.t.e(this);
    }
}
