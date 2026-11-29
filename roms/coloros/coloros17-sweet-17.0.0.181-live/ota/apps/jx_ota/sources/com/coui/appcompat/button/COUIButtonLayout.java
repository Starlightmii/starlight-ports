package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIButtonLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3365b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3367f;

    public COUIButtonLayout(Context context) {
        super(context);
    }

    private void setPaddingHorizontal(int i9) {
        if (i9 == 0) {
            i9 = getOrientation() == 0 ? this.c : this.d;
        }
        setPaddingRelative(i9, getPaddingTop(), i9, getPaddingBottom());
    }

    public int getMaxHeight() {
        return this.f3365b;
    }

    public int getMaxWidth() {
        return this.f3364a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int i11 = this.f3367f;
        if (i11 <= 0 || !(mode == Integer.MIN_VALUE || mode == 1073741824)) {
            this.f3364a = View.MeasureSpec.getSize(i9);
        } else {
            int iMin = Math.min(i11, View.MeasureSpec.getSize(i9));
            this.f3364a = iMin;
            i9 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        }
        this.f3365b = View.MeasureSpec.getSize(i10);
        super.onMeasure(i9, i10);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
    }

    public void setHorizontalLayoutPadding(int i9) {
        this.c = i9;
        if (getOrientation() == 0) {
            setPaddingHorizontal(this.c);
        }
    }

    public void setLimitHeight(boolean z10) {
    }

    public void setOnButtonLayoutVisibilityChangedListener(a aVar) {
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i9) {
        super.setOrientation(i9);
        if (this.f3366e != i9) {
            setPaddingHorizontal(0);
            this.f3366e = i9;
        }
    }

    public void setVerticalLayoutPadding(int i9) {
        this.d = i9;
        if (getOrientation() == 1) {
            setPaddingHorizontal(this.d);
        }
    }

    public COUIButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3366e = getOrientation();
        this.c = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_btn_margin);
        this.d = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_single_btn_margin);
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIButtonLayout);
            this.c = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_horizontalLayoutPadding, this.c);
            this.d = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_verticalLayoutPadding, this.d);
            this.f3367f = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_couiLimitMaxWidth, this.f3367f);
            typedArrayObtainStyledAttributes.recycle();
        }
        setPaddingHorizontal(0);
    }
}
