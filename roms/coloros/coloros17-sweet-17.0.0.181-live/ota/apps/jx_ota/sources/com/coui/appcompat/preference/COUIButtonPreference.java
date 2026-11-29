package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.c0;
import com.coui.appcompat.button.COUIButton;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIButtonPreference extends COUIPreference {
    public final int A0;
    public final a2.a0 w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final CharSequence f4153x0;
    public final int y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final int f4154z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIButtonPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiButtonPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUIButtonPreference;
        super(context, attributeSet, i9, i10);
        this.w0 = new a2.a0(this, 5);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButtonPreference, i9, i10);
        this.f4153x0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIButtonPreference_btnText);
        this.A0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIButtonPreference_btnTextSize, 14);
        this.y0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButtonPreference_btnTextColor, 0);
        this.f4154z0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButtonPreference_btnDrawableColor, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        COUIButton cOUIButton = (COUIButton) c0Var.c(R$id.coui_btn);
        if (cOUIButton != null) {
            cOUIButton.setText(this.f4153x0);
            cOUIButton.setTextSize(this.A0);
            int i9 = this.y0;
            if (i9 != 0) {
                cOUIButton.setTextColor(i9);
            }
            int i10 = this.f4154z0;
            if (i10 != 0) {
                cOUIButton.setDrawableColor(i10);
            }
            cOUIButton.setOnClickListener(this.w0);
        }
    }
}
