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
public class COUIBottomPreference extends Preference {
    public final int T;

    public COUIBottomPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = R$layout.coui_preference_bottom;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.COUIBottomPreference, 0, 0);
        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIBottomPreference_placeholderHeight, this.f1886a.getResources().getDimensionPixelSize(R$dimen.support_preference_foot_preference_padding_bottom));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        ViewGroup.LayoutParams layoutParams = c0Var.itemView.getLayoutParams();
        int i9 = layoutParams.height;
        int i10 = this.T;
        if (i9 != i10) {
            layoutParams.height = i10;
            c0Var.itemView.setLayoutParams(layoutParams);
        }
    }
}
