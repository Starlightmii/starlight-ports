package e6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f8645b;

    public /* synthetic */ f(g gVar, int i9) {
        this.f8644a = i9;
        this.f8645b = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f8644a) {
            case 1:
                super.onAnimationEnd(animator);
                g gVar = this.f8645b;
                gVar.a();
                c cVar = gVar.f8657k;
                if (cVar != null) {
                    cVar.a();
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f8644a) {
            case 0:
                super.onAnimationRepeat(animator);
                g gVar = this.f8645b;
                gVar.f8654h = (gVar.f8654h + 4) % gVar.f8653g.c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
