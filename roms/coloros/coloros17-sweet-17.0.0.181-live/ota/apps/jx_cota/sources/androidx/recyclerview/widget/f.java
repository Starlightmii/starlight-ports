package androidx.recyclerview.widget;

import com.coui.appcompat.couiswitch.COUISwitch;

/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.appcompat.app.b {
    public final /* synthetic */ int d;

    public /* synthetic */ f(int i7) {
        this.d = i7;
    }

    @Override // androidx.appcompat.app.b
    public final float d(Object obj) {
        switch (this.d) {
            case 0:
                return ((g) obj).f1927e;
            case 1:
                return ((com.coui.appcompat.progressbar.i) obj).f3660k;
            case 2:
                k5.c cVar = (k5.c) obj;
                ka.i.e(cVar, "object");
                return cVar.f6567i;
            case 3:
                k5.c cVar2 = (k5.c) obj;
                ka.i.e(cVar2, "object");
                return cVar2.j;
            case 4:
                k5.c cVar3 = (k5.c) obj;
                ka.i.e(cVar3, "object");
                return cVar3.f6566h;
            case 5:
                return ((l5.h) obj).f6996e;
            case 6:
                return ((COUISwitch) obj).f3154v0;
            case 7:
                return ((s6.i) obj).f9006o * 10000.0f;
            default:
                return ((y4.a) obj).f10795c;
        }
    }

    @Override // androidx.appcompat.app.b
    public final void n(Object obj, float f2) {
        float f10;
        int i7 = 0;
        switch (this.d) {
            case 0:
                g gVar = (g) obj;
                gVar.f1927e = (int) f2;
                if (gVar.j != null) {
                    while (true) {
                        COUIRecyclerView cOUIRecyclerView = gVar.f1925b;
                        if (i7 < cOUIRecyclerView.getItemDecorationCount()) {
                            cOUIRecyclerView.getItemDecorationAt(i7);
                            i7++;
                        }
                    }
                }
                break;
            case 1:
                com.coui.appcompat.progressbar.i iVar = (com.coui.appcompat.progressbar.i) obj;
                iVar.f3660k = f2;
                iVar.invalidateSelf();
                x3.c cVar = com.coui.appcompat.progressbar.i.V;
                break;
            case 2:
                k5.c cVar2 = (k5.c) obj;
                ka.i.e(cVar2, "object");
                cVar2.f6567i = f2;
                float f11 = cVar2.j;
                k5.f fVar = cVar2.f6561b;
                float[] fArr = fVar.d;
                fArr[0] = f2;
                fArr[1] = f11;
                fVar.f6596t = true;
                break;
            case 3:
                k5.c cVar3 = (k5.c) obj;
                ka.i.e(cVar3, "object");
                cVar3.j = f2;
                float f12 = cVar3.f6567i;
                k5.f fVar2 = cVar3.f6561b;
                float[] fArr2 = fVar2.d;
                fArr2[0] = f12;
                fArr2[1] = f2;
                fVar2.f6596t = true;
                break;
            case 4:
                k5.c cVar4 = (k5.c) obj;
                ka.i.e(cVar4, "object");
                cVar4.f6566h = f2;
                float f13 = f2 / 10000.0f;
                float fC = okio.a.c(cVar4.f6568k, 0.0f, f13, 0.0f);
                k5.f fVar3 = cVar4.f6561b;
                fVar3.f6583f = fC;
                fVar3.f6598v = true;
                float f14 = cVar4.f6569l;
                fVar3.f6587k = okio.a.c(cVar4.f6570m, f14, f13, f14);
                fVar3.C = true;
                if (f2 == 0.0f) {
                    fVar3.f6583f = 0.0f;
                    fVar3.f6598v = true;
                    fVar3.f6587k = 0.0f;
                    fVar3.C = true;
                }
                k5.d dVar = (k5.d) cVar4.f6560a.f186b;
                ka.i.e(dVar, "this$0");
                dVar.invalidateSelf();
                a9.a aVar = cVar4.f6564f;
                if (aVar != null) {
                    float f15 = cVar4.f6568k - 0.0f;
                    if (f15 != 0.0f) {
                        f13 = (((f13 * f15) + 0.0f) - 0.0f) / f15;
                    }
                    ((COUISwitch) aVar.f186b).f3140i1 = f13;
                }
                break;
            case 5:
                ((l5.h) obj).c(f2);
                break;
            case 6:
                COUISwitch cOUISwitch = (COUISwitch) obj;
                cOUISwitch.setCircleTranslation((int) f2);
                int i10 = cOUISwitch.f3155w0;
                if (i10 > 0) {
                    f10 = f2 / i10;
                    if (cOUISwitch.i()) {
                        f10 = 1.0f - f10;
                    }
                } else {
                    f10 = 0.0f;
                }
                cOUISwitch.setCircleScaleX(f10 < 0.34725848f ? ((f10 / 0.34725848f) * 0.29999995f) + 1.0f : 1.3f - (((f10 - 0.34725848f) / 0.65274155f) * 0.29999995f));
                if (i10 > 0) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, f10));
                    cOUISwitch.setInnerCircleAlpha(1.0f - fMax);
                    cOUISwitch.setBarColor(a0.d.b(cOUISwitch.L0, cOUISwitch.K0, fMax));
                }
                break;
            case 7:
                s6.i iVar2 = (s6.i) obj;
                iVar2.f9006o = f2 / 10000.0f;
                iVar2.invalidateSelf();
                break;
            default:
                ((y4.a) obj).b(f2);
                break;
        }
    }
}
