package com.coui.appcompat.searchview;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f4727a;

    public e(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f4727a = cOUISearchViewAnimate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4727a;
        int i9 = cOUISearchViewAnimate.Q;
        if (i9 == 0) {
            cOUISearchViewAnimate.f4653r.setAlpha(1.0f - fFloatValue);
        } else if (i9 == 1) {
            float f3 = 1.0f - fFloatValue;
            cOUISearchViewAnimate.f4654s.setAlpha(f3);
            cOUISearchViewAnimate.f4653r.setAlpha(f3);
        }
    }
}
