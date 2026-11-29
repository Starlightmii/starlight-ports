package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0531s5 extends AppCompatTextView {
    public final Context h;
    public boolean i;

    public C0531s5(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.textViewStyle);
        this.i = false;
        this.h = context;
        if ("debug".equals((String) getTag())) {
            setDebug(Boolean.TRUE);
        }
        Resources.Theme theme = context.getTheme();
        int[] iArr = AbstractC0183fj.c;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, -1);
        float f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (f == 1.0f) {
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, -1);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(resourceId, AbstractC0183fj.b);
                float f2 = typedArrayObtainStyledAttributes3.getFloat(0, 1.0f);
                if (f2 >= 1.0f) {
                    setLineSpacing(0.0f, f2);
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        if (this.i) {
            int fontMetricsInt = getPaint().getFontMetricsInt(null);
            Log.i("COUITextViewDebug", "textSize: " + getTextSize() + ", lineHeight: " + getLineHeight() + ", fontHeight: " + fontMetricsInt + ", Multiplier: " + getLineSpacingMultiplier());
        }
    }

    public void setDebug(Boolean bool) {
        this.i = bool.booleanValue();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        TypedArray typedArrayObtainStyledAttributes = this.h.getTheme().obtainStyledAttributes(i, AbstractC0183fj.b);
        float f = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
        if (f >= 1.0f) {
            setLineSpacing(0.0f, f);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
