package com.coui.appcompat.statement;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.support.statement.R$dimen;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class COUIComponentMaxHeightScrollView extends COUIMaxHeightScrollView {
    public boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUIComponentMaxHeightScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i.e(context, "context");
    }

    @Override // com.coui.appcompat.statement.COUIMaxHeightScrollView, com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        if (getMaxHeight() > 0) {
            int maxHeight = getMaxHeight();
            int size = View.MeasureSpec.getSize(i10);
            if (maxHeight > size) {
                maxHeight = size;
            }
            i10 = View.MeasureSpec.makeMeasureSpec(maxHeight, Integer.MIN_VALUE);
        }
        if (this.U && getChildCount() > 0) {
            measureChild(getChildAt(0), i7, i10);
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getChildAt(0).getMeasuredHeight() > View.MeasureSpec.getSize(i10) - getPaddingTop() ? getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_bottom_sheet_margin) : 0);
        }
        super.onMeasure(i7, i10);
    }

    public final void setProtocolFixed(boolean z10) {
        this.U = z10;
    }
}
