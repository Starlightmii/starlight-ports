package s1;

/* JADX INFO: loaded from: classes.dex */
public final class o extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long[] f8822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8823f;

    public o(String str, boolean z10, Long[] lArr, boolean z11) {
        super(str, z10);
        this.f8822e = lArr;
        this.f8823f = z11;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        int i7 = 0;
        Long[] lArr = this.f8822e;
        boolean z10 = this.f8823f;
        if (objB == null) {
            int length = lArr.length;
            while (i7 < length) {
                if (lArr[i7] == null) {
                    return !z10;
                }
                i7++;
            }
            return z10;
        }
        if (objB instanceof Number) {
            long jZ = b2.q.Z((Number) objB);
            int length2 = lArr.length;
            while (i7 < length2) {
                Long l2 = lArr[i7];
                if (l2 != null && l2.longValue() == jZ) {
                    return !z10;
                }
                i7++;
            }
        }
        return z10;
    }
}
