package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.support.preference.R$attr;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIButtonPreference extends COUIPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUIButtonPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiButtonPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUIButtonPreference;
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButtonPreference, i7, i10);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIButtonPreference_btnText);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIButtonPreference_btnTextSize, 14);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButtonPreference_btnTextColor, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButtonPreference_btnDrawableColor, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
