package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.EditTextPreference;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.poplist.c1;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIEditTextPreference extends EditTextPreference implements e, androidx.recyclerview.widget.j {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f4177a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CharSequence f4178b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Drawable f4179c0;
    public final CharSequence d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f4180e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f4181f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Point f4182g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f4183h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public TextView f4184i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final boolean f4185j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final AnimLevel f4186k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final boolean f4187l0;

    public COUIEditTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4182g0 = new Point();
        this.f4185j0 = false;
        this.f4187l0 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, 0, R$style.Preference_COUI_COUIWithPopupIcon);
        this.d0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.f4179c0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        this.f4178b0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        this.f4181f0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.f4185j0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiDialogBlurBackground, false);
        this.f4186k0 = AnimLevel.valueOf(typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiBlurAnimLevel, b3.d.f2616a.getIntValue()));
        this.f4187l0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.couiEditTextPreference, 0, 0);
        this.f4180e0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.couiEditTextPreference_couiSupportEmptyInput, false);
        typedArrayObtainStyledAttributes2.recycle();
        this.f4177a0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }

    @Override // com.coui.appcompat.preference.e
    public final boolean a() {
        return this.f4181f0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int b() {
        return this.f4177a0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4177a0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4183h0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4184i0;
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        View view = c0Var.itemView;
        this.f4183h0 = view;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.f4187l0);
        }
        s4.a.f(c0Var, this.f4179c0, this.f4178b0, this.d0, 0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
        this.f4184i0 = (TextView) c0Var.c(R.id.title);
        c0Var.itemView.setOnTouchListener(new c1(this, 1));
    }
}
