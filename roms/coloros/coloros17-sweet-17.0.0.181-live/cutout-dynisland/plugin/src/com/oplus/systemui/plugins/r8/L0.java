package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.io.EOFException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class L0 {
    public static final C0667x1 a = C0667x1.s("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final C0667x1 b = C0667x1.s("k");

    /* JADX WARN: Code duplicated, block: B:72:0x0179  */
    public static K0 a(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) throws JsonEncodingException, EOFException {
        E0 e0;
        F0 f0;
        boolean z = bVar.G() == JsonReader$Token.d;
        if (z) {
            bVar.b();
        }
        F0 f1 = null;
        G0 g0A = null;
        M0 m0B = null;
        E0 e1 = null;
        F0 f0E = null;
        F0 f0E2 = null;
        E0 e0G = null;
        F0 f0E3 = null;
        F0 f0E4 = null;
        while (bVar.B()) {
            switch (bVar.I(a)) {
                case 0:
                    bVar.b();
                    while (bVar.B()) {
                        if (bVar.I(b) != 0) {
                            bVar.J();
                            bVar.K();
                        } else {
                            g0A = H0.a(bVar, c0346lf);
                        }
                    }
                    bVar.p();
                    continue;
                case 1:
                    m0B = H0.b(bVar, c0346lf);
                    continue;
                case 2:
                    e1 = new E0(AbstractC0039ae.a(bVar, c0346lf, 1.0f, P3.p, false), 4);
                    continue;
                case 3:
                    c0346lf.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    e0G = fr.G(bVar, c0346lf);
                    continue;
                case 6:
                    f0E3 = fr.E(bVar, c0346lf, false);
                    continue;
                case 7:
                    f0E4 = fr.E(bVar, c0346lf, false);
                    continue;
                case 8:
                    f0E = fr.E(bVar, c0346lf, false);
                    continue;
                case 9:
                    f0E2 = fr.E(bVar, c0346lf, false);
                    continue;
                default:
                    bVar.J();
                    bVar.K();
                    continue;
            }
            F0 f0E5 = fr.E(bVar, c0346lf, false);
            List list = (List) f0E5.b;
            if (list.isEmpty()) {
                f0 = f0E5;
                list.add(new Xd(c0346lf, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(c0346lf.m)));
            } else {
                f0 = f0E5;
                if (((Xd) list.get(0)).b == null) {
                    list.set(0, new Xd(c0346lf, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(c0346lf.m)));
                }
            }
            f1 = f0;
        }
        if (z) {
            bVar.p();
        }
        if (g0A == null || (g0A.c() && ((PointF) ((Xd) g0A.a.get(0)).b).equals(0.0f, 0.0f))) {
            g0A = null;
        }
        M0 m0 = (m0B == null || (!(m0B instanceof I0) && m0B.c() && ((PointF) ((Xd) m0B.b().get(0)).b).equals(0.0f, 0.0f))) ? null : m0B;
        F0 f2 = (f1 == null || (f1.c() && ((Float) ((Xd) ((List) f1.b).get(0)).b).floatValue() == 0.0f)) ? null : f1;
        if (e1 == null) {
            e0 = null;
        } else {
            if (e1.c()) {
                C0407nk c0407nk = (C0407nk) ((Xd) ((List) e1.b).get(0)).b;
                if (c0407nk.a == 1.0f && c0407nk.b == 1.0f) {
                    e0 = null;
                }
            }
            e0 = e1;
        }
        return new K0(g0A, m0, e0, f2, e0G, f0E3, f0E4, (f0E == null || (f0E.c() && ((Float) ((Xd) ((List) f0E.b).get(0)).b).floatValue() == 0.0f)) ? null : f0E, (f0E2 == null || (f0E2.c() && ((Float) ((Xd) ((List) f0E2.b).get(0)).b).floatValue() == 0.0f)) ? null : f0E2);
    }
}
