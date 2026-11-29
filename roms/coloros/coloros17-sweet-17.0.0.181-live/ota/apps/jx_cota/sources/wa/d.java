package wa;

import ka.o;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q8.b f10224a;

    public d(q8.b bVar) {
        this.f10224a = bVar;
    }

    @Override // wa.e
    public final Object collect(f fVar, aa.f fVar2) {
        o oVar = new o();
        oVar.f6748a = xa.c.f10721a;
        Object objCollect = this.f10224a.collect(new c(this, oVar, fVar), fVar2);
        return objCollect == ba.a.f2642a ? objCollect : k.f10214a;
    }
}
