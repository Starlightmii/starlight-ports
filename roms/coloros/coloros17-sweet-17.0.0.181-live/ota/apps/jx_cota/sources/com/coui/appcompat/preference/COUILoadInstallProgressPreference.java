package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.support.appcompat.R$color;
import com.support.preference.R$attr;
import com.support.preference.R$style;
import com.support.preference.R$styleable;
import com.support.progressbar.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadInstallProgressPreference extends COUIPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiLoadInstallProgressPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUILoadInstallProgressPreference;
        super(context, attributeSet, i7, i10);
        int color = context.getColor(R$color.coui_color_disabled_neutral);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadInstallProgressPreference, i7, i10);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUILoadInstallProgressPreference_progressText);
        q5.a.c(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILoadInstallProgressPreference_progressTextSize, context.getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_textsize)), context.getResources().getConfiguration().fontScale, 2);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_progressTextColor, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_backgroundColor, 0);
        int color4 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_installBackgroundColor, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_installProgressTextColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (color2 != 0) {
            m5.a.a(color2, color);
        }
        if (color3 != 0) {
            m5.a.a(color3, color);
        }
        if (color4 != 0) {
            m5.a.a(color4, color);
        }
    }
}
