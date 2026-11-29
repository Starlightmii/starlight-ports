package s1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8845c;

    public w(String str, boolean z10) {
        this.f8843a = str;
        this.f8844b = b2.q.s(str);
        this.f8845c = z10;
    }

    @Override // s1.b0
    public final Object a(g0 g0Var, Object obj, Object obj2) {
        boolean z10 = this.f8845c;
        String str = this.f8843a;
        if (!z10) {
            return g0Var.h(obj2, str, this.f8844b);
        }
        ArrayList arrayList = new ArrayList();
        g0Var.e(obj2, str, arrayList);
        return arrayList;
    }
}
