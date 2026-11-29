package k8;

import android.graphics.PointF;
import com.oplus.anim.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f10718a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a8.d f10719b = a8.d.v("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // k8.f0
    public final Object a(com.oplus.anim.parser.moshi.a aVar, float f3) {
        DocumentData$Justification documentData$Justification = DocumentData$Justification.CENTER;
        aVar.b();
        String strJ = null;
        float fH = 0.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        float fH4 = 0.0f;
        int i9 = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zG = true;
        String strJ2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (aVar.f()) {
            switch (aVar.m(f10719b)) {
                case 0:
                    strJ = aVar.j();
                    break;
                case 1:
                    strJ2 = aVar.j();
                    break;
                case 2:
                    fH = (float) aVar.h();
                    break;
                case 3:
                    int i10 = aVar.i();
                    DocumentData$Justification documentData$Justification2 = DocumentData$Justification.CENTER;
                    documentData$Justification = (i10 <= documentData$Justification2.ordinal() && i10 >= 0) ? DocumentData$Justification.values()[i10] : documentData$Justification2;
                    break;
                case 4:
                    i9 = aVar.i();
                    break;
                case 5:
                    fH2 = (float) aVar.h();
                    break;
                case 6:
                    fH3 = (float) aVar.h();
                    break;
                case 7:
                    iA = p.a(aVar);
                    break;
                case 8:
                    iA2 = p.a(aVar);
                    break;
                case 9:
                    fH4 = (float) aVar.h();
                    break;
                case 10:
                    zG = aVar.g();
                    break;
                case 11:
                    aVar.a();
                    pointF = new PointF(((float) aVar.h()) * f3, ((float) aVar.h()) * f3);
                    aVar.c();
                    break;
                case 12:
                    aVar.a();
                    pointF2 = new PointF(((float) aVar.h()) * f3, ((float) aVar.h()) * f3);
                    aVar.c();
                    break;
                default:
                    aVar.n();
                    aVar.o();
                    break;
            }
        }
        aVar.d();
        f8.b bVar = new f8.b();
        bVar.f8864a = strJ;
        bVar.f8865b = strJ2;
        bVar.c = fH;
        bVar.d = documentData$Justification;
        bVar.f8866e = i9;
        bVar.f8867f = fH2;
        bVar.f8868g = fH3;
        bVar.f8869h = iA;
        bVar.f8870i = iA2;
        bVar.f8871j = fH4;
        bVar.f8872k = zG;
        bVar.f8873l = pointF;
        bVar.f8874m = pointF2;
        return bVar;
    }
}
