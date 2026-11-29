package com.coui.appcompat.preference;

import a2.d0;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.R$attr;
import androidx.preference.SwitchPreferenceCompat;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUISwitchPreferenceCompat extends SwitchPreferenceCompat implements androidx.recyclerview.widget.j {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final d0 f4292b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f4293c0;
    public COUISwitch d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f4294e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f4295f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final boolean f4296g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int f4297h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CharSequence f4298i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f4299j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUISwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.switchPreferenceCompatStyle;
        super(context, attributeSet, i9, 0);
        this.f4292b0 = new d0(this, 6);
        this.f4294e0 = -1;
        this.f4296g0 = true;
        this.f4299j0 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, 0);
        this.f4293c0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        this.f4298i0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.f4299j0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.f4296g0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f4297h0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }

    @Override // androidx.recyclerview.widget.j
    /* JADX INFO: renamed from: b */
    public final int getF4157c0() {
        return this.f4297h0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4297h0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4295f0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4295f0;
    }

    @Override // androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    public final void r(c0 c0Var) {
        View view = c0Var.itemView;
        this.f4295f0 = view;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.f4296g0);
        }
        View viewC = c0Var.c(R$id.coui_preference);
        if (viewC != null) {
            viewC.setSoundEffectsEnabled(false);
        }
        View viewC2 = c0Var.c(R$id.switchWidget);
        boolean z10 = viewC2 instanceof COUISwitch;
        if (z10) {
            COUISwitch cOUISwitch = (COUISwitch) viewC2;
            cOUISwitch.setOnCheckedChangeListener(null);
            cOUISwitch.setVerticalScrollBarEnabled(false);
            this.d0 = cOUISwitch;
            cOUISwitch.setUseMaterialEffect(this.f4294e0);
        }
        super.r(c0Var);
        if (z10) {
            ((COUISwitch) viewC2).setOnCheckedChangeListener(this.f4292b0);
        }
        if (this.f4293c0) {
            s4.a.U(this.f1886a, c0Var);
        }
        s4.a.e(c0Var, this.f4298i0, this.f4299j0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void s() {
        COUISwitch cOUISwitch = this.d0;
        if (cOUISwitch != null) {
            cOUISwitch.setShouldPlaySound(true);
        }
        super.s();
    }
}
