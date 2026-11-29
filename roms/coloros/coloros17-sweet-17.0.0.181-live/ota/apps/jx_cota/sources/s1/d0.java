package s1;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8782f;

    public d0(String str, int i7, String str2, boolean z10) {
        super(str, z10);
        this.f8781e = str2;
        this.f8782f = i7;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        String str = this.f8781e;
        int i7 = this.f8782f;
        if (i7 == 1) {
            return str.equals(objB);
        }
        if (i7 == 2) {
            return !str.equals(objB);
        }
        if (objB == null) {
            return false;
        }
        int iCompareTo = str.compareTo(objB.toString());
        if (i7 == 4) {
            if (iCompareTo > 0) {
                return false;
            }
        } else if (i7 == 3) {
            if (iCompareTo >= 0) {
                return false;
            }
        } else if (i7 == 6) {
            if (iCompareTo < 0) {
                return false;
            }
        } else if (i7 != 5 || iCompareTo <= 0) {
            return false;
        }
        return true;
    }
}
