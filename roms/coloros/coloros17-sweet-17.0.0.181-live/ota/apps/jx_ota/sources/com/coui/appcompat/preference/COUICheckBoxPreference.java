package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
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
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/preference/COUICheckBoxPreference;", "Landroidx/preference/CheckBoxPreference;", "Landroidx/recyclerview/widget/j;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "coui-support-preference_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class COUICheckBoxPreference extends CheckBoxPreference implements androidx.recyclerview.widget.j {
    public COUICheckBox Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public TextView f4155a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public View f4156b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f4157c0;
    public final CharSequence d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f4158e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f4159f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICheckBoxPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiCheckBoxPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUICheckBoxPreference;
        super(context, attributeSet, i9, i10);
        this.f4159f0 = true;
        this.f4157c0 = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i9, i10);
        kotlin.jvm.internal.j.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f4158e0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.f4159f0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreference, i9, i10);
        kotlin.jvm.internal.j.f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        this.d0 = typedArrayObtainStyledAttributes2.getText(R$styleable.COUICheckBoxPreference_couiCheckBoxAssignment);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.recyclerview.widget.j
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getF4157c0() {
        return this.f4157c0;
    }

    @Override // androidx.recyclerview.widget.j
    public final int c() {
        return this.f4157c0;
    }

    @Override // androidx.recyclerview.widget.j
    public final boolean d() {
        if (!(this.f4156b0 instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iC = a8.e.C(this);
        return iC == 1 || iC == 2;
    }

    @Override // androidx.recyclerview.widget.j
    public final View e() {
        return this.f4155a0;
    }

    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        View view = c0Var.itemView;
        this.f4156b0 = view;
        if (view instanceof ListSelectedItemLayout) {
            kotlin.jvm.internal.j.e(view, "null cannot be cast to non-null type com.coui.appcompat.preference.ListSelectedItemLayout");
            ((ListSelectedItemLayout) view).setBackgroundAnimationEnabled(this.f4159f0);
        }
        View view2 = this.f4156b0;
        if (view2 != null) {
            view2.setAccessibilityDelegate(new f(this, 0));
        }
        View viewC = c0Var.c(R.id.title);
        this.f4155a0 = viewC instanceof TextView ? (TextView) viewC : null;
        View viewC2 = c0Var.c(R.id.checkbox);
        COUICheckBox cOUICheckBox = viewC2 instanceof COUICheckBox ? (COUICheckBox) viewC2 : null;
        this.Z = cOUICheckBox;
        if (cOUICheckBox != null) {
            cOUICheckBox.setState(this.T ? 2 : 0);
        }
        View view3 = c0Var.itemView;
        if (view3 != null) {
            view3.setOnTouchListener(new com.coui.appcompat.poplist.w(1));
        }
        View viewC3 = c0Var.c(R.id.icon);
        View viewC4 = c0Var.c(R$id.img_layout);
        if (viewC4 != null) {
            if (viewC3 != null) {
                viewC4.setVisibility(viewC3.getVisibility());
            } else {
                viewC4.setVisibility(8);
            }
        }
        s4.a.e(c0Var, this.d0, this.f4158e0);
        a8.e.K(c0Var.itemView, a8.e.C(this));
    }
}
