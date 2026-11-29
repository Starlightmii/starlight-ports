package com.coui.appcompat.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;

/* JADX INFO: loaded from: classes.dex */
public class COUISwitchWithDividerPreference extends COUISwitchPreference {
    public LinearLayout t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public LinearLayout f4300u0;

    public COUISwitchWithDividerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R$attr.couiSwitchWithDividerPreferenceStyle, R$style.Preference_COUI_COUISwitchWithDividerPreference);
    }

    @Override // com.coui.appcompat.preference.COUISwitchPreference, androidx.preference.SwitchPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        LinearLayout linearLayout = (LinearLayout) c0Var.itemView.findViewById(R$id.main_layout);
        this.t0 = linearLayout;
        View view = c0Var.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        super.r(c0Var);
        LinearLayout linearLayout2 = this.t0;
        boolean z10 = this.f1900w;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new a0(this, 0));
            this.t0.setClickable(z10);
        }
        LinearLayout linearLayout3 = (LinearLayout) c0Var.itemView.findViewById(R$id.switch_layout);
        this.f4300u0 = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new a0(this, 1));
            this.f4300u0.setClickable(z10);
        }
    }
}
