package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1963a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1 f1964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1965c;
    public final /* synthetic */ ViewPropertyAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f1966e;

    public k(p pVar, s1 s1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1966e = pVar;
        this.f1964b = s1Var;
        this.d = viewPropertyAnimator;
        this.f1965c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f1963a) {
            case 1:
                this.f1965c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1963a) {
            case 0:
                this.d.setListener(null);
                this.f1965c.setAlpha(1.0f);
                p pVar = this.f1966e;
                s1 s1Var = this.f1964b;
                pVar.c(s1Var);
                pVar.f2017q.remove(s1Var);
                pVar.i();
                break;
            default:
                this.d.setListener(null);
                p pVar2 = this.f1966e;
                s1 s1Var2 = this.f1964b;
                pVar2.c(s1Var2);
                pVar2.f2015o.remove(s1Var2);
                pVar2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f1963a) {
            case 0:
                this.f1966e.getClass();
                break;
            default:
                this.f1966e.getClass();
                break;
        }
    }

    public k(p pVar, s1 s1Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1966e = pVar;
        this.f1964b = s1Var;
        this.f1965c = view;
        this.d = viewPropertyAnimator;
    }
}
