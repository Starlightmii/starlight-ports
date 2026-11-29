package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.p;
import androidx.transition.w;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class TextScale extends p {
    private static final String PROPNAME_SCALE = "android:textscale:scale";

    private void captureValues(w wVar) {
        View view = wVar.f2330b;
        if (view instanceof TextView) {
            wVar.f2329a.put(PROPNAME_SCALE, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.p
    public void captureEndValues(w wVar) {
        captureValues(wVar);
    }

    @Override // androidx.transition.p
    public void captureStartValues(w wVar) {
        captureValues(wVar);
    }

    @Override // androidx.transition.p
    public Animator createAnimator(ViewGroup viewGroup, w wVar, w wVar2) {
        if (wVar == null || wVar2 == null || !(wVar.f2330b instanceof TextView)) {
            return null;
        }
        View view = wVar2.f2330b;
        if (!(view instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) view;
        HashMap map = wVar.f2329a;
        HashMap map2 = wVar2.f2329a;
        float fFloatValue = map.get(PROPNAME_SCALE) != null ? ((Float) map.get(PROPNAME_SCALE)).floatValue() : 1.0f;
        float fFloatValue2 = map2.get(PROPNAME_SCALE) != null ? ((Float) map2.get(PROPNAME_SCALE)).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.TextScale.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(fFloatValue3);
                textView.setScaleY(fFloatValue3);
            }
        });
        return valueAnimatorOfFloat;
    }
}
