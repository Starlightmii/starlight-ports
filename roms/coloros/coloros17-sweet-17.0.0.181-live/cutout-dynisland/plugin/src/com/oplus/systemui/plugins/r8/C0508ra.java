package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.systemui.plugins.R;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0508ra extends AnimatorListenerAdapter implements InterfaceC0355lo {
    public final View a;
    public boolean b = false;

    public C0508ra(View view) {
        this.a = view;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void a(AbstractC0383mo abstractC0383mo) {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void b() {
        float transitionAlpha;
        View view = this.a;
        if (view.getVisibility() == 0) {
            W5 w5 = AbstractC0636vq.a;
            transitionAlpha = view.getTransitionAlpha();
        } else {
            transitionAlpha = 0.0f;
        }
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(transitionAlpha));
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void c() {
        this.a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void d(AbstractC0383mo abstractC0383mo) {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void e(AbstractC0383mo abstractC0383mo) {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void f(AbstractC0383mo abstractC0383mo) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        W5 w5 = AbstractC0636vq.a;
        this.a.setTransitionAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.b;
        View view = this.a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        W5 w5 = AbstractC0636vq.a;
        view.setTransitionAlpha(1.0f);
    }
}
