package x4;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.RoundFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class w extends b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f10673x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10674r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10675s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10676t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f10677u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10678v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f10679w;

    static {
        f10673x = w4.a.f10032b || Log.isLoggable("PopupMenuAnimCtrl-D", 3);
    }

    @Override // x4.b
    public final void a() {
        View childAt;
        RoundFrameLayout roundFrameLayout = this.f10473p;
        if (roundFrameLayout != null) {
            roundFrameLayout.setAlpha(1.0f);
            this.f10473p.setScaleX(1.0f);
            this.f10473p.setScaleY(1.0f);
        }
        w3.b bVar = this.f10460a;
        if (bVar == null || !bVar.v()) {
            RoundFrameLayout roundFrameLayout2 = this.f10472o;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setScaleX(1.0f);
                this.f10472o.setScaleY(1.0f);
                this.f10472o.setTranslationX(0.0f);
                this.f10472o.setTranslationY(0.0f);
                RoundFrameLayout roundFrameLayout3 = this.f10472o;
                if (roundFrameLayout3 != null && (childAt = roundFrameLayout3.getChildAt(0)) != null) {
                    childAt.setAlpha(1.0f);
                }
            }
            View view = this.f10471n;
            if (view != null) {
                view.setScaleX(1.0f);
                this.f10471n.setScaleY(1.0f);
                this.f10471n.setAlpha(1.0f);
            }
        }
    }

    @Override // x4.b
    public final void b() {
        w3.b bVar;
        if (this.f10465g != null || (bVar = this.f10461b) == null) {
            return;
        }
        v vVar = new v(this, 0);
        this.f10465g = vVar;
        bVar.a(vVar);
    }

    @Override // x4.b
    public final boolean c() {
        RoundFrameLayout roundFrameLayout = this.f10473p;
        return roundFrameLayout != null && roundFrameLayout.getVisibility() == 0;
    }

    @Override // x4.b
    public final void d(RoundFrameLayout roundFrameLayout) {
        w3.b bVar = this.f10460a;
        if (bVar != null && this.f10472o != roundFrameLayout) {
            bVar.s();
            this.f10460a = null;
        }
        super.d(roundFrameLayout);
    }

    @Override // x4.b
    public final void e(RoundFrameLayout roundFrameLayout) {
        this.f10674r = false;
        this.f10675s = false;
        super.e(roundFrameLayout);
    }

    @Override // x4.b
    public final void f() {
        View childAt;
        i0 i0Var;
        if (this.f10472o == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        this.f10471n.setTranslationY(0.0f);
        this.f10471n.setScaleX(1.0f);
        this.f10471n.setScaleY(1.0f);
        t8.a aVar = this.f10474q;
        if (aVar != null) {
            aVar.u();
        }
        if (this.f10472o.getVisibility() == 8) {
            this.f10472o.setVisibility(0);
        }
        this.f10472o.setAlpha(1.0f);
        this.f10472o.setPivotX(this.f10470m.r());
        this.f10472o.setPivotY(this.f10470m.s());
        if (c()) {
            this.f10674r = true;
            w4.a.a("PopupMenuAnimCtrl-D", "startMainMenuEnter: sub menu is visible, force hide!");
            w3.f fVar = this.f10463e;
            if (fVar != null) {
                fVar.cancel();
                this.f10463e.e(false);
            }
            w3.d dVar = this.f10464f;
            if (dVar != null) {
                dVar.e(false);
            }
            RoundFrameLayout roundFrameLayout = this.f10473p;
            if (roundFrameLayout != null) {
                roundFrameLayout.setVisibility(8);
                this.f10473p.setAlpha(1.0f);
                this.f10473p.setScaleX(1.0f);
                this.f10473p.setScaleY(1.0f);
                this.f10473p.setTranslationX(0.0f);
                this.f10473p.setTranslationY(0.0f);
            }
            this.f10675s = false;
        }
        k();
        if (this.f10460a == null || this.f10472o == null || (i0Var = this.f10470m) == null || i0Var.d.isEmpty()) {
            l();
        } else {
            int iR = this.f10470m.r();
            int iS = this.f10470m.s();
            int width = this.f10472o.getWidth();
            int height = this.f10472o.getHeight();
            if (width <= 0 || height <= 0) {
                width = this.f10470m.d.width();
                height = this.f10470m.d.height();
            }
            if (width > 0 && height > 0) {
                this.f10460a.x(iR, iS, width, height);
            }
        }
        w3.c cVar = this.d;
        if (cVar != null) {
            cVar.cancel();
            this.d.e(false);
        }
        RoundFrameLayout roundFrameLayout2 = this.f10472o;
        if (roundFrameLayout2 != null && (childAt = roundFrameLayout2.getChildAt(0)) != null) {
            childAt.setAlpha(1.0f);
        }
        w3.b bVar = this.f10460a;
        if (bVar != null) {
            bVar.d = new r8.n0(this);
            bVar.z();
        }
    }

    @Override // x4.b
    public final void g() {
        y3.h hVar;
        if (this.f10472o == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        if (c()) {
            w3.f fVar = this.f10463e;
            boolean z10 = (fVar == null || (hVar = fVar.f10018g) == null || !hVar.f10770h) ? false : true;
            if (fVar != null) {
                fVar.cancel();
            }
            w3.c cVar = this.d;
            if (cVar != null) {
                cVar.cancel();
            }
            if (this.f10473p != null) {
                float pivotX = this.f10472o.getPivotX() + this.f10472o.getTranslationX() + this.f10472o.getLeft();
                float pivotY = this.f10472o.getPivotY() + this.f10472o.getTranslationY() + this.f10472o.getTop();
                float left = (pivotX - this.f10473p.getLeft()) - this.f10473p.getTranslationX();
                float top = (pivotY - this.f10473p.getTop()) - this.f10473p.getTranslationY();
                if (z10) {
                    this.f10676t = left - this.f10473p.getPivotX();
                    this.f10677u = top - this.f10473p.getPivotY();
                    this.f10675s = true;
                    if (f10673x) {
                        Log.d("PopupMenuAnimCtrl-D", "startMainMenuExit: pivot compensation enabled, pivotDelta=(" + this.f10676t + "," + this.f10677u + "), subPivot=(" + this.f10473p.getPivotX() + "," + this.f10473p.getPivotY() + "), idealPivot=(" + left + "," + top + ")");
                    }
                } else {
                    this.f10473p.setPivotX(left);
                    this.f10473p.setPivotY(top);
                    this.f10675s = false;
                }
                if (this.f10473p.getVisibility() != 0) {
                    this.f10473p.setVisibility(0);
                }
            }
        }
        t8.a aVar = this.f10474q;
        if (aVar != null) {
            COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) aVar.d;
            l lVar = cOUIPopupMenuRootView.f3415s;
            if (lVar != null) {
                ((j) ((r7.b) lVar).f8510a).M = true;
            }
            RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.j;
            if (roundFrameLayout != null) {
                roundFrameLayout.setSpotLightTouchEnabled(true);
            }
        }
        k();
        l();
        w3.b bVar = this.f10460a;
        bVar.d = new y8.c(15, this);
        bVar.y();
    }

    @Override // x4.b
    public final void h() {
        RoundFrameLayout roundFrameLayout = this.f10472o;
        if (roundFrameLayout != null && this.f10473p != null) {
            this.f10678v = 0.9f;
            this.f10679w = 0.7f;
            roundFrameLayout.setPivotX(roundFrameLayout.getWidth() * 0.5f);
            RoundFrameLayout roundFrameLayout2 = this.f10472o;
            roundFrameLayout2.setPivotY(roundFrameLayout2.getHeight() * 0.5f);
            l();
        }
        w3.b bVar = this.f10460a;
        if (bVar != null) {
            bVar.w(true);
        }
        if (this.f10472o == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.f10473p == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        this.f10674r = false;
        this.f10675s = false;
        t8.a aVar = this.f10474q;
        if (aVar != null) {
            aVar.x();
        }
        RoundFrameLayout roundFrameLayout3 = this.f10473p;
        i0 i0Var = this.f10470m;
        Rect rect = i0Var.f10545f;
        roundFrameLayout3.setPivotX(rect.left <= i0Var.d.left ? rect.width() : 0);
        RoundFrameLayout roundFrameLayout4 = this.f10473p;
        i0 i0Var2 = this.f10470m;
        roundFrameLayout4.setPivotY(i0Var2.f10547h.centerY() - i0Var2.f10545f.top);
        w3.d dVar = this.f10464f;
        if (dVar != null) {
            dVar.j(this.f10466h, this.f10467i, this.j, this.f10468k, this.f10469l);
        }
        w3.f fVar = this.f10463e;
        if (fVar != null) {
            fVar.f10022l = 0.0f;
            fVar.f10024n = 0.0f;
            fVar.f10023m = 1.0f;
            fVar.f10025o = 1.0f;
            fVar.f10026p = 0.0f;
            fVar.f10027q = 1.0f;
            fVar.f10028r = 0.0f;
            fVar.f10029s = 0.0f;
            fVar.f10030t = null;
            fVar.d = new a9.a(22, this);
        }
        k();
        w3.c cVar = this.d;
        if (cVar != null) {
            float f2 = this.f10678v;
            float f10 = this.f10679w;
            cVar.f10007l = f2;
            cVar.f10008m = f2;
            cVar.f10009n = 0.0f;
            cVar.f10010o = f10;
            cVar.o(10000.0f);
        }
        w3.f fVar2 = this.f10463e;
        if (fVar2 != null) {
            float fL = fVar2.l();
            fVar2.k();
            fVar2.f10018g.j(fL);
            this.f10463e.o(10000.0f);
        }
    }

    @Override // x4.b
    public final void i(boolean z10) {
        super.i(z10);
        if (this.f10472o == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.f10473p == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        t8.a aVar = this.f10474q;
        if (aVar != null) {
            aVar.y();
        }
        w3.c cVar = this.d;
        if (cVar != null) {
            cVar.o(0.0f);
        }
        w3.f fVar = this.f10463e;
        if (fVar != null) {
            float fL = fVar.l();
            fVar.k();
            fVar.f10018g.j(fL);
            this.f10463e.o(0.0f);
            if (z10 || !this.f10463e.j()) {
                return;
            }
            this.f10463e.n();
        }
    }

    @Override // x4.b
    public final void j() {
        super.j();
        this.f10674r = false;
        this.f10675s = false;
        RoundFrameLayout roundFrameLayout = this.f10472o;
        if (roundFrameLayout != null) {
            roundFrameLayout.setScaleX(1.0f);
            this.f10472o.setScaleY(1.0f);
            this.f10472o.setTranslationX(0.0f);
            this.f10472o.setTranslationY(0.0f);
        }
        RoundFrameLayout roundFrameLayout2 = this.f10473p;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setAlpha(1.0f);
            this.f10473p.setScaleX(1.0f);
            this.f10473p.setScaleY(1.0f);
            this.f10473p.setTranslationX(0.0f);
            this.f10473p.setTranslationY(0.0f);
        }
        View view = this.f10471n;
        if (view != null) {
            view.setScaleX(1.0f);
            this.f10471n.setScaleY(1.0f);
            this.f10471n.setAlpha(1.0f);
        }
    }

    public final void k() {
        if (this.f10460a != null) {
            int iWidth = this.f10470m.d.width();
            int iHeight = this.f10470m.d.height();
            i0 i0Var = this.f10470m;
            Rect rect = i0Var.d;
            boolean z10 = !(!rect.isEmpty() && rect.centerY() > i0Var.f10543c.centerY());
            boolean z11 = this.f10470m.t() == 1;
            boolean z12 = this.f10470m.t() == 0;
            if (this.f10472o != null) {
                if (f10673x) {
                    Log.d("PopupMenuAnimCtrl-D", "ensureAbility: View layout - left=" + this.f10472o.getLeft() + ", top=" + this.f10472o.getTop() + ", translationY=" + this.f10472o.getTranslationY() + ", visibility=" + this.f10472o.getVisibility() + ", menuWidthPx=" + iWidth + ", menuHeightPx=" + iHeight + ", isAboveAnchor=" + z10);
                }
                w3.b bVar = this.f10460a;
                bVar.f9998u = iWidth;
                bVar.f9999v = iHeight;
                b4.o oVar = bVar.f9992o;
                oVar.f2591g = iWidth;
                oVar.f2592h = iHeight;
                bVar.f10001x = z10;
                bVar.f10000w = z11;
                bVar.f10002y = z12;
                if (this.d == null) {
                    w3.c cVar = new w3.c();
                    this.d = cVar;
                    bVar.b(cVar);
                }
                if (this.f10462c == null) {
                    v vVar = new v(this, 1);
                    this.f10462c = vVar;
                    this.f10460a.a(vVar);
                }
            }
        }
    }

    public final void l() {
        RoundFrameLayout roundFrameLayout;
        if (this.f10460a == null || (roundFrameLayout = this.f10472o) == null || roundFrameLayout.getWidth() <= 0) {
            return;
        }
        this.f10460a.x(this.f10472o.getPivotX(), this.f10472o.getPivotY(), this.f10472o.getWidth(), this.f10472o.getHeight());
    }
}
