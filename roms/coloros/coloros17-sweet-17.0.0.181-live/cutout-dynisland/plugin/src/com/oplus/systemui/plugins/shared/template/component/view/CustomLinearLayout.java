package com.oplus.systemui.plugins.shared.template.component.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomLinearLayout extends LinearLayout {
    public final float b;
    public final float c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1.0f;
        this.c = -1.0f;
        int[] CustomLinearLayout = com.oplus.systemui.plugins.shared.a.b;
        Intrinsics.checkNotNullExpressionValue(CustomLinearLayout, "CustomLinearLayout");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomLinearLayout, 0, 0);
        this.b = typedArrayObtainStyledAttributes.getFloat(1, -1.0f);
        this.c = typedArrayObtainStyledAttributes.getFloat(0, -1.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        float f = this.c;
        if (f > 0.0f) {
            int i3 = (int) (size * f);
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 > size) {
                i3 = size;
            }
            i = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        float f2 = this.b;
        if (f2 > 0.0f) {
            int i4 = (int) (size * f2);
            int i5 = i4 >= 0 ? i4 : 0;
            if (i5 <= size) {
                size = i5;
            }
            if (getMeasuredWidth() < size) {
                setMeasuredDimension(size, getMeasuredHeight());
            }
        }
    }
}
