package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 extends ag.i {
    public int c;

    public f0(int i9) {
        super(0L, false);
        this.c = i9;
    }

    public void c(CancellationException cancellationException) {
    }

    public abstract kotlin.coroutines.c e();

    public Throwable f(Object obj) {
        q qVar = obj instanceof q ? (q) obj : null;
        if (qVar != null) {
            return qVar.f11206a;
        }
        return null;
    }

    public Object g(Object obj) {
        return obj;
    }

    public final void i(Throwable th) {
        a0.m(e().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            kotlin.coroutines.c cVarE = e();
            kotlin.jvm.internal.j.e(cVarE, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) cVarE;
            ContinuationImpl continuationImpl = eVar.f11160e;
            Object obj = eVar.f11162g;
            kotlin.coroutines.i context = continuationImpl.getContext();
            Object objN = kotlinx.coroutines.internal.a.n(context, obj);
            w0 w0Var = null;
            r1 r1VarW = objN != kotlinx.coroutines.internal.a.d ? a0.w(continuationImpl, context, objN) : null;
            try {
                kotlin.coroutines.i context2 = continuationImpl.getContext();
                Object objJ = j();
                Throwable thF = f(objJ);
                if (thF == null && a0.o(this.c)) {
                    w0Var = (w0) context2.get(v.f11258b);
                }
                if (w0Var != null && !w0Var.a()) {
                    CancellationException cancellationExceptionQ = w0Var.q();
                    c(cancellationExceptionQ);
                    continuationImpl.resumeWith(Result.m48constructorimpl(kotlin.d.a(cancellationExceptionQ)));
                } else if (thF != null) {
                    continuationImpl.resumeWith(Result.m48constructorimpl(kotlin.d.a(thF)));
                } else {
                    continuationImpl.resumeWith(Result.m48constructorimpl(g(objJ)));
                }
            } finally {
                if (r1VarW == null || r1VarW.e0()) {
                    kotlinx.coroutines.internal.a.i(context, objN);
                }
            }
        } catch (Throwable th) {
            i(th);
        }
    }
}
