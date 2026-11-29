package f5;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.coui.appcompat.searchview.COUISearchViewAnimate;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f5687b;

    public /* synthetic */ k(COUISearchViewAnimate cOUISearchViewAnimate, int i7) {
        this.f5686a = i7;
        this.f5687b = cOUISearchViewAnimate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f5686a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUISearchViewAnimate cOUISearchViewAnimate = this.f5687b;
                if (cOUISearchViewAnimate.K == 0) {
                    int i7 = (int) (fFloatValue * (cOUISearchViewAnimate.C - cOUISearchViewAnimate.D));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.getLayoutParams();
                    marginLayoutParams.topMargin = (i7 - cOUISearchViewAnimate.B) + marginLayoutParams.topMargin;
                    cOUISearchViewAnimate.requestLayout();
                    cOUISearchViewAnimate.B = i7;
                }
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUISearchViewAnimate cOUISearchViewAnimate2 = this.f5687b;
                if (cOUISearchViewAnimate2.K == 0) {
                    cOUISearchViewAnimate2.f3862x = (int) ((1.0f - fFloatValue2) * (cOUISearchViewAnimate2.getOriginWidth() - cOUISearchViewAnimate2.getShrinkWidth()));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate2.f3849k.getLayoutParams();
                    marginLayoutParams2.setMarginEnd(cOUISearchViewAnimate2.f3862x);
                    cOUISearchViewAnimate2.f3849k.setLayoutParams(marginLayoutParams2);
                }
                break;
        }
    }
}
