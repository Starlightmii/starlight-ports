package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f4284a;

    public a(BottomSheetBehavior bottomSheetBehavior) {
        this.f4284a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        BottomSheetBehavior bottomSheetBehavior = this.f4284a;
        if (bottomSheetBehavior.materialShapeDrawable != null) {
            bottomSheetBehavior.materialShapeDrawable.m(fFloatValue);
        }
    }
}
