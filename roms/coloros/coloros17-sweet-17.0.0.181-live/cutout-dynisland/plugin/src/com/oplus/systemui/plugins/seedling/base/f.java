package com.oplus.systemui.plugins.seedling.base;

import android.animation.Animator;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Animator.AnimatorListener {
    public final /* synthetic */ ViewGroupOverlay a;
    public final /* synthetic */ GradientDrawable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewOverlay d;
    public final /* synthetic */ ViewGroupOverlay e;
    public final /* synthetic */ GradientDrawable f;

    public f(ViewGroupOverlay viewGroupOverlay, GradientDrawable gradientDrawable, boolean z, ViewOverlay viewOverlay, ViewGroupOverlay viewGroupOverlay2, GradientDrawable gradientDrawable2) {
        this.a = viewGroupOverlay;
        this.b = gradientDrawable;
        this.c = z;
        this.d = viewOverlay;
        this.e = viewGroupOverlay2;
        this.f = gradientDrawable2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewOverlay viewOverlay;
        Log.d("TransitionAnimator", "Window background layer ended");
        ViewGroupOverlay viewGroupOverlay = this.a;
        GradientDrawable gradientDrawable = this.b;
        viewGroupOverlay.remove(gradientDrawable);
        if (!this.c || (viewOverlay = this.d) == null) {
            return;
        }
        viewOverlay.remove(gradientDrawable);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Log.d("TransitionAnimator", "Window background layer started.");
        this.e.add(this.f);
    }
}
