package com.coui.appcompat.statement;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.support.scrollview.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIMaxHeightScrollView extends COUIScrollView {
    public int S;
    public int T;

    public COUIMaxHeightScrollView(Context context) {
        this(context, null);
    }

    public int getMaxHeight() {
        return this.S;
    }

    public int getMinHeight() {
        return this.T;
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i10) {
        int size = View.MeasureSpec.getSize(i10);
        int i11 = this.S;
        if (i11 > 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i11, size), Integer.MIN_VALUE);
        }
        super.onMeasure(i7, i10);
        int measuredHeight = getMeasuredHeight();
        int i12 = this.T;
        if (measuredHeight < i12) {
            super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
        }
    }

    public void setMaxHeight(int i7) {
        this.S = i7;
        requestLayout();
    }

    public void setMinHeight(int i7) {
        this.T = i7;
        requestLayout();
    }

    public COUIMaxHeightScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIMaxHeightScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMaxHeightScrollView);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIMaxHeightScrollView_scrollViewMaxHeight, 0);
        this.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIMaxHeightScrollView_scrollViewMinHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
