package com.coui.appcompat.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.support.preference.R$attr;
import com.support.preference.R$style;

/* JADX INFO: loaded from: classes.dex */
public class COUIJumpPreference extends COUIPreference {
    public COUIJumpPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
    }

    public COUIJumpPreference(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, R$style.Preference_COUI_COUIJumpPreference);
    }

    public COUIJumpPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiJumpPreferenceStyle);
    }

    public COUIJumpPreference(Context context) {
        this(context, null);
    }
}
