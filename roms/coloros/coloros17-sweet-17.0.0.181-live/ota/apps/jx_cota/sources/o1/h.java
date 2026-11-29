package o1;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class h implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f7493a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q8.b f7494b = q8.b.n("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // o1.d0
    public final Object b(p1.b bVar, float f2) {
        bVar.j();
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
        while (bVar.E()) {
            switch (bVar.L(f7494b)) {
                case 0:
                    strI = bVar.I();
                    break;
                case 1:
                    strI2 = bVar.I();
                    break;
                case 2:
                    fG = (float) bVar.G();
                    break;
                case 3:
                    int iH2 = bVar.H();
                    i7 = (iH2 <= 2 && iH2 >= 0) ? n.f.d(3)[iH2] : 3;
                    break;
                case 4:
                    iH = bVar.H();
                    break;
                case 5:
                    fG2 = (float) bVar.G();
                    break;
                case 6:
                    fG3 = (float) bVar.G();
                    break;
                case 7:
                    iA = n.a(bVar);
                    break;
                case 8:
                    iA2 = n.a(bVar);
                    break;
                case 9:
                    fG4 = (float) bVar.G();
                    break;
                case 10:
                    zF = bVar.F();
                    break;
                case 11:
                    bVar.b();
                    pointF = new PointF(((float) bVar.G()) * f2, ((float) bVar.G()) * f2);
                    bVar.n();
                    break;
                case 12:
                    bVar.b();
                    strI = strI;
                    pointF2 = new PointF(((float) bVar.G()) * f2, ((float) bVar.G()) * f2);
                    bVar.n();
                    break;
                default:
                    bVar.M();
                    bVar.N();
                    break;
            }
        }
        bVar.o();
        j1.b bVar2 = new j1.b();
        bVar2.f6414a = strI;
        bVar2.f6415b = strI2;
        bVar2.f6416c = fG;
        bVar2.d = i7;
        bVar2.f6417e = iH;
        bVar2.f6418f = fG2;
        bVar2.f6419g = fG3;
        bVar2.f6420h = iA;
        bVar2.f6421i = iA2;
        bVar2.j = fG4;
        bVar2.f6422k = zF;
        bVar2.f6423l = pointF;
        bVar2.f6424m = pointF2;
        return bVar2;
    }
}
