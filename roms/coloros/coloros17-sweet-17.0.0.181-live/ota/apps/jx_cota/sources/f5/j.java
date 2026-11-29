package f5;

import android.animation.Animator;
import com.coui.appcompat.searchview.COUISearchViewAnimate;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f5685b;

    public /* synthetic */ j(COUISearchViewAnimate cOUISearchViewAnimate, int i7) {
        this.f5684a = i7;
        this.f5685b = cOUISearchViewAnimate;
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
        switch (this.f5684a) {
            case 0:
                break;
            default:
                String[] strArr = COUISearchViewAnimate.f3828i0;
                this.f5685b.j();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5684a) {
            case 0:
                break;
            default:
                String[] strArr = COUISearchViewAnimate.f3828i0;
                this.f5685b.j();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i7 = this.f5684a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f5684a) {
            case 0:
                COUISearchViewAnimate cOUISearchViewAnimate = this.f5685b;
                cOUISearchViewAnimate.B = 0;
                cOUISearchViewAnimate.C = cOUISearchViewAnimate.getTop();
                break;
        }
    }
}
