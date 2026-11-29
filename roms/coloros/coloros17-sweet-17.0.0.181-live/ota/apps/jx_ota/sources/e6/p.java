package e6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f8690b;

    public /* synthetic */ p(q qVar, int i9) {
        this.f8689a = i9;
        this.f8690b = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f8689a) {
            case 1:
                super.onAnimationEnd(animator);
                q qVar = this.f8690b;
                qVar.a();
                c cVar = qVar.f8700k;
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
        switch (this.f8689a) {
            case 0:
                super.onAnimationRepeat(animator);
                q qVar = this.f8690b;
                qVar.f8697h = (qVar.f8697h + 1) % qVar.f8696g.c.length;
                qVar.f8698i = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
