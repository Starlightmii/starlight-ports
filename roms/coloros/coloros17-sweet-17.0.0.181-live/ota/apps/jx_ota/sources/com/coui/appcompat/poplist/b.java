package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.view.View;
import com.oplus.animation.OplusAsyncAnimatorUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.coui.appcompat.anim.ability.b f3937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.coui.appcompat.anim.ability.b f3938b;
    public g1.c c;
    public com.coui.appcompat.anim.ability.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.coui.appcompat.anim.ability.t f3939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.coui.appcompat.anim.ability.d f3940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g1.c f3941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3942h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3943i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3944j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3945k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3946l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float[] f3947m = new float[2];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ta.d f3948n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f3949o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RoundFrameLayout f3950p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RoundFrameLayout f3951q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s0 f3952r;

    public static void a(RoundFrameLayout roundFrameLayout, float f3) {
        if (roundFrameLayout == null) {
            return;
        }
        if (!roundFrameLayout.getUseBackgroundBlur()) {
            f3 = 1.0f;
        }
        n(roundFrameLayout, f3, false);
    }

    public static void b(com.coui.appcompat.anim.ability.b bVar, RoundFrameLayout roundFrameLayout, float f3, float f10, float f11, float f12) {
        if (roundFrameLayout == null || bVar == null) {
            return;
        }
        com.coui.appcompat.anim.ability.f fVar = bVar.B.f3219b;
        if (!fVar.i()) {
            s4.a.T(roundFrameLayout, f3 * f11, f10 * f12, false);
        } else {
            if (f11 == 1.0f && f12 == 1.0f) {
                return;
            }
            float fE = fVar.e();
            s4.a.T(roundFrameLayout, f11 * fE, fE * f12, false);
        }
    }

    public static void c(com.coui.appcompat.anim.ability.b bVar, RoundFrameLayout roundFrameLayout, float f3, float f10, float f11) {
        if (roundFrameLayout == null || bVar == null) {
            return;
        }
        if ((bVar.B.f3219b.f3202g & 2) == 0) {
            s4.a.V(roundFrameLayout, f3, f10 + f11, false);
        } else if (f11 != 0.0f) {
            roundFrameLayout.setTranslationY(roundFrameLayout.getTranslationY() + f11);
        }
    }

    public static void d(com.coui.appcompat.anim.ability.b bVar, View view, RoundFrameLayout roundFrameLayout, float f3) {
        if (bVar == null) {
            n(view, f3, false);
            a(roundFrameLayout, f3);
        } else {
            bVar.B.f3219b.getClass();
            n(view, f3, false);
            a(roundFrameLayout, f3);
        }
    }

    public static void n(View view, float f3, boolean z10) {
        if (view == null) {
            return;
        }
        if (!s4.a.W(view, z10 && !((view instanceof RoundFrameLayout) && ((RoundFrameLayout) view).getUseBackgroundBlur()))) {
            view.setAlpha(f3);
        } else {
            OplusAsyncAnimatorUtils.setAlpha(view, f3);
            s4.a.I(view);
        }
    }

    public final void e(float f3) {
        RoundFrameLayout roundFrameLayout = this.f3951q;
        if (roundFrameLayout == null) {
            return;
        }
        if (roundFrameLayout.getUseBackgroundBlur()) {
            int i9 = f3 <= 0.1f ? 4 : 0;
            if (this.f3951q.getVisibility() != i9) {
                this.f3951q.setVisibility(i9);
                return;
            }
            return;
        }
        if (this.f3951q.getVisibility() == 0 || f3 <= 0.1f) {
            return;
        }
        this.f3951q.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    public final void f() {
        Rect rect;
        float fD0;
        float fMax;
        s0 s0Var = this.f3952r;
        float[] fArr = this.f3947m;
        if (s0Var == null || s0Var.f4114j.isEmpty() || (rect = this.f3952r.f4113i) == null || (rect.isEmpty() && !(rect.left == rect.right && rect.top == rect.bottom))) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        e1.a aVar = e1.b.f8628a;
        s0 s0Var2 = this.f3952r;
        s0Var2.getClass();
        int i9 = s0Var2.f4126v;
        if (i9 == -1) {
            i9 = 0;
        }
        int iRound = Math.round(aVar.f8619f);
        if (iRound != 0 && iRound != 1 && iRound != 2) {
            iRound = -1;
        }
        s0Var2.f4122r = i9;
        char c = s0Var2.c0() ? (char) 2 : (char) 1;
        Rect rect2 = s0Var2.f4114j;
        Rect rect3 = s0Var2.f4113i;
        if (iRound != -1) {
            if (iRound != 0 && iRound != 1 && iRound != 2) {
                iRound = 1;
            }
        } else if (i9 == 0) {
            iRound = 1;
        } else if (c != 3 && c != 4) {
            int iB0 = s0Var2.b0();
            if (iB0 == 0) {
                iRound = 0;
            } else if (iB0 != 2) {
                iRound = 1;
            } else {
                iRound = 2;
            }
        } else if (rect2.centerY() < rect3.centerY()) {
            iRound = 0;
        } else if (rect2.centerY() > rect3.centerY()) {
            iRound = 2;
        } else {
            iRound = 1;
        }
        s0Var2.f4123s = iRound;
        View view = s0Var2.f4121q;
        boolean z10 = view != null && view.getLayoutDirection() == 1;
        if (c == 3) {
            fD0 = rect3.left - 0.0f;
            Rect rect4 = s0Var2.f4113i;
            float f3 = rect4.top;
            float f10 = rect4.bottom;
            float fCenterY = rect4.centerY();
            if (iRound == 0) {
                fCenterY = f3 + 0.0f;
            } else if (iRound == 2) {
                fCenterY = f10 - 0.0f;
            }
            fMax = Math.max(Math.min(f3, f10), Math.min(Math.max(f3, f10), fCenterY));
        } else if (c == 4) {
            fD0 = rect3.right + 0.0f;
            Rect rect5 = s0Var2.f4113i;
            float f11 = rect5.top;
            float f12 = rect5.bottom;
            float fCenterY2 = rect5.centerY();
            if (iRound == 0) {
                fCenterY2 = f11 + 0.0f;
            } else if (iRound == 2) {
                fCenterY2 = f12 - 0.0f;
            }
            fMax = Math.max(Math.min(f11, f12), Math.min(Math.max(f11, f12), fCenterY2));
        } else if (c == 1) {
            fD0 = s0Var2.d0(iRound, 0.0f, z10);
            fMax = rect3.top - 0.0f;
        } else {
            fD0 = s0Var2.d0(iRound, 0.0f, z10);
            fMax = rect3.bottom + 0.0f;
        }
        s0Var2.f4124t = fD0;
        s0Var2.f4125u = fMax;
        fArr[0] = fD0 - rect2.centerX();
        fArr[1] = fMax - rect2.centerY();
    }

    public abstract void g();

    public abstract void h();

    public abstract boolean i();

    public final void j() {
        View childAt;
        View childAt2;
        if (this.f3950p == null) {
            return;
        }
        if (this.f3937a == null) {
            n(this.f3949o, 1.0f, false);
            n(this.f3950p, 1.0f, false);
            RoundFrameLayout roundFrameLayout = this.f3950p;
            if (roundFrameLayout == null || (childAt2 = roundFrameLayout.getChildAt(0)) == null) {
                return;
            }
            n(childAt2, 1.0f, false);
            return;
        }
        n(this.f3949o, 0.0f, false);
        n(this.f3950p, 0.0f, false);
        RoundFrameLayout roundFrameLayout2 = this.f3950p;
        if (roundFrameLayout2 != null) {
            s4.a.T(roundFrameLayout2, 0.0f, 0.0f, false);
        }
        RoundFrameLayout roundFrameLayout3 = this.f3950p;
        if (roundFrameLayout3 == null || (childAt = roundFrameLayout3.getChildAt(0)) == null) {
            return;
        }
        n(childAt, 0.0f, false);
    }

    public final void k(float f3, float f10) {
        RoundFrameLayout roundFrameLayout = this.f3951q;
        if (roundFrameLayout == null) {
            return;
        }
        if (this.f3938b == null) {
            n(roundFrameLayout, 1.0f, false);
            RoundFrameLayout roundFrameLayout2 = this.f3951q;
            if (roundFrameLayout2 == null) {
                return;
            }
            s4.a.T(roundFrameLayout2, 1.0f, 1.0f, false);
            return;
        }
        n(roundFrameLayout, f3, false);
        RoundFrameLayout roundFrameLayout3 = this.f3951q;
        if (roundFrameLayout3 != null) {
            s4.a.T(roundFrameLayout3, f10, f10, false);
        }
        if (this.f3951q.getVisibility() == 8) {
            this.f3951q.setVisibility(4);
        }
    }

    public final void l(int i9, int i10) {
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar != null) {
            bVar.m(i9, i10);
            return;
        }
        e2.a.f("PopupAnimController", "[PopupLifecycle] setMainMenuSize skipped, animator is null, size=" + i9 + "x" + i10);
    }

    public void m(RoundFrameLayout roundFrameLayout) {
        com.coui.appcompat.anim.ability.b bVar;
        this.f3950p = roundFrameLayout;
        com.coui.appcompat.anim.ability.b bVar2 = this.f3937a;
        if (bVar2 != null) {
            bVar2.t();
            this.f3937a.u();
            com.coui.appcompat.anim.ability.b bVar3 = this.f3937a;
            if (!bVar3.f10331v) {
                bVar3.f10331v = true;
                bVar3.n();
            }
        }
        if (roundFrameLayout == null) {
            bVar = null;
        } else {
            bVar = new com.coui.appcompat.anim.ability.b(roundFrameLayout.getContext());
            bVar.f10323h = roundFrameLayout;
            if (!bVar.f10325j) {
                bVar.f10325j = true;
                if (bVar.i() != null) {
                    bVar.p(false);
                    bVar.p(true);
                }
            }
            if (!bVar.f10326p) {
                bVar.f10326p = true;
                if (bVar.j() != null) {
                    bVar.s(false);
                    bVar.s(true);
                }
            }
            bVar.p(true);
            bVar.s(true);
            bVar.q(false);
            c2.e eVar = new c2.e();
            eVar.f2714b |= 256;
            bVar.h(eVar);
            roundFrameLayout.f3889v = new a(this, roundFrameLayout, bVar, 0);
        }
        this.f3937a = bVar;
        if (bVar != null) {
            RoundFrameLayout roundFrameLayout2 = this.f3950p;
            com.coui.appcompat.anim.ability.p pVar = bVar.B;
            pVar.c = roundFrameLayout2;
            pVar.d = this.f3949o;
        }
        this.c = null;
        this.d = null;
    }

    public final void o(int i9, int i10) {
        com.coui.appcompat.anim.ability.b bVar = this.f3938b;
        if (bVar != null) {
            bVar.m(i9, i10);
            return;
        }
        e2.a.f("PopupAnimController", "[PopupLifecycle] setSubMenuSize skipped, animator is null, size=" + i9 + "x" + i10);
    }

    public void p(RoundFrameLayout roundFrameLayout) {
        com.coui.appcompat.anim.ability.t tVar = this.f3939e;
        com.coui.appcompat.anim.ability.b bVar = null;
        if (tVar != null) {
            tVar.cancel();
            this.f3939e = null;
        }
        com.coui.appcompat.anim.ability.d dVar = this.f3940f;
        if (dVar != null) {
            dVar.f(false);
            this.f3940f = null;
        }
        this.f3941g = null;
        this.f3951q = roundFrameLayout;
        com.coui.appcompat.anim.ability.b bVar2 = this.f3938b;
        if (bVar2 != null) {
            bVar2.t();
            this.f3938b.u();
            com.coui.appcompat.anim.ability.b bVar3 = this.f3938b;
            if (!bVar3.f10331v) {
                bVar3.f10331v = true;
                bVar3.n();
            }
        }
        if (roundFrameLayout != null) {
            bVar = new com.coui.appcompat.anim.ability.b(roundFrameLayout.getContext());
            bVar.f10323h = roundFrameLayout;
            if (!bVar.f10325j) {
                bVar.f10325j = true;
                if (bVar.i() != null) {
                    bVar.p(false);
                    bVar.p(true);
                }
            }
            if (!bVar.f10326p) {
                bVar.f10326p = true;
                if (bVar.j() != null) {
                    bVar.s(false);
                    bVar.s(true);
                }
            }
            bVar.p(true);
            bVar.s(true);
            bVar.q(false);
            bVar.J = true;
            roundFrameLayout.f3889v = new a(this, roundFrameLayout, bVar, 1);
        }
        this.f3938b = bVar;
        if (bVar == null || roundFrameLayout == null) {
            return;
        }
        com.coui.appcompat.anim.ability.d dVar2 = new com.coui.appcompat.anim.ability.d();
        dVar2.d = 0.0f;
        dVar2.f3193e = 0.0f;
        dVar2.f3194f = 1.0f;
        dVar2.f3195g = 1.0f;
        dVar2.f3196h = 1.0f;
        this.f3940f = dVar2;
        bVar.b(dVar2);
        com.coui.appcompat.anim.ability.t tVar2 = new com.coui.appcompat.anim.ability.t();
        tVar2.f3246g = 1.0f;
        tVar2.f3247h = 1.0f;
        tVar2.f3248i = 1.0f;
        tVar2.f3249j = 0.0f;
        tVar2.f3250k = 1.0f;
        tVar2.f3251l = 1.0f;
        tVar2.f3252m = 1.0f;
        tVar2.f3253n = 1.0f;
        tVar2.f3254o = 1.0f;
        tVar2.f3255p = 1.0f;
        tVar2.f3256q = 0.0f;
        tVar2.f3257r = 0.0f;
        this.f3939e = tVar2;
        this.f3938b.b(tVar2);
        h();
    }

    public final void q() {
        RoundFrameLayout roundFrameLayout = this.f3950p;
        if (roundFrameLayout == null || roundFrameLayout.getVisibility() != 8) {
            return;
        }
        this.f3950p.setVisibility(0);
    }

    public abstract void r();

    public abstract void s();

    public abstract void t();

    public void u(boolean z10) {
        com.coui.appcompat.anim.ability.b bVar = this.f3938b;
        if (bVar != null) {
            for (j1.d dVar : bVar.f9026a) {
                if (dVar instanceof j1.g) {
                    dVar.f(z10);
                }
            }
        }
        RoundFrameLayout roundFrameLayout = this.f3950p;
        if (roundFrameLayout == null || this.f3951q == null) {
            return;
        }
        roundFrameLayout.getTranslationX();
        this.f3951q.getScaleX();
        this.f3951q.getScaleY();
    }

    public void v() {
        com.coui.appcompat.anim.ability.t tVar = this.f3939e;
        if (tVar != null) {
            tVar.cancel();
            this.f3939e.f(false);
        }
        com.coui.appcompat.anim.ability.d dVar = this.f3940f;
        if (dVar != null) {
            dVar.f(false);
        }
        com.coui.appcompat.anim.ability.b bVar = this.f3937a;
        if (bVar != null) {
            bVar.t();
            this.f3937a.u();
        }
        com.coui.appcompat.anim.ability.b bVar2 = this.f3938b;
        if (bVar2 != null) {
            bVar2.t();
            this.f3938b.u();
        }
        com.coui.appcompat.anim.ability.c cVar = this.d;
        if (cVar != null) {
            cVar.cancel();
            this.d.f(false);
        }
        this.f3942h = 0.0f;
        this.f3943i = 0.0f;
        this.f3944j = 1.0f;
        this.f3945k = 1.0f;
        this.f3946l = 1.0f;
    }

    public final void w() {
        s0 s0Var;
        f();
        RoundFrameLayout roundFrameLayout = this.f3950p;
        if (roundFrameLayout == null || (s0Var = this.f3952r) == null) {
            return;
        }
        int i9 = s0Var.f4122r;
        Rect rect = s0Var.f4114j;
        int iHeight = 0;
        roundFrameLayout.setPivotX((i9 != 1 || s0Var.f4123s == 1 || rect.isEmpty()) ? Math.min(Math.max(s0Var.f4113i.centerX() - rect.left, 0), rect.width()) : Math.round(Math.min(Math.max(s0Var.f4124t - rect.left, 0.0f), rect.width())));
        RoundFrameLayout roundFrameLayout2 = this.f3950p;
        s0 s0Var2 = this.f3952r;
        char c = s0Var2.c0() ? (char) 2 : (char) 1;
        int i10 = s0Var2.f4122r;
        Rect rect2 = s0Var2.f4114j;
        if (i10 == 1 && s0Var2.f4123s != 1 && !rect2.isEmpty() && (c == 3 || c == 4)) {
            iHeight = Math.round(Math.min(Math.max(s0Var2.f4125u - rect2.top, 0.0f), rect2.height()));
        } else if (rect2.centerY() <= s0Var2.f4113i.centerY()) {
            iHeight = rect2.height();
        }
        roundFrameLayout2.setPivotY(iHeight);
    }
}
