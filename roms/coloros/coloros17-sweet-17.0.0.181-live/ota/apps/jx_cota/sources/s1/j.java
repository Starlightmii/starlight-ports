package s1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f8800b;

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        boolean z10 = this.f8799a;
        ArrayList arrayList = this.f8800b;
        if (z10) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj4 = arrayList.get(i7);
                i7++;
                if (!((i) obj4).a(g0Var, obj, obj2, obj3)) {
                }
            }
            return true;
        }
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj5 = arrayList.get(i10);
            i10++;
            if (((i) obj5).a(g0Var, obj, obj2, obj3)) {
                return true;
            }
        }
        return false;
    }
}
