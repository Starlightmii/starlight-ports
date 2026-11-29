package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.CheckBoxPreference;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUICheckBoxWithDividerPreference extends CheckBoxPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiCheckBoxWithDividerPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUICheckBoxWithDividerPreference;
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreference, i7, i10);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUICheckBoxPreference_couiCheckBoxAssignment);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i7, i10);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        typedArrayObtainStyledAttributes2.recycle();
        context.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }
}
