package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.support.preference.R$attr;
import com.support.preference.R$style;
import com.support.preference.R$styleable;
import o5.d;

/* JADX INFO: loaded from: classes.dex */
public class COUIStepperPreference extends COUIPreference implements d {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUIStepperPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiStepperPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUIStepperPreference;
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIStepperPreference, i7, i10);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMaximum, 9999);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMinimum, -999);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiDefStep, 0);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiUnit, 1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i7) {
        return Integer.valueOf(typedArray.getInt(i7, 0));
    }
}
