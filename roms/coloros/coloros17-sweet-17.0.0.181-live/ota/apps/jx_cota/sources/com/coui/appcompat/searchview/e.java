package com.coui.appcompat.searchview;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f3910a;

    public e(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f3910a = cOUISearchViewAnimate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3910a;
        int i7 = cOUISearchViewAnimate.K;
        if (i7 == 0) {
            cOUISearchViewAnimate.f3850l.setAlpha(1.0f - fFloatValue);
        } else if (i7 == 1) {
            float f2 = 1.0f - fFloatValue;
            cOUISearchViewAnimate.f3851m.setAlpha(f2);
            cOUISearchViewAnimate.f3850l.setAlpha(f2);
        }
    }
}
