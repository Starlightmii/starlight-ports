package s7;

import android.graphics.Color;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f9056b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f9057c = new f(1);
    public static final f d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f9058e = new f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f9059f = new f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f9060g = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9061a;

    public /* synthetic */ f(int i7) {
        this.f9061a = i7;
    }

    @Override // s7.d0
    public final Object a(t7.a aVar, float f2) {
        switch (this.f9061a) {
            case 0:
                boolean z10 = aVar.J() == 1;
                if (z10) {
                    aVar.b();
                }
                double dG = aVar.G();
                double dG2 = aVar.G();
                double dG3 = aVar.G();
                double dG4 = aVar.J() == 7 ? aVar.G() : 1.0d;
                if (z10) {
                    aVar.n();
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
                return Float.valueOf(o.d(aVar) * f2);
            case 2:
                return Integer.valueOf(Math.round(o.d(aVar) * f2));
            case 3:
                return o.b(aVar, f2);
            case 4:
                int iJ = aVar.J();
                if (iJ != 1 && iJ != 3) {
                    if (iJ != 7) {
                        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(okio.a.x(iJ)));
                    }
                    PointF pointF = new PointF(((float) aVar.G()) * f2, ((float) aVar.G()) * f2);
                    while (aVar.E()) {
                        aVar.N();
                    }
                    return pointF;
                }
                return o.b(aVar, f2);
            default:
                boolean z11 = aVar.J() == 1;
                if (z11) {
                    aVar.b();
                }
                float fG = (float) aVar.G();
                float fG2 = (float) aVar.G();
                while (aVar.E()) {
                    aVar.N();
                }
                if (z11) {
                    aVar.n();
                }
                return new v7.b((fG / 100.0f) * f2, (fG2 / 100.0f) * f2);
        }
    }
}
