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
    public int f4075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4076b;

    public COUILinearLayout(Context context) {
        this(context, null);
    }

    public int getMaxHeight() {
        return this.f4076b;
    }

    public int getMaxWidth() {
        return this.f4075a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        if (getOrientation() == 0 && this.f4075a >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), this.f4075a), Integer.MIN_VALUE);
        } else if (getOrientation() == 1 && this.f4076b >= 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), this.f4076b), Integer.MIN_VALUE);
        }
        super.onMeasure(i7, i10);
    }

    public void setMaxHeight(int i7) {
        this.f4076b = i7;
        requestLayout();
    }

    public void setMaxWidth(int i7) {
        this.f4075a = i7;
        requestLayout();
    }

    public COUILinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILinearLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILinearLayout);
        this.f4075a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUILinearLayout_couiMaxWidth, -1);
        this.f4076b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUILinearLayout_couiMaxHeight, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
