package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final boolean f3958y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3959s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3960t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3961u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3962v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f3963w;
    public float x;

    static {
        f3958y = e2.a.f8630b || Log.isLoggable("PopupMenuAnimCtrl-D", 3);
    }

    @Override // com.coui.appcompat.poplist.b
    public final void g() {
        View childAt;
        RoundFrameLayout roundFrameLayout = this.f3951q;
        if (roundFrameLayout != null) {
            roundFrameLayout.setAlpha(1.0f);
            this.f3951q.setScaleX(1.0f);
            this.f3951q.setScaleY(1.0f);
        }
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar == null || !bVar.x()) {
            RoundFrameLayout roundFrameLayout2 = this.f3950p;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setScaleX(1.0f);
                this.f3950p.setScaleY(1.0f);
                this.f3950p.setTranslationX(0.0f);
                this.f3950p.setTranslationY(0.0f);
                RoundFrameLayout roundFrameLayout3 = this.f3950p;
                if (roundFrameLayout3 != null && (childAt = roundFrameLayout3.getChildAt(0)) != null) {
                    childAt.setAlpha(1.0f);
                }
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
        b0 b0Var = new b0(this, 0);
        this.f3941g = b0Var;
        bVar.a(b0Var);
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
    }

    @Override // com.coui.appcompat.poplist.b
    public final void p(RoundFrameLayout roundFrameLayout) {
        this.f3959s = false;
        this.f3960t = false;
        super.p(roundFrameLayout);
    }

    @Override // com.coui.appcompat.poplist.b
    public final void r() {
        if (this.f3950p == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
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
            this.f3959s = true;
            e2.a.a("PopupMenuAnimCtrl-D", "startMainMenuEnter: sub menu is visible, force hide!");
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
                this.f3951q.setAlpha(1.0f);
                this.f3951q.setScaleX(1.0f);
                this.f3951q.setScaleY(1.0f);
                this.f3951q.setTranslationX(0.0f);
                this.f3951q.setTranslationY(0.0f);
            }
            this.f3960t = false;
        }
        x();
        y();
        com.coui.appcompat.anim.ability.c cVar = this.d;
        if (cVar != null) {
            cVar.cancel();
            this.d.f(false);
        }
        j();
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar == null) {
            q();
            return;
        }
        bVar.D = new w9.a(this);
        q();
        this.f3937a.B();
    }

    @Override // com.coui.appcompat.poplist.b
    public final void s() {
        g1.i iVar;
        if (this.f3950p == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        if (i()) {
            com.coui.appcompat.anim.ability.t tVar = this.f3939e;
            boolean z10 = (tVar == null || (iVar = tVar.f3245f) == null || !iVar.f9042i) ? false : true;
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
                if (z10) {
                    this.f3961u = left - this.f3951q.getPivotX();
                    this.f3962v = top - this.f3951q.getPivotY();
                    this.f3960t = true;
                    if (f3958y) {
                        Log.d("PopupMenuAnimCtrl-D", "startMainMenuExit: pivot compensation enabled, pivotDelta=(" + this.f3961u + "," + this.f3962v + "), subPivot=(" + this.f3951q.getPivotX() + "," + this.f3951q.getPivotY() + "), idealPivot=(" + left + "," + top + ")");
                    }
                } else {
                    this.f3951q.setPivotX(left);
                    this.f3951q.setPivotY(top);
                    this.f3960t = false;
                }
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
        x();
        y();
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        bVar.D = new a0.d(this);
        bVar.A();
    }

    @Override // com.coui.appcompat.poplist.b
    public final void t() {
        RoundFrameLayout roundFrameLayout = this.f3950p;
        if (roundFrameLayout != null && this.f3951q != null) {
            this.f3963w = 0.9f;
            this.x = 0.7f;
            roundFrameLayout.setPivotX(roundFrameLayout.getWidth() * 0.5f);
            RoundFrameLayout roundFrameLayout2 = this.f3950p;
            roundFrameLayout2.setPivotY(roundFrameLayout2.getHeight() * 0.5f);
            y();
        }
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar != null) {
            for (j1.d dVar : bVar.f9026a) {
                if (dVar instanceof j1.g) {
                    dVar.f(true);
                }
            }
        }
        if (this.f3950p == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.f3951q == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        this.f3959s = false;
        this.f3960t = false;
        ta.d dVar2 = this.f3948n;
        if (dVar2 != null) {
            dVar2.q();
        }
        RoundFrameLayout roundFrameLayout3 = this.f3951q;
        s0 s0Var = this.f3952r;
        Rect rect = s0Var.f4116l;
        roundFrameLayout3.setPivotX(rect.left <= s0Var.f4114j.left ? rect.width() : 0);
        RoundFrameLayout roundFrameLayout4 = this.f3951q;
        s0 s0Var2 = this.f3952r;
        roundFrameLayout4.setPivotY(s0Var2.f4118n.centerY() - s0Var2.f4116l.top);
        k(0.0f, 0.0f);
        com.coui.appcompat.anim.ability.d dVar3 = this.f3940f;
        if (dVar3 != null) {
            dVar3.e(this.f3942h, this.f3943i, this.f3944j, this.f3945k, this.f3946l);
        }
        com.coui.appcompat.anim.ability.t tVar = this.f3939e;
        if (tVar != null) {
            tVar.f3250k = 0.0f;
            tVar.f3252m = 0.0f;
            tVar.f3251l = 1.0f;
            tVar.f3253n = 1.0f;
            tVar.f3254o = 0.0f;
            tVar.f3255p = 1.0f;
            tVar.f3256q = 0.0f;
            tVar.f3257r = 0.0f;
            tVar.f3258s = null;
            tVar.c = new androidx.window.area.c(this, 3);
        }
        x();
        com.coui.appcompat.anim.ability.c cVar = this.d;
        if (cVar != null) {
            float f3 = this.f3963w;
            float f10 = this.x;
            cVar.f3189k = f3;
            cVar.f3190l = f3;
            cVar.f3191m = 0.0f;
            cVar.f3192n = f10;
            cVar.m(10000.0f);
        }
        com.coui.appcompat.anim.ability.t tVar2 = this.f3939e;
        if (tVar2 != null) {
            float fJ = tVar2.j();
            tVar2.i();
            tVar2.f3245f.j(fJ);
            this.f3939e.m(10000.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.b
    public final void u(boolean z10) {
        super.u(z10);
        if (this.f3950p == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.f3951q == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        ta.d dVar = this.f3948n;
        if (dVar != null) {
            dVar.r();
        }
        com.coui.appcompat.anim.ability.c cVar = this.d;
        if (cVar != null) {
            cVar.m(0.0f);
        }
        com.coui.appcompat.anim.ability.t tVar = this.f3939e;
        if (tVar != null) {
            float fJ = tVar.j();
            tVar.i();
            tVar.f3245f.j(fJ);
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
        this.f3959s = false;
        this.f3960t = false;
        RoundFrameLayout roundFrameLayout = this.f3950p;
        if (roundFrameLayout != null) {
            roundFrameLayout.setScaleX(1.0f);
            this.f3950p.setScaleY(1.0f);
            this.f3950p.setTranslationX(0.0f);
            this.f3950p.setTranslationY(0.0f);
        }
        RoundFrameLayout roundFrameLayout2 = this.f3951q;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setAlpha(1.0f);
            this.f3951q.setScaleX(1.0f);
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

    public final void x() {
        if (this.f3937a != null) {
            int iWidth = this.f3952r.f4114j.width();
            int iHeight = this.f3952r.f4114j.height();
            boolean z10 = !this.f3952r.c0();
            this.f3952r.b0();
            this.f3952r.b0();
            if (this.f3950p != null) {
                if (f3958y) {
                    Log.d("PopupMenuAnimCtrl-D", "ensureAbility: View layout - left=" + this.f3950p.getLeft() + ", top=" + this.f3950p.getTop() + ", translationY=" + this.f3950p.getTranslationY() + ", visibility=" + this.f3950p.getVisibility() + ", menuWidthPx=" + iWidth + ", menuHeightPx=" + iHeight + ", isAboveAnchor=" + z10);
                }
                com.coui.appcompat.anim.ability.b bVar = this.f3937a;
                bVar.F = iWidth;
                bVar.G = iHeight;
                j1.m mVar = bVar.A;
                mVar.f10317g = iWidth;
                mVar.f10318h = iHeight;
                bVar.getClass();
                this.f3937a.getClass();
                this.f3937a.getClass();
                if (this.d == null) {
                    com.coui.appcompat.anim.ability.c cVar = new com.coui.appcompat.anim.ability.c();
                    this.d = cVar;
                    this.f3937a.b(cVar);
                }
                if (this.c == null) {
                    b0 b0Var = new b0(this, 1);
                    this.c = b0Var;
                    this.f3937a.a(b0Var);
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

    public final void y() {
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
