package com.coui.appcompat.dialog.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.support.dialog.R$styleable;
import r4.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIAlertDialogMaxScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3204b;

    public COUIAlertDialogMaxScrollView(Context context) {
        super(context);
    }

    public int getMaxWidth() {
        return this.f3203a;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        boolean z10;
        super.onMeasure(i7, i10);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i11 = this.f3203a;
        boolean z11 = true;
        if (i11 == 0 || measuredWidth <= i11) {
            z10 = false;
        } else {
            i7 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            z10 = true;
        }
        int i12 = this.f3204b;
        if (measuredHeight > i12) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        } else {
            z11 = z10;
        }
        if (z11) {
            super.onMeasure(i7, i10);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
    }

    public void setMaxHeight(int i7) {
        this.f3204b = i7;
    }

    public void setMaxWidth(int i7) {
        this.f3203a = i7;
    }

    public void setOnSizeChangeListener(a aVar) {
    }

    public COUIAlertDialogMaxScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogMaxLinearLayout);
        this.f3203a = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxWidth, 0);
        this.f3204b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
