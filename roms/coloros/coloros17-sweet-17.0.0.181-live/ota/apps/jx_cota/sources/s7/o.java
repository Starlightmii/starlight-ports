package s7;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.i f9082a = x1.i.h("x", "y");

    public static int a(t7.a aVar) {
        aVar.b();
        int iG = (int) (aVar.G() * 255.0d);
        int iG2 = (int) (aVar.G() * 255.0d);
        int iG3 = (int) (aVar.G() * 255.0d);
        while (aVar.E()) {
            aVar.N();
        }
        aVar.n();
        return Color.argb(255, iG, iG2, iG3);
    }

    public static PointF b(t7.a aVar, float f2) {
        int iC = n.f.c(aVar.J());
        if (iC == 0) {
            aVar.b();
            float fG = (float) aVar.G();
            float fG2 = (float) aVar.G();
            while (aVar.J() != 2) {
                aVar.N();
            }
            aVar.n();
            return new PointF(fG * f2, fG2 * f2);
        }
        if (iC != 2) {
            if (iC != 6) {
                throw new IllegalArgumentException("Unknown point starts with ".concat(okio.a.x(aVar.J())));
            }
            float fG3 = (float) aVar.G();
            float fG4 = (float) aVar.G();
            while (aVar.E()) {
                aVar.N();
            }
            return new PointF(fG3 * f2, fG4 * f2);
        }
        aVar.j();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (aVar.E()) {
            int iL = aVar.L(f9082a);
            if (iL == 0) {
                fD = d(aVar);
            } else if (iL != 1) {
                aVar.M();
                aVar.N();
            } else {
                fD2 = d(aVar);
            }
        }
        aVar.o();
        return new PointF(fD * f2, fD2 * f2);
    }

    public static ArrayList c(t7.a aVar, float f2) {
        ArrayList arrayList = new ArrayList();
        aVar.b();
        while (aVar.J() == 1) {
            aVar.b();
            arrayList.add(b(aVar, f2));
            aVar.n();
        }
        aVar.n();
        return arrayList;
    }

    public static float d(t7.a aVar) {
        int iJ = aVar.J();
        int iC = n.f.c(iJ);
        if (iC != 0) {
            if (iC == 6) {
                return (float) aVar.G();
            }
            throw new IllegalArgumentException("Unknown value for token of type ".concat(okio.a.x(iJ)));
        }
        aVar.b();
        float fG = (float) aVar.G();
        while (aVar.E()) {
            aVar.N();
        }
        aVar.n();
        return fG;
    }
}
