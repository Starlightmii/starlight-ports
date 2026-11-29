package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.Switch;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {
    public final a2.d0 Y;
    public final String Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final String f1923a0;

    public SwitchPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.Y = new a2.d0(this, 2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SwitchPreference, i9, i10);
        int i11 = R$styleable.SwitchPreference_summaryOn;
        int i12 = R$styleable.SwitchPreference_android_summaryOn;
        String string = typedArrayObtainStyledAttributes.getString(i11);
        this.U = string == null ? typedArrayObtainStyledAttributes.getString(i12) : string;
        if (this.T) {
            n();
        }
        int i13 = R$styleable.SwitchPreference_summaryOff;
        int i14 = R$styleable.SwitchPreference_android_summaryOff;
        String string2 = typedArrayObtainStyledAttributes.getString(i13);
        this.V = string2 == null ? typedArrayObtainStyledAttributes.getString(i14) : string2;
        if (!this.T) {
            n();
        }
        int i15 = R$styleable.SwitchPreference_switchTextOn;
        int i16 = R$styleable.SwitchPreference_android_switchTextOn;
        String string3 = typedArrayObtainStyledAttributes.getString(i15);
        this.Z = string3 == null ? typedArrayObtainStyledAttributes.getString(i16) : string3;
        n();
        int i17 = R$styleable.SwitchPreference_switchTextOff;
        int i18 = R$styleable.SwitchPreference_android_switchTextOff;
        String string4 = typedArrayObtainStyledAttributes.getString(i17);
        this.f1923a0 = string4 == null ? typedArrayObtainStyledAttributes.getString(i18) : string4;
        n();
        this.X = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreference_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(View view) {
        boolean z10 = view instanceof Switch;
        if (z10) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.T);
        }
        if (z10) {
            Switch r6 = (Switch) view;
            r6.setTextOn(this.Z);
            r6.setTextOff(this.f1923a0);
            r6.setOnCheckedChangeListener(this.Y);
        }
    }

    @Override // androidx.preference.Preference
    public void r(c0 c0Var) {
        super.r(c0Var);
        I(c0Var.c(R.id.switch_widget));
        H(c0Var.c(R.id.summary));
    }

    @Override // androidx.preference.Preference
    public final void z(View view) {
        super.z(view);
        if (((AccessibilityManager) this.f1886a.getSystemService("accessibility")).isEnabled()) {
            I(view.findViewById(R.id.switch_widget));
            H(view.findViewById(R.id.summary));
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t.a.b(context, R$attr.switchPreferenceStyle, R.attr.switchPreferenceStyle), 0);
    }
}
