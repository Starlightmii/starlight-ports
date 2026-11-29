package s7;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.i f9086a = x1.i.h("k");

    public static ArrayList a(t7.a aVar, com.oplus.anim.a aVar2, float f2, d0 d0Var, boolean z10) {
        t7.a aVar3;
        com.oplus.anim.a aVar4;
        float f10;
        d0 d0Var2;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (aVar.J() == 6) {
            aVar2.a("Effective doesn't support expressions.");
            return arrayList;
        }
        aVar.j();
        while (aVar.E()) {
            if (aVar.L(f9086a) != 0) {
                aVar.N();
            } else if (aVar.J() == 1) {
                aVar.b();
                if (aVar.J() == 7) {
                    t7.a aVar5 = aVar;
                    com.oplus.anim.a aVar6 = aVar2;
                    float f11 = f2;
                    d0 d0Var3 = d0Var;
                    boolean z12 = z10;
                    v7.a aVarB = p.b(aVar5, aVar6, f11, d0Var3, false, z12);
                    aVar3 = aVar5;
                    aVar4 = aVar6;
                    f10 = f11;
                    d0Var2 = d0Var3;
                    z11 = z12;
                    arrayList.add(aVarB);
                } else {
                    aVar3 = aVar;
                    aVar4 = aVar2;
                    f10 = f2;
                    d0Var2 = d0Var;
                    z11 = z10;
                    while (aVar3.E()) {
                        arrayList.add(p.b(aVar3, aVar4, f10, d0Var2, true, z11));
                    }
                }
                aVar3.n();
                aVar = aVar3;
                aVar2 = aVar4;
                f2 = f10;
                d0Var = d0Var2;
                z10 = z11;
            } else {
                t7.a aVar7 = aVar;
                arrayList.add(p.b(aVar7, aVar2, f2, d0Var, false, z10));
                aVar = aVar7;
            }
        }
        aVar.o();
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
            v7.a aVar = (v7.a) arrayList.get(i10);
            i10++;
            v7.a aVar2 = (v7.a) arrayList.get(i10);
            aVar.f9863h = Float.valueOf(aVar2.f9862g);
            if (aVar.f9859c == null && (obj = aVar2.f9858b) != null) {
                aVar.f9859c = obj;
                if (aVar instanceof l7.j) {
                    ((l7.j) aVar).d();
                }
            }
        }
        v7.a aVar3 = (v7.a) arrayList.get(i7);
        if ((aVar3.f9858b == null || aVar3.f9859c == null) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
