package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f2184b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f2185e;

    public /* synthetic */ q(t tVar, r rVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i9) {
        this.f2183a = i9;
        this.f2185e = tVar;
        this.f2184b = rVar;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2183a) {
            case 0:
                this.c.setListener(null);
                View view = this.d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                r rVar = this.f2184b;
                w1 w1Var = rVar.f2191a;
                t tVar = this.f2185e;
                tVar.c(w1Var);
                tVar.f2218r.remove(rVar.f2191a);
                tVar.i();
                break;
            default:
                this.c.setListener(null);
                View view2 = this.d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                r rVar2 = this.f2184b;
                w1 w1Var2 = rVar2.f2192b;
                t tVar2 = this.f2185e;
                tVar2.c(w1Var2);
                tVar2.f2218r.remove(rVar2.f2192b);
                tVar2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2183a) {
            case 0:
                w1 w1Var = this.f2184b.f2191a;
                this.f2185e.getClass();
                break;
            default:
                w1 w1Var2 = this.f2184b.f2192b;
                this.f2185e.getClass();
                break;
        }
    }
}
