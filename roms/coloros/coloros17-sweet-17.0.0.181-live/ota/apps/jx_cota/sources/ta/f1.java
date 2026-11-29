package ta;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends kotlinx.coroutines.internal.r {
    public ThreadLocal d;

    public final boolean I() {
        ThreadLocal threadLocal = this.d;
        if (threadLocal.get() == null) {
            return false;
        }
        threadLocal.set(null);
        return true;
    }

    @Override // kotlinx.coroutines.internal.r, ta.u0
    public final void d(Object obj) {
        ThreadLocal threadLocal = this.d;
        w9.f fVar = (w9.f) threadLocal.get();
        if (fVar != null) {
            kotlinx.coroutines.internal.a.a((aa.k) fVar.f10207a, fVar.f10208b);
            threadLocal.set(null);
        }
        ca.i iVar = this.f6780c;
        Object objJ = t.j(obj);
        aa.k context = iVar.getContext();
        Object objF = kotlinx.coroutines.internal.a.f(context, null);
        f1 f1VarM = objF != kotlinx.coroutines.internal.a.f6753e ? t.m(iVar, context, objF) : null;
        try {
            iVar.resumeWith(objJ);
        } finally {
            if (f1VarM == null || f1VarM.I()) {
                kotlinx.coroutines.internal.a.a(context, objF);
            }
        }
    }
}
