package s1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f8797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8798f;

    public h(String str, boolean z10, double d, int i7) {
        super(str, z10);
        this.f8797e = d;
        this.f8798f = i7;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        if (objB == null || !(objB instanceof Number)) {
            return false;
        }
        double dDoubleValue = ((Number) objB).doubleValue();
        int iC = n.f.c(this.f8798f);
        double d = this.f8797e;
        if (iC != 0) {
            if (iC != 1) {
                if (iC != 2) {
                    if (iC != 3) {
                        if (iC != 4) {
                            if (iC != 5 || dDoubleValue > d) {
                                return false;
                            }
                        } else if (dDoubleValue >= d) {
                            return false;
                        }
                    } else if (dDoubleValue < d) {
                        return false;
                    }
                } else if (dDoubleValue <= d) {
                    return false;
                }
            } else if (dDoubleValue == d) {
                return false;
            }
        } else if (dDoubleValue != d) {
            return false;
        }
        return true;
    }
}
