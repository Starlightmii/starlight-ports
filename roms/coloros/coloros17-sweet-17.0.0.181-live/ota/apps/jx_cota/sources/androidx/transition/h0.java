package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.f3;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends AnimatorListenerAdapter implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f2182c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2184f = false;
    public final boolean d = true;

    public h0(View view, int i7) {
        this.f2180a = view;
        this.f2181b = i7;
        this.f2182c = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // androidx.transition.t
    public final void a() {
        f(false);
    }

    @Override // androidx.transition.t
    public final void b(u uVar) {
    }

    @Override // androidx.transition.t
    public final void c() {
        f(true);
    }

    @Override // androidx.transition.t
    public final void d() {
    }

    @Override // androidx.transition.t
    public final void e(u uVar) {
        if (!this.f2184f) {
            f3 f3Var = d0.f2160a;
            this.f2180a.setTransitionVisibility(this.f2181b);
            ViewGroup viewGroup = this.f2182c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        uVar.removeListener(this);
    }

    public final void f(boolean z10) {
        ViewGroup viewGroup;
        if (!this.d || this.f2183e == z10 || (viewGroup = this.f2182c) == null) {
            return;
        }
        this.f2183e = z10;
        viewGroup.suppressLayout(z10);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2184f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f2184f) {
            f3 f3Var = d0.f2160a;
            this.f2180a.setTransitionVisibility(this.f2181b);
            ViewGroup viewGroup = this.f2182c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f2184f) {
            return;
        }
        f3 f3Var = d0.f2160a;
        this.f2180a.setTransitionVisibility(this.f2181b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f2184f) {
            return;
        }
        f3 f3Var = d0.f2160a;
        this.f2180a.setTransitionVisibility(0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
