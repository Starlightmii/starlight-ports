package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIHalfHeightHorizontalPaddingLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f3491c;

    public COUIHalfHeightHorizontalPaddingLinearLayout(Context context) {
        super(context);
        this.f3489a = 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (getChildCount() == 2) {
            this.f3490b = getChildAt(0);
            this.f3491c = getChildAt(1);
            if (this.f3490b.getMeasuredHeight() < this.f3491c.getMeasuredHeight()) {
                setPadding(getPaddingStart(), 0, getPaddingEnd(), 0);
            }
            int measuredHeight = getMeasuredHeight() / 2;
            int i11 = this.f3489a;
            if (measuredHeight >= i11) {
                return;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_end_large);
            if (measuredHeight != getPaddingStart() || measuredHeight != getPaddingEnd() || layoutParams.getMarginEnd() == dimensionPixelSize || layoutParams.getMarginEnd() == 0) {
                setPadding(measuredHeight, getPaddingTop(), measuredHeight, getPaddingBottom());
                if (measuredHeight < i11) {
                    layoutParams.setMarginEnd((layoutParams.getMarginEnd() + i11) - measuredHeight);
                    setLayoutParams(layoutParams);
                }
                super.onMeasure(i7, i10);
            }
        }
    }

    public COUIHalfHeightHorizontalPaddingLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3489a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHalfHeightHorizontalPaddingLinearLayout);
        this.f3489a = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHalfHeightHorizontalPaddingLinearLayout_fixPaddingEnd, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
