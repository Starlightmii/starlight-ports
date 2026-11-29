package com.coui.appcompat.preference;

import a2.d0;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.R$attr;
import androidx.preference.SwitchPreference;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUISwitchPreference extends SwitchPreference implements e, androidx.recyclerview.widget.j {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final d0 f4278b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f4279c0;
    public COUISwitch d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f4280e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f4281f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CharSequence f4282g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int f4283h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f4284i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CharSequence f4285j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f4286k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f4287l0;
    public final boolean m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f4288n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int f4289o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public TextView f4290p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public View f4291q0;
    public final boolean r0;
    public z s0;

    public COUISwitchPreference(Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.f4286k0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int b() {
        return this.f4280e0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4280e0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4291q0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4290p0;
    }

    @Override // androidx.preference.SwitchPreference, androidx.preference.Preference
    public void r(c0 c0Var) {
        View view = c0Var.itemView;
        this.f4291q0 = view;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.r0);
        }
        View viewC = c0Var.c(R$id.coui_preference);
        if (viewC != null) {
            viewC.setSoundEffectsEnabled(false);
            viewC.setHapticFeedbackEnabled(false);
        }
        View viewC2 = c0Var.c(R.id.switch_widget);
        View viewC3 = c0Var.c(R$id.jump_icon_red_dot);
        if (viewC2 instanceof COUISwitch) {
            COUISwitch cOUISwitch = (COUISwitch) viewC2;
            cOUISwitch.setOnCheckedChangeListener(this.f4278b0);
            cOUISwitch.setVerticalScrollBarEnabled(false);
            this.d0 = cOUISwitch;
            cOUISwitch.setUseMaterialEffect(this.f4281f0);
            int i9 = this.f4289o0;
            if (i9 != -1) {
                cOUISwitch.setBarCheckedColor(i9);
            }
            if (this.f4291q0 != null) {
                if (this.s0 == null) {
                    e2.a.a("COUISwitchPreference", "delegate create title=" + ((Object) this.f1891h));
                    View view2 = this.f4291q0;
                    z zVar = new z();
                    zVar.c = false;
                    zVar.a(view2, cOUISwitch);
                    this.s0 = zVar;
                }
                this.s0.a(this.f4291q0, cOUISwitch);
            }
        }
        super.r(c0Var);
        if (this.f4279c0) {
            s4.a.U(this.f1886a, c0Var);
        }
        s4.a.P(c0Var, this.f1886a, this.f4288n0, this.m0, this.f4287l0, false);
        View viewC4 = c0Var.c(R$id.img_layout);
        View viewFindViewById = c0Var.itemView.findViewById(R.id.icon);
        if (viewC4 != null) {
            if (viewFindViewById != null) {
                viewC4.setVisibility(viewFindViewById.getVisibility());
            } else {
                viewC4.setVisibility(8);
            }
        }
        TextView textView = (TextView) c0Var.c(R.id.title);
        this.f4290p0 = textView;
        textView.setText(this.f4285j0);
        if (viewC3 != null) {
            if (this.f4284i0) {
                COUIHintRedDot cOUIHintRedDot = (COUIHintRedDot) viewC3;
                cOUIHintRedDot.f4502a = true;
                viewC3.setVisibility(0);
                cOUIHintRedDot.setPointMode(1);
            } else {
                viewC3.setVisibility(8);
            }
            viewC3.invalidate();
        }
        s4.a.e(c0Var, this.f4282g0, this.f4283h0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void s() {
        COUISwitch cOUISwitch = this.d0;
        if (cOUISwitch == null || !(cOUISwitch.f3437j1 || cOUISwitch.f3439k1)) {
            if (cOUISwitch != null) {
                cOUISwitch.setShouldPlaySound(true);
            }
            COUISwitch cOUISwitch2 = this.d0;
            if (cOUISwitch2 != null) {
                cOUISwitch2.setTactileFeedbackEnabled(true);
            }
            super.s();
        }
    }

    public COUISwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchPreferenceStyle);
    }

    public COUISwitchPreference(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public COUISwitchPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f4278b0 = new d0(this, 5);
        this.f4281f0 = -1;
        this.f4283h0 = 0;
        this.f4289o0 = -1;
        this.r0 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, i10);
        this.f4279c0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        this.f4282g0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.f4283h0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.f4286k0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.f4287l0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiIconStyle, 1);
        this.m0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_hasBorder, false);
        this.f4288n0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIPreference_preference_icon_radius, 14);
        this.r0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUISwitchPreference, i9, i10);
        this.f4284i0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUISwitchPreference_hasTitleRedDot, false);
        typedArrayObtainStyledAttributes2.recycle();
        this.f4280e0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        this.f4285j0 = this.f1891h;
        context.getResources().getDimensionPixelOffset(com.support.reddot.R$dimen.coui_dot_diameter_small);
        context.getResources().getDimensionPixelOffset(com.support.reddot.R$dimen.coui_switch_preference_dot_margin_start);
    }
}
