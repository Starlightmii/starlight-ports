package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public final a2.d0 Y;

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.Y = new a2.d0(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CheckBoxPreference, i9, i10);
        int i11 = R$styleable.CheckBoxPreference_summaryOn;
        int i12 = R$styleable.CheckBoxPreference_android_summaryOn;
        String string = typedArrayObtainStyledAttributes.getString(i11);
        this.U = string == null ? typedArrayObtainStyledAttributes.getString(i12) : string;
        if (this.T) {
            n();
        }
        int i13 = R$styleable.CheckBoxPreference_summaryOff;
        int i14 = R$styleable.CheckBoxPreference_android_summaryOff;
        String string2 = typedArrayObtainStyledAttributes.getString(i13);
        this.V = string2 == null ? typedArrayObtainStyledAttributes.getString(i14) : string2;
        if (!this.T) {
            n();
        }
        this.X = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CheckBoxPreference_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(R$styleable.CheckBoxPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(View view) {
        boolean z10 = view instanceof CompoundButton;
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.T);
        }
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.Y);
        }
    }

    @Override // androidx.preference.Preference
    public void r(c0 c0Var) {
        super.r(c0Var);
        I(c0Var.c(R.id.checkbox));
        H(c0Var.c(R.id.summary));
    }

    @Override // androidx.preference.Preference
    public final void z(View view) {
        super.z(view);
        if (((AccessibilityManager) this.f1886a.getSystemService("accessibility")).isEnabled()) {
            I(view.findViewById(R.id.checkbox));
            H(view.findViewById(R.id.summary));
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t.a.b(context, R$attr.checkBoxPreferenceStyle, R.attr.checkBoxPreferenceStyle), 0);
    }
}
