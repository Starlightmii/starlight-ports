package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.g3;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends AnimatorListenerAdapter implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2290b;
    public final ViewGroup c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2292f = false;
    public final boolean d = true;

    public c0(View view, int i9) {
        this.f2289a = view;
        this.f2290b = i9;
        this.c = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // androidx.transition.o
    public final void a() {
    }

    @Override // androidx.transition.o
    public final void b() {
        f(false);
    }

    @Override // androidx.transition.o
    public final void c() {
        f(true);
    }

    @Override // androidx.transition.o
    public final void d() {
    }

    @Override // androidx.transition.o
    public final void e(p pVar) {
        if (!this.f2292f) {
            g3 g3Var = y.f2333a;
            this.f2289a.setTransitionVisibility(this.f2290b);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        pVar.removeListener(this);
    }

    public final void f(boolean z10) {
        ViewGroup viewGroup;
        if (!this.d || this.f2291e == z10 || (viewGroup = this.c) == null) {
            return;
        }
        this.f2291e = z10;
        viewGroup.suppressLayout(z10);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2292f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f2292f) {
            g3 g3Var = y.f2333a;
            this.f2289a.setTransitionVisibility(this.f2290b);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f2292f) {
            return;
        }
        g3 g3Var = y.f2333a;
        this.f2289a.setTransitionVisibility(this.f2290b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f2292f) {
            return;
        }
        g3 g3Var = y.f2333a;
        this.f2289a.setTransitionVisibility(0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
