package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f1971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1973c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f1975f;

    public l(p pVar, s1 s1Var, int i7, View view, int i10, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1975f = pVar;
        this.f1971a = s1Var;
        this.f1972b = i7;
        this.f1973c = view;
        this.d = i10;
        this.f1974e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i7 = this.f1972b;
        View view = this.f1973c;
        if (i7 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1974e.setListener(null);
        p pVar = this.f1975f;
        s1 s1Var = this.f1971a;
        pVar.c(s1Var);
        pVar.f2016p.remove(s1Var);
        pVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f1975f.getClass();
    }
}
