package com.coui.appcompat.searchview;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f4724a;

    public b(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f4724a = cOUISearchViewAnimate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4724a;
        int i9 = cOUISearchViewAnimate.Q;
        if (i9 == 0) {
            cOUISearchViewAnimate.f4653r.setAlpha(fFloatValue);
        } else if (i9 == 1) {
            cOUISearchViewAnimate.f4654s.setAlpha(fFloatValue);
            cOUISearchViewAnimate.f4653r.setAlpha(fFloatValue);
        }
    }
}
