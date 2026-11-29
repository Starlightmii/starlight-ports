package a2;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class t implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f109b;

    public /* synthetic */ t(w wVar, int i9) {
        this.f108a = i9;
        this.f109b = wVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f108a) {
            case 0:
                this.f109b.f128p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 1:
                w wVar = this.f109b;
                if (wVar.f127o) {
                    wVar.f129q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                }
                wVar.f115a.invalidate();
                break;
            default:
                w wVar2 = this.f109b;
                if (wVar2.f127o) {
                    wVar2.f130r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                }
                break;
        }
    }
}
