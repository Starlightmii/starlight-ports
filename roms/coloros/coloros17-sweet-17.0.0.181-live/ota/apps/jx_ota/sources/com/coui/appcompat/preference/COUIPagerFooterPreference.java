package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.c0;
import com.support.preference.R$dimen;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIPagerFooterPreference extends Preference {
    public final boolean T;
    public final boolean U;

    public COUIPagerFooterPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.T = true;
        this.K = R$layout.coui_pager_footer_preference;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPagerFooterPreference, 0, 0);
        this.T = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPagerFooterPreference_withExtraMarginBottom, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, 0, 0);
        this.U = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        boolean z10 = c0Var.itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams;
        Context context = this.f1886a;
        if (z10) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c0Var.itemView.getLayoutParams();
            if (this.T) {
                marginLayoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R$dimen.support_preference_footer_preference_margin_bottom);
            } else {
                marginLayoutParams.bottomMargin = 0;
            }
            c0Var.itemView.setLayoutParams(marginLayoutParams);
        }
        if (this.U) {
            s4.a.U(context, c0Var);
        }
    }
}
