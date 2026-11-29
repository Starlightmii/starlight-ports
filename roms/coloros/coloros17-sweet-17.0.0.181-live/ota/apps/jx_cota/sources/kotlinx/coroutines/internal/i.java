package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i extends ka.c implements ja.a, qa.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6766g;

    public i(j jVar) {
        super(jVar, ta.t.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.f6766g = false;
    }

    public final qa.a b() {
        if (this.f6766g) {
            return this;
        }
        qa.a aVar = this.f6734a;
        if (aVar != null) {
            return aVar;
        }
        ka.p.f6749a.getClass();
        this.f6734a = this;
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return a().equals(iVar.a()) && this.d.equals(iVar.d) && this.f6737e.equals(iVar.f6737e) && this.f6735b.equals(iVar.f6735b);
        }
        if (obj instanceof i) {
            return obj.equals(b());
        }
        return false;
    }

    public final int hashCode() {
        return this.f6737e.hashCode() + ((this.d.hashCode() + (a().hashCode() * 31)) * 31);
    }

    @Override // ja.a
    public final Object invoke() {
        return this.f6735b.getClass().getSimpleName();
    }

    public final String toString() {
        qa.a aVarB = b();
        return aVarB != this ? aVarB.toString() : a0.c.q(new StringBuilder("property "), this.d, " (Kotlin reflection is not available)");
    }
}
