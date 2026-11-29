package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f1744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f1745b;

    public final void a(u uVar, m mVar) {
        n nVarA = mVar.a();
        n nVar = this.f1744a;
        ka.i.e(nVar, "state1");
        if (nVarA.compareTo(nVar) < 0) {
            nVar = nVarA;
        }
        this.f1744a = nVar;
        this.f1745b.a(uVar, mVar);
        this.f1744a = nVarA;
    }
}
