package com.coui.appcompat.aboutpage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.R$attr;
import com.coui.appcompat.preference.COUIPreference;
import com.support.component.R$styleable;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class COUIAppInfoPreference extends COUIPreference {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUIAppInfoPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R$attr.preferenceStyle, 0);
        i.e(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAppInfoPreference, 0, 0);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_appName);
        typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIAppInfoPreference_appIcon);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_appVersion);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_copyText);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_copyFinishText);
        typedArrayObtainStyledAttributes.recycle();
    }
}
