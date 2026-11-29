package o1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q8.b f7480a = q8.b.n("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q8.b f7481b = q8.b.n("k");

    /* JADX WARN: Code duplicated, block: B:72:0x0174  */
    public static k1.d a(p1.c cVar, com.airbnb.lottie.j jVar) throws p1.a, EOFException {
        k1.a aVar;
        k1.b bVar;
        boolean z10 = cVar.J() == 3;
        if (z10) {
            cVar.j();
        }
        k1.b bVar2 = null;
        n0 n0VarA = null;
        k1.e eVarB = null;
        k1.a aVar2 = null;
        k1.b bVarJ = null;
        k1.b bVarJ2 = null;
        k1.a aVarL = null;
        k1.b bVarJ3 = null;
        k1.b bVarJ4 = null;
        while (cVar.E()) {
            switch (cVar.L(f7480a)) {
                case 0:
                    cVar.j();
                    while (cVar.E()) {
                        if (cVar.L(f7481b) != 0) {
                            cVar.M();
                            cVar.N();
                        } else {
                            n0VarA = a.a(cVar, jVar);
                        }
                    }
                    cVar.o();
                    continue;
                case 1:
                    eVarB = a.b(cVar, jVar);
                    continue;
                case 2:
                    aVar2 = new k1.a(p.a(cVar, jVar, 1.0f, f.f7490g, false), 4);
                    continue;
                case 3:
                    jVar.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    aVarL = v1.h.l(cVar, jVar);
                    continue;
                case 6:
                    bVarJ3 = v1.h.j(cVar, jVar, false);
                    continue;
                case 7:
                    bVarJ4 = v1.h.j(cVar, jVar, false);
                    continue;
                case 8:
                    bVarJ = v1.h.j(cVar, jVar, false);
                    continue;
                case 9:
                    bVarJ2 = v1.h.j(cVar, jVar, false);
                    continue;
                default:
                    cVar.M();
                    cVar.N();
                    continue;
            }
            k1.b bVarJ5 = v1.h.j(cVar, jVar, false);
            List list = bVarJ5.f6489b;
            if (list.isEmpty()) {
                bVar = bVarJ5;
                list.add(new r1.a(jVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(jVar.f2824m)));
            } else {
                bVar = bVarJ5;
                if (((r1.a) list.get(0)).f8478b == null) {
                    list.set(0, new r1.a(jVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(jVar.f2824m)));
                }
            }
            bVar2 = bVar;
        }
        if (z10) {
            cVar.o();
        }
        if (n0VarA == null || (n0VarA.c() && ((PointF) ((r1.a) ((ArrayList) n0VarA.f8585a).get(0)).f8478b).equals(0.0f, 0.0f))) {
            n0VarA = null;
        }
        k1.e eVar = (eVarB == null || (!(eVarB instanceof k1.c) && eVarB.c() && ((PointF) ((r1.a) eVarB.b().get(0)).f8478b).equals(0.0f, 0.0f))) ? null : eVarB;
        k1.b bVar3 = (bVar2 == null || (bVar2.c() && ((Float) ((r1.a) bVar2.f6489b.get(0)).f8478b).floatValue() == 0.0f)) ? null : bVar2;
        if (aVar2 == null) {
            aVar = null;
        } else {
            if (aVar2.c()) {
                r1.c cVar2 = (r1.c) ((r1.a) aVar2.f6489b.get(0)).f8478b;
                if (cVar2.f8497a == 1.0f && cVar2.f8498b == 1.0f) {
                    aVar = null;
                }
            }
            aVar = aVar2;
        }
        return new k1.d(n0VarA, eVar, aVar, bVar3, aVarL, bVarJ3, bVarJ4, (bVarJ == null || (bVarJ.c() && ((Float) ((r1.a) bVarJ.f6489b.get(0)).f8478b).floatValue() == 0.0f)) ? null : bVarJ, (bVarJ2 == null || (bVarJ2.c() && ((Float) ((r1.a) bVarJ2.f6489b.get(0)).f8478b).floatValue() == 0.0f)) ? null : bVarJ2);
    }
}
