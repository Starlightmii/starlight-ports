package s4;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f8889b;

    public /* synthetic */ d(f fVar, int i7) {
        this.f8888a = i7;
        this.f8889b = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f8888a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue("alphaHolder")).floatValue();
                f fVar = this.f8889b;
                fVar.f8897f = fFloatValue;
                fVar.f8898g = ((Float) valueAnimator.getAnimatedValue("scaleHolder")).floatValue();
                fVar.f8903m.invalidate();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f fVar2 = this.f8889b;
                fVar2.f8899h = fFloatValue2;
                fVar2.f8903m.invalidate();
                break;
        }
    }
}
