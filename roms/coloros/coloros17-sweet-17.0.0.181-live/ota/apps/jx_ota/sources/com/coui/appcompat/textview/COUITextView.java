package com.coui.appcompat.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatTextView;
import com.support.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUITextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4781b;

    public COUITextView(Context context) {
        this(context, null);
    }

    public void setDebug(Boolean bool) {
        this.f4781b = bool.booleanValue();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i9) {
        super.setTextAppearance(i9);
        TypedArray typedArrayObtainStyledAttributes = this.f4780a.getTheme().obtainStyledAttributes(i9, R$styleable.COUITextAppearance);
        float f3 = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUITextAppearance_android_lineSpacingMultiplier, 1.0f);
        if (f3 >= 1.0f) {
            setLineSpacing(0.0f, f3);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUITextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public COUITextView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f4781b = false;
        this.f4780a = context;
        if ("debug".equals((String) getTag())) {
            setDebug(Boolean.TRUE);
        }
        Resources.Theme theme = context.getTheme();
        int[] iArr = R$styleable.COUITextView;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i9, -1);
        float f3 = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUITextView_android_lineSpacingMultiplier, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (f3 == 1.0f) {
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, iArr, i9, -1);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(R$styleable.COUITextView_android_textAppearance, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(resourceId, R$styleable.COUITextAppearance);
                float f10 = typedArrayObtainStyledAttributes3.getFloat(R$styleable.COUITextAppearance_android_lineSpacingMultiplier, 1.0f);
                if (f10 >= 1.0f) {
                    setLineSpacing(0.0f, f10);
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        if (this.f4781b) {
            int fontMetricsInt = getPaint().getFontMetricsInt(null);
            Log.i("COUITextViewDebug", "textSize: " + getTextSize() + ", lineHeight: " + getLineHeight() + ", fontHeight: " + fontMetricsInt + ", Multiplier: " + getLineSpacingMultiplier());
        }
    }
}
