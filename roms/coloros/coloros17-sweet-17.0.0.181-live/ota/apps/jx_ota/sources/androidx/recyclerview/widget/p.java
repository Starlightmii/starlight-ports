package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f2177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2178b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f2179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f2180f;

    public p(t tVar, w1 w1Var, int i9, View view, int i10, ViewPropertyAnimator viewPropertyAnimator) {
        this.f2180f = tVar;
        this.f2177a = w1Var;
        this.f2178b = i9;
        this.c = view;
        this.d = i10;
        this.f2179e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i9 = this.f2178b;
        View view = this.c;
        if (i9 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2179e.setListener(null);
        t tVar = this.f2180f;
        w1 w1Var = this.f2177a;
        tVar.c(w1Var);
        tVar.f2216p.remove(w1Var);
        tVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f2180f.getClass();
    }
}
