package com.google.android.material.textview;

import a7.a;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import x1.b0;
import z7.d;

/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        TypedValue typedValueZ = b0.z(context, R$attr.textAppearanceLineHeightEnabled);
        if (typedValueZ != null && typedValueZ.type == 18 && typedValueZ.data == 0) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i7, R$styleable.MaterialTextAppearance);
        Context context2 = getContext();
        int[] iArr = {R$styleable.MaterialTextAppearance_android_lineHeight, R$styleable.MaterialTextAppearance_lineHeight};
        int iG = -1;
        for (int i10 = 0; i10 < 2 && iG < 0; i10++) {
            iG = d.g(context2, typedArrayObtainStyledAttributes, iArr[i10], -1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (iG >= 0) {
            setLineHeight(iG);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTextView(Context context, AttributeSet attributeSet, int i7) {
        super(a.a(context, attributeSet, i7, 0), attributeSet, i7);
        Context context2 = getContext();
        TypedValue typedValueZ = b0.z(context2, R$attr.textAppearanceLineHeightEnabled);
        if (typedValueZ != null && typedValueZ.type == 18 && typedValueZ.data == 0) {
            return;
        }
        Resources.Theme theme = context2.getTheme();
        int[] iArr = R$styleable.MaterialTextView;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        int[] iArr2 = {R$styleable.MaterialTextView_android_lineHeight, R$styleable.MaterialTextView_lineHeight};
        int iG = -1;
        for (int i10 = 0; i10 < 2 && iG < 0; i10++) {
            iG = d.g(context2, typedArrayObtainStyledAttributes, iArr2[i10], -1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (iG != -1) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(R$styleable.MaterialTextView_android_textAppearance, -1);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, R$styleable.MaterialTextAppearance);
            Context context3 = getContext();
            int[] iArr3 = {R$styleable.MaterialTextAppearance_android_lineHeight, R$styleable.MaterialTextAppearance_lineHeight};
            int iG2 = -1;
            for (int i11 = 0; i11 < 2 && iG2 < 0; i11++) {
                iG2 = d.g(context3, typedArrayObtainStyledAttributes3, iArr3[i11], -1);
            }
            typedArrayObtainStyledAttributes3.recycle();
            if (iG2 >= 0) {
                setLineHeight(iG2);
            }
        }
    }
}
