package s1;

/* JADX INFO: loaded from: classes.dex */
public final class n extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f8819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8820f;

    public n(String str, boolean z10, long[] jArr, boolean z11) {
        super(str, z10);
        this.f8819e = jArr;
        this.f8820f = z11;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        if (objB == null) {
            return false;
        }
        boolean z10 = objB instanceof Number;
        boolean z11 = this.f8820f;
        if (z10) {
            long jZ = b2.q.Z((Number) objB);
            for (long j : this.f8819e) {
                if (j == jZ) {
                    return !z11;
                }
            }
        }
        return z11;
    }
}
