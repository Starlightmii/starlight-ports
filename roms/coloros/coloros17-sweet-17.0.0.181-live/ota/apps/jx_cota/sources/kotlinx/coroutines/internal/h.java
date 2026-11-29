package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f6764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f6765c;

    public h(j jVar) {
        this.f6764b = jVar;
    }

    @Override // kotlinx.coroutines.internal.b
    public final void b(Object obj, Object obj2) {
        j jVar = (j) obj;
        boolean z10 = obj2 == null;
        j jVar2 = this.f6764b;
        j jVar3 = z10 ? jVar2 : this.f6765c;
        if (jVar3 != null && j.f6767a.compareAndSet(jVar, this, jVar3) && z10) {
            g gVar = this.f6765c;
            ka.i.b(gVar);
            jVar2.g(gVar);
        }
    }
}
