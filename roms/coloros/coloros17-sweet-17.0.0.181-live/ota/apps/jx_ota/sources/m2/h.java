package m2;

import android.animation.Animator;
import com.coui.appcompat.searchview.COUISearchViewAnimate;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f11529b;

    public /* synthetic */ h(COUISearchViewAnimate cOUISearchViewAnimate, int i9) {
        this.f11528a = i9;
        this.f11529b = cOUISearchViewAnimate;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f11528a) {
            case 0:
                break;
            default:
                String[] strArr = COUISearchViewAnimate.f4629o0;
                this.f11529b.j();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f11528a) {
            case 0:
                break;
            default:
                String[] strArr = COUISearchViewAnimate.f4629o0;
                this.f11529b.j();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i9 = this.f11528a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f11528a) {
            case 0:
                COUISearchViewAnimate cOUISearchViewAnimate = this.f11529b;
                cOUISearchViewAnimate.H = 0;
                cOUISearchViewAnimate.I = cOUISearchViewAnimate.getTop();
                break;
        }
    }
}
