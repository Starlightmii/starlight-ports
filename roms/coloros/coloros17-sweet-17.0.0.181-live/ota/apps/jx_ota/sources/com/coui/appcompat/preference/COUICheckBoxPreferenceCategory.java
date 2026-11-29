package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.c0;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUICheckBoxPreferenceCategory extends COUIPreferenceCategory {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int f4160u0;

    public COUICheckBoxPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4160u0 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreferenceCategory, 0, 0);
        this.f4160u0 = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICheckBoxPreferenceCategory_default_checkbox_state, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceCategory, androidx.preference.PreferenceCategory, androidx.preference.Preference
    public final void r(c0 c0Var) {
        this.f4252c0 = R$layout.coui_preference_category_widget_layout_checkbox;
        super.r(c0Var);
        COUICheckBox cOUICheckBox = (COUICheckBox) this.d0.findViewById(R.id.checkbox);
        if (cOUICheckBox != null) {
            int i9 = this.f4160u0;
            if (i9 != 0) {
                cOUICheckBox.setState(i9);
            }
            cOUICheckBox.setVisibility(0);
        }
    }
}
