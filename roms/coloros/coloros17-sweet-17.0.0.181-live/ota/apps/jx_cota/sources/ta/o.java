package ta;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends aa.a implements aa.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f9463b = new n(aa.g.f197a, m.f9459a);

    public o() {
        super(aa.g.f197a);
    }

    public abstract void E(aa.k kVar, Runnable runnable);

    public boolean F() {
        return !(this instanceof e1);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0027 A[RETURN] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ja.l, ka.j] */
    @Override // aa.a, aa.k
    public final aa.k n(aa.j jVar) {
        ka.i.e(jVar, "key");
        boolean z10 = jVar instanceof n;
        aa.l lVar = aa.l.f198a;
        if (!z10) {
            if (aa.g.f197a == jVar) {
                return lVar;
            }
            return this;
        }
        n nVar = (n) jVar;
        aa.j jVar2 = this.f188a;
        if ((jVar2 == nVar || nVar.f9461b == jVar2) && ((aa.i) nVar.f9460a.invoke(this)) != null) {
            return lVar;
        }
        return this;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [ja.l, ka.j] */
    @Override // aa.a, aa.k
    public final aa.i o(aa.j jVar) {
        aa.i iVar;
        ka.i.e(jVar, "key");
        if (!(jVar instanceof n)) {
            if (aa.g.f197a == jVar) {
                return this;
            }
            return null;
        }
        n nVar = (n) jVar;
        aa.j jVar2 = this.f188a;
        if ((jVar2 == nVar || nVar.f9461b == jVar2) && (iVar = (aa.i) nVar.f9460a.invoke(this)) != null) {
            return iVar;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + t.e(this);
    }
}
