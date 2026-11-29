package aa;

import ja.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f188a;

    public a(j jVar) {
        this.f188a = jVar;
    }

    @Override // aa.k
    public final k D(k kVar) {
        return x1.d.y(this, kVar);
    }

    @Override // aa.i
    public final j getKey() {
        return this.f188a;
    }

    @Override // aa.k
    public final Object j(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // aa.k
    public k n(j jVar) {
        return x1.d.w(this, jVar);
    }

    @Override // aa.k
    public i o(j jVar) {
        ka.i.e(jVar, "key");
        if (ka.i.a(getKey(), jVar)) {
            return this;
        }
        return null;
    }
}
