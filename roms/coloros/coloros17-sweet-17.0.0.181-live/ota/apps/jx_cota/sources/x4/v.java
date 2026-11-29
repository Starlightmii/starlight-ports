package x4;

import android.view.View;
import com.coui.appcompat.poplist.RoundFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements y3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f10671b;

    public /* synthetic */ v(w wVar, int i7) {
        this.f10670a = i7;
        this.f10671b = wVar;
    }

    @Override // y3.b
    public final void a(b4.o oVar) {
        RoundFrameLayout roundFrameLayout;
        View childAt;
        switch (this.f10670a) {
            case 0:
                w wVar = this.f10671b;
                RoundFrameLayout roundFrameLayout2 = wVar.f10473p;
                if (roundFrameLayout2 != null) {
                    float f2 = oVar.f2589e;
                    if (!wVar.f10674r) {
                        if (roundFrameLayout2.getVisibility() != 0 && f2 > 0.1f) {
                            wVar.f10473p.setVisibility(0);
                        }
                        RoundFrameLayout roundFrameLayout3 = wVar.f10473p;
                        if (roundFrameLayout3 != null && roundFrameLayout3.getUseBackgroundBlur()) {
                            wVar.f10473p.setVisibility(f2 <= 0.1f ? 8 : 0);
                        }
                        float fA = oVar.a();
                        float fB = oVar.b();
                        float f10 = oVar.f2588c;
                        float f11 = oVar.d;
                        if (wVar.f10675s) {
                            fA = okio.a.c(1.0f, wVar.j, wVar.f10676t, fA);
                            fB = okio.a.c(1.0f, wVar.f10468k, wVar.f10677u, fB);
                        }
                        wVar.f10473p.setTranslationX(fA);
                        wVar.f10473p.setTranslationY(fB);
                        wVar.f10473p.setScaleX(f10);
                        wVar.f10473p.setScaleY(f11);
                        wVar.f10473p.setAlpha(f2);
                        RoundFrameLayout roundFrameLayout4 = wVar.f10473p;
                        if (roundFrameLayout4 != null && roundFrameLayout4.getUseBackgroundBlur()) {
                            wVar.f10473p.setAlpha(f2);
                            break;
                        }
                    }
                }
                break;
            default:
                w wVar2 = this.f10671b;
                if (wVar2.f10472o != null) {
                    float fA2 = oVar.a();
                    float fB2 = oVar.b();
                    float f12 = oVar.f2588c;
                    float f13 = oVar.d;
                    float f14 = oVar.f2589e;
                    wVar2.f10466h = fA2;
                    wVar2.f10467i = fB2;
                    wVar2.j = f12;
                    wVar2.f10468k = f13;
                    wVar2.f10469l = f14;
                    w3.c cVar = wVar2.d;
                    float f15 = cVar != null ? cVar.f10004h : 1.0f;
                    float f16 = cVar != null ? cVar.f10005i : 1.0f;
                    wVar2.f10472o.setScaleX(f15 * f12);
                    wVar2.f10472o.setScaleY(f16 * f13);
                    wVar2.f10472o.setTranslationX(fA2);
                    w3.c cVar2 = wVar2.d;
                    wVar2.f10472o.setTranslationY((cVar2 != null ? cVar2.j : 0.0f) + fB2);
                    RoundFrameLayout roundFrameLayout5 = wVar2.f10472o;
                    if (roundFrameLayout5 != null && (childAt = roundFrameLayout5.getChildAt(0)) != null) {
                        w3.c cVar3 = wVar2.d;
                        childAt.setAlpha(cVar3 != null ? cVar3.f10006k : 1.0f);
                    }
                    if (wVar2.f10464f != null && (roundFrameLayout = wVar2.f10473p) != null && roundFrameLayout.getVisibility() == 0) {
                        wVar2.f10464f.j(fA2, fB2, f12, f13, f14);
                    }
                    wVar2.f10471n.setAlpha(f14);
                    RoundFrameLayout roundFrameLayout6 = wVar2.f10472o;
                    if (roundFrameLayout6 != null && roundFrameLayout6.getUseBackgroundBlur()) {
                        wVar2.f10472o.setAlpha(f14);
                        break;
                    }
                }
                break;
        }
    }
}
