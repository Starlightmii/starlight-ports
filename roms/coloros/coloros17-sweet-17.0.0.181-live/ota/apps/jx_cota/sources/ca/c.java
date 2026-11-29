package ca;

import aa.k;
import ta.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {
    private final k _context;
    private transient aa.f intercepted;

    public c(aa.f fVar, k kVar) {
        super(fVar);
        this._context = kVar;
    }

    @Override // aa.f
    public k getContext() {
        k kVar = this._context;
        ka.i.b(kVar);
        return kVar;
    }

    public final aa.f intercepted() {
        aa.f fVar = this.intercepted;
        if (fVar != null) {
            return fVar;
        }
        aa.h hVar = (aa.h) getContext().o(aa.g.f197a);
        aa.f eVar = hVar != null ? new kotlinx.coroutines.internal.e((o) hVar, this) : this;
        this.intercepted = eVar;
        return eVar;
    }

    @Override // ca.a
    public void releaseIntercepted() {
        aa.f fVar = this.intercepted;
        if (fVar != null && fVar != this) {
            aa.i iVarO = getContext().o(aa.g.f197a);
            ka.i.b(iVarO);
            ((kotlinx.coroutines.internal.e) fVar).j();
        }
        this.intercepted = b.f2735a;
    }

    public c(aa.f fVar) {
        this(fVar, fVar != null ? fVar.getContext() : null);
    }
}
