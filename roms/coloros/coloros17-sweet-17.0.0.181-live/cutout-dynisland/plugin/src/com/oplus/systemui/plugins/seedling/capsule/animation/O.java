package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;

/* JADX INFO: loaded from: classes2.dex */
public final class O implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ P b;

    public /* synthetic */ O(P p, int i) {
        this.a = i;
        this.b = p;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.common.util.o.t("Capsule", "WidthChangeAnimatorFragment", "getPlayAnimator: doOnCancel");
                this.b.e.setCapsuleWidthChanged(false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 1:
                com.oplus.systemui.plugins.common.util.o.t("Capsule", "WidthChangeAnimatorFragment", "getPlayAnimator: doOnEnd");
                P p = this.b;
                CapsuleView capsuleView = p.e;
                CapsuleContainer capsuleContainer = p.d;
                capsuleContainer.getLeftMoon().setTranslationX(0.0f);
                capsuleContainer.getRightMoon().setTranslationX(0.0f);
                int measuredWidth = capsuleView.getMeasuredWidth();
                CapsuleView capsuleView2 = p.e;
                capsuleView2.setCapsuleDrawableWidth(measuredWidth);
                capsuleView2.setCapsuleWidthChanged(false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.t("Capsule", "WidthChangeAnimatorFragment", "getPlayAnimator: doOnStart");
                this.b.e.setCapsuleWidthChanged(true);
                break;
        }
    }
}
