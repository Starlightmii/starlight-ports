package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import androidx.preference.ListPreference;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIListPreference extends ListPreference {
    public COUIListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, R$style.Preference_COUI_COUIWithPopupIcon);
    }

    public COUIListPreference(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet);
        new Point();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i7, i10);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiIfFollowHand, true);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiDialogBlurBackground, false);
        v5.a.a(typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiBlurAnimLevel, 2));
        typedArrayObtainStyledAttributes.recycle();
        this.f1771a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }
}
