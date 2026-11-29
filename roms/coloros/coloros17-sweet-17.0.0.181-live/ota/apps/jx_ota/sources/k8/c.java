package k8;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.oplus.anim.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.d f10703a = a8.d.v("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a8.d f10704b = a8.d.v("k");

    /* JADX WARN: Code duplicated, block: B:78:0x01a7  */
    /* JADX WARN: Multi-variable type inference failed */
    public static g8.d a(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) {
        g8.a aVar2;
        g8.b bVar2;
        boolean z10;
        boolean z11 = false;
        Object[] objArr = bVar.k() == JsonReader$Token.BEGIN_OBJECT;
        if (objArr != false) {
            bVar.b();
        }
        g8.b bVar3 = null;
        g8.b bVarQ = null;
        j8.b bVarA = null;
        g8.e eVarB = null;
        g8.a aVar3 = null;
        g8.b bVarQ2 = null;
        g8.a aVarS = null;
        g8.b bVarQ3 = null;
        g8.b bVarQ4 = null;
        while (bVar.f()) {
            switch (bVar.m(f10703a)) {
                case 0:
                    bVar.b();
                    while (bVar.f()) {
                        if (bVar.m(f10704b) != 0) {
                            bVar.n();
                            bVar.o();
                        } else {
                            bVarA = a.a(bVar, aVar);
                        }
                    }
                    bVar.d();
                    bVarQ = bVarQ;
                    z11 = false;
                    break;
                case 1:
                    eVarB = a.b(bVar, aVar);
                    z11 = false;
                    break;
                case 2:
                    aVar3 = new g8.a(r.a(bVar, aVar, 1.0f, f.f10715g, z11), 4);
                    bVarQ = bVarQ;
                    z11 = false;
                    break;
                case 3:
                    aVar.a("EffectiveAnimation doesn't support 3D layers.");
                    z11 = z11;
                    bVarQ = bVarQ;
                    break;
                case 4:
                    g8.b bVarQ5 = e9.a.Q(bVar, aVar, z11);
                    List list = (List) bVarQ5.f2749b;
                    if (!list.isEmpty()) {
                        bVar2 = bVarQ5;
                        bVarQ = bVarQ;
                        if (((m8.b) list.get(z11 ? 1 : 0)).f11545b == null) {
                            z10 = false;
                            list.set(0, new m8.b(aVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(aVar.f7246l)));
                        }
                        z11 = z10;
                        bVar3 = bVar2;
                        bVarQ = bVarQ;
                    } else {
                        bVar2 = bVarQ5;
                        bVarQ = bVarQ;
                        list.add(new m8.b(aVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(aVar.f7246l)));
                    }
                    z10 = false;
                    z11 = z10;
                    bVar3 = bVar2;
                    bVarQ = bVarQ;
                    break;
                case 5:
                    aVarS = e9.a.S(bVar, aVar);
                    break;
                case 6:
                    bVarQ3 = e9.a.Q(bVar, aVar, z11);
                    break;
                case 7:
                    bVarQ4 = e9.a.Q(bVar, aVar, z11);
                    break;
                case 8:
                    bVarQ2 = e9.a.Q(bVar, aVar, z11);
                    break;
                case 9:
                    bVarQ = e9.a.Q(bVar, aVar, z11);
                    break;
                default:
                    bVar.n();
                    bVar.o();
                    z11 = z11;
                    bVarQ = bVarQ;
                    break;
            }
        }
        g8.b bVar4 = bVarQ;
        if (objArr != false) {
            bVar.d();
        }
        j8.b bVar5 = (bVarA == null || (bVarA.g() && ((PointF) ((m8.b) ((ArrayList) bVarA.f10401b).get(0)).f11545b).equals(0.0f, 0.0f))) ? null : bVarA;
        g8.e eVar = (eVarB == null || (!(eVarB instanceof g8.c) && eVarB.g() && ((PointF) ((m8.b) eVarB.e().get(0)).f11545b).equals(0.0f, 0.0f))) ? null : eVarB;
        if (bVar3 == null || (bVar3.g() && ((Float) ((m8.b) ((List) bVar3.f2749b).get(0)).f11545b).floatValue() == 0.0f)) {
            bVar3 = null;
        }
        if (aVar3 == null) {
            aVar2 = null;
        } else {
            if (aVar3.g()) {
                m8.c cVar = (m8.c) ((m8.b) ((List) aVar3.f2749b).get(0)).f11545b;
                if (cVar.f11558a == 1.0f && cVar.f11559b == 1.0f) {
                    aVar2 = null;
                }
            }
            aVar2 = aVar3;
        }
        return new g8.d(bVar5, eVar, aVar2, bVar3, aVarS, bVarQ3, bVarQ4, (bVarQ2 == null || (bVarQ2.g() && ((Float) ((m8.b) ((List) bVarQ2.f2749b).get(0)).f11545b).floatValue() == 0.0f)) ? null : bVarQ2, (bVar4 == 0 || (bVar4.g() && ((Float) ((m8.b) ((List) bVar4.f2749b).get(0)).f11545b).floatValue() == 0.0f)) ? null : bVar4);
    }
}
