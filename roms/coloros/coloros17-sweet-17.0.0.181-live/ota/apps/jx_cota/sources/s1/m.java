package s1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8815g;

    public m(String str, boolean z10, long j, long j3, boolean z11) {
        super(str, z10);
        this.f8813e = j;
        this.f8814f = j3;
        this.f8815g = z11;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        if (objB == null) {
            return false;
        }
        boolean z10 = objB instanceof Number;
        boolean z11 = this.f8815g;
        if (z10) {
            long jZ = b2.q.Z((Number) objB);
            if (jZ >= this.f8813e && jZ <= this.f8814f) {
                return !z11;
            }
        }
        return z11;
    }
}
