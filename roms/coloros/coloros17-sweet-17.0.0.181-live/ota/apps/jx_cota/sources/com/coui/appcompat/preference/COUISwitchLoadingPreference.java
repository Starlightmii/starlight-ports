package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.SwitchPreferenceCompat;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUISwitchLoadingPreference extends SwitchPreferenceCompat {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUISwitchLoadingPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiSwitchLoadPreferenceStyle;
        super(context, attributeSet, i7, R$style.Preference_COUI_SwitchPreference_Loading);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i7, 0);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        context.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }
}
