package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertTextView extends x {
    public CharSequence c;
    public float d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAlertTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "text");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1.0f;
        setHorizontalFadingEdgeEnabled(true);
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
    }

    public final void a() {
        if (isSelected()) {
            return;
        }
        setSelected(true);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSelected(false);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMin;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE || getMeasuredWidth() >= size) {
            return;
        }
        CharSequence text = getText();
        if (text == null) {
            text = "";
        }
        if (!Intrinsics.areEqual(text, this.c)) {
            this.c = text;
            this.d = getPaint().measureText(text, 0, text.length());
        }
        float f = this.d;
        int measuredWidth = getMeasuredWidth();
        float compoundPaddingLeft = (measuredWidth - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (f <= compoundPaddingLeft || (iMin = Math.min(((int) Math.ceil(f - compoundPaddingLeft)) + 1 + measuredWidth, size)) == measuredWidth) {
            return;
        }
        setMeasuredDimension(iMin, getMeasuredHeight());
    }
}
