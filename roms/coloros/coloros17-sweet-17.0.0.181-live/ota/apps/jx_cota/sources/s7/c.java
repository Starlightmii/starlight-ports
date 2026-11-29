package s7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.i f9050a = x1.i.h("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x1.i f9051b = x1.i.h("k");

    /* JADX WARN: Code duplicated, block: B:72:0x0174  */
    public static o7.d a(t7.b bVar, com.oplus.anim.a aVar) {
        o7.a aVar2;
        o7.b bVar2;
        boolean z10 = bVar.J() == 3;
        if (z10) {
            bVar.j();
        }
        o7.b bVar3 = null;
        g1.c cVarA = null;
        o7.e eVarB = null;
        o7.a aVar3 = null;
        o7.b bVarG = null;
        o7.b bVarG2 = null;
        o7.a aVarI = null;
        o7.b bVarG3 = null;
        o7.b bVarG4 = null;
        while (bVar.E()) {
            switch (bVar.L(f9050a)) {
                case 0:
                    bVar.j();
                    while (bVar.E()) {
                        if (bVar.L(f9051b) != 0) {
                            bVar.M();
                            bVar.N();
                        } else {
                            cVarA = a.a(bVar, aVar);
                        }
                    }
                    bVar.o();
                    break;
                case 1:
                    eVarB = a.b(bVar, aVar);
                    break;
                case 2:
                    aVar3 = new o7.a(q.a(bVar, aVar, 1.0f, f.f9060g, false), 4);
                    break;
                case 3:
                    aVar.a("EffectiveAnimation doesn't support 3D layers.");
                    break;
                case 4:
                    o7.b bVarG5 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    List list = bVarG5.f6489b;
                    if (list.isEmpty()) {
                        bVar2 = bVarG5;
                        list.add(new v7.a(aVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(aVar.f5141l)));
                    } else {
                        bVar2 = bVarG5;
                        if (((v7.a) list.get(0)).f9858b == null) {
                            list.set(0, new v7.a(aVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(aVar.f5141l)));
                        }
                    }
                    bVar3 = bVar2;
                    break;
                case 5:
                    aVarI = androidx.appcompat.app.b.i(bVar, aVar);
                    break;
                case 6:
                    bVarG3 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    break;
                case 7:
                    bVarG4 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    break;
                case 8:
                    bVarG = androidx.appcompat.app.b.g(bVar, aVar, false);
                    break;
                case 9:
                    bVarG2 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    break;
                default:
                    bVar.M();
                    bVar.N();
                    break;
            }
        }
        if (z10) {
            bVar.o();
        }
        if (cVarA == null || (cVarA.c() && ((PointF) ((v7.a) cVarA.f5873a.get(0)).f9858b).equals(0.0f, 0.0f))) {
            cVarA = null;
        }
        o7.e eVar = (eVarB == null || (!(eVarB instanceof o7.c) && eVarB.c() && ((PointF) ((v7.a) eVarB.b().get(0)).f9858b).equals(0.0f, 0.0f))) ? null : eVarB;
        o7.b bVar4 = (bVar3 == null || (bVar3.c() && ((Float) ((v7.a) bVar3.f6489b.get(0)).f9858b).floatValue() == 0.0f)) ? null : bVar3;
        if (aVar3 == null) {
            aVar2 = null;
        } else {
            if (aVar3.c()) {
                v7.b bVar5 = (v7.b) ((v7.a) aVar3.f6489b.get(0)).f9858b;
                if (bVar5.f9871a == 1.0f && bVar5.f9872b == 1.0f) {
                    aVar2 = null;
                }
            }
            aVar2 = aVar3;
        }
        return new o7.d(cVarA, eVar, aVar2, bVar4, aVarI, bVarG3, bVarG4, (bVarG == null || (bVarG.c() && ((Float) ((v7.a) bVarG.f6489b.get(0)).f9858b).floatValue() == 0.0f)) ? null : bVarG, (bVarG2 == null || (bVarG2.c() && ((Float) ((v7.a) bVarG2.f6489b.get(0)).f9858b).floatValue() == 0.0f)) ? null : bVarG2);
    }
}
