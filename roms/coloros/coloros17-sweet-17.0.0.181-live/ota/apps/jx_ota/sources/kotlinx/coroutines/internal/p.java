package kotlinx.coroutines.internal;

import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes2.dex */
public class p extends kotlinx.coroutines.a implements nf.b {
    public final kotlin.coroutines.c d;

    public p(kotlin.coroutines.c cVar, kotlin.coroutines.i iVar) {
        super(iVar, true);
        this.d = cVar;
    }

    @Override // kotlinx.coroutines.c1
    public final boolean Q() {
        return true;
    }

    @Override // nf.b
    public final nf.b getCallerFrame() {
        kotlin.coroutines.c cVar = this.d;
        if (cVar instanceof nf.b) {
            return (nf.b) cVar;
        }
        return null;
    }

    @Override // kotlinx.coroutines.c1
    public void y(Object obj) {
        a.j(a0.r(obj), v6.a.A(this.d));
    }

    @Override // kotlinx.coroutines.c1
    public void z(Object obj) {
        this.d.resumeWith(a0.r(obj));
    }
}
