package w3;

import android.graphics.Rect;
import android.view.View;
import android.widget.ListView;
import b4.o;
import com.coui.appcompat.poplist.RoundFrameLayout;
import x4.x0;
import x4.y0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10020i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10027q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10028r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10029s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public x0 f10030t;

    @Override // b4.f
    public final String b() {
        return "SubMenuTransitionUnit";
    }

    @Override // b4.f
    public final void c(o oVar) {
        oVar.c(this.f10019h, 4);
        oVar.c(this.f10020i, 5);
        oVar.c(this.j, 6);
        oVar.c(this.f10021k, 2);
    }

    @Override // w3.e, z3.b, b4.f
    public final void e(boolean z10) {
        super.e(z10);
        if (z10) {
            return;
        }
        this.f10019h = 1.0f;
        this.f10020i = 1.0f;
        this.j = 1.0f;
        this.f10021k = 0.0f;
        this.f10022l = 1.0f;
        this.f10024n = 1.0f;
        this.f10023m = 1.0f;
        this.f10025o = 1.0f;
        this.f10026p = 1.0f;
        this.f10027q = 1.0f;
        this.f10028r = 0.0f;
        this.f10029s = 0.0f;
    }

    @Override // w3.e
    public final void m(float f2) {
        View view;
        this.f10019h = v5.f.g(this.f10022l, this.f10023m, f2);
        this.f10020i = v5.f.g(this.f10024n, this.f10025o, f2);
        this.j = v5.f.g(this.f10026p, this.f10027q, f2);
        this.f10021k = v5.f.g(this.f10028r, this.f10029s, f2);
        x0 x0Var = this.f10030t;
        if (x0Var != null) {
            y0 y0Var = x0Var.f10684a;
            if (y0Var.f10473p != null) {
                if (f2 < y0Var.C && (view = y0Var.f10470m.f10549k) != null) {
                    int i7 = y0Var.f10690u;
                    Rect rect = y0Var.f10689t;
                    view.getGlobalVisibleRect(rect);
                    RoundFrameLayout roundFrameLayout = y0Var.f10472o;
                    if (roundFrameLayout != null) {
                        rect.offset(-((int) roundFrameLayout.getTranslationX()), -((int) y0Var.f10472o.getTranslationY()));
                    }
                    int i10 = (rect.top - y0Var.f10470m.f10545f.top) - y0Var.f10688s;
                    y0Var.f10690u = i10;
                    if (i7 != i10) {
                        if (y0.D) {
                            StringBuilder sbS = a0.c.s("onSubMenuProgressUpdate: dynamic anchor recalc, old=", i7, ", new=");
                            sbS.append(y0Var.f10690u);
                            sbS.append(", dynamicAnchorTop=");
                            sbS.append(rect.top);
                            sbS.append(", subMenuTop=");
                            a0.c.y(sbS, y0Var.f10470m.f10545f.top, "PopupMenuAnimCtrl-S");
                        }
                        f fVar = y0Var.f10463e;
                        if (fVar != null) {
                            fVar.f10028r = y0Var.f10690u;
                            fVar.f10029s = 0;
                        }
                    }
                }
                y0Var.C = f2;
                if (y0Var.f10473p.getVisibility() != 0) {
                    y0Var.f10473p.setVisibility(0);
                }
                int iG = (int) v5.f.g(y0Var.f10691v, 0, f2);
                int iG2 = (int) v5.f.g(y0Var.f10692w, y0Var.f10693x, f2);
                RoundFrameLayout roundFrameLayout2 = y0Var.f10473p;
                roundFrameLayout2.j = f2;
                Rect rect2 = roundFrameLayout2.f3461b;
                rect2.set(0, iG, y0Var.f10470m.f10545f.width(), iG2 + iG);
                if (roundFrameLayout2.getBackground() != null) {
                    roundFrameLayout2.getBackground().setBounds(rect2);
                }
                roundFrameLayout2.invalidateOutline();
                View childAt = y0Var.f10473p.getChildAt(0);
                if (childAt instanceof ListView) {
                    int i11 = 1;
                    while (true) {
                        ListView listView = (ListView) childAt;
                        if (i11 > listView.getChildCount()) {
                            break;
                        }
                        View childAt2 = listView.getChildAt(i11);
                        if (childAt2 != null) {
                            childAt2.setAlpha(f2);
                        }
                        i11++;
                    }
                }
            }
        }
        h(this.f10018g);
    }
}
