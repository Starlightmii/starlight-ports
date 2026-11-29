package ta;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends kotlinx.coroutines.scheduling.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9488c;

    public z(int i7) {
        super(0L, kotlinx.coroutines.scheduling.k.f6813f);
        this.f9488c = i7;
    }

    public abstract void a(Object obj, CancellationException cancellationException);

    public abstract aa.f b();

    public Throwable c(Object obj) {
        j jVar = obj instanceof j ? (j) obj : null;
        if (jVar != null) {
            return jVar.f9452a;
        }
        return null;
    }

    public Object d(Object obj) {
        return obj;
    }

    public final void e(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            x1.d.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        ka.i.b(th);
        t.g(b().getContext(), new s("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object f();

    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        m0 m0Var;
        Object objA = w9.k.f10214a;
        kotlinx.coroutines.scheduling.i iVar = this.f6806b;
        try {
            kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) b();
            ca.c cVar = eVar.f6758e;
            Object obj = eVar.f6760g;
            aa.k context = cVar.getContext();
            Object objF = kotlinx.coroutines.internal.a.f(context, obj);
            f1 f1VarM = objF != kotlinx.coroutines.internal.a.f6753e ? t.m(cVar, context, objF) : null;
            try {
                aa.k context2 = cVar.getContext();
                Object objF2 = f();
                Throwable thC = c(objF2);
                if (thC == null) {
                    int i7 = this.f9488c;
                    boolean z10 = true;
                    if (i7 != 1 && i7 != 2) {
                        z10 = false;
                    }
                    if (z10) {
                        m0Var = (m0) context2.o(p.f9465b);
                    } else {
                        m0Var = null;
                    }
                } else {
                    m0Var = null;
                }
                if (m0Var != null && !m0Var.b()) {
                    CancellationException cancellationExceptionP = ((u0) m0Var).p();
                    a(objF2, cancellationExceptionP);
                    cVar.resumeWith(ra.i.a(cancellationExceptionP));
                } else if (thC != null) {
                    cVar.resumeWith(ra.i.a(thC));
                } else {
                    cVar.resumeWith(d(objF2));
                }
                if (f1VarM == null || f1VarM.I()) {
                    kotlinx.coroutines.internal.a.a(context, objF);
                }
                try {
                    iVar.getClass();
                } catch (Throwable th) {
                    objA = ra.i.a(th);
                }
                e(null, w9.h.a(objA));
            } catch (Throwable th2) {
                if (f1VarM == null || f1VarM.I()) {
                    kotlinx.coroutines.internal.a.a(context, objF);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                iVar.getClass();
            } catch (Throwable th4) {
                objA = ra.i.a(th4);
            }
            e(th3, w9.h.a(objA));
        }
    }
}
