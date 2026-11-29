package o1;

import android.graphics.Color;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f7486b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f7487c = new f(1);
    public static final f d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f7488e = new f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f7489f = new f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f7490g = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7491a;

    public /* synthetic */ f(int i7) {
        this.f7491a = i7;
    }

    @Override // o1.d0
    public final Object b(p1.b bVar, float f2) {
        switch (this.f7491a) {
            case 0:
                boolean z10 = bVar.J() == 1;
                if (z10) {
                    bVar.b();
                }
                double dG = bVar.G();
                double dG2 = bVar.G();
                double dG3 = bVar.G();
                double dG4 = bVar.J() == 7 ? bVar.G() : 1.0d;
                if (z10) {
                    bVar.n();
                }
                if (dG <= 1.0d && dG2 <= 1.0d && dG3 <= 1.0d) {
                    dG *= 255.0d;
                    dG2 *= 255.0d;
                    dG3 *= 255.0d;
                    if (dG4 <= 1.0d) {
                        dG4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dG4, (int) dG, (int) dG2, (int) dG3));
            case 1:
                return Float.valueOf(n.d(bVar) * f2);
            case 2:
                return Integer.valueOf(Math.round(n.d(bVar) * f2));
            case 3:
                return n.b(bVar, f2);
            case 4:
                int iJ = bVar.J();
                if (iJ != 1 && iJ != 3) {
                    if (iJ != 7) {
                        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(okio.a.v(iJ)));
                    }
                    PointF pointF = new PointF(((float) bVar.G()) * f2, ((float) bVar.G()) * f2);
                    while (bVar.E()) {
                        bVar.N();
                    }
                    return pointF;
                }
                return n.b(bVar, f2);
            default:
                boolean z11 = bVar.J() == 1;
                if (z11) {
                    bVar.b();
                }
                float fG = (float) bVar.G();
                float fG2 = (float) bVar.G();
                while (bVar.E()) {
                    bVar.N();
                }
                if (z11) {
                    bVar.n();
                }
                return new r1.c((fG / 100.0f) * f2, (fG2 / 100.0f) * f2);
        }
    }
}
