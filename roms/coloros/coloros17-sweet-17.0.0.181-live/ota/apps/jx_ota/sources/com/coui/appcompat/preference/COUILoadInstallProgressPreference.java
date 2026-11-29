package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.c0;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.support.appcompat.R$color;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;
import com.support.progressbar.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadInstallProgressPreference extends COUIPreference {
    public final int A0;
    public final ColorStateList B0;
    public final ColorStateList C0;
    public final ColorStateList D0;
    public final j8.b w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public COUIInstallLoadProgress f4204x0;
    public final CharSequence y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final int f4205z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiLoadInstallProgressPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUILoadInstallProgressPreference;
        super(context, attributeSet, i9, i10);
        this.w0 = new j8.b(this, 4);
        this.y0 = "";
        int color = this.f1886a.getColor(R$color.coui_color_disabled_neutral);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadInstallProgressPreference, i9, i10);
        this.y0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUILoadInstallProgressPreference_progressText);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILoadInstallProgressPreference_progressTextSize, context.getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_textsize));
        this.f4205z0 = dimensionPixelSize;
        this.f4205z0 = (int) v2.a.c(dimensionPixelSize, context.getResources().getConfiguration().fontScale, 2);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_progressTextColor, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_backgroundColor, 0);
        int color4 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_installBackgroundColor, 0);
        this.A0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_installProgressTextColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (color2 != 0) {
            this.B0 = t2.a.a(color2, color);
        }
        if (color3 != 0) {
            this.C0 = t2.a.a(color3, color);
        }
        if (color4 != 0) {
            this.D0 = t2.a.a(color4, color);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        COUIInstallLoadProgress cOUIInstallLoadProgress = (COUIInstallLoadProgress) c0Var.c(R$id.coui_load_progress);
        this.f4204x0 = cOUIInstallLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setText(this.y0.toString());
            this.f4204x0.setDefaultTextSize(this.f4205z0);
            ColorStateList colorStateList = this.B0;
            if (colorStateList != null) {
                this.f4204x0.setBtnTextColorStateList(colorStateList);
            }
            ColorStateList colorStateList2 = this.C0;
            if (colorStateList2 != null) {
                this.f4204x0.setThemeSecondaryColorStateList(colorStateList2);
            }
            ColorStateList colorStateList3 = this.D0;
            if (colorStateList3 != null) {
                this.f4204x0.setThemeColorStateList(colorStateList3);
            }
            int i9 = this.A0;
            if (i9 != 0) {
                this.f4204x0.setBtnTextColorBySurpassProgress(i9);
            }
            this.f4204x0.setProgress(0);
            this.f4204x0.setState(0);
            this.f4204x0.setOnStateChangeListener(this.w0);
        }
    }
}
