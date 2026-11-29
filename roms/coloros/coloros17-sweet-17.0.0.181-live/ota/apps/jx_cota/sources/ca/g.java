package ca;

import aa.k;
import aa.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends a {
    public g(aa.f fVar) {
        super(fVar);
        if (fVar != null && fVar.getContext() != l.f198a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // aa.f
    public k getContext() {
        return l.f198a;
    }
}
