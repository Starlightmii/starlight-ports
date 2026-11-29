package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f1682b;

    public j0(k0 k0Var, int i9) {
        this.f1682b = k0Var;
        this.f1681a = i9;
    }

    @Override // androidx.fragment.app.i0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        k0 k0Var = this.f1682b;
        u uVar = k0Var.f1697q;
        int i9 = this.f1681a;
        if (uVar == null || i9 >= 0 || !uVar.j().K()) {
            return k0Var.L(arrayList, arrayList2, i9, 1);
        }
        return false;
    }
}
