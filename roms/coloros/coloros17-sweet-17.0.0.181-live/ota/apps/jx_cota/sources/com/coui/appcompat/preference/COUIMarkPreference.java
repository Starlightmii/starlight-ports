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
public class COUIMarkPreference extends CheckBoxPreference {
    public COUIMarkPreference(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMarkPreference, i7, i10);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIMarkPreference_couiMarkStyle, 0);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIMarkPreference_couiMarkAssignment);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i7, i10);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_couiShowDivider, true);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        typedArrayObtainStyledAttributes2.getInt(R$styleable.COUIPreference_couiIconStyle, 1);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_hasBorder, false);
        typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIPreference_preference_icon_radius, 14);
        typedArrayObtainStyledAttributes2.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        typedArrayObtainStyledAttributes2.recycle();
        context.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        if (this.f1783h && this.f1784i) {
            return;
        }
        this.f1783h = true;
        this.f1784i = true;
    }

    public COUIMarkPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiMarkPreferenceStyle, R$style.Preference_COUI_COUIMarkPreference);
    }
}
