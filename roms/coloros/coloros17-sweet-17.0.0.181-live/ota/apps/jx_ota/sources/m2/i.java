package m2;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.coui.appcompat.searchview.COUISearchViewAnimate;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f11531b;

    public /* synthetic */ i(COUISearchViewAnimate cOUISearchViewAnimate, int i9) {
        this.f11530a = i9;
        this.f11531b = cOUISearchViewAnimate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f11530a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUISearchViewAnimate cOUISearchViewAnimate = this.f11531b;
                if (cOUISearchViewAnimate.Q == 0) {
                    int i9 = (int) (fFloatValue * (cOUISearchViewAnimate.I - cOUISearchViewAnimate.J));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.getLayoutParams();
                    marginLayoutParams.topMargin = (i9 - cOUISearchViewAnimate.H) + marginLayoutParams.topMargin;
                    cOUISearchViewAnimate.requestLayout();
                    cOUISearchViewAnimate.H = i9;
                }
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUISearchViewAnimate cOUISearchViewAnimate2 = this.f11531b;
                if (cOUISearchViewAnimate2.Q == 0) {
                    cOUISearchViewAnimate2.D = (int) ((1.0f - fFloatValue2) * (cOUISearchViewAnimate2.getOriginWidth() - cOUISearchViewAnimate2.getShrinkWidth()));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate2.f4652p.getLayoutParams();
                    marginLayoutParams2.setMarginEnd(cOUISearchViewAnimate2.D);
                    cOUISearchViewAnimate2.f4652p.setLayoutParams(marginLayoutParams2);
                }
                break;
        }
    }
}
