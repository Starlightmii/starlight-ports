package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.CheckBoxPreference;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class COUICheckBoxPreference extends CheckBoxPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUICheckBoxPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiCheckBoxPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUICheckBoxPreference;
        super(context, attributeSet, i7, i10);
        context.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i7, i10);
        i.d(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreference, i7, i10);
        i.d(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes2.getText(R$styleable.COUICheckBoxPreference_couiCheckBoxAssignment);
        typedArrayObtainStyledAttributes2.recycle();
    }
}
