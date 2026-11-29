package c7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i6.e f2716b;

    public /* synthetic */ e(i6.e eVar, int i7) {
        this.f2715a = i7;
        this.f2716b = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2715a) {
            case 0:
                i6.e eVar = this.f2716b;
                i6.d revealInfo = eVar.getRevealInfo();
                revealInfo.f6388c = Float.MAX_VALUE;
                eVar.setRevealInfo(revealInfo);
                break;
            default:
                this.f2716b.d();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2715a) {
            case 1:
                this.f2716b.f();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
