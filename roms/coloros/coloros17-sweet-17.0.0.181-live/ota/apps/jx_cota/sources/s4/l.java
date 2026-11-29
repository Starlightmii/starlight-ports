package s4;

import android.animation.ValueAnimator;
import com.coui.appcompat.edittext.COUIEditText;

/* JADX INFO: loaded from: classes.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIEditText f8935b;

    public /* synthetic */ l(COUIEditText cOUIEditText, int i7) {
        this.f8934a = i7;
        this.f8935b = cOUIEditText;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f8934a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUIEditText cOUIEditText = this.f8935b;
                cOUIEditText.f3241a0 = fFloatValue;
                cOUIEditText.invalidate();
                break;
            case 1:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUIEditText cOUIEditText2 = this.f8935b;
                cOUIEditText2.W = iIntValue;
                cOUIEditText2.invalidate();
                break;
            default:
                this.f8935b.f3244e.i(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
