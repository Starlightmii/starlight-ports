package com.coui.appcompat.searchview;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f3908a;

    public c(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f3908a = cOUISearchViewAnimate;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3908a;
        if (cOUISearchViewAnimate.K == 1) {
            cOUISearchViewAnimate.S = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3908a;
        if (cOUISearchViewAnimate.K == 1) {
            cOUISearchViewAnimate.f3851m.setVisibility(0);
        }
        cOUISearchViewAnimate.f3850l.setVisibility(0);
    }
}
