package k7;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t implements c, l7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6726b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6727c;
    public final l7.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l7.g f6728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l7.g f6729f;

    public t(q7.b bVar, p7.p pVar) {
        pVar.getClass();
        this.f6725a = pVar.f8287e;
        this.f6727c = pVar.f8284a;
        l7.c cVarA = pVar.f8285b.a();
        this.d = (l7.g) cVarA;
        l7.c cVarA2 = pVar.f8286c.a();
        this.f6728e = (l7.g) cVarA2;
        l7.c cVarA3 = pVar.d.a();
        this.f6729f = (l7.g) cVarA3;
        bVar.d(cVarA);
        bVar.d(cVarA2);
        bVar.d(cVarA3);
        cVarA.a(this);
        cVarA2.a(this);
        cVarA3.a(this);
    }

    @Override // l7.a
    public final void b() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6726b;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((l7.a) arrayList.get(i7)).b();
            i7++;
        }
    }

    @Override // k7.c
    public final void c(List list, List list2) {
    }

    public final void d(l7.a aVar) {
        this.f6726b.add(aVar);
    }
}
