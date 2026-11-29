package x4;

import android.view.View;
import com.coui.appcompat.poplist.RoundFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 implements y3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f10681b;

    public /* synthetic */ w0(y0 y0Var, int i7) {
        this.f10680a = i7;
        this.f10681b = y0Var;
    }

    @Override // y3.b
    public final void a(b4.o oVar) {
        RoundFrameLayout roundFrameLayout;
        View childAt;
        switch (this.f10680a) {
            case 0:
                y0 y0Var = this.f10681b;
                if (y0Var.f10472o != null) {
                    float fA = oVar.a();
                    float fB = oVar.b();
                    float f2 = oVar.f2588c;
                    float f10 = oVar.d;
                    float f11 = oVar.f2589e;
                    y0Var.f10466h = fA;
                    y0Var.f10467i = fB;
                    y0Var.j = f2;
                    y0Var.f10468k = f10;
                    y0Var.f10469l = f11;
                    w3.c cVar = y0Var.d;
                    float f12 = cVar != null ? cVar.f10004h : 1.0f;
                    float f13 = cVar != null ? cVar.f10005i : 1.0f;
                    y0Var.f10472o.setScaleX(f12 * f2);
                    y0Var.f10472o.setScaleY(f13 * f10);
                    y0Var.f10472o.setTranslationX(fA);
                    w3.c cVar2 = y0Var.d;
                    y0Var.f10472o.setTranslationY((cVar2 != null ? cVar2.j : 0.0f) + fB);
                    RoundFrameLayout roundFrameLayout2 = y0Var.f10472o;
                    if (roundFrameLayout2 != null && (childAt = roundFrameLayout2.getChildAt(0)) != null) {
                        w3.c cVar3 = y0Var.d;
                        childAt.setAlpha(cVar3 != null ? cVar3.f10006k : 1.0f);
                    }
                    if (y0Var.f10464f != null && (roundFrameLayout = y0Var.f10473p) != null && roundFrameLayout.getVisibility() == 0) {
                        y0Var.f10464f.j(fA, fB, f2, f10, f11);
                    }
                    y0Var.f10471n.setAlpha(f11);
                    RoundFrameLayout roundFrameLayout3 = y0Var.f10472o;
                    if (roundFrameLayout3 != null && roundFrameLayout3.getUseBackgroundBlur()) {
                        y0Var.f10472o.setAlpha(f11);
                        break;
                    }
                }
                break;
            default:
                y0 y0Var2 = this.f10681b;
                RoundFrameLayout roundFrameLayout4 = y0Var2.f10473p;
                if (roundFrameLayout4 != null) {
                    roundFrameLayout4.setTranslationX(oVar.a());
                    y0Var2.f10473p.setTranslationY(oVar.b());
                    y0Var2.f10473p.setScaleX(oVar.f2588c);
                    y0Var2.f10473p.setScaleY(oVar.d);
                    y0Var2.f10473p.setAlpha(oVar.f2589e);
                    RoundFrameLayout roundFrameLayout5 = y0Var2.f10473p;
                    if (roundFrameLayout5 != null && roundFrameLayout5.getUseBackgroundBlur()) {
                        y0Var2.f10473p.setAlpha(oVar.f2589e);
                        break;
                    }
                }
                break;
        }
    }
}
