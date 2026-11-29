package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;
import h4.d;

/* JADX INFO: loaded from: classes.dex */
public class COUIButtonLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3049c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3051f;

    public COUIButtonLayout(Context context) {
        super(context);
    }

    private void setPaddingHorizontal(int i7) {
        if (i7 == 0) {
            i7 = getOrientation() == 0 ? this.f3049c : this.d;
        }
        setPaddingRelative(i7, getPaddingTop(), i7, getPaddingBottom());
    }

    public int getMaxHeight() {
        return this.f3048b;
    }

    public int getMaxWidth() {
        return this.f3047a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int mode = View.MeasureSpec.getMode(i7);
        int i11 = this.f3051f;
        if (i11 <= 0 || !(mode == Integer.MIN_VALUE || mode == 1073741824)) {
            this.f3047a = View.MeasureSpec.getSize(i7);
        } else {
            int iMin = Math.min(i11, View.MeasureSpec.getSize(i7));
            this.f3047a = iMin;
            i7 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        }
        this.f3048b = View.MeasureSpec.getSize(i10);
        super.onMeasure(i7, i10);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
    }

    public void setHorizontalLayoutPadding(int i7) {
        this.f3049c = i7;
        if (getOrientation() == 0) {
            setPaddingHorizontal(this.f3049c);
        }
    }

    public void setLimitHeight(boolean z10) {
    }

    public void setOnButtonLayoutVisibilityChangedListener(d dVar) {
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i7) {
        super.setOrientation(i7);
        if (this.f3050e != i7) {
            setPaddingHorizontal(0);
            this.f3050e = i7;
        }
    }

    public void setVerticalLayoutPadding(int i7) {
        this.d = i7;
        if (getOrientation() == 1) {
            setPaddingHorizontal(this.d);
        }
    }

    public COUIButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3050e = getOrientation();
        this.f3049c = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_btn_margin);
        this.d = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_single_btn_margin);
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIButtonLayout);
            this.f3049c = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_horizontalLayoutPadding, this.f3049c);
            this.d = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_verticalLayoutPadding, this.d);
            this.f3051f = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_couiLimitMaxWidth, this.f3051f);
            typedArrayObtainStyledAttributes.recycle();
        }
        setPaddingHorizontal(0);
    }
}
