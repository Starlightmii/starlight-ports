package com.coui.appcompat.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.support.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUILinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4810b;

    public COUILinearLayout(Context context) {
        this(context, null);
    }

    public int getMaxHeight() {
        return this.f4810b;
    }

    public int getMaxWidth() {
        return this.f4809a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        if (getOrientation() == 0 && this.f4809a >= 0) {
            i9 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i9), this.f4809a), Integer.MIN_VALUE);
        } else if (getOrientation() == 1 && this.f4810b >= 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), this.f4810b), Integer.MIN_VALUE);
        }
        super.onMeasure(i9, i10);
    }

    public void setMaxHeight(int i9) {
        this.f4810b = i9;
        requestLayout();
    }

    public void setMaxWidth(int i9) {
        this.f4809a = i9;
        requestLayout();
    }

    public COUILinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILinearLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILinearLayout);
        this.f4809a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUILinearLayout_couiMaxWidth, -1);
        this.f4810b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUILinearLayout_couiMaxHeight, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
