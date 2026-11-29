package w7;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10170b;

    public /* synthetic */ l(o oVar, int i7) {
        this.f10169a = i7;
        this.f10170b = oVar;
    }

    private final void A(Animator animator) {
    }

    private final void B(Animator animator) {
    }

    private final void C(Animator animator) {
    }

    private final void D(Animator animator) {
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

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }

    private final void p(Animator animator) {
    }

    private final void q(Animator animator) {
    }

    private final void r(Animator animator) {
    }

    private final void s(Animator animator) {
    }

    private final void t(Animator animator) {
    }

    private final void u(Animator animator) {
    }

    private final void v(Animator animator) {
    }

    private final void w(Animator animator) {
    }

    private final void x(Animator animator) {
    }

    private final void y(Animator animator) {
    }

    private final void z(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f10169a) {
            case 0:
                o oVar = this.f10170b;
                pa.d.b(oVar.f10188o, "initContentEnterAnimation.doOnCancel");
                oVar.F = true;
                break;
            case 4:
                o oVar2 = this.f10170b;
                pa.d.b(oVar2.f10188o, "initContentReenterAnimation.doOnCancel");
                oVar2.F = true;
                break;
            case 7:
                o oVar3 = this.f10170b;
                pa.d.b(oVar3.f10188o, "initContentReturnAnimation.doOnCancel");
                oVar3.F = true;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f10169a) {
            case 1:
                o oVar = this.f10170b;
                pa.d.b(oVar.f10188o, "initContentEnterAnimation.doOnEnd");
                oVar.F = true;
                break;
            case 5:
                o oVar2 = this.f10170b;
                pa.d.b(oVar2.f10188o, "initContentReenterAnimation.doOnEnd");
                oVar2.F = true;
                break;
            case 8:
                o oVar3 = this.f10170b;
                pa.d.b(oVar3.f10188o, "initContentReturnAnimation.doOnEnd");
                oVar3.F = true;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i7 = this.f10169a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f10169a) {
            case 0:
            case 1:
                break;
            case 2:
                o oVar = this.f10170b;
                pa.d.b(oVar.f10188o, "initContentEnterAnimation.doOnStart");
                oVar.F = false;
                break;
            case 3:
                o oVar2 = this.f10170b;
                pa.d.b(oVar2.f10188o, "initContentExitAnimation.doOnStart");
                oVar2.F = false;
                break;
            case 4:
            case 5:
                break;
            case 6:
                o oVar3 = this.f10170b;
                pa.d.b(oVar3.f10188o, "initContentReenterAnimation.doOnStart");
                oVar3.F = false;
                break;
            case 7:
            case 8:
                break;
            default:
                o oVar4 = this.f10170b;
                pa.d.b(oVar4.f10188o, "initContentReturnAnimation.doOnStart");
                oVar4.F = false;
                break;
        }
    }
}
