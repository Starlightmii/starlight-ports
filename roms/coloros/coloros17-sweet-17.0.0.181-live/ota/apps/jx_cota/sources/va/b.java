package va;

import kotlinx.coroutines.internal.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h {
    public final /* synthetic */ f d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, f fVar) {
        super(aVar);
        this.d = fVar;
    }

    @Override // kotlinx.coroutines.internal.b
    public final n1.c c(Object obj) {
        if (this.d.f()) {
            return null;
        }
        return kotlinx.coroutines.internal.a.d;
    }
}
