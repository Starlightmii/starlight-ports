package com.coui.appcompat.preference;

import a2.d0;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.SwitchPreferenceCompat;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUISwitchLoadingPreference extends SwitchPreferenceCompat implements e, androidx.recyclerview.widget.j {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public View f4268b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f4269c0;
    public TextView d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View f4270e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public COUISwitch f4271f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final d0 f4272g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f4273h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f4274i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CharSequence f4275j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f4276k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final boolean f4277l0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUISwitchLoadingPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiSwitchLoadPreferenceStyle;
        super(context, attributeSet, i9, R$style.Preference_COUI_SwitchPreference_Loading);
        this.f4272g0 = new d0(this, 4);
        this.f4276k0 = 0;
        this.f4277l0 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, 0);
        this.f4273h0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        this.f4274i0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.f4275j0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.f4276k0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.f4277l0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f4269c0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.f4274i0;
    }

    @Override // androidx.recyclerview.widget.j
    /* JADX INFO: renamed from: b */
    public final int getF4157c0() {
        return this.f4269c0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4269c0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4270e0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.d0;
    }

    @Override // androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    public final void r(c0 c0Var) {
        View view = c0Var.itemView;
        this.f4270e0 = view;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.f4277l0);
        }
        View viewC = c0Var.c(R$id.coui_preference);
        if (viewC != null) {
            viewC.setSoundEffectsEnabled(false);
            viewC.setHapticFeedbackEnabled(false);
        }
        View viewC2 = c0Var.c(R$id.switchWidget);
        this.f4268b0 = viewC2;
        if (viewC2 instanceof COUISwitch) {
            COUISwitch cOUISwitch = (COUISwitch) viewC2;
            cOUISwitch.setOnCheckedChangeListener(null);
            cOUISwitch.setVerticalScrollBarEnabled(false);
            this.f4271f0 = cOUISwitch;
        }
        super.r(c0Var);
        View view2 = this.f4268b0;
        if (view2 instanceof COUISwitch) {
            COUISwitch cOUISwitch2 = (COUISwitch) view2;
            cOUISwitch2.setLoadingStyle(true);
            cOUISwitch2.setOnLoadingStateChangedListener(null);
            cOUISwitch2.setOnCheckedChangeListener(this.f4272g0);
        }
        if (this.f4273h0) {
            s4.a.U(this.f1886a, c0Var);
        }
        this.d0 = (TextView) c0Var.c(R.id.title);
        View viewFindViewById = c0Var.itemView.findViewById(R.id.icon);
        View viewC3 = c0Var.c(R$id.img_layout);
        if (viewC3 != null) {
            if (viewFindViewById != null) {
                viewC3.setVisibility(viewFindViewById.getVisibility());
            } else {
                viewC3.setVisibility(8);
            }
        }
        s4.a.e(c0Var, this.f4275j0, this.f4276k0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void s() {
        COUISwitch cOUISwitch = this.f4271f0;
        if (cOUISwitch != null) {
            cOUISwitch.setShouldPlaySound(true);
            this.f4271f0.setTactileFeedbackEnabled(true);
            this.f4271f0.n();
        }
    }
}
