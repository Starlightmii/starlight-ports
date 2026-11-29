package com.coui.appcompat.searchview;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f4725a;

    public c(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f4725a = cOUISearchViewAnimate;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4725a;
        if (cOUISearchViewAnimate.Q == 1) {
            cOUISearchViewAnimate.f4635b0 = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4725a;
        if (cOUISearchViewAnimate.Q == 1) {
            cOUISearchViewAnimate.f4654s.setVisibility(0);
        }
        cOUISearchViewAnimate.f4653r.setVisibility(0);
    }
}
