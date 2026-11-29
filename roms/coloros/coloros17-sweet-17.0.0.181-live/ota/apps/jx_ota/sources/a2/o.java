package a2;

import android.animation.ValueAnimator;
import com.coui.appcompat.edittext.COUIEditText;

/* JADX INFO: loaded from: classes.dex */
public final class o implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIEditText f105b;

    public /* synthetic */ o(COUIEditText cOUIEditText, int i9) {
        this.f104a = i9;
        this.f105b = cOUIEditText;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f104a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUIEditText cOUIEditText = this.f105b;
                cOUIEditText.f3556g0 = fFloatValue;
                cOUIEditText.invalidate();
                break;
            case 1:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUIEditText cOUIEditText2 = this.f105b;
                cOUIEditText2.f3554f0 = iIntValue;
                cOUIEditText2.invalidate();
                break;
            default:
                this.f105b.f3551e.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
