package com.google.android.setupdesign.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class IntrinsicSizeFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5989b;

    public IntrinsicSizeFrameLayout(Context context) {
        super(context);
        this.f5988a = 0;
        this.f5989b = 0;
        b(context, null, 0);
    }

    public final int a(int i9, int i10) {
        if (i10 <= 0) {
            return i9;
        }
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (mode == 0) {
            return View.MeasureSpec.makeMeasureSpec(this.f5988a, 1073741824);
        }
        return mode == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(Math.min(size, this.f5988a), 1073741824) : i9;
    }

    public final void b(Context context, AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudIntrinsicSizeFrameLayout, i9, 0);
        this.f5988a = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudIntrinsicSizeFrameLayout_android_height, 0);
        this.f5989b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudIntrinsicSizeFrameLayout_android_width, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(a(i9, this.f5989b), a(i10, this.f5988a));
    }

    public IntrinsicSizeFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5988a = 0;
        this.f5989b = 0;
        b(context, attributeSet, 0);
    }

    @TargetApi(11)
    public IntrinsicSizeFrameLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f5988a = 0;
        this.f5989b = 0;
        b(context, attributeSet, i9);
    }
}
