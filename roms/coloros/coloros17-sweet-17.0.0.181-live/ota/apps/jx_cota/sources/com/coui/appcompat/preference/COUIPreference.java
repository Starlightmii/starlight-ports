package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import androidx.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIPreference extends Preference {
    public COUIPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.preferenceStyle, 0);
    }

    public COUIPreference(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        context.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i7, i10);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiShowDivider, true);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_assign_icon);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiClickStyle, 0);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiIconStyle, 1);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_hasBorder, false);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIPreference_preference_icon_radius, 14);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_iconRedDotMode, 0);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_endRedDotMode, 0);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_assignRedDotMode, 0);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_endRedDotNum, 0);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiSetDefaultColor, false)) {
            typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIPreference_titleTextColor);
            typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIPreference_couiSummaryColor);
        }
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiIsCustomIcon, false);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiSummaryLineLimit, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
