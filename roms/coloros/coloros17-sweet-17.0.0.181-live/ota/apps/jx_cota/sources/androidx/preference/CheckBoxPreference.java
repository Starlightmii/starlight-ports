package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CheckBoxPreference, i7, i10);
        int i11 = R$styleable.CheckBoxPreference_summaryOn;
        int i12 = R$styleable.CheckBoxPreference_android_summaryOn;
        if (typedArrayObtainStyledAttributes.getString(i11) == null) {
            typedArrayObtainStyledAttributes.getString(i12);
        }
        int i13 = R$styleable.CheckBoxPreference_summaryOff;
        int i14 = R$styleable.CheckBoxPreference_android_summaryOff;
        if (typedArrayObtainStyledAttributes.getString(i13) == null) {
            typedArrayObtainStyledAttributes.getString(i14);
        }
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.CheckBoxPreference_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(R$styleable.CheckBoxPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z.a.b(context, R$attr.checkBoxPreferenceStyle, R.attr.checkBoxPreferenceStyle), 0);
    }
}
