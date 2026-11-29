package s1;

/* JADX INFO: loaded from: classes.dex */
public final class r extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f8835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8837i;

    public r(String str, boolean z10, String str2, String str3, String[] strArr, boolean z11) {
        super(str, z10);
        this.f8833e = str2;
        this.f8834f = str3;
        this.f8835g = strArr;
        this.f8837i = z11;
        int length = str2 != null ? str2.length() : 0;
        length = str3 != null ? length + str3.length() : length;
        if (strArr != null) {
            for (String str4 : strArr) {
                length += str4.length();
            }
        }
        this.f8836h = length;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        int length;
        Object objB = b(g0Var, obj, obj3);
        if (objB == null) {
            return false;
        }
        String string = objB.toString();
        int length2 = string.length();
        int i7 = this.f8836h;
        boolean z10 = this.f8837i;
        if (length2 < i7) {
            return z10;
        }
        String str = this.f8833e;
        if (str == null) {
            length = 0;
        } else {
            if (!string.startsWith(str)) {
                return z10;
            }
            length = str.length();
        }
        String[] strArr = this.f8835g;
        if (strArr != null) {
            for (String str2 : strArr) {
                int iIndexOf = string.indexOf(str2, length);
                if (iIndexOf == -1) {
                    return z10;
                }
                length = iIndexOf + str2.length();
            }
        }
        String str3 = this.f8834f;
        return (str3 == null || string.endsWith(str3)) ? !z10 : z10;
    }
}
