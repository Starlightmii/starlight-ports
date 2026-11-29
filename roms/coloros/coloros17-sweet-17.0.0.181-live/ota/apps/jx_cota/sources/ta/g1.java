package ta;

/* JADX INFO: loaded from: classes.dex */
public final class g1 implements aa.i, aa.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f9443a = new g1();

    @Override // aa.k
    public final aa.k D(aa.k kVar) {
        return x1.d.y(this, kVar);
    }

    @Override // aa.i
    public final aa.j getKey() {
        return this;
    }

    @Override // aa.k
    public final Object j(Object obj, ja.p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // aa.k
    public final aa.k n(aa.j jVar) {
        return x1.d.w(this, jVar);
    }

    @Override // aa.k
    public final aa.i o(aa.j jVar) {
        ka.i.e(jVar, "key");
        if (ka.i.a(this, jVar)) {
            return this;
        }
        return null;
    }
}
