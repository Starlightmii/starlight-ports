package s4;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f8939b;

    public /* synthetic */ q(s sVar, int i7) {
        this.f8938a = i7;
        this.f8939b = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f8938a) {
            case 0:
                this.f8939b.f8957p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 1:
                s sVar = this.f8939b;
                if (sVar.f8956o) {
                    sVar.f8958q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                }
                sVar.f8944a.invalidate();
                break;
            default:
                s sVar2 = this.f8939b;
                if (sVar2.f8956o) {
                    sVar2.f8959r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                }
                break;
        }
    }
}
