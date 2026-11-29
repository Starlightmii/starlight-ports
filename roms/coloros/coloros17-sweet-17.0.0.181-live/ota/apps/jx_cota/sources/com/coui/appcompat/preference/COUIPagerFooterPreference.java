package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIPagerFooterPreference extends Preference {
    public COUIPagerFooterPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPagerFooterPreference, 0, 0);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPagerFooterPreference_withExtraMarginBottom, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, 0, 0);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        typedArrayObtainStyledAttributes2.recycle();
    }
}
