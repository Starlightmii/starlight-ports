package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.support.appcompat.R$dimen;
import com.support.preference.R$attr;
import com.support.preference.R$string;
import com.support.preference.R$styleable;
import pa.d;
import ra.i;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUIRecommendedPreference extends Preference {
    /* JADX WARN: Illegal instructions before constructor call */
    public COUIRecommendedPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.couiRecommendedPreferenceStyle;
        super(context, attributeSet, i7, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRecommendedPreference, i7, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIRecommendedPreference_recommendedCardBgRadius, j.f(context, com.support.appcompat.R$attr.couiRoundCornerXL));
        if (i.b() == 1 && d.l() > 37) {
            dimension = context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIRecommendedPreference_recommendedCardBgColor, j.d(context, com.support.appcompat.R$attr.couiColorContainer4));
        c cVar = new c();
        cVar.f3504y = dimension;
        Paint paint = new Paint(1);
        cVar.f3505z = paint;
        cVar.A = new Path();
        paint.setColor(color);
        if (typedArrayObtainStyledAttributes.getString(R$styleable.COUIRecommendedPreference_recommendedHeaderTitle) == null) {
            context.getResources().getString(R$string.bottom_recommended_header_title);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
