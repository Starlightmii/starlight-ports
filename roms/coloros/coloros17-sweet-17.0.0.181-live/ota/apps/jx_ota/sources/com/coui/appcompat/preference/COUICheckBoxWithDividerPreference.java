package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUICheckBoxWithDividerPreference extends CheckBoxPreference implements e, androidx.recyclerview.widget.j {
    public final boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f4161a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CharSequence f4162b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f4163c0;
    public LinearLayout d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public LinearLayout f4164e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public TextView f4165f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View f4166g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f4167h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiCheckBoxWithDividerPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUICheckBoxWithDividerPreference;
        super(context, attributeSet, i9, i10);
        this.f4163c0 = 0;
        this.f4167h0 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreference, i9, i10);
        this.f4162b0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUICheckBoxPreference_couiCheckBoxAssignment);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, i10);
        this.Z = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.f4163c0 = typedArrayObtainStyledAttributes2.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.f4167h0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes2.recycle();
        this.f4161a0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.Z;
    }

    @Override // androidx.recyclerview.widget.j
    public final int b() {
        return this.f4161a0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4161a0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4166g0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4165f0;
    }

    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        LinearLayout linearLayout = (LinearLayout) c0Var.itemView.findViewById(R$id.main_layout);
        this.d0 = linearLayout;
        View view = c0Var.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        View view2 = c0Var.itemView;
        this.f4166g0 = view2;
        if (view2 instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view2).setBackgroundAnimationEnabled(this.f4167h0);
        }
        View viewC = c0Var.c(R.id.checkbox);
        View viewC2 = c0Var.c(R.id.icon);
        View viewC3 = c0Var.c(R$id.img_layout);
        if (viewC3 != null) {
            if (viewC2 != null) {
                viewC3.setVisibility(viewC2.getVisibility());
            } else {
                viewC3.setVisibility(8);
            }
        }
        if (viewC != null && (viewC instanceof COUICheckBox)) {
            ((COUICheckBox) viewC).setState(this.T ? 2 : 0);
        }
        this.f4165f0 = (TextView) c0Var.c(R.id.title);
        LinearLayout linearLayout2 = this.d0;
        boolean z10 = this.f1900w;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new g(this, 0));
            this.d0.setClickable(z10);
        }
        LinearLayout linearLayout3 = (LinearLayout) c0Var.itemView.findViewById(R$id.check_box_layout);
        this.f4164e0 = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new g(this, 1));
            this.f4164e0.setClickable(z10);
        }
        s4.a.e(c0Var, this.f4162b0, this.f4163c0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
    }
}
