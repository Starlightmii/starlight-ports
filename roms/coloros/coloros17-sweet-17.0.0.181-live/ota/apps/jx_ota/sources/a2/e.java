package a2;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f54b;

    public /* synthetic */ e(g gVar, int i9) {
        this.f53a = i9;
        this.f54b = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f53a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue("alphaHolder")).floatValue();
                g gVar = this.f54b;
                gVar.f63f = fFloatValue;
                gVar.f64g = ((Float) valueAnimator.getAnimatedValue("scaleHolder")).floatValue();
                gVar.f70m.invalidate();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g gVar2 = this.f54b;
                gVar2.f65h = fFloatValue2;
                gVar2.f70m.invalidate();
                break;
        }
    }
}
