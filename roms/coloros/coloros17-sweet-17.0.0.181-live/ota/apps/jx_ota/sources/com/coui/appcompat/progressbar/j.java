package com.coui.appcompat.progressbar;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIInstallLoadProgress f4497b;

    public /* synthetic */ j(COUIInstallLoadProgress cOUIInstallLoadProgress, int i9) {
        this.f4496a = i9;
        this.f4497b = cOUIInstallLoadProgress;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f4496a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue("brightnessHolder")).floatValue();
                COUIInstallLoadProgress cOUIInstallLoadProgress = this.f4497b;
                cOUIInstallLoadProgress.f4420q0 = fFloatValue;
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("narrowHolderX")).floatValue();
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue("narrowHolderY")).floatValue();
                float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue("narrowHolderFont")).floatValue();
                if (fFloatValue2 < cOUIInstallLoadProgress.getMeasuredWidth() * 0.005f && fFloatValue3 < cOUIInstallLoadProgress.getMeasuredHeight() * 0.005f) {
                    fFloatValue2 = cOUIInstallLoadProgress.getMeasuredWidth() * 0.005f;
                    fFloatValue3 = cOUIInstallLoadProgress.getMeasuredHeight() * 0.005f;
                }
                cOUIInstallLoadProgress.w0 = (int) (((double) fFloatValue2) + 0.5d);
                cOUIInstallLoadProgress.v0 = (int) (((double) fFloatValue3) + 0.5d);
                cOUIInstallLoadProgress.f4422x0 = fFloatValue4;
                cOUIInstallLoadProgress.l();
                cOUIInstallLoadProgress.invalidate();
                break;
            case 1:
                float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue("circleRadiusHolder")).floatValue();
                COUIInstallLoadProgress cOUIInstallLoadProgress2 = this.f4497b;
                cOUIInstallLoadProgress2.O = fFloatValue5;
                cOUIInstallLoadProgress2.f4420q0 = ((Float) valueAnimator.getAnimatedValue("circleBrightnessHolder")).floatValue();
                cOUIInstallLoadProgress2.invalidate();
                break;
            case 2:
                float fFloatValue6 = ((Float) valueAnimator.getAnimatedValue("brightnessHolder")).floatValue();
                COUIInstallLoadProgress cOUIInstallLoadProgress3 = this.f4497b;
                cOUIInstallLoadProgress3.f4420q0 = fFloatValue6;
                float fFloatValue7 = ((Float) valueAnimator.getAnimatedValue("narrowHolderX")).floatValue();
                float fFloatValue8 = ((Float) valueAnimator.getAnimatedValue("narrowHolderY")).floatValue();
                cOUIInstallLoadProgress3.f4422x0 = ((Float) valueAnimator.getAnimatedValue("narrowHolderFont")).floatValue();
                cOUIInstallLoadProgress3.w0 = (int) (((double) fFloatValue7) + 0.5d);
                cOUIInstallLoadProgress3.v0 = (int) (((double) fFloatValue8) + 0.5d);
                cOUIInstallLoadProgress3.l();
                cOUIInstallLoadProgress3.invalidate();
                break;
            default:
                float fFloatValue9 = ((Float) valueAnimator.getAnimatedValue("circleRadiusHolder")).floatValue();
                COUIInstallLoadProgress cOUIInstallLoadProgress4 = this.f4497b;
                cOUIInstallLoadProgress4.O = fFloatValue9;
                cOUIInstallLoadProgress4.f4420q0 = ((Float) valueAnimator.getAnimatedValue("circleBrightnessHolder")).floatValue();
                cOUIInstallLoadProgress4.P = ((Integer) valueAnimator.getAnimatedValue("circleInAlphaHolder")).intValue();
                cOUIInstallLoadProgress4.Q = ((Integer) valueAnimator.getAnimatedValue("circleOutAlphaHolder")).intValue();
                cOUIInstallLoadProgress4.invalidate();
                break;
        }
    }
}
