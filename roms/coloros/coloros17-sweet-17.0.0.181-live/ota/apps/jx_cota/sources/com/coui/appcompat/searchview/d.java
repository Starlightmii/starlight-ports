package com.coui.appcompat.searchview;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f3909a;

    public d(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f3909a = cOUISearchViewAnimate;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        String[] strArr = COUISearchViewAnimate.f3828i0;
        this.f3909a.j();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3909a;
        cOUISearchViewAnimate.B = 0;
        if (cOUISearchViewAnimate.K == 1) {
            cOUISearchViewAnimate.S = true;
        }
        cOUISearchViewAnimate.j();
        this.f3909a.h();
        this.f3909a.getAnimatorHelper().f3913a.set(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3909a;
        cOUISearchViewAnimate.B = 0;
        if (cOUISearchViewAnimate.K == 1) {
            cOUISearchViewAnimate.f3851m.setVisibility(0);
        }
        cOUISearchViewAnimate.f3850l.setVisibility(0);
        cOUISearchViewAnimate.f3854p.set(1);
        cOUISearchViewAnimate.i();
        cOUISearchViewAnimate.f(true);
        cOUISearchViewAnimate.C = cOUISearchViewAnimate.getTop();
    }
}
