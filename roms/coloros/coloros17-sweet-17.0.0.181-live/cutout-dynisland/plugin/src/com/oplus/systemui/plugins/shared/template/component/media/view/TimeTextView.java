package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import java.text.NumberFormat;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class TimeTextView extends AppCompatTextView {
    public static final /* synthetic */ int k = 0;
    public final int h;
    public boolean i;
    public final InterfaceC0206ge j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.textViewStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(18));
        int[] StableTextView = com.oplus.systemui.plugins.shared.a.h;
        Intrinsics.checkNotNullExpressionValue(StableTextView, "StableTextView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, StableTextView, 0, 0);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final NumberFormat getNumberFormat() {
        return (NumberFormat) this.j.getValue();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.i) {
            char cCharAt = getNumberFormat().format(0L).charAt(0);
            float f = 0.0f;
            for (int i3 = 0; i3 < 10; i3++) {
                long j = i3;
                String str = getNumberFormat().format(j);
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                TextPaint paint = getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                float fMeasureText = paint.measureText(str);
                if (fMeasureText > f) {
                    cCharAt = getNumberFormat().format(j).charAt(0);
                    f = fMeasureText;
                }
            }
            String string = getText().toString();
            ArrayList arrayList = new ArrayList(string.length());
            for (int i4 = 0; i4 < string.length(); i4++) {
                char cCharAt2 = string.charAt(i4);
                if (Character.isDigit(cCharAt2)) {
                    cCharAt2 = cCharAt;
                }
                arrayList.add(Character.valueOf(cCharAt2));
            }
            String strG0 = L6.g0(arrayList, "", null, null, null, 62);
            TextPaint paint2 = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
            int iMeasureText = (int) (paint2.measureText(strG0) + this.h);
            if (getMinimumWidth() != iMeasureText) {
                setMinimumWidth(iMeasureText);
            }
            i = View.MeasureSpec.makeMeasureSpec(getMinimumWidth(), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        int iMax;
        boolean z = false;
        if (!Intrinsics.areEqual(charSequence != null ? charSequence.toString() : null, "--:--")) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            if (!Intrinsics.areEqual(getText(), charSequence)) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                int width = view != null ? view.getWidth() : 0;
                int paddingEnd = getPaddingEnd() + getPaddingStart() + ((int) getPaint().measureText(charSequence != null ? charSequence.toString() : null));
                if (getWidth() <= 0) {
                    iMax = Math.max(paddingEnd, getWidth());
                } else {
                    if ((charSequence != null ? charSequence.length() : 0) < getText().length()) {
                        iMax = Math.min(paddingEnd, getWidth());
                    } else {
                        iMax = Math.max(paddingEnd, getWidth());
                    }
                }
                if (width > 0) {
                    iMax = Math.min(iMax, width);
                }
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null && layoutParams.width != iMax) {
                    layoutParams.width = iMax;
                    setLayoutParams(layoutParams);
                    z = true;
                }
            }
        }
        this.i = z;
        super.setText(charSequence, bufferType);
    }
}
