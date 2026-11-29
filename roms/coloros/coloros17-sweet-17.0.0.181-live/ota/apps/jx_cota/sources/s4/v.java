package s4;

import android.animation.ValueAnimator;
import com.coui.appcompat.edittext.COUIInputView;

/* JADX INFO: loaded from: classes.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIInputView f8966b;

    public /* synthetic */ v(COUIInputView cOUIInputView, int i7) {
        this.f8965a = i7;
        this.f8966b = cOUIInputView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f8965a) {
            case 0:
                this.f8966b.f3289m.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                this.f8966b.f3289m.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
