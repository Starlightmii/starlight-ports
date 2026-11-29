package com.coui.appcompat.searchview;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f3907a;

    public b(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f3907a = cOUISearchViewAnimate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3907a;
        int i7 = cOUISearchViewAnimate.K;
        if (i7 == 0) {
            cOUISearchViewAnimate.f3850l.setAlpha(fFloatValue);
        } else if (i7 == 1) {
            cOUISearchViewAnimate.f3851m.setAlpha(fFloatValue);
            cOUISearchViewAnimate.f3850l.setAlpha(fFloatValue);
        }
    }
}
