package com.coui.appcompat.poplist;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements g1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f3954b;

    public /* synthetic */ b0(c0 c0Var, int i9) {
        this.f3953a = i9;
        this.f3954b = c0Var;
    }

    @Override // g1.c
    public final void a(j1.m mVar) {
        RoundFrameLayout roundFrameLayout;
        RoundFrameLayout roundFrameLayout2;
        RoundFrameLayout roundFrameLayout3;
        View childAt;
        switch (this.f3953a) {
            case 0:
                c0 c0Var = this.f3954b;
                RoundFrameLayout roundFrameLayout4 = c0Var.f3951q;
                if (roundFrameLayout4 != null && roundFrameLayout4.isAttachedToWindow()) {
                    c0Var.f3938b.getClass();
                    float f3 = mVar.f10315e;
                    if (!c0Var.f3959s) {
                        c0Var.e(f3);
                        float fA = mVar.a();
                        float fB = mVar.b();
                        float f10 = mVar.c;
                        float f11 = mVar.d;
                        if (c0Var.f3960t) {
                            fA = androidx.view.e.a(1.0f, c0Var.f3944j, c0Var.f3961u, fA);
                            fB = androidx.view.e.a(1.0f, c0Var.f3945k, c0Var.f3962v, fB);
                        }
                        s4.a.V(c0Var.f3951q, fA, fB, false);
                        RoundFrameLayout roundFrameLayout5 = c0Var.f3951q;
                        if (roundFrameLayout5 != null) {
                            s4.a.T(roundFrameLayout5, f10, f11, false);
                        }
                        b.n(c0Var.f3951q, f3, false);
                        break;
                    }
                }
                break;
            default:
                c0 c0Var2 = this.f3954b;
                RoundFrameLayout roundFrameLayout6 = c0Var2.f3950p;
                if (roundFrameLayout6 != null && roundFrameLayout6.isAttachedToWindow()) {
                    c0Var2.f3937a.getClass();
                    float fA2 = mVar.a();
                    float fB2 = mVar.b();
                    float fE = mVar.c;
                    float fE2 = mVar.d;
                    float f12 = mVar.f10315e;
                    c0Var2.f3942h = fA2;
                    c0Var2.f3943i = fB2;
                    c0Var2.f3944j = fE;
                    c0Var2.f3945k = fE2;
                    c0Var2.f3946l = f12;
                    com.coui.appcompat.anim.ability.c cVar = c0Var2.d;
                    b.b(c0Var2.f3937a, c0Var2.f3950p, fE, fE2, cVar != null ? cVar.f3185g : 1.0f, cVar != null ? cVar.f3186h : 1.0f);
                    com.coui.appcompat.anim.ability.c cVar2 = c0Var2.d;
                    b.c(c0Var2.f3937a, c0Var2.f3950p, fA2, fB2, cVar2 != null ? cVar2.f3187i : 0.0f);
                    RoundFrameLayout roundFrameLayout7 = c0Var2.f3950p;
                    if (roundFrameLayout7 != null && (childAt = roundFrameLayout7.getChildAt(0)) != null) {
                        com.coui.appcompat.anim.ability.c cVar3 = c0Var2.d;
                        b.n(childAt, cVar3 != null ? cVar3.f3188j : 1.0f, false);
                    }
                    if (c0Var2.f3940f != null && (roundFrameLayout = c0Var2.f3951q) != null && roundFrameLayout.getVisibility() == 0) {
                        com.coui.appcompat.anim.ability.d dVar = c0Var2.f3940f;
                        com.coui.appcompat.anim.ability.b bVar = c0Var2.f3937a;
                        if (bVar != null) {
                            com.coui.appcompat.anim.ability.p pVar = bVar.B;
                            if ((pVar.f3219b.f3202g & 2) != 0 && (roundFrameLayout3 = pVar.c) != null) {
                                fA2 = roundFrameLayout3.getTranslationX();
                            }
                        }
                        float f13 = fA2;
                        com.coui.appcompat.anim.ability.b bVar2 = c0Var2.f3937a;
                        if (bVar2 != null) {
                            com.coui.appcompat.anim.ability.p pVar2 = bVar2.B;
                            if ((pVar2.f3219b.f3202g & 2) != 0 && (roundFrameLayout2 = pVar2.c) != null) {
                                fB2 = roundFrameLayout2.getTranslationY();
                            }
                        }
                        float f14 = fB2;
                        com.coui.appcompat.anim.ability.b bVar3 = c0Var2.f3937a;
                        if (bVar3 != null) {
                            com.coui.appcompat.anim.ability.f fVar = bVar3.B.f3219b;
                            if (fVar.i()) {
                                fE = fVar.e();
                            }
                        }
                        float f15 = fE;
                        com.coui.appcompat.anim.ability.b bVar4 = c0Var2.f3937a;
                        if (bVar4 != null) {
                            com.coui.appcompat.anim.ability.f fVar2 = bVar4.B.f3219b;
                            if (fVar2.i()) {
                                fE2 = fVar2.e();
                            }
                        }
                        dVar.e(f13, f14, f15, fE2, f12);
                    }
                    b.d(c0Var2.f3937a, c0Var2.f3949o, c0Var2.f3950p, f12);
                    break;
                }
                break;
        }
    }
}
