package ta;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends o0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f9440e;

    public f(d dVar) {
        this.f9440e = dVar;
    }

    @Override // ja.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        p((Throwable) obj);
        return w9.k.f10214a;
    }

    @Override // ta.q0
    public final void p(Throwable th) {
        b0 b0Var;
        u0 u0VarO = o();
        d dVar = this.f9440e;
        dVar.getClass();
        CancellationException cancellationExceptionP = u0VarO.p();
        if (!dVar.p() ? false : ((kotlinx.coroutines.internal.e) dVar.d).i(cancellationExceptionP)) {
            return;
        }
        dVar.j(cancellationExceptionP);
        if (dVar.p() || (b0Var = dVar.f9435f) == null) {
            return;
        }
        b0Var.a();
        dVar.f9435f = w0.f9486a;
    }
}
