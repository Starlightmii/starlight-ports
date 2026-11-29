package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import com.support.poplist.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends b {
    public static final boolean E;
    public float A;
    public float B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4015s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4016t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4018v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4019w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4020y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4021z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f4017u = new Rect();
    public float C = 0.0f;
    public float D = 0.0f;

    static {
        E = e2.a.f8630b || Log.isLoggable("PopupMenuAnimCtrl-S", 3);
    }

    public i1(Context context) {
        this.f4015s = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_gap_to_top);
        this.f4016t = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_padding_vertical);
    }

    @Override // com.coui.appcompat.poplist.b
    public final void g() {
        RoundFrameLayout roundFrameLayout = this.f3951q;
        if (roundFrameLayout != null) {
            roundFrameLayout.setTranslationY(0.0f);
            this.f3951q.setTranslationX(0.0f);
            this.f3951q.setScaleX(1.0f);
            this.f3951q.setScaleY(1.0f);
            RoundFrameLayout roundFrameLayout2 = this.f3951q;
            roundFrameLayout2.f3877b.setEmpty();
            roundFrameLayout2.f3883j = 1.0f;
            roundFrameLayout2.invalidateOutline();
        }
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar == null || !bVar.x()) {
            RoundFrameLayout roundFrameLayout3 = this.f3950p;
            if (roundFrameLayout3 != null) {
                roundFrameLayout3.setScaleX(1.0f);
                this.f3950p.setScaleY(1.0f);
                this.f3950p.setTranslationX(0.0f);
                this.f3950p.setTranslationY(0.0f);
            }
            View view = this.f3949o;
            if (view != null) {
                view.setScaleX(1.0f);
                this.f3949o.setScaleY(1.0f);
                this.f3949o.setAlpha(1.0f);
            }
        }
    }

    @Override // com.coui.appcompat.poplist.b
    public final void h() {
        com.coui.appcompat.anim.ability.b bVar;
        if (this.f3941g != null || (bVar = this.f3938b) == null) {
            return;
        }
        g1 g1Var = new g1(this, 1);
        this.f3941g = g1Var;
        bVar.a(g1Var);
    }

    @Override // com.coui.appcompat.poplist.b
    public final boolean i() {
        RoundFrameLayout roundFrameLayout = this.f3951q;
        return roundFrameLayout != null && roundFrameLayout.getVisibility() == 0;
    }

    @Override // com.coui.appcompat.poplist.b
    public final void m(RoundFrameLayout roundFrameLayout) {
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar != null && this.f3950p != roundFrameLayout) {
            bVar.t();
            this.f3937a = null;
        }
        super.m(roundFrameLayout);
        this.C = 0.0f;
    }

    @Override // com.coui.appcompat.poplist.b
    public final void p(RoundFrameLayout roundFrameLayout) {
        s0 s0Var = this.f3952r;
        this.f4018v = (s0Var.f4118n.top - s0Var.f4116l.top) - this.f4016t;
        super.p(roundFrameLayout);
    }

    @Override // com.coui.appcompat.poplist.b
    public final void r() {
        if (this.f3950p == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        this.f3949o.setTranslationY(0.0f);
        this.f3949o.setScaleX(1.0f);
        this.f3949o.setScaleY(1.0f);
        ta.d dVar = this.f3948n;
        if (dVar != null) {
            dVar.m();
        }
        if (this.f3950p.getVisibility() == 8) {
            this.f3950p.setVisibility(0);
        }
        this.f3950p.setAlpha(1.0f);
        w();
        if (i()) {
            e2.a.a("PopupMenuAnimCtrl-S", "startMainMenuEnter: sub menu is visible, force hide!");
            com.coui.appcompat.anim.ability.t tVar = this.f3939e;
            if (tVar != null) {
                tVar.cancel();
                this.f3939e.f(false);
            }
            com.coui.appcompat.anim.ability.d dVar2 = this.f3940f;
            if (dVar2 != null) {
                dVar2.f(false);
            }
            RoundFrameLayout roundFrameLayout = this.f3951q;
            if (roundFrameLayout != null) {
                roundFrameLayout.setVisibility(8);
                this.f3951q.setTranslationY(0.0f);
                this.f3951q.setTranslationX(0.0f);
                this.f3951q.setScaleX(1.0f);
                this.f3951q.setScaleY(1.0f);
                RoundFrameLayout roundFrameLayout2 = this.f3951q;
                roundFrameLayout2.f3877b.setEmpty();
                roundFrameLayout2.f3883j = 1.0f;
                roundFrameLayout2.invalidateOutline();
            }
            this.f3950p.setTranslationY(0.0f);
            this.f3950p.setScaleX(1.0f);
        }
        this.C = 0.0f;
        y();
        z();
        com.coui.appcompat.anim.ability.c cVar = this.d;
        if (cVar != null) {
            cVar.cancel();
            this.d.f(false);
        }
        j();
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar == null) {
            Log.w("PopupMenuAnimCtrl-S", "startMainMenuEnter: mMainMenuTouchAnimator is null, skip popup anim");
            q();
        } else {
            bVar.D = new com.oplus.ota.shelf.s(this);
            bVar.B();
            q();
        }
    }

    @Override // com.coui.appcompat.poplist.b
    public final void s() {
        if (this.f3950p == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        if (i()) {
            com.coui.appcompat.anim.ability.t tVar = this.f3939e;
            if (tVar != null) {
                tVar.cancel();
            }
            com.coui.appcompat.anim.ability.c cVar = this.d;
            if (cVar != null) {
                cVar.cancel();
            }
            if (this.f3951q != null) {
                float pivotX = this.f3950p.getPivotX() + this.f3950p.getTranslationX() + this.f3950p.getLeft();
                float pivotY = this.f3950p.getPivotY() + this.f3950p.getTranslationY() + this.f3950p.getTop();
                float left = (pivotX - this.f3951q.getLeft()) - this.f3951q.getTranslationX();
                float top = (pivotY - this.f3951q.getTop()) - this.f3951q.getTranslationY();
                this.f3951q.setPivotX(left);
                this.f3951q.setPivotY(top);
                if (this.f3951q.getVisibility() != 0) {
                    this.f3951q.setVisibility(0);
                }
            }
        }
        ta.d dVar = this.f3948n;
        if (dVar != null) {
            COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) dVar.d;
            o oVar = cOUIPopupMenuRootView.G;
            if (oVar != null) {
                ((m) ((sc.c) oVar).f13066a).O = true;
            }
            RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.x;
            if (roundFrameLayout != null) {
                roundFrameLayout.setSpotLightTouchEnabled(true);
            }
        }
        y();
        z();
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar == null) {
            Log.w("PopupMenuAnimCtrl-S", "startMainMenuExit: mMainMenuTouchAnimator is null, skip dismiss anim");
        } else {
            bVar.D = new fa.j(this, 4);
            bVar.A();
        }
    }

    @Override // com.coui.appcompat.poplist.b
    public final void t() {
        int i9;
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar != null) {
            for (j1.d dVar : bVar.f9026a) {
                if (dVar instanceof j1.g) {
                    dVar.f(true);
                }
            }
        }
        if (this.f3950p == null) {
            Log.e("PopupMenuAnimCtrl-S", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.f3951q == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        this.f4021z = 0.3f;
        float fWidth = this.f3952r.f4115k.width() / this.f3952r.f4114j.width();
        this.A = fWidth;
        this.B = fWidth;
        s0 s0Var = this.f3952r;
        Rect rect = s0Var.f4114j;
        int i10 = rect.left;
        Rect rect2 = s0Var.f4115k;
        float fMax = 0.0f;
        if (i10 == rect2.left) {
            this.f3950p.setPivotX(0.0f);
        } else if (rect.right == rect2.right) {
            RoundFrameLayout roundFrameLayout = this.f3950p;
            roundFrameLayout.setPivotX(roundFrameLayout.getWidth());
        } else {
            RoundFrameLayout roundFrameLayout2 = this.f3950p;
            roundFrameLayout2.setPivotX(roundFrameLayout2.getWidth() / 2.0f);
        }
        this.f3950p.setPivotY(0.0f);
        z();
        ta.d dVar2 = this.f3948n;
        if (dVar2 != null) {
            dVar2.q();
        }
        this.f4019w = this.f4016t;
        int iHeight = this.f3952r.f4118n.height();
        s0 s0Var2 = this.f3952r;
        this.x = Math.min(iHeight, s0Var2.f4114j.bottom - s0Var2.f4118n.top);
        this.f4020y = this.f3952r.f4116l.height();
        RoundFrameLayout roundFrameLayout3 = this.f3951q;
        if (roundFrameLayout3 != null) {
            int i11 = this.f4019w;
            int iWidth = this.f3952r.f4116l.width();
            int i12 = this.f4019w + this.x;
            roundFrameLayout3.f3883j = 1.0f;
            Rect rect3 = roundFrameLayout3.f3877b;
            rect3.set(0, i11, iWidth, i12);
            if (roundFrameLayout3.getBackground() != null) {
                roundFrameLayout3.getBackground().setBounds(rect3);
            }
            roundFrameLayout3.invalidateOutline();
        }
        k(1.0f, 1.0f);
        com.coui.appcompat.anim.ability.d dVar3 = this.f3940f;
        if (dVar3 != null) {
            dVar3.e(this.f3942h, this.f3943i, this.f3944j, this.f3945k, this.f3946l);
        }
        com.coui.appcompat.anim.ability.t tVar = this.f3939e;
        if (tVar != null) {
            com.coui.appcompat.anim.ability.c cVar = this.d;
            float f3 = cVar != null ? cVar.f3187i : 0.0f;
            float f10 = this.f4018v + f3;
            tVar.f3250k = 1.0f;
            tVar.f3252m = 1.0f;
            tVar.f3251l = 1.0f;
            tVar.f3253n = 1.0f;
            tVar.f3254o = 1.0f;
            tVar.f3255p = 1.0f;
            tVar.f3256q = f10;
            tVar.f3257r = 0;
            if (tVar.j() == 0.0f) {
                tVar.f3248i = 1.0f;
                tVar.f3249j = f10;
            }
            if (E) {
                Log.d("PopupMenuAnimCtrl-S", "startSubMenuEnter: config SubMenuTransitionUnit, rawStartY=" + this.f4018v + ", menuTranslateY=" + f3 + ", adjustedStartY=" + f10 + ", translateEndY=0, subMenuView.translationY=" + this.f3951q.getTranslationY() + ", subMenuView.translationX=" + this.f3951q.getTranslationX() + ", subMenuView.scaleX=" + this.f3951q.getScaleX() + ", subMenuView.scaleY=" + this.f3951q.getScaleY() + ", lastGlobalTY=" + this.f3943i + ", lastGlobalTX=" + this.f3942h);
            }
            com.coui.appcompat.anim.ability.t tVar2 = this.f3939e;
            tVar2.f3258s = new h1(this);
            tVar2.c = new h1(this);
        }
        com.coui.appcompat.anim.ability.c cVar2 = this.d;
        float fX = x(this.f3943i + this.f4018v + (cVar2 != null ? cVar2.f3187i : 0.0f));
        this.f3951q.setTranslationX(this.f3942h);
        this.f3951q.setTranslationY(fX);
        this.f3951q.setScaleX(this.f3944j);
        this.f3951q.setScaleY(this.f3945k);
        y();
        if (this.d != null) {
            if (!this.f3952r.f4116l.isEmpty()) {
                s0 s0Var3 = this.f3952r;
                int i13 = s0Var3.f4114j.top;
                int i14 = this.f4015s;
                int i15 = i13 + i14;
                int i16 = s0Var3.f4116l.top;
                if (i15 > i16) {
                    i9 = (i16 - i14) - i13;
                } else {
                    if (i15 > i16) {
                        i9 = i16 - i15;
                    }
                    fMax = Math.max((s0Var3.f4112h.top + s0Var3.f4120p.top) - i13, fMax);
                }
                fMax = i9;
                fMax = Math.max((s0Var3.f4112h.top + s0Var3.f4120p.top) - i13, fMax);
            }
            this.C = fMax;
            com.coui.appcompat.anim.ability.c cVar3 = this.d;
            float f11 = this.A;
            float f12 = this.B;
            float f13 = this.f4021z;
            cVar3.f3189k = f11;
            cVar3.f3190l = f12;
            cVar3.f3191m = fMax;
            cVar3.f3192n = f13;
            cVar3.m(10000.0f);
        }
        com.coui.appcompat.anim.ability.t tVar3 = this.f3939e;
        if (tVar3 != null) {
            float fJ = tVar3.j();
            tVar3.i();
            tVar3.f3245f.j(fJ);
            this.f3939e.m(10000.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.b
    public final void u(boolean z10) {
        super.u(z10);
        RoundFrameLayout roundFrameLayout = this.f3951q;
        if (roundFrameLayout == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        if (roundFrameLayout.getVisibility() != 0) {
            this.C = 0.0f;
            com.coui.appcompat.anim.ability.t tVar = this.f3939e;
            if (tVar != null) {
                tVar.f(false);
            }
            w();
            z();
            ta.d dVar = this.f3948n;
            if (dVar != null) {
                dVar.r();
                this.f3948n.p();
                return;
            }
            return;
        }
        s0 s0Var = this.f3952r;
        this.f4018v = (s0Var.f4118n.top - s0Var.f4116l.top) - this.f4016t;
        if (E) {
            Log.d("PopupMenuAnimCtrl-S", "startSubMenuExit: recalc mSubMenuTranslateStartY, anchorTop=" + this.f3952r.f4118n.top + ", subMenuTop=" + this.f3952r.f4116l.top + ", subMenuView.translationY=" + this.f3951q.getTranslationY() + ", subMenuView.translationX=" + this.f3951q.getTranslationX() + ", subMenuView.scaleX=" + this.f3951q.getScaleX() + ", subMenuView.scaleY=" + this.f3951q.getScaleY() + ", subMenuView.visibility=" + this.f3951q.getVisibility() + ", mainMenu.translationY=" + this.f3950p.getTranslationY() + ", mainMenu.scaleX=" + this.f3950p.getScaleX() + ", lastGlobalTY=" + this.f3943i);
        }
        ta.d dVar2 = this.f3948n;
        if (dVar2 != null) {
            dVar2.r();
        }
        com.coui.appcompat.anim.ability.c cVar = this.d;
        if (cVar != null) {
            cVar.m(0.0f);
        }
        com.coui.appcompat.anim.ability.t tVar2 = this.f3939e;
        if (tVar2 != null) {
            tVar2.f3256q = this.f4018v;
            tVar2.f3257r = 0;
            float fJ = tVar2.j();
            tVar2.i();
            tVar2.f3245f.j(fJ);
            this.f3939e.m(0.0f);
            if (z10 || !this.f3939e.e()) {
                return;
            }
            this.f3939e.l();
        }
    }

    @Override // com.coui.appcompat.poplist.b
    public final void v() {
        super.v();
        this.C = 0.0f;
        RoundFrameLayout roundFrameLayout = this.f3950p;
        if (roundFrameLayout != null) {
            roundFrameLayout.setScaleX(1.0f);
            this.f3950p.setScaleY(1.0f);
            this.f3950p.setTranslationX(0.0f);
            this.f3950p.setTranslationY(0.0f);
        }
        RoundFrameLayout roundFrameLayout2 = this.f3951q;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setScaleX(1.0f);
            this.f3951q.setScaleY(1.0f);
            this.f3951q.setTranslationX(0.0f);
            this.f3951q.setTranslationY(0.0f);
        }
        View view = this.f3949o;
        if (view != null) {
            view.setScaleX(1.0f);
            this.f3949o.setScaleY(1.0f);
            this.f3949o.setAlpha(1.0f);
        }
    }

    public final float x(float f3) {
        if (this.f3952r.f4116l.isEmpty()) {
            return f3;
        }
        s0 s0Var = this.f3952r;
        return Math.max((s0Var.f4112h.top + s0Var.f4120p.top) - s0Var.f4116l.top, f3);
    }

    public final void y() {
        if (this.f3937a != null) {
            int iWidth = this.f3952r.f4114j.width();
            int iHeight = this.f3952r.f4114j.height();
            boolean z10 = !this.f3952r.c0();
            this.f3952r.b0();
            this.f3952r.b0();
            if (this.f3950p != null) {
                int i9 = (int) (iHeight - this.C);
                if (E) {
                    Log.d("PopupMenuAnimCtrl-S", "ensureAbility: View layout - left=" + this.f3950p.getLeft() + ", top=" + this.f3950p.getTop() + ", translationY=" + this.f3950p.getTranslationY() + ", visibility=" + this.f3950p.getVisibility() + ", menuHeightPx=" + iHeight + ", isAboveAnchor=" + z10);
                }
                com.coui.appcompat.anim.ability.b bVar = this.f3937a;
                bVar.F = iWidth;
                bVar.G = i9;
                j1.m mVar = bVar.A;
                mVar.f10317g = iWidth;
                mVar.f10318h = i9;
                bVar.getClass();
                this.f3937a.getClass();
                this.f3937a.getClass();
                if (this.d == null) {
                    com.coui.appcompat.anim.ability.c cVar = new com.coui.appcompat.anim.ability.c();
                    this.d = cVar;
                    this.f3937a.b(cVar);
                }
                if (this.c == null) {
                    g1 g1Var = new g1(this, 0);
                    this.c = g1Var;
                    this.f3937a.a(g1Var);
                }
                f();
                com.coui.appcompat.anim.ability.b bVar2 = this.f3937a;
                if (bVar2 == null) {
                    return;
                }
                float[] fArr = this.f3947m;
                float f3 = fArr[0];
                float f10 = fArr[1];
                com.coui.appcompat.anim.ability.p pVar = bVar2.B;
                pVar.f3227l = f3;
                pVar.f3228m = f10;
            }
        }
    }

    public final void z() {
        RoundFrameLayout roundFrameLayout;
        s0 s0Var;
        if (this.f3937a == null || (roundFrameLayout = this.f3950p) == null) {
            return;
        }
        float width = roundFrameLayout.getWidth();
        float height = this.f3950p.getHeight();
        if (width <= 0.0f && (s0Var = this.f3952r) != null && !s0Var.f4114j.isEmpty()) {
            width = this.f3952r.f4114j.width();
            height = this.f3952r.f4114j.height();
        }
        if (width > 0.0f) {
            this.f3937a.z(this.f3950p.getPivotX(), this.f3950p.getPivotY(), width, height);
        }
    }
}
