package s7;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.i f9044a = x1.i.h("k", "x", "y");

    public static g1.c a(t7.b bVar, com.oplus.anim.a aVar) {
        ArrayList arrayList = new ArrayList();
        if (bVar.J() == 1) {
            bVar.b();
            while (bVar.E()) {
                t7.b bVar2 = bVar;
                com.oplus.anim.a aVar2 = aVar;
                arrayList.add(new l7.j(aVar2, p.b(bVar2, aVar2, u7.f.c(), f.f9058e, bVar.J() == 3, false)));
                bVar = bVar2;
                aVar = aVar2;
            }
            bVar.n();
            q.b(arrayList);
        } else {
            arrayList.add(new v7.a(o.b(bVar, u7.f.c())));
        }
        return new g1.c(arrayList);
    }

    public static o7.e b(t7.b bVar, com.oplus.anim.a aVar) {
        bVar.j();
        g1.c cVarA = null;
        o7.b bVarG = null;
        boolean z10 = false;
        o7.b bVarG2 = null;
        while (bVar.J() != 4) {
            int iL = bVar.L(f9044a);
            if (iL == 0) {
                cVarA = a(bVar, aVar);
            } else if (iL != 1) {
                if (iL != 2) {
                    bVar.M();
                    bVar.N();
                } else if (bVar.J() == 6) {
                    bVar.N();
                    z10 = true;
                } else {
                    bVarG = androidx.appcompat.app.b.g(bVar, aVar, true);
                }
            } else if (bVar.J() == 6) {
                bVar.N();
                z10 = true;
            } else {
                bVarG2 = androidx.appcompat.app.b.g(bVar, aVar, true);
            }
        }
        bVar.o();
        if (z10) {
            aVar.a("EffectiveAnimation doesn't support expressions.");
        }
        return cVarA != null ? cVarA : new o7.c(bVarG2, bVarG);
    }
}
