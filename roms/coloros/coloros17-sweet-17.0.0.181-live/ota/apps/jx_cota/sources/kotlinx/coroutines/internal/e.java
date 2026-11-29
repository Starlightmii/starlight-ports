package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ta.b0;
import ta.d1;
import ta.f0;
import ta.w0;
import ta.z;

/* JADX INFO: loaded from: classes.dex */
public final class e extends z implements ca.d, aa.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6757h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final ta.o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ca.c f6758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6760g;

    public e(ta.o oVar, ca.c cVar) {
        super(-1);
        this.d = oVar;
        this.f6758e = cVar;
        this.f6759f = a.f6751b;
        Object objJ = cVar.getContext().j(0, t.f6782b);
        ka.i.b(objJ);
        this.f6760g = objJ;
        this._reusableCancellableContinuation = null;
    }

    @Override // ta.z
    public final void a(Object obj, CancellationException cancellationException) {
        if (obj instanceof ta.k) {
            ((ta.k) obj).getClass();
            throw null;
        }
    }

    @Override // ta.z
    public final aa.f b() {
        return this;
    }

    @Override // ta.z
    public final Object f() {
        Object obj = this.f6759f;
        this.f6759f = a.f6751b;
        return obj;
    }

    public final ta.d g() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            n1.c cVar = a.f6752c;
            if (obj == null) {
                this._reusableCancellableContinuation = cVar;
                return null;
            }
            if (obj instanceof ta.d) {
                if (f6757h.compareAndSet(this, obj, cVar)) {
                    return (ta.d) obj;
                }
            } else if (obj != cVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    @Override // ca.d
    public final ca.d getCallerFrame() {
        ca.c cVar = this.f6758e;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    @Override // aa.f
    public final aa.k getContext() {
        return this.f6758e.getContext();
    }

    public final boolean h() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean i(CancellationException cancellationException) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            n1.c cVar = a.f6752c;
            if (ka.i.a(obj, cVar)) {
                if (f6757h.compareAndSet(this, cVar, cancellationException)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (f6757h.compareAndSet(this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void j() {
        b0 b0Var;
        Object obj = this._reusableCancellableContinuation;
        ta.d dVar = obj instanceof ta.d ? (ta.d) obj : null;
        if (dVar == null || (b0Var = dVar.f9435f) == null) {
            return;
        }
        b0Var.a();
        dVar.f9435f = w0.f9486a;
    }

    public final Throwable k(ta.d dVar) {
        n1.c cVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            cVar = a.f6752c;
            if (obj != cVar) {
                if (obj instanceof Throwable) {
                    if (f6757h.compareAndSet(this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!f6757h.compareAndSet(this, cVar, dVar));
        return null;
    }

    @Override // aa.f
    public final void resumeWith(Object obj) {
        ca.c cVar = this.f6758e;
        aa.k context = cVar.getContext();
        Throwable thA = w9.h.a(obj);
        Object jVar = thA == null ? obj : new ta.j(thA, false);
        ta.o oVar = this.d;
        if (oVar.F()) {
            this.f6759f = jVar;
            this.f9488c = 0;
            oVar.E(context, this);
            return;
        }
        f0 f0VarA = d1.a();
        if (f0VarA.f9441c >= 4294967296L) {
            this.f6759f = jVar;
            this.f9488c = 0;
            f0VarA.H(this);
            return;
        }
        f0VarA.J(true);
        try {
            aa.k context2 = cVar.getContext();
            Object objF = a.f(context2, this.f6760g);
            try {
                cVar.resumeWith(obj);
                a.a(context2, objF);
                while (f0VarA.K()) {
                }
            } catch (Throwable th) {
                a.a(context2, objF);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                e(th2, null);
            } finally {
                f0VarA.G();
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ta.t.l(this.f6758e) + ']';
    }
}
