package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;

/* JADX INFO: loaded from: classes2.dex */
public final class Z8 implements InterfaceC0747zp {
    public static final Z8 b = new Z8();
    public static final C0667x1 c = C0667x1.s("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0747zp
    public final Object b(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        boolean z;
        int i;
        DocumentData$Justification documentData$Justification = DocumentData$Justification.b;
        aVar.b();
        String strF = null;
        DocumentData$Justification documentData$Justification2 = documentData$Justification;
        float fD = 0.0f;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        float fD4 = 0.0f;
        int iE = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zC = true;
        String strF2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (aVar.B()) {
            switch (aVar.I(c)) {
                case 0:
                    z = zC;
                    strF = aVar.F();
                    zC = z;
                    break;
                case 1:
                    z = zC;
                    strF2 = aVar.F();
                    zC = z;
                    break;
                case 2:
                    z = zC;
                    fD = (float) aVar.D();
                    zC = z;
                    break;
                case 3:
                    z = zC;
                    i = iA2;
                    int iE2 = aVar.E();
                    documentData$Justification2 = (iE2 > 2 || iE2 < 0) ? documentData$Justification : DocumentData$Justification.values()[iE2];
                    iA2 = i;
                    zC = z;
                    break;
                case 4:
                    z = zC;
                    iE = aVar.E();
                    zC = z;
                    break;
                case 5:
                    z = zC;
                    fD2 = (float) aVar.D();
                    zC = z;
                    break;
                case 6:
                    z = zC;
                    fD3 = (float) aVar.D();
                    zC = z;
                    break;
                case 7:
                    z = zC;
                    iA = AbstractC0539sd.a(aVar);
                    zC = z;
                    break;
                case 8:
                    iA2 = AbstractC0539sd.a(aVar);
                    break;
                case 9:
                    z = zC;
                    fD4 = (float) aVar.D();
                    zC = z;
                    break;
                case 10:
                    zC = aVar.C();
                    iA2 = iA2;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                    z = zC;
                    aVar.a();
                    i = iA2;
                    pointF = new PointF(((float) aVar.D()) * f, ((float) aVar.D()) * f);
                    aVar.m();
                    iA2 = i;
                    zC = z;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                    aVar.a();
                    pointF2 = new PointF(((float) aVar.D()) * f, ((float) aVar.D()) * f);
                    aVar.m();
                    zC = zC;
                    iA2 = iA2;
                    break;
                default:
                    aVar.J();
                    aVar.K();
                    break;
            }
        }
        aVar.p();
        Y8 y8 = new Y8();
        y8.a = strF;
        y8.b = strF2;
        y8.c = fD;
        y8.d = documentData$Justification2;
        y8.e = iE;
        y8.f = fD2;
        y8.g = fD3;
        y8.h = iA;
        y8.i = iA2;
        y8.j = fD4;
        y8.k = zC;
        y8.l = pointF;
        y8.m = pointF2;
        return y8;
    }
}
