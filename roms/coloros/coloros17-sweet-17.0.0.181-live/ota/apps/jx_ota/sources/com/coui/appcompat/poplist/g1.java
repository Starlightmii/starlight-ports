package com.coui.appcompat.poplist;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements g1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f4006b;

    public /* synthetic */ g1(i1 i1Var, int i9) {
        this.f4005a = i9;
        this.f4006b = i1Var;
    }

    @Override // g1.c
    public final void a(j1.m mVar) {
        RoundFrameLayout roundFrameLayout;
        RoundFrameLayout roundFrameLayout2;
        RoundFrameLayout roundFrameLayout3;
        View childAt;
        switch (this.f4005a) {
            case 0:
                i1 i1Var = this.f4006b;
                RoundFrameLayout roundFrameLayout4 = i1Var.f3950p;
                if (roundFrameLayout4 != null && roundFrameLayout4.isAttachedToWindow()) {
                    i1Var.f3937a.getClass();
                    float fA = mVar.a();
                    float fB = mVar.b();
                    float fE = mVar.c;
                    float fE2 = mVar.d;
                    float f3 = mVar.f10315e;
                    i1Var.f3942h = fA;
                    i1Var.f3943i = fB;
                    i1Var.f3944j = fE;
                    i1Var.f3945k = fE2;
                    i1Var.f3946l = f3;
                    com.coui.appcompat.anim.ability.c cVar = i1Var.d;
                    b.b(i1Var.f3937a, i1Var.f3950p, fE, fE2, cVar != null ? cVar.f3185g : 1.0f, cVar != null ? cVar.f3186h : 1.0f);
                    com.coui.appcompat.anim.ability.c cVar2 = i1Var.d;
                    b.c(i1Var.f3937a, i1Var.f3950p, fA, fB, cVar2 != null ? cVar2.f3187i : 0.0f);
                    RoundFrameLayout roundFrameLayout5 = i1Var.f3950p;
                    if (roundFrameLayout5 != null && (childAt = roundFrameLayout5.getChildAt(0)) != null) {
                        com.coui.appcompat.anim.ability.c cVar3 = i1Var.d;
                        b.n(childAt, cVar3 != null ? cVar3.f3188j : 1.0f, false);
                    }
                    if (i1Var.f3940f != null && (roundFrameLayout = i1Var.f3951q) != null && roundFrameLayout.getVisibility() == 0) {
                        com.coui.appcompat.anim.ability.d dVar = i1Var.f3940f;
                        com.coui.appcompat.anim.ability.b bVar = i1Var.f3937a;
                        if (bVar != null) {
                            com.coui.appcompat.anim.ability.p pVar = bVar.B;
                            if ((pVar.f3219b.f3202g & 2) != 0 && (roundFrameLayout3 = pVar.c) != null) {
                                fA = roundFrameLayout3.getTranslationX();
                            }
                        }
                        float f10 = fA;
                        com.coui.appcompat.anim.ability.b bVar2 = i1Var.f3937a;
                        if (bVar2 != null) {
                            com.coui.appcompat.anim.ability.p pVar2 = bVar2.B;
                            if ((pVar2.f3219b.f3202g & 2) != 0 && (roundFrameLayout2 = pVar2.c) != null) {
                                fB = roundFrameLayout2.getTranslationY();
                            }
                        }
                        float f11 = fB;
                        com.coui.appcompat.anim.ability.b bVar3 = i1Var.f3937a;
                        if (bVar3 != null) {
                            com.coui.appcompat.anim.ability.f fVar = bVar3.B.f3219b;
                            if (fVar.i()) {
                                fE = fVar.e();
                            }
                        }
                        float f12 = fE;
                        com.coui.appcompat.anim.ability.b bVar4 = i1Var.f3937a;
                        if (bVar4 != null) {
                            com.coui.appcompat.anim.ability.f fVar2 = bVar4.B.f3219b;
                            if (fVar2.i()) {
                                fE2 = fVar2.e();
                            }
                        }
                        dVar.e(f10, f11, f12, fE2, f3);
                    }
                    b.d(i1Var.f3937a, i1Var.f3949o, i1Var.f3950p, f3);
                    break;
                }
                break;
            default:
                i1 i1Var2 = this.f4006b;
                RoundFrameLayout roundFrameLayout6 = i1Var2.f3951q;
                if (roundFrameLayout6 != null && roundFrameLayout6.isAttachedToWindow()) {
                    i1Var2.f3938b.getClass();
                    float f13 = mVar.f10315e;
                    i1Var2.e(f13);
                    float fX = i1Var2.x(mVar.b());
                    float f14 = mVar.c;
                    float f15 = mVar.d;
                    s4.a.V(i1Var2.f3951q, mVar.a(), fX, false);
                    RoundFrameLayout roundFrameLayout7 = i1Var2.f3951q;
                    if (roundFrameLayout7 != null) {
                        s4.a.T(roundFrameLayout7, f14, f15, false);
                    }
                    b.n(i1Var2.f3951q, f13, false);
                    break;
                }
                break;
        }
    }
}
