package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends f0 implements g, nf.b, t1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11143f = AtomicIntegerFieldUpdater.newUpdater(i.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11144g = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11145h = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final kotlin.coroutines.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.coroutines.i f11146e;

    public i(int i9, kotlin.coroutines.c cVar) {
        super(i9);
        this.d = cVar;
        this.f11146e = cVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f10996a;
    }

    public static void A(i1 i1Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + i1Var + ", already has " + obj).toString());
    }

    public static Object E(i1 i1Var, Object obj, int i9, sf.d dVar) {
        if ((obj instanceof q) || !a0.o(i9)) {
            return obj;
        }
        if (dVar != null || (i1Var instanceof f)) {
            return new p(obj, i1Var instanceof f ? (f) i1Var : null, dVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public final void B() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        com.google.gson.internal.b bVar;
        kotlin.coroutines.c cVar = this.d;
        Throwable th = null;
        kotlinx.coroutines.internal.e eVar = cVar instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) cVar : null;
        if (eVar != null) {
            do {
                atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.f11159h;
                Object obj = atomicReferenceFieldUpdater.get(eVar);
                bVar = kotlinx.coroutines.internal.a.c;
                if (obj != bVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    if (!atomicReferenceFieldUpdater.compareAndSet(eVar, obj, null)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    th = (Throwable) obj;
                    break;
                }
            } while (!atomicReferenceFieldUpdater.compareAndSet(eVar, bVar, this));
            if (th == null) {
                return;
            }
            s();
            r(th);
        }
    }

    public final void C(Object obj, int i9, sf.d dVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        do {
            atomicReferenceFieldUpdater = f11144g;
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof i1)) {
                if (obj2 instanceof j) {
                    j jVar = (j) obj2;
                    jVar.getClass();
                    if (j.c.compareAndSet(jVar, 0, 1)) {
                        if (dVar != null) {
                            n(dVar, jVar.f11206a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, E((i1) obj2, obj, i9, dVar)));
        if (!z()) {
            s();
        }
        t(i9);
    }

    public final void D(u uVar) {
        kotlin.n nVar = kotlin.n.f10928a;
        kotlin.coroutines.c cVar = this.d;
        kotlinx.coroutines.internal.e eVar = cVar instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) cVar : null;
        C(nVar, (eVar != null ? eVar.d : null) == uVar ? 4 : this.c, null);
    }

    @Override // kotlinx.coroutines.g
    public final boolean a() {
        return f11144g.get(this) instanceof i1;
    }

    @Override // kotlinx.coroutines.t1
    public final void b(kotlinx.coroutines.internal.q qVar, int i9) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f11143f;
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + i9));
        y(qVar);
    }

    @Override // kotlinx.coroutines.f0
    public final void c(CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11144g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof i1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof q) {
                return;
            }
            if (obj instanceof p) {
                p pVar = (p) obj;
                if (pVar.f11201e != null) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, p.a(pVar, null, cancellationException, 15))) {
                    f fVar = pVar.f11200b;
                    if (fVar != null) {
                        m(fVar, cancellationException);
                    }
                    sf.d dVar = pVar.c;
                    if (dVar != null) {
                        n(dVar, cancellationException, pVar.f11199a);
                        return;
                    }
                    return;
                }
            } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, new p(obj, (f) null, (sf.d) null, cancellationException, 14))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.f0
    public final kotlin.coroutines.c e() {
        return this.d;
    }

    @Override // kotlinx.coroutines.f0
    public final Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // kotlinx.coroutines.f0
    public final Object g(Object obj) {
        return obj instanceof p ? ((p) obj).f11199a : obj;
    }

    @Override // nf.b
    public final nf.b getCallerFrame() {
        kotlin.coroutines.c cVar = this.d;
        if (cVar instanceof nf.b) {
            return (nf.b) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.c
    public final kotlin.coroutines.i getContext() {
        return this.f11146e;
    }

    @Override // kotlinx.coroutines.f0
    public final Object j() {
        return f11144g.get(this);
    }

    @Override // kotlinx.coroutines.g
    public final void k(sf.b bVar) {
        y(new e(bVar, 0));
    }

    @Override // kotlinx.coroutines.g
    public final void l(Object obj, sf.d dVar) {
        C(obj, this.c, dVar);
    }

    public final void m(f fVar, Throwable th) {
        try {
            fVar.d(th);
        } catch (Throwable th2) {
            a0.m(this.f11146e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(sf.d dVar, Throwable th, Object obj) {
        kotlin.coroutines.i iVar = this.f11146e;
        try {
            dVar.invoke(th, obj, iVar);
        } catch (Throwable th2) {
            a0.m(iVar, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // kotlinx.coroutines.g
    public final com.google.gson.internal.b o(Object obj, sf.d dVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        com.google.gson.internal.b bVar;
        do {
            atomicReferenceFieldUpdater = f11144g;
            obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z10 = obj2 instanceof i1;
            bVar = a0.f10986a;
            if (!z10) {
                boolean z11 = obj2 instanceof p;
                return null;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, E((i1) obj2, obj, this.c, dVar)));
        if (z()) {
            return bVar;
        }
        s();
        return bVar;
    }

    public final void q(kotlinx.coroutines.internal.q qVar, Throwable th) {
        kotlin.coroutines.i iVar = this.f11146e;
        int i9 = f11143f.get(this) & 536870911;
        if (i9 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            qVar.h(i9, iVar);
        } catch (Throwable th2) {
            a0.m(iVar, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean r(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = f11144g;
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof i1)) {
                return false;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, new j(this, th, (obj instanceof f) || (obj instanceof kotlinx.coroutines.internal.q))));
        i1 i1Var = (i1) obj;
        if (i1Var instanceof f) {
            m((f) obj, th);
        } else if (i1Var instanceof kotlinx.coroutines.internal.q) {
            q((kotlinx.coroutines.internal.q) obj, th);
        }
        if (!z()) {
            s();
        }
        t(this.c);
        return true;
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(obj);
        if (thM51exceptionOrNullimpl != null) {
            obj = new q(thM51exceptionOrNullimpl, false);
        }
        C(obj, this.c, null);
    }

    public final void s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11145h;
        h0 h0Var = (h0) atomicReferenceFieldUpdater.get(this);
        if (h0Var == null) {
            return;
        }
        h0Var.dispose();
        atomicReferenceFieldUpdater.set(this, h1.f11142a);
    }

    public final void t(int i9) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f11143f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                kotlin.coroutines.c cVar = this.d;
                boolean z10 = i9 == 4;
                if (z10 || !(cVar instanceof kotlinx.coroutines.internal.e) || a0.o(i9) != a0.o(this.c)) {
                    a0.s(this, cVar, z10);
                    return;
                }
                kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) cVar;
                u uVar = eVar.d;
                kotlin.coroutines.i context = eVar.f11160e.getContext();
                if (uVar.k(context)) {
                    uVar.g(context, this);
                    return;
                }
                p0 p0VarA = n1.a();
                if (p0VarA.u()) {
                    p0VarA.n(this);
                    return;
                }
                p0VarA.r(true);
                try {
                    a0.s(this, cVar, true);
                    do {
                    } while (p0VarA.w());
                } catch (Throwable th) {
                    try {
                        i(th);
                    } finally {
                        p0VarA.m(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("CancellableContinuation(");
        sb2.append(a0.t(this.d));
        sb2.append("){");
        Object obj = f11144g.get(this);
        if (obj instanceof i1) {
            str = "Active";
        } else {
            str = obj instanceof j ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(a0.j(this));
        return sb2.toString();
    }

    public final Object u() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        boolean z10 = z();
        do {
            atomicIntegerFieldUpdater = f11143f;
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (z10) {
                    B();
                }
                Object obj = f11144g.get(this);
                if (obj instanceof q) {
                    throw ((q) obj).f11206a;
                }
                if (a0.o(this.c)) {
                    w0 w0Var = (w0) this.f11146e.get(v.f11258b);
                    if (w0Var != null && !w0Var.a()) {
                        CancellationException cancellationExceptionQ = w0Var.q();
                        c(cancellationExceptionQ);
                        throw cancellationExceptionQ;
                    }
                }
                return g(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 536870912 + (536870911 & i9)));
        if (((h0) f11145h.get(this)) == null) {
            w();
        }
        if (z10) {
            B();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final void v() {
        h0 h0VarW = w();
        if (h0VarW == null || (f11144g.get(this) instanceof i1)) {
            return;
        }
        h0VarW.dispose();
        f11145h.set(this, h1.f11142a);
    }

    public final h0 w() {
        w0 w0Var = (w0) this.f11146e.get(v.f11258b);
        if (w0Var == null) {
            return null;
        }
        h0 h0VarN = a0.n(w0Var, new k(this, 0));
        f11145h.compareAndSet(this, null, h0VarN);
        return h0VarN;
    }

    @Override // kotlinx.coroutines.g
    public final void x(Object obj) {
        t(this.c);
    }

    public final void y(i1 i1Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11144g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof b)) {
                if ((obj instanceof f) || (obj instanceof kotlinx.coroutines.internal.q)) {
                    A(i1Var, obj);
                    throw null;
                }
                if (obj instanceof q) {
                    q qVar = (q) obj;
                    qVar.getClass();
                    if (!q.f11205b.compareAndSet(qVar, 0, 1)) {
                        A(i1Var, obj);
                        throw null;
                    }
                    if (obj instanceof j) {
                        if (!(obj instanceof q)) {
                            qVar = null;
                        }
                        Throwable th = qVar != null ? qVar.f11206a : null;
                        if (i1Var instanceof f) {
                            m((f) i1Var, th);
                            return;
                        } else {
                            kotlin.jvm.internal.j.e(i1Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            q((kotlinx.coroutines.internal.q) i1Var, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof p) {
                    p pVar = (p) obj;
                    if (pVar.f11200b != null) {
                        A(i1Var, obj);
                        throw null;
                    }
                    if (i1Var instanceof kotlinx.coroutines.internal.q) {
                        return;
                    }
                    kotlin.jvm.internal.j.e(i1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    f fVar = (f) i1Var;
                    Throwable th2 = pVar.f11201e;
                    if (th2 != null) {
                        m(fVar, th2);
                        return;
                    } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, p.a(pVar, fVar, null, 29))) {
                        return;
                    }
                } else {
                    if (i1Var instanceof kotlinx.coroutines.internal.q) {
                        return;
                    }
                    kotlin.jvm.internal.j.e(i1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, new p(obj, (f) i1Var, (sf.d) null, (CancellationException) null, 28))) {
                        return;
                    }
                }
            } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, i1Var)) {
                return;
            }
        }
    }

    public final boolean z() {
        if (this.c == 2) {
            kotlin.coroutines.c cVar = this.d;
            kotlin.jvm.internal.j.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (kotlinx.coroutines.internal.e.f11159h.get((kotlinx.coroutines.internal.e) cVar) != null) {
                return true;
            }
        }
        return false;
    }
}
