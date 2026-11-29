package z5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f13758b;
    public float c;
    public final /* synthetic */ q d;

    public n(q qVar) {
        this.d = qVar;
    }

    public abstract float a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f3 = (int) this.c;
        i6.h hVar = this.d.f13760b;
        if (hVar != null) {
            hVar.l(f3);
        }
        this.f13757a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z10 = this.f13757a;
        q qVar = this.d;
        if (!z10) {
            i6.h hVar = qVar.f13760b;
            this.f13758b = hVar == null ? 0.0f : hVar.f9808a.f9802m;
            this.c = a();
            this.f13757a = true;
        }
        float f3 = this.f13758b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.c - f3)) + f3);
        i6.h hVar2 = qVar.f13760b;
        if (hVar2 != null) {
            hVar2.l(animatedFraction);
        }
    }
}
