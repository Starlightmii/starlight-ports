package w2;

import android.animation.ValueAnimator;
import com.coui.appcompat.textview.COUIAutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIAutoCompleteTextView f13520b;

    public /* synthetic */ a(COUIAutoCompleteTextView cOUIAutoCompleteTextView, int i9) {
        this.f13519a = i9;
        this.f13520b = cOUIAutoCompleteTextView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f13519a) {
            case 0:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUIAutoCompleteTextView cOUIAutoCompleteTextView = this.f13520b;
                cOUIAutoCompleteTextView.P = iIntValue;
                cOUIAutoCompleteTextView.invalidate();
                break;
            case 1:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUIAutoCompleteTextView cOUIAutoCompleteTextView2 = this.f13520b;
                cOUIAutoCompleteTextView2.O = iIntValue2;
                cOUIAutoCompleteTextView2.invalidate();
                break;
            default:
                this.f13520b.f4765e.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
