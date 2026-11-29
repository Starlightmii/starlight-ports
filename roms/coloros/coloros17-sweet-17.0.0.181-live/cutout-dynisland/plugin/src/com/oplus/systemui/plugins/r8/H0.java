package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class H0 {
    public static final C0667x1 a = C0667x1.s("k", "x", "y");

    public static G0 a(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) throws JsonEncodingException, EOFException {
        ArrayList arrayList = new ArrayList();
        if (bVar.G() == JsonReader$Token.b) {
            bVar.a();
            while (bVar.B()) {
                com.airbnb.lottie.parser.moshi.b bVar2 = bVar;
                C0346lf c0346lf2 = c0346lf;
                arrayList.add(new C0154ei(c0346lf2, Zd.b(bVar2, c0346lf2, AbstractC0579tp.c(), P3.n, bVar.G() == JsonReader$Token.d, false)));
                bVar = bVar2;
                c0346lf = c0346lf2;
            }
            bVar.m();
            AbstractC0039ae.b(arrayList);
        } else {
            arrayList.add(new Xd(AbstractC0539sd.b(bVar, AbstractC0579tp.c())));
        }
        return new G0(arrayList);
    }

    public static M0 b(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) throws JsonEncodingException, EOFException {
        bVar.b();
        G0 g0A = null;
        F0 f0E = null;
        boolean z = false;
        F0 f0E2 = null;
        while (bVar.G() != JsonReader$Token.e) {
            int I = bVar.I(a);
            if (I != 0) {
                JsonReader$Token jsonReader$Token = JsonReader$Token.g;
                if (I != 1) {
                    if (I != 2) {
                        bVar.J();
                        bVar.K();
                    } else if (bVar.G() == jsonReader$Token) {
                        bVar.K();
                        z = true;
                    } else {
                        f0E = fr.E(bVar, c0346lf, true);
                    }
                } else if (bVar.G() == jsonReader$Token) {
                    bVar.K();
                    z = true;
                } else {
                    f0E2 = fr.E(bVar, c0346lf, true);
                }
            } else {
                g0A = a(bVar, c0346lf);
            }
        }
        bVar.p();
        if (z) {
            c0346lf.a("Lottie doesn't support expressions.");
        }
        return g0A != null ? g0A : new I0(f0E2, f0E);
    }
}
