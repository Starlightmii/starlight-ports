package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class Bq extends AnimatorListenerAdapter implements InterfaceC0355lo {
    public final View a;
    public final int b;
    public final ViewGroup c;
    public boolean e;
    public boolean f = false;
    public final boolean d = true;

    public Bq(int i, View view) {
        this.a = view;
        this.b = i;
        this.c = (ViewGroup) view.getParent();
        g(true);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void a(AbstractC0383mo abstractC0383mo) {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void b() {
        g(false);
        if (this.f) {
            return;
        }
        W5 w5 = AbstractC0636vq.a;
        this.a.setTransitionVisibility(this.b);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void c() {
        g(true);
        if (this.f) {
            return;
        }
        W5 w5 = AbstractC0636vq.a;
        this.a.setTransitionVisibility(0);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void d(AbstractC0383mo abstractC0383mo) {
        abstractC0383mo.y(this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void e(AbstractC0383mo abstractC0383mo) {
    }

    public final void g(boolean z) {
        ViewGroup viewGroup;
        if (!this.d || this.e == z || (viewGroup = this.c) == null) {
            return;
        }
        this.e = z;
        AbstractC0134dq.b(viewGroup, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f) {
            W5 w5 = AbstractC0636vq.a;
            this.a.setTransitionVisibility(this.b);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            W5 w5 = AbstractC0636vq.a;
            this.a.setTransitionVisibility(0);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        if (!this.f) {
            W5 w5 = AbstractC0636vq.a;
            this.a.setTransitionVisibility(this.b);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }
}
