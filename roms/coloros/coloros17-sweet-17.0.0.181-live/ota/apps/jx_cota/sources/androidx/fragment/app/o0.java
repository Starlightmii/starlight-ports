package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f1563b;

    public o0(p0 p0Var, int i7) {
        this.f1563b = p0Var;
        this.f1562a = i7;
    }

    @Override // androidx.fragment.app.n0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        p0 p0Var = this.f1563b;
        Fragment fragment = p0Var.f1586w;
        int i7 = this.f1562a;
        if (fragment == null || i7 >= 0 || !fragment.getChildFragmentManager().N(-1, 0)) {
            return p0Var.O(arrayList, arrayList2, i7, 1);
        }
        return false;
    }
}
