package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {
    public SwitchPreference(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SwitchPreference, i7, i10);
        int i11 = R$styleable.SwitchPreference_summaryOn;
        int i12 = R$styleable.SwitchPreference_android_summaryOn;
        if (typedArrayObtainStyledAttributes.getString(i11) == null) {
            typedArrayObtainStyledAttributes.getString(i12);
        }
        int i13 = R$styleable.SwitchPreference_summaryOff;
        int i14 = R$styleable.SwitchPreference_android_summaryOff;
        if (typedArrayObtainStyledAttributes.getString(i13) == null) {
            typedArrayObtainStyledAttributes.getString(i14);
        }
        int i15 = R$styleable.SwitchPreference_switchTextOn;
        int i16 = R$styleable.SwitchPreference_android_switchTextOn;
        if (typedArrayObtainStyledAttributes.getString(i15) == null) {
            typedArrayObtainStyledAttributes.getString(i16);
        }
        int i17 = R$styleable.SwitchPreference_switchTextOff;
        int i18 = R$styleable.SwitchPreference_android_switchTextOff;
        if (typedArrayObtainStyledAttributes.getString(i17) == null) {
            typedArrayObtainStyledAttributes.getString(i18);
        }
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreference_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z.a.b(context, R$attr.switchPreferenceStyle, R.attr.switchPreferenceStyle), 0);
    }
}
