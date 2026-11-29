package o1;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q8.b f7509a = q8.b.n("x", "y");

    public static int a(p1.b bVar) {
        bVar.b();
        int iG = (int) (bVar.G() * 255.0d);
        int iG2 = (int) (bVar.G() * 255.0d);
        int iG3 = (int) (bVar.G() * 255.0d);
        while (bVar.E()) {
            bVar.N();
        }
        bVar.n();
        return Color.argb(255, iG, iG2, iG3);
    }

    public static PointF b(p1.b bVar, float f2) {
        int iC = n.f.c(bVar.J());
        if (iC == 0) {
            bVar.b();
            float fG = (float) bVar.G();
            float fG2 = (float) bVar.G();
            while (bVar.J() != 2) {
                bVar.N();
            }
            bVar.n();
            return new PointF(fG * f2, fG2 * f2);
        }
        if (iC != 2) {
            if (iC != 6) {
                throw new IllegalArgumentException("Unknown point starts with ".concat(okio.a.v(bVar.J())));
            }
            float fG3 = (float) bVar.G();
            float fG4 = (float) bVar.G();
            while (bVar.E()) {
                bVar.N();
            }
            return new PointF(fG3 * f2, fG4 * f2);
        }
        bVar.j();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (bVar.E()) {
            int iL = bVar.L(f7509a);
            if (iL == 0) {
                fD = d(bVar);
            } else if (iL != 1) {
                bVar.M();
                bVar.N();
            } else {
                fD2 = d(bVar);
            }
        }
        bVar.o();
        return new PointF(fD * f2, fD2 * f2);
    }

    public static ArrayList c(p1.b bVar, float f2) {
        ArrayList arrayList = new ArrayList();
        bVar.b();
        while (bVar.J() == 1) {
            bVar.b();
            arrayList.add(b(bVar, f2));
            bVar.n();
        }
        bVar.n();
        return arrayList;
    }

    public static float d(p1.b bVar) {
        int iJ = bVar.J();
        int iC = n.f.c(iJ);
        if (iC != 0) {
            if (iC == 6) {
                return (float) bVar.G();
            }
            throw new IllegalArgumentException("Unknown value for token of type ".concat(okio.a.v(iJ)));
        }
        bVar.b();
        float fG = (float) bVar.G();
        while (bVar.E()) {
            bVar.N();
        }
        bVar.n();
        return fG;
    }
}
