package s7;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class h implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f9063a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x1.i f9064b = x1.i.h("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // s7.d0
    public final Object a(t7.a aVar, float f2) {
        aVar.j();
        String strI = null;
        float fG = 0.0f;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        float fG4 = 0.0f;
        int iH = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zF = true;
        int i7 = 3;
        String strI2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (aVar.E()) {
            switch (aVar.L(f9064b)) {
                case 0:
                    strI = aVar.I();
                    break;
                case 1:
                    strI2 = aVar.I();
                    break;
                case 2:
                    fG = (float) aVar.G();
                    break;
                case 3:
                    int iH2 = aVar.H();
                    i7 = (iH2 <= 2 && iH2 >= 0) ? n.f.d(3)[iH2] : 3;
                    break;
                case 4:
                    iH = aVar.H();
                    break;
                case 5:
                    fG2 = (float) aVar.G();
                    break;
                case 6:
                    fG3 = (float) aVar.G();
                    break;
                case 7:
                    iA = o.a(aVar);
                    break;
                case 8:
                    iA2 = o.a(aVar);
                    break;
                case 9:
                    fG4 = (float) aVar.G();
                    break;
                case 10:
                    zF = aVar.F();
                    break;
                case 11:
                    aVar.b();
                    pointF = new PointF(((float) aVar.G()) * f2, ((float) aVar.G()) * f2);
                    aVar.n();
                    break;
                case 12:
                    aVar.b();
                    strI = strI;
                    pointF2 = new PointF(((float) aVar.G()) * f2, ((float) aVar.G()) * f2);
                    aVar.n();
                    break;
                default:
                    aVar.M();
                    aVar.N();
                    break;
            }
        }
        aVar.o();
        n7.b bVar = new n7.b();
        bVar.f7316a = strI;
        bVar.f7317b = strI2;
        bVar.f7318c = fG;
        bVar.d = i7;
        bVar.f7319e = iH;
        bVar.f7320f = fG2;
        bVar.f7321g = fG3;
        bVar.f7322h = iA;
        bVar.f7323i = iA2;
        bVar.j = fG4;
        bVar.f7324k = zF;
        bVar.f7325l = pointF;
        bVar.f7326m = pointF2;
        return bVar;
    }
}
