package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.ListPreference;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.poplist.c1;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIListPreference extends ListPreference implements e, androidx.recyclerview.widget.j {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CharSequence f4192e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Drawable f4193f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f4194g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CharSequence f4195h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f4196i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Point f4197j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public View f4198k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public View f4199l0;
    public TextView m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final boolean f4200n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final boolean f4201o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final AnimLevel f4202p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final boolean f4203q0;

    public COUIListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, R$style.Preference_COUI_COUIWithPopupIcon);
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.f4196i0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int b() {
        return this.f4194g0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4194g0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4199l0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.m0;
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        View view = c0Var.itemView;
        this.f4199l0 = view;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.f4203q0);
        }
        s4.a.f(c0Var, this.f4193f0, this.f4192e0, this.f4195h0, 0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
        this.m0 = (TextView) c0Var.c(R.id.title);
        View view2 = c0Var.itemView;
        this.f4198k0 = view2;
        view2.setOnTouchListener(new c1(this, 2));
    }

    public COUIListPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet);
        this.f4197j0 = new Point();
        this.f4200n0 = true;
        this.f4201o0 = false;
        this.f4203q0 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, i10);
        this.f4196i0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.f4195h0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.f4193f0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        this.f4192e0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        this.f4200n0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiIfFollowHand, true);
        this.f4201o0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiDialogBlurBackground, false);
        this.f4202p0 = AnimLevel.valueOf(typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiBlurAnimLevel, b3.d.f2616a.getIntValue()));
        this.f4203q0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f4194g0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }
}
