package s6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f8987b;

    public /* synthetic */ f(g gVar, int i7) {
        this.f8986a = i7;
        this.f8987b = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f8986a) {
            case 1:
                super.onAnimationEnd(animator);
                g gVar = this.f8987b;
                gVar.a();
                c cVar = gVar.f8998k;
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
        switch (this.f8986a) {
            case 0:
                super.onAnimationRepeat(animator);
                g gVar = this.f8987b;
                gVar.f8996h = (gVar.f8996h + 4) % gVar.f8995g.f8980c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
