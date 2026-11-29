package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import androidx.preference.EditTextPreference;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIEditTextPreference extends EditTextPreference {
    public COUIEditTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Point();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, 0, R$style.Preference_COUI_COUIWithPopupIcon);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiDialogBlurBackground, false);
        v5.a.a(typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiBlurAnimLevel, 2));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.couiEditTextPreference, 0, 0);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.couiEditTextPreference_couiSupportEmptyInput, false);
        typedArrayObtainStyledAttributes2.recycle();
        this.f1771a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }
}
