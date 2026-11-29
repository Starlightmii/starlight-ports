package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.poplist.c1;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIMultiSelectListPreference extends MultiSelectListPreference implements e, androidx.recyclerview.widget.j {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CharSequence f4224c0;
    public final Drawable d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f4225e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CharSequence f4226f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final boolean f4227g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Point f4228h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View f4229i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View f4230j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public TextView f4231k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final boolean f4232l0;
    public final boolean m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final AnimLevel f4233n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final boolean f4234o0;

    public COUIMultiSelectListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4228h0 = new Point();
        this.f4232l0 = true;
        this.m0 = false;
        this.f4234o0 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, 0, R$style.Preference_COUI_COUIWithPopupIcon);
        this.f4227g0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.f4226f0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.d0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        this.f4224c0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        this.f4232l0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiIfFollowHand, true);
        this.m0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiDialogBlurBackground, false);
        this.f4233n0 = AnimLevel.valueOf(typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiBlurAnimLevel, b3.d.f2616a.getIntValue()));
        this.f4234o0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f4225e0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.f4227g0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int b() {
        return this.f4225e0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4225e0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4230j0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4231k0;
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        View view = c0Var.itemView;
        this.f4230j0 = view;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.f4234o0);
        }
        s4.a.f(c0Var, this.d0, this.f4224c0, this.f4226f0, 0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
        this.f4231k0 = (TextView) c0Var.c(R.id.title);
        View view2 = c0Var.itemView;
        this.f4229i0 = view2;
        view2.setOnTouchListener(new c1(this, 3));
    }
}
