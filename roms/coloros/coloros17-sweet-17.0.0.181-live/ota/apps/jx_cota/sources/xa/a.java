package xa;

import aa.i;
import aa.j;
import aa.k;
import ja.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f10718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f10719b;

    public a(k kVar, Throwable th) {
        this.f10718a = th;
        this.f10719b = kVar;
    }

    @Override // aa.k
    public final k D(k kVar) {
        return this.f10719b.D(kVar);
    }

    @Override // aa.k
    public final Object j(Object obj, p pVar) {
        return this.f10719b.j(obj, pVar);
    }

    @Override // aa.k
    public final k n(j jVar) {
        return this.f10719b.n(jVar);
    }

    @Override // aa.k
    public final i o(j jVar) {
        return this.f10719b.o(jVar);
    }
}
