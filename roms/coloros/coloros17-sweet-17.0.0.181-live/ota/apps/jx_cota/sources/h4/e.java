package h4;

import android.animation.ValueAnimator;
import com.coui.appcompat.button.COUILoadingButton;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUILoadingButton f6194b;

    public /* synthetic */ e(COUILoadingButton cOUILoadingButton, int i7) {
        this.f6193a = i7;
        this.f6194b = cOUILoadingButton;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f6193a) {
            case 0:
                int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILoadingButton cOUILoadingButton = this.f6194b;
                cOUILoadingButton.f3057g0 = iFloatValue;
                cOUILoadingButton.invalidate();
                break;
            case 1:
                int iFloatValue2 = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILoadingButton cOUILoadingButton2 = this.f6194b;
                cOUILoadingButton2.f3058h0 = iFloatValue2;
                cOUILoadingButton2.invalidate();
                break;
            default:
                int iFloatValue3 = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILoadingButton cOUILoadingButton3 = this.f6194b;
                cOUILoadingButton3.f3059i0 = iFloatValue3;
                cOUILoadingButton3.invalidate();
                break;
        }
    }
}
