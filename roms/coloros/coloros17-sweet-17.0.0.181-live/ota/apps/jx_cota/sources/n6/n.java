package n6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7288c;
    public final /* synthetic */ q d;

    public n(q qVar) {
        this.d = qVar;
    }

    public abstract float a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f2 = (int) this.f7288c;
        w6.h hVar = this.d.f7290b;
        if (hVar != null) {
            hVar.k(f2);
        }
        this.f7286a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z10 = this.f7286a;
        q qVar = this.d;
        if (!z10) {
            w6.h hVar = qVar.f7290b;
            this.f7287b = hVar == null ? 0.0f : hVar.f10065a.f10058m;
            this.f7288c = a();
            this.f7286a = true;
        }
        float f2 = this.f7287b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f7288c - f2)) + f2);
        w6.h hVar2 = qVar.f7290b;
        if (hVar2 != null) {
            hVar2.k(animatedFraction);
        }
    }
}
