package s1;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f8779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8780f;

    public c0(String str, boolean z10, String[] strArr, boolean z11) {
        super(str, z10);
        this.f8779e = strArr;
        this.f8780f = z11;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        String[] strArr = this.f8779e;
        int length = strArr.length;
        int i7 = 0;
        while (true) {
            boolean z10 = this.f8780f;
            if (i7 >= length) {
                return z10;
            }
            String str = strArr[i7];
            if (str == objB) {
                return !z10;
            }
            if (str != null && str.equals(objB)) {
                return !z10;
            }
            i7++;
        }
    }
}
