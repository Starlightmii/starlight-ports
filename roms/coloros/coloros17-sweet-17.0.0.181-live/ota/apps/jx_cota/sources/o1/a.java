package o1;

import java.util.ArrayList;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q8.b f7474a = q8.b.n("k", "x", "y");

    public static n0 a(p1.c cVar, com.airbnb.lottie.j jVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar.J() == 1) {
            cVar.b();
            while (cVar.E()) {
                p1.c cVar2 = cVar;
                com.airbnb.lottie.j jVar2 = jVar;
                arrayList.add(new h1.l(jVar2, o.b(cVar2, jVar2, q1.g.c(), f.f7488e, cVar.J() == 3, false)));
                cVar = cVar2;
                jVar = jVar2;
            }
            cVar.n();
            p.b(arrayList);
        } else {
            arrayList.add(new r1.a(n.b(cVar, q1.g.c())));
        }
        return new n0(arrayList);
    }

    public static k1.e b(p1.c cVar, com.airbnb.lottie.j jVar) {
        cVar.j();
        n0 n0VarA = null;
        k1.b bVarJ = null;
        boolean z10 = false;
        k1.b bVarJ2 = null;
        while (cVar.J() != 4) {
            int iL = cVar.L(f7474a);
            if (iL == 0) {
                n0VarA = a(cVar, jVar);
            } else if (iL != 1) {
                if (iL != 2) {
                    cVar.M();
                    cVar.N();
                } else if (cVar.J() == 6) {
                    cVar.N();
                    z10 = true;
                } else {
                    bVarJ = v1.h.j(cVar, jVar, true);
                }
            } else if (cVar.J() == 6) {
                cVar.N();
                z10 = true;
            } else {
                bVarJ2 = v1.h.j(cVar, jVar, true);
            }
        }
        cVar.o();
        if (z10) {
            jVar.a("Lottie doesn't support expressions.");
        }
        return n0VarA != null ? n0VarA : new k1.c(bVarJ2, bVarJ);
    }
}
