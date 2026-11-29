package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.c0;
import com.coui.appcompat.stepper.COUIStepperView;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIStepperPreference extends COUIPreference implements u2.d {
    public int A0;
    public COUIStepperView w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f4266x0;
    public int y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f4267z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIStepperPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiStepperPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUIStepperPreference;
        super(context, attributeSet, i9, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIStepperPreference, i9, i10);
        this.f4267z0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMaximum, 9999);
        this.A0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMinimum, -999);
        this.y0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiDefStep, 0);
        this.f4266x0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiUnit, 1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        COUIStepperView cOUIStepperView = (COUIStepperView) c0Var.c(R$id.stepper);
        this.w0 = cOUIStepperView;
        if (cOUIStepperView != null) {
            int i9 = this.f4267z0;
            this.f4267z0 = i9;
            cOUIStepperView.setMaximum(i9);
            int i10 = this.A0;
            this.A0 = i10;
            COUIStepperView cOUIStepperView2 = this.w0;
            if (cOUIStepperView2 != null) {
                cOUIStepperView2.setMinimum(i10);
            }
            int i11 = this.y0;
            COUIStepperView cOUIStepperView3 = this.w0;
            if (cOUIStepperView3 != null) {
                cOUIStepperView3.setCurStep(i11);
            }
            int i12 = this.f4266x0;
            this.f4266x0 = i12;
            COUIStepperView cOUIStepperView4 = this.w0;
            if (cOUIStepperView4 != null) {
                cOUIStepperView4.setUnit(i12);
            }
            this.w0.setOnStepChangeListener(this);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void t() {
        F();
        COUIStepperView cOUIStepperView = this.w0;
        if (cOUIStepperView != null) {
            cOUIStepperView.f4748g.f();
            cOUIStepperView.f4749h.f();
            cOUIStepperView.f4744a.deleteObservers();
            cOUIStepperView.f4746e = null;
            this.w0 = null;
        }
    }

    @Override // androidx.preference.Preference
    public final Object u(TypedArray typedArray, int i9) {
        return Integer.valueOf(typedArray.getInt(i9, 0));
    }

    @Override // androidx.preference.Preference
    public final void x(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        this.y0 = j(((Integer) obj).intValue());
    }
}
