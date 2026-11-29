package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f1979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1980c;
    public final /* synthetic */ View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f1981e;

    public /* synthetic */ m(p pVar, n nVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i7) {
        this.f1978a = i7;
        this.f1981e = pVar;
        this.f1979b = nVar;
        this.f1980c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1978a) {
            case 0:
                this.f1980c.setListener(null);
                View view = this.d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                n nVar = this.f1979b;
                s1 s1Var = nVar.f1988a;
                p pVar = this.f1981e;
                pVar.c(s1Var);
                pVar.f2018r.remove(nVar.f1988a);
                pVar.i();
                break;
            default:
                this.f1980c.setListener(null);
                View view2 = this.d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                n nVar2 = this.f1979b;
                s1 s1Var2 = nVar2.f1989b;
                p pVar2 = this.f1981e;
                pVar2.c(s1Var2);
                pVar2.f2018r.remove(nVar2.f1989b);
                pVar2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f1978a) {
            case 0:
                s1 s1Var = this.f1979b.f1988a;
                this.f1981e.getClass();
                break;
            default:
                s1 s1Var2 = this.f1979b.f1989b;
                this.f1981e.getClass();
                break;
        }
    }
}
