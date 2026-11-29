package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.c0;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUISlideSelectPreference extends COUIPreference {
    public final CharSequence w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public TextView f4265x0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUISlideSelectPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiSlideSelectPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUISelectPreference;
        super(context, attributeSet, i9, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISlideSelectPreference, i9, i10);
        this.w0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUISlideSelectPreference_coui_select_status1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        View viewC = c0Var.c(R$id.coui_preference);
        if (viewC != null) {
            viewC.setTag(new Object());
        }
        View viewC2 = c0Var.c(R$id.coui_statusText_select);
        if (viewC2 == null || !(viewC2 instanceof TextView)) {
            return;
        }
        this.f4265x0 = (TextView) viewC2;
        CharSequence charSequence = this.w0;
        if (TextUtils.isEmpty(charSequence)) {
            this.f4265x0.setVisibility(8);
        } else {
            this.f4265x0.setText(charSequence);
            this.f4265x0.setVisibility(0);
        }
    }
}
