package s4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f8891b;

    public /* synthetic */ e(f fVar, int i7) {
        this.f8890a = i7;
        this.f8891b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f8890a) {
            case 0:
                super.onAnimationCancel(animator);
                f fVar = this.f8891b;
                fVar.f8900i = false;
                fVar.f8903m.invalidate();
                break;
            default:
                super.onAnimationCancel(animator);
                f fVar2 = this.f8891b;
                fVar2.j = false;
                fVar2.f8903m.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f8890a) {
            case 0:
                f fVar = this.f8891b;
                fVar.f8900i = false;
                fVar.f8903m.invalidate();
                break;
            default:
                f fVar2 = this.f8891b;
                fVar2.j = false;
                fVar2.f8903m.invalidate();
                break;
        }
    }
}
