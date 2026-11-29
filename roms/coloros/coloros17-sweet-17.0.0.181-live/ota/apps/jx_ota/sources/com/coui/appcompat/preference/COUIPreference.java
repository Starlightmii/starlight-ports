package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.R$attr;
import androidx.preference.c0;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIPreference extends Preference implements e, androidx.recyclerview.widget.j {
    public final boolean T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    public View Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public COUIHintRedDot f4235a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public COUIHintRedDot f4236b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public COUIRoundImageView f4237c0;
    public final Drawable d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f4238e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public CharSequence f4239f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f4240g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f4241h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f4242i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f4243j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CharSequence f4244k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Drawable f4245l0;
    public final int m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f4246n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public TextView f4247o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public TextView f4248p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final boolean f4249q0;
    public final boolean r0;
    public final boolean s0;
    public final ColorStateList t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final ColorStateList f4250u0;
    public final int v0;

    public COUIPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.preferenceStyle, 0);
    }

    public final void G(String str) {
        if (TextUtils.equals(this.f4239f0, str)) {
            return;
        }
        this.f4239f0 = str;
        n();
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.r0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int b() {
        return this.Y;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.Y;
    }

    public boolean d() {
        if (!this.T || !(this.f4246n0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4247o0;
    }

    @Override // androidx.preference.Preference
    public void r(c0 c0Var) {
        boolean z10;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        super.r(c0Var);
        a8.e.K(c0Var.itemView, a8.e.C(this));
        View view = c0Var.itemView;
        if (view instanceof COUICardListSelectedItemLayout) {
            ((COUICardListSelectedItemLayout) view).c = false;
        }
        View viewC = c0Var.c(R$id.coui_preference);
        boolean z11 = true;
        if (viewC != null) {
            int i9 = this.m0;
            if (i9 == 1) {
                viewC.setClickable(false);
            } else if (i9 == 2) {
                viewC.setClickable(true);
            }
        }
        View view2 = c0Var.itemView;
        this.f4246n0 = view2;
        if (view2 != null) {
            if (view2 instanceof ListSelectedItemLayout) {
                ((ListSelectedItemLayout) view2).setBackgroundAnimationEnabled(this.f4249q0);
            }
            View view3 = this.f4246n0;
            if (view3 instanceof COUICardListSelectedItemLayout) {
                ((COUICardListSelectedItemLayout) view3).setIsSelected(false);
            }
        }
        CharSequence charSequence = this.f4244k0;
        Drawable drawable = this.f4245l0;
        int i10 = this.f4243j0;
        if (i10 == 0) {
            s4.a.f(c0Var, drawable, charSequence, this.f4239f0, 0);
        } else {
            s4.a.f(c0Var, drawable, charSequence, this.f4239f0, i10);
        }
        View viewC2 = c0Var.c(R.id.title);
        if (viewC2 != null && (colorStateList2 = this.t0) != null) {
            ((TextView) viewC2).setTextColor(colorStateList2);
        }
        s4.a.P(c0Var, this.f1886a, this.f4242i0, this.f4241h0, this.f4240g0, this.s0);
        TextView textView = (TextView) c0Var.c(R.id.summary);
        if (textView != null && (colorStateList = this.f4250u0) != null) {
            textView.setTextColor(colorStateList);
        }
        if (this.f4238e0) {
            s4.a.U(this.f1886a, c0Var);
        }
        this.f4247o0 = (TextView) c0Var.c(R.id.title);
        TextView textView2 = (TextView) c0Var.c(R.id.summary);
        this.f4248p0 = textView2;
        if (textView2 != null) {
            int i11 = this.v0;
            if (i11 == 0) {
                textView2.setMaxLines(CborTagType.MAX_VALUE);
                this.f4248p0.setEllipsize(null);
            } else {
                textView2.setMaxLines(i11);
                this.f4248p0.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.Z = c0Var.c(R$id.img_red_dot);
        this.f4235a0 = (COUIHintRedDot) c0Var.c(R$id.jump_icon_red_dot);
        this.f4236b0 = (COUIHintRedDot) c0Var.c(R$id.assignment_red_dot);
        this.f4237c0 = (COUIRoundImageView) c0Var.c(R$id.assignment_icon);
        View view4 = this.Z;
        if (view4 instanceof COUIHintRedDot) {
            int i12 = this.U;
            if (i12 != 0) {
                ((COUIHintRedDot) view4).f4502a = true;
                view4.setVisibility(0);
                ((COUIHintRedDot) this.Z).setPointMode(i12);
                this.Z.invalidate();
            } else {
                view4.setVisibility(8);
            }
        }
        COUIRoundImageView cOUIRoundImageView = this.f4237c0;
        if (cOUIRoundImageView == null) {
            z10 = false;
        } else {
            Drawable drawable2 = this.d0;
            if (drawable2 != null) {
                cOUIRoundImageView.setImageDrawable(drawable2);
                this.f4237c0.setVisibility(0);
                z10 = true;
            } else {
                cOUIRoundImageView.setVisibility(8);
                z10 = false;
            }
        }
        if (this.f4235a0 != null) {
            int i13 = this.V;
            if (i13 != 0) {
                COUIHintRedDot cOUIHintRedDot = this.f4235a0;
                cOUIHintRedDot.f4502a = true;
                cOUIHintRedDot.setVisibility(0);
                this.f4235a0.setPointMode(i13);
                this.f4235a0.setPointNumber(this.X);
                this.f4235a0.invalidate();
                z10 = true;
            } else {
                this.f4235a0.setVisibility(8);
            }
        }
        if (this.f4236b0 == null) {
            z11 = z10;
        } else {
            int i14 = this.W;
            if (i14 != 0) {
                COUIHintRedDot cOUIHintRedDot2 = this.f4236b0;
                cOUIHintRedDot2.f4502a = true;
                cOUIHintRedDot2.setVisibility(0);
                this.f4236b0.setPointMode(i14);
                this.f4236b0.invalidate();
            } else {
                this.f4236b0.setVisibility(8);
                z11 = z10;
            }
        }
        COUIHintRedDot cOUIHintRedDot3 = this.f4236b0;
        if (cOUIHintRedDot3 != null) {
            ((ViewGroup) cOUIHintRedDot3.getParent()).setVisibility(z11 ? 0 : 8);
        }
    }

    @Override // androidx.preference.Preference
    public void t() {
        F();
    }

    public COUIPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.T = true;
        this.m0 = 0;
        this.f4249q0 = true;
        this.s0 = false;
        this.t0 = null;
        this.f4250u0 = null;
        this.v0 = 0;
        this.Y = context.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, i10);
        this.T = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiShowDivider, true);
        this.f4238e0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        this.f4245l0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        this.d0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_assign_icon);
        this.f4244k0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        this.m0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiClickStyle, 0);
        this.f4239f0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.f4243j0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.f4240g0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiIconStyle, 1);
        this.f4241h0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_hasBorder, false);
        this.f4242i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIPreference_preference_icon_radius, 14);
        this.U = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_iconRedDotMode, 0);
        this.V = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_endRedDotMode, 0);
        this.W = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_assignRedDotMode, 0);
        this.X = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_endRedDotNum, 0);
        this.f4249q0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        this.r0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiSetDefaultColor, false)) {
            this.t0 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIPreference_titleTextColor);
            this.f4250u0 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIPreference_couiSummaryColor);
        }
        this.s0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiIsCustomIcon, false);
        this.v0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiSummaryLineLimit, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
