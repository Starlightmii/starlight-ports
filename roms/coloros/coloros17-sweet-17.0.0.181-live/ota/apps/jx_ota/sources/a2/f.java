package a2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f58b;

    public /* synthetic */ f(g gVar, int i9) {
        this.f57a = i9;
        this.f58b = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f57a) {
            case 0:
                super.onAnimationCancel(animator);
                g gVar = this.f58b;
                gVar.f66i = false;
                gVar.f70m.invalidate();
                break;
            default:
                super.onAnimationCancel(animator);
                g gVar2 = this.f58b;
                gVar2.f67j = false;
                gVar2.f70m.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f57a) {
            case 0:
                g gVar = this.f58b;
                gVar.f66i = false;
                gVar.f70m.invalidate();
                break;
            default:
                g gVar2 = this.f58b;
                gVar2.f67j = false;
                gVar2.f70m.invalidate();
                break;
        }
    }
}
