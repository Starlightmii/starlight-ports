package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SwitchPreferenceCompat, i7, i10);
        int i11 = R$styleable.SwitchPreferenceCompat_summaryOn;
        int i12 = R$styleable.SwitchPreferenceCompat_android_summaryOn;
        if (typedArrayObtainStyledAttributes.getString(i11) == null) {
            typedArrayObtainStyledAttributes.getString(i12);
        }
        int i13 = R$styleable.SwitchPreferenceCompat_summaryOff;
        int i14 = R$styleable.SwitchPreferenceCompat_android_summaryOff;
        if (typedArrayObtainStyledAttributes.getString(i13) == null) {
            typedArrayObtainStyledAttributes.getString(i14);
        }
        int i15 = R$styleable.SwitchPreferenceCompat_switchTextOn;
        int i16 = R$styleable.SwitchPreferenceCompat_android_switchTextOn;
        if (typedArrayObtainStyledAttributes.getString(i15) == null) {
            typedArrayObtainStyledAttributes.getString(i16);
        }
        int i17 = R$styleable.SwitchPreferenceCompat_switchTextOff;
        int i18 = R$styleable.SwitchPreferenceCompat_android_switchTextOff;
        if (typedArrayObtainStyledAttributes.getString(i17) == null) {
            typedArrayObtainStyledAttributes.getString(i18);
        }
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreferenceCompat_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreferenceCompat_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchPreferenceCompatStyle, 0);
    }
}
