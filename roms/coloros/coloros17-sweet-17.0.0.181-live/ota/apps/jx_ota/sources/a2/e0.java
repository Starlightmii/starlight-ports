package a2;

import android.animation.ValueAnimator;
import com.coui.appcompat.edittext.COUIInputView;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIInputView f56b;

    public /* synthetic */ e0(COUIInputView cOUIInputView, int i9) {
        this.f55a = i9;
        this.f56b = cOUIInputView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f55a) {
            case 0:
                this.f56b.f3590s.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                this.f56b.f3590s.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
