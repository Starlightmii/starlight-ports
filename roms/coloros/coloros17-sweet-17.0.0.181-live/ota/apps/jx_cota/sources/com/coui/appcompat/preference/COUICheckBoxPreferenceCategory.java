package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUICheckBoxPreferenceCategory extends COUIPreferenceCategory {
    public COUICheckBoxPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreferenceCategory, 0, 0);
        typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICheckBoxPreferenceCategory_default_checkbox_state, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
