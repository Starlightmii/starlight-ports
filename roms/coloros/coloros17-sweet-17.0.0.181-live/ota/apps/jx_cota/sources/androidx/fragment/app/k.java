package androidx.fragment.app;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f1543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0.e f1544b;

    public k(k1 k1Var, e0.e eVar) {
        this.f1543a = k1Var;
        this.f1544b = eVar;
    }

    public final void a() {
        k1 k1Var = this.f1543a;
        HashSet hashSet = k1Var.f1548e;
        if (hashSet.remove(this.f1544b) && hashSet.isEmpty()) {
            k1Var.b();
        }
    }

    public final boolean b() {
        k1 k1Var = this.f1543a;
        int iD = a0.c.d(k1Var.f1547c.mView);
        int i7 = k1Var.f1545a;
        if (iD != i7) {
            return (iD == 2 || i7 == 2) ? false : true;
        }
        return true;
    }
}
