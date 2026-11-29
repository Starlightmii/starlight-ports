package com.google.android.setupcompat.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.setupcompat.R$id;

/* JADX INFO: loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5958b;
    public int c;

    public ButtonBarLayout(Context context) {
        super(context);
        this.f5957a = false;
    }

    private void setStacked(boolean z10) {
        if (this.f5957a == z10) {
            return;
        }
        this.f5957a = z10;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (z10) {
                childAt.setTag(R$id.suc_customization_original_weight, Float.valueOf(layoutParams.weight));
                layoutParams.weight = 0.0f;
            } else {
                Float f3 = (Float) childAt.getTag(R$id.suc_customization_original_weight);
                if (f3 != null) {
                    layoutParams.weight = f3.floatValue();
                }
            }
            childAt.setLayoutParams(layoutParams);
        }
        setOrientation(z10 ? 1 : 0);
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            bringChildToFront(getChildAt(i10));
        }
        if (!z10) {
            setPadding(this.f5958b, getPaddingTop(), this.c, getPaddingBottom());
            return;
        }
        this.f5958b = getPaddingLeft();
        int paddingRight = getPaddingRight();
        this.c = paddingRight;
        int iMax = Math.max(this.f5958b, paddingRight);
        setPadding(iMax, getPaddingTop(), iMax, getPaddingBottom());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        boolean z10;
        int iMakeMeasureSpec;
        int size = View.MeasureSpec.getSize(i9);
        setStacked(false);
        boolean z11 = true;
        if (View.MeasureSpec.getMode(i9) == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            z10 = true;
        } else {
            z10 = false;
            iMakeMeasureSpec = i9;
        }
        super.onMeasure(iMakeMeasureSpec, i10);
        if (getMeasuredWidth() > size) {
            setStacked(true);
        } else {
            z11 = z10;
        }
        if (z11) {
            super.onMeasure(i9, i10);
        }
    }

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5957a = false;
    }
}
