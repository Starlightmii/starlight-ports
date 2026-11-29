package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import e9.a;
import hg.c;

/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        TypedValue typedValueU = a.U(R$attr.textAppearanceLineHeightEnabled, context);
        if (typedValueU != null && typedValueU.type == 18 && typedValueU.data == 0) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i9, R$styleable.MaterialTextAppearance);
        Context context2 = getContext();
        int[] iArr = {R$styleable.MaterialTextAppearance_android_lineHeight, R$styleable.MaterialTextAppearance_lineHeight};
        int iR = -1;
        for (int i10 = 0; i10 < 2 && iR < 0; i10++) {
            iR = c.r(context2, typedArrayObtainStyledAttributes, iArr[i10], -1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (iR >= 0) {
            setLineHeight(iR);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTextView(Context context, AttributeSet attributeSet, int i9) {
        super(m6.a.a(context, attributeSet, i9, 0), attributeSet, i9);
        Context context2 = getContext();
        TypedValue typedValueU = a.U(R$attr.textAppearanceLineHeightEnabled, context2);
        if (typedValueU != null && typedValueU.type == 18 && typedValueU.data == 0) {
            return;
        }
        Resources.Theme theme = context2.getTheme();
        int[] iArr = R$styleable.MaterialTextView;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        int[] iArr2 = {R$styleable.MaterialTextView_android_lineHeight, R$styleable.MaterialTextView_lineHeight};
        int iR = -1;
        for (int i10 = 0; i10 < 2 && iR < 0; i10++) {
            iR = c.r(context2, typedArrayObtainStyledAttributes, iArr2[i10], -1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (iR != -1) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(R$styleable.MaterialTextView_android_textAppearance, -1);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, R$styleable.MaterialTextAppearance);
            Context context3 = getContext();
            int[] iArr3 = {R$styleable.MaterialTextAppearance_android_lineHeight, R$styleable.MaterialTextAppearance_lineHeight};
            int iR2 = -1;
            for (int i11 = 0; i11 < 2 && iR2 < 0; i11++) {
                iR2 = c.r(context3, typedArrayObtainStyledAttributes3, iArr3[i11], -1);
            }
            typedArrayObtainStyledAttributes3.recycle();
            if (iR2 >= 0) {
                setLineHeight(iR2);
            }
        }
    }
}
