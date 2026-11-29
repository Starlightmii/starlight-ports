package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.support.preference.R$attr;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUISlideSelectPreference extends COUIPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUISlideSelectPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiSlideSelectPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUISelectPreference;
        super(context, attributeSet, i7, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISlideSelectPreference, i7, i10);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUISlideSelectPreference_coui_select_status1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
