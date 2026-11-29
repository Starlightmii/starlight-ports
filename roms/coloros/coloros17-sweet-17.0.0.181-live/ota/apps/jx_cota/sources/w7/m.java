package w7;

import android.animation.Animator;
import com.oplus.cota.main.activity.GuideActivity;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GuideActivity f10173c;

    public /* synthetic */ m(o oVar, GuideActivity guideActivity, int i7) {
        this.f10171a = i7;
        this.f10172b = oVar;
        this.f10173c = guideActivity;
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

    private final void f(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f10171a) {
            case 0:
                o oVar = this.f10172b;
                pa.d.b(oVar.f10188o, "initContentExitAnimation.doOnCancel");
                oVar.F = true;
                if (oVar.E) {
                    pa.d.b(oVar.f10188o, "initContentExitAnimation.doOnCancel, finish after transition");
                    oVar.c(this.f10173c);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f10171a) {
            case 0:
                break;
            default:
                o oVar = this.f10172b;
                pa.d.b(oVar.f10188o, "initContentExitAnimation.doOnEnd");
                oVar.F = true;
                if (oVar.E) {
                    pa.d.b(oVar.f10188o, "initContentExitAnimation.doOnEnd, finish after transition");
                    oVar.c(this.f10173c);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i7 = this.f10171a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i7 = this.f10171a;
    }
}
