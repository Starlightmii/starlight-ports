package s6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f9031b;

    public /* synthetic */ p(q qVar, int i7) {
        this.f9030a = i7;
        this.f9031b = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f9030a) {
            case 1:
                super.onAnimationEnd(animator);
                q qVar = this.f9031b;
                qVar.a();
                c cVar = qVar.f9040k;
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
        switch (this.f9030a) {
            case 0:
                super.onAnimationRepeat(animator);
                q qVar = this.f9031b;
                qVar.f9038h = (qVar.f9038h + 1) % qVar.f9037g.f8980c.length;
                qVar.f9039i = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
