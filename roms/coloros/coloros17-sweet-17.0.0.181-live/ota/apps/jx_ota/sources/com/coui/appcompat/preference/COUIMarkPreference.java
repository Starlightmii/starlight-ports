package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIMarkPreference extends CheckBoxPreference implements e, androidx.recyclerview.widget.j {
    public final int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final boolean f4210a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f4211b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CharSequence f4212c0;
    public final int d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f4213e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f4214f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f4215g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int f4216h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public TextView f4217i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View f4218j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f4219k0;

    public COUIMarkPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.Z = 0;
        this.d0 = 0;
        this.f4219k0 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMarkPreference, i9, i10);
        this.Z = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIMarkPreference_couiMarkStyle, 0);
        this.f4212c0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIMarkPreference_couiMarkAssignment);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, i10);
        typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_couiShowDivider, true);
        this.f4210a0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        this.f4211b0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.f4213e0 = typedArrayObtainStyledAttributes2.getInt(R$styleable.COUIPreference_couiIconStyle, 1);
        this.f4214f0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_hasBorder, false);
        this.f4215g0 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIPreference_preference_icon_radius, 14);
        this.d0 = typedArrayObtainStyledAttributes2.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.f4219k0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes2.recycle();
        this.f4216h0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        G(true);
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.f4211b0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int b() {
        return this.f4216h0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4216h0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4218j0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4217i0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void r(c0 c0Var) {
        super.r(c0Var);
        View view = c0Var.itemView;
        this.f4218j0 = view;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.f4219k0);
        }
        View viewC = c0Var.c(R$id.coui_tail_mark);
        this.f4218j0.setAccessibilityDelegate(new m(this, viewC));
        int i9 = this.Z;
        if (viewC != 0 && (viewC instanceof Checkable)) {
            if (i9 == 0) {
                viewC.setVisibility(0);
                ((Checkable) viewC).setChecked(this.T);
            } else {
                viewC.setVisibility(8);
            }
        }
        View viewC2 = c0Var.c(R$id.coui_head_mark);
        if (viewC2 != 0 && (viewC2 instanceof Checkable)) {
            if (i9 == 1) {
                viewC2.setVisibility(0);
                ((Checkable) viewC2).setChecked(this.T);
            } else {
                viewC2.setVisibility(8);
            }
        }
        s4.a.P(c0Var, this.f1886a, this.f4215g0, this.f4214f0, this.f4213e0, false);
        this.f4217i0 = (TextView) c0Var.c(R.id.title);
        View viewC3 = c0Var.c(R$id.img_layout);
        View viewC4 = c0Var.c(R.id.icon);
        if (viewC3 != null) {
            if (viewC4 != null) {
                viewC3.setVisibility(viewC4.getVisibility());
            } else {
                viewC3.setVisibility(8);
            }
        }
        if (this.f4210a0) {
            s4.a.U(this.f1886a, c0Var);
        }
        s4.a.e(c0Var, this.f4212c0, this.d0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
    }

    public COUIMarkPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiMarkPreferenceStyle, R$style.Preference_COUI_COUIMarkPreference);
    }
}
