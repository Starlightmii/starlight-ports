package com.coui.appcompat.statement;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.support.scrollview.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIMaxHeightScrollView extends COUIScrollView {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4741b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4742c0;

    public COUIMaxHeightScrollView(Context context) {
        this(context, null);
    }

    public int getMaxHeight() {
        return this.f4741b0;
    }

    public int getMinHeight() {
        return this.f4742c0;
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int size = View.MeasureSpec.getSize(i10);
        int i11 = this.f4741b0;
        if (i11 > 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i11, size), Integer.MIN_VALUE);
        }
        super.onMeasure(i9, i10);
        int measuredHeight = getMeasuredHeight();
        int i12 = this.f4742c0;
        if (measuredHeight < i12) {
            super.onMeasure(i9, View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
        }
    }

    public void setMaxHeight(int i9) {
        this.f4741b0 = i9;
        requestLayout();
    }

    public void setMinHeight(int i9) {
        this.f4742c0 = i9;
        requestLayout();
    }

    public COUIMaxHeightScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIMaxHeightScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMaxHeightScrollView);
        this.f4741b0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIMaxHeightScrollView_scrollViewMaxHeight, 0);
        this.f4742c0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIMaxHeightScrollView_scrollViewMinHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
