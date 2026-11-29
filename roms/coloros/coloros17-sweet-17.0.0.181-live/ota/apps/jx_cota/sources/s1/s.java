package s1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f8838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f8839b;

    public s(String[] strArr) {
        this.f8838a = strArr;
        this.f8839b = new long[strArr.length];
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8839b;
            if (i7 >= jArr.length) {
                return;
            }
            jArr[i7] = b2.q.s(strArr[i7]);
            i7++;
        }
    }

    @Override // s1.b0
    public final Object a(g0 g0Var, Object obj, Object obj2) {
        String[] strArr = this.f8838a;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (int i7 = 0; i7 < strArr.length; i7++) {
            arrayList.add(g0Var.h(obj2, strArr[i7], this.f8839b[i7]));
        }
        return arrayList;
    }
}
