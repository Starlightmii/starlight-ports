package s3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends l.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8858i;

    @Override // l.l, java.util.Map
    public final void clear() {
        this.f8858i = 0;
        super.clear();
    }

    @Override // l.l, java.util.Map
    public final int hashCode() {
        if (this.f8858i == 0) {
            this.f8858i = super.hashCode();
        }
        return this.f8858i;
    }

    @Override // l.l
    public final void i(l.b bVar) {
        this.f8858i = 0;
        super.i(bVar);
    }

    @Override // l.l
    public final Object j(int i7) {
        this.f8858i = 0;
        return super.j(i7);
    }

    @Override // l.l
    public final Object k(int i7, Object obj) {
        this.f8858i = 0;
        return super.k(i7, obj);
    }

    @Override // l.l, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f8858i = 0;
        return super.put(obj, obj2);
    }
}
