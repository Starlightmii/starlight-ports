package com.oplus.systemui.plugins.r8;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class N3 implements Animator.AnimatorListener {
    public final /* synthetic */ O3 a;

    public N3(O3 o3) {
        this.a = o3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        O3 o3 = this.a;
        o3.t = Float.MAX_VALUE;
        o3.u = Float.MAX_VALUE;
        o3.f = 15;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
