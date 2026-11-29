package com.coui.appcompat.searchview;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f4726a;

    public d(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f4726a = cOUISearchViewAnimate;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        String[] strArr = COUISearchViewAnimate.f4629o0;
        this.f4726a.j();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4726a;
        cOUISearchViewAnimate.H = 0;
        if (cOUISearchViewAnimate.Q == 1) {
            cOUISearchViewAnimate.f4635b0 = true;
        }
        cOUISearchViewAnimate.j();
        this.f4726a.h();
        this.f4726a.getAnimatorHelper().f4730a.set(false);
        this.f4726a.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4726a;
        cOUISearchViewAnimate.H = 0;
        if (cOUISearchViewAnimate.Q == 1) {
            cOUISearchViewAnimate.f4654s.setVisibility(0);
        }
        cOUISearchViewAnimate.f4653r.setVisibility(0);
        cOUISearchViewAnimate.f4657v.set(1);
        cOUISearchViewAnimate.i();
        cOUISearchViewAnimate.f(true);
        cOUISearchViewAnimate.I = cOUISearchViewAnimate.getTop();
    }
}
