package g1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u implements d, h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5981b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5982c;
    public final h1.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1.h f5983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1.h f5984f;

    public u(m1.b bVar, l1.p pVar) {
        pVar.getClass();
        this.f5980a = pVar.f6945e;
        this.f5982c = pVar.f6942a;
        h1.d dVarA = pVar.f6943b.a();
        this.d = (h1.h) dVarA;
        h1.d dVarA2 = pVar.f6944c.a();
        this.f5983e = (h1.h) dVarA2;
        h1.d dVarA3 = pVar.d.a();
        this.f5984f = (h1.h) dVarA3;
        bVar.d(dVarA);
        bVar.d(dVarA2);
        bVar.d(dVarA3);
        dVarA.a(this);
        dVarA2.a(this);
        dVarA3.a(this);
    }

    @Override // h1.a
    public final void b() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f5981b;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((h1.a) arrayList.get(i7)).b();
            i7++;
        }
    }

    @Override // g1.d
    public final void c(List list, List list2) {
    }

    public final void d(h1.a aVar) {
        this.f5981b.add(aVar);
    }
}
