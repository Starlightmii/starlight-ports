package m;

import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b0 {
    @Override // x1.b0
    public final boolean k(g gVar, c cVar) {
        c cVar2 = c.f7079b;
        synchronized (gVar) {
            try {
                if (gVar.f7092b != cVar) {
                    return false;
                }
                gVar.f7092b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x1.b0
    public final boolean l(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f7091a != obj) {
                    return false;
                }
                gVar.f7091a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x1.b0
    public final boolean m(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f7093c != fVar) {
                    return false;
                }
                gVar.f7093c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x1.b0
    public final void x(f fVar, f fVar2) {
        fVar.f7087b = fVar2;
    }

    @Override // x1.b0
    public final void y(f fVar, Thread thread) {
        fVar.f7086a = thread;
    }
}
