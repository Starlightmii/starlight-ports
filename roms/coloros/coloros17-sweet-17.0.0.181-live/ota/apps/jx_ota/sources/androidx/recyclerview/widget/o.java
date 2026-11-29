package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2171a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f2172b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f2173e;

    public o(t tVar, w1 w1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f2173e = tVar;
        this.f2172b = w1Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2171a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2171a) {
            case 0:
                this.d.setListener(null);
                this.c.setAlpha(1.0f);
                t tVar = this.f2173e;
                w1 w1Var = this.f2172b;
                tVar.c(w1Var);
                tVar.f2217q.remove(w1Var);
                tVar.i();
                break;
            default:
                this.d.setListener(null);
                t tVar2 = this.f2173e;
                w1 w1Var2 = this.f2172b;
                tVar2.c(w1Var2);
                tVar2.f2215o.remove(w1Var2);
                tVar2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2171a) {
            case 0:
                this.f2173e.getClass();
                break;
            default:
                this.f2173e.getClass();
                break;
        }
    }

    public o(t tVar, w1 w1Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f2173e = tVar;
        this.f2172b = w1Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
