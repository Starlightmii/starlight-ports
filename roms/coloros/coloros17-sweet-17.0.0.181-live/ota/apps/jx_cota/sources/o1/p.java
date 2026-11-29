package o1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q8.b f7513a = q8.b.n("k");

    public static ArrayList a(p1.b bVar, com.airbnb.lottie.j jVar, float f2, d0 d0Var, boolean z10) {
        p1.b bVar2;
        com.airbnb.lottie.j jVar2;
        float f10;
        d0 d0Var2;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (bVar.J() == 6) {
            jVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        bVar.j();
        while (bVar.E()) {
            if (bVar.L(f7513a) != 0) {
                bVar.N();
            } else if (bVar.J() == 1) {
                bVar.b();
                if (bVar.J() == 7) {
                    p1.b bVar3 = bVar;
                    com.airbnb.lottie.j jVar3 = jVar;
                    float f11 = f2;
                    d0 d0Var3 = d0Var;
                    boolean z12 = z10;
                    r1.a aVarB = o.b(bVar3, jVar3, f11, d0Var3, false, z12);
                    bVar2 = bVar3;
                    jVar2 = jVar3;
                    f10 = f11;
                    d0Var2 = d0Var3;
                    z11 = z12;
                    arrayList.add(aVarB);
                } else {
                    bVar2 = bVar;
                    jVar2 = jVar;
                    f10 = f2;
                    d0Var2 = d0Var;
                    z11 = z10;
                    while (bVar2.E()) {
                        arrayList.add(o.b(bVar2, jVar2, f10, d0Var2, true, z11));
                    }
                }
                bVar2.n();
                bVar = bVar2;
                jVar = jVar2;
                f2 = f10;
                d0Var = d0Var2;
                z10 = z11;
            } else {
                p1.b bVar4 = bVar;
                arrayList.add(o.b(bVar4, jVar, f2, d0Var, false, z10));
                bVar = bVar4;
            }
        }
        bVar.o();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i7;
        Object obj;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            i7 = size - 1;
            if (i10 >= i7) {
                break;
            }
            r1.a aVar = (r1.a) arrayList.get(i10);
            i10++;
            r1.a aVar2 = (r1.a) arrayList.get(i10);
            aVar.f8483h = Float.valueOf(aVar2.f8482g);
            if (aVar.f8479c == null && (obj = aVar2.f8478b) != null) {
                aVar.f8479c = obj;
                if (aVar instanceof h1.l) {
                    ((h1.l) aVar).d();
                }
            }
        }
        r1.a aVar3 = (r1.a) arrayList.get(i7);
        if ((aVar3.f8478b == null || aVar3.f8479c == null) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
