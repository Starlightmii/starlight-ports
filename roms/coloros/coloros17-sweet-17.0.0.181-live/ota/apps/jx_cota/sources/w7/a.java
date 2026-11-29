package w7;

import android.animation.Animator;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Transition {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10142a;

    private final void a(TransitionValues transitionValues) {
    }

    private final void b(TransitionValues transitionValues) {
    }

    private final void c(TransitionValues transitionValues) {
    }

    private final void d(TransitionValues transitionValues) {
    }

    private final void e(TransitionValues transitionValues) {
    }

    private final void f(TransitionValues transitionValues) {
    }

    private final void g(TransitionValues transitionValues) {
    }

    private final void h(TransitionValues transitionValues) {
    }

    @Override // android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        int i7 = this.f10142a;
    }

    @Override // android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        int i7 = this.f10142a;
    }

    @Override // android.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        switch (this.f10142a) {
            case 0:
                ka.i.e(viewGroup, "p0");
                break;
            case 1:
                ka.i.e(viewGroup, "p0");
                break;
            case 2:
                ka.i.e(viewGroup, "p0");
                break;
            default:
                ka.i.e(viewGroup, "p0");
                break;
        }
        return null;
    }
}
