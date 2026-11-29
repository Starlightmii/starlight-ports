package ta;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class d extends z implements aa.f, ca.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f9432g = AtomicIntegerFieldUpdater.newUpdater(d.class, "_decision");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9433h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    public final aa.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final aa.k f9434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f9435f;

    public d(aa.f fVar, int i7) {
        super(i7);
        this.d = fVar;
        this.f9434e = fVar.getContext();
        this._decision = 0;
        this._state = b.f9429a;
    }

    public static void q(z0 z0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + z0Var + ", already has " + obj).toString());
    }

    public static Object t(x0 x0Var, Object obj, int i7, ja.l lVar) {
        if (obj instanceof j) {
            return obj;
        }
        if (i7 != 1 && i7 != 2) {
            return obj;
        }
        if (lVar != null || ((x0Var instanceof z0) && !(x0Var instanceof z0))) {
            return new i(obj, x0Var instanceof z0 ? (z0) x0Var : null, lVar, (CancellationException) null, 16);
        }
        return obj;
    }

    @Override // ta.z
    public final void a(Object obj, CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        CancellationException cancellationException2;
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof x0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof j) {
                return;
            }
            if (obj2 instanceof i) {
                i iVar = (i) obj2;
                if (iVar.f9449e != null) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (f9433h.compareAndSet(this, obj2, i.a(iVar, null, cancellationException, 15))) {
                    z0 z0Var = iVar.f9447b;
                    if (z0Var != null) {
                        h(z0Var, cancellationException);
                    }
                    ja.l lVar = iVar.f9448c;
                    if (lVar != null) {
                        i(lVar, cancellationException);
                        return;
                    }
                    return;
                }
                cancellationException2 = cancellationException;
            } else {
                cancellationException2 = cancellationException;
                if (f9433h.compareAndSet(this, obj2, new i(obj2, (z0) null, (ja.l) null, cancellationException2, 14))) {
                    return;
                }
            }
            cancellationException = cancellationException2;
        }
    }

    @Override // ta.z
    public final aa.f b() {
        return this.d;
    }

    @Override // ta.z
    public final Throwable c(Object obj) {
        Throwable thC = super.c(obj);
        if (thC != null) {
            return thC;
        }
        return null;
    }

    @Override // ta.z
    public final Object d(Object obj) {
        return obj instanceof i ? ((i) obj).f9446a : obj;
    }

    @Override // ta.z
    public final Object f() {
        return this._state;
    }

    public final void g(z0 z0Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            z0Var.invoke(th);
        } catch (Throwable th2) {
            t.g(this.f9434e, new a1.c("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // ca.d
    public final ca.d getCallerFrame() {
        aa.f fVar = this.d;
        if (fVar instanceof ca.d) {
            return (ca.d) fVar;
        }
        return null;
    }

    @Override // aa.f
    public final aa.k getContext() {
        return this.f9434e;
    }

    public final void h(z0 z0Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            z0Var.a(th);
        } catch (Throwable th2) {
            t.g(this.f9434e, new a1.c("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void i(ja.l lVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            t.g(this.f9434e, new a1.c("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void j(Throwable th) {
        Object obj;
        boolean z10;
        b0 b0Var;
        do {
            obj = this._state;
            if (!(obj instanceof x0)) {
                return;
            } else {
                z10 = obj instanceof z0;
            }
        } while (!f9433h.compareAndSet(this, obj, new e(this, th, z10)));
        z0 z0Var = z10 ? (z0) obj : null;
        if (z0Var != null) {
            h(z0Var, th);
        }
        if (!p() && (b0Var = this.f9435f) != null) {
            b0Var.a();
            this.f9435f = w0.f9486a;
        }
        k(this.f9488c);
    }

    public final void k(int i7) {
        do {
            int i10 = this._decision;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                aa.f fVar = this.d;
                boolean z10 = i7 == 4;
                if (!z10 && (fVar instanceof kotlinx.coroutines.internal.e)) {
                    boolean z11 = i7 == 1 || i7 == 2;
                    int i11 = this.f9488c;
                    if (z11 == (i11 == 1 || i11 == 2)) {
                        o oVar = ((kotlinx.coroutines.internal.e) fVar).d;
                        aa.k context = ((kotlinx.coroutines.internal.e) fVar).f6758e.getContext();
                        if (oVar.F()) {
                            oVar.E(context, this);
                            return;
                        }
                        f0 f0VarA = d1.a();
                        if (f0VarA.f9441c >= 4294967296L) {
                            f0VarA.H(this);
                            return;
                        }
                        f0VarA.J(true);
                        try {
                            t.k(this, this.d, true);
                            do {
                            } while (f0VarA.K());
                        } catch (Throwable th) {
                            try {
                                e(th, null);
                            } finally {
                                f0VarA.G();
                            }
                        }
                        return;
                    }
                }
                t.k(this, fVar, z10);
                return;
            }
        } while (!f9432g.compareAndSet(this, 0, 2));
    }

    public final Object l() throws Throwable {
        w0 w0Var;
        m0 m0Var;
        kotlinx.coroutines.internal.e eVar;
        Throwable thK;
        Throwable thK2;
        boolean zP = p();
        do {
            int i7 = this._decision;
            w0Var = w0.f9486a;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zP) {
                    aa.f fVar = this.d;
                    eVar = fVar instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) fVar : null;
                    if (eVar != null && (thK = eVar.k(this)) != null) {
                        b0 b0Var = this.f9435f;
                        if (b0Var != null) {
                            b0Var.a();
                            this.f9435f = w0Var;
                        }
                        j(thK);
                    }
                }
                Object obj = this._state;
                if (obj instanceof j) {
                    throw ((j) obj).f9452a;
                }
                int i10 = this.f9488c;
                if ((i10 != 1 && i10 != 2) || (m0Var = (m0) this.f9434e.o(p.f9465b)) == null || m0Var.b()) {
                    return d(obj);
                }
                CancellationException cancellationExceptionP = ((u0) m0Var).p();
                a(obj, cancellationExceptionP);
                throw cancellationExceptionP;
            }
        } while (!f9432g.compareAndSet(this, 0, 1));
        if (this.f9435f == null) {
            n();
        }
        if (zP) {
            aa.f fVar2 = this.d;
            eVar = fVar2 instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) fVar2 : null;
            if (eVar != null && (thK2 = eVar.k(this)) != null) {
                b0 b0Var2 = this.f9435f;
                if (b0Var2 != null) {
                    b0Var2.a();
                    this.f9435f = w0Var;
                }
                j(thK2);
            }
        }
        return ba.a.f2642a;
    }

    public final void m() {
        b0 b0VarN = n();
        if (b0VarN == null || (this._state instanceof x0)) {
            return;
        }
        b0VarN.a();
        this.f9435f = w0.f9486a;
    }

    public final b0 n() {
        m0 m0Var = (m0) this.f9434e.o(p.f9465b);
        if (m0Var == null) {
            return null;
        }
        b0 b0VarH = t.h(m0Var, new f(this), 2);
        this.f9435f = b0VarH;
        return b0VarH;
    }

    public final void o(z0 z0Var) {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof b)) {
                if (obj instanceof z0) {
                    q(z0Var, obj);
                    throw null;
                }
                if (obj instanceof j) {
                    j jVar = (j) obj;
                    jVar.getClass();
                    if (!j.f9451b.compareAndSet(jVar, 0, 1)) {
                        q(z0Var, obj);
                        throw null;
                    }
                    if (obj instanceof e) {
                        if (obj == null) {
                            jVar = null;
                        }
                        g(z0Var, jVar != null ? jVar.f9452a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    if (iVar.f9447b != null) {
                        q(z0Var, obj);
                        throw null;
                    }
                    if (z0Var instanceof z0) {
                        return;
                    }
                    Throwable th = iVar.f9449e;
                    if (th != null) {
                        g(z0Var, th);
                        return;
                    } else {
                        if (f9433h.compareAndSet(this, obj, i.a(iVar, z0Var, null, 29))) {
                            return;
                        }
                    }
                } else {
                    if (z0Var instanceof z0) {
                        return;
                    }
                    if (f9433h.compareAndSet(this, obj, new i(obj, z0Var, (ja.l) null, (CancellationException) null, 28))) {
                        return;
                    }
                }
            } else if (f9433h.compareAndSet(this, obj, z0Var)) {
                return;
            }
        }
    }

    public final boolean p() {
        return this.f9488c == 2 && ((kotlinx.coroutines.internal.e) this.d).h();
    }

    public final boolean r() {
        Object obj = this._state;
        if (!(obj instanceof i) || ((i) obj).d == null) {
            this._decision = 0;
            this._state = b.f9429a;
            return true;
        }
        b0 b0Var = this.f9435f;
        if (b0Var == null) {
            return false;
        }
        b0Var.a();
        this.f9435f = w0.f9486a;
        return false;
    }

    @Override // aa.f
    public final void resumeWith(Object obj) {
        Throwable thA = w9.h.a(obj);
        if (thA != null) {
            obj = new j(thA, false);
        }
        s(obj, this.f9488c, null);
    }

    public final void s(Object obj, int i7, ja.l lVar) {
        Object obj2;
        b0 b0Var;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof x0)) {
                if (obj2 instanceof e) {
                    e eVar = (e) obj2;
                    eVar.getClass();
                    if (e.f9437c.compareAndSet(eVar, 0, 1)) {
                        if (lVar != null) {
                            i(lVar, eVar.f9452a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        } while (!f9433h.compareAndSet(this, obj2, t((x0) obj2, obj, i7, lVar)));
        if (!p() && (b0Var = this.f9435f) != null) {
            b0Var.a();
            this.f9435f = w0.f9486a;
        }
        k(i7);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(t.l(this.d));
        sb.append("){");
        Object obj = this._state;
        if (obj instanceof x0) {
            str = "Active";
        } else {
            str = obj instanceof e ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(t.e(this));
        return sb.toString();
    }

    public final n1.c u(Object obj, ja.l lVar) {
        Object obj2;
        n1.c cVar;
        b0 b0Var;
        do {
            obj2 = this._state;
            boolean z10 = obj2 instanceof x0;
            cVar = t.f9473a;
            if (!z10) {
                boolean z11 = obj2 instanceof i;
                return null;
            }
        } while (!f9433h.compareAndSet(this, obj2, t((x0) obj2, obj, this.f9488c, lVar)));
        if (!p() && (b0Var = this.f9435f) != null) {
            b0Var.a();
            this.f9435f = w0.f9486a;
        }
        return cVar;
    }
}
