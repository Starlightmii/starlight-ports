package o6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import u5.d;
import u5.e;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f12016b;

    public /* synthetic */ c(e eVar, int i9) {
        this.f12015a = i9;
        this.f12016b = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f12015a) {
            case 0:
                e eVar = this.f12016b;
                d revealInfo = eVar.getRevealInfo();
                revealInfo.c = Float.MAX_VALUE;
                eVar.setRevealInfo(revealInfo);
                break;
            default:
                this.f12016b.d();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f12015a) {
            case 1:
                this.f12016b.f();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
