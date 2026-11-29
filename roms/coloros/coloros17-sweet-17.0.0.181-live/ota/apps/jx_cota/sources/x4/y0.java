package x4;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.support.poplist.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends b {
    public static final boolean D;
    public float A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10687r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f10688s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10690u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10691v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10692w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10693x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f10694y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f10695z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f10689t = new Rect();
    public float B = 0.0f;
    public float C = 0.0f;

    static {
        D = w4.a.f10032b || Log.isLoggable("PopupMenuAnimCtrl-S", 3);
    }

    public y0(Context context) {
        this.f10687r = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_gap_to_top);
        this.f10688s = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_padding_vertical);
    }

    @Override // x4.b
    public final void a() {
        RoundFrameLayout roundFrameLayout = this.f10473p;
        if (roundFrameLayout != null) {
            roundFrameLayout.setTranslationY(0.0f);
            this.f10473p.setTranslationX(0.0f);
            this.f10473p.setScaleX(1.0f);
            this.f10473p.setScaleY(1.0f);
            RoundFrameLayout roundFrameLayout2 = this.f10473p;
            roundFrameLayout2.f3461b.setEmpty();
            roundFrameLayout2.j = 1.0f;
            roundFrameLayout2.invalidateOutline();
        }
        w3.b bVar = this.f10460a;
        if (bVar == null || !bVar.v()) {
            RoundFrameLayout roundFrameLayout3 = this.f10472o;
            if (roundFrameLayout3 != null) {
                roundFrameLayout3.setScaleX(1.0f);
                this.f10472o.setScaleY(1.0f);
                this.f10472o.setTranslationX(0.0f);
                this.f10472o.setTranslationY(0.0f);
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
        w0 w0Var = new w0(this, 1);
        this.f10465g = w0Var;
        bVar.a(w0Var);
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
        this.B = 0.0f;
    }

    @Override // x4.b
    public final void e(RoundFrameLayout roundFrameLayout) {
        i0 i0Var = this.f10470m;
        this.f10690u = (i0Var.f10547h.top - i0Var.f10545f.top) - this.f10688s;
        super.e(roundFrameLayout);
    }

    @Override // x4.b
    public final void f() {
        View childAt;
        i0 i0Var;
        if (this.f10472o == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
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
        this.f10472o.setPivotX(this.f10470m.r());
        this.f10472o.setPivotY(this.f10470m.s());
        this.f10472o.setAlpha(1.0f);
        if (c()) {
            w4.a.a("PopupMenuAnimCtrl-S", "startMainMenuEnter: sub menu is visible, force hide!");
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
                this.f10473p.setTranslationY(0.0f);
                this.f10473p.setTranslationX(0.0f);
                this.f10473p.setScaleX(1.0f);
                this.f10473p.setScaleY(1.0f);
                RoundFrameLayout roundFrameLayout2 = this.f10473p;
                roundFrameLayout2.f3461b.setEmpty();
                roundFrameLayout2.j = 1.0f;
                roundFrameLayout2.invalidateOutline();
            }
            this.f10472o.setTranslationY(0.0f);
            this.f10472o.setScaleX(1.0f);
        }
        this.B = 0.0f;
        k();
        if (this.f10460a == null || this.f10472o == null || (i0Var = this.f10470m) == null || i0Var.d.isEmpty()) {
            m();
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
        RoundFrameLayout roundFrameLayout3 = this.f10472o;
        if (roundFrameLayout3 != null && (childAt = roundFrameLayout3.getChildAt(0)) != null) {
            childAt.setAlpha(1.0f);
        }
        w3.b bVar = this.f10460a;
        if (bVar == null) {
            Log.w("PopupMenuAnimCtrl-S", "startMainMenuEnter: mMainMenuTouchAnimator is null, skip popup anim");
        } else {
            bVar.d = new n1.c(14, this);
            bVar.z();
        }
    }

    @Override // x4.b
    public final void g() {
        if (this.f10472o == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        if (c()) {
            w3.f fVar = this.f10463e;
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
                this.f10473p.setPivotX(left);
                this.f10473p.setPivotY(top);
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
        m();
        w3.b bVar = this.f10460a;
        if (bVar == null) {
            Log.w("PopupMenuAnimCtrl-S", "startMainMenuExit: mMainMenuTouchAnimator is null, skip dismiss anim");
        } else {
            bVar.d = new n1.d(13, this);
            bVar.y();
        }
    }

    @Override // x4.b
    public final void h() {
        int i7;
        w3.b bVar = this.f10460a;
        if (bVar != null) {
            bVar.w(true);
        }
        if (this.f10472o == null) {
            Log.e("PopupMenuAnimCtrl-S", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.f10473p == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        this.f10694y = 0.3f;
        float fWidth = this.f10470m.f10544e.width() / this.f10470m.d.width();
        this.f10695z = fWidth;
        this.A = fWidth;
        i0 i0Var = this.f10470m;
        Rect rect = i0Var.d;
        int i10 = rect.left;
        Rect rect2 = i0Var.f10544e;
        float f2 = 0.0f;
        if (i10 == rect2.left) {
            this.f10472o.setPivotX(0.0f);
        } else if (rect.right == rect2.right) {
            RoundFrameLayout roundFrameLayout = this.f10472o;
            roundFrameLayout.setPivotX(roundFrameLayout.getWidth());
        } else {
            RoundFrameLayout roundFrameLayout2 = this.f10472o;
            roundFrameLayout2.setPivotX(roundFrameLayout2.getWidth() / 2.0f);
        }
        this.f10472o.setPivotY(0.0f);
        t8.a aVar = this.f10474q;
        if (aVar != null) {
            aVar.x();
        }
        this.f10691v = this.f10688s;
        int iHeight = this.f10470m.f10547h.height();
        i0 i0Var2 = this.f10470m;
        this.f10692w = Math.min(iHeight, i0Var2.d.bottom - i0Var2.f10547h.top);
        this.f10693x = this.f10470m.f10545f.height();
        RoundFrameLayout roundFrameLayout3 = this.f10473p;
        if (roundFrameLayout3 != null) {
            int i11 = this.f10691v;
            int iWidth = this.f10470m.f10545f.width();
            int i12 = this.f10691v + this.f10692w;
            roundFrameLayout3.j = 1.0f;
            Rect rect3 = roundFrameLayout3.f3461b;
            rect3.set(0, i11, iWidth, i12);
            if (roundFrameLayout3.getBackground() != null) {
                roundFrameLayout3.getBackground().setBounds(rect3);
            }
            roundFrameLayout3.invalidateOutline();
        }
        this.f10473p.setAlpha(this.f10469l);
        w3.d dVar = this.f10464f;
        if (dVar != null) {
            dVar.j(this.f10466h, this.f10467i, this.j, this.f10468k, this.f10469l);
        }
        w3.f fVar = this.f10463e;
        if (fVar != null) {
            w3.c cVar = this.d;
            float f10 = cVar != null ? cVar.j : 0.0f;
            float f11 = this.f10690u + f10;
            fVar.f10022l = 1.0f;
            fVar.f10024n = 1.0f;
            fVar.f10023m = 1.0f;
            fVar.f10025o = 1.0f;
            fVar.f10026p = 1.0f;
            fVar.f10027q = 1.0f;
            fVar.f10028r = f11;
            fVar.f10029s = 0;
            if (fVar.l() == 0.0f) {
                fVar.j = 1.0f;
                fVar.f10021k = f11;
            }
            if (D) {
                Log.d("PopupMenuAnimCtrl-S", "startSubMenuEnter: config SubMenuTransitionUnit, rawStartY=" + this.f10690u + ", menuTranslateY=" + f10 + ", adjustedStartY=" + f11 + ", translateEndY=0, subMenuView.translationY=" + this.f10473p.getTranslationY() + ", subMenuView.translationX=" + this.f10473p.getTranslationX() + ", subMenuView.scaleX=" + this.f10473p.getScaleX() + ", subMenuView.scaleY=" + this.f10473p.getScaleY() + ", lastGlobalTY=" + this.f10467i + ", lastGlobalTX=" + this.f10466h);
            }
            w3.f fVar2 = this.f10463e;
            fVar2.f10030t = new x0(this);
            fVar2.d = new x0(this);
        }
        w3.c cVar2 = this.d;
        float f12 = this.f10467i + this.f10690u + (cVar2 != null ? cVar2.j : 0.0f);
        this.f10473p.setTranslationX(this.f10466h);
        this.f10473p.setTranslationY(f12);
        this.f10473p.setScaleX(this.j);
        this.f10473p.setScaleY(this.f10468k);
        k();
        if (this.d != null) {
            if (!this.f10470m.f10545f.isEmpty()) {
                i0 i0Var3 = this.f10470m;
                int i13 = i0Var3.d.top;
                int i14 = this.f10687r;
                int i15 = i13 + i14;
                int i16 = i0Var3.f10545f.top;
                if (i15 > i16) {
                    i7 = (i16 - i14) - i13;
                } else if (i15 > i16) {
                    i7 = i16 - i15;
                }
                f2 = i7;
            }
            this.B = f2;
            w3.c cVar3 = this.d;
            float f13 = this.f10695z;
            float f14 = this.A;
            float f15 = this.f10694y;
            cVar3.f10007l = f13;
            cVar3.f10008m = f14;
            cVar3.f10009n = f2;
            cVar3.f10010o = f15;
            cVar3.o(10000.0f);
        }
        w3.f fVar3 = this.f10463e;
        if (fVar3 != null) {
            float fL = fVar3.l();
            fVar3.k();
            fVar3.f10018g.j(fL);
            this.f10463e.o(10000.0f);
        }
    }

    @Override // x4.b
    public final void i(boolean z10) {
        super.i(z10);
        RoundFrameLayout roundFrameLayout = this.f10473p;
        if (roundFrameLayout == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        if (roundFrameLayout.getVisibility() != 0) {
            this.B = 0.0f;
            w3.f fVar = this.f10463e;
            if (fVar != null) {
                fVar.e(false);
            }
            l();
            t8.a aVar = this.f10474q;
            if (aVar != null) {
                aVar.y();
                this.f10474q.w();
                return;
            }
            return;
        }
        i0 i0Var = this.f10470m;
        this.f10690u = (i0Var.f10547h.top - i0Var.f10545f.top) - this.f10688s;
        if (D) {
            Log.d("PopupMenuAnimCtrl-S", "startSubMenuExit: recalc mSubMenuTranslateStartY, anchorTop=" + this.f10470m.f10547h.top + ", subMenuTop=" + this.f10470m.f10545f.top + ", subMenuView.translationY=" + this.f10473p.getTranslationY() + ", subMenuView.translationX=" + this.f10473p.getTranslationX() + ", subMenuView.scaleX=" + this.f10473p.getScaleX() + ", subMenuView.scaleY=" + this.f10473p.getScaleY() + ", subMenuView.visibility=" + this.f10473p.getVisibility() + ", mainMenu.translationY=" + this.f10472o.getTranslationY() + ", mainMenu.scaleX=" + this.f10472o.getScaleX() + ", lastGlobalTY=" + this.f10467i);
        }
        t8.a aVar2 = this.f10474q;
        if (aVar2 != null) {
            aVar2.y();
        }
        w3.c cVar = this.d;
        if (cVar != null) {
            cVar.o(0.0f);
        }
        w3.f fVar2 = this.f10463e;
        if (fVar2 != null) {
            fVar2.f10028r = this.f10690u;
            fVar2.f10029s = 0;
            float fL = fVar2.l();
            fVar2.k();
            fVar2.f10018g.j(fL);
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
        this.B = 0.0f;
        RoundFrameLayout roundFrameLayout = this.f10472o;
        if (roundFrameLayout != null) {
            roundFrameLayout.setScaleX(1.0f);
            this.f10472o.setScaleY(1.0f);
            this.f10472o.setTranslationX(0.0f);
            this.f10472o.setTranslationY(0.0f);
        }
        RoundFrameLayout roundFrameLayout2 = this.f10473p;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setScaleX(1.0f);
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
                if (D) {
                    Log.d("PopupMenuAnimCtrl-S", "ensureAbility: View layout - left=" + this.f10472o.getLeft() + ", top=" + this.f10472o.getTop() + ", translationY=" + this.f10472o.getTranslationY() + ", visibility=" + this.f10472o.getVisibility() + ", menuHeightPx=" + iHeight + ", isAboveAnchor=" + z10);
                }
                w3.b bVar = this.f10460a;
                int i7 = (int) (iHeight - this.B);
                bVar.f9998u = iWidth;
                bVar.f9999v = i7;
                b4.o oVar = bVar.f9992o;
                oVar.f2591g = iWidth;
                oVar.f2592h = i7;
                bVar.f10001x = z10;
                bVar.f10000w = z11;
                bVar.f10002y = z12;
                if (this.d == null) {
                    w3.c cVar = new w3.c();
                    this.d = cVar;
                    bVar.b(cVar);
                }
                if (this.f10462c == null) {
                    w0 w0Var = new w0(this, 0);
                    this.f10462c = w0Var;
                    this.f10460a.a(w0Var);
                }
            }
        }
    }

    public final void l() {
        i0 i0Var;
        RoundFrameLayout roundFrameLayout = this.f10472o;
        if (roundFrameLayout == null || (i0Var = this.f10470m) == null) {
            return;
        }
        roundFrameLayout.setPivotX(i0Var.r());
        this.f10472o.setPivotY(this.f10470m.s());
        m();
    }

    public final void m() {
        RoundFrameLayout roundFrameLayout;
        if (this.f10460a == null || (roundFrameLayout = this.f10472o) == null || roundFrameLayout.getWidth() <= 0) {
            return;
        }
        this.f10460a.x(this.f10472o.getPivotX(), this.f10472o.getPivotY(), this.f10472o.getWidth(), this.f10472o.getHeight());
    }
}
