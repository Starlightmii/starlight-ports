package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIBottomPreference extends Preference {
    public COUIBottomPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.COUIBottomPreference, 0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIBottomPreference_placeholderHeight, this.f1771a.getResources().getDimensionPixelSize(R$dimen.support_preference_foot_preference_padding_bottom));
        typedArrayObtainStyledAttributes.recycle();
    }
}
