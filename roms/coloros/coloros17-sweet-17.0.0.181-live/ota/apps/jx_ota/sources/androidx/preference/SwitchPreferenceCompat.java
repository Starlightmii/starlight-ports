package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public final a2.d0 Y;
    public final String Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final String f1924a0;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.Y = new a2.d0(this, 3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SwitchPreferenceCompat, i9, i10);
        int i11 = R$styleable.SwitchPreferenceCompat_summaryOn;
        int i12 = R$styleable.SwitchPreferenceCompat_android_summaryOn;
        String string = typedArrayObtainStyledAttributes.getString(i11);
        this.U = string == null ? typedArrayObtainStyledAttributes.getString(i12) : string;
        if (this.T) {
            n();
        }
        int i13 = R$styleable.SwitchPreferenceCompat_summaryOff;
        int i14 = R$styleable.SwitchPreferenceCompat_android_summaryOff;
        String string2 = typedArrayObtainStyledAttributes.getString(i13);
        this.V = string2 == null ? typedArrayObtainStyledAttributes.getString(i14) : string2;
        if (!this.T) {
            n();
        }
        int i15 = R$styleable.SwitchPreferenceCompat_switchTextOn;
        int i16 = R$styleable.SwitchPreferenceCompat_android_switchTextOn;
        String string3 = typedArrayObtainStyledAttributes.getString(i15);
        this.Z = string3 == null ? typedArrayObtainStyledAttributes.getString(i16) : string3;
        n();
        int i17 = R$styleable.SwitchPreferenceCompat_switchTextOff;
        int i18 = R$styleable.SwitchPreferenceCompat_android_switchTextOff;
        String string4 = typedArrayObtainStyledAttributes.getString(i17);
        this.f1924a0 = string4 == null ? typedArrayObtainStyledAttributes.getString(i18) : string4;
        n();
        this.X = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreferenceCompat_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(R$styleable.SwitchPreferenceCompat_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(View view) {
        boolean z10 = view instanceof SwitchCompat;
        if (z10) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.T);
        }
        if (z10) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.Z);
            switchCompat.setTextOff(this.f1924a0);
            switchCompat.setOnCheckedChangeListener(this.Y);
        }
    }

    @Override // androidx.preference.Preference
    public void r(c0 c0Var) {
        super.r(c0Var);
        I(c0Var.c(R$id.switchWidget));
        H(c0Var.c(R.id.summary));
    }

    @Override // androidx.preference.Preference
    public final void z(View view) {
        super.z(view);
        if (((AccessibilityManager) this.f1886a.getSystemService("accessibility")).isEnabled()) {
            I(view.findViewById(R$id.switchWidget));
            H(view.findViewById(R.id.summary));
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchPreferenceCompatStyle, 0);
    }
}
