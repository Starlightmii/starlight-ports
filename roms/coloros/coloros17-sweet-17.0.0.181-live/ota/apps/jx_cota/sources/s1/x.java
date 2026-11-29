package s1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class x implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8848c;

    public x(int i7, int i10, int i11) {
        this.f8846a = i7;
        this.f8847b = i10;
        this.f8848c = i11;
    }

    @Override // s1.b0
    public final Object a(g0 g0Var, Object obj, Object obj2) {
        int iIntValue = l.b(g0Var, obj2).intValue();
        int i7 = this.f8846a;
        if (i7 < 0) {
            i7 += iIntValue;
        }
        int i10 = this.f8847b;
        if (i10 < 0) {
            i10 += iIntValue;
        }
        int i11 = this.f8848c;
        int i12 = ((i10 - i7) / i11) + 1;
        if (i12 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i12);
        while (i7 <= i10 && i7 < iIntValue) {
            arrayList.add(g0.f(i7, obj2));
            i7 += i11;
        }
        return arrayList;
    }
}
